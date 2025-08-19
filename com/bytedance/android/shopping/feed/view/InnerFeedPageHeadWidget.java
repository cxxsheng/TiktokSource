package com.bytedance.android.shopping.feed.view;

import X.C0DCA;
import X.C0XNL;
import X.C321390Cc2;
import X.C333640Cvn;
import X.C337520D4x;
import Y.AUListenerS194S0100000_7;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.IInflowFeedCouponUrgeView;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.feed.repository.dto.PromotionSearchSuggestWord;
import com.bytedance.android.shopping.feed.repository.dto.SearchSuggestWord;
import com.bytedance.android.shopping.feed.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class InnerFeedPageHeadWidget extends FrameLayout {
    public static final /* synthetic */ int u = 0;
    public final View a;
    public final View b;
    public final View c;
    public final View d;
    public final ECLottieAnimationView e;
    public final View f;
    public final TextView g;
    public final View h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7118m;
    public SearchSuggestWordResponse n;
    public ProductFeedViewModel o;
    public final FrameLayout p;
    public final ViewGroup q;
    public IInflowFeedCouponUrgeView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final View f7119t;

    public final void LIZIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.25f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 8));
        valueAnimatorOfFloat.setDuration(100L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.25f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS194S0100000_7(this, 9));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void LIZLLL() {
        AnchorV3Param anchorV3ParamAl1;
        Observable<SearchSuggestWordResponse> observableSubscribeOn;
        Observable<SearchSuggestWordResponse> observableObserveOn;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        Integer headerSearchDisplay;
        PageStyle pageStyle2;
        Integer headerCouponDisplay;
        Integer headerMallDisplay;
        View view = this.a;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        View view3 = this.f;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        ProductFeedViewModel productFeedViewModel = this.o;
        String productId = null;
        if (productFeedViewModel != null) {
            InnerFlowPageStyleDTO innerFlowPageStyleDTO2 = productFeedViewModel.z;
            if (innerFlowPageStyleDTO2 != null) {
                pageStyle2 = innerFlowPageStyleDTO2.getPageStyle();
            } else {
                pageStyle2 = null;
            }
            LJFF(pageStyle2, productFeedViewModel);
            if (pageStyle2 != null && (headerMallDisplay = pageStyle2.getHeaderMallDisplay()) != null && headerMallDisplay.intValue() == 1) {
                View view4 = this.d;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            } else {
                View view5 = this.d;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
            }
            if (pageStyle2 != null && (headerCouponDisplay = pageStyle2.getHeaderCouponDisplay()) != null && headerCouponDisplay.intValue() == 1 && C0DCA.LJIJI()) {
                this.b.setVisibility(0);
            } else {
                this.b.setVisibility(8);
            }
        }
        ProductFeedViewModel productFeedViewModel2 = this.o;
        if (productFeedViewModel2 != null && (innerFlowPageStyleDTO = productFeedViewModel2.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (headerSearchDisplay = pageStyle.getHeaderSearchDisplay()) != null && headerSearchDisplay.intValue() == 1) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
        ProductFeedViewModel productFeedViewModel3 = this.o;
        if (productFeedViewModel3 != null) {
            anchorV3ParamAl1 = productFeedViewModel3.al1();
        } else {
            anchorV3ParamAl1 = null;
        }
        AnchorV3Api.LIZ.getClass();
        AnchorV3Api anchorV3Api = AnchorV3Api.Companion.LIZIZ;
        if (anchorV3Api != null) {
            if (anchorV3ParamAl1 != null) {
                productId = anchorV3ParamAl1.getProductId();
            }
            Observable<SearchSuggestWordResponse> searchSuggestWords = anchorV3Api.getSearchSuggestWords("30070", "video_product_inner", "video_product_inner", "video_product_inner", productId);
            if (searchSuggestWords != null && (observableSubscribeOn = searchSuggestWords.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new Observer<SearchSuggestWordResponse>() { // from class: X.0DFU
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        Intrinsics.checkNotNullParameter(disposable, "disposable");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(SearchSuggestWordResponse searchSuggestWordResponse) {
                        SearchSuggestWord searchSuggestWord;
                        PromotionSearchSuggestWord promotionSearchSuggestWord;
                        List<SearchSuggestWord> words;
                        SearchSuggestWordResponse searchSuggestWordResponse2 = searchSuggestWordResponse;
                        Intrinsics.checkNotNullParameter(searchSuggestWordResponse2, "searchSuggestWordResponse");
                        this.a.n = searchSuggestWordResponse2;
                        List<PromotionSearchSuggestWord> data = searchSuggestWordResponse2.getData();
                        if (data != null && (promotionSearchSuggestWord = (PromotionSearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null && (words = promotionSearchSuggestWord.getWords()) != null) {
                            searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) words);
                        } else {
                            searchSuggestWord = null;
                        }
                        InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.a;
                        if (searchSuggestWord != null) {
                            searchSuggestWord.getWord();
                        }
                        innerFeedPageHeadWidget.getClass();
                    }
                });
            }
        }
    }

    public final void LJ() {
        ProductFeedViewModel productFeedViewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        Integer headerCartDisplay;
        PageStyle pageStyle2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2;
        PageStyle pageStyle3;
        Integer headerCouponDisplay;
        ProductFeedViewModel productFeedViewModel2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO3;
        PageStyle pageStyle4;
        Integer headerSearchDisplay;
        if (C0DCA.LJIIIIZZ() != 0) {
            View view = this.f7119t;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0DFM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        View view2 = this.a.f7119t;
                        if (view2 != null) {
                            layoutParams = view2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = C357840Dtj.LIZIZ(70);
                            }
                        } else {
                            layoutParams = null;
                        }
                        View view3 = this.a.f7119t;
                        if (view3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                        }
                    }
                });
            }
            if (C0DCA.LJJ() && (productFeedViewModel2 = this.o) != null && (innerFlowPageStyleDTO3 = productFeedViewModel2.z) != null && (pageStyle4 = innerFlowPageStyleDTO3.getPageStyle()) != null && (headerSearchDisplay = pageStyle4.getHeaderSearchDisplay()) != null && headerSearchDisplay.intValue() == 1) {
                View view2 = this.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            } else {
                View view3 = this.a;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            ProductFeedViewModel productFeedViewModel3 = this.o;
            if (productFeedViewModel3 != null && (innerFlowPageStyleDTO2 = productFeedViewModel3.z) != null && (pageStyle3 = innerFlowPageStyleDTO2.getPageStyle()) != null && (headerCouponDisplay = pageStyle3.getHeaderCouponDisplay()) != null && headerCouponDisplay.intValue() == 1 && C0DCA.LJIJI()) {
                this.b.setVisibility(0);
            } else {
                this.b.setVisibility(8);
            }
            View view4 = this.d;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            FrameLayout frameLayout = this.p;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            View view5 = this.f;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            ProductFeedViewModel productFeedViewModel4 = this.o;
            if (productFeedViewModel4 != null) {
                InnerFlowPageStyleDTO innerFlowPageStyleDTO4 = productFeedViewModel4.z;
                if (innerFlowPageStyleDTO4 != null) {
                    pageStyle2 = innerFlowPageStyleDTO4.getPageStyle();
                } else {
                    pageStyle2 = null;
                }
                LJFF(pageStyle2, productFeedViewModel4);
            }
            View view6 = this.f;
            if (view6 != null && view6.getVisibility() == 0 && (productFeedViewModel = this.o) != null && (innerFlowPageStyleDTO = productFeedViewModel.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (headerCartDisplay = pageStyle.getHeaderCartDisplay()) != null && headerCartDisplay.intValue() == 1 && !this.j) {
                this.j = true;
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c0472.d8100", Boolean.FALSE);
                btmItemBuilder.withView(this.f);
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                Context context = getContext();
                if (context != null) {
                    FeedProductEventTracker.LJJJJ(FeedProductEventTracker.LIZ, context, strCreateBtmId, "half_screen", 2);
                    return;
                }
                return;
            }
            return;
        }
        setAlpha(0.0f);
    }

    public final void LJI(boolean z) {
        int i;
        if (z) {
            this.h.setVisibility(0);
            if (C337520D4x.LJ(C337520D4x.LIZ())) {
                i = R.drawable.__res_0x7f081225;
            } else {
                i = R.drawable.__res_0x7f081226;
            }
            this.h.setBackgroundResource(i);
            return;
        }
        this.h.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InnerFeedPageHeadWidget", "com_bytedance_android_shopping_feed_view_InnerFeedPageHeadWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(final FeedAddShopCartSuccessEvent event) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCount() <= 0) {
            TextView textView = this.g;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (event.isDelayChange()) {
            TextView textView3 = this.g;
            if (textView3 != null) {
                TimonTransmit.android_view_View_postDelayed(textView3, new Runnable() { // from class: X.0DF9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strValueOf2;
                        if (C0DCA.LIZLLL() != 0) {
                            try {
                                this.a.LIZIZ();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InnerFeedPageHeadWidget$refreshCartCount$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                            }
                        }
                        TextView textView4 = this.a.g;
                        if (textView4 != null) {
                            int count = event.getCount();
                            if (count > 99) {
                                strValueOf2 = "99+";
                            } else {
                                strValueOf2 = String.valueOf(count);
                            }
                            textView4.setText(strValueOf2);
                        }
                    }
                }, 1200L);
                return;
            }
            return;
        }
        TextView textView4 = this.g;
        if (textView4 == null) {
            return;
        }
        int count = event.getCount();
        if (count > 99) {
            strValueOf = "99+";
        } else {
            strValueOf = String.valueOf(count);
        }
        textView4.setText(strValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle r6, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r7) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L7a
            java.lang.Integer r0 = r6.getHeaderCartDisplay()
            if (r0 == 0) goto L7a
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L7a
        L10:
            r3 = 8
            if (r1 == 0) goto L72
            java.lang.Integer r0 = r6.getHeaderSearchDisplay()
            if (r0 == 0) goto L39
            int r0 = r0.intValue()
            r1 = 3
            if (r0 != r1) goto L39
            java.lang.Integer r0 = r6.getHeaderSearchDisplay()
            if (r0 == 0) goto L72
            int r0 = r0.intValue()
            if (r0 != r1) goto L72
            java.lang.Integer r0 = r6.getHeaderMallDisplay()
            if (r0 == 0) goto L72
            int r0 = r0.intValue()
            if (r0 != 0) goto L72
        L39:
            android.view.View r0 = r5.f
            if (r0 == 0) goto L40
            r0.setVisibility(r4)
        L40:
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r7.j
            if (r0 == 0) goto L6a
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct r0 = r0.getExtraInfo()
            if (r0 == 0) goto L6a
            int r2 = r0.getCartNum()
            if (r2 <= 0) goto L6a
            android.widget.TextView r0 = r5.g
            if (r0 == 0) goto L57
            r0.setVisibility(r4)
        L57:
            android.widget.TextView r1 = r5.g
            if (r1 == 0) goto L64
            r0 = 99
            if (r2 <= r0) goto L65
            java.lang.String r0 = "99+"
        L61:
            r1.setText(r0)
        L64:
            return
        L65:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            goto L61
        L6a:
            android.widget.TextView r0 = r5.g
            if (r0 == 0) goto L64
            r0.setVisibility(r3)
            return
        L72:
            android.view.View r0 = r5.f
            if (r0 == 0) goto L64
            r0.setVisibility(r3)
            return
        L7a:
            r1 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget.LJFF(com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerFeedPageHeadWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e20, this, true);
        this.f7119t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k46);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utc);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ECLottieAnimationView eCLottieAnimationView = (ECLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us__res_0x7f0a888a);
        eCLottieAnimationView.setImageAssetsFolder("images");
        if (C0DCA.LIZLLL() != 0) {
            eCLottieAnimationView.setAnimation("shoppingcar_2.json");
        } else {
            eCLottieAnimationView.setAnimation("ec_commerce_feed_cart_motion.json");
        }
        this.e = eCLottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us__res_0x7f0a888b);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us_);
        C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, "bind_product_flow_card", new ALambdaS891S0100000_7(this, 358));
        if (C0DCA.LJIJI()) {
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, "bind_product_flow_card", new ALambdaS891S0100000_7(this, 359));
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uta);
        this.p = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_g_res_0x7f0a269d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
            if (frameLayout != null) {
                frameLayout.setContentDescription(C333640Cvn.LIZJ(R.string.__res_0x7f112707));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(C333640Cvn.LIZJ(R.string.__res_0x7f112709));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setContentDescription(C333640Cvn.LIZJ(R.string.__res_0x7f112708));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setContentDescription(C333640Cvn.LIZJ(R.string.__res_0x7f112706));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r9, Y.ACListenerS44S0100000_7 r10) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget.LIZ(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel, Y.ACListenerS44S0100000_7):void");
    }
}
