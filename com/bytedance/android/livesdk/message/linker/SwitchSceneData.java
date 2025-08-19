package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.SwitchSceneData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SwitchSceneData extends FlexModelBase<ISwitchSceneDataBridge> implements ISwitchSceneDataBridge {

    @SerializedName("inviter_from_scene")
    public int mInviterFromScene;

    @SerializedName("multi_anchor_extra")
    public MultiAnchorExtra mMultiAnchorExtra;

    @SerializedName("to_linker_id")
    public long mToLinkerId;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public int getInviterFromScene() {
        return this.mInviterFromScene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public MultiAnchorExtra getMultiAnchorExtra() {
        return this.mMultiAnchorExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public long getToLinkerId() {
        return this.mToLinkerId;
    }

    public SwitchSceneData() {
        super(ISwitchSceneDataBridge.class);
    }

    public boolean isSwitchChannel() {
        if (this.mToLinkerId > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneData{toLinkerId=");
        sb.append(this.mToLinkerId);
        sb.append(", inviterFromScene=");
        sb.append(this.mInviterFromScene);
        sb.append(", extra=");
        sb.append(this.mMultiAnchorExtra);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge
    public void setMultiAnchorExtra(IMultiAnchorExtraBridge iMultiAnchorExtraBridge) {
        if (iMultiAnchorExtraBridge == null) {
            this.mMultiAnchorExtra = null;
        } else {
            this.mMultiAnchorExtra = (MultiAnchorExtra) ModelXCastToKt.getFlexOriginInstance(iMultiAnchorExtraBridge);
        }
    }
}
