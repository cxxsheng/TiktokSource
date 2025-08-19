package com.tt.miniapp.component.nativeview;

import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NativeViewRenderParams {
    public final String component;
    public final String embedId;
    public String extra;
    public int height;
    public long timestamp;
    public String url;
    public final String viewType;
    public int width;

    public final String getComponent() {
        return this.component;
    }

    public final String getEmbedId() {
        return this.embedId;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getViewType() {
        return this.viewType;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("component", this.component);
        jSONObject.put("embedId", this.embedId);
        jSONObject.put("viewType", this.viewType);
        jSONObject.put("timestamp", this.timestamp);
        jSONObject.put("width", this.width);
        jSONObject.put("height", this.height);
        jSONObject.put("url", this.url);
        jSONObject.put(MiPushMessage.KEY_EXTRA, this.extra);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public NativeViewRenderParams(String component, String embedId, String viewType, long j, int i, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.component = component;
        this.embedId = embedId;
        this.viewType = viewType;
        this.timestamp = j;
        this.width = i;
        this.height = i2;
        this.url = str;
        this.extra = str2;
    }
}
