package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.data.Appearance")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomAppearance extends FlexModelBase<IRoomAppearance> implements IRoomAppearance {

    @SerializedName("blur_placeholder_img")
    public ImageModel blurImage;

    @SerializedName("head_bubble")
    public HeadBubble bubble;

    @SerializedName("content_tags")
    public List<ContentTag> contentTags;

    @SerializedName("cover_dynamic_mask")
    public ImageModel coverDynamicMask;

    @SerializedName("horizontal_background")
    public ImageModel horizontalBackground;

    @SerializedName("up_right_stats_display_type")
    public int mTopRightShowType;

    @SerializedName("preview_style")
    public long previewStyle;

    @SerializedName("toolbar_list")
    public List<VSToolbarConfigData> toolbarConfigList;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public ImageModel getBlurImage() {
        return this.blurImage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public IHeadBubble getBubble() {
        return this.bubble;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public List<ContentTag> getContentTags() {
        return this.contentTags;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public ImageModel getCoverDynamicMask() {
        return this.coverDynamicMask;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public ImageModel getHorizontalBackground() {
        return this.horizontalBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public int getMTopRightShowType() {
        return this.mTopRightShowType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public long getPreviewStyle() {
        return this.previewStyle;
    }

    public List<VSToolbarConfigData> getToolbarConfigList() {
        return this.toolbarConfigList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance
    public List<VSToolbarConfigData> getToolbarConfigListFlex() {
        return this.toolbarConfigList;
    }

    public RoomAppearance() {
        super(IRoomAppearance.class);
        this.contentTags = new ArrayList();
    }
}
