package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.C2274291DtI;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CustomInfiniPreviewBottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomInfiniPreviewBottomBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, CustomInfiniPreviewBottomBarComponent.class, "onPublishClick", "onPublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Intent intent;
        CustomInfiniPreviewBottomBarComponent customInfiniPreviewBottomBarComponent = (CustomInfiniPreviewBottomBarComponent) this.receiver;
        String publishPreviewType = customInfiniPreviewBottomBarComponent.getCreationData().getEditReportModel().getPublishPreviewType();
        if (publishPreviewType != null) {
            intent = new Intent();
            intent.putExtra("preview_show_type", publishPreviewType);
        } else {
            intent = null;
        }
        C2274291DtI.LJ(customInfiniPreviewBottomBarComponent).setResult(1000, intent);
        C2274291DtI.LJ(customInfiniPreviewBottomBarComponent).finish();
    }
}
