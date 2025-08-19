package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SIX;
import X.C721170SAm;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.davinci.bottom.funchandler.VideoFunctionHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorBottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function2<C0SIX, ViewGroup, Unit> {
    public ADVEditorBottomBarComponent$sceneActions$1$2(Object obj) {
        super(2, obj, ADVEditorBottomBarComponent.class, "dispatchRegister", "dispatchRegister(Lcom/ss/ugc/android/editor/bottom/handler/FunctionDispatchHandler;Landroid/view/ViewGroup;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C0SIX c0six, ViewGroup viewGroup) {
        invoke2(c0six, viewGroup);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0SIX p0, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorBottomBarComponent aDVEditorBottomBarComponent = (ADVEditorBottomBarComponent) this.receiver;
        aDVEditorBottomBarComponent.getClass();
        VideoFunctionHandler videoFunctionHandler = new VideoFunctionHandler(aDVEditorBottomBarComponent.s0(), null, null);
        videoFunctionHandler.LJFF = viewGroup;
        p0.getClass();
        p0.LIZ.add(videoFunctionHandler);
        p0.LIZ.add(new C721170SAm(aDVEditorBottomBarComponent.s0(), null));
    }
}
