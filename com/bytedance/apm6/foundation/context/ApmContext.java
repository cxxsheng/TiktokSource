package com.bytedance.apm6.foundation.context;

import X.C1283360jON;
import X.C1284000jPP;
import X.C1284340jPx;
import X.C1284350jPy;
import X.InterfaceC1284020jPR;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmContext extends C1284350jPy {
    public static InterfaceC1284020jPR LIZJ = null;
    public static String LIZLLL = null;
    public static Boolean LJ = null;
    public static String LJFF = null;
    public static int LJI = -1;
    public static String LJII = null;
    public static int LJIIIIZZ = -1;
    public static String LJIIIZ = null;
    public static String LJIIJ = null;
    public static long LJIIJJI = -1;
    public static long LJIIL = 0;
    public static int LJIILIIL = -1;
    public static JSONObject LJIILJJIL = null;
    public static Map<String, String> LJIILL = null;
    public static long LJIILLIIL = -1;

    public static int getAid() {
        LIZJ.getClass();
        C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
        if (params != null) {
            return params.LIZ;
        }
        return 0;
    }

    public static String getDeviceId() {
        LIZJ.getClass();
        C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
        if (params != null) {
            return params.LIZIZ;
        }
        return null;
    }

    public static long LIZIZ() {
        if (LJIIL <= 0) {
            LJIIL = System.currentTimeMillis();
        }
        return LJIIL;
    }

    public static long LJI() {
        LIZJ.getClass();
        if (com.bytedance.apm.ApmContext.getParams() != null && com.bytedance.apm.ApmContext.getDynamicParams() != null) {
            return com.bytedance.apm.ApmContext.getDynamicParams().getUid();
        }
        return 0L;
    }

    public static String getCurrentProcessName() {
        if (LIZLLL == null) {
            synchronized (ApmContext.class) {
                if (LIZLLL == null) {
                    ((C1284000jPP) LIZJ).getClass();
                    LIZLLL = com.bytedance.apm.ApmContext.getCurrentProcessName();
                }
            }
        }
        return LIZLLL;
    }

    public static String getSessionId() {
        LIZJ.getClass();
        if (com.bytedance.apm.ApmContext.getParams() != null && com.bytedance.apm.ApmContext.getDynamicParams() != null) {
            return com.bytedance.apm.ApmContext.getDynamicParams().getSessionId();
        }
        return null;
    }

    public static long getStartId() {
        if (LJIIJJI < 0) {
            LJIIJJI = System.currentTimeMillis();
        }
        return LJIIJJI;
    }

    public static String LIZJ() {
        int i;
        if (LJIILIIL == -1) {
            synchronized (ApmContext.class) {
                if (LJIILIIL == -1) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        i = params.LJFF;
                    } else {
                        i = 0;
                    }
                    LJIILIIL = i;
                }
            }
        }
        return String.valueOf(LJIILIIL);
    }

    public static String LIZLLL() {
        String str;
        if (TextUtils.isEmpty(LJIIJ)) {
            synchronized (ApmContext.class) {
                if (TextUtils.isEmpty(LJIIJ)) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        str = params.LJII;
                    } else {
                        str = null;
                    }
                    LJIIJ = str;
                }
            }
        }
        return LJIIJ;
    }

    public static JSONObject LJ() {
        JSONObject jSONObject;
        if (LJIILJJIL == null) {
            synchronized (ApmContext.class) {
                if (LJIILJJIL == null) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        jSONObject = params.LJIIIIZZ;
                    } else {
                        jSONObject = null;
                    }
                    LJIILJJIL = jSONObject;
                }
            }
        }
        return LJIILJJIL;
    }

    public static int LJII() {
        int i;
        if (LJIIIIZZ == -1) {
            synchronized (ApmContext.class) {
                if (LJIIIIZZ == -1) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        i = params.LIZLLL;
                    } else {
                        i = 0;
                    }
                    LJIIIIZZ = i;
                }
            }
        }
        return LJIIIIZZ;
    }

    public static boolean LJIIIIZZ() {
        boolean z;
        if (LJ == null) {
            synchronized (ApmContext.class) {
                if (LJ == null) {
                    String currentProcessName = getCurrentProcessName();
                    if (currentProcessName != null) {
                        if (currentProcessName.contains(Constants.COLON_SEPARATOR)) {
                            LJ = Boolean.FALSE;
                        } else {
                            if (currentProcessName.equals(C1284350jPy.LIZIZ.getPackageName())) {
                                z = true;
                            }
                            LJ = Boolean.valueOf(z);
                        }
                    }
                    z = false;
                    LJ = Boolean.valueOf(z);
                }
            }
        }
        return LJ.booleanValue();
    }

    public static String getAppVersion() {
        String str;
        if (TextUtils.isEmpty(LJIIIZ)) {
            synchronized (ApmContext.class) {
                if (TextUtils.isEmpty(LJIIIZ)) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        str = params.LJI;
                    } else {
                        str = null;
                    }
                    LJIIIZ = str;
                }
            }
        }
        return LJIIIZ;
    }

    public static String getChannel() {
        String str;
        if (LJFF == null) {
            synchronized (ApmContext.class) {
                if (LJFF == null) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        str = params.LIZJ;
                    } else {
                        str = null;
                    }
                    LJFF = str;
                }
            }
        }
        return LJFF;
    }

    public static int getUpdateVersionCode() {
        int i;
        if (LJI == -1) {
            synchronized (ApmContext.class) {
                if (LJI == -1) {
                    ((C1284000jPP) LIZJ).getClass();
                    C1284340jPx params = com.bytedance.apm.ApmContext.getParams();
                    if (params != null) {
                        i = params.LIZLLL;
                    } else {
                        i = 0;
                    }
                    LJI = i;
                }
            }
        }
        return LJI;
    }

    public static Map<String, String> LJFF() {
        if (LJIILL == null) {
            HashMap map = new HashMap();
            LJIILL = map;
            map.put("aid", String.valueOf(getAid()));
            LJIILL.put("os", "Android");
            LJIILL.put("device_platform", "android");
            LJIILL.put("os_api", Build.VERSION.SDK_INT + "");
            LJIILL.put("update_version_code", String.valueOf(getUpdateVersionCode()));
            LJIILL.put("version_code", getAppVersion());
            LJIILL.put("channel", getChannel());
            LJIILL.put("device_model", Build.MODEL);
            LJIILL.put("device_brand", Build.BRAND);
        }
        LJIILL.put("device_id", getDeviceId());
        if (C1284350jPy.LIZ()) {
            LJIILL.put("_log_level", "debug");
        }
        try {
            ((C1284000jPP) LIZJ).getClass();
            Map<String, String> paramsExtras = com.bytedance.apm.ApmContext.getParamsExtras();
            if (paramsExtras != null && paramsExtras.size() > 0) {
                for (Map.Entry<String, String> entry : paramsExtras.entrySet()) {
                    LJIILL.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.fou.con5.ApmContext", "getUrlParams", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return LJIILL;
    }

    public static HttpResponse doPost(String str, Map<String, String> map, byte[] bArr) {
        return ((IHttpService) C1283360jON.LIZ(IHttpService.class)).doPost(str, bArr, map);
    }
}
