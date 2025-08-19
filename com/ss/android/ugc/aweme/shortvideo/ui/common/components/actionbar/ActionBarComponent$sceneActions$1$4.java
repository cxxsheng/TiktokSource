package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ActionBarComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public ActionBarComponent$sceneActions$1$4(Object obj) {
        super(0, obj, ActionBarComponent.class, "onPublishClick", "onPublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActionBarComponent actionBarComponent = (ActionBarComponent) this.receiver;
        if (actionBarComponent.f12592m.getBusinessType().LIZIZ) {
            ReeditApi reeditApi = (ReeditApi) actionBarComponent.h.getValue(actionBarComponent, ActionBarComponent.f12591t[6]);
            if (reeditApi != null) {
                reeditApi.Tb0(ReeditApi.ReeditFrom.ACTION_BAR);
                return;
            }
            return;
        }
        DraftAndPublishApi draftAndPublishApiZ0 = actionBarComponent.z0();
        if (draftAndPublishApiZ0 == null) {
            return;
        }
        draftAndPublishApiZ0.zI(DraftAndPublishApi.PublishFrom.ACTION_BAR);
    }
}
