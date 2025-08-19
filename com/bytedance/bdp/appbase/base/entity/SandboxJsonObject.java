package com.bytedance.bdp.appbase.base.entity;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SandboxJsonObject {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final JSONObject toJson() {
        return this.LIZIZ;
    }

    public SandboxJsonObject() {
        this.LIZ = "SandboxJsonObject";
        this.LIZIZ = new JSONObject();
    }

    public final Iterator<String> keys() {
        Iterator<String> itKeys = this.LIZIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "mJsonObject.keys()");
        return itKeys;
    }

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJson());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.opt(key);
    }

    public final boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.optBoolean(key);
    }

    public final Object remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.remove(key);
    }

    public SandboxJsonObject(JSONObject jSONObject) {
        this.LIZ = "SandboxJsonObject";
        this.LIZIZ = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strOptString = this.LIZIZ.optString(key);
        Intrinsics.checkNotNullExpressionValue(strOptString, "mJsonObject.optString(key)");
        return strOptString;
    }

    public SandboxJsonObject(String str) {
        JSONObject jSONObject;
        this.LIZ = "SandboxJsonObject";
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ent1.san2", "<i", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(this.LIZ, e);
            jSONObject = new JSONObject();
        }
        this.LIZIZ = jSONObject;
    }

    public final Number getNumber(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = this.LIZIZ.opt(key);
        if (objOpt == null) {
            objOpt = 0;
        }
        if (!(objOpt instanceof Number)) {
            return 0;
        }
        return (Number) objOpt;
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.optBoolean(key, z);
    }

    public final Number getNumber(String key, Number fallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Object objOpt = this.LIZIZ.opt(key);
        if (objOpt == null) {
            objOpt = fallback;
        }
        if (objOpt instanceof Number) {
            return (Number) objOpt;
        }
        return fallback;
    }

    public final String getString(String key, String fallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        String strOptString = this.LIZIZ.optString(key, fallback);
        Intrinsics.checkNotNullExpressionValue(strOptString, "mJsonObject.optString(key, fallback)");
        return strOptString;
    }

    public final SandboxJsonObject put(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.LIZIZ.put(key, obj);
            return this;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ent1.san2", "pu", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e(this.LIZ, e);
            return this;
        }
    }
}
