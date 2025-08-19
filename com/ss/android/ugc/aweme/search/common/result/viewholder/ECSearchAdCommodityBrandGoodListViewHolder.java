package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.InterfaceC872300Y3t;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdCommodityBrandGoodListViewHolder extends SearchAdCommodityBrandGoodListViewHolder implements ICommonSearchViewHolder {
    public static final /* synthetic */ int H = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> F;
    public final InterfaceC872300Y3t G;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder
    public final InterfaceC872300Y3t J2() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        H2(null);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJIIIZ(param.LIZJ);
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LJJJJJ = param.LJIILIIL;
        String str = param.LJIIL;
        if (str == null) {
            str = "";
        }
        itemMobParam.LJJJJIZL = str;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(367));
        itemMobParam.LJJI(param.LJI);
        itemMobParam.LJJLIIIIJ = param.LJIIJJI;
        String enterFromSecond = null;
        if (eCSearchParam != null) {
            authorId = eCSearchParam.getAuthorId();
        } else {
            authorId = null;
        }
        itemMobParam.LJJLIIIJILLIZJL = authorId;
        if (eCSearchParam != null) {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        }
        itemMobParam.LJJLIIIJJI = enterFromSecond;
        itemMobParam.LJIIIZ(param.LIZJ);
        LJJII(itemMobParam);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECSearchAdCommodityBrandGoodListViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, InterfaceC872300Y3t provider) {
        super(itemView, function2, provider);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.F = function2;
        this.G = provider;
    }
}
