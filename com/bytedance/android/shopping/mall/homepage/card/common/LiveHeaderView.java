package com.bytedance.android.shopping.mall.homepage.card.common;

import X.C0XNL;
import X.C589700Mxp;
import X.C850750XIw;
import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECParamsFromClientDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveHeaderView extends ConstraintLayout {
    public static final Set<String> n = new LinkedHashSet();
    public static final int o = C589700Mxp.LIZLLL(5);
    public static final int p = C589700Mxp.LIZLLL(7);
    public VideoCardData.Companion.LiveHeader a;
    public View b;
    public BaseViewHolder c;
    public String d;
    public Function1<? super String, Unit> e;
    public final View f;
    public final View g;
    public final SimpleDraweeView h;
    public final SimpleDraweeView i;
    public final AppCompatTextView j;
    public final C850750XIw k;
    public final SimpleDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public AbilityManager f7170m;

    public static final class Companion {

        public static final class LiveHeaderStyle {
            public final CommonModel$LayoutStyle enterIconLayout;
            public final CommonModel$CusTextStyle stateStyle;
            public final CommonModel$CusTextStyle userDescStyle;

            public final LiveHeaderStyle copy(CommonModel$CusTextStyle commonModel$CusTextStyle, CommonModel$CusTextStyle commonModel$CusTextStyle2, CommonModel$LayoutStyle commonModel$LayoutStyle) {
                return new LiveHeaderStyle(commonModel$CusTextStyle, commonModel$CusTextStyle2, commonModel$LayoutStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LiveHeaderStyle)) {
                    return false;
                }
                LiveHeaderStyle liveHeaderStyle = (LiveHeaderStyle) obj;
                return Intrinsics.areEqual(this.stateStyle, liveHeaderStyle.stateStyle) && Intrinsics.areEqual(this.userDescStyle, liveHeaderStyle.userDescStyle) && Intrinsics.areEqual(this.enterIconLayout, liveHeaderStyle.enterIconLayout);
            }

            public int hashCode() {
                CommonModel$CusTextStyle commonModel$CusTextStyle = this.stateStyle;
                int iHashCode = (commonModel$CusTextStyle == null ? 0 : commonModel$CusTextStyle.hashCode()) * 31;
                CommonModel$CusTextStyle commonModel$CusTextStyle2 = this.userDescStyle;
                int iHashCode2 = (iHashCode + (commonModel$CusTextStyle2 == null ? 0 : commonModel$CusTextStyle2.hashCode())) * 31;
                CommonModel$LayoutStyle commonModel$LayoutStyle = this.enterIconLayout;
                return iHashCode2 + (commonModel$LayoutStyle != null ? commonModel$LayoutStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveHeaderStyle(stateStyle=");
                sb.append(this.stateStyle);
                sb.append(", userDescStyle=");
                sb.append(this.userDescStyle);
                sb.append(", enterIconLayout=");
                sb.append(this.enterIconLayout);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final CommonModel$LayoutStyle getEnterIconLayout() {
                return this.enterIconLayout;
            }

            public final CommonModel$CusTextStyle getStateStyle() {
                return this.stateStyle;
            }

            public final CommonModel$CusTextStyle getUserDescStyle() {
                return this.userDescStyle;
            }

            public LiveHeaderStyle(CommonModel$CusTextStyle commonModel$CusTextStyle, CommonModel$CusTextStyle commonModel$CusTextStyle2, CommonModel$LayoutStyle commonModel$LayoutStyle) {
                this.stateStyle = commonModel$CusTextStyle;
                this.userDescStyle = commonModel$CusTextStyle2;
                this.enterIconLayout = commonModel$LayoutStyle;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int iLJFF;
        super.onAttachedToWindow();
        String str = this.d;
        if (str != null && str.length() > 0) {
            Set<String> set = n;
            if (!set.contains(str)) {
                BaseViewHolder baseViewHolder = this.c;
                if (baseViewHolder != null) {
                    iLJFF = ToolsKt.LJFF(baseViewHolder);
                } else {
                    iLJFF = -2;
                }
                E1(iLJFF, "video_live_header_show");
                String str2 = this.d;
                if (str2 != null) {
                    set.add(str2);
                }
            }
        }
    }

    public final void D1(View view) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C589700Mxp.LIZLLL(18), C589700Mxp.LIZLLL(18));
        layoutParams.startToStart = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.setMarginStart(C589700Mxp.LIZLLL(8));
        addView(view, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.liv61", "com_bytedance_android_shopping_mall_homepage_card_common_LiveHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveHeaderView(Context context) {
        super(context);
        View view = new View(getContext());
        view.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        Drawable drawable = null;
        try {
            Drawable drawable2 = ResourcesCompat.getDrawable(view.getResources(), R.drawable.__res_0x7f085af0, null);
            if (drawable2 != null) {
                view.setBackground(drawable2);
            } else {
                drawable2 = null;
            }
            Result.m1866constructorimpl(drawable2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.com.liv61", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.f = view;
        View view2 = new View(getContext());
        view2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        try {
            Drawable drawable3 = ResourcesCompat.getDrawable(view2.getResources(), R.drawable.__res_0x7f085af0, null);
            if (drawable3 != null) {
                view2.setBackground(drawable3);
                drawable = drawable3;
            }
            Result.m1866constructorimpl(drawable);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.ho.car.com.liv61", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        this.g = view2;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        simpleDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(5.0f);
        roundingParamsFromCornersRadius.setRoundAsCircle(true);
        simpleDraweeView.getHierarchy().setRoundingParams(roundingParamsFromCornersRadius);
        this.h = simpleDraweeView;
        SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(getContext());
        simpleDraweeView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView2, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        this.i = simpleDraweeView2;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        appCompatTextView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        ToolsKt.LIZIZ(appCompatTextView);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3344"));
        appCompatTextView.setTextSize(1, 11.0f);
        this.j = appCompatTextView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C850750XIw c850750XIw = new C850750XIw(context2);
        c850750XIw.e = true;
        c850750XIw.f = false;
        c850750XIw.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c850750XIw, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        ToolsKt.LIZIZ(c850750XIw);
        c850750XIw.setIncludeFontPadding(false);
        c850750XIw.setMaxLines(1);
        c850750XIw.setTextSize(1, 11.0f);
        c850750XIw.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#333333"));
        this.k = c850750XIw;
        SimpleDraweeView simpleDraweeView3 = new SimpleDraweeView(getContext());
        simpleDraweeView3.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView3, "com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView.<init>()");
        this.l = simpleDraweeView3;
        D1(this.f);
        D1(view2);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C589700Mxp.LIZLLL(16), C589700Mxp.LIZLLL(16));
        layoutParams.topToTop = this.f.getId();
        layoutParams.startToStart = this.f.getId();
        layoutParams.endToEnd = this.f.getId();
        layoutParams.bottomToBottom = this.f.getId();
        layoutParams.setMargins(C589700Mxp.LIZLLL(1), C589700Mxp.LIZLLL(1), C589700Mxp.LIZLLL(1), C589700Mxp.LIZLLL(1));
        addView(simpleDraweeView, layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(C589700Mxp.LIZLLL(9), C589700Mxp.LIZLLL(9));
        layoutParams2.startToStart = this.f.getId();
        layoutParams2.topToTop = this.f.getId();
        layoutParams2.setMarginStart(C589700Mxp.LIZLLL(10));
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C589700Mxp.LIZLLL(9);
        addView(simpleDraweeView2, layoutParams2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams3.topToTop = 0;
        layoutParams3.bottomToBottom = 0;
        layoutParams3.startToEnd = this.f.getId();
        layoutParams3.setMarginStart(C589700Mxp.LIZLLL(4));
        addView(appCompatTextView, layoutParams3);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams4.topToTop = 0;
        layoutParams4.bottomToBottom = 0;
        layoutParams4.startToEnd = appCompatTextView.getId();
        layoutParams4.endToStart = simpleDraweeView3.getId();
        layoutParams4.constrainedWidth = true;
        layoutParams4.setMarginStart(C589700Mxp.LIZLLL(4));
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = C589700Mxp.LIZLLL(Double.valueOf(0.5d));
        layoutParams4.horizontalBias = 0.0f;
        layoutParams4.horizontalChainStyle = 2;
        layoutParams4.matchConstraintDefaultWidth = 1;
        addView(c850750XIw, layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(o, p);
        layoutParams5.topToTop = 0;
        layoutParams5.bottomToBottom = 0;
        layoutParams5.startToEnd = c850750XIw.getId();
        layoutParams5.endToEnd = 0;
        layoutParams5.setMarginStart(C589700Mxp.LIZLLL(3));
        layoutParams5.setMarginEnd(C589700Mxp.LIZLLL(8));
        addView(simpleDraweeView3, layoutParams5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS51S0100000_14(this, 14));
    }

    public final void E1(int i, String str) {
        VideoCardData.Companion.LiveHeader liveHeader;
        VideoCardData.Companion.LiveHeaderEvent event;
        VideoCardData.Companion.LiveHeaderEventInner clickEvent;
        String btmCD;
        VideoCardData.Companion.LiveHeaderEvent event2;
        if (Intrinsics.areEqual(str, "video_live_header_show")) {
            VideoCardData.Companion.LiveHeader liveHeader2 = this.a;
            if (liveHeader2 != null && (event2 = liveHeader2.getEvent()) != null) {
                clickEvent = event2.getShowEvent();
            } else {
                return;
            }
        } else if (Intrinsics.areEqual(str, "video_live_header_click") && (liveHeader = this.a) != null && (event = liveHeader.getEvent()) != null) {
            clickEvent = event.getClickEvent();
        } else {
            return;
        }
        if (clickEvent != null) {
            VideoCardData.Companion.LiveHeader liveHeader3 = this.a;
            if (liveHeader3 == null || (btmCD = liveHeader3.getBtmCD()) == null) {
                btmCD = "c9582.d3197";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(btmCD);
            sb.append("_i");
            sb.append(i + 1);
            String strRelease = StringBuilderCache.release(sb);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> params = clickEvent.getParams();
            if (params != null) {
                linkedHashMap.putAll(params);
            }
            List<ECParamsFromClientDTO> paramsFromClient = clickEvent.getParamsFromClient();
            if (paramsFromClient != null) {
                for (ECParamsFromClientDTO eCParamsFromClientDTO : paramsFromClient) {
                    String clientKey = eCParamsFromClientDTO.getClientKey();
                    String reportKey = eCParamsFromClientDTO.getReportKey();
                    if (clientKey != null && reportKey != null && Intrinsics.areEqual(eCParamsFromClientDTO.getClientKey(), "index")) {
                        linkedHashMap.put(reportKey, Integer.valueOf(i));
                    }
                }
            }
            BaseViewHolder baseViewHolder = this.c;
            if (baseViewHolder != null) {
                ToolsKt.LJIJJLI(baseViewHolder, str, strRelease, linkedHashMap, null);
            }
        }
    }
}
