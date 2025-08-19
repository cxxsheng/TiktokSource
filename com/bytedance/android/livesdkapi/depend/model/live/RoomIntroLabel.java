package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class RoomIntroLabel implements IRoomIntroLabel {

    @SerializedName("label_icon")
    public String labelIcon;

    @SerializedName("label_name")
    public String labelName;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("selected")
    public boolean selected;

    @SerializedName("show_order")
    public long showOrder;

    @SerializedName("show_text")
    public String showText;

    @SerializedName("label_tag")
    public int type;

    @SerializedName("type_name")
    public String typeName;

    @Override // com.bytedance.android.live.api.IRoomIntroLabel
    public String getLabelText() {
        return this.labelText;
    }

    @Override // com.bytedance.android.live.api.IRoomIntroLabel
    public String getShowText() {
        return this.showText;
    }

    @Override // com.bytedance.android.live.api.IRoomIntroLabel
    public int getType() {
        return this.type;
    }

    public String getLabelIconForAnchorPickerDialog() {
        String str = this.labelIcon;
        if (str != null && str.endsWith(".png")) {
            return this.labelIcon.replace(".png", "_black.png");
        }
        return this.labelIcon;
    }

    public String getLabelIconForAnchorSettingDialog() {
        String str = this.labelIcon;
        if (str != null && str.endsWith(".png")) {
            return this.labelIcon.replace(".png", "_gray.png");
        }
        return this.labelIcon;
    }

    @Override // com.bytedance.android.live.api.IRoomIntroLabel
    public String getLabelIconForMessageShow() {
        String str = this.labelIcon;
        if (str != null && str.endsWith(".png")) {
            return this.labelIcon.replace(".png", "_white.png");
        }
        return this.labelIcon;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomIntroLabel(label_tag=");
        sb.append(this.type);
        sb.append(", label_name=");
        sb.append(this.labelName);
        sb.append(", type_name=");
        sb.append(this.typeName);
        sb.append(", label_text=");
        sb.append(this.labelText);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }
}
