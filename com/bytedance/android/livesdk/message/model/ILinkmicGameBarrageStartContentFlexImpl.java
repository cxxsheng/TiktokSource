package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo;
import com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicGameBarrageStartContentFlexImpl extends FlexModelBase<ILinkmicGameBarrageStartContent> implements ILinkmicGameBarrageStartContent, C07WH {
    public final String audienceToast;
    public final ILinkMicGameInfo gameInfo;
    public NullableCachedModelProperty<ILinkMicGameInfo> gameInfoDelegate;
    public final List<Long> kickOutUserIds;
    public long targetUiLayout;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent
    public ILinkMicGameInfo getGameInfo() {
        return this.gameInfoDelegate.getValue();
    }

    public ILinkmicGameBarrageStartContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicGameBarrageStartContent.class));
        ILinkmicGameBarrageStartContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageStartContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent
    public String getAudienceToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGameBarrageStartContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicGameBarrageStartContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent
    public List<Long> getKickOutUserIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkmicGameBarrageStartContent.Companion.getClass();
        return (List) dataNode.get(ILinkmicGameBarrageStartContent.Companion.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent
    public long getTargetUiLayout() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGameBarrageStartContent.Companion.getClass();
        return ((Long) dataNode.get(ILinkmicGameBarrageStartContent.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent
    public void setTargetUiLayout(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkmicGameBarrageStartContent.Companion.getClass();
        dataNode.set(ILinkmicGameBarrageStartContent.Companion.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGameBarrageStartContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicGameBarrageStartContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageStartContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ILinkmicGameBarrageStartContent.Companion.LJFF);
    }
}
