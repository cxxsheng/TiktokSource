package com.ss.android.ugc.aweme.feed.quick.presenter.photos;

import X.C0X13;
import X.C0XNL;
import X.C1660560tCl;
import X.InterfaceC1028620clV;
import X.InterfaceC1660550tCk;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.sticker.FeedStickerReverseExperiment;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InteractTagViewGroup extends FrameLayout {
    public boolean a;
    public boolean b;
    public InterfaceC1028620clV c;
    public Function2<? super TagBean, ? super TagView, Unit> d;
    public boolean e;
    public Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Integer[]> f;
    public int g;
    public int h;
    public boolean i;
    public Integer j;
    public Integer k;
    public ImageView.ScaleType l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10055m;
    public final Lazy n;

    public final Function4<Integer, Integer, Integer, Integer, Integer[]> getAdjustAdTagViewToVisualizeDelegate() {
        return this.f;
    }

    public final Integer getImageHeight() {
        return this.k;
    }

    public final Integer getImageWidth() {
        return this.j;
    }

    public final int getLayoutHeight() {
        return this.h;
    }

    public final int getLayoutWidth() {
        return this.g;
    }

    public final InterfaceC1028620clV getListener() {
        return this.c;
    }

    public final Function2<TagBean, TagView, Unit> getOnTagViewShowSuccessCallback() {
        return this.d;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.l;
    }

    public final boolean getUseNewTagViewGroupSize() {
        return this.b;
    }

    public final boolean getUseShowAnimation() {
        return this.e;
    }

    private final ValueAnimator getHideAnimator() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    private final ValueAnimator getShowAnimator() {
        Object value = this.f10055m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView) && this.a) {
                ((TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LJFF();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView) && this.a) {
                ((TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LJI();
            }
        }
    }

    public final void LIZ() {
        if (this.i) {
            return;
        }
        this.i = true;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (this.a && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView)) {
                TagView tagView = (TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                TagInteractionStickerStruct tagInteractStruct = tagView.getBean().getTagInteractStruct();
                if (tagInteractStruct != null && tagInteractStruct.type == 6) {
                    if (this.e) {
                        tagView.b.LJIIL(true);
                        tagView.setVisibility(4);
                        TagView.GraduallyHorizontalShowAnimation graduallyHorizontalShowAnimation = tagView.d;
                        graduallyHorizontalShowAnimation.LIZJ = 1;
                        TagView.this.setVisibility(0);
                        graduallyHorizontalShowAnimation.LIZIZ = 0.0f;
                        Object value = graduallyHorizontalShowAnimation.LIZLLL.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((ValueAnimator) value).setStartDelay(300L);
                        Object value2 = graduallyHorizontalShowAnimation.LIZLLL.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        ((ValueAnimator) value2).start();
                    } else {
                        tagView.b.LJIIL(false);
                        tagView.setVisibility(0);
                        Function2<? super TagBean, ? super TagView, Unit> function2 = tagView.l;
                        if (function2 != null) {
                            function2.invoke(tagView.a, tagView);
                        }
                    }
                }
            }
        }
    }

    public final void LIZIZ() {
        if (!this.i) {
            return;
        }
        this.i = false;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (this.a && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView)) {
                TagView tagView = (TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                TagInteractionStickerStruct tagInteractStruct = tagView.getBean().getTagInteractStruct();
                if (tagInteractStruct != null && tagInteractStruct.type == 6) {
                    if (tagView.b.LJIIJJI()) {
                        Object value = tagView.d.LIZLLL.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((ValueAnimator) value).cancel();
                    }
                    tagView.setVisibility(8);
                }
            }
        }
    }

    public final void setAdjustAdTagViewToVisualizeDelegate(Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Integer[]> function4) {
        this.f = function4;
    }

    public final void setLayoutHeight(int i) {
        this.h = i;
    }

    public final void setLayoutWidth(int i) {
        this.g = i;
    }

    public final void setListener(InterfaceC1028620clV interfaceC1028620clV) {
        this.c = interfaceC1028620clV;
    }

    public final void setOnTagViewShowSuccessCallback(Function2<? super TagBean, ? super TagView, Unit> function2) {
        this.d = function2;
    }

    public final void setUseNewTagViewGroupSize(boolean z) {
        this.b = z;
    }

    public final void setUseShowAnimation(boolean z) {
        this.e = z;
    }

    public final void setImageHeight(Integer num) {
        this.k = num;
        requestLayout();
    }

    public final void setImageWidth(Integer num) {
        this.j = num;
        requestLayout();
    }

    public final void setScaleType(ImageView.ScaleType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.l = value;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.ph.InteractTagViewGroup", "com_ss_android_ugc_aweme_feed_quick_presenter_photos_InteractTagViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractTagViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.e = true;
        this.g = -1;
        this.h = -1;
        this.l = ImageView.ScaleType.CENTER_CROP;
        this.f10055m = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 287));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 286));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.g;
        if (i3 != -1) {
            size = i3;
        }
        int i4 = this.h;
        if (i4 != -1) {
            size2 = i4;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }

    public final void LIZJ(CommonHorizonStruct commonHorizonStruct, Aweme aweme, String str, InteractStickerParams.InteractSceneType interactSceneType) {
        C1660560tCl c1660560tCl;
        Intrinsics.checkNotNullParameter(commonHorizonStruct, "commonHorizonStruct");
        String str2 = C1660560tCl.LIZIZ;
        InterfaceC1660550tCk bizData = commonHorizonStruct.getBizData(C1660560tCl.LIZIZ);
        if ((bizData instanceof C1660560tCl) && (c1660560tCl = (C1660560tCl) bizData) != null) {
            LIZLLL(c1660560tCl.LIZ, aweme, str, interactSceneType);
        }
    }

    public final void LIZLLL(List<TagBean> list, Aweme aweme, String str, final InteractStickerParams.InteractSceneType interactSceneType) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (FeedStickerReverseExperiment.LIZJ(aweme, str, true)) {
            return;
        }
        for (TagBean tagBean : list) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TagView tagView = new TagView(context, tagBean);
            tagView.setUseNewTagViewGroupSize(this.b);
            tagView.setOnShowSuccessCallback(new ALambdaS970S0100000_33(this, 38));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tagView, new View.OnClickListener() { // from class: X.0clU
                public long a;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1028610clU.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1028610clU viewOnClickListenerC1028610clU, View view) {
                    String simpleName;
                    InterfaceC1028620clV listener;
                    if (interactSceneType != InteractStickerParams.InteractSceneType.VIEW) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - viewOnClickListenerC1028610clU.a > 500) {
                            viewOnClickListenerC1028610clU.a = jCurrentTimeMillis;
                            if ((view instanceof TagView) && (listener = this.getListener()) != null) {
                                listener.LJIJI(((TagView) view).getBean());
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1028610clU.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.ph.InteractTagViewGroup$setPhotoModelInner$2", "com_ss_android_ugc_aweme_feed_quick_presenter_photos_InteractTagViewGroup$setPhotoModelInner$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TagInteractionStickerStruct tagInteractStruct = tagBean.getTagInteractStruct();
            if (tagInteractStruct != null && tagInteractStruct.type == 6) {
                tagView.setVisibility(8);
            }
            addView(tagView);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView) && this.a) {
                    ((TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LJFF();
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        Integer[] numArr;
        char c;
        char c2;
        Integer[] numArrInvoke;
        int i7 = 0;
        if (this.j != null && this.k != null) {
            int width = getWidth();
            int height = getHeight();
            Integer num = this.j;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Integer num2 = this.k;
            Intrinsics.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            if (this.b) {
                numArr = new Integer[]{0, 0, Integer.valueOf(width), Integer.valueOf(height)};
                c2 = 3;
                c = 1;
            } else {
                int width2 = getWidth();
                int height2 = getHeight();
                int i8 = C0X13.LIZ[this.l.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            i6 = 0;
                            i5 = 0;
                        } else {
                            float f = iIntValue;
                            float f2 = iIntValue2;
                            float f3 = (f * 1.0f) / f2;
                            float f4 = width2;
                            float f5 = height2;
                            if (f3 > (f4 * 1.0f) / f5) {
                                if (iIntValue > width2) {
                                    height = (int) (((f2 * 1.0f) / f) * f4);
                                    i5 = (height2 - height) / 2;
                                    i6 = 0;
                                } else {
                                    i6 = (width2 - iIntValue) / 2;
                                    i5 = (height2 - iIntValue2) / 2;
                                }
                            } else if (iIntValue2 > height2) {
                                width = (int) (f3 * f5);
                                i6 = (width2 - width) / 2;
                                i5 = 0;
                            } else {
                                i6 = (width2 - iIntValue) / 2;
                                i5 = (height2 - iIntValue2) / 2;
                            }
                            width = iIntValue;
                            height = iIntValue2;
                        }
                    } else {
                        float f6 = iIntValue;
                        float f7 = iIntValue2;
                        float f8 = (f6 * 1.0f) / f7;
                        float f9 = width2;
                        float f10 = height2;
                        if (f8 > (f9 * 1.0f) / f10) {
                            height = (int) (((f7 * 1.0f) / f6) * f9);
                            i5 = (height2 - height) / 2;
                            i6 = 0;
                        } else {
                            width = (int) (f8 * f10);
                            i6 = (width2 - width) / 2;
                            i5 = 0;
                        }
                    }
                } else {
                    float f11 = iIntValue;
                    float f12 = iIntValue2;
                    float f13 = (f11 * 1.0f) / f12;
                    float f14 = width2;
                    float f15 = height2;
                    if (f13 > (f14 * 1.0f) / f15) {
                        width = (int) (f13 * f15);
                        i6 = (width2 - width) / 2;
                        i5 = 0;
                    } else {
                        height = (int) (((f12 * 1.0f) / f11) * f14);
                        i5 = (height2 - height) / 2;
                        i6 = 0;
                    }
                }
                c = 1;
                c2 = 3;
                numArr = new Integer[]{Integer.valueOf(i6), Integer.valueOf(i5), Integer.valueOf(width), Integer.valueOf(height)};
            }
            int iIntValue3 = numArr[0].intValue();
            int iIntValue4 = numArr[c].intValue();
            int iIntValue5 = numArr[2].intValue();
            int iIntValue6 = numArr[c2].intValue();
            int childCount = getChildCount();
            int i9 = 0;
            while (i9 < childCount) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TagView) {
                    if (this.a) {
                        TagView tagView = (TagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        int iLIZJ = tagView.LIZJ(iIntValue5) + iIntValue3;
                        int iLIZLLL = tagView.LIZLLL(iIntValue6) + iIntValue4 + getPaddingTop();
                        int iLIZJ2 = tagView.LIZJ(iIntValue5) + tagView.getMeasuredWidth() + iIntValue3;
                        int iLIZLLL2 = tagView.LIZLLL(iIntValue6) + tagView.getMeasuredHeight() + iIntValue4 + getPaddingTop();
                        TagInteractionStickerStruct tagInteractStruct = tagView.getBean().getTagInteractStruct();
                        if (tagInteractStruct != null && tagInteractStruct.type == 6) {
                            Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Integer[]> function4 = this.f;
                            if (function4 != null && (numArrInvoke = function4.invoke(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZLLL), Integer.valueOf(iLIZJ2), Integer.valueOf(iLIZLLL2))) != null) {
                                iLIZJ = numArrInvoke[0].intValue();
                                iLIZLLL = numArrInvoke[1].intValue();
                                iLIZJ2 = numArrInvoke[2].intValue();
                                iLIZLLL2 = numArrInvoke[3].intValue();
                            }
                            Pair<Integer, Integer> pairLIZIZ = tagView.LIZIZ(iLIZJ, iLIZLLL);
                            tagView.getResultPointPosition()[0] = Float.valueOf((pairLIZIZ.getFirst().intValue() - iIntValue3) / iIntValue5);
                            tagView.getResultPointPosition()[1] = Float.valueOf((pairLIZIZ.getSecond().intValue() - iIntValue4) / iIntValue6);
                        }
                        tagView.layout(iLIZJ, iLIZLLL, iLIZJ2, iLIZLLL2);
                    } else {
                        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).layout(i7, i7, i7, i7);
                    }
                }
                i9++;
                i7 = 0;
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i10);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof TagView) {
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).layout(0, 0, 0, 0);
            }
        }
    }
}
