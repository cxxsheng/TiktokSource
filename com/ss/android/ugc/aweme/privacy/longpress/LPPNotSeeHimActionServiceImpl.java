package com.ss.android.ugc.aweme.privacy.longpress;

import X.C19302210Wr;
import X.C19512111Fk;
import X.C1DCZ;
import X.InterfaceC1093480eS7;
import Y.ACListenerS259S0200000_38;
import Y.ACListenerS560S0100000_38;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LPPNotSeeHimActionServiceImpl implements ILPPBizActionService {
    public static volatile LPPNotSeeHimActionServiceImpl LIZ;

    public static LPPNotSeeHimActionServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPNotSeeHimActionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LPPNotSeeHimActionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService
    public final void LIZ(InterfaceC1093480eS7 provider) {
        User author;
        String aid;
        DmtDialog dmtDialogCreate;
        Intrinsics.checkNotNullParameter(provider, "provider");
        C19302210Wr c19302210Wr = new C19302210Wr(provider.LIZIZ(), provider.LIZ(), provider.LIZLLL(), provider.LIZJ());
        Aweme aweme = c19302210Wr.b;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            if (author.getUserNotSee() == 1) {
                PrivacyPermissionService.LIZIZ.LJJJLIIL(1, "长按面板", "点击按钮：不看Ta", author.getUid());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c19302210Wr.c);
                eventMapBuilderNewBuilder.appendParam("enter_method", c19302210Wr.d);
                eventMapBuilderNewBuilder.appendParam("to_user_id", author.getUid());
                c19302210Wr.LIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unmute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction", "doClick", "()V", "0");
                c19302210Wr.e.LJ(0, author);
                return;
            }
            PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击按钮：不看Ta", author.getUid());
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", c19302210Wr.c);
            eventMapBuilderNewBuilder2.appendParam("enter_method", c19302210Wr.d);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", author.getUid());
            Aweme aweme2 = c19302210Wr.b;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", aid);
            eventMapBuilderNewBuilder2.appendParam("is_friend", Boolean.valueOf(C1DCZ.LIZIZ.LIZ().LJI(author, "click_exclude")));
            c19302210Wr.LIZ(eventMapBuilderNewBuilder2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mute", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction", "doClick", "()V", "0");
            DmtDialog.Builder builderLIZ = C19512111Fk.LIZIZ.getBlockService().LIZ(c19302210Wr.a, author, new ACListenerS259S0200000_38(author, c19302210Wr, 12), new ACListenerS560S0100000_38(author, 16));
            if (builderLIZ == null || (dmtDialogCreate = builderLIZ.create()) == null) {
                return;
            }
            dmtDialogCreate.showDmtDialog();
        }
    }
}
