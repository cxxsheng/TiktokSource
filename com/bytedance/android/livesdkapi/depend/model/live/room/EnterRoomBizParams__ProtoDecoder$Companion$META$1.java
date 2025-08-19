package com.bytedance.android.livesdkapi.depend.model.live.room;

import X.C265290ALc;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class EnterRoomBizParams__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public EnterRoomBizParams__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C265290ALc.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdkapi/depend/model/live/room/EnterRoomBizParams;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object dataNode) {
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return new EnterRoomBizParams();
    }
}
