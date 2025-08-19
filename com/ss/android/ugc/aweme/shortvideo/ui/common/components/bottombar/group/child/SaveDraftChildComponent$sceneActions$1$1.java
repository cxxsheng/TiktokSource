package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class SaveDraftChildComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SaveDraftChildComponent$sceneActions$1$1(Object obj) {
        super(0, obj, SaveDraftChildComponent.class, "saveDraftClick", "saveDraftClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SaveDraftChildComponent saveDraftChildComponent = (SaveDraftChildComponent) this.receiver;
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) saveDraftChildComponent.c.getValue(saveDraftChildComponent, SaveDraftChildComponent.g[1]);
        if (draftAndPublishApi != null) {
            draftAndPublishApi.OM(DraftAndPublishApi.SaveDraftFrom.USER);
        }
    }
}
