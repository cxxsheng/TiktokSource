package com.loc;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;

/* loaded from: classes41.dex */
public final class as {
    public static volatile ar a;
    public static Properties b;

    public static ar a() {
        if (a == null) {
            synchronized (as.class) {
                if (a == null) {
                    try {
                        ar arVarA = a(Build.MANUFACTURER);
                        if ("".equals(arVarA.a())) {
                            Iterator it = Arrays.asList(ar.MIUI.a(), ar.Flyme.a(), ar.RH.a(), ar.ColorOS.a(), ar.FuntouchOS.a(), ar.SmartisanOS.a(), ar.AmigoOS.a(), ar.Sense.a(), ar.LG.a(), ar.Google.a(), ar.NubiaUI.a()).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arVarA = ar.Other;
                                    break;
                                }
                                arVarA = a((String) it.next());
                                if (!"".equals(arVarA.a())) {
                                    break;
                                }
                            }
                        }
                        a = arVarA;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return a;
    }

    public static ar a(String str) {
        if (str == null || str.length() <= 0) {
            return ar.Other;
        }
        ar arVar = ar.MIUI;
        if (!str.equalsIgnoreCase(arVar.a())) {
            ar arVar2 = ar.Flyme;
            if (!str.equalsIgnoreCase(arVar2.a())) {
                ar arVar3 = ar.RH;
                if (!str.equalsIgnoreCase(arVar3.a())) {
                    ar arVar4 = ar.ColorOS;
                    if (!str.equalsIgnoreCase(arVar4.a())) {
                        ar arVar5 = ar.FuntouchOS;
                        if (!str.equalsIgnoreCase(arVar5.a())) {
                            ar arVar6 = ar.SmartisanOS;
                            if (!str.equalsIgnoreCase(arVar6.a())) {
                                ar arVar7 = ar.AmigoOS;
                                if (!str.equalsIgnoreCase(arVar7.a())) {
                                    ar arVar8 = ar.EUI;
                                    if (!str.equalsIgnoreCase(arVar8.a())) {
                                        ar arVar9 = ar.Sense;
                                        if (!str.equalsIgnoreCase(arVar9.a())) {
                                            ar arVar10 = ar.LG;
                                            if (!str.equalsIgnoreCase(arVar10.a())) {
                                                ar arVar11 = ar.Google;
                                                if (!str.equalsIgnoreCase(arVar11.a())) {
                                                    ar arVar12 = ar.NubiaUI;
                                                    if (str.equalsIgnoreCase(arVar12.a()) && l(arVar12)) {
                                                        return arVar12;
                                                    }
                                                } else if (k(arVar11)) {
                                                    return arVar11;
                                                }
                                            } else if (j(arVar10)) {
                                                return arVar10;
                                            }
                                        } else if (i(arVar9)) {
                                            return arVar9;
                                        }
                                    } else if (h(arVar8)) {
                                        return arVar8;
                                    }
                                } else if (g(arVar7)) {
                                    return arVar7;
                                }
                            } else if (f(arVar6)) {
                                return arVar6;
                            }
                        } else if (e(arVar5)) {
                            return arVar5;
                        }
                    } else if (d(arVar4)) {
                        return arVar4;
                    }
                } else if (c(arVar3)) {
                    return arVar3;
                }
            } else if (b(arVar2)) {
                return arVar2;
            }
        } else if (a(arVar)) {
            return arVar;
        }
        return ar.Other;
    }

    public static void a(ar arVar, String str) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                arVar.a(strGroup);
                arVar.a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean a(ar arVar) {
        if (TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            return false;
        }
        String strB = b("ro.build.version.incremental");
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static String b(String str) {
        Properties properties = b;
        String property = properties != null ? properties.getProperty(O.C("[", str, "]"), null) : null;
        return TextUtils.isEmpty(property) ? c(str) : property.replace("[", "").replace("]", "");
    }

    public static boolean b(ar arVar) {
        String strB = b("ro.flyme.published");
        String strB2 = b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2)) {
            return false;
        }
        String strB3 = b("ro.build.display.id");
        a(arVar, strB3);
        arVar.b(strB3);
        return true;
    }

    public static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean c(ar arVar) {
        String strB = b("ro.build.version.emui");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean d(ar arVar) {
        String strB = b("ro.build.version.opporom");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean e(ar arVar) {
        String strB = b("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean f(ar arVar) {
        String strB = b("ro.smartisan.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean g(ar arVar) {
        String strB = b("ro.build.display.id");
        if (TextUtils.isEmpty(strB) || !strB.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean h(ar arVar) {
        String strB = b("ro.letv.release.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean i(ar arVar) {
        String strB = b("ro.build.sense.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean j(ar arVar) {
        String strB = b("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }

    public static boolean k(ar arVar) {
        if (!"android-google".equals(b("ro.com.google.clientidbase"))) {
            return false;
        }
        String strB = b("ro.build.version.release");
        arVar.a(Build.VERSION.SDK_INT);
        arVar.b(strB);
        return true;
    }

    public static boolean l(ar arVar) {
        String strB = b("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(arVar, strB);
        arVar.b(strB);
        return true;
    }
}
