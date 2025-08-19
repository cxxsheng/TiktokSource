package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicPositionListChangeContent;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicPositionListChangeContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicPositionListChangeContent extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicPositionListChangeContent>, ILinkMicPositionListChangeContent {
    public transient FlexModelDelegate<ILinkMicPositionListChangeContent> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicPositionListChangeContent.class, this);

    @SerializedName("positions")
    public List<LinkmicPositionItem> positions;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicPositionListChangeContent> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionListChangeContent
    public List<LinkmicPositionItem> getPositions() {
        return this.positions;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionListChangeContent>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionListChangeContent>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
