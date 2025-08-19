package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo;
import com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageRtcRoomCreateContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicGameBarrageRtcRoomCreateContentFlexImpl extends FlexModelBase<ILinkmicGameBarrageRtcRoomCreateContent> implements ILinkmicGameBarrageRtcRoomCreateContent, C07WH {
    public final String cloudGamePublicStreamId;
    public final ILinkMicGameInfo gameInfo;
    public NullableCachedModelProperty<ILinkMicGameInfo> gameInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageRtcRoomCreateContent
    public ILinkMicGameInfo getGameInfo() {
        return this.gameInfoDelegate.getValue();
    }

    public ILinkmicGameBarrageRtcRoomCreateContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicGameBarrageRtcRoomCreateContent.class));
        ILinkmicGameBarrageRtcRoomCreateContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageRtcRoomCreateContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageRtcRoomCreateContent
    public String getCloudGamePublicStreamId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGameBarrageRtcRoomCreateContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicGameBarrageRtcRoomCreateContent.Companion.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGameBarrageRtcRoomCreateContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicGameBarrageRtcRoomCreateContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageRtcRoomCreateContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ILinkmicGameBarrageRtcRoomCreateContent.Companion.LIZLLL);
    }
}
