package com.ss.android.ugc.aweme.feed.anchor.framework.base;

import X.C0XNL;
import X.C814870Vr8;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MaxWidthFrameLayout extends FrameLayout {
    public Aweme a;
    public final Lazy b;

    private final int getDefaultEndMargin() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final PadFeedBreakPoint getCurrentBreakPoint() {
        int measuredWidth;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            measuredWidth = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth();
        } else {
            measuredWidth = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
        }
        return C814870Vr8.LIZIZ(measuredWidth);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.ba.MaxWidthFrameLayout", "com_ss_android_ugc_aweme_feed_anchor_framework_base_MaxWidthFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxWidthFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, BuildConfig.VERSION_CODE));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthDefault.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L12
            super.onMeasure(r8, r9)
            return
        L12:
            com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint r0 = r7.getCurrentBreakPoint()
            boolean r0 = r0.isSmall()
            if (r0 == 0) goto L31
            int r1 = com.im.infra.utils.LayoutParamsExtKt.LIZ(r7)
            int r0 = r7.getDefaultEndMargin()
            if (r1 == r0) goto L2d
            int r0 = r7.getDefaultEndMargin()
            com.im.infra.utils.LayoutParamsExtKt.setLayoutMarginEnd(r7, r0)
        L2d:
            super.onMeasure(r8, r9)
            return
        L31:
            int r1 = com.im.infra.utils.LayoutParamsExtKt.LIZ(r7)
            r0 = 0
            if (r1 == 0) goto L3b
            com.im.infra.utils.LayoutParamsExtKt.setLayoutMarginEnd(r7, r0)
        L3b:
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r7.a
            if (r3 == 0) goto L72
            kotlin.Lazy r6 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.LIZIZ
            java.lang.Object r0 = r6.getValue()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = (com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Config) r0
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r6.getValue()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = (com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Config) r0
            int r5 = r0.getLayer()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Layer r0 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Layer.UNKNOWN
            int r0 = r0.getValue()
            r4 = 1
            if (r5 == r0) goto L72
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Layer r1 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Layer.NORMAL
            int r0 = r1.getValue()
            if (r5 != r0) goto L82
            boolean r0 = r3.isAd()
            r0 = r0 ^ 1
            if (r0 != 0) goto Lbb
        L72:
            r0 = 290(0x122, float:4.06E-43)
            int r1 = com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.getDpInt(r0)
        L78:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            super.onMeasure(r0, r9)
            return
        L82:
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Layer r2 = com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Layer.SOFTADS
            int r0 = r2.getValue()
            if (r5 != r0) goto L9d
            boolean r0 = r3.isAd()
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto Lbb
            boolean r0 = r0.isHardAd()
            if (r0 != r4) goto Lbb
            goto L72
        L9d:
            int r1 = r1.getValue()
            int r0 = r2.getValue()
            int r1 = r1 + r0
            if (r5 != r1) goto L72
            boolean r0 = r3.isAd()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto Lbb
            boolean r0 = r0.isHardAd()
            if (r0 != r4) goto Lbb
            goto L72
        Lbb:
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r3.commonAnchor
            if (r0 == 0) goto L72
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L72
            int r2 = r0.type
            java.lang.Object r0 = r6.getValue()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = (com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Config) r0
            java.lang.Integer[] r1 = r0.getBlackTypeList()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 != 0) goto L72
            java.lang.Object r0 = r6.getValue()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = (com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Config) r0
            boolean r0 = r0.getEnableAllType()
            if (r0 != 0) goto Lf9
            java.lang.Object r0 = r6.getValue()
            com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt$Config r0 = (com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkContainerMaxWidthOpt.Config) r0
            java.lang.Integer[] r1 = r0.getWhiteTypeList()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L72
        Lf9:
            r0 = 360(0x168, float:5.04E-43)
            int r1 = com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.getDpInt(r0)
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.base.MaxWidthFrameLayout.onMeasure(int, int):void");
    }
}
