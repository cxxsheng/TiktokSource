package com.bytedance.android.sif.views;

import X.C0XNL;
import X.C1033960cu7;
import X.InterfaceC1034020cuD;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SifOpenURLHintLayout extends C1033960cu7 implements View.OnClickListener {
    public InterfaceC1034020cuD k;
    public boolean l;

    @Override // X.C1033960cu7
    public boolean getCanScaleContent() {
        return false;
    }

    @Override // X.C1033960cu7
    public boolean getCanScroll() {
        return this.l;
    }

    public final InterfaceC1034020cuD getOpenUrlHintConfig() {
        return this.k;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, SifOpenURLHintLayout.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C1033960cu7, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.SifOpenURLHintLayout", "com_bytedance_android_sif_views_SifOpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        if (com.ss.android.downloadlib.utils.ToolUtils.isInstalledApp(r6, r1) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setOpenUrlHintConfig(X.InterfaceC1034020cuD r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            r3 = 1
            r7 = 0
            if (r9 == 0) goto Ld1
            int r0 = r9.getTipsType()
            if (r0 != r3) goto Ld1
            r0 = 1
        Lb:
            r5 = 0
            if (r0 == 0) goto Ld4
            java.lang.String r1 = r9.getOpenUrl()
            com.bytedance.ies.android.base.runtime.depend.IHostContextDepend r0 = X.C1544500qBZ.LIZLLL
            if (r0 == 0) goto Ld4
            android.app.Application r0 = r0.getApplication()
            if (r0 == 0) goto Ld4
            android.content.Context r6 = r0.getApplicationContext()
            if (r6 == 0) goto Ld4
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld4
            android.net.Uri r4 = android.net.Uri.parse(r1)
            java.lang.String r0 = r4.getScheme()
            if (r0 == 0) goto Ld4
            java.lang.String r2 = r4.getScheme()
            if (r2 == 0) goto Lce
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L48:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld4
            boolean r0 = X.C1557850qX6.LIZLLL(r1)
            if (r0 != 0) goto L64
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r1.<init>(r0)
            r1.setData(r4)
            boolean r0 = com.ss.android.downloadlib.utils.ToolUtils.isInstalledApp(r6, r1)
            if (r0 == 0) goto Ld4
        L64:
            android.view.View r4 = r8.getHeader()
            if (r4 != 0) goto L79
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131571980(0x7f0d350c, float:1.8769658E38)
            android.view.View r4 = r1.inflate(r0, r8)
        L79:
            r0 = 2131402485(0x7f0a9ef5, float:1.8425882E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r6 = (android.widget.TextView) r6
            java.lang.String r5 = r9.getScheme()
            if (r5 == 0) goto L8e
            int r0 = r5.length()
            if (r0 != 0) goto L99
        L8e:
            android.content.res.Resources r1 = r8.getResources()
            r0 = 2131854270(0x7f1183be, float:1.934221E38)
            java.lang.String r5 = r1.getString(r0)
        L99:
            java.lang.String r0 = "if (schemaName.isNullOrE…se\n            schemaName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            android.content.res.Resources r2 = r8.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r1[r7] = r5
            r0 = 2131854271(0x7f1183bf, float:1.9342212E38)
            java.lang.String r1 = r2.getString(r0, r1)
            java.lang.String r0 = "resources.getString(R.st…f_open_url_title, schema)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.setText(r1)
            r0 = 2131402483(0x7f0a9ef3, float:1.8425877E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r8)
            r0 = 2131402481(0x7f0a9ef1, float:1.8425873E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r8)
            r8.l = r3
            r8.k = r9
            return
        Lce:
            r1 = r5
            goto L48
        Ld1:
            r0 = 0
            goto Lb
        Ld4:
            r8.l = r7
            r8.k = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sif.views.SifOpenURLHintLayout.setOpenUrlHintConfig(X.0cuD):void");
    }

    public SifOpenURLHintLayout(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        new LinkedHashMap();
        super(context, attrs);
        setHeaderId(R.id.ya7);
    }

    public static void LIZIZ(final SifOpenURLHintLayout sifOpenURLHintLayout, View v) throws Resources.NotFoundException {
        sifOpenURLHintLayout.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.ya6) {
            InterfaceC1034020cuD interfaceC1034020cuD = sifOpenURLHintLayout.k;
            if (interfaceC1034020cuD != null) {
                interfaceC1034020cuD.openWithOpenUrl(interfaceC1034020cuD.getOpenUrl());
                interfaceC1034020cuD.onJumpEvent();
            }
        } else if (id == R.id.ya4) {
            final View header = sifOpenURLHintLayout.getHeader();
            if (header != null) {
                TimonTransmit.android_view_View_postDelayed(sifOpenURLHintLayout, new Runnable() { // from class: X.0cu9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (header.getMeasuredHeight() <= 0) {
                            C1033960cu7 c1033960cu7 = sifOpenURLHintLayout;
                            c1033960cu7.measureChild(header, c1033960cu7.d, c1033960cu7.e);
                        }
                        final ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(sifOpenURLHintLayout, "scrollOffset", sifOpenURLHintLayout.getScrollOffset(), 0);
                        objectAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfInt.setDuration(250L);
                        objectAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(sifOpenURLHintLayout, 42));
                        final C1033960cu7 c1033960cu72 = sifOpenURLHintLayout;
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0cuC
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                c1033960cu72.j = null;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                c1033960cu72.j = null;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator, boolean z) {
                                Animator animator2 = c1033960cu72.j;
                                if (animator2 != null) {
                                    animator2.cancel();
                                }
                                c1033960cu72.j = objectAnimatorOfInt;
                            }
                        });
                        objectAnimatorOfInt.start();
                    }
                }, 0L);
            }
            InterfaceC1034020cuD interfaceC1034020cuD2 = sifOpenURLHintLayout.k;
            if (interfaceC1034020cuD2 != null) {
                interfaceC1034020cuD2.onCloseEvent();
            }
            sifOpenURLHintLayout.setOpenUrlHintConfig(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + sifOpenURLHintLayout.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.SifOpenURLHintLayout", "com_bytedance_android_sif_views_SifOpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
