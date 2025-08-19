package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.AbstractC2401761ItP;
import X.C0SM6;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniThumbsComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onSelect", "onSelect(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.getClass();
        InfiniThumbnailMobUtils.LIZIZ(infiniThumbsComponent.getCreationData(), 0);
        InfiniWindowsPreviewApi infiniWindowsPreviewApiB0 = infiniThumbsComponent.B0();
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_CLICK;
        Pair<AbstractC2401761ItP, Boolean> value = infiniWindowsPreviewApiB0.R9().getValue();
        if (value != null) {
            zBooleanValue = value.getSecond().booleanValue();
        } else {
            zBooleanValue = true;
        }
        infiniWindowsPreviewApiB0.j70(p0, true, true, zBooleanValue, false, false, null, packFrom);
        if (((C0SM6) infiniThumbsComponent.h.getValue(infiniThumbsComponent, InfiniThumbsComponent.V[3])).Th()) {
            infiniThumbsComponent.B0().Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "thumbClick");
        } else {
            infiniThumbsComponent.B0().Mc0(infiniThumbsComponent.B0().YT(), "thumbClick");
        }
    }
}
