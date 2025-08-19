package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextFormat extends FlexModelBase<ITextFormat> implements ITextFormat {

    @SerializedName("color")
    public String color;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("ignore_color_mapping")
    public boolean ignoreColorMapping;

    @SerializedName("italic")
    public boolean italic;

    @SerializedName("use_heigh_light_color")
    public boolean useHeighLight;

    @SerializedName("use_remote_clor")
    public boolean useRemoteColor;

    @SerializedName("weight")
    public int weight;

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public String getColor() {
        return this.color;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public int getFontSize() {
        return this.fontSize;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean getIgnoreColorMapping() {
        return this.ignoreColorMapping;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean getItalic() {
        return this.italic;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean getUseHeighLight() {
        return this.useHeighLight;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean getUseRemoteColor() {
        return this.useRemoteColor;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public int getWeight() {
        return this.weight;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean isItalic() {
        return this.italic;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean isUseHeighLight() {
        return this.useHeighLight;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean isUseRemoteColor() {
        return this.useRemoteColor;
    }

    public TextFormat() {
        super(ITextFormat.class);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public boolean enableColorMapping() {
        return !this.ignoreColorMapping;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public void setColor(String str) {
        this.color = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public void setItalic(boolean z) {
        this.italic = z;
    }

    public void setUseHeighLight(boolean z) {
        this.useHeighLight = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public void setUseRemoteColor(boolean z) {
        this.useRemoteColor = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextFormat
    public void setWeight(int i) {
        this.weight = i;
    }
}
