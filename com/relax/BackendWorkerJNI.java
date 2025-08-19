package com.relax;

import X.C14RY;
import X.C1780420wK5;
import X.C2380301Hzt;
import X.InterfaceC2380271Hzq;
import X.InterfaceC2380311Hzu;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.embedding.LLog;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class BackendWorkerJNI {
    public long LIZ;
    public long LIZIZ;
    public InterfaceC2380271Hzq LIZJ;
    public final boolean LIZLLL;

    private native byte[] nativeCallRTSFunction(long j, String str, Object obj);

    private native void nativeFireEvent(long j, String str, byte[] bArr);

    private native long nativeGetRawWorker(long j);

    private native long nativeInitWorker(BackendWorkerJNI backendWorkerJNI);

    private native boolean nativeLoadBytecode(long j, byte[] bArr, String str);

    private native boolean nativeLoadFile(long j, byte[] bArr, String str);

    private native boolean nativeLoadScript(long j, String str, String str2);

    private native void nativeOnDestroy(long j);

    private native void nativeSetExtraLibDir(long j, String str);

    private native void nativeSetGlobalProps(long j, Object obj);

    public final void LJI() {
        nativeOnDestroy(this.LIZ);
    }

    public BackendWorkerJNI() {
        long jNativeInitWorker = nativeInitWorker(this);
        this.LIZ = jNativeInitWorker;
        this.LIZIZ = nativeGetRawWorker(jNativeInitWorker);
    }

    public BackendWorkerJNI(int i) {
        this.LIZLLL = true;
    }

    public final void LJII(ByteBuffer byteBuffer) {
        nativeSetGlobalProps(this.LIZ, byteBuffer);
    }

    public final void LIZIZ(long j) {
        if (this.LIZLLL) {
            this.LIZ = j;
            this.LIZIZ = nativeGetRawWorker(j);
        }
    }

    public void onReceivedError(ByteBuffer byteBuffer) {
        final int iIntValue;
        final String str;
        String str2;
        InterfaceC2380311Hzu interfaceC2380311Hzu;
        if (this.LIZJ != null) {
            Map map = (Map) C1780420wK5.LIZ(byteBuffer);
            final Map map2 = new HashMap();
            if (map.containsKey("code")) {
                iIntValue = ((Integer) map.get("code")).intValue();
            } else {
                iIntValue = 0;
            }
            final String str3 = "";
            if (!map.containsKey("msg")) {
                str = "";
            } else {
                str = (String) map.get("msg");
            }
            if (!map.containsKey("stack")) {
                str2 = "";
            } else {
                str2 = (String) map.get("stack");
            }
            if (map.containsKey("level")) {
                str3 = (String) map.get("level");
            }
            if (map.containsKey("type")) {
                ((Integer) map.get("type")).intValue();
            }
            if (map.containsKey("custom_info")) {
                map2 = (Map) map.get("custom_info");
            }
            new Object(str, iIntValue, str3, map2) { // from class: X.01p9
                public final int LIZ;
                public String LIZIZ;
                public final String LIZJ;
                public final String LIZLLL;
                public String LJ;
                public final Map<String, Object> LJFF;

                public final String toString() throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"code\": ");
                    sb.append(this.LIZ);
                    sb.append(",\"msg\":");
                    String str4 = "";
                    if (TextUtils.isEmpty(this.LIZIZ) && !TextUtils.isEmpty(this.LIZJ)) {
                        JSONObject jSONObject = new JSONObject();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        try {
                            jSONObject.put("error_code", this.LIZ);
                            LIZIZ(jSONObject, "url", null);
                            LIZIZ(jSONObject, "error", this.LIZJ);
                            LIZIZ(jSONObject, "card_version", null);
                            LIZIZ(jSONObject, "level", this.LIZLLL);
                            LIZIZ(jSONObject, "error_stack", this.LJ);
                            LIZ(jSONObject, this.LJFF);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } catch (JSONException e) {
                            LLog.e(e.getMessage());
                        }
                        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                    String str5 = this.LIZIZ;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    sb.append(str4);
                    sb.append("}");
                    return StringBuilderCache.release(sb);
                }

                public static void LIZ(JSONObject jSONObject, Map<String, Object> map3) throws JSONException {
                    if (map3 != null && !map3.isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry<String, Object> entry : map3.entrySet()) {
                            if (entry.getKey().startsWith("relax_context_")) {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            } else {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("context", jSONObject2);
                        }
                    }
                }

                public static void LIZIZ(JSONObject jSONObject, String str4, String str5) throws JSONException {
                    if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str4)) {
                        jSONObject.put(str4, str5);
                    }
                }

                {
                    this.LIZ = iIntValue;
                    this.LIZJ = str;
                    this.LIZLLL = str3;
                    this.LJFF = map2;
                }
            };
            TextUtils.isEmpty(str2);
            C14RY c14ry = ((C2380301Hzt) this.LIZJ).LIZ.f;
            if (c14ry != null && (interfaceC2380311Hzu = c14ry.LIZ) != null) {
                interfaceC2380311Hzu.LIZJ();
            }
        }
    }

    public final byte[] LIZ(String str, ByteBuffer byteBuffer) {
        return nativeCallRTSFunction(this.LIZ, str, byteBuffer);
    }

    public final void LIZJ(String str, byte[] bArr) {
        nativeFireEvent(this.LIZ, str, bArr);
    }

    public final boolean LIZLLL(byte[] bArr, String str) {
        return nativeLoadBytecode(this.LIZ, bArr, str);
    }

    public final boolean LJ(byte[] bArr, String str) {
        return nativeLoadFile(this.LIZ, bArr, str);
    }

    public final boolean LJFF(String str, String str2) {
        return nativeLoadScript(this.LIZ, str, str2);
    }
}
