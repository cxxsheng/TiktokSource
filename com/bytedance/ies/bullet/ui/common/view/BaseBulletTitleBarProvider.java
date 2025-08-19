package com.bytedance.ies.bullet.ui.common.view;

import X.C1540120q4V;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BaseBulletTitleBarProvider implements IBulletViewProvider.IBulletTitleBarProvider {
    public IBulletViewProvider.IBulletTitleBar LIZ;
    public boolean LIZIZ;
    public Context LIZJ;
    public BDXPageModel LIZLLL;

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final BDXPageModel getInitParams() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public IBulletViewProvider.IBulletTitleBar provideTitleBar() {
        return IBulletViewProvider.IBulletTitleBarProvider.DefaultImpls.provideTitleBar(this);
    }

    public final IBulletViewProvider.IBulletTitleBar LIZIZ() {
        IBulletViewProvider.IBulletTitleBar iBulletTitleBar = this.LIZ;
        if (iBulletTitleBar != null) {
            return iBulletTitleBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bulletTitleBar");
        return null;
    }

    public final Context getContext() {
        Context context = this.LIZJ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void LIZ() {
        LIZIZ().setTitleBarBackgroundColor(0);
        TextView titleView = LIZIZ().getTitleView();
        if (titleView != null) {
            titleView.setVisibility(0);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setDefaultTitle(CharSequence defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        LIZIZ().setDefaultTitle(defaultTitle);
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setCloseAllListener(View.OnClickListener click) {
        Intrinsics.checkNotNullParameter(click, "click");
        ImageView closeAllView = LIZIZ().getCloseAllView();
        if (closeAllView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeAllView, click);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setBackListener(View.OnClickListener click) {
        Intrinsics.checkNotNullParameter(click, "click");
        ImageView backView = LIZIZ().getBackView();
        if (backView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backView, click);
            CharSequence contentDescription = backView.getContentDescription();
            if (contentDescription == null || contentDescription.length() == 0) {
                backView.setContentDescription("返回");
                ViewCompat.setAccessibilityDelegate(backView, new AccessibilityDelegateCompat() { // from class: X.05AM
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setClassName(Button.class.getName());
                        info.setContentDescription("返回");
                    }
                });
            }
        }
    }

    public void LIZJ(BDXPageModel uiModel) {
        int i;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        NavBtnType value = uiModel.getNavBtnType().getValue();
        if (value == null) {
            i = -1;
        } else {
            i = C1540120q4V.LIZ[value.ordinal()];
        }
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView reportView = LIZIZ().getReportView();
                    if (reportView != null) {
                        reportView.setVisibility(8);
                    }
                    ImageView shareView = LIZIZ().getShareView();
                    if (shareView != null) {
                        shareView.setVisibility(0);
                    }
                    ImageView shareView2 = LIZIZ().getShareView();
                    if (shareView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareView2, new ACListenerS40S0100000_2(this, 1084));
                    }
                }
            } else {
                ImageView shareView3 = LIZIZ().getShareView();
                if (shareView3 != null) {
                    shareView3.setVisibility(8);
                }
                ImageView reportView2 = LIZIZ().getReportView();
                if (reportView2 != null) {
                    reportView2.setVisibility(0);
                }
                ImageView reportView3 = LIZIZ().getReportView();
                if (reportView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(reportView3, new ACListenerS40S0100000_2(this, 1083));
                }
            }
        } else {
            ImageView shareView4 = LIZIZ().getShareView();
            if (shareView4 != null) {
                shareView4.setVisibility(8);
            }
            ImageView reportView4 = LIZIZ().getReportView();
            if (reportView4 != null) {
                reportView4.setVisibility(8);
            }
        }
        ImageView moreButtonView = LIZIZ().getMoreButtonView();
        if (moreButtonView != null) {
            if (!Intrinsics.areEqual(uiModel.getShowMoreButton().getValue(), Boolean.TRUE)) {
                i2 = 8;
            }
            moreButtonView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(moreButtonView, new ACListenerS40S0100000_2(this, 1085));
        }
        Integer value2 = uiModel.getTitleBarStyle().getValue();
        if (value2 != null && value2.intValue() == 1) {
            LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View initWithParams(android.content.Context r9, android.net.Uri r10, com.bytedance.ies.bullet.service.schema.model.BDXPageModel r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r8.LIZIZ
            if (r0 == 0) goto L17
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            android.view.View r0 = r0.getTitleBarRoot()
            return r0
        L17:
            r0 = 1
            r8.LIZIZ = r0
            r8.LIZLLL = r11
            r8.LIZJ = r9
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.provideTitleBar()
            if (r0 != 0) goto L29
            com.bytedance.ies.bullet.ui.common.view.DefaultBulletTitleBar r0 = new com.bytedance.ies.bullet.ui.common.view.DefaultBulletTitleBar
            r0.<init>(r9)
        L29:
            r8.LIZ = r0
            if (r11 == 0) goto Lf1
            com.bytedance.ies.bullet.service.sdk.param.UIColorParam r0 = r11.getNavBarColor()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L44
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            r0.setTitleBarBackgroundColor(r1)
        L44:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            android.widget.TextView r1 = r0.getTitleView()
            if (r1 == 0) goto L5f
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r11.getTitle()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L5c
            java.lang.String r0 = ""
        L5c:
            r1.setText(r0)
        L5f:
            com.bytedance.ies.bullet.service.sdk.param.UIColorParam r0 = r11.getTitleColor()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lee
            int r7 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            android.widget.TextView r0 = r0.getTitleView()
            if (r0 == 0) goto L7c
            r0.setTextColor(r7)
        L7c:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            android.widget.ImageView r6 = r0.getBackView()
            if (r6 == 0) goto Lee
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            r5 = 2131243356(0x7f08315c, float:1.810313E38)
            if (r1 < r0) goto Ld2
            android.content.Context r0 = r8.getContext()     // Catch: android.content.res.Resources.NotFoundException -> Lac
            android.content.res.Resources r2 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> Lac
            android.content.Context r0 = r8.getContext()     // Catch: android.content.res.Resources.NotFoundException -> Lac
            android.content.res.Resources$Theme r1 = r0.getTheme()     // Catch: android.content.res.Resources.NotFoundException -> Lac
            r0 = 2131243357(0x7f08315d, float:1.8103132E38)
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat r0 = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.create(r2, r0, r1)     // Catch: android.content.res.Resources.NotFoundException -> Lac
            if (r0 == 0) goto Lfa
            r0.setTint(r7)     // Catch: android.content.res.Resources.NotFoundException -> Lac
            goto Leb
        Lac:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.ui.com.v.bas206"
            java.lang.String r2 = "app1p"
            java.lang.String r1 = "android/content/res/Resources$NotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r1 = r0.getResources()
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r1, r5, r0)
            if (r0 == 0) goto Lfa
            androidx.core.graphics.drawable.DrawableCompat.setTint(r0, r7)
            goto Leb
        Ld2:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r1 = r0.getResources()
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r1, r5, r0)
            if (r0 == 0) goto Lfa
            androidx.core.graphics.drawable.DrawableCompat.setTint(r0, r7)
        Leb:
            r6.setImageDrawable(r0)
        Lee:
            r8.LIZJ(r11)
        Lf1:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r8.LIZIZ()
            android.view.View r0 = r0.getTitleBarRoot()
            return r0
        Lfa:
            r0 = 0
            goto Leb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider.initWithParams(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.service.schema.model.BDXPageModel):android.view.View");
    }
}
