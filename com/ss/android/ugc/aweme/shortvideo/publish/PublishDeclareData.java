package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes11.dex */
public final class PublishDeclareData {

    @SerializedName("annotation_floor")
    public String annotationFloor;

    @SerializedName("button_text_cancel")
    public String btnCancel;

    @SerializedName("button_text_submit")
    public String btnSubmit;

    @SerializedName("default_display_url")
    public String defaultPic;

    @SerializedName("foreword")
    public String foreword;

    @SerializedName("options")
    public List<PublishDeclareOption> options;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getAnnotationFloor() {
        return this.annotationFloor;
    }

    public final String getBtnCancel() {
        return this.btnCancel;
    }

    public final String getBtnSubmit() {
        return this.btnSubmit;
    }

    public final String getDefaultPic() {
        return this.defaultPic;
    }

    public final String getForeword() {
        return this.foreword;
    }

    public final List<PublishDeclareOption> getOptions() {
        return this.options;
    }

    public final String getTitle() {
        return this.title;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishDeclareData(title=");
        sb.append(this.title);
        sb.append(", defaultPic=");
        sb.append(this.defaultPic);
        sb.append(", foreword=");
        sb.append(this.foreword);
        sb.append(", options=");
        sb.append(this.options);
        sb.append(", btnSubmit=");
        sb.append(this.btnSubmit);
        sb.append(", btnCancel=");
        sb.append(this.btnCancel);
        sb.append(", annotationFloor=");
        sb.append(this.annotationFloor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAnnotationFloor(String str) {
        this.annotationFloor = str;
    }

    public final void setBtnCancel(String str) {
        this.btnCancel = str;
    }

    public final void setBtnSubmit(String str) {
        this.btnSubmit = str;
    }

    public final void setDefaultPic(String str) {
        this.defaultPic = str;
    }

    public final void setForeword(String str) {
        this.foreword = str;
    }

    public final void setOptions(List<PublishDeclareOption> list) {
        this.options = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
