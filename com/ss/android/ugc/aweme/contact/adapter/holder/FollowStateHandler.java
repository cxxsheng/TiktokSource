package com.ss.android.ugc.aweme.contact.adapter.holder;

import X.C1918500zun;
import X.C19304010Xj;
import X.C19304110Xk;
import X.C19317010az;
import X.C19318010b9;
import X.C19318310bC;
import X.C19318410bD;
import X.C19358710hi;
import X.C19358810hj;
import X.C19471010zp;
import X.InterfaceC19318110bA;
import X.InterfaceC19319110bK;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowStateHandler implements InterfaceC19318110bA {
    public final C19304110Xk LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public User LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC19318110bA
    public final C19318010b9 LJ() {
        return (C19318010b9) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC19318110bA
    public final void onDestroy() {
        ((InterfaceC19319110bK) this.LIZJ.getValue()).unBindView();
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC19318110bA
    public final void onCreate() {
        ((InterfaceC19319110bK) this.LIZJ.getValue()).LJIIIZ((C19304010Xj) this.LJ.getValue());
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZIZ(User user) {
        this.LIZLLL = user;
    }

    @Override // X.InterfaceC19318110bA
    public final boolean LIZJ(User user) {
        C19318310bC.LIZJ(user, "判断是否满足 「关注」 Handler: 所有条件检查通过，return true");
        return true;
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZLLL(C1918500zun param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public FollowStateHandler(C19304110Xk param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(159));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(158));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 159));
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZ(C19318410bD param) {
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        User user = param.LIZIZ;
        if (user == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(param.LIZ)) {
            DmtToast.makeNegativeToast(param.LIZ, R.string.network_unavailable).show();
            return;
        }
        if (!((InterfaceC19319110bK) this.LIZJ.getValue()).isLoading() && !TextUtils.isEmpty(user.getUid())) {
            int i2 = 1;
            if (user.getFollowStatus() == 0) {
                FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                followUserEvent.LIZJ = "phone_number";
                followUserEvent.LJJJJZI = param.LIZLLL;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJIIJZLJL = "";
                followUserEvent.LJLI = -2;
                if (user.getFollowerStatus() == 1) {
                    followUserEvent.LJJZ = "mutual";
                } else {
                    followUserEvent.LJJZ = "single";
                }
                followUserEvent.post();
            } else if (user.getFollowStatus() == 1 || user.getFollowStatus() == 4) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "phone_number");
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("group_id", "");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("unfollow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.holder.FollowStateHandler", "com.ss.android.ugc.aweme.contact.adapter.holder.FollowStateHandler", "onClickRightBtn", "(Lcom/ss/android/ugc/aweme/contact/adapter/holder/ClickRightBtnParam;)V", "0");
            }
            InterfaceC19319110bK interfaceC19319110bK = (InterfaceC19319110bK) this.LIZJ.getValue();
            C19358810hj c19358810hj = new C19358810hj();
            c19358810hj.LIZJ(user.getUid());
            c19358810hj.LIZIZ(user.getSecUid());
            if (user.getFollowStatus() == 0) {
                i = 1;
            } else {
                i = 0;
            }
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LIZJ = i;
            c19358710hi.LIZLLL = 4;
            c19358710hi.LJ = 2;
            c19358710hi.LJI = param.LIZJ;
            c19358710hi.LJIJ = 30;
            int followerStatus = user.getFollowerStatus();
            C19358710hi c19358710hi2 = c19358810hj.LIZ;
            c19358710hi2.LJIIJJI = followerStatus;
            c19358710hi2.LJIILIIL = 1;
            interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
            C19471010zp c19471010zp = C19471010zp.LIZIZ;
            boolean zIsSecret = user.isSecret();
            if (user.getFollowStatus() != 0) {
                i2 = 0;
            }
            c19471010zp.LJJIIJZLJL(i2, 4, 2, zIsSecret);
            ((C19317010az) param.LJ).LLLZL(user.getUid(), new ALambdaS922S0100000_38(user, 242));
        }
    }
}
