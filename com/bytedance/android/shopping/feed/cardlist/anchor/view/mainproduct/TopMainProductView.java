package com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct;

import X.C0D55;
import X.C0DCA;
import X.C0DE8;
import X.C0DKQ;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLampStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.widget.inflowcardtitle.InFlowCardTitleView;
import com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopMainProductView extends BaseMainProductView {
    public final ECViewFlipper l;

    /* renamed from: m, reason: collision with root package name */
    public List<PromotionLampStruct> f7112m;
    public int n;
    public boolean o;

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView
    public int getLayout() {
        return R.layout.__res_0x7f0d1d41;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.o) {
            this.o = true;
            C0DKQ viewListener = getViewListener();
            if (viewListener != null) {
                viewListener.LIZIZ(this, getData(), getInflowMainCardLocationType());
            }
        }
    }

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView
    public final void LIZJ() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        InFlowSellingPointAreaView productSellingPoint;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        C0DE8 data = getData();
        if (data != null && (promotionLJFF = data.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (productSellingPoint = getProductSellingPoint()) != null) {
            productSellingPoint.setContentColor(R.color.__res_0x7f060b01);
            PromotionProductAuthorEntriesStruct entryInfo = promotionInfo.getEntryInfo();
            if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null) {
                leaderBoardEntry.setShowProductLeaderBoard(false);
            }
            productSellingPoint.setSellTextSize(12.0f);
            productSellingPoint.setSellTextStyle(LivePhotoEditExperiments.DEFAULT);
            productSellingPoint.setViewMaxWidth(C357840Dtj.LIZIZ(140));
            productSellingPoint.setLogisticsTextViewBold(false);
            productSellingPoint.LIZ(data, promotionInfo, getAnchorV3Param());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMainProductView(Context context) {
        PriceView priceView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setInflowMainCardLocationType(InflowMainCardLocationType.TOP_MAIN_CARD.getType());
        this.l = (ECViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltd);
        if (C0DCA.LJIJ() && (priceView = getPriceView()) != null) {
            priceView.updateBasePriceTextSize(C0D55.LIZ(24.0f));
        }
    }

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.an.v.mainproduct.TopMainProductView", "com_bytedance_android_shopping_feed_cardlist_anchor_view_mainproduct_TopMainProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        PriceView priceView;
        super.onMeasure(i, i2);
        if (getPriceView() == null) {
            return;
        }
        PriceView priceView2 = getPriceView();
        Intrinsics.checkNotNull(priceView2, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.price.PriceView");
        measureChild(priceView2, i, i2);
        ViewGroup.LayoutParams layoutParams = priceView2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int measuredWidth = priceView2.getMeasuredWidth();
        int i4 = 0;
        if (marginLayoutParams != null) {
            i3 = marginLayoutParams.leftMargin;
        } else {
            i3 = 0;
        }
        int i5 = measuredWidth + i3;
        if (marginLayoutParams != null) {
            i4 = marginLayoutParams.rightMargin;
        }
        if (i5 + i4 > this.n && (priceView = getPriceView()) != null) {
            priceView.updatePrice(AFLambdaS359S0000000_7.get$arr$(172));
        }
    }

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView
    public final void LIZ(C0DE8 c0de8, C0DKQ c0dkq, Map<String, String> logExtra) {
        PromotionProductExtraStruct extraInfo;
        List<PromotionLampStruct> lamps;
        RecyclerView.Adapter adapter;
        Promotion promotionLJFF;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        InFlowSellingPointAreaView productSellingPoint = getProductSellingPoint();
        PromotionProductStruct promotionInfo = null;
        if (productSellingPoint != null) {
            int iLIZIZ4 = C357840Dtj.LIZIZ(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)) + C357840Dtj.LIZIZ(16);
            ECDraweeView productPic = getProductPic();
            if (productPic != null) {
                ViewGroup.LayoutParams layoutParams = productPic.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    iLIZIZ = marginLayoutParams.width;
                    iLIZIZ2 = marginLayoutParams.leftMargin;
                    iLIZIZ3 = marginLayoutParams.leftMargin;
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                    iLIZIZ2 = C357840Dtj.LIZIZ(16);
                    iLIZIZ3 = C357840Dtj.LIZIZ(0);
                }
                iLIZIZ4 = iLIZIZ3 + iLIZIZ + iLIZIZ2;
            }
            int screenWidth = (((ScreenUtils.getScreenWidth(productSellingPoint.getContext()) - iLIZIZ4) - C357840Dtj.LIZIZ(12)) - C357840Dtj.LIZIZ(16)) - C357840Dtj.LIZIZ(32);
            this.n = screenWidth;
            productSellingPoint.setViewMaxWidth(screenWidth);
        }
        InFlowCardTitleView productTitle = getProductTitle();
        if (productTitle != null) {
            productTitle.setTitleTextColor(R.color.__res_0x7f060b00);
            productTitle.setTitleTextSize(14.0f);
            productTitle.setAlpha(0.9f);
        }
        super.LIZ(c0de8, c0dkq, logExtra);
        C0DE8 data = getData();
        if (data != null && (promotionLJFF = data.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        }
        InflowFeedBottomBarView buyButton = getBuyButton();
        if (buyButton != null) {
            buyButton.getLayoutParams().width = -1;
            Drawable backGroundDrawable = getBackGroundDrawable();
            if (backGroundDrawable != null) {
                buyButton.setBackGroundDrawable(backGroundDrawable);
            }
            buyButton.setRadius(C357840Dtj.LIZIZ(100));
            buyButton.setBuyButtonTextSize(14.0f);
            buyButton.LIZLLL(C357840Dtj.LIZIZ(311), C357840Dtj.LIZIZ(36), true);
        }
        if (promotionInfo != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (lamps = extraInfo.getLamps()) != null) {
            this.f7112m = lamps;
            if (!(!(!lamps.isEmpty()))) {
                ECViewFlipper eCViewFlipper = this.l;
                if (eCViewFlipper != null) {
                    eCViewFlipper.setVisibility(0);
                }
                ECViewFlipper eCViewFlipper2 = this.l;
                if (eCViewFlipper2 != null) {
                    eCViewFlipper2.setViewFlipperAdapter(new ECViewFlipper.ECViewFlipperAdapter() { // from class: X.0DED
                        @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                        public final int getFlipperItemCount() {
                            List<PromotionLampStruct> list = this.a.f7112m;
                            if (list != null) {
                                return list.size();
                            }
                            return 0;
                        }

                        @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                        public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            return new ECViewFlipper.ECViewFlipperHolder(new TextView(this.a.getContext()));
                        }

                        @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                        public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i) {
                            PromotionLampStruct promotionLampStruct;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            List<PromotionLampStruct> list = this.a.f7112m;
                            if (list != null && (promotionLampStruct = (PromotionLampStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                                View view = holder.itemView;
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                                TextView textView = (TextView) view;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(promotionLampStruct.getUserName());
                                sb.append(' ');
                                sb.append(promotionLampStruct.getLampMessage());
                                textView.setText(StringBuilderCache.release(sb));
                                Context context = textView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(PluginResourcesKt.pluginContext(context, true), R.color.__res_0x7f060b02));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, -1));
                                textView.setGravity(17);
                                textView.setTextSize(1, 12.0f);
                                textView.setSingleLine();
                                textView.setIncludeFontPadding(false);
                            }
                        }
                    });
                }
                ECViewFlipper eCViewFlipper3 = this.l;
                if (eCViewFlipper3 != null) {
                    eCViewFlipper3.scrollToPosition(0);
                }
                ECViewFlipper eCViewFlipper4 = this.l;
                if (eCViewFlipper4 != null) {
                    eCViewFlipper4.setInterval(PageSessionHandleDelay.DEFAULT);
                }
                ECViewFlipper eCViewFlipper5 = this.l;
                if (eCViewFlipper5 != null && (adapter = eCViewFlipper5.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                ECViewFlipper eCViewFlipper6 = this.l;
                if (eCViewFlipper6 != null) {
                    eCViewFlipper6.startFlipping();
                }
            }
        }
    }
}
