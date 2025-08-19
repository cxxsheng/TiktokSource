package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class BottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public BottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, BottomBarComponent.class, "saveDraftClick", "saveDraftClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DraftAndPublishApi draftAndPublishApiU0 = ((BottomBarComponent) this.receiver).u0();
        if (draftAndPublishApiU0 != null) {
            draftAndPublishApiU0.OM(DraftAndPublishApi.SaveDraftFrom.USER);
        }
    }
}
