package com.ss.android.ad.splash.goods.card;

import X.C0X7D;
import X.C0XNL;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21346118Yu;
import X.C21359518be;
import X.C21365218cZ;
import X.C21366018ch;
import X.C2141208Kh;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.model.compliance.GoodsCardStyle;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplashGoodsCardsContainerView extends C21366018ch {
    public final SplashGoodsCardStyleView d;
    public boolean e;

    public final HashMap<String, View> getThreeGoodsCardsViewList() {
        List<View> mGoodsCardsViewList = this.d.getMGoodsCardsViewList();
        HashMap<String, View> map = new HashMap<>();
        int i = 0;
        for (View view : mGoodsCardsViewList) {
            int i2 = i + 1;
            if (i < 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("goodsCard");
                sb.append(i2);
                map.put(StringBuilderCache.release(sb), view);
            }
            i = i2;
        }
        return map;
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.car.SplashGoodsCardsContainerView", "com_ss_android_ad_splash_goods_card_SplashGoodsCardsContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(GoodsCardStyle goodsCardStyle) {
        String str;
        Intrinsics.checkNotNullParameter(goodsCardStyle, "goodsCardStyle");
        SplashGoodsCardStyleView splashGoodsCardStyleView = this.d;
        final ALambdaS517S0200000_44 aLambdaS517S0200000_44 = new ALambdaS517S0200000_44(this, goodsCardStyle, 5);
        splashGoodsCardStyleView.getClass();
        View view = new View(splashGoodsCardStyleView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, C0X7D.LIZLLL(289, view)));
        view.setBackground(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f085c7e));
        splashGoodsCardStyleView.addView(view);
        ((ArrayList) splashGoodsCardStyleView.c).add(view);
        LinearLayout linearLayout = new LinearLayout(splashGoodsCardStyleView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, C0X7D.LIZLLL(46, linearLayout));
        layoutParams.gravity = 80;
        linearLayout.setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        splashGoodsCardStyleView.addView(linearLayout);
        TextView textView = new TextView(splashGoodsCardStyleView.getContext());
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(-1);
        textView.setText(goodsCardStyle.LIZ);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setShadowLayer(C0X7D.LIZIZ(2.0f, textView), 0.0f, C0X7D.LIZIZ(2.0f, textView), 1073741824);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
        linearLayout.addView(textView);
        ((ArrayList) splashGoodsCardStyleView.c).add(textView);
        String strLIZ = C21346118Yu.LIZ(goodsCardStyle.LIZIZ);
        String str2 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZ2 = C21346118Yu.LIZ(goodsCardStyle.LIZJ);
        if (strLIZ2 != null) {
            str2 = strLIZ2;
        }
        ArrayList arrayList = new ArrayList();
        for (C21365218cZ goodsCard : goodsCardStyle.LIZLLL) {
            Context context = splashGoodsCardStyleView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C2141208Kh c2141208Kh = new C2141208Kh(context);
            Intrinsics.checkNotNullParameter(goodsCard, "goodsCard");
            ImageView imageView = c2141208Kh.a;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new RelativeLayout.LayoutParams(C0X7D.LIZLLL(110, imageView), C0X7D.LIZLLL(120, imageView)));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            C21346118Yu.LIZLLL(imageView, strLIZ);
            c2141208Kh.addView(imageView);
            ImageView imageView2 = new ImageView(c2141208Kh.getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(70, imageView2), C0X7D.LIZLLL(70, imageView2));
            layoutParams2.addRule(14);
            layoutParams2.setMargins(0, C0X7D.LIZLLL(13, imageView2), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            C21342218Xh c21342218Xh = goodsCard.LIZ;
            if (c21342218Xh != null) {
                str = c21342218Xh.LIZLLL;
            } else {
                str = null;
            }
            String strLJIILJJIL = C21342318Xi.LJIILJJIL(str);
            if (strLJIILJJIL != null) {
                C21346118Yu.LIZLLL(imageView2, strLJIILJJIL);
                imageView2.setId(R.id.ys5);
                SceneContextHookUtil.setViewInvokePoint(imageView2, "com.ss.android.ad.splash.goods.card.GoodsCardView.bindGoodsCardView()");
                c2141208Kh.addView(imageView2);
            }
            c2141208Kh.c = imageView2;
            if (goodsCard.LIZIZ.length() > 0) {
                LinearLayout linearLayout2 = new LinearLayout(c2141208Kh.getContext());
                linearLayout2.setOrientation(0);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams3.addRule(3, R.id.ys5);
                layoutParams3.addRule(14);
                layoutParams3.setMargins(0, C0X7D.LIZLLL(5, linearLayout2), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams3);
                c2141208Kh.addView(linearLayout2);
                linearLayout2.setGravity(17);
                TextView textView2 = new TextView(c2141208Kh.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(goodsCard.LIZIZ);
                textView2.setIncludeFontPadding(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new RelativeLayout.LayoutParams(-2, -2));
                linearLayout2.addView(textView2);
                ImageView imageView3 = new ImageView(c2141208Kh.getContext());
                C21346118Yu.LIZLLL(imageView3, str2);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(10, imageView3), C0X7D.LIZLLL(10, imageView3));
                imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
                linearLayout2.addView(imageView3);
                c2141208Kh.b = linearLayout2;
            }
            arrayList.add(c2141208Kh);
            ((ArrayList) splashGoodsCardStyleView.c).add(c2141208Kh);
        }
        LinearLayout linearLayout3 = new LinearLayout(splashGoodsCardStyleView.getContext());
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.setMargins(0, C0X7D.LIZLLL(12, linearLayout3), 0, 0);
        linearLayout3.setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams5);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3);
        if (arrayList.size() == 3) {
            C2141208Kh c2141208Kh2 = (C2141208Kh) arrayList.get(0);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2, 1.0f);
            c2141208Kh2.setClipChildren(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2141208Kh2, layoutParams6);
            linearLayout3.addView(c2141208Kh2);
            C0X7D.LJI(c2141208Kh2, new Function2<Float, Float, Unit>() { // from class: com.ss.android.ad.splash.goods.card.SplashGoodsCardStyleView$bindView$3$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                    f.floatValue();
                    f2.floatValue();
                    aLambdaS517S0200000_44.invoke(0);
                    return Unit.INSTANCE;
                }
            });
            View goodsDetailView = c2141208Kh2.getGoodsDetailView();
            if (goodsDetailView != null) {
                ((ArrayList) splashGoodsCardStyleView.a).add(goodsDetailView);
            }
            C2141208Kh c2141208Kh3 = (C2141208Kh) arrayList.get(1);
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2, 1.0f);
            layoutParams7.setMargins(C0X7D.LIZLLL(6, c2141208Kh3), 0, 0, 0);
            c2141208Kh3.setClipChildren(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2141208Kh3, layoutParams7);
            linearLayout3.addView(c2141208Kh3);
            C0X7D.LJI(c2141208Kh3, new Function2<Float, Float, Unit>() { // from class: com.ss.android.ad.splash.goods.card.SplashGoodsCardStyleView$bindView$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                    f.floatValue();
                    f2.floatValue();
                    aLambdaS517S0200000_44.invoke(1);
                    return Unit.INSTANCE;
                }
            });
            View goodsDetailView2 = c2141208Kh3.getGoodsDetailView();
            if (goodsDetailView2 != null) {
                ((ArrayList) splashGoodsCardStyleView.a).add(goodsDetailView2);
            }
            C2141208Kh c2141208Kh4 = (C2141208Kh) arrayList.get(2);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2, 1.0f);
            layoutParams8.setMargins(C0X7D.LIZLLL(6, c2141208Kh4), 0, 0, 0);
            c2141208Kh4.setClipChildren(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2141208Kh4, layoutParams8);
            linearLayout3.addView(c2141208Kh4);
            C0X7D.LJI(c2141208Kh4, new Function2<Float, Float, Unit>() { // from class: com.ss.android.ad.splash.goods.card.SplashGoodsCardStyleView$bindView$5$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                    f.floatValue();
                    f2.floatValue();
                    aLambdaS517S0200000_44.invoke(2);
                    return Unit.INSTANCE;
                }
            });
            View goodsDetailView3 = c2141208Kh4.getGoodsDetailView();
            if (goodsDetailView3 != null) {
                ((ArrayList) splashGoodsCardStyleView.a).add(goodsDetailView3);
            }
        }
        String str3 = goodsCardStyle.LJ;
        if (str3.length() == 0) {
            str3 = "点击任意卡片跳转至详情页";
        }
        TextView textView3 = new TextView(splashGoodsCardStyleView.getContext());
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        textView3.setText(str3);
        textView3.setShadowLayer(C0X7D.LIZIZ(2.0f, textView3), 0.0f, C0X7D.LIZIZ(0.5f, textView3), 1291845632);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.setMargins(0, C0X7D.LIZLLL(14, textView3), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams9);
        linearLayout.addView(textView3);
        ((ArrayList) splashGoodsCardStyleView.c).add(textView3);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams10.gravity = 81;
        splashGoodsCardStyleView.setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(splashGoodsCardStyleView, layoutParams10);
        addView(splashGoodsCardStyleView);
    }

    public SplashGoodsCardsContainerView(Context context, C21359518be styleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleProviderWrapper, "styleProviderWrapper");
        new LinkedHashMap();
        super(context, styleProviderWrapper);
        this.d = new SplashGoodsCardStyleView(context);
    }
}
