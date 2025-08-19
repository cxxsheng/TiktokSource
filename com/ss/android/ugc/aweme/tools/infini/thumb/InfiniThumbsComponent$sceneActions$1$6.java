package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2402131Iu0;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniThumbsComponent$sceneActions$1$6(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onConfirmDeleteDialogShow", "onConfirmDeleteDialogShow(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.y = MobUtilsKt.LJJJJZ(infiniThumbsComponent.getCreationData());
        infiniThumbsComponent.T = infiniThumbsComponent.B0().isPlaying();
        infiniThumbsComponent.B0().mj(C2402131Iu0.LIZIZ);
        infiniThumbsComponent.t0().Kv(InfiniGesturesApi.GesturesMode.DISABLE);
        if (!Intrinsics.areEqual(p0, infiniThumbsComponent.B0().r5())) {
            infiniThumbsComponent.S = false;
            infiniThumbsComponent.B0().j70(p0, true, false, false, false, true, "swap", InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_START);
        } else {
            infiniThumbsComponent.S = true;
            infiniThumbsComponent.B0().rV("swap", true);
        }
    }
}
