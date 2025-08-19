package com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag;

import X.C0TMB;
import X.InterfaceC746870TBi;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class HorizontalHashTagComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<AVChallenge, Unit> {
    public HorizontalHashTagComponent$sceneActions$1$1(Object obj) {
        super(1, obj, HorizontalHashTagComponent.class, "onHashTagClick", "onHashTagClick(Lcom/ss/android/ugc/aweme/shortvideo/AVChallenge;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AVChallenge aVChallenge) {
        invoke2(aVChallenge);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AVChallenge p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        HorizontalHashTagComponent horizontalHashTagComponent = (HorizontalHashTagComponent) this.receiver;
        C0TMB c0tmbS0 = horizontalHashTagComponent.s0();
        if (c0tmbS0 != null) {
            c0tmbS0.Lf0(p0, false, true);
        }
        ((InterfaceC746870TBi) horizontalHashTagComponent.f.getValue(horizontalHashTagComponent, HorizontalHashTagComponent.o[4])).mm0(p0, false);
        horizontalHashTagComponent.t0();
    }
}
