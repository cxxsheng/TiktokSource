package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import X.C0XNL;
import android.graphics.Typeface;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class NormalAnchorView extends AbsAnchorView {
    public final AppCompatButton LIZJ;

    static {
        new Companion(0);
    }

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract void LJIILLIIL();

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public void LJIILIIL() {
        this.LIZ.addView(this.LIZJ);
        LJIILL();
        LJIILLIIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView$updateInner$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, NormalAnchorView$updateInner$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(NormalAnchorView$updateInner$1 normalAnchorView$updateInner$1, View view) {
                String simpleName;
                normalAnchorView$updateInner$1.a.LJIILJJIL();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(normalAnchorView$updateInner$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.an.NormalAnchorView$updateInner$1", "com_ss_android_ugc_aweme_miniapp_bdp_service_anchor_NormalAnchorView$updateInner$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LJIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        super(container, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        final AppCompatButton appCompatButton = new AppCompatButton(appContext.getApplicationContext());
        this.LIZJ = appCompatButton;
        appCompatButton.setGravity(17);
        appCompatButton.setCompoundDrawablePadding(LJIIIZ(4));
        appCompatButton.setElevation(LJIIIZ(3));
        appCompatButton.setSingleLine(true);
        appCompatButton.setStateListAnimator(null);
        appCompatButton.setAllCaps(false);
        appCompatButton.setTextSize(15.0f);
        appCompatButton.setPadding(LJIIIZ(24), 0, LJIIIZ(24), 0);
        BdpPool.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                final AppCompatButton appCompatButton2 = appCompatButton;
                BdpPool.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView$1$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appCompatButton2.setTypeface(typefaceDefaultFromStyle);
                    }
                });
            }
        });
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, LJIIIZ(54));
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatButton, layoutParams);
    }
}
