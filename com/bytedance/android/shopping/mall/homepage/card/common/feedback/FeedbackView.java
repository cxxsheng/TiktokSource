package com.bytedance.android.shopping.mall.homepage.card.common.feedback;

import X.C0XNL;
import X.C320330CaK;
import X.C585190MqY;
import X.C589700Mxp;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FeedbackView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Boolean h;
    public float i;
    public int j;
    public FeedbackModel k;

    private final ImageView getFeedbackBackImage() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getFeedbackBackText() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getFeedbackClose() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final LinearLayout getFeedbackContainer() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final View getFeedbackFindSimilarBg() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final ImageView getFeedbackFindSimilarImage() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getFeedbackFindSimilarText() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void Q1() {
        getFeedbackFindSimilarBg().setVisibility(8);
        getFeedbackFindSimilarText().setVisibility(8);
        getFeedbackFindSimilarImage().setVisibility(8);
    }

    public final LinearLayout.LayoutParams D1() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(getContext(), 0.5f));
        layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), P1(8.0f));
        return layoutParams;
    }

    public final void I1() {
        this.h = Boolean.TRUE;
        Lazy lazy = BigFontAdapter.LIZ;
        BigFontAdapter.LJ(getFeedbackClose(), 6);
        BigFontAdapter.LJ(getFeedbackBackImage(), 6);
        BigFontAdapter.LIZLLL(getFeedbackBackText());
        BigFontAdapter.LJ(getFeedbackFindSimilarImage(), 6);
        BigFontAdapter.LIZLLL(getFeedbackFindSimilarText());
    }

    public final LinearLayout.LayoutParams E1(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!z) {
            layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), P1(8.0f));
        }
        return layoutParams;
    }

    public final float L1(float f) {
        if (Intrinsics.areEqual(this.h, Boolean.TRUE)) {
            Lazy lazy = BigFontAdapter.LIZ;
            return BigFontAdapter.LIZ().getScale() * f;
        }
        return f;
    }

    public final float P1(float f) {
        float f2 = f * this.i;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = getContext();
        eCDensityUtil.getClass();
        return f2 * ECDensityUtil.LJFF(context);
    }

    public final void setViewScale(float f) {
        this.i = f;
        Z1(f);
        FeedbackModel feedbackModel = this.k;
        if (feedbackModel != null) {
            if (this.j == 1) {
                V1(feedbackModel);
            } else {
                X1(feedbackModel);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.fee2.FeedbackView", "com_bytedance_android_shopping_mall_homepage_card_common_feedback_FeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FeedbackView(Context context) throws Throwable {
        super(context);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 278));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 276));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 277));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 279));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 280));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 282));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 281));
        this.i = 1.0f;
        this.j = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3439, this, true);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
    }

    public final void X1(FeedbackModel feedbackModel) {
        boolean z;
        this.j = 2;
        LinearLayout feedbackContainer = getFeedbackContainer();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(feedbackContainer);
        int i = 0;
        for (Object obj : feedbackModel.LIZIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C320330CaK c320330CaK = (C320330CaK) obj;
            View viewH1 = H1(c320330CaK, false);
            FeedbackData.Item item = c320330CaK.LIZJ;
            if (item != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH1, new ACListenerS16S0200000_2(feedbackModel, item, 162));
            }
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            feedbackContainer.addView(viewH1, E1(z));
            View view = new View(getContext());
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
            feedbackContainer.addView(view, D1());
            i = i2;
        }
        getFeedbackBackImage().setVisibility(0);
        getFeedbackBackText().setVisibility(0);
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(feedbackModel, this, 163);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackBackImage(), aCListenerS16S0200000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackBackText(), aCListenerS16S0200000_2);
        Q1();
    }

    public final void Z1(float f) {
        ToolsKt.LJJI(getFeedbackClose(), f, null, Integer.valueOf(C589700Mxp.LIZLLL(28)), Integer.valueOf(C589700Mxp.LIZLLL(28)), null, null, null, null, false, null, 1010);
        int iLIZLLL = (int) (C589700Mxp.LIZLLL(8) * f);
        getFeedbackClose().setPadding(iLIZLLL, iLIZLLL, iLIZLLL, iLIZLLL);
        ToolsKt.LJJI(getFeedbackBackImage(), f, null, Integer.valueOf(C589700Mxp.LIZLLL(20)), Integer.valueOf(C589700Mxp.LIZLLL(28)), null, null, null, null, false, null, 1010);
        getFeedbackBackImage().setPadding(iLIZLLL, iLIZLLL, 0, iLIZLLL);
        ToolsKt.LJJI(getFeedbackBackText(), f, null, null, Integer.valueOf(C589700Mxp.LIZLLL(28)), Integer.valueOf(C589700Mxp.LIZLLL(4)), null, null, null, false, null, 998);
        getFeedbackBackText().setTextSize(1, 13 * f);
        ToolsKt.LJJI(getFeedbackContainer(), f, null, null, null, Integer.valueOf(C589700Mxp.LIZLLL(8)), null, Integer.valueOf(C589700Mxp.LIZLLL(8)), null, false, null, 942);
    }

    public final void V1(FeedbackModel feedbackModel) {
        boolean z;
        this.j = 1;
        getFeedbackBackImage().setVisibility(8);
        getFeedbackBackText().setVisibility(8);
        LinearLayout feedbackContainer = getFeedbackContainer();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(feedbackContainer);
        int i = 0;
        for (Object obj : feedbackModel.LIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C320330CaK c320330CaK = (C320330CaK) obj;
            View viewH1 = H1(c320330CaK, true);
            FeedbackData.Item item = c320330CaK.LIZJ;
            if (item != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH1, new ACListenerS16S0200000_2(feedbackModel, item, BalanceExecutionNormalLow.ID));
            }
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            feedbackContainer.addView(viewH1, E1(z));
            View view = new View(getContext());
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
            feedbackContainer.addView(view, D1());
            i = i2;
        }
        if (feedbackModel.LIZJ) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(feedbackModel.LIZLLL);
            sb.append(" 按钮");
            ToolsKt.LJIL(linearLayout, StringBuilderCache.release(sb));
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            ImageView imageView = new ImageView(linearLayout.getContext());
            imageView.setImageResource(R.drawable.__res_0x7f085ae6);
            ToolsKt.LIZIZ(imageView);
            linearLayout.addView(imageView, (int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(20.0f))), (int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(20.0f))));
            TextView textView = new TextView(linearLayout.getContext());
            textView.setText(feedbackModel.LIZLLL);
            textView.setTextSize(1, L1(P1(13.0f)));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
            textView.setMaxLines(1);
            textView.setMaxWidth(C589700Mxp.LIZLLL(Float.valueOf(P1(105.0f))));
            ToolsKt.LIZIZ(textView);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = (int) UIUtils.dip2Px(linearLayout.getContext(), P1(6.0f));
            linearLayout.addView(textView, layoutParams);
            ImageView imageView2 = new ImageView(linearLayout.getContext());
            imageView2.setImageResource(R.drawable.__res_0x7f085ae3);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(12.0f))), (int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(12.0f))));
            layoutParams2.leftMargin = (int) UIUtils.dip2Px(linearLayout.getContext(), P1(2.0f));
            linearLayout.addView(imageView2, layoutParams2);
            getFeedbackContainer().addView(linearLayout, E1(false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(feedbackModel, this, 161));
        }
        if (feedbackModel.LJ) {
            getFeedbackFindSimilarBg().setVisibility(0);
            getFeedbackFindSimilarText().setVisibility(0);
            getFeedbackFindSimilarImage().setVisibility(0);
            return;
        }
        Q1();
    }

    public final void T1(FeedbackModel feedbackModel, float f) {
        Intrinsics.checkNotNullParameter(feedbackModel, "feedbackModel");
        this.k = feedbackModel;
        this.i = f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04f7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1194604f7.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1194604f7 viewOnClickListenerC1194604f7, View view) {
                String simpleName;
                viewOnClickListenerC1194604f7.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1194604f7.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.fee2.FeedbackView$setData$1", "com_bytedance_android_shopping_mall_homepage_card_common_feedback_FeedbackView$setData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        V1(feedbackModel);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackClose(), new ACListenerS40S0100000_2(feedbackModel, 891));
        if (!feedbackModel.LJ) {
            Q1();
        } else {
            getFeedbackFindSimilarBg().setVisibility(0);
            getFeedbackFindSimilarText().setVisibility(0);
            getFeedbackFindSimilarImage().setVisibility(0);
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(feedbackModel, 892);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackFindSimilarBg(), aCListenerS40S0100000_2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackFindSimilarText(), aCListenerS40S0100000_2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFeedbackFindSimilarImage(), aCListenerS40S0100000_2);
        }
        Z1(f);
    }

    public final View H1(C320330CaK c320330CaK, boolean z) {
        int i;
        LinearLayout linearLayout = new LinearLayout(getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c320330CaK.LIZIZ);
        sb.append(" 按钮");
        ToolsKt.LJIL(linearLayout, StringBuilderCache.release(sb));
        linearLayout.setOrientation(0);
        if (z) {
            i = 16;
        } else {
            i = 17;
        }
        linearLayout.setGravity(i);
        if (z) {
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(linearLayout.getContext());
            if (!C585190MqY.LIZIZ(simpleDraweeView, c320330CaK.LIZ, "ec_na_mall", "ec_na_mall_feedback")) {
                simpleDraweeView.setImageURI(c320330CaK.LIZ);
            }
            ToolsKt.LIZIZ(simpleDraweeView);
            linearLayout.addView(simpleDraweeView, (int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(20.0f))), (int) L1(UIUtils.dip2Px(linearLayout.getContext(), P1(20.0f))));
        }
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(c320330CaK.LIZIZ);
        textView.setTextSize(1, L1(P1(13.0f)));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        ToolsKt.LIZIZ(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(linearLayout.getContext(), P1(6.0f));
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }
}
