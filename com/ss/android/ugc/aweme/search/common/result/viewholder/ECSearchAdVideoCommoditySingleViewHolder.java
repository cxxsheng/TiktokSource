package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C0Y11;
import X.C876800YLb;
import X.InterfaceC872300Y3t;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdVideoCommoditySingleViewHolder extends C876800YLb implements ICommonSearchViewHolder {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f12065O = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> N;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // X.C876800YLb, X.C0YK9
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> L2() {
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        LJJIL();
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
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(372));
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
    public ECSearchAdVideoCommoditySingleViewHolder(View itemView, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Function2 function2) {
        super(128, itemView, fragment, interfaceC872300Y3t, c0y11, a0Var, 16, null, function2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.N = function2;
    }
}
