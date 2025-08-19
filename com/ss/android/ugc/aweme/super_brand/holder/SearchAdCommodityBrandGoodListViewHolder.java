package com.ss.android.ugc.aweme.super_brand.holder;

import X.C05P1;
import X.C0Y6Z;
import X.C1678580tfp;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdCommodityBrandGoodListViewHolder extends C0Y6Z {
    public static final /* synthetic */ int k = 0;
    public final boolean d;
    public AwemeRawAd e;
    public List<SearchCommodityAdGoodsInfo> f;
    public final Lazy g;
    public final Lazy h;
    public final Function2<SearchCommodityAdGoodsInfo, Integer, Unit> i;
    public final C05P1 j;

    @Override // X.C0Y6Z, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        iLocalTestService.stopAutoSnapShotMonitor(itemView);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        boolean z;
        String creativeIdStr;
        AwemeRawAd awemeRawAd;
        String creativeIdStr2;
        String logExtra;
        String microAppUrl;
        Intrinsics.checkNotNullParameter(v, "v");
        List<SearchCommodityAdGoodsInfo> list = this.f;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String logExtra2 = null;
        if (!z && (awemeRawAd = this.e) != null && awemeRawAd.getAdStyleType() == 15) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd2 = this.e;
            if (awemeRawAd2 != null) {
                creativeIdStr2 = awemeRawAd2.getCreativeIdStr();
            } else {
                creativeIdStr2 = null;
            }
            AwemeRawAd awemeRawAd3 = this.e;
            if (awemeRawAd3 != null) {
                logExtra = awemeRawAd3.getLogExtra();
            } else {
                logExtra = null;
            }
            iFeedRawAdLogServiceLJLLI.LJJJJL(context, creativeIdStr2, "product_detail", logExtra);
            AwemeRawAd awemeRawAd4 = this.e;
            if (awemeRawAd4 != null) {
                microAppUrl = awemeRawAd4.getMicroAppUrl();
            } else {
                microAppUrl = null;
            }
            C1678580tfp.LIZLLL(microAppUrl, "show", this.d);
        }
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        AwemeRawAd awemeRawAd5 = this.e;
        if (awemeRawAd5 == null || (creativeIdStr = awemeRawAd5.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        AwemeRawAd awemeRawAd6 = this.e;
        if (awemeRawAd6 != null) {
            logExtra2 = awemeRawAd6.getLogExtra();
        }
        iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra2, "result_ad", "", "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.05P1] */
    public SearchAdCommodityBrandGoodListViewHolder(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1031));
        this.g = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1032));
        this.h = lazy2;
        this.i = new ALambdaS958S0100000_21(this, 52);
        this.j = new BaseAdapter<SearchCommodityAdGoodsInfo>() { // from class: X.05P1
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C05P0.f;
                Function2<SearchCommodityAdGoodsInfo, Integer, Unit> onClick = this.x.i;
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0601, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C05P0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onClick);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C05P0 c05p0;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                boolean z2 = viewHolder instanceof C05P0;
                if (z2) {
                    C05P0 c05p02 = (C05P0) viewHolder;
                    if (c05p02 != null) {
                        int itemCount = getItemCount();
                        int i2 = C05P0.f;
                        int iDip2Px = (int) UIUtils.dip2Px(c05p02.itemView.getContext(), 100.0f);
                        if (itemCount == 3) {
                            iDip2Px = (int) (((UIUtils.getScreenWidth(c05p02.itemView.getContext()) - (UIUtils.dip2Px(c05p02.itemView.getContext(), 16.0f) * 2)) - (UIUtils.dip2Px(c05p02.itemView.getContext(), 8.0f) * 4)) / 3);
                        }
                        c05p02.itemView.getLayoutParams().width = iDip2Px;
                        c05p02.a.getLayoutParams().width = iDip2Px;
                        c05p02.a.getLayoutParams().height = iDip2Px;
                    }
                    if (z2 && (c05p0 = (C05P0) viewHolder) != null) {
                        Object obj = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        SearchCommodityAdGoodsInfo commodity = (SearchCommodityAdGoodsInfo) obj;
                        Intrinsics.checkNotNullParameter(commodity, "commodity");
                        c05p0.d = commodity;
                        c05p0.e = i;
                        c05p0.c.setText(commodity.getTitle());
                        if (commodity.getCoverUrl() != null) {
                            ArrayList arrayList = new ArrayList();
                            String coverUrl = commodity.getCoverUrl();
                            Intrinsics.checkNotNull(coverUrl);
                            arrayList.add(coverUrl);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(Uri.parse(commodity.getCoverUrl()).toString(), arrayList));
                            lightenImageRequestBuilderLoad.callerId("SearchAdCommodityBrandGoodItemViewHolder");
                            lightenImageRequestBuilderLoad.into(c05p0.a);
                            lightenImageRequestBuilderLoad.display();
                        }
                        Integer price = commodity.getPrice();
                        if (price != null) {
                            c05p0.b.setVisibility(0);
                            c05p0.b.setText(c05p0.itemView.getContext().getString(R.string.__res_0x7f1177da, Float.valueOf(price.floatValue() / 100.0f)));
                        } else {
                            c05p0.b.setVisibility(8);
                        }
                    }
                }
            }
        };
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new LinearLayoutManager(((View) value2).getContext(), 0, false));
        Object value3 = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS58S0100000_21(this, 77));
    }

    @Override // X.C0Y6Z
    public final void h2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.f = searchAggregateCommodity.getAdGoodsList();
        this.e = searchAggregateCommodity.getAwemeRawAd();
        List<SearchCommodityAdGoodsInfo> list = this.f;
        if (list != null && !list.isEmpty()) {
            this.itemView.setVisibility(0);
            setData(this.f);
            Object value = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((RecyclerView) value).setAdapter(this.j);
            return;
        }
        this.itemView.setVisibility(8);
    }
}
