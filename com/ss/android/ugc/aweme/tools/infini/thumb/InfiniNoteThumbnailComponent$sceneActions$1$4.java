package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C0TSE;
import X.C0U93;
import X.C0UCM;
import X.C1373260ljN;
import X.C2402131Iu0;
import X.C768780Tyz;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniNoteThumbnailComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniNoteThumbnailComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniNoteThumbnailComponent.class, "onSwapStart", "onSwapStart(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        C0U93 c0u93LJ;
        C0U93 c0u93LIZIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = (InfiniNoteThumbnailComponent) this.receiver;
        InterfaceC767530Twy interfaceC767530TwyT0 = infiniNoteThumbnailComponent.t0();
        if (interfaceC767530TwyT0 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyT0)) != null) {
            c0u93LIZIZ.LJFF(new C1373260ljN(C0TSE.class), UIAreaManagerReason.Thumbs);
        }
        InterfaceC767530Twy interfaceC767530TwyT02 = infiniNoteThumbnailComponent.t0();
        if (interfaceC767530TwyT02 != null && (c0u93LJ = C768780Tyz.LJ(interfaceC767530TwyT02)) != null) {
            c0u93LJ.LJFF(new C1373260ljN(C0UCM.class), UIAreaManagerReason.Thumbs);
        }
        infiniNoteThumbnailComponent.d = MobUtilsKt.LJJJJZ(infiniNoteThumbnailComponent.getCreationData());
        infiniNoteThumbnailComponent.w = infiniNoteThumbnailComponent.s0().isPlaying();
        infiniNoteThumbnailComponent.s0().mj(C2402131Iu0.LIZIZ);
        ((InfiniGesturesApi) infiniNoteThumbnailComponent.h.getValue(infiniNoteThumbnailComponent, InfiniNoteThumbnailComponent.y[4])).Kv(InfiniGesturesApi.GesturesMode.DISABLE);
        if (!Intrinsics.areEqual(p0, infiniNoteThumbnailComponent.s0().r5())) {
            infiniNoteThumbnailComponent.v = false;
            infiniNoteThumbnailComponent.s0().j70(p0, true, false, false, false, true, "swap", InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_START);
        } else {
            infiniNoteThumbnailComponent.v = true;
            infiniNoteThumbnailComponent.s0().rV("swap", true);
        }
    }
}
