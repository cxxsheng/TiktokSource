package com.ss.android.ugc.aweme.challenge.ui.title;

import X.C08SH;
import Y.AObjectS158S0100000_20;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FormatTitleBarWidget extends AbsTitleBarWidget {

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f8880m;
    public DmtTextView n;
    public View o;
    public View p;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d065c;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public FormatTitleBarWidget(MutableLiveData<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8880m = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget
    public final void setAlpha(float f) {
        View view = this.o;
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = this.p;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oi_res_0x7f0aadae);
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0n2_res_0x7f0aad9a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._0re_res_0x7f0aae22), new View.OnClickListener() { // from class: X.04tr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1286004tr.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1286004tr viewOnClickListenerC1286004tr, View view2) {
                String simpleName;
                viewOnClickListenerC1286004tr.getClass();
                EventBusWrapper.post(new Object() { // from class: X.04ts
                });
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1286004tr.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.tit1.FormatTitleBarWidget$onBindViewNotNull$1", "com_ss_android_ugc_aweme_challenge_ui_title_FormatTitleBarWidget$onBindViewNotNull$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setMaxWidth((UIUtils.getScreenWidth(this.a) - C08SH.LIZ(16)) - C08SH.LIZ(48));
        }
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(22)).observe(getLifecycleOwner(), new AObjectS158S0100000_20(this, 13));
        this.f8880m.setValue(Unit.INSTANCE);
    }
}
