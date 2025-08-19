package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.ToolbarBizSkin")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ToolbarBizSkin extends FlexModelBase<IToolbarBizSkin> implements IToolbarBizSkin {

    @SerializedName("icon")
    public ImageModel icon;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarBizSkin
    public IImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarBizSkin
    public IImageModel getSkinImg() {
        return this.icon;
    }

    public ToolbarBizSkin() {
        super(IToolbarBizSkin.class);
    }
}
