package com.ss.android.ugc.aweme.qrcode.experiments;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class QRCodeTemplateConfig implements Serializable {

    @SerializedName("template_image_url")
    public String templateImageUrl = "";

    @SerializedName("template_content_mode")
    public int templateContentMode = -1;

    @SerializedName("template_bg_start_color")
    public String templateStartColor = "";

    @SerializedName("template_bg_end_color")
    public String templateEndColor = "";

    @SerializedName("template_qr_code_color")
    public String templateQRCodeColor = "";

    @SerializedName("template_track_event")
    public String templateTrackEvent = "";

    public final int getTemplateContentMode() {
        return this.templateContentMode;
    }

    public final String getTemplateEndColor() {
        return this.templateEndColor;
    }

    public final String getTemplateImageUrl() {
        return this.templateImageUrl;
    }

    public final String getTemplateQRCodeColor() {
        return this.templateQRCodeColor;
    }

    public final String getTemplateStartColor() {
        return this.templateStartColor;
    }

    public final String getTemplateTrackEvent() {
        return this.templateTrackEvent;
    }

    public final void setTemplateContentMode(int i) {
        this.templateContentMode = i;
    }

    public final void setTemplateEndColor(String str) {
        this.templateEndColor = str;
    }

    public final void setTemplateImageUrl(String str) {
        this.templateImageUrl = str;
    }

    public final void setTemplateQRCodeColor(String str) {
        this.templateQRCodeColor = str;
    }

    public final void setTemplateStartColor(String str) {
        this.templateStartColor = str;
    }

    public final void setTemplateTrackEvent(String str) {
        this.templateTrackEvent = str;
    }
}
