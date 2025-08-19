package com.ss.android.ugc.aweme.share.improve.ui;

import X.AbstractC20673315oG;
import X.C1846860y3F;
import X.C20689415qr;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.share.improve.ui.BottomShareDialogProxy;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadProgressBar;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadProgressLayout;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BottomShareDialogProxy extends C20689415qr {
    public View LJJIFFI;
    public LinearLayout LJJII;
    public ActivityStack.OnAppBackGroundListener LJJIII;
    public C1846860y3F LJJIIJ;

    @Override // X.AbstractC20683915py
    public final int LJIIJ() {
        return R.layout.__res_0x7f0d3359;
    }

    @Override // X.C20689415qr
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3358;
    }

    @Override // X.AbstractC20683915py
    public final boolean LJIILIIL() {
        return !OutsideShareRecomIMExperiment.LIZIZ();
    }

    @Override // X.C20689415qr, X.C297980BfN
    public final void LIZ() {
        Function0<Unit> function0;
        super.LIZ();
        C1846860y3F c1846860y3F = this.LJJIIJ;
        if (c1846860y3F != null && (function0 = c1846860y3F.LJIILIIL) != null) {
            function0.invoke();
        }
        ActivityStack.removeAppBackGroundListener(this.LJJIII);
    }

    @Override // X.AbstractC20683915py, X.C297980BfN
    public final void LIZLLL() {
        LIZJ().setContentView(R.layout.__res_0x7f0d3366);
        LJIIL();
        if (OutsideShareRecomIMExperiment.LIZJ()) {
            IMProxy.get().getShareService().LJIIZILJ(this.LJIILIIL.getAid());
        }
    }

    @Override // X.AbstractC20683915py
    public final void LJIIJJI() {
        this.LIZIZ = new BottomSheetShareDialog(this.LIZ, this);
        LIZJ().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.15qv
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                BottomShareDialogProxy bottomShareDialogProxy = this.a;
                bottomShareDialogProxy.LJIIIIZZ(bottomShareDialogProxy.LJII);
            }
        });
        if (OutsideShareRecomIMExperiment.LIZ() > -1) {
            if (this.LJJIII == null) {
                this.LJJIII = new ActivityStack.OnAppBackGroundListener() { // from class: com.ss.android.ugc.aweme.share.improve.ui.BottomShareDialogProxy$register$1
                    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                    public final void onAppBackground() {
                    }

                    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                    public final void onAppForeground() {
                        this.a.getClass();
                        BottomShareDialogProxy bottomShareDialogProxy = this.a;
                        C1846860y3F c1846860y3F = bottomShareDialogProxy.LJJIIJ;
                        if (c1846860y3F != null) {
                            c1846860y3F.LJIIJJI = true;
                        }
                        Boolean boolValueOf = Boolean.valueOf(bottomShareDialogProxy.LJII);
                        Boolean boolValueOf2 = Boolean.valueOf(this.a.LJIJ);
                        BottomShareDialogProxy bottomShareDialogProxy2 = this.a;
                        Aweme aweme = bottomShareDialogProxy2.LJIILIIL;
                        String str = bottomShareDialogProxy2.LJIILL;
                        String string = bottomShareDialogProxy2.LJIILJJIL.getExtras().getString("panel_type", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        ShareDownloadExtensionsKt.LIZLLL(boolValueOf, boolValueOf2, aweme, str, string, this.a.LJIIZILJ.key(), AFLambdaS365S0000000_12.get$arr$(683));
                    }
                };
            }
            ActivityStack.addAppBackGroundListener(this.LJJIII);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    @Override // X.AbstractC20683915py
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            r14 = this;
            r0 = 2131392827(0x7f0a793b, float:1.8406293E38)
            android.view.View r0 = r14.LIZIZ(r0)
            r14.LJJIFFI = r0
            r0 = 2131393364(0x7f0a7b54, float:1.8407382E38)
            android.view.View r0 = r14.LIZIZ(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r14.LJJII = r0
            android.app.Dialog r1 = r14.LIZJ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.ui.BottomSheetShareDialog"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.google.android.material.bottomsheet.BottomSheetDialog r1 = (com.google.android.material.bottomsheet.BottomSheetDialog) r1
            android.view.View r0 = r14.LJJIFFI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2 = 0
            X.C811450Vlc.LIZ(r1, r0, r2, r2)
            r5 = 1
            r14.LJJ = r5
            super.LJIIL()
            android.app.Activity r0 = r14.LJIILLIIL
            if (r0 == 0) goto L46
            android.content.Intent r0 = r0.getIntent()
            if (r0 == 0) goto L46
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L46
            java.lang.String r0 = "scene"
            java.lang.String r13 = r1.getString(r0)
            if (r13 != 0) goto L48
        L46:
            java.lang.String r13 = ""
        L48:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r14.LJIILJJIL
            java.lang.String r6 = "panel_type"
            r3 = 0
            if (r0 == 0) goto Ld2
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto Ld2
            java.lang.String r1 = r0.getString(r6)
        L59:
            java.lang.String r0 = "share_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r4 = "outside_share"
            if (r0 != 0) goto Lcf
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r14.LJIILJJIL
            if (r0 == 0) goto L71
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L71
            java.lang.String r3 = r0.getString(r6)
        L71:
            java.lang.String r0 = "sub_share_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto Lcf
            r10 = r4
        L7a:
            X.0y3F r6 = new X.0y3F
            android.view.View r7 = r14.LJJIFFI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            android.widget.LinearLayout r8 = r14.LJJII
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.String r9 = r14.LJIILL
            java.lang.String r11 = "outside_share_more"
            kotlin.jvm.internal.ALambdaS873S0100000_42 r12 = new kotlin.jvm.internal.ALambdaS873S0100000_42
            r0 = 568(0x238, float:7.96E-43)
            r12.<init>(r14, r0)
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.LJIILIIL
            r6.LJIIJ = r0
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r14.LJIILJJIL
            r6.LJIIIZ = r0
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            android.os.Bundle r1 = r0.getExtras()
            java.lang.String r0 = "multi_share_panel_model"
            r1.putBundle(r0, r3)
            java.lang.String r0 = "enter_method"
            r3.putString(r0, r4)
            r6.LJII = r5
            r14.LJJIIJ = r6
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r1 = r0.getShareService()
            X.0y3F r0 = r14.LJJIIJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.LJJJJL(r0)
            android.view.View r0 = r14.LJJIFFI
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = LJIIZILJ(r0)
            if (r0 == 0) goto Lce
            r0.setMotionEventSplittingEnabled(r2)
        Lce:
            return
        Lcf:
            java.lang.String r10 = "click_share_button"
            goto L7a
        Ld2:
            r1 = r3
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.ui.BottomShareDialogProxy.LJIIL():void");
    }

    public static CoordinatorLayout LJIIZILJ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof CoordinatorLayout) {
            return (CoordinatorLayout) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LJIIZILJ(view2);
    }

    @Override // X.AbstractC20683915py
    public final void LJI(FrameLayout operationContainer) {
        Intrinsics.checkNotNullParameter(operationContainer, "operationContainer");
        super.LJI(operationContainer);
        try {
            Drawable background = ((LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id.prr)).getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setCornerRadius(UIUtils.dip2Px(this.LIZ, 4.0f));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.bot18", "apro50v", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // X.C20689415qr, X.AbstractC20683915py
    public final void LJFF(FrameLayout operationContainer) {
        Intrinsics.checkNotNullParameter(operationContainer, "operationContainer");
        super.LJFF(operationContainer);
        try {
            ((ShareDownloadProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id.x2s)).setCornerRadius(UIUtils.dip2Px(this.LIZ, 4.0f));
            ((ShareDownloadProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id.x2f)).LJFF(this.LJIIZILJ, this.LIZ);
            Drawable background = ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(operationContainer, R.id._2___res_0x7f0abdea)).getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setCornerRadius(UIUtils.dip2Px(this.LIZ, 4.0f));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.bot18", "aope1v", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomShareDialogProxy(Aweme aweme, SharePackage sharePackage, String enterFrom, AbstractC20673315oG content, Activity activity, InterfaceC1094210eTI channel, boolean z, boolean z2) {
        super(aweme, sharePackage, enterFrom, content, activity, channel, z, z2);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
    }
}
