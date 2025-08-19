package com.bytedance.pitaya.api.feature.store;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class PTYFeatureProducer implements ReflectionCall {
    public abstract JSONObject getDictFeature(String str, JSONObject jSONObject);

    public abstract String getGroupName();

    public abstract float getNumericFeature(String str, JSONObject jSONObject);

    public abstract JSONArray getSeqFeature(String str, JSONObject jSONObject);

    public abstract String getStringFeature(String str, JSONObject jSONObject);

    private final float getNumericFeature(String str, String str2) {
        JSONObject jSONObject = null;
        try {
            if (str2.length() != 0) {
                jSONObject = new JSONObject(str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.api.fea.sto.PTYFeatureProducer", "gnum3fea", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return getNumericFeature(str, jSONObject);
    }

    private final String getDictFeature(String str, String str2) {
        JSONObject jSONObject;
        boolean z;
        try {
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.api.fea.sto.PTYFeatureProducer", "gdicfea", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!z) {
            jSONObject = new JSONObject(str2);
        } else {
            jSONObject = null;
        }
        JSONObject dictFeature = getDictFeature(str, jSONObject);
        if (dictFeature == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(dictFeature);
    }

    private final String getSeqFeature(String str, String str2) {
        JSONObject jSONObject;
        boolean z;
        try {
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.api.fea.sto.PTYFeatureProducer", "gseq1fea", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!z) {
            jSONObject = new JSONObject(str2);
        } else {
            jSONObject = null;
        }
        JSONArray seqFeature = getSeqFeature(str, jSONObject);
        if (seqFeature == null) {
            return null;
        }
        return seqFeature.toString();
    }

    private final String getStringFeature(String str, String str2) {
        boolean z;
        JSONObject jSONObject = null;
        try {
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                jSONObject = new JSONObject(str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.api.fea.sto.PTYFeatureProducer", "gstrfea", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return getStringFeature(str, jSONObject);
    }
}
