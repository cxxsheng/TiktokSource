package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P20;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2 extends FunctionReferenceImpl implements Function3<String, StreamIndex, MediaStreamType, Unit> {
    public ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2(Object obj) {
        super(3, obj, C0P20.class, "unsubscribeStream", "unsubscribeStream(Ljava/lang/String;Lcom/ss/bytertc/engine/data/StreamIndex;Lcom/ss/bytertc/engine/type/MediaStreamType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        invoke2(str, streamIndex, mediaStreamType);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, StreamIndex p1, MediaStreamType p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((C0P20) this.receiver).LJIILIIL(p0, p1, p2);
    }
}
