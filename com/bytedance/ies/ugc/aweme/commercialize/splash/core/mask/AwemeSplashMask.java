package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask;

import X.AbstractC21338218Vt;
import X.AnonymousClass0125;
import X.C01AM;
import X.C0XNL;
import X.C18U7;
import X.C18Y7;
import X.C18YD;
import X.C18ZC;
import X.C18ZO;
import X.C18ZP;
import X.C18ZV;
import X.C21342218Xh;
import X.C21346618Yz;
import X.C21350318aA;
import X.InterfaceC1569450qpo;
import X.InterfaceC21338518Vw;
import X.InterfaceC21352818aZ;
import X.ViewTreeObserverOnPreDrawListenerC21345718Yq;
import Y.ACListenerS29S0200000_16;
import Y.ACallableS409S0100000_22;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.SplashSkipView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import com.ss.android.ad.splash.monitor.OriginSplashBootMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AwemeSplashMask extends RelativeLayout {
    public boolean a;
    public TopViewMaskManager b;
    public InterfaceC21338518Vw c;
    public InterfaceC21352818aZ d;

    public final InterfaceC21338518Vw getStyleListener() {
        return this.c;
    }

    public final InterfaceC21352818aZ getTransitListener() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TopViewMaskManager topViewMaskManager = this.b;
        if (topViewMaskManager != null) {
            topViewMaskManager.LIZIZ(false);
        }
        this.d = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public final void LIZIZ() {
        this.a = true;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bi__res_0x7f0a0e53);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin += ScreenUtils.getStatusBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v141, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v29, types: [T, kotlin.Unit] */
    public final void LIZ() throws Resources.NotFoundException {
        AwemeSplashInfo.SkipInfo skipInfo;
        String string;
        ViewGroup viewGroup;
        AwemeSplashInfo.LabelInfo labelInfo;
        int position;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int i;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        final int widthExtraSize;
        final int heightExtraSize;
        T t2;
        String predownloadText;
        final View view;
        String text;
        C18YD c18yd;
        C21342218Xh c21342218XhLJJJIL;
        ViewTreeObserverOnPreDrawListenerC21345718Yq viewTreeObserverOnPreDrawListenerC21345718Yq;
        ViewGroup viewGroupLIZIZ;
        JSONObject jSONObject;
        List<View> listLIZ;
        this.a = false;
        TopViewMaskManager topViewMaskManager = this.b;
        if (topViewMaskManager != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ((C21350318aA) topViewMaskManager.LJII.getValue()).LIZIZ();
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            final AwemeSplashBottomLayerManager awemeSplashBottomLayerManager = (AwemeSplashBottomLayerManager) topViewMaskManager.LJI.getValue();
            Aweme aweme = topViewMaskManager.LIZ().LIZIZ;
            awemeSplashBottomLayerManager.getClass();
            AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
            int logoColor = 4;
            if (C01AM.LIZ) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bjd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (listLIZ = ViewExtensionKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZ) {
                        if (((View) obj).getId() != R.id.bi9) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setVisibility(8);
                    }
                }
                if (awemeSplashInfoLJIILLIIL != null) {
                    AwemeSplashInfo.SkipInfo skipInfo2 = awemeSplashInfoLJIILLIIL.getSkipInfo();
                    if (skipInfo2 == null) {
                        skipInfo2 = new AwemeSplashInfo.SkipInfo();
                        skipInfo2.setText(awemeSplashBottomLayerManager.LIZ.getContext().getString(R.string.__res_0x7f118508));
                        skipInfo2.setTextColor("#FFFFFFFF");
                        skipInfo2.setBackgroundColor("#26000000");
                    }
                    C18ZC c18zcLIZ = C18ZC.LIZ(FormatExtensionKtKt.toJSONObject(skipInfo2));
                    Intrinsics.checkNotNullExpressionValue(c18zcLIZ, "createAdSkipInfo(...)");
                    AwemeSplashInfo.LabelInfo labelInfo2 = awemeSplashInfoLJIILLIIL.getLabelInfo();
                    if (labelInfo2 != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(labelInfo2);
                    } else {
                        jSONObject = null;
                    }
                    C18ZO c18zoLIZ = C18ZO.LIZ(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(c18zoLIZ, "createAdLabelInfo(...)");
                    C18ZP c18zp = new C18ZP(c18zcLIZ, c18zoLIZ, (long) awemeSplashInfoLJIILLIIL.getSplashShowTime());
                    if (CommonAdDataBaseUtils.LJJJJIZL(aweme)) {
                        logoColor = awemeSplashInfoLJIILLIIL.getLogoColor();
                    }
                    c18zp.LJ = logoColor;
                    c18zp.LIZLLL = awemeSplashInfoLJIILLIIL.getPredownloadText();
                    Context context = awemeSplashBottomLayerManager.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C21346618Yz c21346618Yz = new C21346618Yz(context, c18zp, new C18ZV() { // from class: X.18Yy
                        @Override // X.C18ZV
                        public final void LIZ() {
                        }

                        @Override // X.C18ZV
                        public final void LIZIZ(C18ZT endExtras) {
                            Intrinsics.checkNotNullParameter(endExtras, "endExtras");
                            Point point = endExtras.LIZJ;
                            if (point == null) {
                                point = new Point();
                            }
                            InterfaceC21338518Vw styleListener = awemeSplashBottomLayerManager.LIZ.getStyleListener();
                            if (styleListener != null) {
                                styleListener.LIZJ(point.x, point.y);
                            }
                        }
                    });
                    awemeSplashBottomLayerManager.LJ = c21346618Yz;
                    c21346618Yz.LIZ.LIZ();
                    SplashAdInteractView splashAdInteractView = c21346618Yz.LIZ;
                    if (splashAdInteractView != null) {
                        awemeSplashBottomLayerManager.LIZ.addView(splashAdInteractView);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(awemeSplashBottomLayerManager.LIZ.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.18Yx
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            CommercializeGlueService.LJJIFFI().LJIIJ();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(awemeSplashBottomLayerManager.LIZ.getViewTreeObserver(), this);
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
                viewGroup = null;
            } else {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bi__res_0x7f0a0e51);
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult2 = callScope2.getCallResult();
                    if (awemeSplashInfoLJIILLIIL != null && awemeSplashInfoLJIILLIIL.getLogoColor() == 4) {
                        imageView.setVisibility(4);
                    } else {
                        imageView.setVisibility(0);
                        CallScope callScope3 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope3.getHasMatched()) {
                            callScope3.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f085c80);
                        }
                        imageView.setImageResource(((Number) callScope3.getCallResult().value).intValue());
                    }
                    callResult2.value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                if (awemeSplashInfoLJIILLIIL != null) {
                    skipInfo = awemeSplashInfoLJIILLIIL.getSkipInfo();
                } else {
                    skipInfo = null;
                }
                final SplashSkipView splashSkipView = (SplashSkipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bi__res_0x7f0a0e54);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bjb);
                if (skipInfo != null && (text = skipInfo.getText()) != null && text.length() != 0) {
                    if (skipInfo != null) {
                        string = skipInfo.getText();
                    } else {
                        string = null;
                    }
                } else {
                    string = awemeSplashBottomLayerManager.LIZ.getContext().getResources().getString(R.string.__res_0x7f118508);
                }
                textView.setText(string);
                if (skipInfo == null && CommonAdDataBaseUtils.LJJJJIZL(aweme)) {
                    splashSkipView.setVisibility(8);
                    viewGroup = null;
                } else {
                    splashSkipView.setVisibility(0);
                    AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                    String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "reloc3skv";
                    Context context2 = awemeSplashBottomLayerManager.LIZ.getContext();
                    if (context2 == null || awemeSplashInfoLJIILLIIL2 == null || (labelInfo = awemeSplashInfoLJIILLIIL2.getLabelInfo()) == null || ((position = labelInfo.getPosition()) != 5 && position != 6 && position != 7)) {
                        viewGroup = null;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bja);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f085c78);
                        }
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bje);
                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams2.setMargins(0, 0, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext(), 20.0f), 0);
                            layoutParams2.rightToLeft = -1;
                            layoutParams2.rightToRight = 0;
                            layoutParams2.topToTop = R.id.bi__res_0x7f0a0e51;
                            layoutParams2.bottomToBottom = R.id.bi__res_0x7f0a0e51;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams2);
                        }
                        String text2 = labelInfo.getText();
                        String textColor = labelInfo.getTextColor();
                        String backgroundColor = labelInfo.getBackgroundColor();
                        if (!TextUtils.isEmpty(text2)) {
                            Intrinsics.checkNotNull(text2);
                        } else {
                            text2 = "广告";
                        }
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.awe67", "reloc3skv", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                        }
                        try {
                            strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                            i = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.co.mas.awe67", strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "java/lang/Exception", ProfileManager.VERSION);
                            i = 637534208;
                        }
                        int iDip2Px = (int) UIUtils.dip2Px(context2, 2.0f);
                        int iDip2Px2 = (int) UIUtils.dip2Px(context2, 1.0f);
                        TextView textView2 = new TextView(context2);
                        textView2.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(i);
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context2, 2.0f));
                        textView2.setBackground(gradientDrawable);
                        textView2.setText(text2);
                        textView2.setTextSize(10.0f);
                        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        textView2.setGravity(17);
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams4.addRule(12);
                        layoutParams4.addRule(9);
                        int iDip2Px3 = (int) UIUtils.dip2Px(context2, 34.0f);
                        if (position == 7) {
                            iDip2Px3 = (int) UIUtils.dip2Px(context2, 36.0f);
                        }
                        layoutParams4.setMargins((int) UIUtils.dip2Px(context2, 20.0f), 0, 0, iDip2Px3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
                        awemeSplashBottomLayerManager.LIZIZ = textView2;
                        awemeSplashBottomLayerManager.LIZ.addView(textView2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bi__res_0x7f0a0e54);
                        if (position != 5) {
                            if (position != 6) {
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                                AwemeSplashBottomLayerManager.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, context2.getString(R.string.__res_0x7f118509));
                                viewGroup = null;
                            } else {
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                                viewGroup = null;
                                AwemeSplashBottomLayerManager.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null);
                            }
                        } else {
                            viewGroup = null;
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                            if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                                layoutParams.setMargins(0, 0, 0, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext(), 40.0f));
                                layoutParams.leftToLeft = 0;
                                layoutParams.rightToRight = 0;
                                layoutParams.bottomToBottom = 0;
                                layoutParams.topToTop = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams);
                            }
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bjb);
                            if (textView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new LinearLayout.LayoutParams(-2, -2));
                                textView3.setTextSize(18.0f);
                                textView3.setTextColor(-1);
                                textView3.setShadowLayer(UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext(), 4.0f), 0.0f, UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext(), 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a6000000"));
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(awemeSplashBottomLayerManager.LIZ.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.18Yw
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            CommercializeGlueService.LJJIFFI().LJIIJ();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(awemeSplashBottomLayerManager.LIZ.getViewTreeObserver(), this);
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
                Intrinsics.checkNotNull(splashSkipView);
                if (skipInfo != null) {
                    widthExtraSize = skipInfo.getWidthExtraSize();
                    heightExtraSize = skipInfo.getHeightExtraSize();
                } else {
                    widthExtraSize = 0;
                    heightExtraSize = 0;
                }
                Object parent = splashSkipView.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null && (widthExtraSize > 0 || heightExtraSize > 0)) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.045G
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(splashSkipView, rect);
                            int i2 = rect.left;
                            int i3 = widthExtraSize;
                            rect.left = i2 - i3;
                            rect.right += i3;
                            int i4 = rect.top;
                            int i5 = heightExtraSize;
                            rect.top = i4 - i5;
                            rect.bottom += i5;
                            view.setTouchDelegate(new TouchDelegate(rect, splashSkipView));
                        }
                    });
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(splashSkipView, new ACListenerS29S0200000_16(awemeSplashBottomLayerManager, splashSkipView, 20));
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashBottomLayerManager.LIZ, R.id.bje);
                if (textView4 != null) {
                    CallScope callScope4 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope4.getHasMatched()) {
                        CallResult callResult3 = callScope4.getCallResult();
                        textView4.setVisibility(0);
                        if (awemeSplashInfoLJIILLIIL != null && (predownloadText = awemeSplashInfoLJIILLIIL.getPredownloadText()) != null) {
                            if (predownloadText.length() > 0) {
                                textView4.setText(predownloadText);
                            }
                            t2 = Unit.INSTANCE;
                        } else {
                            t2 = viewGroup;
                        }
                        callResult3.value = t2;
                    }
                    callScope4.getCallResult();
                }
            }
            C18Y7 c18y7 = (C18Y7) awemeSplashBottomLayerManager.LIZJ.getValue();
            c18y7.getClass();
            InterfaceC1569450qpo interfaceC1569450qpoLJIIL = SplashAdDataManagerSelector.LIZ.LJIIL();
            if ((interfaceC1569450qpoLJIIL instanceof C18YD) && (c18yd = (C18YD) interfaceC1569450qpoLJIIL) != null && (c21342218XhLJJJIL = c18yd.LJJJIL()) != null) {
                int i2 = c21342218XhLJJJIL.LIZIZ;
                C21342218Xh c21342218XhLJJJIL2 = c18yd.LJJJIL();
                if (c21342218XhLJJJIL2 != null) {
                    int i3 = c21342218XhLJJJIL2.LIZJ;
                    Context context3 = c18y7.LIZ.getContext();
                    if (context3 != null && interfaceC1569450qpoLJIIL != null && (interfaceC1569450qpoLJIIL instanceof C18YD)) {
                        viewTreeObserverOnPreDrawListenerC21345718Yq = new ViewTreeObserverOnPreDrawListenerC21345718Yq(context3, (C18YD) interfaceC1569450qpoLJIIL);
                    } else {
                        viewTreeObserverOnPreDrawListenerC21345718Yq = viewGroup;
                    }
                    c18y7.LIZIZ = viewTreeObserverOnPreDrawListenerC21345718Yq;
                    if (viewTreeObserverOnPreDrawListenerC21345718Yq != 0 && (viewGroupLIZIZ = viewTreeObserverOnPreDrawListenerC21345718Yq.LIZIZ(i2, i3)) != null) {
                        awemeSplashBottomLayerManager.LIZ.addView(viewGroupLIZIZ, 0);
                        viewGroup = viewGroupLIZIZ;
                    }
                }
            }
            awemeSplashBottomLayerManager.LIZLLL = viewGroup;
            AbstractC21338218Vt abstractC21338218Vt = (AbstractC21338218Vt) topViewMaskManager.LJFF.getValue();
            if (abstractC21338218Vt != null) {
                abstractC21338218Vt.LIZ(topViewMaskManager.LIZ());
            }
            topViewMaskManager.LIZ();
            CallScope callScope5 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult4 = callScope5.getCallResult();
            Task.callInBackground(new ACallableS409S0100000_22(topViewMaskManager, 5));
            C18U7 c18u7 = OriginSplashBootMonitor.LIZ;
            c18u7.LIZJ(SystemClock.uptimeMillis(), "topview_first_render");
            c18u7.LIZJ = true;
            ?? r1 = Unit.INSTANCE;
            callResult4.value = r1;
            callScope5.setHasMatched(true);
            if (!callScope5.getHasMatched()) {
                callScope5.getCallResult().value = r1;
            }
            callScope5.getCallResult();
        }
    }

    public final void setStyleListener(InterfaceC21338518Vw interfaceC21338518Vw) {
        this.c = interfaceC21338518Vw;
    }

    public final void setTransitListener(InterfaceC21352818aZ interfaceC21352818aZ) {
        this.d = interfaceC21352818aZ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            boolean z = AnonymousClass0125.LIZ;
            if (!AnonymousClass0125.LIZ) {
                return true;
            }
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.AwemeSplashMask", "com_bytedance_ies_ugc_aweme_commercialize_splash_core_mask_AwemeSplashMask_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeSplashMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
