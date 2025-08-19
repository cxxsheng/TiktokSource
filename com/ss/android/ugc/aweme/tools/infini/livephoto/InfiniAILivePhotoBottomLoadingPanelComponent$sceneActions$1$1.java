package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0U93;
import X.C1373420ljd;
import X.C768780Tyz;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAILivePhotoBottomLoadingPanelComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniAILivePhotoBottomLoadingPanelComponent.class, "hidePanel", "hidePanel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C0U93 c0u93LJFF;
        InfiniAILivePhotoBottomLoadingPanelComponent infiniAILivePhotoBottomLoadingPanelComponent = (InfiniAILivePhotoBottomLoadingPanelComponent) this.receiver;
        infiniAILivePhotoBottomLoadingPanelComponent.hide();
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) infiniAILivePhotoBottomLoadingPanelComponent.d.getValue(infiniAILivePhotoBottomLoadingPanelComponent, InfiniAILivePhotoBottomLoadingPanelComponent.k[2]);
        if (interfaceC767530Twy != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530Twy)) != null) {
            c0u93LJFF.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.AI_LIVE_PHOTO);
        }
    }
}
