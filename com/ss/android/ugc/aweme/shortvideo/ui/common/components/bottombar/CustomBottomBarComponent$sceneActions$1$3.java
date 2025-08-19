package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C0T4D;
import X.C0TD2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class CustomBottomBarComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomBottomBarComponent$sceneActions$1$3(Object obj) {
        super(0, obj, CustomBottomBarComponent.class, "onCloseFriendPublishStoryClick", "onCloseFriendPublishStoryClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CustomBottomBarComponent customBottomBarComponent = (CustomBottomBarComponent) this.receiver;
        customBottomBarComponent.getClass();
        if (C0T4D.LIZ()) {
            C0TD2 c0td2 = (C0TD2) customBottomBarComponent.e.getValue(customBottomBarComponent, CustomBottomBarComponent.j[2]);
            if (c0td2 != null) {
                c0td2.bU0(QuickStoryPublishScene.PUBLISH_BOTTOM_BAR);
                return;
            }
            return;
        }
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) customBottomBarComponent.d.getValue(customBottomBarComponent, CustomBottomBarComponent.j[1]);
        if (draftAndPublishApi == null) {
            return;
        }
        draftAndPublishApi.xj0(DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY);
    }
}
