package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewSwitch")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PreviewSwitch extends FlexModelBase<IPreviewSwitch> implements IPreviewSwitch {

    @SerializedName("assist_label")
    public int assistLabel;

    @SerializedName("dynamic_label")
    public int dynamicLabel;

    @SerializedName("extend_area")
    public int extendArea;

    @SerializedName("preview_guide")
    public int previewGuide;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public int title;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewSwitch
    public int getAssistLabel() {
        return this.assistLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewSwitch
    public int getDynamicLabel() {
        return this.dynamicLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewSwitch
    public int getExtendArea() {
        return this.extendArea;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewSwitch
    public int getPreviewGuide() {
        return this.previewGuide;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewSwitch
    public int getTitle() {
        return this.title;
    }

    public PreviewSwitch() {
        super(IPreviewSwitch.class);
    }
}
