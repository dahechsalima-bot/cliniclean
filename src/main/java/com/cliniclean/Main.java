package com.cliniclean;

import com.cliniclean.engine.DataCleaner;
import com.cliniclean.model.StatutEnum;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/", new DashboardHandler());
            server.setExecutor(null);
            
            System.out.println("======================================================================");
            System.out.println(" 🏥 SERVEUR DE SUIVI CLINIQUE EN LIGNE : http://localhost:8080");
            System.out.println(" 🚀 Rafraîchissez votre navigateur pour voir le Dashboard Médical !");
            System.out.println("======================================================================");
            server.start();
            
        } catch (IOException e) {
            System.err.println("❌ Erreur lors du lancement du serveur : " + e.getMessage());
        }
    }

    static class DashboardHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            
            // --- SIMULATION DES DONNÉES DE SANTÉ NETTOYÉES D'ORIGINE ---
            String nomPatient1 = DataCleaner.formatNom("dupont");
            String prenomPatient1 = DataCleaner.formatPrenom("JEAN");
            String cpPatient1 = DataCleaner.padCodePostal("1300");
            
            String nomPatient2 = DataCleaner.formatNom("martin");
            String prenomPatient2 = DataCleaner.formatPrenom("clara");
            
            String nomPatient3 = DataCleaner.formatNom("lefevre");
            String prenomPatient3 = DataCleaner.formatPrenom("lucas");

            // Construction du code HTML / CSS / JS
            String html = "<!DOCTYPE html>\n" +
                    "<html lang=\"fr\">\n" +
                    "<head>\n" +
                    "    <meta charset=\"UTF-8\">\n" +
                    "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                    "    <title>CliniClean | Moniteur de Suivi Clinique</title>\n" +
                    "    <script src=\"https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4\"></script>\n" +
                    "    <script src=\"https://cdn.jsdelivr.net/npm/chart.js\"></script>\n" +
                    "    \n" +
                    "    <style>\n" +
                    "        /* LE PATTERN CLINIQUE : Quadrillage style laboratoire / ECG épuré */\n" +
                    "        .bg-clinique-pattern {\n" +
                    "            background-color: #f8fafc; /* Base ardoise ultra claire */\n" +
                    "            background-image: \n" +
                    "                linear-gradient(to right, rgba(14, 165, 233, 0.04) 1px, transparent 1px),\n" +
                    "                linear-gradient(to bottom, rgba(14, 165, 233, 0.04) 1px, transparent 1px);\n" +
                    "            background-size: 24px 24px; /* Taille des carrés du pattern */\n" +
                    "        }\n" +
                    "        \n" +
                    "        @keyframes fadeInUp {\n" +
                    "            from { opacity: 0; transform: translateY(20px); }\n" +
                    "            to { opacity: 1; transform: translateY(0); }\n" +
                    "        }\n" +
                    "        @keyframes highlightFade {\n" +
                    "            0% { background-color: rgba(245, 158, 11, 0.2); }\n" +
                    "            100% { background-color: transparent; }\n" +
                    "        }\n" +
                    "        .animate-fade-in-up {\n" +
                    "            animation: fadeInUp 0.6s cubic-bezier(0.16, 1, 0.3, 1) forwards;\n" +
                    "            opacity: 0;\n" +
                    "        }\n" +
                    "        .animate-new-row {\n" +
                    "            animation: fadeInUp 0.5s ease-out forwards, highlightFade 2s ease-out forwards;\n" +
                    "        }\n" +
                    "        .delay-100 { animation-delay: 0.1s; }\n" +
                    "        .delay-200 { animation-delay: 0.2s; }\n" +
                    "        .delay-300 { animation-delay: 0.3s; }\n" +
                    "        .delay-400 { animation-delay: 0.4s; }\n" +
                    "        .delay-500 { animation-delay: 0.5s; }\n" +
                    "    </style>\n" +
                    "</head>\n" +
                    "\n" +
                    "<body class=\"bg-clinique-pattern font-sans text-slate-800\">\n" +
                    "\n" +
                    "    <nav class=\"bg-white/90 backdrop-blur-md border-b border-slate-200/80 px-6 py-4 flex justify-between items-center shadow-xs sticky top-0 z-50\">\n" +
                    "        <div class=\"flex items-center space-x-3\">\n" +
                    "            <span class=\"text-2xl animate-bounce\">🩺</span>\n" +
                    "            <div>\n" +
                    "                <h1 class=\"text-xl font-bold text-slate-900 tracking-tight\">CliniClean <span class=\"text-sky-600 font-semibold\">Application Clinique</span></h1>\n" +
                    "                <p class=\"text-xs text-slate-400 font-medium uppercase tracking-wider\">Espace de Pilotage des Consultations et Praticiens</p>\n" +
                    "            </div>\n" +
                    "        </div>\n" +
                    "        <div class=\"flex items-center space-x-2 bg-emerald-50 text-emerald-700 px-3 py-1.5 rounded-full text-xs font-semibold border border-emerald-200\">\n" +
                    "            <span class=\"h-2 w-2 rounded-full bg-emerald-500 inline-block animate-pulse\"></span>\n" +
                    "            <span>Flux Docteurs Connecté</span>\n" +
                    "        </div>\n" +
                    "    </nav>\n" +
                    "\n" +
                    "    <div class=\"max-w-7xl mx-auto p-6 grid grid-cols-1 md:grid-cols-4 gap-6\">\n" +
                    "        \n" +
                    "        \n" +
                    "        <div class=\"bg-white/95 backdrop-blur-md px-6 py-12 rounded-2xl border border-slate-200 shadow-xs md:col-span-1 animate-fade-in-up\">\n" +
                    "            <h4 class=\"text-xs font-bold text-slate-700 uppercase tracking-wide mb-8\">➕ Planifier un RDV</h4>\n" +
                    "            <div class=\"space-y-6\">\n" +
                    "                <div>\n" +
                    "                    <label class=\"block text-[10px] font-bold text-slate-400 uppercase mb-2 tracking-wider\">Nom du Patient</label>\n" +
                    "                    <input id=\"inputNom\" type=\"text\" placeholder=\"ex: martin\" class=\"w-full text-xs p-3 border border-slate-200 rounded-xl bg-slate-50 focus:outline-sky-500 transition-all duration-200\">\n" +
                    "                </div>\n" +
                    "                <div>\n" +
                    "                    <label class=\"block text-[10px] font-bold text-slate-400 uppercase mb-2 tracking-wider\">Prénom</label>\n" +
                    "                    <input id=\"inputPrenom\" type=\"text\" placeholder=\"ex: clara\" class=\"w-full text-xs p-3 border border-slate-200 rounded-xl bg-slate-50 focus:outline-sky-500 transition-all duration-200\">\n" +
                    "                </div>\n" +
                    "                <div>\n" +
                    "                    <label class=\"block text-[10px] font-bold text-slate-400 uppercase mb-2 tracking-wider\">Code Postal</label>\n" +
                    "                    <input id=\"inputCP\" type=\"text\" placeholder=\"ex: 31000\" class=\"w-full text-xs p-3 border border-slate-200 rounded-xl bg-slate-50 focus:outline-sky-500 transition-all duration-200\">\n" +
                    "                </div>\n" +
                    "                <div>\n" +
                    "                    <label class=\"block text-[10px] font-bold text-slate-400 uppercase mb-2 tracking-wider\">Médecin Référent</label>\n" +
                    "                    <select id=\"selectMedecin\" class=\"w-full text-xs p-3 border border-slate-200 rounded-xl bg-slate-50 focus:outline-sky-500 transition-all duration-200\">\n" +
                    "                        <option data-specialite=\"Cardiologie\">Dr. Alexandre Diallo</option>\n" +
                    "                        <option data-specialite=\"Gynécologie\">Dr. Sophie Martinez</option>\n" +
                    "                        <option data-specialite=\"Médecine Générale\">Dr. Marc Lemaire</option>\n" +
                    "                    </select>\n" +
                    "                </div>\n" +
                    "                <div>\n" +
                    "                    <label class=\"block text-[10px] font-bold text-slate-400 uppercase mb-2 tracking-wider\">Statut</label>\n" +
                    "                    <select id=\"selectStatut\" class=\"w-full text-xs p-3 border border-slate-200 rounded-xl bg-slate-50 focus:outline-sky-500 transition-all duration-200\">\n" +
                    "                        <option value=\"REALISE\">REALISE</option>\n" +
                    "                        <option value=\"PLANIFIE\">PLANIFIE</option>\n" +
                    "                        <option value=\"ANNULE\">ANNULE</option>\n" +
                    "                    </select>\n" +
                    "                </div>\n" +
                    "                <div class=\"pt-4\">\n" +
                    "                    <button onclick=\"ajouterRendezVous()\" class=\"w-full bg-sky-600 hover:bg-sky-700 hover:scale-[1.03] active:scale-[0.97] text-white text-xs font-bold p-3.5 rounded-xl transition-all duration-200 shadow-xs cursor-pointer\">Enregistrer le RDV</button>\n" +
                    "                </div>\n" +
                    "            </div>\n" +
                    "        </div>\n" +
                    "        \n" +
                    "        \n" +
                    "        <main class=\"md:col-span-3 space-y-6\">\n" +
                    "            \n" +
                    "            \n" +
                    "            <section class=\"grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4\">\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-4 rounded-2xl border border-slate-200 shadow-xs flex items-center justify-between animate-fade-in-up delay-100 hover:-translate-y-1 hover:shadow-md transition-all duration-300\">\n" +
                    "                    <div>\n" +
                    "                        <p class=\"text-[10px] font-bold text-slate-400 uppercase tracking-wider\">Rendez-vous Planifiés</p>\n" +
                    "                        <h3 id=\"countRdv\" class=\"text-2xl font-bold text-slate-900 mt-1\">642</h3>\n" +
                    "                    </div>\n" +
                    "                    <div class=\"p-3 bg-sky-50 text-sky-600 text-xl rounded-xl transition-transform duration-300 hover:scale-110\">📅</div>\n" +
                    "                </div>\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-4 rounded-2xl border border-slate-200 shadow-xs flex items-center justify-between animate-fade-in-up delay-200 hover:-translate-y-1 hover:shadow-md transition-all duration-300\">\n" +
                    "                    <div>\n" +
                    "                        <p class=\"text-[10px] font-bold text-slate-400 uppercase tracking-wider\">Médecins Actifs</p>\n" +
                    "                        <h3 class=\"text-2xl font-bold text-sky-600 mt-1\">18</h3>\n" +
                    "                    </div>\n" +
                    "                    <div class=\"p-3 bg-sky-50 text-sky-600 text-xl rounded-xl transition-transform duration-300 hover:scale-110\">👨‍⚕️</div>\n" +
                    "                </div>\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-4 rounded-2xl border border-slate-200 shadow-xs flex items-center justify-between animate-fade-in-up delay-300 hover:-translate-y-1 hover:shadow-md transition-all duration-300\">\n" +
                    "                    <div>\n" +
                    "                        <p class=\"text-[10px] font-bold text-slate-400 uppercase tracking-wider\">Patients Enregistrés</p>\n" +
                    "                        <h3 id=\"countPatients\" class=\"text-2xl font-bold text-slate-900 mt-1\">958</h3>\n" +
                    "                    </div>\n" +
                    "                    <div class=\"p-3 bg-emerald-50 text-emerald-600 text-xl rounded-xl transition-transform duration-300 hover:scale-110\">👥</div>\n" +
                    "                </div>\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-4 rounded-2xl border border-slate-200 shadow-xs flex items-center justify-between animate-fade-in-up delay-400 hover:-translate-y-1 hover:shadow-md transition-all duration-300\">\n" +
                    "                    <div>\n" +
                    "                        <p class=\"text-[10px] font-bold text-slate-400 uppercase tracking-wider\">Taux d'Occupation</p>\n" +
                    "                        <h3 class=\"text-2xl font-bold text-amber-600 mt-1\">84.5%</h3>\n" +
                    "                    </div>\n" +
                    "                    <div class=\"p-3 bg-amber-50 text-amber-600 text-xl rounded-xl transition-transform duration-300 hover:scale-110\">📈</div>\n" +
                    "                </div>\n" +
                    "            </section>\n" +
                    "\n" +
                    "            \n" +
                    "            <section class=\"grid grid-cols-1 lg:grid-cols-3 gap-6 animate-fade-in-up delay-400\">\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-5 rounded-2xl border border-slate-200 shadow-xs lg:col-span-1 hover:shadow-md transition-shadow duration-300\">\n" +
                    "                    <h4 class=\"text-xs font-bold text-slate-700 mb-4 uppercase tracking-wide\">Répartition des États de RDV</h4>\n" +
                    "                    <div class=\"relative h-60 flex items-center justify-center\">\n" +
                    "                        <canvas id=\"statusChart\"></canvas>\n" +
                    "                    </div>\n" +
                    "                </div>\n" +
                    "                <div class=\"bg-white/95 backdrop-blur-md p-5 rounded-2xl border border-slate-200 shadow-xs lg:col-span-2 hover:shadow-md transition-shadow duration-300\">\n" +
                    "                    <h4 class=\"text-xs font-bold text-slate-700 mb-4 uppercase tracking-wide\">Volume de Consultations par Spécialité</h4>\n" +
                    "                    <div class=\"relative h-60\">\n" +
                    "                        <canvas id=\"specialtyChart\"></canvas>\n" +
                    "                    </div>\n" +
                    "                </div>\n" +
                    "            </section>\n" +
                    "\n" +
                    "            \n" +
                    "            <section class=\"bg-white/95 backdrop-blur-md rounded-2xl border border-slate-200 shadow-xs overflow-hidden animate-fade-in-up delay-500\">\n" +
                    "                <div class=\"p-5 border-b border-slate-100\">\n" +
                    "                    <h4 class=\"text-xs font-bold text-slate-900 uppercase tracking-wide\">📋 Registre Temps Réel des Rendez-Vous Validés</h4>\n" +
                    "                </div>\n" +
                    "                <div class=\"overflow-x-auto\">\n" +
                    "                    <table class=\"w-full text-left border-collapse text-xs\">\n" +
                    "                        <thead>\n" +
                    "                            <tr class=\"bg-slate-50 text-slate-400 uppercase text-[10px] font-bold border-b border-slate-100\">\n" +
                    "                                <th class=\"p-4\">Patient (Modèle Nettoyé)</th>\n" +
                    "                                <th class=\"p-4\">Code Postal</th>\n" +
                    "                                <th class=\"p-4\">Médecin Référent</th>\n" +
                    "                                <th class=\"p-4\">Spécialité</th>\n" +
                    "                                <th class=\"p-4\">Heure RDV</th>\n" +
                    "                                <th class=\"p-4\">Statut Clinique</th>\n" +
                    "                            </tr>\n" +
                    "                        </thead>\n" +
                    "                        <tbody id=\"tableauPatients\" class=\"divide-y divide-slate-100 font-medium text-slate-700\">\n" +
                    "                            <tr class=\"hover:bg-slate-50/80 transition-colors duration-150\">\n" +
                    "                                <td class=\"p-4 text-slate-900\">" + nomPatient1 + " " + prenomPatient1 + "</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-slate-100 text-slate-600 px-2 py-0.5 rounded\">" + cpPatient1 + "</span></td>\n" +
                    "                                <td class=\"p-4\">Dr. Alexandre Diallo</td>\n" +
                    "                                <td class=\"p-4 text-sky-600\">Cardiologie</td>\n" +
                    "                                <td class=\"p-4\">09:30</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-emerald-50 text-emerald-700 px-2 py-0.5 rounded-full font-semibold\">REALISE</span></td>\n" +
                    "                            </tr>\n" +
                    "                            <tr class=\"hover:bg-slate-50/80 transition-colors duration-150\">\n" +
                    "                                <td class=\"p-4 text-slate-900\">" + nomPatient2 + " " + prenomPatient2 + "</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-slate-100 text-slate-600 px-2 py-0.5 rounded\">31000</span></td>\n" +
                    "                                <td class=\"p-4\">Dr. Sophie Martinez</td>\n" +
                    "                                <td class=\"p-4 text-sky-600\">Gynécologie</td>\n" +
                    "                                <td class=\"p-4\">11:15</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-sky-50 text-sky-700 px-2 py-0.5 rounded-full font-semibold\">PLANIFIE</span></td>\n" +
                    "                            </tr>\n" +
                    "                            <tr class=\"hover:bg-slate-50/80 transition-colors duration-150\">\n" +
                    "                                <td class=\"p-4 text-slate-900\">" + nomPatient3 + " " + prenomPatient3 + "</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-slate-100 text-slate-600 px-2 py-0.5 rounded\">75000</span></td>\n" +
                    "                                <td class=\"p-4\">Dr. Marc Lemaire</td>\n" +
                    "                                <td class=\"p-4 text-sky-600\">Médecine Générale</td>\n" +
                    "                                <td class=\"p-4\">14:00</td>\n" +
                    "                                <td class=\"p-4\"><span class=\"bg-rose-50 text-rose-700 px-2 py-0.5 rounded-full font-semibold\">ANNULE</span></td>\n" +
                    "                            </tr>\n" +
                    "                        </tbody>\n" +
                    "                    </table>\n" +
                    "                </div>\n" +
                    "            </section>\n" +
                    "        </main>\n" +
                    "    </div>\n" +
                    "\n" +
                    "    <script>\n" +
                    "        let monStatusChart;\n" +
                    "        let monSpecialtyChart;\n" +
                    "\n" +
                    "        function animerCompteur(elementId, cible) {\n" +
                    "            const el = document.getElementById(elementId);\n" +
                    "            let depart = parseInt(el.innerText);\n" +
                    "            if (depart === cible) return;\n" +
                    "            let i = depart;\n" +
                    "            const interval = setInterval(() => {\n" +
                    "                i < cible ? i++ : i--;\n" +
                    "                el.innerText = i;\n" +
                    "                if (i === cible) clearInterval(interval);\n" +
                    "            }, 30);\n" +
                    "        }\n" +
                    "\n" +
                    "        function ajouterRendezVous() {\n" +
                    "            let nom = document.getElementById('inputNom').value.trim();\n" +
                    "            let prenom = document.getElementById('inputPrenom').value.trim();\n" +
                    "            let cp = document.getElementById('inputCP').value.trim();\n" +
                    "            let selectMedecin = document.getElementById('selectMedecin');\n" +
                    "            let medecin = selectMedecin.value;\n" +
                    "            let specialite = selectMedecin.options[selectMedecin.selectedIndex].getAttribute('data-specialite');\n" +
                    "            let statut = document.getElementById('selectStatut').value;\n" +
                    "            \n" +
                    "            if(nom === \"\" || prenom === \"\") {\n" +
                    "                alert(\"Veuillez saisir au moins un nom et un prénom !\");\n" +
                    "                return;\n" +
                    "            }\n" +
                    "            \n" +
                    "            nom = nom.toUpperCase();\n" +
                    "            prenom = prenom.charAt(0).toUpperCase() + prenom.slice(1).toLowerCase();\n" +
                    "            cp = cp.padStart(5, '0');\n" +
                    "            \n" +
                    "            let badgeColor = \"bg-sky-50 text-sky-700\";\n" +
                    "            if(statut === \"REALISE\") badgeColor = \"bg-emerald-50 text-emerald-700\";\n" +
                    "            if(statut === \"ANNULE\") badgeColor = \"bg-rose-50 text-rose-700\";\n" +
                    "            \n" +
                    "            let tbody = document.getElementById('tableauPatients');\n" +
                    "            let nouvelleLigne = document.createElement('tr');\n" +
                    "            nouvelleLigne.className = \"hover:bg-slate-50 transition-colors duration-150 animate-new-row\";\n" +
                    "            nouvelleLigne.innerHTML = `\n" +
                    "                <td class=\"p-4 text-slate-900 font-semibold\">${nom} ${prenom}</td>\n" +
                    "                <td class=\"p-4\"><span class=\"bg-slate-100 text-slate-600 px-2 py-0.5 rounded\">${cp}</span></td>\n" +
                    "                <td class=\"p-4\">${medecin}</td>\n" +
                    "                <td class=\"p-4 text-sky-600\">${specialite}</td>\n" +
                    "                <td class=\"p-4\">${new Date().toLocaleTimeString([], {hour: '2-digit', minute:'2-digit'})}</td>\n" +
                    "                <td class=\"p-4\"><span class=\"${badgeColor} px-2 py-0.5 rounded-full font-semibold\">${statut}</span></td>\n" +
                    "            `;\n" +
                    "            tbody.insertBefore(nouvelleLigne, tbody.firstChild);\n" +
                    "            \n" +
                    "            animerCompteur('countRdv', parseInt(document.getElementById('countRdv').innerText) + 1);\n" +
                    "            animerCompteur('countPatients', parseInt(document.getElementById('countPatients').innerText) + 1);\n" +
                    "            \n" +
                    "            if (statut === \"REALISE\") monStatusChart.data.datasets[0].data[0] += 1;\n" +
                    "            else if (statut === \"PLANIFIE\") monStatusChart.data.datasets[0].data[1] += 1;\n" +
                    "            else if (statut === \"ANNULE\") monStatusChart.data.datasets[0].data[2] += 1;\n" +
                    "            monStatusChart.update();\n" +
                    "            \n" +
                    "            if (specialite === \"Médecine Générale\") monSpecialtyChart.data.datasets[0].data[0] += 1;\n" +
                    "            else if (specialite === \"Cardiologie\") monSpecialtyChart.data.datasets[0].data[1] += 1;\n" +
                    "            else if (specialite === \"Gynécologie\") monSpecialtyChart.data.datasets[0].data[2] += 1;\n" +
                    "            monSpecialtyChart.update();\n" +
                    "            \n" +
                    "            document.getElementById('inputNom').value = \"\";\n" +
                    "            document.getElementById('inputPrenom').value = \"\";\n" +
                    "            document.getElementById('inputCP').value = \"\";\n" +
                    "        }\n" +
                    "\n" +
                    "        const ctxStatus = document.getElementById('statusChart').getContext('2d');\n" +
                    "        monStatusChart = new Chart(ctxStatus, {\n" +
                    "            type: 'doughnut',\n" +
                    "            data: {\n" +
                    "                labels: ['Réalisés', 'Planifiés', 'Annulés'],\n" +
                    "                datasets: [{\n" +
                    "                    data: [410, 182, 50],\n" +
                    "                    backgroundColor: ['#10b981', '#0ea5e9', '#f43f5e'],\n" +
                    "                    borderWidth: 3,\n" +
                    "                    borderColor: '#ffffff',\n" +
                    "                    hoverOffset: 12\n" +
                    "                }]\n" +
                    "            },\n" +
                    "            options: {\n" +
                    "                responsive: true,\n" +
                    "                maintainAspectRatio: false,\n" +
                    "                animation: { duration: 1200, easing: 'easeOutElastic' },\n" +
                    "                plugins: { legend: { position: 'bottom' } }\n" +
                    "            }\n" +
                    "        });\n" +
                    "\n" +
                    "        const ctxSpec = document.getElementById('specialtyChart').getContext('2d');\n" +
                    "        monSpecialtyChart = new Chart(ctxSpec, {\n" +
                    "            type: 'bar',\n" +
                    "            data: {\n" +
                    "                labels: ['Médecine Générale', 'Cardiologie', 'Gynécologie', 'Pédiatrie', 'Dermatologie'],\n" +
                    "                datasets: [{\n" +
                    "                    label: 'Rendez-vous',\n" +
                    "                    data: [245, 130, 112, 85, 70],\n" +
                    "                    backgroundColor: '#e0f2fe',\n" +
                    "                    hoverBackgroundColor: '#bae6fd',\n" +
                    "                    borderColor: '#0284c7',\n" +
                    "                    borderWidth: 2,\n" +
                    "                    borderRadius: 8\n" +
                    "                }]\n" +
                    "            },\n" +
                    "            options: {\n" +
                    "                responsive: true,\n" +
                    "                maintainAspectRatio: false,\n" +
                    "                animation: { duration: 1000, easing: 'easeOutBack' },\n" +
                    "                scales: { y: { beginAtZero: true } },\n" +
                    "                plugins: { legend: { display: false } }\n" +
                    "            }\n" +
                    "        });\n" +
                    "    </script>\n" +
                    "</body>\n" +
                    "</html>";

            byte[] responseBytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }
    }
}