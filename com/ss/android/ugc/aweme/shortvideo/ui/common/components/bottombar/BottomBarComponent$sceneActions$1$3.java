package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C0T4D;
import X.C0TD2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class BottomBarComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public BottomBarComponent$sceneActions$1$3(Object obj) {
        super(0, obj, BottomBarComponent.class, "publishFriendsDailyClick", "publishFriendsDailyClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BottomBarComponent bottomBarComponent = (BottomBarComponent) this.receiver;
        bottomBarComponent.getClass();
        if (C0T4D.LIZ()) {
            C0TD2 c0td2 = (C0TD2) bottomBarComponent.e.getValue(bottomBarComponent, BottomBarComponent.n[3]);
            if (c0td2 != null) {
                c0td2.bU0(QuickStoryPublishScene.PUBLISH_BOTTOM_BAR);
                return;
            }
            return;
        }
        DraftAndPublishApi draftAndPublishApiU0 = bottomBarComponent.u0();
        if (draftAndPublishApiU0 == null) {
            return;
        }
        draftAndPublishApiU0.xj0(DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY);
    }
}
