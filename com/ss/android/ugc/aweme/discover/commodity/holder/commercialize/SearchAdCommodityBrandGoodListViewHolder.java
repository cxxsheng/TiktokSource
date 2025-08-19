package com.ss.android.ugc.aweme.discover.commodity.holder.commercialize;

import X.C0BNZ;
import X.C0YJO;
import X.C1178790gfi;
import X.C1678580tfp;
import X.C875340YFl;
import X.C875470YFy;
import X.InterfaceC872300Y3t;
import X.InterfaceC872890Y6a;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchAdCommodityBrandGoodListViewHolder extends C0YJO implements InterfaceC872890Y6a {
    public static final /* synthetic */ int E = 0;
    public final Lazy A;
    public final Lazy B;
    public final Function2<SearchCommodityAdGoodsInfo, Integer, Unit> C;
    public final C875340YFl D;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> w;
    public final InterfaceC872300Y3t x;
    public AwemeRawAd y;
    public List<SearchCommodityAdGoodsInfo> z;

    public InterfaceC872300Y3t J2() {
        return this.x;
    }

    public final void K2(int i) {
        String creativeIdStr;
        AwemeRawAd awemeRawAd = this.y;
        if (awemeRawAd != null && awemeRawAd.getAdStyleType() == 15) {
            HashMap map = new HashMap();
            map.put("index", Integer.valueOf(i));
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd2 = this.y;
            String logExtra = null;
            if (awemeRawAd2 != null) {
                creativeIdStr = awemeRawAd2.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAd3 = this.y;
            if (awemeRawAd3 != null) {
                logExtra = awemeRawAd3.getLogExtra();
            }
            iFeedRawAdLogServiceLJLLI.LJIILLIIL(context, creativeIdStr, logExtra, map, this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        AwemeRawAd awemeRawAd;
        String creativeIdStr;
        String logExtra;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        List<SearchCommodityAdGoodsInfo> list = this.z;
        if (list != null && !list.isEmpty() && (awemeRawAd = this.y) != null && awemeRawAd.getAdStyleType() == 15) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd2 = this.y;
            String microAppUrl = null;
            if (awemeRawAd2 != null) {
                creativeIdStr = awemeRawAd2.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAd3 = this.y;
            if (awemeRawAd3 != null) {
                logExtra = awemeRawAd3.getLogExtra();
            } else {
                logExtra = null;
            }
            iFeedRawAdLogServiceLJLLI.LJJJJL(context, creativeIdStr, "product_detail", logExtra);
            AwemeRawAd awemeRawAd4 = this.y;
            if (awemeRawAd4 != null) {
                microAppUrl = awemeRawAd4.getMicroAppUrl();
            }
            C1678580tfp.LIZLLL(microAppUrl, "show", C1178790gfi.LIZ(J2().getContext()));
        }
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        this.z = searchAggregateCommodity.getAdGoodsList();
        this.y = searchAggregateCommodity.getAwemeRawAd();
        List<SearchCommodityAdGoodsInfo> list = this.z;
        if (list != null && !list.isEmpty()) {
            this.itemView.setVisibility(0);
            setData(this.z);
            Object value = this.A.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((RecyclerView) value).setAdapter(this.D);
            return;
        }
        this.itemView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0YFl] */
    public SearchAdCommodityBrandGoodListViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, InterfaceC872300Y3t provider) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.w = function2;
        this.x = provider;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 207));
        this.A = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 208));
        this.B = lazy2;
        this.C = new ALambdaS958S0100000_21(this, 6);
        this.D = new BaseAdapter<SearchCommodityAdGoodsInfo>() { // from class: X.0YFl
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C875290YFg c875290YFg;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                boolean z = viewHolder instanceof C875290YFg;
                if (z) {
                    C875290YFg c875290YFg2 = (C875290YFg) viewHolder;
                    if (c875290YFg2 != null) {
                        c875290YFg2.t2(getItemCount());
                    }
                    if (z && (c875290YFg = (C875290YFg) viewHolder) != null) {
                        Object obj = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        c875290YFg.s2((SearchCommodityAdGoodsInfo) obj, i);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C875290YFg.q;
                return C875300YFh.LIZ(parent, this.x.C, 0, AFLambdaS379S0000000_21.get$arr$(18), AFLambdaS379S0000000_21.get$arr$(19));
            }
        };
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new LinearLayoutManager(((View) value2).getContext(), 0, false));
        Object value3 = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS58S0100000_21(this, 19));
    }
}
