package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

import X.C0XNL;
import X.C100I;
import X.C100K;
import X.C192285104i;
import X.C19322910bw;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserSkeletonItemView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class RecUserSkeletonItemView extends AbsRecUserItemView<C100I> {
    public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 82, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public boolean e;
    public final C19322910bw f;
    public View g;

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        LJII();
    }

    private final int getShadowWidth() {
        return getScreenWidth();
    }

    private final int getScreenWidth() {
        return UIUtils.getScreenWidth(getContext());
    }

    private final int getCellCount() {
        return Math.max((int) Math.ceil(UIUtils.getScreenHeight(getContext()) / h), 5);
    }

    private final View getFirstSkeletonCellView() {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vxe);
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZJ() {
        Animation animation;
        View view = this.g;
        if (view != null && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        View view2 = this.g;
        if (view2 != null) {
            view2.setAnimation(null);
        }
    }

    private final int getMaskBgColor() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(ViewExtensionFunctionsKt.getBitmapFromView(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView), iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
    }

    public final void LJ() {
        int i;
        View frameLayout = new FrameLayout(getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        int[] iArr = new int[3];
        iArr[0] = 0;
        int i2 = this.f.LIZIZ;
        if (i2 == 1 || (i2 == 0 && !TiktokSkinHelper.isNightMode())) {
            i = -1845493761;
        } else {
            i = 352321535;
        }
        iArr[1] = i;
        iArr[2] = 0;
        gradientDrawable.setColors(iArr);
        frameLayout.setBackground(gradientDrawable);
        addView(frameLayout, getShadowWidth(), -1);
        this.g = frameLayout;
    }

    public final void LJII() {
        Animation animation;
        if (!this.e) {
            return;
        }
        View view = this.g;
        if (view != null && (animation = view.getAnimation()) != null) {
            if (!animation.hasStarted() || animation.hasEnded()) {
                animation.start();
                return;
            }
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(-getShadowWidth(), getScreenWidth(), 0.0f, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(1);
        translateAnimation.setInterpolator(new LinearInterpolator());
        View view2 = this.g;
        if (view2 != null) {
            view2.setAnimation(translateAnimation);
        }
        translateAnimation.start();
    }

    public final void LIZLLL() {
        Object objCreateFailure;
        LinearLayout linearLayout;
        View firstSkeletonCellView;
        try {
            linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            firstSkeletonCellView = getFirstSkeletonCellView();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.co.it.v.ver5.rec148", "amas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (firstSkeletonCellView == null) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(firstSkeletonCellView, iArr);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(firstSkeletonCellView.getMeasuredWidth(), firstSkeletonCellView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawColor(getMaskBgColor());
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ygw);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        Rect rectLJFF = LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yg__res_0x7f0a9ff0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        Rect rectLJFF2 = LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yg4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
            return;
        }
        Rect rectLJFF3 = LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, iArr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ygx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
            return;
        }
        Rect rectLJFF4 = LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, iArr);
        canvas.drawCircle(rectLJFF.centerX(), rectLJFF.centerY(), rectLJFF.width() / 2.0f, paint);
        canvas.drawRect(rectLJFF2, paint);
        canvas.drawRect(rectLJFF3, paint);
        canvas.drawRect(rectLJFF4, paint);
        int cellCount = getCellCount();
        for (int i = 0; i < cellCount; i++) {
            View view = new View(getContext());
            view.setBackground(new BitmapDrawable(view.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            linearLayout.addView(view, -1, h);
        }
        addView(linearLayout, -1, -2);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.rec148", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserSkeletonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserSkeletonItemView(C192285104i recUserContext) throws Throwable {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        this.f = recUserContext.b.LJ.LJ;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setId(R.id.vxe);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserSkeletonItemView.addCellView()");
        addView(linearLayout, -1, -2);
        int cellCount = getCellCount();
        for (int i = 0; i < cellCount; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2cd1, linearLayout, true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Wcr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
                this.a.LIZLLL();
                RecUserSkeletonItemView recUserSkeletonItemView = this.a;
                recUserSkeletonItemView.e = true;
                recUserSkeletonItemView.LJII();
            }
        });
    }

    public static Rect LJFF(View view, int[] iArr) {
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }
}
