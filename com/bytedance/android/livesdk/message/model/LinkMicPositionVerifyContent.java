package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyContent;
import com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyItem;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicPositionVerifyContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicPositionVerifyContent extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicPositionVerifyContent>, ILinkMicPositionVerifyContent {

    @SerializedName("current_verify_position")
    public int currentVerifyPosition;

    @SerializedName("final_position_items")
    public List<LinkmicPositionItem> finalPositionItems;
    public transient FlexModelDelegate<ILinkMicPositionVerifyContent> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicPositionVerifyContent.class, this);

    @SerializedName("verify_position_items")
    public List<LinkMicPositionVerifyItem> verifyPositionItems;

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyContent
    public int getCurrentVerifyPosition() {
        return this.currentVerifyPosition;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicPositionVerifyContent> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyContent
    public List<LinkmicPositionItem> getFinalPositionItems() {
        return this.finalPositionItems;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionVerifyContent
    public List<ILinkMicPositionVerifyItem> getVerifyPositionItems() {
        return this.verifyPositionItems;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionVerifyContent>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionVerifyContent>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
