package com.ss.android.ugc.aweme.miniluna.idl.share;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class OpenAnchorInfo {
    public final JSONObject linkParams;
    public final String sourceStyleId;

    public final JSONObject getLinkParams() {
        return this.linkParams;
    }

    public final String getSourceStyleId() {
        return this.sourceStyleId;
    }

    public OpenAnchorInfo() {
        this(null, null);
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_style_id", this.sourceStyleId);
        jSONObject.put("link_param", this.linkParams);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public OpenAnchorInfo(String str, JSONObject jSONObject) {
        this.sourceStyleId = str;
        this.linkParams = jSONObject;
    }
}
