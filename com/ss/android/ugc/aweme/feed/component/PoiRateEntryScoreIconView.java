package com.ss.android.ugc.aweme.feed.component;

import X.C0WQW;
import X.C0XNL;
import X.C2227308hI;
import Y.ACListenerS6S0301000_20;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.component.PoiRateEntryScoreIconView;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PoiRateEntryScoreIconView extends LinearLayout {
    public int a;
    public int b;
    public boolean c;
    public int d;
    public List<? extends PoiTagRateGradeStruct> e;
    public Function1<? super Integer, Unit> f;
    public Function1<? super Integer, Unit> g;
    public boolean h;
    public CountDownTimer i;
    public final Function0<Unit> j;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, new C0WQW(this.j));
        CountDownTimer countDownTimer = this.i;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        LIZ();
    }

    public final void LIZ() {
        this.d = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.FrameLayout");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1).setVisibility(4);
        }
    }

    public final void setItemHeight(int i) {
        this.b = i;
    }

    public final void setItemWidth(int i) {
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.PoiRateEntryScoreIconView", "com_ss_android_ugc_aweme_feed_component_PoiRateEntryScoreIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRateEntryScoreIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new ALambdaS851S0100000_20(this, 326);
    }

    public final void LIZIZ(final PoiTagRateGradeStruct poiTagRateGradeStruct, final boolean z) {
        final int iIndexOf;
        List<? extends PoiTagRateGradeStruct> list = this.e;
        if (list != null && (iIndexOf = list.indexOf(poiTagRateGradeStruct)) != -1) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(poiTagRateGradeStruct.selectedUri));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.callerId("poi_ugc_rate_entry_score_selected");
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Wlb
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    List<? extends PoiTagRateGradeStruct> list2;
                    int iIndexOf2;
                    int childCount = this.a.getChildCount();
                    boolean z2 = false;
                    int i = 0;
                    while (i < childCount) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, i);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.FrameLayout");
                        int i2 = 1;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                        DraweeView draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                        if (i <= iIndexOf) {
                            if (bitmap != null) {
                                draweeView.setImageBitmap(bitmap);
                            }
                            draweeView.setVisibility(z2 ? 1 : 0);
                        } else {
                            draweeView.setVisibility(4);
                        }
                        if (i == iIndexOf && z) {
                            final PoiRateEntryScoreIconView poiRateEntryScoreIconView = this.a;
                            final PoiTagRateGradeStruct poiTagRateGradeStruct2 = poiTagRateGradeStruct;
                            poiRateEntryScoreIconView.getClass();
                            Intrinsics.checkNotNullParameter(poiTagRateGradeStruct2, "poiTagRateGradeStruct");
                            if (poiRateEntryScoreIconView.c && (list2 = poiRateEntryScoreIconView.e) != null && (iIndexOf2 = list2.indexOf(poiTagRateGradeStruct2)) != -1) {
                                long j = (iIndexOf2 * 50) + 300;
                                CountDownTimer countDownTimer = new CountDownTimer(j, j, new CountDownTimer.CountDownTimerListener() { // from class: X.0WQV
                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onStart() {
                                    }

                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onTick(long j2) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onFinish() {
                                        PoiRateEntryScoreIconView poiRateEntryScoreIconView2 = poiRateEntryScoreIconView;
                                        if (poiRateEntryScoreIconView2.d == 1) {
                                            PoiTagRateGradeStruct poiTagRateGradeStruct3 = poiTagRateGradeStruct2;
                                            TimonTransmit.android_view_View_postDelayed(poiRateEntryScoreIconView2, new C0WQW(poiRateEntryScoreIconView2.j), 400L);
                                            Function1<? super Integer, Unit> function1 = poiRateEntryScoreIconView2.g;
                                            if (function1 != null) {
                                                function1.invoke(Integer.valueOf(poiTagRateGradeStruct3.type));
                                            }
                                        }
                                    }
                                });
                                poiRateEntryScoreIconView.i = countDownTimer;
                                countDownTimer.start();
                                if (iIndexOf2 >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiRateEntryScoreIconView, i3);
                                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "null cannot be cast to non-null type android.widget.FrameLayout");
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, i2);
                                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                                        AnimationSet animationSet = new AnimationSet(z2);
                                        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, i2, 0.5f, i2, 0.5f);
                                        scaleAnimation.setDuration(150L);
                                        scaleAnimation.setInterpolator(new InterpolatorC836940Wld(0.56f, 0.82f, 0.58f, 1.0f));
                                        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                                        scaleAnimation2.setStartOffset(150L);
                                        scaleAnimation2.setDuration(150L);
                                        scaleAnimation2.setInterpolator(new InterpolatorC836940Wld(0.19f, 0.0f, 0.58f, 1.0f));
                                        animationSet.addAnimation(scaleAnimation);
                                        animationSet.addAnimation(scaleAnimation2);
                                        animationSet.setStartOffset(i3 * 50);
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.startAnimation(animationSet);
                                        if (i3 != iIndexOf2) {
                                            i3++;
                                            z2 = false;
                                            i2 = 1;
                                        }
                                    }
                                }
                            }
                        }
                        i++;
                        z2 = false;
                    }
                }
            });
        }
    }

    public final void LIZJ(List<? extends PoiTagRateGradeStruct> list, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
        SmartImageView smartImageView;
        if (this.h) {
            return;
        }
        this.h = true;
        this.e = list;
        this.f = function1;
        this.g = function12;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PoiTagRateGradeStruct poiTagRateGradeStruct = (PoiTagRateGradeStruct) obj;
                FrameLayout frameLayout = new FrameLayout(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.a, this.b);
                if (i != 0) {
                    layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                UrlModel urlModel = poiTagRateGradeStruct.unSelectUri;
                if (urlModel != null) {
                    smartImageView = new SmartImageView(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(this.a, this.b));
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.with(smartImageView.getContext());
                    lightenImageRequestBuilderLoad.callerId("poi_ugc_rate_entry_score_unselected");
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    smartImageView = null;
                }
                frameLayout.addView(smartImageView);
                SmartImageView smartImageView2 = new SmartImageView(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, new LinearLayout.LayoutParams(this.a, this.b));
                smartImageView2.setVisibility(4);
                UrlModel urlModel2 = poiTagRateGradeStruct.selectedUri;
                if (urlModel2 != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(urlModel2);
                    lightenImageRequestBuilderLoad2.with(getContext());
                    lightenImageRequestBuilderLoad2.loadBitmap();
                }
                frameLayout.addView(smartImageView2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS6S0301000_20(function1, list, this, i, 2));
                addView(frameLayout);
                i = i2;
            }
        }
    }
}
