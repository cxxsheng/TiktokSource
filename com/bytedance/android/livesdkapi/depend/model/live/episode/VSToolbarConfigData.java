package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VSToolbarConfigData extends FlexModelBase<IVSToolbarConfigData> implements IVSToolbarConfigData {

    @SerializedName("bottom_icon")
    public IImageModel bottomIcon;

    @SerializedName("display_type")
    public int displayType;

    @SerializedName("dynamic_bottom_icon")
    public IImageModel dynamicBottomIcon;

    @SerializedName("dynamic_icon")
    public IImageModel dynamicIcon;

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("icon_vertical")
    public IImageModel iconVertical;

    @SerializedName("jump_schema")
    public String schema;

    @SerializedName("toast_list")
    public List<TopicToast> toastList;

    @SerializedName("toolbar_type")
    public int type;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public IImageModel getBottomIcon() {
        return this.bottomIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public int getDisplayType() {
        return this.displayType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public IImageModel getDynamicBottomIcon() {
        return this.dynamicBottomIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public IImageModel getDynamicIcon() {
        return this.dynamicIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public IImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public int getToolbarType() {
        return this.type;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public IImageModel getVerticalIcon() {
        return this.iconVertical;
    }

    public VSToolbarConfigData() {
        super(IVSToolbarConfigData.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public void setDisplayType(int i) {
        this.displayType = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public void setToolbarType(int i) {
        this.type = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData
    public void setVerticalIcon(IImageModel iImageModel) {
        this.iconVertical = iImageModel;
    }

    public VSToolbarConfigData(int i, IImageModel iImageModel, String str) {
        super(IVSToolbarConfigData.class);
        this.type = i;
        this.icon = iImageModel;
        this.schema = str;
    }
}
