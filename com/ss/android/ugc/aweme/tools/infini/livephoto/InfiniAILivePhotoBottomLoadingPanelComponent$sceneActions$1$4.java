package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C680160QfL;
import X.InterfaceC425450GfU;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$4(Object obj) {
        super(0, obj, InfiniAILivePhotoBottomLoadingPanelComponent.class, "clickRetry", "clickRetry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniAILivePhotoBottomLoadingPanelComponent infiniAILivePhotoBottomLoadingPanelComponent = (InfiniAILivePhotoBottomLoadingPanelComponent) this.receiver;
        C680160QfL c680160QfL = infiniAILivePhotoBottomLoadingPanelComponent.e;
        KProperty<?>[] kPropertyArr = InfiniAILivePhotoBottomLoadingPanelComponent.k;
        InterfaceC425450GfU interfaceC425450GfU = (InterfaceC425450GfU) c680160QfL.getValue(infiniAILivePhotoBottomLoadingPanelComponent, kPropertyArr[3]);
        if (interfaceC425450GfU != null) {
            interfaceC425450GfU.M5(((InfiniWindowsPreviewApi) infiniAILivePhotoBottomLoadingPanelComponent.f.getValue(infiniAILivePhotoBottomLoadingPanelComponent, kPropertyArr[5])).r5());
        }
    }
}
