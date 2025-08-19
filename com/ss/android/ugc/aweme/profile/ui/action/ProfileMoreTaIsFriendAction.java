package com.ss.android.ugc.aweme.profile.ui.action;

import X.C10VO;
import X.C10VT;
import X.C10W6;
import X.C19315810an;
import X.C19362310iI;
import X.C19391710n2;
import Y.AActionS598S0100000_38;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.RemoveFamiliarMarkFriendExperiment;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreTaIsFriendAction extends C10VO {
    public int d;
    public String e;
    public boolean f;

    @Override // X.C10VR
    public final String getTag() {
        return "ta_is_friend";
    }

    public final void LIZLLL() {
        User user = this.c;
        if (user != null) {
            int closeFriendType = 0;
            user.setIsCloseFriend(0);
            int closeFriendType2 = user.getCloseFriendType();
            if (closeFriendType2 != 1) {
                if (closeFriendType2 != 3) {
                    closeFriendType = user.getCloseFriendType();
                } else {
                    closeFriendType = 2;
                }
            }
            user.setCloseFriendType(closeFriendType);
        }
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        User user2;
        User curUser;
        User user3;
        if (this.c == null || ((Boolean) RemoveFamiliarMarkFriendExperiment.LIZ.getValue()).booleanValue() || (user = this.c) == null || !C10W6.LJIILJJIL(user.getFollowStatus()) || (((user2 = this.c) != null && user2.getNewFriendType() == 0) || ((curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount()))) {
            return false;
        }
        User user4 = this.c;
        if ((user4 != null && user4.isBusinessAccount()) || (user3 = this.c) == null || !C19315810an.LIZJ(user3)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreTaIsFriendAction(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = 1;
    }

    public final void LJ(boolean z) {
        if (C19362310iI.LIZIZ.LJJII()) {
            this.b.Pl1(z ? 1 : 0);
            this.b.Ql1(z ? 1 : 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreTaIsFriendAction.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(boolean z) {
        String uid;
        this.f = true;
        User user = this.c;
        String uid2 = null;
        if (user != null) {
            uid2 = user.getUid();
        }
        this.e = uid2;
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        User user2 = this.c;
        if (user2 == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        c19391710n2.LJJIII(uid, z).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS598S0100000_38(this, 4)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(z, this, 19), 125), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 769), 125));
    }

    public final void LJFF(int i) {
        User user = this.b.getUser();
        if (user == null) {
            return;
        }
        this.b.Te1(i, true);
        if (i != 1) {
            if (i == 2) {
                LJ(true);
            }
        } else {
            LJ(false);
        }
        if (TextUtils.equals(user.getUid(), this.e)) {
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            EventBusWrapper.post(new FriendStatusChangeEvent(uid, i));
        }
        if (this.d == 1 && i == 2) {
            this.b.Ul1(Boolean.TRUE);
        }
        this.a.onClickCallBack();
    }

    public final void onMobEvent(String str) {
        String uid;
        String enterFrom = this.a.getEnterFrom();
        if (Intrinsics.areEqual(enterFrom, "others_homepage")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getEnterFrom());
            User user = this.c;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.b.getEnterMethod());
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
            return;
        }
        if (!Intrinsics.areEqual(enterFrom, "friends_list")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.getEnterFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.b.getEnterMethod());
        eventMapBuilderNewBuilder2.appendParam("previous_page", this.b.getPreviousPage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction.LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction, android.view.View):void");
    }
}
