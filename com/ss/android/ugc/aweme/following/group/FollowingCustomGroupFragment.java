package com.ss.android.ugc.aweme.following.group;

import X.C0XNL;
import X.C1302604wX;
import X.C19460310y6;
import X.C851280XKx;
import X.C985103mQ;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingCustomGroupFragment extends FollowingBaseGroupFragment {
    public Map<Integer, View> g = new LinkedHashMap();
    public final AObjectS158S0100000_20 h = new AObjectS158S0100000_20(this, 38);
    public final FollowingCustomGroupFragment$createGroupListener$1 j = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.following.group.FollowingCustomGroupFragment$createGroupListener$1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, FollowingCustomGroupFragment$createGroupListener$1.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(FollowingCustomGroupFragment$createGroupListener$1 followingCustomGroupFragment$createGroupListener$1, View view) {
            String simpleName;
            followingCustomGroupFragment$createGroupListener$1.getClass();
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LIZLLL("all_follow_group");
            Context context = followingCustomGroupFragment$createGroupListener$1.a.getContext();
            if (context != null) {
                FollowingCustomGroupFragment followingCustomGroupFragment = followingCustomGroupFragment$createGroupListener$1.a;
                C1302604wX c1302604wX = C1302604wX.LIZ;
                ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(followingCustomGroupFragment, 176);
                c1302604wX.getClass();
                C1302604wX.LIZ(context, "", "all_follow_group", 0, aLambdaS904S0100000_20);
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(followingCustomGroupFragment$createGroupListener$1.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.FollowingCustomGroupFragment$createGroupListener$1", "com_ss_android_ugc_aweme_following_group_FollowingCustomGroupFragment$createGroupListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/group/FollowingCustomGroupFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowingCustomGroupFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final String uV() {
        return "custom";
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void _$_clearFindViewByIdCache() {
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void initData() {
        wV().Zk1(1, 1);
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void initView() {
        super.initView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cgy), this.j);
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void onLoadMore() {
        wV().Yk1(1);
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void initVM() {
        super.initVM();
        C985103mQ.LIZ.LJIIIIZZ(C851280XKx.LIZ(new ALambdaS904S0100000_20(this, 178)), this.h);
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final View getEmptyView() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        duxVacantView.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(80));
        duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        duxVacantView.setStatusImage(ResUtilKt.getDrawable(R.drawable.__res_0x7f083487));
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
        duxVacantView.disableAutoFitImageSize();
        duxVacantView.getTitleView().setTextSize(0, DuxUnitExtensionKt.dp2px(17.0f));
        String string = getString(R.string.__res_0x7f116f03);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxVacantView.setTitle(string);
        ViewExtensionsKt.makeGone(duxVacantView.getDescView());
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.setText(getString(R.string.__res_0x7f116f00));
        ViewExtensionFunctionsKt.setMargin(btnView, 0, DuxUnitExtensionKt.dp2px(40), 0, 0);
        ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
        layoutParams.width = DuxUnitExtensionKt.dp2px(165);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, layoutParams);
        duxVacantView.setOnGuideBtnClickListener(this.j);
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        return duxVacantView;
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
    public final void xV(boolean z) {
        if (z) {
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
            _$_findCachedViewById(R.id.pf9).setVisibility(8);
            _$_findCachedViewById(R.id.j_e).setVisibility(8);
        } else {
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
            _$_findCachedViewById(R.id.pf9).setVisibility(0);
            _$_findCachedViewById(R.id.j_e).setVisibility(0);
        }
    }
}
