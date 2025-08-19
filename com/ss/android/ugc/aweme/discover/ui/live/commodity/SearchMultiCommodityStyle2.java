package com.ss.android.ugc.aweme.discover.ui.live.commodity;

import X.C0YFJ;
import X.C0YFN;
import X.C874810YDk;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtraImage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMultiCommodityStyle2 implements C0YFN {
    public final RecyclerView LIZ;
    public final float LIZIZ;
    public Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> LIZJ;
    public Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> LIZLLL;
    public final C0YFJ LJ;

    @Override // X.C0YFN
    public final View getContainer() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YFJ, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public SearchMultiCommodityStyle2(RecyclerView recyclerView, float f) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        this.LIZIZ = f;
        this.LIZJ = AFLambdaS434S0000000_21.get$arr$(10);
        this.LIZLLL = AFLambdaS482S0000000_21.get$arr$(10);
        ?? r3 = new BaseAdapter<SearchCommodityAwemeExtra>() { // from class: X.0YFJ
            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final int getBasicItemCount() {
                int basicItemCount = super.getBasicItemCount();
                if (basicItemCount > 4) {
                    return 4;
                }
                return basicItemCount;
            }

            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C0YFK.n;
                Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick = this.x.LIZJ;
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d317e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C0YFK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onClick);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0YFK c0yfk;
                C2226908hE c2226908hE;
                String uri;
                List<String> urlList;
                int width;
                int height;
                SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                ViewGroup.LayoutParams layoutParams = null;
                if ((viewHolder instanceof C0YFK) && (c0yfk = (C0YFK) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    SearchCommodityAwemeExtra commodity = (SearchCommodityAwemeExtra) obj;
                    boolean z = true;
                    if (i == getBasicItemCount() - 1) {
                        z = false;
                    }
                    int i2 = (int) this.x.LIZIZ;
                    Lazy lazy = SearchTools.LIZ;
                    int iLIZ = i2 - (SearchDensityTool.LIZ(12) * 2);
                    Intrinsics.checkNotNullParameter(commodity, "commodity");
                    c0yfk.l = commodity;
                    c0yfk.f2564m = i;
                    if (z) {
                        c0yfk.h.setVisibility(0);
                    } else {
                        c0yfk.h.setVisibility(8);
                    }
                    int i3 = (iLIZ - (c0yfk.h.getLayoutParams().width * 3)) / 4;
                    List<SearchCommodityAwemeExtraImage> elasticImages = commodity.getElasticImages();
                    if (elasticImages != null && (searchCommodityAwemeExtraImage = (SearchCommodityAwemeExtraImage) CollectionsKt___CollectionsKt.getOrNull(elasticImages, 0)) != null) {
                        c2226908hE = new C2226908hE(searchCommodityAwemeExtraImage.getUri(), searchCommodityAwemeExtraImage.getUrlList());
                    } else {
                        c2226908hE = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                    lightenImageRequestBuilderLoad.callerId("SearchMultiCommoditySubHolder");
                    lightenImageRequestBuilderLoad.into(c0yfk.i);
                    lightenImageRequestBuilderLoad.display();
                    ViewGroup.LayoutParams layoutParams2 = c0yfk.i.getLayoutParams();
                    layoutParams2.width = i3;
                    layoutParams2.height = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0yfk.i, layoutParams2);
                    if (commodity.getStatusIcon() == null) {
                        c0yfk.j.setVisibility(8);
                    } else {
                        SearchCommodityAwemeExtraImage statusIcon = commodity.getStatusIcon();
                        if (statusIcon != null) {
                            uri = statusIcon.getUri();
                        } else {
                            uri = null;
                        }
                        SearchCommodityAwemeExtraImage statusIcon2 = commodity.getStatusIcon();
                        if (statusIcon2 != null) {
                            urlList = statusIcon2.getUrlList();
                        } else {
                            urlList = null;
                        }
                        C2226908hE c2226908hE2 = new C2226908hE(uri, urlList);
                        c0yfk.j.setVisibility(0);
                        SmartImageView smartImageView = c0yfk.j;
                        ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                        if (layoutParams3 != null) {
                            SearchCommodityAwemeExtraImage statusIcon3 = commodity.getStatusIcon();
                            if (statusIcon3 != null) {
                                width = statusIcon3.getWidth();
                            } else {
                                width = 0;
                            }
                            layoutParams3.width = (int) C938603ev.LIZ(width);
                            SearchCommodityAwemeExtraImage statusIcon4 = commodity.getStatusIcon();
                            if (statusIcon4 != null) {
                                height = statusIcon4.getHeight();
                            } else {
                                height = 0;
                            }
                            layoutParams3.height = (int) C938603ev.LIZ(height);
                            layoutParams = layoutParams3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
                        lightenImageRequestBuilderLoad2.callerId("SearchMultiCommoditySubHolder");
                        lightenImageRequestBuilderLoad2.into(c0yfk.j);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    Integer price = commodity.getPrice();
                    if (price != null) {
                        c0yfk.k.setVisibility(0);
                        c0yfk.k.LIZLLL(14.0f, 14.0f, 14.0f, price.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0yfk.itemView.getContext(), R.color.ConstTextInverse));
                    } else {
                        c0yfk.k.setVisibility(8);
                    }
                }
                Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> function3 = this.x.LIZLLL;
                Integer numValueOf = Integer.valueOf(i);
                Object obj2 = this.mItems.get(i);
                View itemView = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function3.invoke(numValueOf, obj2, itemView);
            }
        };
        this.LJ = r3;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(r3);
    }

    @Override // X.C0YFN
    public final void LIZ(Aweme aweme, List<SearchCommodityAwemeExtra> list, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        setData(list);
        this.LIZJ = onClick;
        this.LIZLLL = onBind;
    }
}
