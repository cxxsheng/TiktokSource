package ms.bd.c;

import X.C0HAL;
import X.C442270HFu;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.GlobalProxyLancet;
import java.io.File;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class u0 {

    public static abstract class a {
        public Object a(int i, int i2, long j, String str, Object obj) {
            return a(j);
        }

        public Object a(long j) {
            return null;
        }
    }

    public static Object a(int i) {
        return com.bytedance.mobsec.matrix.a.a(33554445, i, 0L, null, null);
    }

    public static Object b(int i, int i2, long j, String str, Object obj) {
        try {
            return a(i, i2, j, str, obj);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Object a(int i, int i2, long j, String str, Object obj) {
        a aVar;
        Method declaredMethod;
        String id;
        int rawOffset;
        TimeZone timeZone;
        double dDoubleValue;
        String str2;
        String strA;
        StringBuilder sb;
        String strTrim = "null";
        if (i > 268435456 && i < 268435472) {
            switch (i) {
                case 268435457:
                    return k1.a(q0.a().b());
                case 268435458:
                case 268435459:
                    return "np";
                case 268435460:
                    return w1.a("");
                case 268435461:
                    return w1.a(null);
                case 268435462:
                    return k.c();
                case 268435463:
                    Context contextB = q0.a().b();
                    JSONArray jSONArray = new JSONArray();
                    if (contextB == null) {
                        return jSONArray.toString();
                    }
                    try {
                        return f1.a() ? jSONArray.toString() : "[]";
                    } catch (Throwable unused) {
                        return "[]";
                    }
                case 268435464:
                    try {
                        f1.a();
                        String strA2 = w1.a(null);
                        String strA3 = w1.a(null);
                        strA = w1.a(null);
                        sb = new StringBuilder();
                        sb.append((strA3 == null || strA3.length() <= 0) ? "null" : strA3.trim());
                        sb.append("[<!>]");
                        if (strA2 != null && strA2.length() > 0) {
                            strTrim = strA2.trim();
                        }
                        sb.append(strTrim);
                        sb.append("[<!>]");
                    } catch (Throwable unused2) {
                        String strA4 = w1.a(null);
                        String strA5 = w1.a(null);
                        strA = w1.a(null);
                        sb = new StringBuilder();
                        sb.append((strA5 == null || strA5.length() <= 0) ? "null" : strA5.trim());
                        sb.append("[<!>]");
                        if (strA4 != null && strA4.length() > 0) {
                            strTrim = strA4.trim();
                        }
                        sb.append(strTrim);
                        sb.append("[<!>]");
                        if (strA == null || strA.length() <= 0) {
                        }
                    }
                    String strTrim2 = (strA == null || strA.length() <= 0) ? "0" : strA.trim();
                    sb.append(strTrim2);
                    sb.append("[<!>]");
                    return sb.toString().trim();
                case 268435465:
                    return l1.a(q0.a().b());
                case 268435466:
                default:
                    return null;
                case 268435467:
                    c1.a(q0.a().b());
                    return null;
                case 268435468:
                    return c1.a(q0.a().b()).a();
                case 268435469:
                    return l1.b(q0.a().b());
                case 268435470:
                    return Long.valueOf(C0HAL.LIZ);
                case 268435471:
                    return Long.valueOf(C0HAL.LIZIZ);
            }
        }
        int i3 = v0.c;
        if ((i > 65536 && i < 65545) || (i > 196608 && i < 196612) || (i > 131072 && i < 131075)) {
            return v0.a(i, i2, j, str, obj);
        }
        if (!((i > 16777216 && i < 16777279) || (i > 33554432 && i < 33554435))) {
            return null;
        }
        if (i == 16777228) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(q0.a().b()), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ad8f4c", new byte[]{62, 107, 88, 22, 10, 96, 99}));
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        }
        if (i == 16777278) {
            return l0.b();
        }
        if (i == 33554433) {
            aVar = com.bytedance.mobsec.metasec.core.d.LIZ;
        } else {
            if (i != 33554434) {
                switch (i) {
                    case 16777217:
                        Context contextB2 = q0.a().b();
                        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(contextB2.getPackageManager(), contextB2.getPackageName(), 0);
                        String str3 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir;
                        return str3 == null ? applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.publicSourceDir : str3;
                    case 16777218:
                        Context contextB3 = q0.a().b();
                        PackageManager packageManager = contextB3.getPackageManager();
                        String packageName = contextB3.getPackageName();
                        if (str != null && !str.isEmpty()) {
                            packageName = str;
                        }
                        Signature[] signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, packageName, 64).signatures;
                        if (signatureArr != null && signatureArr.length > 0) {
                            return signatureArr[0].toByteArray();
                        }
                        return null;
                    case 16777219:
                        Context contextB4 = q0.a().b();
                        JSONArray jSONArray2 = new JSONArray();
                        Object systemService = contextB4.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "dd846d", new byte[]{116, 101, 72, 69, 26, 96, 110, 71, 96, 104, 124, 114, 82}));
                        if (systemService != null) {
                            try {
                                declaredMethod = systemService.getClass().getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "aed53a", new byte[]{119, 98, 3, 104, 2, 101, 118, 69, 57, 105, 117, 99, 54, 66, 15, 115, 113, 87, 60, 103, 121, 107, 30, 85, 21, 69, 103, 86, 35, 108, 115, 98, 59, 72, 31, 98}), new Class[0]);
                            } catch (Throwable unused3) {
                            }
                            List<AccessibilityServiceInfo> list = declaredMethod != null ? (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, systemService, new Object[0]) : null;
                            if (list != null && list.size() != 0) {
                                for (AccessibilityServiceInfo accessibilityServiceInfo : list) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8eae8b", new byte[]{44, 113}), accessibilityServiceInfo.eventTypes);
                                        jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "343fe9", new byte[]{43, 50}), accessibilityServiceInfo.getId());
                                        jSONArray2.put(jSONObject);
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                        return jSONArray2.toString();
                    default:
                        switch (i) {
                            case 16777221:
                                return r.a(q0.a().b());
                            case 16777222:
                                Context contextB5 = q0.a().b();
                                try {
                                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(new String(a0.a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d2e79b", new byte[]{35, 99, 64, 69, 80, 113, 53, 22, 98, 54, 35, 53, 64, 23, 81, 39, 49, 21, 98, 62, 35, 100, 68, 70, 80, 44, 49, 22, 99, 51, 35, 101, 65, 17, 80, 112, 49, 66, 98, 100, 39, 53, 64, 69, 81, 38, 53, 22, 97, 55, 35, 54, 65, 20, 80, 32, 48, 65, 97, 55, 34, 98, 64, 69, 80, 35, 49, 74, 98, 100, 35, 101}))));
                                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(Context.class).newInstance(contextB5);
                                    Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(new String(a0.a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bc7dfd", new byte[]{37, 54, 18, 69, 14, 39, 53, 19, 49, 98, 37, 52, 19, 66, 15, 34, 55, 21, 48, 97, 38, 49, 18, 22, 14, 36, 55, 23, 49, 102}))), String.class);
                                    declaredMethod2.setAccessible(true);
                                    dDoubleValue = ((Double) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objNewInstance, new Object[]{new String(a0.a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7dda46", new byte[]{112, 52, 65, 68, 92, 117, 99, 17, 99, 100, 113, 52, 64, 76, 89, 36, 98, 22, 99, 96, 113, 54, 65, 68, 93, 114, 98, 28, 98, 101, 113, 63})))})).doubleValue();
                                } catch (Throwable unused5) {
                                    dDoubleValue = 0.0d;
                                }
                                return Integer.toString((int) dDoubleValue);
                            case 16777223:
                                return Integer.valueOf(f.a(q0.a().b()));
                            case 16777224:
                                return v.a(q0.a().b());
                            case 16777225:
                                try {
                                    timeZone = TimeZone.getDefault();
                                    id = timeZone.getID();
                                } catch (Throwable unused6) {
                                    id = null;
                                }
                                try {
                                    rawOffset = ((timeZone.getRawOffset() / 60) / 60) / 1000;
                                } catch (Throwable unused7) {
                                    rawOffset = 0;
                                    return id + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "18da13", new byte[]{108})) + rawOffset;
                                }
                                return id + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "18da13", new byte[]{108})) + rawOffset;
                            case 16777226:
                                try {
                                    Locale locale = q0.a().b().getResources().getConfiguration().locale;
                                    str2 = locale.getLanguage() + ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "86eb51", new byte[]{22})) + locale.getCountry();
                                } catch (Throwable unused8) {
                                    str2 = null;
                                }
                                return w1.a(str2);
                            default:
                                switch (i) {
                                    case 16777232:
                                        return Integer.valueOf(e.b(q0.a().b()));
                                    case 16777233:
                                        return e.c(q0.a().b());
                                    case 16777234:
                                        return com.bytedance.mobsec.metasec.core.d.LIZJ();
                                    case 16777235:
                                        return com.bytedance.mobsec.metasec.core.d.LJJIFFI();
                                    default:
                                        switch (i) {
                                            case 16777238:
                                                return com.bytedance.mobsec.metasec.core.d.LJIJI();
                                            case 16777239:
                                                return com.bytedance.mobsec.metasec.core.d.LJIILIIL();
                                            case 16777240:
                                                com.bytedance.mobsec.metasec.core.d.LJFF(str, (String[]) obj);
                                                return null;
                                            case 16777241:
                                                com.bytedance.mobsec.metasec.core.d.LJJIII();
                                                return null;
                                            case 16777242:
                                                return com.bytedance.mobsec.metasec.core.d.LJIILL();
                                            case 16777243:
                                                return j1.a();
                                            case 16777244:
                                                return com.bytedance.mobsec.metasec.core.d.LJIILLIIL();
                                            case 16777245:
                                                return com.bytedance.mobsec.metasec.core.d.LJJIIJ();
                                            case 16777246:
                                                com.bytedance.mobsec.metasec.core.d.LJIILJJIL();
                                                return null;
                                            case 16777247:
                                                return com.bytedance.mobsec.metasec.core.d.LJIIIZ();
                                            case 16777248:
                                                return com.bytedance.mobsec.metasec.core.d.LJIIJJI();
                                            case 16777249:
                                                return com.bytedance.mobsec.metasec.core.d.LJIIL();
                                            case 16777250:
                                                return com.bytedance.mobsec.metasec.core.d.LJ(str, (String) obj);
                                            case 16777251:
                                                com.bytedance.mobsec.metasec.core.d.LJIIIIZZ(str, (String) obj);
                                                return null;
                                            case 16777252:
                                                return com.bytedance.mobsec.metasec.core.d.LJJIIZ();
                                            case 16777253:
                                                return UUID.randomUUID().toString();
                                            case 16777254:
                                                return com.bytedance.mobsec.metasec.core.d.LJIJJLI();
                                            case 16777255:
                                                return com.bytedance.mobsec.metasec.core.d.LJIJJ();
                                            case 16777256:
                                                return com.bytedance.mobsec.metasec.core.d.LJJIIZI();
                                            case 16777257:
                                                return com.bytedance.mobsec.metasec.core.d.LJJII();
                                            case 16777258:
                                                return com.bytedance.mobsec.metasec.core.d.LIZIZ(str);
                                            case 16777259:
                                                return com.bytedance.mobsec.metasec.core.d.LJIJ();
                                            case 16777260:
                                                return com.bytedance.mobsec.metasec.core.d.LJI();
                                            case 16777261:
                                                return com.bytedance.mobsec.metasec.core.d.LIZ();
                                            case 16777262:
                                                return n.a();
                                            case 16777263:
                                                return com.bytedance.mobsec.metasec.core.d.LIZLLL(j, i2, (Object[]) obj);
                                            case 16777264:
                                                return com.bytedance.mobsec.metasec.core.d.LJJIIJZLJL();
                                            case 16777265:
                                                return "";
                                            case 16777266:
                                                return j.b();
                                            case 16777267:
                                                return com.bytedance.mobsec.metasec.core.d.LJIL();
                                            case 16777268:
                                                return x.a();
                                            case 16777269:
                                                return t1.a();
                                            case 16777270:
                                                return com.bytedance.mobsec.metasec.core.d.LJII(str);
                                            case 16777271:
                                                return Boolean.valueOf(g.a(str));
                                            case 16777272:
                                                return com.bytedance.mobsec.metasec.core.d.LJJIJ();
                                            case 16777273:
                                                return com.bytedance.mobsec.metasec.core.d.LJIIZILJ();
                                            case 16777274:
                                                return String.valueOf(C442270HFu.LIZ);
                                            case 16777275:
                                                return com.bytedance.mobsec.metasec.core.d.LJJI();
                                            case 16777276:
                                                return com.bytedance.mobsec.metasec.core.d.LJJ();
                                            default:
                                                return null;
                                        }
                                }
                        }
                }
            }
            aVar = com.bytedance.mobsec.metasec.core.d.LIZIZ;
        }
        return aVar.a(i, i2, j, str, obj);
    }
}
