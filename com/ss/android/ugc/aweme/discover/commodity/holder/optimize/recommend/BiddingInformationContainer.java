package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import X.C0YN2;
import X.C0Z8X;
import X.C1886730z5Y;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.BiddingInformationContainerLayout;
import com.ss.android.ugc.aweme.discover.model.BiddingInformation;
import com.ss.android.ugc.aweme.discover.model.Color;
import com.ss.android.ugc.aweme.discover.model.ColorConfig;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.PicConfig;
import com.ss.android.ugc.aweme.discover.model.PicUrl;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.TextConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class BiddingInformationContainer {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Lazy LIZJ;

    public final BiddingInformationContainerLayout LIZIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BiddingInformationContainerLayout) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Commodity commodity;
        BiddingInformation biddingInformation;
        T lightUrl;
        Color light;
        PicUrl picUrl;
        PicUrl picUrl2;
        String lightUrl2;
        SmartImageView smartImageView;
        String argbHex;
        ColorConfig textColor;
        Color light2;
        T darkUrl;
        Color dark;
        PicUrl picUrl3;
        PicUrl picUrl4;
        String darkUrl2;
        SmartImageView smartImageView2;
        String argbHex2;
        ColorConfig textColor2;
        Color dark2;
        String textContent;
        LIZIZ().setVisibility(8);
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (biddingInformation = commodity.getBiddingInformation()) != null) {
            LIZIZ().setVisibility(0);
            final BiddingInformationContainerLayout biddingInformationContainerLayoutLIZIZ = LIZIZ();
            RecommendListener listener = this.LIZIZ;
            biddingInformationContainerLayoutLIZIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            listener.LJFF();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(biddingInformationContainerLayoutLIZIZ.getContext(), R.color.__res_0x7f060005);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(biddingInformationContainerLayoutLIZIZ.getContext(), R.color.BGCard);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = "";
            objectRef.element = "";
            C0YN2.LJIIJ(biddingInformationContainerLayoutLIZIZ, 60, true, true, true, true);
            TextView textView = biddingInformationContainerLayoutLIZIZ.a;
            if (textView != null) {
                TextConfig text = biddingInformation.getText();
                if (text != null && (textContent = text.getTextContent()) != null) {
                    str = textContent;
                }
                textView.setText(str);
            }
            String argbHex3 = null;
            if (C0Z8X.LIZ(biddingInformationContainerLayoutLIZIZ.getContext())) {
                TextView textView2 = biddingInformationContainerLayoutLIZIZ.a;
                if (textView2 != null) {
                    TextConfig text2 = biddingInformation.getText();
                    if (text2 != null && (textColor2 = text2.getTextColor()) != null && (dark2 = textColor2.getDark()) != null) {
                        argbHex2 = dark2.getArgbHex();
                    } else {
                        argbHex2 = null;
                    }
                    textView2.setTextColor(BiddingInformationContainerLayout.LIZ(argbHex2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                }
                PicConfig icon = biddingInformation.getIcon();
                if (icon != null && (picUrl4 = icon.getPicUrl()) != null && (darkUrl2 = picUrl4.getDarkUrl()) != null && (smartImageView2 = biddingInformationContainerLayoutLIZIZ.b) != null) {
                    C1886730z5Y.LIZ(smartImageView2, darkUrl2, null, null, null, 254);
                }
                PicConfig backgroundImage = biddingInformation.getBackgroundImage();
                if (backgroundImage != null && (picUrl3 = backgroundImage.getPicUrl()) != null) {
                    darkUrl = picUrl3.getDarkUrl();
                } else {
                    darkUrl = 0;
                }
                objectRef.element = darkUrl;
                ColorConfig backgroundColor = biddingInformation.getBackgroundColor();
                if (backgroundColor != null && (dark = backgroundColor.getDark()) != null) {
                    argbHex3 = dark.getArgbHex();
                }
                biddingInformationContainerLayoutLIZIZ.setBackgroundColor(BiddingInformationContainerLayout.LIZ(argbHex3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
            } else {
                TextView textView3 = biddingInformationContainerLayoutLIZIZ.a;
                if (textView3 != null) {
                    TextConfig text3 = biddingInformation.getText();
                    if (text3 != null && (textColor = text3.getTextColor()) != null && (light2 = textColor.getLight()) != null) {
                        argbHex = light2.getArgbHex();
                    } else {
                        argbHex = null;
                    }
                    textView3.setTextColor(BiddingInformationContainerLayout.LIZ(argbHex, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                }
                PicConfig icon2 = biddingInformation.getIcon();
                if (icon2 != null && (picUrl2 = icon2.getPicUrl()) != null && (lightUrl2 = picUrl2.getLightUrl()) != null && (smartImageView = biddingInformationContainerLayoutLIZIZ.b) != null) {
                    C1886730z5Y.LIZ(smartImageView, lightUrl2, null, null, null, 254);
                }
                PicConfig backgroundImage2 = biddingInformation.getBackgroundImage();
                if (backgroundImage2 != null && (picUrl = backgroundImage2.getPicUrl()) != null) {
                    lightUrl = picUrl.getLightUrl();
                } else {
                    lightUrl = 0;
                }
                objectRef.element = lightUrl;
                ColorConfig backgroundColor2 = biddingInformation.getBackgroundColor();
                if (backgroundColor2 != null && (light = backgroundColor2.getLight()) != null) {
                    argbHex3 = light.getArgbHex();
                }
                biddingInformationContainerLayoutLIZIZ.setBackgroundColor(BiddingInformationContainerLayout.LIZ(argbHex3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
            }
            TextView textView4 = biddingInformationContainerLayoutLIZIZ.a;
            if (textView4 != null) {
                TimonTransmit.android_view_View_post(textView4, new Runnable() { // from class: X.0YMf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartImageView smartImageView3;
                        BiddingInformationContainerLayout biddingInformationContainerLayout = biddingInformationContainerLayoutLIZIZ;
                        C1044620dBJ.LJJJLZIJ(biddingInformationContainerLayout.getWidth(), biddingInformationContainerLayoutLIZIZ.getHeight(), biddingInformationContainerLayout.c);
                        String str2 = objectRef.element;
                        if (str2 != null && (smartImageView3 = biddingInformationContainerLayoutLIZIZ.c) != null) {
                            C1886730z5Y.LIZ(smartImageView3, str2, null, null, null, 254);
                        }
                    }
                });
            }
        }
    }

    public BiddingInformationContainer(ViewGroup container, RecommendListener listener) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = container;
        this.LIZIZ = listener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 258));
    }
}
