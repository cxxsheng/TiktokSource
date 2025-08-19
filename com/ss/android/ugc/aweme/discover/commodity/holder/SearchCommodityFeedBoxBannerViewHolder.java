package com.ss.android.ugc.aweme.discover.commodity.holder;

import X.C0YJO;
import X.C0YJS;
import X.C1187770guC;
import X.C882160YcN;
import X.C882170YcO;
import X.C882180YcP;
import X.ViewTreeObserverOnGlobalLayoutListenerC1193030h2g;
import X.ViewTreeObserverOnGlobalLayoutListenerC828340WUr;
import X.ViewTreeObserverOnGlobalLayoutListenerC828350WUs;
import Y.ACListenerS40S0100000_2;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.discover.model.FeedBoxBanner;
import com.ss.android.ugc.aweme.discover.model.FeedBoxBannerSceneInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.UrlStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class SearchCommodityFeedBoxBannerViewHolder extends C0YJO {
    public static final /* synthetic */ int V = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9365J;
    public final Lazy K;
    public final ACListenerS40S0100000_2 L;
    public final ACListenerS40S0100000_2 M;
    public final FilterViewModel N;

    /* renamed from: O, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC828340WUr f9366O;
    public final ViewTreeObserverOnGlobalLayoutListenerC828350WUs P;
    public final ViewTreeObserverOnGlobalLayoutListenerC1193030h2g Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Integer w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public abstract int J2();

    public abstract boolean a3();

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        H2("c6098.d2157");
        M2(new ALambdaS910S0100000_26(this, 38));
    }

    public final LinearLayout N2() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final View O2() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final SmartImageView P2() {
        Object value = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final View R2() {
        Object value = this.I.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final TextView S2() {
        Object value = this.f9365J.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final SmartImageView U2() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final LinearLayout V2() {
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final TextView W2() {
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final SmartImageView Y2() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final TextView Z2() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final JSONObject K2() {
        SearchAggregateCommodity searchAggregateCommodity;
        Map<String, Object> logInfo;
        Object obj;
        Map<String, Object> logInfo2;
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        String string = null;
        if ((searchAggregateCommodity2 != null && (logInfo2 = searchAggregateCommodity2.getLogInfo()) != null && (obj = logInfo2.get("search_result_id")) != null) || ((searchAggregateCommodity = this.p) != null && (logInfo = searchAggregateCommodity.getLogInfo()) != null && (obj = logInfo.get("feed_box_id")) != null)) {
            string = obj.toString();
        }
        return C0YJS.LIZ(null, LJJJIL().LJIIL, null, string, null, null, null, null, null, null, 2037);
    }

    public final <T extends View> T L2(int i) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
    }

    public final void M2(Function1<? super FeedBoxBanner, Unit> function1) {
        FeedBoxBanner feedBanner;
        FeedBoxBannerSceneInfo sceneInfo;
        Integer bannerSceneType;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (feedBanner = searchAggregateCommodity.getFeedBanner()) != null && (sceneInfo = feedBanner.getSceneInfo()) != null && (bannerSceneType = sceneInfo.getBannerSceneType()) != null && bannerSceneType.intValue() == 4) {
            FeedBoxBanner feedBanner2 = searchAggregateCommodity.getFeedBanner();
            Intrinsics.checkNotNull(feedBanner2);
            function1.invoke(feedBanner2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(U2().getViewTreeObserver(), this.f9366O);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(R2().getViewTreeObserver(), this.Q);
        if (a3() && J2() == 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(N2().getViewTreeObserver(), this.P);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(U2().getViewTreeObserver(), this.f9366O);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(R2().getViewTreeObserver(), this.Q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(N2().getViewTreeObserver(), this.P);
    }

    public final RenderItem T2(FeedBoxBanner feedBoxBanner) {
        FeedBoxBannerSceneInfo sceneInfo;
        SelectItemStatus switchSortParams;
        String dataId;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        if (feedBoxBanner != null && (sceneInfo = feedBoxBanner.getSceneInfo()) != null && (switchSortParams = sceneInfo.getSwitchSortParams()) != null && (dataId = switchSortParams.getDataId()) != null && (selectInfo = this.N.a) != null && (renderInfo = selectInfo.getRenderInfo()) != null) {
            Iterator<T> it = renderInfo.iterator();
            while (it.hasNext()) {
                List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                if (renderItemList != null) {
                    for (RenderItem renderItem : renderItemList) {
                        if (Intrinsics.areEqual(renderItem.getDataId(), dataId)) {
                            return renderItem;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent<?> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.x2(r7)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r6.p
            r5 = 0
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.discover.model.FeedBoxBanner r2 = r0.getFeedBanner()
        L11:
            int r1 = r6.J2()
            r0 = 1
            if (r1 != r0) goto L53
            if (r2 == 0) goto L67
            com.ss.android.ugc.aweme.discover.model.ImgContent r0 = r2.getImgContent()
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.getBannerSchema()
        L24:
            java.lang.String r0 = "banner_url"
            r7.LJJI(r0, r1)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r6.p
            java.lang.String r1 = "insert_type"
            if (r0 == 0) goto L51
            java.util.Map r0 = r0.getLogInfo()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.toString()
        L3f:
            r7.LJJI(r1, r0)
            if (r2 == 0) goto L9b
            com.ss.android.ugc.aweme.discover.model.FeedBoxBannerSceneInfo r0 = r2.getSceneInfo()
            if (r0 == 0) goto L9b
            java.lang.String r0 = r0.getSearchForceInsertInfo()
            if (r0 == 0) goto L9b
            goto L6b
        L51:
            r0 = r5
            goto L3f
        L53:
            int r1 = r6.J2()
            r0 = 2
            if (r1 != r0) goto L67
            if (r2 == 0) goto L67
            com.ss.android.ugc.aweme.discover.model.ImgTextContent r0 = r2.getImgTextContent()
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.getBannerSchema()
            goto L24
        L67:
            r1 = r5
            goto L24
        L69:
            r2 = r5
            goto L11
        L6b:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7a
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "product_id"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L7a
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L7a
            goto L8d
        L7a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.com5.hol.sea415"
            java.lang.String r2 = "inme"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L8d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L94
            r5 = r1
        L94:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "banner_product_id"
            r7.LJJI(r0, r5)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder.x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b3(android.view.View r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "buttonType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r3 = r4.p
            if (r3 == 0) goto L38
            com.ss.android.ugc.aweme.discover.model.FeedBoxBanner r0 = r3.getFeedBanner()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.discover.model.FeedBoxBannerSceneInfo r0 = r0.getSceneInfo()
            if (r0 == 0) goto L49
            java.lang.Integer r2 = r0.getBannerSceneType()
            if (r2 == 0) goto L49
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L39
            kotlin.Lazy r0 = r4.U
            java.lang.Object r2 = r0.getValue()
            X.0YNb r2 = (X.C877320YNb) r2
        L2f:
            kotlin.jvm.internal.ALambdaS103S1200000_21 r1 = new kotlin.jvm.internal.ALambdaS103S1200000_21
            r0 = 0
            r1.<init>(r4, r6, r3, r0)
            r2.LIZ(r5, r3, r1)
        L38:
            return
        L39:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L49
            kotlin.Lazy r0 = r4.T
            java.lang.Object r2 = r0.getValue()
            X.0ZJt r2 = (X.C901940ZJt) r2
            goto L2f
        L49:
            kotlin.Lazy r0 = r4.R
            java.lang.Object r2 = r0.getValue()
            X.0YNa r2 = (X.C877310YNa) r2
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder.b3(android.view.View, java.lang.String):void");
    }

    public final void d3(final SmartImageView smartImageView, UrlStruct urlStruct) {
        final int iIntValue;
        Integer width;
        final int iIntValue2 = 0;
        if (urlStruct != null && (width = urlStruct.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
            if (urlStruct != null) {
            }
            smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            if (iIntValue <= 0 && iIntValue2 > 0) {
                if (smartImageView.getLayoutParams().width > 0) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                        layoutParams.height = (smartImageView.getLayoutParams().width * iIntValue2) / iIntValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        return;
                    }
                    return;
                }
                TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = smartImageView;
                        int i = iIntValue2;
                        int i2 = iIntValue;
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                            layoutParams2.height = (imageView.getWidth() * i) / i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                        }
                    }
                });
                return;
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = smartImageView;
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                        layoutParams2.height = imageView.getWidth();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                    }
                }
            });
        }
        Integer height = urlStruct.getHeight();
        if (height != null) {
            iIntValue2 = height.intValue();
        }
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if (iIntValue <= 0) {
        }
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView = smartImageView;
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                    layoutParams2.height = imageView.getWidth();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                }
            }
        });
    }

    public final void e3(final SmartImageView smartImageView, UrlStruct urlStruct) {
        final int iIntValue;
        Integer width;
        final int iIntValue2 = 0;
        if (urlStruct != null && (width = urlStruct.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
            if (urlStruct != null) {
            }
            smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            if (iIntValue <= 0 && iIntValue2 > 0) {
                if (smartImageView.getLayoutParams().height > 0) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                        layoutParams.width = (smartImageView.getLayoutParams().height * iIntValue) / iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        return;
                    }
                    return;
                }
                TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = smartImageView;
                        int i = iIntValue;
                        int i2 = iIntValue2;
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                            layoutParams2.width = (imageView.getHeight() * i) / i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                        }
                    }
                });
                return;
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = smartImageView;
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                        layoutParams2.width = imageView.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                    }
                }
            });
        }
        Integer height = urlStruct.getHeight();
        if (height != null) {
            iIntValue2 = height.intValue();
        }
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if (iIntValue <= 0) {
        }
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.03fJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView = smartImageView;
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.LayoutParams) && layoutParams2 != null) {
                    layoutParams2.width = imageView.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04e8  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r16, int r17) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    @Override // X.C0YJO
    public final void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        super.mobClick(buttonType, str, map);
        M2(new ALambdaS910S0100000_26(this, 37));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0WUr] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0WUs] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0h2g] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    public SearchCommodityFeedBoxBannerViewHolder(View itemView, Fragment fragment, Integer num) {
        int iRoundToInt;
        super(itemView, 0, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = num;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 70));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 69));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 71));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 75));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 76));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 81));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 82));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 80));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 79));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 83));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 78));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 72));
        this.f9365J = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 74));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 73));
        this.L = new ACListenerS40S0100000_2(this, 1843);
        this.M = new ACListenerS40S0100000_2(this, 1842);
        this.N = C1187770guC.LIZIZ(fragment);
        this.f9366O = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WUr
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (!this.a.U2().getViewTreeObserver().isAlive()) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = null;
                if (this.a.a3()) {
                    SmartImageView smartImageViewP2 = this.a.P2();
                    SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder = this.a;
                    ViewGroup.LayoutParams layoutParams2 = smartImageViewP2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        layoutParams = layoutParams2;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(searchCommodityFeedBoxBannerViewHolder.U2().getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        marginLayoutParams.setMarginEnd(0);
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewP2, marginLayoutParams);
                        return;
                    }
                    return;
                }
                SmartImageView smartImageViewP22 = this.a.P2();
                SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder2 = this.a;
                ViewGroup.LayoutParams layoutParams3 = smartImageViewP22.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    layoutParams = layoutParams3;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams2 == null) {
                    return;
                }
                marginLayoutParams2.setMarginStart(0);
                marginLayoutParams2.setMarginEnd(0);
                marginLayoutParams2.topMargin = searchCommodityFeedBoxBannerViewHolder2.U2().getHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewP22, marginLayoutParams2);
            }
        };
        this.P = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WUs
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.U2().getLayoutParams().width == -2 && this.a.N2().getHeight() > this.a.U2().getHeight() && this.a.U2().getWidth() > 0) {
                    SmartImageView smartImageViewU2 = this.a.U2();
                    SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder = this.a;
                    ViewGroup.LayoutParams layoutParams = smartImageViewU2.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                        layoutParams.width = searchCommodityFeedBoxBannerViewHolder.U2().getWidth();
                        layoutParams.height = searchCommodityFeedBoxBannerViewHolder.N2().getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU2, layoutParams);
                    }
                    this.a.U2().setScaleType(ImageView.ScaleType.FIT_XY);
                }
            }
        };
        this.Q = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0h2g
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int width = (this.a.R2().getWidth() - this.a.R2().getPaddingStart()) - this.a.R2().getPaddingEnd();
                Object value = this.a.K.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                int width2 = width - ((View) value).getWidth();
                if (width2 != this.a.S2().getMaxWidth()) {
                    this.a.S2().setMaxWidth(width2);
                }
            }
        };
        c3(this, null, null, 7);
        int iJ2 = J2();
        if (iJ2 != 1) {
            if (iJ2 != 2) {
                ViewExtensionsKt.makeGone(U2());
                ViewExtensionsKt.makeGone(V2());
            } else {
                ViewExtensionsKt.LJIIIIZZ(U2());
                ViewExtensionsKt.LJIIIIZZ(V2());
                if (a3()) {
                    N2().setOrientation(0);
                    SmartImageView smartImageViewU2 = U2();
                    ViewGroup.LayoutParams layoutParams = smartImageViewU2.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                        layoutParams.width = -2;
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU2, layoutParams);
                    }
                    LinearLayout linearLayoutV2 = V2();
                    ViewGroup.LayoutParams layoutParams2 = linearLayoutV2.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) (layoutParams2 instanceof LinearLayout.LayoutParams ? layoutParams2 : null);
                    if (layoutParams3 != null) {
                        layoutParams3.width = 0;
                        layoutParams3.height = -2;
                        layoutParams3.weight = 1.0f;
                        layoutParams3.gravity = 16;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayoutV2, layoutParams3);
                    }
                    V2().setGravity(1);
                    float f = 16;
                    float f2 = 8;
                    V2().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    View viewR2 = R2();
                    ViewGroup.LayoutParams layoutParams4 = viewR2.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) (layoutParams4 instanceof LinearLayout.LayoutParams ? layoutParams4 : null);
                    if (layoutParams5 != null) {
                        layoutParams5.width = -2;
                        layoutParams5.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewR2, layoutParams5);
                    }
                    float f3 = 12;
                    float f4 = 5;
                    R2().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    O2().setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                } else {
                    N2().setOrientation(1);
                    SmartImageView smartImageViewU22 = U2();
                    ViewGroup.LayoutParams layoutParams6 = smartImageViewU22.getLayoutParams();
                    if ((layoutParams6 instanceof ViewGroup.LayoutParams) && layoutParams6 != null) {
                        layoutParams6.width = -1;
                        layoutParams6.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU22, layoutParams6);
                    }
                    LinearLayout linearLayoutV22 = V2();
                    ViewGroup.LayoutParams layoutParams7 = linearLayoutV22.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) (layoutParams7 instanceof LinearLayout.LayoutParams ? layoutParams7 : null);
                    if (layoutParams8 != null) {
                        layoutParams8.width = -1;
                        layoutParams8.height = -2;
                        layoutParams8.weight = 0.0f;
                        layoutParams8.gravity = 8388659;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayoutV22, layoutParams8);
                    }
                    V2().setGravity(8388659);
                    float f5 = 8;
                    V2().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    View viewR22 = R2();
                    ViewGroup.LayoutParams layoutParams9 = viewR22.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) (layoutParams9 instanceof LinearLayout.LayoutParams ? layoutParams9 : 0);
                    if (layoutParams10 != null) {
                        layoutParams10.width = -1;
                        layoutParams10.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewR22, layoutParams10);
                    }
                    float f6 = 12;
                    float f7 = 5;
                    R2().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    O2().setPadding(0, 0, 0, 0);
                }
            }
        } else {
            ViewExtensionsKt.LJIIIIZZ(U2());
            ViewExtensionsKt.makeGone(V2());
            N2().setOrientation(1);
            if (a3()) {
                SmartImageView smartImageViewU23 = U2();
                ViewGroup.LayoutParams layoutParams11 = smartImageViewU23.getLayoutParams();
                if ((layoutParams11 instanceof ViewGroup.LayoutParams) && layoutParams11 != null) {
                    layoutParams11.width = -1;
                    layoutParams11.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU23, layoutParams11);
                }
                SmartImageView smartImageViewU24 = U2();
                ViewGroup.LayoutParams layoutParams12 = U2().getLayoutParams();
                layoutParams12.width = -1;
                layoutParams12.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU24, layoutParams12);
                if (num == null) {
                    int i = C882180YcP.LIZ;
                    if (i != 1) {
                        if (i != 2) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else if (C882170YcO.LIZ > 0) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                O2().setPadding(0, 0, iRoundToInt, 0);
            } else {
                SmartImageView smartImageViewU25 = U2();
                ViewGroup.LayoutParams layoutParams13 = smartImageViewU25.getLayoutParams();
                if ((layoutParams13 instanceof ViewGroup.LayoutParams) && layoutParams13 != null) {
                    layoutParams13.width = -1;
                    layoutParams13.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewU25, layoutParams13);
                }
                O2().setPadding(0, 0, 0, 0);
            }
        }
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 23));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 206));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 77));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(187));
    }

    public static void c3(SearchCommodityFeedBoxBannerViewHolder searchCommodityFeedBoxBannerViewHolder, String str, Function1 function1, int i) {
        float fApplyDimension;
        float fApplyDimension2;
        if ((i & 1) != 0) {
            fApplyDimension = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function1 = AFLambdaS384S0000000_26.get$arr$(17);
        }
        searchCommodityFeedBoxBannerViewHolder.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = fApplyDimension;
        if (searchCommodityFeedBoxBannerViewHolder.w == null) {
            int i2 = C882180YcP.LIZ;
            if (i2 != 1) {
                if (i2 != 2) {
                    fApplyDimension2 = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                } else {
                    fApplyDimension2 = TypedValue.applyDimension(1, 5.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
            } else {
                fApplyDimension2 = TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
        } else if (C882170YcO.LIZ == 1) {
            fApplyDimension2 = TypedValue.applyDimension(1, 5.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension2 = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        floatRef.element = fApplyDimension2;
        searchCommodityFeedBoxBannerViewHolder.O2().setOutlineProvider(new ViewOutlineProvider() { // from class: X.08mu
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (view != null) {
                    Ref.FloatRef floatRef2 = floatRef;
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), floatRef2.element);
                    }
                }
            }
        });
        searchCommodityFeedBoxBannerViewHolder.O2().setClipToOutline(true);
        SmartImageView smartImageViewU2 = searchCommodityFeedBoxBannerViewHolder.U2();
        GenericDraweeHierarchy hierarchy = searchCommodityFeedBoxBannerViewHolder.U2().getHierarchy();
        GenericDraweeHierarchy genericDraweeHierarchy = hierarchy;
        if (searchCommodityFeedBoxBannerViewHolder.J2() == 2 && C882160YcN.LIZ()) {
            if (searchCommodityFeedBoxBannerViewHolder.a3()) {
                float f = floatRef.element;
                genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadii(f, 0.0f, 0.0f, f));
            } else {
                float f2 = floatRef.element;
                genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadii(f2, f2, 0.0f, 0.0f));
            }
        } else {
            genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadius(floatRef.element));
        }
        smartImageViewU2.setHierarchy(hierarchy);
        gradientDrawable.setShape(0);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            FrescoHelper.bindImage(searchCommodityFeedBoxBannerViewHolder.P2(), str);
        } else {
            function1.invoke(gradientDrawable);
            searchCommodityFeedBoxBannerViewHolder.P2().setImageDrawable(gradientDrawable);
        }
    }
}
