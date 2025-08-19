package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo;
import com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStopContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicGameBarrageStopContentFlexImpl extends FlexModelBase<ILinkmicGameBarrageStopContent> implements ILinkmicGameBarrageStopContent, C07WH {
    public final ILinkMicGameInfo gameInfo;
    public NullableCachedModelProperty<ILinkMicGameInfo> gameInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStopContent
    public ILinkMicGameInfo getGameInfo() {
        return this.gameInfoDelegate.getValue();
    }

    public ILinkmicGameBarrageStopContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicGameBarrageStopContent.class));
        ILinkmicGameBarrageStopContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageStopContent.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGameBarrageStopContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicGameBarrageStopContent.Companion.getClass();
        this.gameInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicGameBarrageStopContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ILinkmicGameBarrageStopContent.Companion.LIZJ);
    }
}
