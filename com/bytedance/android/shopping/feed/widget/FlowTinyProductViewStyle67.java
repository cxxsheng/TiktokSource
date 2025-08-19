package com.bytedance.android.shopping.feed.widget;

import X.C0XNL;
import X.C1886380z4z;
import X.C337470D4s;
import X.C345790DaI;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SellingPointInfoStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.widget.FlowTinyProductViewStyle67;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class FlowTinyProductViewStyle67 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ECDraweeView h;
    public final LinearLayout i;
    public final TextView j;
    public final TextView k;
    public final ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ECDraweeView f7131m;
    public ECDraweeView n;

    public final ECDraweeView getDiscountMinPriceBg() {
        return this.n;
    }

    public final ECDraweeView getLineDv() {
        return this.f7131m;
    }

    public final void setDiscountMinPriceBg(ECDraweeView eCDraweeView) {
        this.n = eCDraweeView;
    }

    public final void setLineDv(ECDraweeView eCDraweeView) {
        this.f7131m = eCDraweeView;
    }

    private final void setPriceViewSize(long j) {
        if (j / 100 >= 1000) {
            TextView textView = this.c;
            if (textView != null) {
                C337470D4s.LJIIIIZZ(10, textView);
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                C337470D4s.LJIIIIZZ(14, textView2);
                return;
            }
            return;
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            C337470D4s.LJIIIIZZ(11, textView3);
        }
        TextView textView4 = this.e;
        if (textView4 == null) {
            return;
        }
        C337470D4s.LJIIIIZZ(16, textView4);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.FlowTinyProductViewStyle67", "com_bytedance_android_shopping_feed_widget_FlowTinyProductViewStyle67_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final PromotionProductStruct promotion) {
        List<SellingPointInfoStruct> sellingPointInfo;
        PromotionDiscountPrice discountPrice;
        long jLongValue;
        PromotionDiscountPrice discountPrice2;
        String header;
        PromotionDiscountPrice discountPrice3;
        PromotionDiscountPrice discountPrice4;
        Long minPrice;
        Long minPrice2;
        String title;
        ECUrlModel eCUrlModel;
        List<ECUrlModel> images;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ECDraweeView eCDraweeView = this.h;
        Long minPrice3 = null;
        if (eCDraweeView != null) {
            PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
            if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
            } else {
                eCUrlModel = null;
            }
            ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_goods_feed", "ec_goods_feed_tiny"), null, null, null, null);
        }
        TextView textView = this.a;
        String str = "";
        if (textView != null) {
            PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
            if (baseInfo2 == null || (title = baseInfo2.getTitle()) == null) {
                title = "";
            }
            textView.setText(title);
        }
        PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
        if (baseInfo3 != null) {
            sellingPointInfo = baseInfo3.getSellingPointInfo();
        } else {
            sellingPointInfo = null;
        }
        if (sellingPointInfo == null) {
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
        } else {
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                TimonTransmit.android_view_View_post(textView4, new Runnable() { // from class: X.0D4y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<SellingPointInfoStruct> sellingPointInfo2;
                        int measuredWidth;
                        String content;
                        float fMeasureText;
                        TextPaint paint;
                        String content2;
                        FlowTinyProductViewStyle67 flowTinyProductViewStyle67 = this.a;
                        TextView textView5 = flowTinyProductViewStyle67.b;
                        if (textView5 != null) {
                            PromotionProductBaseStruct baseInfo4 = promotion.getBaseInfo();
                            if (baseInfo4 != null) {
                                sellingPointInfo2 = baseInfo4.getSellingPointInfo();
                            } else {
                                sellingPointInfo2 = null;
                            }
                            TextView textView6 = this.a.b;
                            if (textView6 != null) {
                                measuredWidth = textView6.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            flowTinyProductViewStyle67.getClass();
                            String strRelease = "";
                            if (sellingPointInfo2 != null && !sellingPointInfo2.isEmpty()) {
                                SellingPointInfoStruct sellingPointInfoStruct = (SellingPointInfoStruct) CollectionsKt___CollectionsKt.getOrNull(sellingPointInfo2, 0);
                                if (sellingPointInfoStruct == null || (content = sellingPointInfoStruct.getContent()) == null) {
                                    content = "";
                                }
                                SellingPointInfoStruct sellingPointInfoStruct2 = (SellingPointInfoStruct) CollectionsKt___CollectionsKt.getOrNull(sellingPointInfo2, 1);
                                if (sellingPointInfoStruct2 != null && (content2 = sellingPointInfoStruct2.getContent()) != null) {
                                    strRelease = content2;
                                }
                                if (strRelease.length() > 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(content);
                                    sb.append(" · ");
                                    sb.append(strRelease);
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = content;
                                }
                                TextView textView7 = flowTinyProductViewStyle67.b;
                                if (textView7 != null && (paint = textView7.getPaint()) != null) {
                                    fMeasureText = paint.measureText(strRelease);
                                } else {
                                    fMeasureText = 0.0f;
                                }
                                if (fMeasureText + 12.0f > measuredWidth) {
                                    strRelease = content;
                                }
                            }
                            textView5.setText(strRelease);
                        }
                    }
                });
            }
        }
        PromotionProductPriceStruct productPrice = promotion.getProductPrice();
        if (productPrice != null) {
            discountPrice = productPrice.getDiscountPrice();
        } else {
            discountPrice = null;
        }
        if (discountPrice == null) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            PromotionProductPriceStruct productPrice2 = promotion.getProductPrice();
            if (productPrice2 != null) {
                minPrice3 = productPrice2.getMinPrice();
            }
            String strLIZ = C345790DaI.LIZ(minPrice3);
            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) strLIZ, new char[]{'.'}, false, 0, 6, (Object) null), 0);
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) strLIZ, new char[]{'.'}, false, 0, 6, (Object) null), 1);
            if (str3 != null) {
                str = str3;
            }
            TextView textView5 = this.j;
            if (textView5 != null) {
                textView5.setText(str2);
            }
            if (str.length() > 0) {
                TextView textView6 = this.k;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                TextView textView7 = this.k;
                if (textView7 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('.');
                    sb.append(str);
                    textView7.setText(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            TextView textView8 = this.k;
            if (textView8 == null) {
                return;
            }
            textView8.setVisibility(8);
            return;
        }
        ConstraintLayout constraintLayout2 = this.l;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        TextView textView9 = this.d;
        if (textView9 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 165);
            PromotionProductPriceStruct productPrice3 = promotion.getProductPrice();
            if (productPrice3 != null) {
                minPrice2 = productPrice3.getMinPrice();
            } else {
                minPrice2 = null;
            }
            sb2.append(C345790DaI.LIZ(minPrice2));
            textView9.setText(StringBuilderCache.release(sb2));
        }
        PromotionProductPriceStruct productPrice4 = promotion.getProductPrice();
        if (productPrice4 != null && (discountPrice4 = productPrice4.getDiscountPrice()) != null && (minPrice = discountPrice4.getMinPrice()) != null) {
            jLongValue = minPrice.longValue();
        } else {
            jLongValue = 0;
        }
        setPriceViewSize(jLongValue);
        TextView textView10 = this.e;
        if (textView10 != null) {
            PromotionProductPriceStruct productPrice5 = promotion.getProductPrice();
            if (productPrice5 != null && (discountPrice3 = productPrice5.getDiscountPrice()) != null) {
                minPrice3 = discountPrice3.getMinPrice();
            }
            textView10.setText(C345790DaI.LIZ(minPrice3));
        }
        PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
        if (extraInfo != null && Intrinsics.areEqual(extraInfo.getNeedCheck(), Boolean.TRUE)) {
            TextView textView11 = this.f;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
        } else {
            TextView textView12 = this.f;
            if (textView12 != null) {
                textView12.setVisibility(8);
            }
        }
        TextView textView13 = this.g;
        if (textView13 == null) {
            return;
        }
        PromotionProductPriceStruct productPrice6 = promotion.getProductPrice();
        if (productPrice6 != null && (discountPrice2 = productPrice6.getDiscountPrice()) != null && (header = discountPrice2.getHeader()) != null) {
            str = header;
        }
        textView13.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowTinyProductViewStyle67(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dca, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uuw);
        this.h = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qmn);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qm__res_0x7f0a6e6c);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xrp);
        this.f7131m = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oto);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7q);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ndf);
        this.n = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7p);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7o);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7s);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7r);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b6p);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_w);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_y);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_x);
        this.l = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b6l);
    }
}
