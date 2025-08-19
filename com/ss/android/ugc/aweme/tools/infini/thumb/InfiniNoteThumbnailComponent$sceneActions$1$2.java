package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C0SM6;
import X.C2402171Iu4;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.property.NoteEnableAutoPauseThumbnail;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniNoteThumbnailComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniNoteThumbnailComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniNoteThumbnailComponent.class, "onSelect", "onSelect(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = (InfiniNoteThumbnailComponent) this.receiver;
        infiniNoteThumbnailComponent.getClass();
        if (((Boolean) NoteEnableAutoPauseThumbnail.LIZ.getValue()).booleanValue() && infiniNoteThumbnailComponent.s0().isPlaying()) {
            infiniNoteThumbnailComponent.s0().mj(C2402171Iu4.LIZIZ);
        }
        InfiniThumbnailMobUtils.LIZIZ(infiniNoteThumbnailComponent.getCreationData(), 0);
        infiniNoteThumbnailComponent.s0().j70(p0, true, true, false, false, false, null, InfiniWindowsPreviewApi.PackFrom.THUMB_CLICK);
        if (((C0SM6) infiniNoteThumbnailComponent.g.getValue(infiniNoteThumbnailComponent, InfiniNoteThumbnailComponent.y[3])).Th()) {
            infiniNoteThumbnailComponent.s0().Mc0(InfiniWindowsPreviewApi.LoopMode.BEATS, "thumbClick");
        } else {
            infiniNoteThumbnailComponent.s0().Mc0(infiniNoteThumbnailComponent.s0().YT(), "thumbClick");
        }
    }
}
