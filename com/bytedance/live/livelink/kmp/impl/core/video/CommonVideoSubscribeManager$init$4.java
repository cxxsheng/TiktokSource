package com.bytedance.live.livelink.kmp.impl.core.video;

import X.C0P1L;
import X.C0P2L;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.type.MediaStreamType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class CommonVideoSubscribeManager$init$4 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonVideoSubscribeManager$init$4(Object obj) {
        super(1, obj, C0P1L.class, "handleRtcRoomEventEx", "handleRtcRoomEventEx(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0P1L c0p1l = (C0P1L) this.receiver;
        c0p1l.getClass();
        if (p0.LIZ == EventCategory.RTC_ROOM_EVENT_EX && Intrinsics.areEqual(p0.LIZIZ.LIZ, "onUserPublishStream")) {
            Object obj = p0.LIZJ.get("streamKey");
            Object obj2 = null;
            if (!(obj instanceof RemoteStreamKey)) {
                obj = null;
            }
            Object obj3 = p0.LIZJ.get("type");
            if (obj3 instanceof MediaStreamType) {
                obj2 = obj3;
            }
            Object obj4 = p0.LIZJ.get("isScreen");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            ALambdaS1002S0100000_15 aLambdaS1002S0100000_15 = new ALambdaS1002S0100000_15(c0p1l, 20);
            if (obj != null && obj2 != null && obj4 != null) {
                aLambdaS1002S0100000_15.invoke(obj, obj2, obj4);
            }
        }
    }
}
