package com.bytedance.android.shopping.store.slicecard.dto;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class SliceTemplate implements Serializable {
    public transient SlcElement a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("name")
    public String name;

    @SerializedName("predict_height")
    public double predictHeight;

    @SerializedName("span_size")
    public Integer spanSize;

    @SerializedName("type")
    public int type = SliceTemplateType.GECKO.getType();

    @SerializedName("url")
    public String url;

    @SerializedName("version")
    public String version;

    public final String getContent() {
        return this.content;
    }

    public final String getName() {
        return this.name;
    }

    public final double getPredictHeight() {
        return this.predictHeight;
    }

    public final SlcElement getSlcElement() {
        return this.a;
    }

    public final Integer getSpanSize() {
        return this.spanSize;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPredictHeight(double d) {
        this.predictHeight = d;
    }

    public final void setSlcElement(SlcElement slcElement) {
        this.a = slcElement;
    }

    public final void setSpanSize(Integer num) {
        this.spanSize = num;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
