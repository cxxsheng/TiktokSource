package com.ss.android.ugc.aweme.following.ui.moreOption.option;

import X.AbstractViewOnClickListenerC19455010xF;
import X.C0XNL;
import X.C10ZF;
import X.C19358710hi;
import X.C19358810hj;
import X.C19455710xM;
import X.C19460310y6;
import X.C19471010zp;
import X.C19512111Fk;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.FollowSourceService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CancelFollowOption extends AbstractViewOnClickListenerC19455010xF {
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZIZ() {
        return this.c;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZJ() {
        return this.d;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZLLL() {
        return this.b;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final String getTag() {
        return this.e;
    }

    public final void LJFF() {
        int i;
        String str;
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        User user = this.a.LIZLLL;
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.10xS
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
            }
        });
        FollowSourceService followSourceService = FollowSourceService.INSTANCE;
        int followFromType = followSourceService.getFollowFromType(this.a.LIZJ);
        if (followFromType == 34) {
            i = 3402;
        } else {
            i = 0;
        }
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(user.getUid());
        c19358810hj.LIZIZ(user.getSecUid());
        String registerFrom = user.getRegisterFrom();
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LJJ = registerFrom;
        C19455710xM c19455710xM = this.a;
        c19358710hi.LJI = c19455710xM.LIZJ;
        c19358710hi.LIZJ = 0;
        c19358710hi.LIZLLL = followFromType;
        int followFromType2 = followSourceService.getFollowFromType(c19455710xM.LJII);
        C19358710hi c19358710hi2 = c19358810hj.LIZ;
        c19358710hi2.LJ = followFromType2;
        c19358710hi2.LJFF = i;
        c19358810hj.LIZ.LJIJ = followSourceService.getFollowChannelIDType(this.a.LIZJ);
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        if (!TextUtils.isEmpty(this.a.LJFF)) {
            str = this.a.LJFF;
        } else {
            str = "click_panel";
        }
        Map<Integer, String> map = C19460310y6.LIZ;
        C19455710xM c19455710xM2 = this.a;
        User user2 = c19455710xM2.LIZLLL;
        String str2 = c19455710xM2.LJII;
        if (str2 == null) {
            str2 = "personal_homepage";
        }
        C19460310y6.LJIIIZ(user2, 0, str2, c19455710xM2.LIZJ, str, false, false, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelFollowOption(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = R.string.__res_0x7f11b5cf;
        this.c = R.drawable.__res_0x7f085099;
        this.d = R.color.__res_0x7f0601e7;
        this.e = ItemType.CANCEL_FOLLOW.getItem();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, CancelFollowOption.class.getName());
            LJ(this, view);
        }
    }

    public static void LJ(CancelFollowOption cancelFollowOption, View view) {
        boolean z;
        String simpleName;
        cancelFollowOption.getClass();
        C10ZF xPlanService = IMProxy.get().getXPlanService();
        C19455710xM c19455710xM = cancelFollowOption.a;
        Context context = c19455710xM.LIZ;
        if (c19455710xM.LIZLLL.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        xPlanService.LIZJ(context, z, new Runnable() { // from class: com.ss.android.ugc.aweme.following.ui.moreOption.option.CancelFollowOption.onClick.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (CancelFollowOption.this.a.LIZLLL.isSecret()) {
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    CancelFollowOption cancelFollowOption2 = CancelFollowOption.this;
                    c19512111Fk.showCancelFollowPrivateAccountDialog(cancelFollowOption2.a.LIZ, new ALambdaS922S0100000_38(cancelFollowOption2, 421));
                    return;
                }
                CancelFollowOption.this.LJFF();
            }
        });
        cancelFollowOption.a.LJ.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(cancelFollowOption.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.opt1.CancelFollowOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_CancelFollowOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
