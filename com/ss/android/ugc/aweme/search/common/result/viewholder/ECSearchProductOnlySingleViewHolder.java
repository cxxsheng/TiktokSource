package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C01BD;
import X.C0Y11;
import X.C0YK8;
import X.C0YNF;
import X.C0YP8;
import X.C861680XkR;
import X.InterfaceC872300Y3t;
import X.InterfaceC890150YpG;
import X.InterfaceC891790Yru;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.HashTag;
import com.ss.android.ugc.aweme.discover.model.OrderInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SeedInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchProductOnlySingleViewHolder extends C0YK8 implements InterfaceC891790Yru, InterfaceC890150YpG, ICommonSearchViewHolder {
    public static final /* synthetic */ int L0 = 0;
    public ECSearchMobParam H0;

    static {
        new C0YP8();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        LJJIL();
    }

    @Override // X.C0YJO
    public final String u2() {
        AwemeRawAd awemeRawAd;
        Integer resultType;
        Map<String, Object> logInfo;
        Object obj;
        OrderInfo orderInfo;
        Aweme aweme;
        Aweme aweme2;
        HashTag tagInfo;
        SeedInfo seedInfo;
        Aweme aweme3;
        Aweme aweme4;
        Commodity commodity;
        SearchAggregateCommodity searchAggregateCommodity;
        AwemeRawAd awemeRawAd2;
        AwemeRawAd awemeRawAd3;
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null) {
            awemeRawAd = searchAggregateCommodity2.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd != null && (searchAggregateCommodity = this.p) != null && (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) != null && awemeRawAd2.getAdStyleType() == 29 && C861680XkR.LIZ()) {
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            if (searchAggregateCommodity3 == null || (awemeRawAd3 = searchAggregateCommodity3.getAwemeRawAd()) == null) {
                return null;
            }
            return awemeRawAd3.getCreativeIdStr();
        }
        SearchAggregateCommodity searchAggregateCommodity4 = this.p;
        if (searchAggregateCommodity4 != null && (resultType = searchAggregateCommodity4.getResultType()) != null) {
            if (resultType.intValue() == 1) {
                SearchAggregateCommodity searchAggregateCommodity5 = this.p;
                if (searchAggregateCommodity5 == null || (commodity = searchAggregateCommodity5.getCommodity()) == null) {
                    return null;
                }
                return commodity.getGid();
            }
            if (resultType.intValue() == 2) {
                SearchAggregateCommodity searchAggregateCommodity6 = this.p;
                if (searchAggregateCommodity6 == null || (aweme4 = searchAggregateCommodity6.getAweme()) == null) {
                    return null;
                }
                return aweme4.getAid();
            }
            if (resultType.intValue() == 3) {
                SearchAggregateCommodity searchAggregateCommodity7 = this.p;
                if (searchAggregateCommodity7 == null || (aweme3 = searchAggregateCommodity7.getAweme()) == null) {
                    return null;
                }
                return aweme3.getAid();
            }
            if (resultType.intValue() == 4) {
                SearchAggregateCommodity searchAggregateCommodity8 = this.p;
                if (searchAggregateCommodity8 == null || (seedInfo = searchAggregateCommodity8.getSeedInfo()) == null) {
                    return null;
                }
                return seedInfo.getSeedId();
            }
            if (resultType.intValue() == 5) {
                SearchAggregateCommodity searchAggregateCommodity9 = this.p;
                if (searchAggregateCommodity9 == null || (tagInfo = searchAggregateCommodity9.getTagInfo()) == null) {
                    return null;
                }
                return tagInfo.getHashTagId();
            }
            if (resultType.intValue() == 6) {
                SearchAggregateCommodity searchAggregateCommodity10 = this.p;
                if (searchAggregateCommodity10 == null || (aweme2 = searchAggregateCommodity10.getAweme()) == null) {
                    return null;
                }
                return aweme2.getGroupId();
            }
            if (resultType.intValue() == 41) {
                SearchAggregateCommodity searchAggregateCommodity11 = this.p;
                if (searchAggregateCommodity11 == null || (aweme = searchAggregateCommodity11.getAweme()) == null) {
                    return null;
                }
                return aweme.getAid();
            }
            if (resultType.intValue() == 8) {
                SearchAggregateCommodity searchAggregateCommodity12 = this.p;
                if (searchAggregateCommodity12 == null || (orderInfo = searchAggregateCommodity12.getOrderInfo()) == null) {
                    return null;
                }
                return orderInfo.getId();
            }
            if (resultType.intValue() == 34) {
                SearchAggregateCommodity searchAggregateCommodity13 = this.p;
                if (searchAggregateCommodity13 == null || (logInfo = searchAggregateCommodity13.getLogInfo()) == null || (obj = logInfo.get("search_result_id")) == null) {
                    return null;
                }
                return obj.toString();
            }
            return "";
        }
        return "";
    }

    @Override // X.C0YJO
    public final void x2(BaseSearchResultMobEvent<?> event) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        super.x2(event);
        event.LJJIJIIJI(C0YNF.LIZLLL(getContext()));
        ECSearchMobParam eCSearchMobParam = this.H0;
        String str2 = null;
        if (eCSearchMobParam != null) {
            str = eCSearchMobParam.LJIIJJI;
        } else {
            str = null;
        }
        event.LJLZ(str);
        ECSearchMobParam eCSearchMobParam2 = this.H0;
        if (eCSearchMobParam2 != null) {
            numValueOf = Integer.valueOf(eCSearchMobParam2.LJII);
        } else {
            numValueOf = null;
        }
        event.LJJLIIJ(numValueOf);
        if (!C01BD.LIZ()) {
            ECSearchMobParam eCSearchMobParam3 = this.H0;
            if (eCSearchMobParam3 != null) {
                str2 = eCSearchMobParam3.LJIIJ;
            }
            event.LJLI(str2);
        }
    }

    @Override // X.C0YK8, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.p = searchAggregateCommodity;
        super.s2(searchAggregateCommodity, i);
    }

    @Override // X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        this.H0 = param;
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        String enterFrom = C0YNF.LIZLLL(getContext());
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
        itemMobParam.LJIL = new ALambdaS494S0200000_21(this, param, 53);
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
        String enterFrom2 = C0YNF.LIZLLL(getContext());
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        itemMobParam.LJII = enterFrom2;
        LJJII(itemMobParam);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchProductOnlySingleViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, Fragment fragment, Lifecycle lifecycle, String str) {
        super(itemView, function2, interfaceC872300Y3t, a0Var, c0y11, null, lifecycle, fragment, str, 16, true, 32);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
