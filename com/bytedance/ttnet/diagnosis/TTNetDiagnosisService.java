package com.bytedance.ttnet.diagnosis;

import X.C1A5E;
import X.C2374671Hqo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class TTNetDiagnosisService {
    public static final Map<Integer, String> sTypeStringMap;

    public static C1A5E getCronetHttpClient() {
        if (HttpClient.isCronetClientEnable()) {
            return C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext());
        }
        throw new UnsupportedOperationException("Cronet is not enabled");
    }

    static {
        HashMap map = new HashMap();
        sTypeStringMap = map;
        map.put(0, "DNS_RESOLVE_TARGET");
        map.put(1, "RACE_TARGETS");
        map.put(2, "ACCELERATE_TARGET");
        map.put(3, "DIAGNOSE_TARGET");
        map.put(4, "DIAGNOSE_V2_TARGET");
        map.put(5, "RAW_DETECT_TARGETS");
    }

    public static String requestTypeToString(int i) {
        return sTypeStringMap.get(Integer.valueOf(i));
    }

    public static boolean isOneTargetRequestType(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    if (i != 5) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Illegal request type: ");
                        sb.append(i);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static void reportUserLog(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                if (getCronetHttpClient() != null) {
                    C1A5E.LIZ();
                    C1A5E.LIZJ.reportNetDiagnosisUserLog(str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.diagnosis.TTNetDiagnosisService", "reportUserLog", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean isValidNetDetect(int i, long j) {
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    return true;
                }
                if (i != 5) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Illegal request type: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                if (j == 1 || j == 2 || j == 64) {
                    return true;
                }
                return false;
            }
        }
        if (((-1) & j) != 0 && (j & 0) == 0) {
            return true;
        }
        return false;
    }

    public static IDiagnosisRequest createRequest(int i, String str, int i2, int i3) {
        return createRequest(i, str, i2, 0, i3);
    }

    public static IDiagnosisRequest createRequest(int i, List<String> list, int i2, int i3) {
        if (!isOneTargetRequestType(i)) {
            if (isValidNetDetect(i, i2)) {
                if (i != 1 && i != 5) {
                    return null;
                }
                return new C2374671Hqo(i, i2, 0, i3, list);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal netDetectType: ");
            sb.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Type ");
        sb2.append(requestTypeToString(i));
        sb2.append(" of request should be created with only one target.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static IDiagnosisRequest createRequest(int i, String str, int i2, int i3, int i4) {
        if (isOneTargetRequestType(i)) {
            if (isValidNetDetect(i, i2)) {
                if (i != 0 && i != 2 && i != 3 && i != 4) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                return new C2374671Hqo(i, i2, i3, i4, arrayList);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal netDetectType: ");
            sb.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Type ");
        sb2.append(requestTypeToString(i));
        sb2.append(" of request should be created with multiple targets.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
