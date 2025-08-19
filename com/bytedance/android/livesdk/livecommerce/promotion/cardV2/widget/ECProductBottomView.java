package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget;

import X.C0XNL;
import X.C298660BgT;
import X.C298670BgU;
import X.C622630ONm;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECAutoScaleLayout;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECProductBottomView extends ConstraintLayout implements View.OnClickListener {
    public Function2<? super View, ? super Integer, Unit> a;
    public final Guideline b;
    public final ECDraweeView c;
    public final List<View> d;
    public int e;
    public final TextView f;
    public final ECAutoScaleLayout g;
    public final ECDraweeView h;
    public final ECDraweeView i;

    public final Function2<View, Integer, Unit> getClickListener() {
        return this.a;
    }

    public final void setClickListener(Function2<? super View, ? super Integer, Unit> function2) {
        this.a = function2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            E1(this, view);
        } else {
            OperateMonitor.onClick(view, ECProductBottomView.class.getName());
            E1(this, view);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.w.ECProductBottomView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_widget_ECProductBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(C622630ONm promotionExtend) {
        Intrinsics.checkNotNullParameter(promotionExtend, "promotionExtend");
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(42);
        int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(8);
        int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(6);
        int iLIZJ4 = UtilityKotlinExtentionsKt.LIZJ(6);
        int iLIZJ5 = UtilityKotlinExtentionsKt.LIZJ(6);
        int iLIZJ6 = UtilityKotlinExtentionsKt.LIZJ(6);
        int iLIZJ7 = UtilityKotlinExtentionsKt.LIZJ(42);
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        ImageHelper.LJ(this.h, promotionExtend.LJII(), null, null, null, 120);
        TextView textView = this.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<C298670BgU> listLJIIIIZZ = promotionExtend.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (C298670BgU c298670BgU : listLJIIIIZZ) {
                String strLIZIZ = c298670BgU.LIZIZ();
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String strLIZ = c298670BgU.LIZ();
                eCColorUtils.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ);
                if (strLIZIZ != null && numLIZIZ != null) {
                    int iIntValue = numLIZIZ.intValue();
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) strLIZIZ);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iIntValue), length, spannableStringBuilder.length(), 33);
                }
            }
        }
        textView.setText(spannableStringBuilder);
        ImageHelper.LJ(this.c, promotionExtend.LJFF(), null, null, null, 120);
        ImageHelper.LJ(this.i, promotionExtend.LIZIZ(), null, null, null, 120);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = iLIZJ7;
        marginLayoutParams.setMargins(UtilityKotlinExtentionsKt.LIZJ(8), iLIZJ5, 0, iLIZJ6);
        List<C298660BgT> listLJI = promotionExtend.LJI();
        if (listLJI != null) {
            int i = 0;
            for (Object obj : listLJI) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C298660BgT c298660BgT = (C298660BgT) obj;
                if (i >= ((ArrayList) this.d).size()) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3461, (ViewGroup) null);
                    viewInflate.setId(ViewCompat.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(viewInflate, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.bindData()");
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iLIZJ, iLIZJ);
                    layoutParams2.setMargins(iLIZJ2, iLIZJ3, 0, iLIZJ4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams2);
                    this.e++;
                    List<View> list = this.d;
                    Intrinsics.checkNotNull(viewInflate);
                    ((ArrayList) list).add(viewInflate);
                    addView(viewInflate);
                }
                int i3 = this.e;
                if (i >= i3) {
                    this.e = i3 + 1;
                    ((View) ((ArrayList) this.d).get(i)).setVisibility(0);
                }
                ECLiveImageUtils.loadPromotionSmallImage((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((ArrayList) this.d).get(i), R.id.ndz), c298660BgT.LIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.d).get(i), this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((ArrayList) this.d).get(i), R.id.i5d).setVisibility(8);
                i = i2;
            }
        }
        List<C298660BgT> listLJI2 = promotionExtend.LJI();
        if (listLJI2 == null) {
            listLJI2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.e > listLJI2.size()) {
            int i4 = this.e;
            for (int size = listLJI2.size(); size < i4; size++) {
                this.e--;
                ((View) ((ArrayList) this.d).get(size)).setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(this.b.getId(), 3, 0, 3);
        constraintSet.connect(this.i.getId(), 6, 0, 6);
        constraintSet.connect(this.i.getId(), 3, 0, 3);
        constraintSet.connect(this.c.getId(), 6, 0, 6);
        constraintSet.connect(this.c.getId(), 3, this.b.getId(), 4);
        int id = this.c.getId();
        int i5 = this.e;
        int i6 = 0;
        while (i6 < i5) {
            int id2 = ((View) ((ArrayList) this.d).get(i6)).getId();
            constraintSet.connect(id2, 6, id, 7);
            constraintSet.connect(id2, 3, this.b.getId(), 4);
            constraintSet.connect(id2, 4, 0, 4);
            i6++;
            id = id2;
        }
        constraintSet.connect(this.g.getId(), 6, id, 7);
        constraintSet.connect(this.g.getId(), 7, this.h.getId(), 6);
        constraintSet.connect(this.g.getId(), 3, this.b.getId(), 4);
        constraintSet.connect(this.h.getId(), 6, this.g.getId(), 7);
        constraintSet.connect(this.h.getId(), 7, 0, 7);
        constraintSet.connect(this.h.getId(), 3, this.g.getId(), 3);
        constraintSet.connect(this.h.getId(), 4, this.g.getId(), 4);
        constraintSet.applyTo(this);
    }

    public static void E1(ECProductBottomView eCProductBottomView, View v) {
        eCProductBottomView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Function2<? super View, ? super Integer, Unit> function2 = eCProductBottomView.a;
        if (function2 != null) {
            int i = eCProductBottomView.e;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= i) {
                    break;
                }
                if (Intrinsics.areEqual(((ArrayList) eCProductBottomView.d).get(i3), v)) {
                    i2 = i3 + 1;
                    break;
                }
                i3++;
            }
            function2.invoke(v, Integer.valueOf(i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCProductBottomView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.w.ECProductBottomView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_widget_ECProductBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ECProductBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Guideline guideline = new Guideline(getContext());
        guideline.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(guideline, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.orientation = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideline, layoutParams);
        this.b = guideline;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
        eCDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(20), UtilityKotlinExtentionsKt.LIZJ(42));
        layoutParams2.setMargins(UtilityKotlinExtentionsKt.LIZJ(8), UtilityKotlinExtentionsKt.LIZJ(6), 0, UtilityKotlinExtentionsKt.LIZJ(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        this.c = eCDraweeView;
        this.d = new ArrayList();
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setTextSize(1, 12.0f);
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061974));
        this.f = textView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ECAutoScaleLayout eCAutoScaleLayout = new ECAutoScaleLayout(context4);
        eCAutoScaleLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCAutoScaleLayout, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams4.setMargins(UtilityKotlinExtentionsKt.LIZJ(16), UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(19.3d)), UtilityKotlinExtentionsKt.LIZJ(1), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCAutoScaleLayout, layoutParams4);
        eCAutoScaleLayout.setScaleType(2);
        eCAutoScaleLayout.addView(textView);
        this.g = eCAutoScaleLayout;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ECDraweeView eCDraweeView2 = new ECDraweeView(context5, null, 0);
        eCDraweeView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView2, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(9), UtilityKotlinExtentionsKt.LIZJ(9));
        layoutParams5.setMargins(0, 0, UtilityKotlinExtentionsKt.LIZJ(8), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams5);
        this.h = eCDraweeView2;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ECDraweeView eCDraweeView3 = new ECDraweeView(context6, null, 0);
        eCDraweeView3.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView3, "com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView3, new ConstraintLayout.LayoutParams(-1, -1));
        this.i = eCDraweeView3;
        addView(eCDraweeView3);
        addView(guideline);
        addView(eCDraweeView);
        addView(eCAutoScaleLayout);
        addView(eCDraweeView2);
    }
}
