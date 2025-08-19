package com.bytedance.android.livesdkapi.depend.model.live.im;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.IndustryServiceInfo")
/* loaded from: classes51.dex */
public class IMIndustryServiceInfo {

    @SerializedName("consult_info")
    public ConsultInfo consultInfo;

    @SerializedName("icon_image")
    public ImageModel icon;

    @SerializedName("entrance_open")
    public boolean isEntranceOpen;

    public ConsultInfo getConsultInfo() {
        return this.consultInfo;
    }

    public ImageModel getIcon() {
        return this.icon;
    }

    public boolean isEntranceOpen() {
        return this.isEntranceOpen;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMIndustryServiceInfo{isEntranceOpen=");
        sb.append(this.isEntranceOpen);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", consultInfo=");
        sb.append(this.consultInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setConsultInfo(ConsultInfo consultInfo) {
        this.consultInfo = consultInfo;
    }

    public void setEntranceOpen(boolean z) {
        this.isEntranceOpen = z;
    }

    public void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }
}
