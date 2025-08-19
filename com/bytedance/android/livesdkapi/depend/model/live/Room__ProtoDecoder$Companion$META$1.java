package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AJQ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class Room__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public Room__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0AJQ.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlexDataNode dataNode = (FlexDataNode) obj;
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Room room = new Room();
        C0AJQ.LLLLLZIL(room, dataNode);
        room.init();
        return room;
    }
}
