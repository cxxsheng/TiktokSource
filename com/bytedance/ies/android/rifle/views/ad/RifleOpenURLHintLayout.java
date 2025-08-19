package com.bytedance.ies.android.rifle.views.ad;

import X.C0XNL;
import X.RunnableC1034040cuF;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.android.rifle.views.HeaderFrameLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class RifleOpenURLHintLayout extends HeaderFrameLayout implements View.OnClickListener {
    public IOpenUrlHintConfig k;
    public boolean l;

    @Override // com.bytedance.ies.android.rifle.views.HeaderFrameLayout
    public boolean getCanScaleContent() {
        return false;
    }

    @Override // com.bytedance.ies.android.rifle.views.HeaderFrameLayout
    public boolean getCanScroll() {
        return this.l;
    }

    public final IOpenUrlHintConfig getOpenUrlHintConfig() {
        return this.k;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, RifleOpenURLHintLayout.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // com.bytedance.ies.android.rifle.views.HeaderFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.ad.RifleOpenURLHintLayout", "com_bytedance_ies_android_rifle_views_ad_RifleOpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (com.ss.android.common.util.ToolUtils.isInstalledApp(r6, r1) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setOpenUrlHintConfig(com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            r5 = 0
            if (r9 == 0) goto Ld8
            int r0 = r9.getTipsType()
            r2 = 1
            if (r0 != r2) goto Ld8
            java.lang.String r1 = r9.getOpenUrl()
            com.bytedance.ies.android.base.runtime.depend.IHostContextDepend r0 = X.C1544500qBZ.LIZLLL
            if (r0 == 0) goto Ld8
            android.app.Application r0 = r0.getApplication()
            if (r0 == 0) goto Ld8
            android.content.Context r6 = r0.getApplicationContext()
            if (r6 == 0) goto Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld8
            android.net.Uri r4 = android.net.Uri.parse(r1)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            java.lang.String r0 = r4.getScheme()
            if (r0 == 0) goto Ld8
            java.lang.String r3 = r4.getScheme()
            if (r3 != 0) goto L3b
            java.lang.String r3 = ""
        L3b:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "Locale.getDefault()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r1 = r3.toLowerCase(r1)
            java.lang.String r0 = "(this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld8
            boolean r0 = X.C1557890qXA.LIZIZ(r1)
            if (r0 != 0) goto L69
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r1.<init>(r0)
            r1.setData(r4)
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r6, r1)
            if (r0 == 0) goto Ld8
        L69:
            android.view.View r4 = r8.getHeader()
            if (r4 != 0) goto L7e
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131569899(0x7f0d2ceb, float:1.8765437E38)
            android.view.View r4 = r1.inflate(r0, r8)
        L7e:
            r0 = 2131399013(0x7f0a9165, float:1.841884E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            java.lang.String r0 = "header.findViewById<Text….rifle_ad_open_url_title)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
            android.widget.TextView r7 = (android.widget.TextView) r7
            java.lang.String r6 = r9.getScheme()
            if (r6 == 0) goto L98
            int r0 = r6.length()
            if (r0 != 0) goto La3
        L98:
            android.content.res.Resources r1 = r8.getResources()
            r0 = 2131850953(0x7f1176c9, float:1.9335483E38)
            java.lang.String r6 = r1.getString(r0)
        La3:
            java.lang.String r0 = "if (schemaName.isNullOrE…se\n            schemaName"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
            android.content.res.Resources r3 = r8.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r1[r5] = r6
            r0 = 2131850954(0x7f1176ca, float:1.9335485E38)
            java.lang.String r1 = r3.getString(r0, r1)
            java.lang.String r0 = "resources.getString(R.st…e_open_url_title, schema)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r7.setText(r1)
            r0 = 2131399011(0x7f0a9163, float:1.8418835E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r8)
            r0 = 2131399009(0x7f0a9161, float:1.8418831E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r8)
            r8.l = r2
            r8.k = r9
            return
        Ld8:
            r8.l = r5
            r0 = 0
            r8.k = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.views.ad.RifleOpenURLHintLayout.setOpenUrlHintConfig(com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig):void");
    }

    public RifleOpenURLHintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setHeaderId(R.id.v9g);
    }

    public static void LIZIZ(RifleOpenURLHintLayout rifleOpenURLHintLayout, View view) throws Resources.NotFoundException {
        rifleOpenURLHintLayout.getClass();
        int id = view.getId();
        if (id == R.id.v9f) {
            IOpenUrlHintConfig iOpenUrlHintConfig = rifleOpenURLHintLayout.k;
            if (iOpenUrlHintConfig != null) {
                iOpenUrlHintConfig.openWithOpenUrl(iOpenUrlHintConfig.getOpenUrl());
                iOpenUrlHintConfig.onJumpEvent();
            }
        } else if (id == R.id.v9d) {
            View header = rifleOpenURLHintLayout.getHeader();
            if (header != null) {
                TimonTransmit.android_view_View_postDelayed(rifleOpenURLHintLayout, new RunnableC1034040cuF(rifleOpenURLHintLayout, header, rifleOpenURLHintLayout), 0L);
            }
            IOpenUrlHintConfig iOpenUrlHintConfig2 = rifleOpenURLHintLayout.k;
            if (iOpenUrlHintConfig2 != null) {
                iOpenUrlHintConfig2.onCloseEvent();
            }
            rifleOpenURLHintLayout.setOpenUrlHintConfig(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + rifleOpenURLHintLayout.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.ad.RifleOpenURLHintLayout", "com_bytedance_ies_android_rifle_views_ad_RifleOpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
