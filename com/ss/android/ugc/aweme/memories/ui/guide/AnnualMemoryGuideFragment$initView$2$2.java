package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C0XNL;
import X.C2268221DjV;
import android.app.Application;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AnnualMemoryGuideFragment$initView$2$2 implements View.OnClickListener {
    public final /* synthetic */ AnnualMemoryGuideFragment a;

    public AnnualMemoryGuideFragment$initView$2$2(AnnualMemoryGuideFragment annualMemoryGuideFragment) {
        this.a = annualMemoryGuideFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, AnnualMemoryGuideFragment$initView$2$2.class.getName());
            LIZ(this, view);
        }
    }

    public static final void LIZIZ(AnnualMemoryGuideFragment annualMemoryGuideFragment) {
        if (CreativePermissionManager.LJIJ(annualMemoryGuideFragment.getActivity())) {
            ILocalMemoryHelper localMemoryHelper = annualMemoryGuideFragment.getLocalMemoryHelper();
            FragmentActivity activity = annualMemoryGuideFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            localMemoryHelper.showPermissionForbidDialog(activity, AFLambdaS327S0000000_29.get$arr$(421));
            return;
        }
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        AnnualMemoryDataUtil.LJ = System.currentTimeMillis();
        annualMemoryGuideFragment.getLocalMemoryHelper().setLocalMemoryAuthority(true);
        annualMemoryGuideFragment.getLocalMemoryHelper().setUserLocalMemoryAuthority(true, "AnnualMemoryGuideFragment");
        annualMemoryGuideFragment.getLocalMemoryHelper().reportPermissionIfNeeded(true);
        annualMemoryGuideFragment.startAggregateTime = System.currentTimeMillis();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        AnnualMemoryDataUtil.LIZLLL(applicationLIZIZ);
        annualMemoryGuideFragment.showAggregatingPage();
        CreativeMonitorExperiment.LJII("yearbook_authorization", new ALambdaS912S0100000_28(annualMemoryGuideFragment, 230));
    }

    public static void LIZ(AnnualMemoryGuideFragment$initView$2$2 annualMemoryGuideFragment$initView$2$2, View view) {
        String simpleName;
        CreativePermissionManager.LIZIZ(annualMemoryGuideFragment$initView$2$2.a.getActivity(), 38, new ALambdaS860S0100000_29(annualMemoryGuideFragment$initView$2$2.a, 554), new ALambdaS913S0100000_29(annualMemoryGuideFragment$initView$2$2.a, 452));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(annualMemoryGuideFragment$initView$2$2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.AnnualMemoryGuideFragment$initView$2$2", "com_ss_android_ugc_aweme_memories_ui_guide_AnnualMemoryGuideFragment$initView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
