package com.bytedance.android.shopping.feed.resourcecard.view;

import X.C0DCB;
import X.C0DCC;
import X.C0DCJ;
import X.C0DCL;
import X.C0DCO;
import X.C0DE8;
import X.C0DHV;
import X.C0XNL;
import X.C337190D3q;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.resourcecard.view.PanelPriceView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class PanelViewWrapper extends RoundedFrameLayout {
    public C0DCL a;
    public Integer b;

    public final Integer getCurPanelType() {
        return this.b;
    }

    public final C0DCL getPanelViewImpl() {
        return this.a;
    }

    public final void setCurPanelType(Integer num) {
        this.b = num;
    }

    public final void setPanelViewImpl(C0DCL c0dcl) {
        this.a = c0dcl;
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.PanelViewWrapper", "com_bytedance_android_shopping_feed_resourcecard_view_PanelViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelViewWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(C0DE8 anchorInflowFeedItem, int i) throws Exception {
        Integer numLJFF;
        C0DCL c0dcl;
        C0DCL c0dcb;
        C0DCO c0dcoLJIIJJI;
        Integer numValueOf;
        C0DCO c0dcoLJIIJJI2;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null) {
            int iLJIIZILJ = c0dhvLJIIIIZZ.LJIIZILJ();
            C0DHV c0dhvLJIIIIZZ2 = anchorInflowFeedItem.LJIIIIZZ();
            if (c0dhvLJIIIIZZ2 != null && (c0dcoLJIIJJI2 = c0dhvLJIIIIZZ2.LJIIJJI()) != null) {
                numLJFF = c0dcoLJIIJJI2.LJFF();
            } else {
                numLJFF = null;
            }
            Integer num = this.b;
            if (num == null || num.intValue() != iLJIIZILJ) {
                this.b = Integer.valueOf(iLJIIZILJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                if (numLJFF != null && (numLJFF.intValue() == 3 || numLJFF.intValue() == 4)) {
                    C0DHV c0dhvLJIIIIZZ3 = anchorInflowFeedItem.LJIIIIZZ();
                    if (c0dhvLJIIIIZZ3 != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ3.LJIIJJI()) != null && (numValueOf = Integer.valueOf(c0dcoLJIIJJI.LIZIZ())) != null && (numValueOf.intValue() == 6 || numValueOf.intValue() == 7)) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (C337190D3q.LIZ()) {
                            View view = ShoppingAsyncCacheInflater.Companion.get(context).getView("ec_row_panel_view_style67", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DCI
                                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                                public final View createView(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    return new C0DCC(activity);
                                }
                            });
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.resourcecard.view.RowPanelViewStyle67");
                            c0dcb = (C0DCL) view;
                        } else {
                            c0dcb = new C0DCC(context);
                        }
                    } else {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        if (C337190D3q.LIZ()) {
                            View view2 = ShoppingAsyncCacheInflater.Companion.get(context2).getView("ec_row_panel_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DCG
                                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                                public final View createView(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    return new C0DCB(activity);
                                }
                            });
                            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.resourcecard.view.RowPanelView");
                            c0dcb = (C0DCL) view2;
                        } else {
                            c0dcb = new C0DCB(context2);
                        }
                    }
                    this.a = c0dcb;
                    addView(c0dcb, -1, -2);
                    setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    final Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    if (C337190D3q.LIZ()) {
                        try {
                            View view$default = ICachedAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncCacheInflater.Companion.get(context3), "ec_panel_view", null, 2, null);
                            if (!(view$default instanceof C0DCJ) || (c0dcl = (C0DCJ) view$default) == null) {
                                c0dcl = new C0DCL(context3) { // from class: X.0DCJ
                                    public static final /* synthetic */ int i = 0;
                                    public final ECDraweeView e;
                                    public final PanelPriceView f;
                                    public final RoundedFrameLayout g;
                                    public final TextView h;

                                    public final RoundedFrameLayout getCenterPriceLayout() {
                                        return this.g;
                                    }

                                    public final TextView getCenterPriceView() {
                                        return this.h;
                                    }

                                    public final ECDraweeView getMainImgDV() {
                                        return this.e;
                                    }

                                    public final PanelPriceView getPanelPriceView() {
                                        return this.f;
                                    }

                                    @Override // X.C0DCL, android.view.View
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.pan44", "com_bytedance_android_shopping_feed_resourcecard_view_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context3, null, 0);
                                        Intrinsics.checkNotNullParameter(context3, "context");
                                        ShoppingAsyncInflater.Companion.get(context3).getView(R.layout.__res_0x7f0d0e1a, this, true);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qei);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                        this.e = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s2z);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                        this.f = (PanelPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i48);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                        this.g = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2zz_res_0x7f0abc22);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                                        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                    }

                                    @Override // android.widget.FrameLayout, android.view.View
                                    public final void onMeasure(int i2, int i3) {
                                        super.onMeasure(i2, i2);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
                                    @Override // X.C0DCL
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void LIZ(X.C0DE8 r19, int r20) {
                                        /*
                                            Method dump skipped, instructions count: 750
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C0DCJ.LIZ(X.0DE8, int):void");
                                    }
                                };
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.pan37", "cv", "java/lang/Exception", ProfileManager.VERSION);
                            c0dcl = new C0DCL(context3) { // from class: X.0DCJ
                                public static final /* synthetic */ int i = 0;
                                public final ECDraweeView e;
                                public final PanelPriceView f;
                                public final RoundedFrameLayout g;
                                public final TextView h;

                                public final RoundedFrameLayout getCenterPriceLayout() {
                                    return this.g;
                                }

                                public final TextView getCenterPriceView() {
                                    return this.h;
                                }

                                public final ECDraweeView getMainImgDV() {
                                    return this.e;
                                }

                                public final PanelPriceView getPanelPriceView() {
                                    return this.f;
                                }

                                @Override // X.C0DCL, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.res8.v.pan44", "com_bytedance_android_shopping_feed_resourcecard_view_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context3, null, 0);
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    ShoppingAsyncInflater.Companion.get(context3).getView(R.layout.__res_0x7f0d0e1a, this, true);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qei);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    this.e = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s2z);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                    this.f = (PanelPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i48);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                    this.g = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2zz_res_0x7f0abc22);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                                    this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                }

                                @Override // android.widget.FrameLayout, android.view.View
                                public final void onMeasure(int i2, int i3) {
                                    super.onMeasure(i2, i2);
                                }

                                @Override // X.C0DCL
                                public final void LIZ(C0DE8 v, int v2) {
                                    /*
                                        Method dump skipped, instructions count: 750
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C0DCJ.LIZ(X.0DE8, int):void");
                                }
                            };
                        }
                    } else {
                        c0dcl = new C0DCL(context3) { // from class: X.0DCJ
                            public static final /* synthetic */ int i = 0;
                            public final ECDraweeView e;
                            public final PanelPriceView f;
                            public final RoundedFrameLayout g;
                            public final TextView h;

                            public final RoundedFrameLayout getCenterPriceLayout() {
                                return this.g;
                            }

                            public final TextView getCenterPriceView() {
                                return this.h;
                            }

                            public final ECDraweeView getMainImgDV() {
                                return this.e;
                            }

                            public final PanelPriceView getPanelPriceView() {
                                return this.f;
                            }

                            @Override // X.C0DCL, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.res8.v.pan44", "com_bytedance_android_shopping_feed_resourcecard_view_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context3, null, 0);
                                Intrinsics.checkNotNullParameter(context3, "context");
                                ShoppingAsyncInflater.Companion.get(context3).getView(R.layout.__res_0x7f0d0e1a, this, true);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qei);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                this.e = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s2z);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                this.f = (PanelPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i48);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                this.g = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2zz_res_0x7f0abc22);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                                this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            }

                            @Override // android.widget.FrameLayout, android.view.View
                            public final void onMeasure(int i2, int i3) {
                                super.onMeasure(i2, i2);
                            }

                            @Override // X.C0DCL
                            public final void LIZ(C0DE8 v, int v2) {
                                /*
                                    Method dump skipped, instructions count: 750
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0DCJ.LIZ(X.0DE8, int):void");
                            }
                        };
                    }
                    this.a = c0dcl;
                    addView(c0dcl, -1, -1);
                }
            }
            C0DCL c0dcl2 = this.a;
            if (c0dcl2 != null) {
                c0dcl2.LIZ(anchorInflowFeedItem, i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelViewWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
