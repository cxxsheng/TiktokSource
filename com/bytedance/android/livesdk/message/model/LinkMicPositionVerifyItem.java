package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkMicPositionVerifyItem")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicPositionVerifyItem extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicPositionVerifyItem>, ILinkMicPositionVerifyItem {
    public transient FlexModelDelegate<ILinkMicPositionVerifyItem> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicPositionVerifyItem.class, this);

    @SerializedName("position")
    public long position;

    @SerializedName("position_name")
    public String positionName;

    @SerializedName("position_type")
    public long positionType;

    @SerializedName("verify_status")
    public int verifyStatus;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicPositionVerifyItem> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem
    public long getPosition() {
        return this.position;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem
    public String getPositionName() {
        return this.positionName;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem
    public long getPositionType() {
        return this.positionType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem
    public int getVerifyStatus() {
        return this.verifyStatus;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionVerifyItem>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionVerifyItem>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
