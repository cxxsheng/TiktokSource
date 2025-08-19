package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ToolBarExclusionComponent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ToolBarExclusionComponent extends FlexModelBase<IToolBarExclusionComponent> implements IToolBarExclusionComponent {

    @SerializedName("op_type_anchor")
    public long anchorOpType;

    @SerializedName("op_type_audience")
    public long audienceOpType;

    @SerializedName("component_type")
    public long id;

    @Override // com.bytedance.android.live.base.model.message.IToolBarExclusionComponent
    public long getAnchorOpType() {
        return this.anchorOpType;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolBarExclusionComponent
    public long getAudienceOpType() {
        return this.audienceOpType;
    }

    @Override // com.bytedance.android.live.base.model.message.IToolBarExclusionComponent
    public long getId() {
        return this.id;
    }

    public ToolBarExclusionComponent() {
        super(IToolBarExclusionComponent.class);
    }

    @Override // com.bytedance.android.live.base.model.message.IToolBarExclusionComponent
    public long getOpType(boolean z) {
        if (z) {
            return this.anchorOpType;
        }
        return this.audienceOpType;
    }
}
