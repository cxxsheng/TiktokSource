package com.ss.android.ugc.aweme.privacy.longpress;

import X.C192188100p;
import X.C19302510Wu;
import X.C1DCZ;
import X.InterfaceC1093480eS7;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LPPNotSeeHimPostActionServiceImpl implements ILPPBizActionService {
    public static volatile LPPNotSeeHimPostActionServiceImpl LIZ;

    public static LPPNotSeeHimPostActionServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPNotSeeHimPostActionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LPPNotSeeHimPostActionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService
    public final void LIZ(InterfaceC1093480eS7 provider) {
        User author;
        boolean z;
        String aid;
        User author2;
        String uid;
        String aid2;
        User author3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        C19302510Wu c19302510Wu = new C19302510Wu(provider.LIZIZ(), provider.LIZ(), provider.LIZLLL(), provider.LIZJ());
        Aweme aweme = c19302510Wu.LIZIZ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            boolean z2 = false;
            if (author.userNotSee == 1) {
                z = true;
            } else {
                z = false;
            }
            if (C192188100p.LIZ(2, author) == 1) {
                z2 = true;
            }
            boolean zLIZIZ = C1DCZ.LIZIZ.LIZ().LIZIZ("NotSeeHimPostPanel", author.getUid());
            String uid2 = null;
            if (!z) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c19302510Wu.LIZJ);
                eventMapBuilderNewBuilder.appendParam("enter_method", c19302510Wu.LIZLLL);
                Aweme aweme2 = c19302510Wu.LIZIZ;
                if (aweme2 != null && (author3 = aweme2.getAuthor()) != null) {
                    uid = author3.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                Aweme aweme3 = c19302510Wu.LIZIZ;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                c19302510Wu.LIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimPostAction", "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimPostAction", "mobPostClickMute", "()V", "0");
            }
            if (!z2 && zLIZIZ) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", c19302510Wu.LIZJ);
                eventMapBuilderNewBuilder2.appendParam("enter_method", c19302510Wu.LIZLLL);
                Aweme aweme4 = c19302510Wu.LIZIZ;
                if (aweme4 != null) {
                    aid = aweme4.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", aid);
                c19302510Wu.LIZ(eventMapBuilderNewBuilder2);
                Aweme aweme5 = c19302510Wu.LIZIZ;
                if (aweme5 != null && (author2 = aweme5.getAuthor()) != null) {
                    uid2 = author2.getUid();
                }
                eventMapBuilderNewBuilder2.appendParam("to_user_id", uid2);
                eventMapBuilderNewBuilder2.appendParam("to_status", "off");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hide_their_story", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimPostAction", "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimPostAction", "mobDailyHideEvent", "()V", "0");
            }
            NotSeeHimPostPanel.LIZJ(c19302510Wu.LIZ, c19302510Wu.LIZIZ, c19302510Wu.LIZJ, c19302510Wu.LIZLLL);
            PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "长按面板", "点击按钮：不看Ta的内容", author.getUid());
        }
    }
}
