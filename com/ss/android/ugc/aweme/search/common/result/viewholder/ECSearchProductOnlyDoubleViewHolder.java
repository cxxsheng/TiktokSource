package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C0Y11;
import X.C0YK7;
import X.C0YP7;
import X.C861680XkR;
import X.InterfaceC872300Y3t;
import X.InterfaceC890150YpG;
import X.InterfaceC891790Yru;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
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
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchProductOnlyDoubleViewHolder extends C0YK7 implements InterfaceC891790Yru, InterfaceC890150YpG, ICommonSearchViewHolder {
    public static final /* synthetic */ int p1 = 0;
    public ECSearchMobParam b1;
    public ECSearchParam g1;

    static {
        new C0YP7();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return false;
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

    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.x2(r4)
            android.content.Context r0 = r3.getContext()
            java.lang.String r2 = X.C0YNF.LIZLLL(r0)
            java.lang.String r0 = "search_live_product"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L25
            com.ss.android.ugc.aweme.search.common.ECSearchHelper r1 = com.ss.android.ugc.aweme.search.common.ECSearchHelper.LIZ
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r3.g1
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.common.ECSearchHelper.LJ(r0)
            if (r0 == 0) goto L2f
        L25:
            com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam r0 = r3.b1
            if (r0 == 0) goto L2d
            java.lang.String r2 = r0.LIZJ
            if (r2 != 0) goto L2f
        L2d:
            java.lang.String r2 = ""
        L2f:
            r4.LJJIJIIJI(r2)
            com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam r0 = r3.b1
            r1 = 0
            if (r0 == 0) goto L5b
            java.lang.String r0 = r0.LJIIJJI
        L39:
            r4.LJLZ(r0)
            com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam r0 = r3.b1
            if (r0 == 0) goto L59
            int r0 = r0.LJII
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L46:
            r4.LJJLIIJ(r0)
            boolean r0 = X.C01BD.LIZ()
            if (r0 != 0) goto L58
            com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam r0 = r3.b1
            if (r0 == 0) goto L55
            java.lang.String r1 = r0.LJIIJ
        L55:
            r4.LJLI(r1)
        L58:
            return
        L59:
            r0 = r1
            goto L46
        L5b:
            r0 = r1
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlyDoubleViewHolder.x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent):void");
    }

    @Override // X.C0YK7, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.p = searchAggregateCommodity;
        super.s2(searchAggregateCommodity, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    @Override // X.InterfaceC890150YpG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMobParam(com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam r5, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r6) {
        /*
            r4 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.b1 = r5
            r4.g1 = r6
            android.content.Context r0 = r4.getContext()
            java.lang.String r3 = X.C0YNF.LIZLLL(r0)
            java.lang.String r0 = "search_live_product"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L24
            com.ss.android.ugc.aweme.search.common.ECSearchHelper r0 = com.ss.android.ugc.aweme.search.common.ECSearchHelper.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.common.ECSearchHelper.LJ(r6)
            if (r0 == 0) goto L26
        L24:
            java.lang.String r3 = r5.LIZJ
        L26:
            X.0YI8 r0 = com.ss.android.ugc.aweme.search.mob.ItemMobParam.LJLIL
            r0.getClass()
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r2 = new com.ss.android.ugc.aweme.search.mob.ItemMobParam
            r2.<init>()
            r2.LJIIIZ(r3)
            java.lang.String r0 = r5.LIZLLL
            r2.LJIIZILJ(r0)
            java.lang.String r0 = r5.LJ
            r2.LJIIJ(r0)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r5.LJFF
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LJIILL(r1)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r5.LJFF
            r2.LJIILJJIL(r0)
            int r0 = r5.LJII
            r2.LJIIZILJ = r0
            java.lang.String r0 = r5.LIZ
            r2.LJIJ(r0)
            java.lang.String r0 = r5.LJIILIIL
            r2.LJJJJJ = r0
            java.lang.String r0 = r5.LJIIL
            if (r0 != 0) goto L68
            java.lang.String r0 = ""
        L68:
            r2.LJJJJIZL = r0
            kotlin.jvm.internal.ALambdaS494S0200000_21 r1 = new kotlin.jvm.internal.ALambdaS494S0200000_21
            r0 = 52
            r1.<init>(r4, r5, r0)
            r2.LJIL = r1
            java.lang.String r0 = r5.LJI
            r2.LJJI(r0)
            java.lang.String r0 = r5.LJIIJJI
            r2.LJJLIIIIJ = r0
            r1 = 0
            if (r6 == 0) goto La6
            java.lang.String r0 = r6.getAuthorId()
        L83:
            r2.LJJLIIIJILLIZJL = r0
            if (r6 == 0) goto La4
            java.lang.String r0 = r6.getEnterFromSecond()
        L8b:
            r2.LJJLIIIJJI = r0
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.LJII = r3
            int r0 = r5.LJIJI
            r2.LJJLIIJ = r0
            if (r6 == 0) goto L9e
            java.lang.String r1 = r6.getCommonSearchInfo()
        L9e:
            r2.LJJLL = r1
            r4.LJJII(r2)
            return
        La4:
            r0 = r1
            goto L8b
        La6:
            r0 = r1
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlyDoubleViewHolder.setMobParam(com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchProductOnlyDoubleViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, Fragment fragment, Lifecycle lifecycle, boolean z, String str) {
        super(itemView, function2, interfaceC872300Y3t, a0Var, c0y11, null, lifecycle, fragment, z, true, 16, str, 32);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
