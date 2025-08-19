package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import X.C0XNL;
import X.C0Z8X;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Color;
import com.ss.android.ugc.aweme.discover.model.ColorConfig;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ComparePriceEntranceContainerLayout extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public final SmartImageView d;
    public final TextView e;
    public Integer f;
    public final int g;
    public final int h;

    public final void setUiMode(Integer num) {
        this.f = num;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.com215", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_recommend_ComparePriceEntranceContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int LIZIZ(String str, int i) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.com215", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("ShopInfoContainerNew", e.toString());
            }
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComparePriceEntranceContainerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f4c, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.etx);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hrf);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxh);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p91);
    }

    public final void LIZ(ShopInfo data, RecommendListener listener) {
        boolean z;
        String shopNameColor;
        Color light;
        String shopNameColor2;
        Color light2;
        String shopNameColor3;
        Color dark;
        String shopNameColor4;
        Color dark2;
        List<String> urlList;
        List<String> urlList2;
        String str;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.LIZLLL(data);
        String shopName = data.getShopName();
        if (shopName != null && shopName.length() != 0 && (textView2 = this.a) != null) {
            textView2.setText(data.getShopName());
        }
        String enterShopText = data.getEnterShopText();
        if (enterShopText != null && enterShopText.length() != 0 && (textView = this.b) != null) {
            textView.setText(data.getEnterShopText());
        }
        String enterShopLowestPrice = data.getEnterShopLowestPrice();
        if (enterShopLowestPrice != null && enterShopLowestPrice.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setText(data.getEnterShopLowestPrice());
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        } else {
            TextView textView5 = this.e;
            if (textView5 != null) {
                textView5.setText("");
            }
            TextView textView6 = this.e;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        UrlModel shopLogo = data.getShopLogo();
        if (shopLogo != null && (urlList = shopLogo.getUrlList()) != null && !urlList.isEmpty()) {
            UrlModel shopLogo2 = data.getShopLogo();
            if (shopLogo2 != null && (urlList2 = shopLogo2.getUrlList()) != null && (str = urlList2.get(0)) != null) {
                str2 = str;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.display();
        }
        if (C0Z8X.LIZIZ(getContext(), this.f)) {
            TextView textView7 = this.a;
            if (textView7 != null) {
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601ad));
            }
            TextView textView8 = this.b;
            if (textView8 != null) {
                ColorConfig enterShopTextColor = data.getEnterShopTextColor();
                if (enterShopTextColor == null || (dark2 = enterShopTextColor.getDark()) == null || (shopNameColor4 = dark2.getArgbHex()) == null) {
                    shopNameColor4 = data.getShopNameColor();
                }
                textView8.setTextColor(LIZIZ(shopNameColor4, this.h));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                ColorConfig enterShopIconColor = data.getEnterShopIconColor();
                if (enterShopIconColor == null || (dark = enterShopIconColor.getDark()) == null || (shopNameColor3 = dark.getArgbHex()) == null) {
                    shopNameColor3 = data.getShopNameColor();
                }
                imageView.setColorFilter(LIZIZ(shopNameColor3, this.g));
            }
        } else {
            TextView textView9 = this.a;
            if (textView9 != null) {
                textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601ae));
            }
            TextView textView10 = this.b;
            if (textView10 != null) {
                ColorConfig enterShopTextColor2 = data.getEnterShopTextColor();
                if (enterShopTextColor2 == null || (light2 = enterShopTextColor2.getLight()) == null || (shopNameColor2 = light2.getArgbHex()) == null) {
                    shopNameColor2 = data.getShopNameColor();
                }
                textView10.setTextColor(LIZIZ(shopNameColor2, this.h));
            }
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                ColorConfig enterShopIconColor2 = data.getEnterShopIconColor();
                if (enterShopIconColor2 == null || (light = enterShopIconColor2.getLight()) == null || (shopNameColor = light.getArgbHex()) == null) {
                    shopNameColor = data.getShopNameColor();
                }
                imageView2.setColorFilter(LIZIZ(shopNameColor, this.g));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(listener, data, 419));
    }
}
