package com.ss.android.ugc.aweme.discover.commodity.holder.anniex;

import X.AbstractC1023460cdB;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC889860Yon;
import X.InterfaceC893600Yup;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegateKt;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ECCommodityDynamicCard extends C893560Yul implements ICommonSearchViewHolder, InterfaceC889860Yon {
    public static final /* synthetic */ int q = 0;
    public final ECViewHolderParam p;

    public boolean LLLLLLZZ(String str) {
        return false;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    public void x2() {
        this.itemView.setTag("need_decoration");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCommodityDynamicCard(DynamicCardContext cardContext, ECViewHolderParam eCViewHolderParam) {
        super(cardContext);
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.p = eCViewHolderParam;
    }

    @Override // X.InterfaceC889860Yon
    public final void LJJJJLI(String str, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        DynamicCardEngine dynamicCardEngine = this.i;
        if (dynamicCardEngine.i.h && dynamicCardEngine.e != null) {
            dynamicCardEngine.sendEvent("appendStreamContent", params);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String enterMethod;
        String authorId;
        String previousPage;
        Intrinsics.checkNotNullParameter(param, "param");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        String str = "";
        if (eCSearchParam == null || (enterMethod = eCSearchParam.getEnterMethod()) == null) {
            enterMethod = "";
        }
        itemMobParam.LJIIIIZZ = enterMethod;
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        param.getTabIndex();
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LIZIZ = param.LJIILJJIL;
        itemMobParam.LJJ(param.getSearchTypeStr());
        itemMobParam.LJIJI(param.getSearchLabel());
        itemMobParam.LJJJJJ = param.LJIILIIL;
        String str2 = param.LJIIL;
        if (str2 == null) {
            str2 = "";
        }
        itemMobParam.LJJJJIZL = str2;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(130));
        List<String> keywordList = param.LJIJJLI;
        Intrinsics.checkNotNullParameter(keywordList, "keywordList");
        itemMobParam.LJI = keywordList;
        itemMobParam.LJJL = param.getEcommerceSubTabName();
        itemMobParam.LJJJZ = param.getEcomSceneId();
        if (eCSearchParam != null && (previousPage = eCSearchParam.getPreviousPage()) != null) {
            str = previousPage;
        }
        itemMobParam.LJIJJ = str;
        itemMobParam.LJLIIL = param.LJIIIIZZ;
        itemMobParam.LJJLIL = param.LJIJJ;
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

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, final int i, SearchAggregateCommodity commodity) {
        SearchCommodityDynamicPatch dynamicPatch;
        String schema;
        String waterfallLayoutSchema;
        String schema2;
        String rawData;
        int awemeIndex;
        List<Aweme> awemeList;
        Boolean notInjectAwemeList;
        int filteredInVideoDetail;
        List<JsonElement> awemeListElement;
        DynamicPatch.IBulletContainerWithData bulletContainerWithData;
        Map linkedHashMap;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB;
        Fragment fragment;
        Context context;
        ISearchCommodityLynxParam commodityLynxParam;
        ISearchCommodityAdapter iSearchCommodityAdapter;
        String waterfallLayoutSchemaSingle;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        x2();
        boolean zLLLLLLZZ = LLLLLLZZ("");
        commodity.setRank(i);
        SearchCommodityDynamicPatch dynamicPatch2 = commodity.getDynamicPatch();
        ISearchCommodityAdapter iSearchCommodityAdapter2 = null;
        if ((dynamicPatch2 == null || dynamicPatch2.getWaterfallLayoutSchemaSingle() == null) && (dynamicPatch = commodity.getDynamicPatch()) != null) {
            SearchCommodityDynamicPatch dynamicPatch3 = commodity.getDynamicPatch();
            if (dynamicPatch3 != null) {
                schema = dynamicPatch3.getSchema();
            } else {
                schema = null;
            }
            dynamicPatch.setWaterfallLayoutSchemaSingle(schema);
        }
        if (zLLLLLLZZ) {
            SearchCommodityDynamicPatch dynamicPatch4 = commodity.getDynamicPatch();
            if (dynamicPatch4 != null) {
                SearchCommodityDynamicPatch dynamicPatch5 = commodity.getDynamicPatch();
                if (dynamicPatch5 != null) {
                    waterfallLayoutSchemaSingle = dynamicPatch5.getWaterfallLayoutSchemaSingle();
                } else {
                    waterfallLayoutSchemaSingle = null;
                }
                dynamicPatch4.setSchema(waterfallLayoutSchemaSingle);
            }
            SearchCommodityDynamicPatch dynamicPatch6 = commodity.getDynamicPatch();
            if (dynamicPatch6 != null) {
                dynamicPatch6.useSingleRawData();
            }
        } else {
            SearchCommodityDynamicPatch dynamicPatch7 = commodity.getDynamicPatch();
            if (dynamicPatch7 != null) {
                SearchCommodityDynamicPatch dynamicPatch8 = commodity.getDynamicPatch();
                if (dynamicPatch8 != null) {
                    waterfallLayoutSchema = dynamicPatch8.getWaterfallLayoutSchema();
                } else {
                    waterfallLayoutSchema = null;
                }
                dynamicPatch7.setSchema(waterfallLayoutSchema);
            }
            SearchCommodityDynamicPatch dynamicPatch9 = commodity.getDynamicPatch();
            if (dynamicPatch9 != null) {
                dynamicPatch9.useWaterfallRawData();
            }
        }
        SearchCommodityDynamicPatch dynamicPatch10 = commodity.getDynamicPatch();
        if (dynamicPatch10 == null || dynamicPatch10.getBulletContainerWithData() == null) {
            BulletContainerWithDataCompat bulletContainerWithDataCompat = new BulletContainerWithDataCompat();
            SearchCommodityDynamicPatch dynamicPatch11 = commodity.getDynamicPatch();
            if (dynamicPatch11 != null) {
                dynamicPatch11.setBulletContainerWithData(bulletContainerWithDataCompat);
            }
        }
        DynamicCardData dynamicCardData = new DynamicCardData();
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        SearchCommodityDynamicPatch dynamicPatch12 = commodity.getDynamicPatch();
        if (dynamicPatch12 != null) {
            schema2 = dynamicPatch12.getSchema();
        } else {
            schema2 = null;
        }
        searchDynamicPatch.setSchema(schema2);
        SearchCommodityDynamicPatch dynamicPatch13 = commodity.getDynamicPatch();
        if (dynamicPatch13 != null) {
            rawData = dynamicPatch13.getRawData();
        } else {
            rawData = null;
        }
        searchDynamicPatch.setRawData(rawData);
        SearchCommodityDynamicPatch dynamicPatch14 = commodity.getDynamicPatch();
        if (dynamicPatch14 != null) {
            awemeIndex = dynamicPatch14.getAwemeIndex();
        } else {
            awemeIndex = 0;
        }
        searchDynamicPatch.setAwemeIndex(awemeIndex);
        SearchCommodityDynamicPatch dynamicPatch15 = commodity.getDynamicPatch();
        if (dynamicPatch15 != null) {
            awemeList = dynamicPatch15.getAwemeList();
        } else {
            awemeList = null;
        }
        searchDynamicPatch.setAwemeList(awemeList);
        SearchCommodityDynamicPatch dynamicPatch16 = commodity.getDynamicPatch();
        if (dynamicPatch16 != null) {
            notInjectAwemeList = dynamicPatch16.getNotInjectAwemeList();
        } else {
            notInjectAwemeList = null;
        }
        searchDynamicPatch.setNotInjectAwemeList(notInjectAwemeList);
        SearchCommodityDynamicPatch dynamicPatch17 = commodity.getDynamicPatch();
        if (dynamicPatch17 != null) {
            filteredInVideoDetail = dynamicPatch17.getFilteredInVideoDetail();
        } else {
            filteredInVideoDetail = 0;
        }
        searchDynamicPatch.setFilteredInVideoDetail(filteredInVideoDetail);
        SearchCommodityDynamicPatch dynamicPatch18 = commodity.getDynamicPatch();
        if (dynamicPatch18 != null) {
            awemeListElement = dynamicPatch18.getAwemeListElement();
        } else {
            awemeListElement = null;
        }
        searchDynamicPatch.setAwemeListElement(awemeListElement);
        SearchCommodityDynamicPatch dynamicPatch19 = commodity.getDynamicPatch();
        if (dynamicPatch19 != null) {
            bulletContainerWithData = dynamicPatch19.getBulletContainerWithData();
        } else {
            bulletContainerWithData = null;
        }
        searchDynamicPatch.setBulletContainerWithData(bulletContainerWithData);
        dynamicCardData.setDynamicPatch(searchDynamicPatch);
        commodity.setDynamicCardData(dynamicCardData);
        ECViewHolderParam eCViewHolderParam = this.p;
        if (eCViewHolderParam != null && (fragment = eCViewHolderParam.LIZ) != null && (context = fragment.getContext()) != null) {
            Map<String, Object> logInfo = commodity.getLogInfo();
            LogPbBean logPbBean = commodity.getLogPbBean();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            ECViewHolderParam eCViewHolderParam2 = this.p;
            if (eCViewHolderParam2 != null && (iSearchCommodityAdapter = eCViewHolderParam2.LJII) != null) {
                commodityLynxParam = iSearchCommodityAdapter.getCommodityLynxParam();
            } else {
                commodityLynxParam = null;
            }
            linkedHashMap = SearchCommodityBulletDelegateKt.LIZ(logInfo, context, commodity, logPbBean, itemMobParamLJJJIL, commodityLynxParam, null);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("position", Integer.valueOf(i));
        linkedHashMap2.put("itemMobParam", LJJJIL());
        linkedHashMap2.put("logPbBean", commodity.getLogPbBean());
        ECViewHolderParam eCViewHolderParam3 = this.p;
        if (eCViewHolderParam3 != null) {
            abstractC1023460cdB = eCViewHolderParam3.LJI;
        } else {
            abstractC1023460cdB = null;
        }
        linkedHashMap2.put("search_list_model", abstractC1023460cdB);
        linkedHashMap2.put("logData", new JSONObject(linkedHashMap));
        linkedHashMap2.put("commodity", commodity);
        C893960YvP c893960YvP = new C893960YvP(null, dynamicCardData, null, null, linkedHashMap2, null, new InterfaceC893600Yup() { // from class: X.0Yok
            @Override // X.InterfaceC893600Yup
            public final int getAdapterPosition() {
                return i;
            }
        });
        this.h.j.LJIILIIL = false;
        if (ABManager.getInstance().getIntValue(true, "goods_feelgood_card_remove_fix", 31744, 1) == 1) {
            ContextProviderFactory contextProviderFactoryLIZJ = this.h.LIZJ();
            ECViewHolderParam eCViewHolderParam4 = this.p;
            if (eCViewHolderParam4 != null) {
                iSearchCommodityAdapter2 = eCViewHolderParam4.LJII;
            }
            contextProviderFactoryLIZJ.registerHolder(ISearchCommodityAdapter.class, iSearchCommodityAdapter2);
        }
        t2(c893960YvP, i);
    }
}
