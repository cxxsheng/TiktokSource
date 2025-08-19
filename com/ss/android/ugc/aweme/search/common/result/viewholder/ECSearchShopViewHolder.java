package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C0Y11;
import X.C0YNF;
import X.InterfaceC872300Y3t;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchShopViewHolder extends SearchShopViewHolder implements ICommonSearchViewHolder {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f12070O = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> L;
    public final InterfaceC872300Y3t M;
    public final C0Y11 N;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        onViewAttachedToWindow(itemView);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        onViewDetachedFromWindow(itemView);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(SearchAggregateCommodity p1, RecyclerView.ViewHolder p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.L;
        if (function2 != null) {
            function2.invoke(p1, p2);
        }
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        String enterFrom = C0YNF.LJIIJJI(getContext());
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        itemMobParam.LJII = enterFrom;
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
        itemMobParam.LJIL = new ALambdaS905S0100000_21(param, 173);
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
        String enterFrom2 = C0YNF.LJIIJJI(getContext());
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        itemMobParam.LJII = enterFrom2;
        LJJII(itemMobParam);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder
    public final void J2(SearchAggregateCommodity searchAggregateCommodity, SearchUser searchUser, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(8));
        }
        super.J2(searchAggregateCommodity, searchUser, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECSearchShopViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, a0 a0Var, InterfaceC872300Y3t containerStatusProvider, C0Y11 videoObserver, Integer num, String str) {
        super(itemView, a0Var, containerStatusProvider, videoObserver, true, num, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        Intrinsics.checkNotNullParameter(videoObserver, "videoObserver");
        this.L = function2;
        this.M = containerStatusProvider;
        this.N = videoObserver;
    }
}
