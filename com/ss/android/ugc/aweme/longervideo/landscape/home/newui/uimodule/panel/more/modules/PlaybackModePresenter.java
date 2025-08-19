package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC23686099t;
import X.C03GM;
import X.C0XNL;
import X.C23688099v;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS38S1300000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PlaybackModePresenter extends AbstractC23686099t implements View.OnClickListener {
    public final Fragment b;
    public boolean c;

    public final LandscapeActivityVM V() {
        LandscapeFeedActivity landscapeFeedActivity;
        ViewModelProvider.Factory factory = null;
        if (this.b.getActivity() == null) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = this.b.requireActivity();
        FragmentActivity activity = this.b.getActivity();
        if ((activity instanceof LandscapeFeedActivity) && (landscapeFeedActivity = (LandscapeFeedActivity) activity) != null) {
            factory = landscapeFeedActivity.getFactory();
        }
        return (LandscapeActivityVM) ViewModelProviders.of(fragmentActivityRequireActivity, factory).get(LandscapeActivityVM.class);
    }

    public PlaybackModePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.c = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            U(view, this);
        } else {
            OperateMonitor.onClick(view, PlaybackModePresenter.class.getName());
            U(view, this);
        }
    }

    @Override // X.AbstractC23686099t
    public final void T(LandscapeFeedItem model) {
        QArchLiveData<PlaybackMode> qArchLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = false;
        for (PlaybackMode playbackMode : PlaybackMode.values()) {
            View viewViewNullable = getQuery().find(playbackMode.getId()).viewNullable();
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS16S0200000_2(viewViewNullable, this, 751));
            }
        }
        LandscapeActivityVM landscapeActivityVMV = V();
        if (landscapeActivityVMV != null && landscapeActivityVMV.C3) {
            z = true;
        }
        if (z) {
            getQuery().find(R.id.p70).visible();
        } else {
            getQuery().find(R.id.p70).gone();
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) getQuery().find(R.id.tj_).viewNullable();
        LandscapeActivityVM landscapeActivityVMV2 = V();
        if (landscapeActivityVMV2 != null && (qArchLiveData = landscapeActivityVMV2.N) != null) {
            qArchLiveData.observe(this.b, new C03GM(new ALambdaS477S0200000_4(this, constraintLayout, 68)), true);
        }
    }

    public static void U(View view, PlaybackModePresenter playbackModePresenter) {
        String str;
        PlaybackMode value;
        QArchLiveData<PlaybackMode> qArchLiveData;
        String str2;
        playbackModePresenter.getClass();
        String simpleName = null;
        if (view != null) {
            if (view.isSelected()) {
                LandscapeActivityVM landscapeActivityVMV = playbackModePresenter.V();
                if (landscapeActivityVMV != null) {
                    str2 = landscapeActivityVMV.g1;
                } else {
                    str2 = null;
                }
                LandscapeFeedItem landscapeFeedItem = playbackModePresenter.a;
                C23688099v c23688099v = PlaybackMode.Companion;
                int id = view.getId();
                c23688099v.getClass();
                MobDSLKt.LIZ("landscape_play_mode_click", new ALambdaS38S1300000_4(str2, landscapeFeedItem, C23688099v.LIZ(id), C23688099v.LIZ(view.getId()), 1));
            } else {
                C23688099v c23688099v2 = PlaybackMode.Companion;
                int id2 = view.getId();
                c23688099v2.getClass();
                PlaybackMode playbackModeLIZ = C23688099v.LIZ(id2);
                if (playbackModeLIZ != null) {
                    LandscapeActivityVM landscapeActivityVMV2 = playbackModePresenter.V();
                    if (landscapeActivityVMV2 != null) {
                        str = landscapeActivityVMV2.g1;
                    } else {
                        str = null;
                    }
                    LandscapeFeedItem landscapeFeedItem2 = playbackModePresenter.a;
                    LandscapeActivityVM landscapeActivityVMV3 = playbackModePresenter.V();
                    if (landscapeActivityVMV3 == null || (qArchLiveData = landscapeActivityVMV3.N) == null || (value = qArchLiveData.getValue()) == null) {
                        value = PlaybackMode.AUTO_NEXT;
                    }
                    MobDSLKt.LIZ("landscape_play_mode_click", new ALambdaS38S1300000_4(str, landscapeFeedItem2, value, playbackModeLIZ, 1));
                    LandscapeActivityVM landscapeActivityVMV4 = playbackModePresenter.V();
                    if (landscapeActivityVMV4 != null) {
                        landscapeActivityVMV4.Pl1(playbackModeLIZ);
                    }
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C817760Vvn.LJFF(playbackModeLIZ.getToastResId()), null, null, 0, true, null, false, 204, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(playbackModePresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.PlaybackModePresenter", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_PlaybackModePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
