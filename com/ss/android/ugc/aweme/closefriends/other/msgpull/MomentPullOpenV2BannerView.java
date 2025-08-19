package com.ss.android.ugc.aweme.closefriends.other.msgpull;

import X.C0XNL;
import X.InterfaceC2244631CmY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullOpenV2BannerView;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPullOpenV2BannerView extends FrameLayout implements InterfaceC2244631CmY {
    public final Lazy a;
    public final Lazy b;
    public final MomentShootButtonView c;
    public final RoundedFrameLayout d;
    public final ImageView e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8935m;
    public int n;
    public NowCameraRatio o;

    private final CameraLayoutCalculator getLayoutCalculator() {
        return (CameraLayoutCalculator) this.b.getValue();
    }

    @Override // X.InterfaceC2244631CmY
    public final void LIZJ() {
        INowCameraComponentService nowComponentService = getNowComponentService();
        if (nowComponentService != null) {
            nowComponentService.LJIILJJIL(this.e);
        }
    }

    public Context getBackendContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final INowCameraComponentService getNowComponentService() {
        return (INowCameraComponentService) this.a.getValue();
    }

    @Override // X.InterfaceC2244631CmY
    public final void LIZ() {
        int screenWidth;
        int screenHeight;
        if (getWidth() > 0) {
            screenWidth = getWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth(getContext());
        }
        if (getHeight() > 0) {
            screenHeight = getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(getContext()) - ScreenUtils.getNavigationBarHeight(getContext());
        }
        LIZLLL(screenWidth, screenHeight);
    }

    @Override // X.InterfaceC2244631CmY
    public final void reset() {
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
        if (this.f) {
            this.d.setRadius(1);
        }
        this.f = false;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.oth.msgpull.MomentPullOpenV2BannerView", "com_ss_android_ugc_aweme_closefriends_other_msgpull_MomentPullOpenV2BannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2244631CmY
    public final void LIZIZ(int i) {
        if (getHeight() > 0 && this.d.getHeight() > 0) {
            int iAbs = Math.abs(i);
            int i2 = this.l;
            int i3 = this.k;
            boolean z = false;
            if (iAbs <= i2 + i3) {
                if (iAbs > i3) {
                    i2 = iAbs - i3;
                } else {
                    i2 = 0;
                }
            }
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin != i2) {
                marginLayoutParams.topMargin = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
            }
            if (iAbs > this.k) {
                z = true;
            }
            if (z != this.f) {
                if (z) {
                    CloseUtils.LJIIIIZZ(this.d);
                } else {
                    this.d.setRadius(1);
                }
            }
            this.f = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPullOpenV2BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(87));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 198));
        View.inflate(context, R.layout.__res_0x7f0d10a8, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cmf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (MomentShootButtonView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mm1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LIZLLL(ScreenUtils.getScreenWidth(context), ScreenUtils.getScreenHeight(context) - ScreenUtils.getNavigationBarHeight(context));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mXd
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                MomentPullOpenV2BannerView momentPullOpenV2BannerView = this.a;
                momentPullOpenV2BannerView.LIZLLL(momentPullOpenV2BannerView.getWidth(), this.a.getHeight());
                this.a.i = true;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.i
            r2 = 0
            if (r0 == 0) goto L2a
            int r0 = r3.h
            if (r0 != r4) goto L2a
            int r0 = r3.g
            if (r0 != r5) goto L2a
            com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService r0 = r3.getNowComponentService()
            if (r0 == 0) goto L16
            r0.refreshCameraRatio()
        L16:
            boolean r0 = X.C8284035j.LIZ()
            if (r0 == 0) goto L10b
            com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio r1 = r3.o
            com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService r0 = r3.getNowComponentService()
            if (r0 == 0) goto L108
            com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio r0 = r0.LJIIJJI()
        L28:
            if (r1 == r0) goto L10b
        L2a:
            r3.h = r4
            r3.g = r5
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r1 = r3.getLayoutCalculator()
            android.content.Context r0 = r3.getBackendContext()
            r1.LJIIJ(r4, r5, r0)
            boolean r0 = X.C8284035j.LIZ()
            if (r0 == 0) goto Ldd
            com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService r0 = r3.getNowComponentService()
            if (r0 == 0) goto Ldd
            com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService r0 = r3.getNowComponentService()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio r2 = r0.LJIIJJI()
        L4f:
            com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio r0 = com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio.One2One
            if (r2 != r0) goto Ldd
            r3.o = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            int r0 = r0.LJIILIIL()
            r3.l = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LJII()
            int r0 = r0.width()
            r3.j = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LJII()
            int r0 = r0.height()
            r3.k = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LJII()
            int r0 = r0.left
            r3.f8935m = r0
            int r1 = r3.h
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LJII()
            int r0 = r0.right
            int r1 = r1 - r0
            r3.n = r1
        L96:
            com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentShootButtonView r0 = r3.c
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            int r0 = r0.getRecordButtonBottomMargin()
            r1.bottomMargin = r0
            com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentShootButtonView r0 = r3.c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            com.ss.android.ugc.aweme.views.RoundedFrameLayout r0 = r3.d
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r0 = r3.l
            r1.topMargin = r0
            int r0 = r3.j
            r1.width = r0
            int r0 = r3.k
            r1.height = r0
            boolean r0 = X.C8284035j.LIZ()
            if (r0 == 0) goto Ld7
            int r0 = r3.f8935m
            r1.leftMargin = r0
            int r0 = r3.n
            r1.rightMargin = r0
        Ld7:
            com.ss.android.ugc.aweme.views.RoundedFrameLayout r0 = r3.d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            return
        Ldd:
            com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio r0 = com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio.Four2Three
            r3.o = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            int r0 = r0.LIZJ()
            r3.l = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LIZLLL()
            int r0 = r0.width()
            r3.j = r0
            com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator r0 = r3.getLayoutCalculator()
            android.graphics.Rect r0 = r0.LIZLLL()
            int r0 = r0.height()
            r3.k = r0
            goto L96
        L108:
            r0 = r2
            goto L28
        L10b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullOpenV2BannerView.LIZLLL(int, int):void");
    }
}
