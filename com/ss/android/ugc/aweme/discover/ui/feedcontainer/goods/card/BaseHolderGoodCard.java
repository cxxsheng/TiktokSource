package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.C0Y5X;
import X.C0YET;
import X.C0YEU;
import X.C0YLH;
import X.C0YM7;
import X.C1178580gfN;
import X.C1178790gfi;
import X.C1972707hK;
import X.C877210YMq;
import X.C879820YWr;
import X.InterfaceC1168100gOT;
import X.InterfaceC869950Xxm;
import X.InterfaceC877010YLw;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class BaseHolderGoodCard<DATA> extends C0YLH<DATA> {
    public final RecyclerView.ViewHolder i;

    public abstract RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ();

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        View itemView = this.i.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onAttachedToWindow() {
        InterfaceC877010YLw interfaceC877010YLw;
        super.onAttachedToWindow();
        Object obj = this.i;
        if ((obj instanceof InterfaceC877010YLw) && (interfaceC877010YLw = (InterfaceC877010YLw) obj) != null) {
            interfaceC877010YLw.LJJIL();
        }
    }

    private final int LJJLIIJ(int i) {
        Integer resultType;
        List<FeedStructModel> flatList = getModel().getFeedModel().getFlatList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(flatList, 10));
        Iterator<T> it = flatList.iterator();
        while (it.hasNext()) {
            arrayList.add(ExtensionKt.LIZ((FeedStructModel) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it2.next();
            if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 11) {
                if (i2 != -1 && i >= i2) {
                    return i - 2;
                }
                return i;
            }
            i2++;
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHolderGoodCard(ViewGroup parent, CachalotContext context) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LJJLIIIJLLLLLLLZ();
    }

    private final ItemMobParam LJJLIL(SearchAggregateCommodity searchAggregateCommodity, int i) {
        int iLJJIJIIJIL;
        String str;
        String str2;
        String str3;
        String str4;
        InterfaceC1168100gOT interfaceC1168100gOTLJIJI;
        String str5;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (!C1178790gfi.LIZ(getContext().LIZJ) && !C1178790gfi.LIZLLL(getContext().LIZJ)) {
            ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
            if (iSearchBusinessService != null) {
                iLJJIJIIJIL = iSearchBusinessService.LJJJJZ();
            } else {
                iLJJIJIIJIL = -1;
            }
        } else if (iSearchCommonMobParamProviderLIZ != null) {
            iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        String str6 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLJJIJIIJIL).LIZ;
            str = iSearchCommonMobParamProviderLIZ.LJII(iLJJIJIIJIL).LIZIZ;
        }
        LogPbBean logPbBean = searchAggregateCommodity.getLogPbBean();
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        String imprId = logPbBean.getImprId();
        if (imprId == null) {
            imprId = "";
        }
        String strLJFF = C1972707hK.LIZ.LJFF(imprId);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(7);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(7);
        String strLIZ3 = null;
        try {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (interfaceC1168100gOTLJIJI = iSearchBusinessServiceLIZIZ.LJIJI(getContext().LIZJ)) != null) {
                Object objLJFF = getContext().LJFF("labelName");
                if (!(objLJFF instanceof String) || (str5 = (String) objLJFF) == null) {
                    str5 = "";
                }
                strLIZ3 = interfaceC1168100gOTLJIJI.LIZ(str5);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.goo.car.bas156", "neitmpar", "java/lang/Exception", ProfileManager.VERSION);
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIILJJIL = imprId;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str);
        itemMobParam.LIZIZ = 7;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        itemMobParam.LJJJJL = searchAggregateCommodity.getRawPic();
        itemMobParam.LJJJJLI = searchAggregateCommodity.getSearchCoord();
        itemMobParam.LJJJJLL = searchAggregateCommodity.getGroupId();
        itemMobParam.LJJJJZ = searchAggregateCommodity.getKeyId();
        Object objLJFF2 = getContext().LJFF("ChangeOriginFormat");
        if (!(objLJFF2 instanceof String) || (str3 = (String) objLJFF2) == null) {
            str3 = "";
        }
        itemMobParam.LJJJJIZL = str3;
        Object objLJFF3 = getContext().LJFF("ChangeFormat");
        if ((objLJFF3 instanceof String) && (str4 = (String) objLJFF3) != null) {
            str6 = str4;
        }
        itemMobParam.LJJJJJ = str6;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(141));
        itemMobParam.LJJL = strLIZ3;
        return itemMobParam;
    }

    @Override // X.C0YLH
    public void LJJLIIIJJIZ(int i, SearchAggregateCommodity data, JSONObject jSONObject) {
        Long lValueOf;
        Boolean bool;
        SearchResultParam searchResultParam;
        SearchUser searchUser;
        User author;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseGoodsCard onBindData: roomId=");
        Aweme aweme = data.getAweme();
        Aweme liveInfo = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            lValueOf = Long.valueOf(author.roomId);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" liveInfo=");
        List<SearchUser> users = data.getUsers();
        if (users != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.firstOrNull((List) users)) != null) {
            liveInfo = searchUser.getLiveInfo();
        }
        sb.append(liveInfo);
        sb.append(' ');
        sb.append(this);
        StringBuilderCache.release(sb);
        RecyclerView.ViewHolder viewHolder = this.i;
        if (viewHolder instanceof AbsSearchViewHolder) {
            ((AbsSearchViewHolder) viewHolder).a = getHost();
        }
        Object obj = this.i;
        if (obj instanceof InterfaceC877010YLw) {
            if (obj instanceof InterfaceC869950Xxm) {
                ((InterfaceC869950Xxm) this.i).LJJII(LJJLIL(data, LJJLIIJ(i)));
            }
            InterfaceC877010YLw interfaceC877010YLw = (InterfaceC877010YLw) this.i;
            ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
            if (iSearchBusinessService == null || (searchResultParam = iSearchBusinessService.LJIL(getContext().LIZJ)) == null) {
                searchResultParam = new SearchResultParam();
            }
            interfaceC877010YLw.LLIILII(searchResultParam);
            ((InterfaceC877010YLw) this.i).LJLZ("ec_result", LJJLIIJ(i), data);
            return;
        }
        if (obj instanceof C879820YWr) {
            ((AbsSearchViewHolder) obj).LJJII(LJJLIL(data, LJJLIIJ(i)));
            Object objLJFF = getContext().LJFF("ShowFooter");
            if ((objLJFF instanceof Boolean) && (bool = (Boolean) objLJFF) != null) {
                bool.booleanValue();
            }
            ((C879820YWr) this.i).s2(data);
            return;
        }
        if (obj instanceof C0YM7) {
            ((C0YM7) obj).LJJII(LJJLIL(data, LJJLIIJ(i)));
            ((C0YM7) this.i).j(data.getAweme());
            return;
        }
        Lazy lazy = SearchCommonTools.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("The card type(");
        sb2.append(this);
        sb2.append(") hasn't been registered in BaseHolderGoodCard!");
        SearchCommonTools.LIZ(StringBuilderCache.release(sb2));
    }
}
