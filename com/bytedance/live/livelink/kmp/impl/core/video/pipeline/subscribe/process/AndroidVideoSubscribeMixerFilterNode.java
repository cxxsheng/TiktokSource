package com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process;

import X.C0P0K;
import X.C0P1E;
import X.C0P2L;
import X.C0P3F;
import X.C629620Og1;
import X.C642150P0o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AndroidVideoSubscribeMixerFilterNode extends C642150P0o {
    public static final /* synthetic */ int i = 0;
    public final Set<String> g;
    public final C629620Og1 h;

    @Override // X.C642150P0o, X.C0P1W
    public final void init() {
        super.init();
        Set<String> set = this.g;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.a.LJIILL();
        String strLIZ = null;
        if (interfaceC642540P2bLJIILL != null) {
            strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_MIXER_EVENT, null, new AnonymousClass1(this));
        }
        set.add(strLIZ);
    }

    @Override // X.C642150P0o, X.C0P1W
    public final void stop() {
        IRenderFilter iRenderFilterLJIJ;
        super.stop();
        C0P1E c0p1eLJIJJLI = this.a.LJIJJLI();
        if (c0p1eLJIJJLI != null && (iRenderFilterLJIJ = c0p1eLJIJJLI.LJIJ()) != null) {
            iRenderFilterLJIJ.removeFrameCallBack(this.h);
        }
    }

    @Override // X.C642150P0o, X.C0P1W
    public final void release() {
        IRenderFilter iRenderFilterLJIJ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        for (String str : this.g) {
            if (str != null && (interfaceC642540P2bLJIILL = this.a.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.g.clear();
        C0P1E c0p1eLJIJJLI = this.a.LJIJJLI();
        if (c0p1eLJIJJLI != null && (iRenderFilterLJIJ = c0p1eLJIJJLI.LJIJ()) != null) {
            iRenderFilterLJIJ.removeFrameCallBack(this.h);
        }
        super.release();
    }

    /* renamed from: com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process.AndroidVideoSubscribeMixerFilterNode$init$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, AndroidVideoSubscribeMixerFilterNode.class, "rtcMixerEventCallback", "rtcMixerEventCallback(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
            invoke2(c0p2l);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke2(X.C0P2L r8) {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process.AndroidVideoSubscribeMixerFilterNode.AnonymousClass1.invoke2(X.0P2L):void");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidVideoSubscribeMixerFilterNode(InterfaceC642470P1u linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.g = new LinkedHashSet();
        this.h = new C629620Og1(this);
    }

    @Override // X.C0P1W
    public final void LIZJ(C0P0K frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        C0P3F c0p3fLJIJI = this.a.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZJ(0L, "MixerFilterNode process", new ALambdaS540S0200000_15(this, frame, 73));
        }
    }
}
