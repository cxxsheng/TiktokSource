package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import X.C2013607nv;
import X.C2227308hI;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLoadingModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PlayableLoadingMaskView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    private final LinearLayout getLoadingCapsuleContainer() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final SmartImageView getLoadingCapsuleIcon() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final TextView getLoadingCapsuleSubtitle() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getLoadingCapsuleTitle() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final LinearLayout getLoadingContentContainer() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final SmartImageView getLoadingContentIcon() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final View getLoadingBottomMaskView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final TextView getLoadingContentSubtitle() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView getLoadingContentTitle() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final View getLoadingTopMaskView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ObjectAnimator D1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getLoadingCapsuleContainer(), "translationY", getLoadingContentContainer().getHeight() - UnitUtils.dp2px(119.0d));
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator E1() {
        LinearLayout loadingCapsuleContainer = getLoadingCapsuleContainer();
        ViewGroup.LayoutParams layoutParams = loadingCapsuleContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = UnitUtils.dp2px(36.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingCapsuleContainer, layoutParams2);
        loadingCapsuleContainer.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(loadingCapsuleContainer, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator P1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getLoadingContentIcon(), "translationY", getLoadingContentIcon().getY(), getLoadingContentContainer().getHeight() - UnitUtils.dp2px(119.0d));
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    public final List<ObjectAnimator> I1() {
        float height = getLoadingContentContainer().getHeight() - UnitUtils.dp2px(139.0d);
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getLoadingContentIcon(), "translationY", height);
        objectAnimatorOfFloat.setDuration(50L);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getLoadingCapsuleContainer(), "translationY", height);
        objectAnimatorOfFloat2.setDuration(50L);
        arrayList.add(objectAnimatorOfFloat2);
        return arrayList;
    }

    public final List<ObjectAnimator> L1() {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getLoadingContentIcon(), "scaleX", 1.0f, 0.4f);
        objectAnimatorOfFloat.setDuration(250L);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getLoadingContentIcon(), "scaleY", 1.0f, 0.4f);
        objectAnimatorOfFloat2.setDuration(250L);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getLoadingContentIcon(), "X", getLoadingContentIcon().getX(), (getLoadingCapsuleIcon().getX() + getLoadingCapsuleContainer().getX()) - UnitUtils.dp2px(36.0d));
        objectAnimatorOfFloat3.setDuration(350L);
        arrayList.add(objectAnimatorOfFloat3);
        return arrayList;
    }

    public final void T1() {
        AnimatorSet animatorSet = new AnimatorSet();
        float height = getLoadingContentContainer().getHeight() - UnitUtils.dp2px(159.0d);
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getLoadingContentIcon(), "translationY", height);
        objectAnimatorOfFloat.setDuration(100L);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getLoadingCapsuleContainer(), "translationY", height);
        objectAnimatorOfFloat2.setDuration(100L);
        arrayList.add(objectAnimatorOfFloat2);
        animatorSet.playTogether(CollectionsKt___CollectionsKt.toList(arrayList));
        AnimatorSet animatorSet2 = new AnimatorSet();
        float height2 = getLoadingContentContainer().getHeight() - UnitUtils.dp2px(89.0d);
        ArrayList arrayList2 = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getLoadingContentIcon(), "translationY", height2);
        objectAnimatorOfFloat3.setDuration(100L);
        arrayList2.add(objectAnimatorOfFloat3);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getLoadingCapsuleContainer(), "translationY", height2);
        objectAnimatorOfFloat4.setDuration(100L);
        arrayList2.add(objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getLoadingContentIcon(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat5, new C2013607nv(getLoadingContentIcon()));
        arrayList2.add(objectAnimatorOfFloat5);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getLoadingCapsuleContainer(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new C2013607nv(getLoadingCapsuleContainer()));
        arrayList2.add(objectAnimatorOfFloat6);
        animatorSet2.playTogether(CollectionsKt___CollectionsKt.toList(arrayList2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        animatorSet3.start();
    }

    public final void V1(CoroutineScope coroutineScope) {
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PlayableLoadingMaskView$startLoadingAnimation$1(this, null), 3, null);
    }

    public static ObjectAnimator H1(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C2013607nv(view));
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.pla59", "com_ss_android_ugc_aweme_playable_feed_view_PlayableLoadingMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void Q1(PlayableLoadingModel loadingData) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(loadingData.getBackgroundColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.pla59", "sloamasv", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        }
        View loadingTopMaskView = getLoadingTopMaskView();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
        gradientDrawable.setGradientType(0);
        loadingTopMaskView.setBackground(gradientDrawable);
        int[] iArr = {0, ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 153), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor};
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 40, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        float f = 40;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArr, new float[]{0.0f, 0.189f, 0.363f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 1, f, paint);
        View loadingBottomMaskView = getLoadingBottomMaskView();
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(102, 0, 0, 0)});
        gradientDrawable2.setGradientType(0);
        loadingBottomMaskView.setBackground(new LayerDrawable(new Drawable[]{new BitmapDrawable((Resources) null, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), gradientDrawable2}));
        TextView loadingContentTitle = getLoadingContentTitle();
        String title = loadingData.getTitle();
        if (title == null) {
            title = getResources().getString(R.string.__res_0x7f115424);
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
        }
        loadingContentTitle.setText(title);
        TextView loadingContentSubtitle = getLoadingContentSubtitle();
        String subtitle = loadingData.getSubtitle();
        if (subtitle == null) {
            subtitle = getResources().getString(R.string.__res_0x7f115423);
            Intrinsics.checkNotNullExpressionValue(subtitle, "getString(...)");
        }
        loadingContentSubtitle.setText(subtitle);
        TextView loadingCapsuleTitle = getLoadingCapsuleTitle();
        String capsuleTitle = loadingData.getCapsuleTitle();
        if (capsuleTitle == null) {
            capsuleTitle = getResources().getString(R.string.__res_0x7f115422);
            Intrinsics.checkNotNullExpressionValue(capsuleTitle, "getString(...)");
        }
        loadingCapsuleTitle.setText(capsuleTitle);
        String capsuleSubtitle = loadingData.getCapsuleSubtitle();
        if (capsuleSubtitle != null && capsuleSubtitle.length() != 0) {
            getLoadingCapsuleSubtitle().setText(loadingData.getCapsuleSubtitle());
        } else {
            getLoadingCapsuleSubtitle().setVisibility(8);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(loadingData.getIcon()));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0828fb);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.into(getLoadingContentIcon());
        lightenImageRequestBuilderLoad.callerId("PlayableLoadingMaskView");
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableLoadingMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 585));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 576));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 581));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 582));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 584));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 583));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 577));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 578));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 580));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 579));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2804, this);
    }
}
