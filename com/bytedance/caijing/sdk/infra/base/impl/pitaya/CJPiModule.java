package com.bytedance.caijing.sdk.infra.base.impl.pitaya;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.ClientDecisionCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class CJPiModule extends JSModule {
    public static final Companion Companion = new Companion(0);
    public static ClientDecisionCallback callback;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public CJPiModule(Context context) {
        super(context);
    }

    @JSMethod
    public final String getABTestValAndExposure(String abSettingKey) {
        Intrinsics.checkNotNullParameter(abSettingKey, "abSettingKey");
        try {
            ClientDecisionCallback clientDecisionCallback = callback;
            if (clientDecisionCallback != null) {
                String aBTestValAndExposure = clientDecisionCallback.getABTestValAndExposure(abSettingKey);
                if (aBTestValAndExposure != null) {
                    return aBTestValAndExposure;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.cjp1", "gabtesval2andexp6", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @JSMethod
    public final String kvStorageRead(String inputJsonString) throws JSONException {
        String strStoreStringRead;
        Intrinsics.checkNotNullParameter(inputJsonString, "inputJsonString");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(inputJsonString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                ClientDecisionCallback clientDecisionCallback = callback;
                if (clientDecisionCallback != null) {
                    Intrinsics.checkNotNull(string);
                    strStoreStringRead = clientDecisionCallback.storeStringRead(string, "");
                } else {
                    strStoreStringRead = null;
                }
                if (strStoreStringRead != null) {
                    jSONObject.put(string, strStoreStringRead);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.cjp1", "kvsto2rea", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JSMethod
    public final void kvStorageWrite(String jsonString) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    ClientDecisionCallback clientDecisionCallback = callback;
                    if (clientDecisionCallback != null) {
                        Intrinsics.checkNotNull(next);
                        clientDecisionCallback.storeStringWrite(next, obj.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.cjp1", "kvsto2wr", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.pit.cjp1", "kvsto2wr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
