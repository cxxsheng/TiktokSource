package com.ss.android.ugc.aweme.discover.commodity.spi;

import X.AbstractC1023460cdB;
import X.AbstractC1197570hA0;
import X.AbstractC881790Ybm;
import X.C018N;
import X.C018O;
import X.C018P;
import X.C0Y6Y;
import X.C0YLZ;
import X.C0YSV;
import X.C0YVV;
import X.C0ZDI;
import X.C0ZF3;
import X.C1162890gG4;
import X.C1163810gHY;
import X.C1167210gN2;
import X.C1167980gOH;
import X.C1168140gOX;
import X.C1181130gjU;
import X.C1183190gmo;
import X.C1183200gmp;
import X.C1186310grq;
import X.C1193130h2q;
import X.C1194790h5W;
import X.C1195180h69;
import X.C776990UTe;
import X.C777040UTj;
import X.C837900WnB;
import X.C876910YLm;
import X.C881660YbZ;
import X.C881670Yba;
import X.C881680Ybb;
import X.C881690Ybc;
import X.C881700Ybd;
import X.C881910Yby;
import X.C881920Ybz;
import X.C882030YcA;
import X.C882430Yco;
import X.C889730Yoa;
import X.C889870Yoo;
import X.C889880Yop;
import X.C890900YqT;
import X.C891280Yr5;
import X.C892310Ysk;
import X.C893560Yul;
import X.C893570Yum;
import X.C893960YvP;
import X.C894550YwM;
import X.C894870Yws;
import X.C894930Ywy;
import X.C895310Yxa;
import X.C895580Yy1;
import X.C895590Yy2;
import X.C895610Yy4;
import X.C895630Yy6;
import X.C899040Z8p;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC890160YpH;
import Y.ACallableS27S1200000_26;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegateKt;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.PhotoSearchGuideHelper;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MaskSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchTabFragmentManager;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CommodityBusinessService implements ICommodityBusinessService {
    public static volatile CommodityBusinessService LIZIZ;

    public static CommodityBusinessService LJJJJZ() {
        if (LIZIZ == null) {
            synchronized (CommodityBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommodityBusinessService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LIZLLL() {
        C1195180h69 c1195180h69 = VisualSearchTabFragmentManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJIIJ() {
        return C018N.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJIJ() {
        return C018P.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJIZ() {
        return C018O.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJJJ() {
        EcomSearchLynxTemplateDecodeHelper.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C890900YqT LJIJI() {
        return new C890900YqT();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final SearchAdBulletDelegate LJJIIJZLJL() {
        return new SearchAdBulletDelegate();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJJJLI() {
        return PrivacySearchManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final String LJJJJLL() {
        return PrivacySearchManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final FeedModel LJJ() {
        return (FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_commodity", FeedModel.class, null);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJJIFFI() {
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIILIIL(long j) {
        PhotoSearchGuideHelper.LJII = j;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final VisualSearchViewModel LJIJ(FragmentActivity fragmentActivity) {
        return C1194790h5W.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final String LJIJJLI(Context context) {
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        return C1162890gG4.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final byte[] LJJIIZ(String str) {
        return C894930Ywy.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJIJIIJIL(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return viewHolder instanceof C893560Yul;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final VisualSearchResultViewModel LJJIJLIJ(FragmentActivity fragmentActivity) {
        return C837900WnB.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final ContextProviderFactory LJJIL(DynamicPatch dynamicPatch) {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        return new ContextProviderFactory();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final String LJJJJIZL(FragmentActivity fragmentActivity) {
        return C891280Yr5.LIZIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJJJL(Context context) {
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        return C1162890gG4.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final String LIZ(String labelName) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        return C1167980gOH.LIZ.LIZ(labelName);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJJIJIIJI(ScrollStateObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (C881670Yba.LIZ(observer) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C894870Yws LJJIJL(String str) {
        C1193130h2q.a.getClass();
        return C1193130h2q.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final String LJ(SearchEnterParam searchEnterParam) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJJLL(searchEnterParam)) {
            return "light";
        }
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNull(strCurrentSkinName);
        return strCurrentSkinName;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final ICommodityTabScrollListener LJJJI(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return ((C895610Yy4) ViewModelProviders.of(fragmentActivity).get(C895610Yy4.class)).a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final Object getSearchResultShowEventListener(String str) {
        if (Intrinsics.areEqual(UGCMonitor.TYPE_PHOTO, str)) {
            return C1183200gmp.LIZ;
        }
        if (ABManager.getInstance().getIntValue(true, "ecom_search_show_event_opt", 31744, 0) == 1) {
            return C1183190gmo.LIZ;
        }
        return C1183200gmp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final List<Object> LJJI(SearchEnterParam enterParam) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        List<SearchHistory> listLIZJ = SearchHistoryManager.LJ(enterParam).LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (!Intrinsics.areEqual(((SearchHistory) obj).LJII(), "hot_search_board")) {
                arrayList.add(obj);
            }
        }
        C895590Yy2 c895590Yy2 = C895580Yy1.LIZ;
        if (c895590Yy2.LIZIZ() != -1 && C1168140gOX.LJIIJJI(enterParam)) {
            iLIZIZ = c895590Yy2.LIZIZ();
        } else {
            iLIZIZ = 30;
        }
        return arrayList.subList(0, Math.min(iLIZIZ, arrayList.size()));
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJJJIL(JSONObject jSONObject) throws JSONException {
        String str;
        if (C018O.LIZ) {
            C776990UTe value = ECSearchGuessDataRequestPresenter.LIZ.getValue();
            if (value != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("requestTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZIZ));
                jSONObject2.put("responseTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZJ));
                jSONObject2.put("postDataTime", String.valueOf(System.currentTimeMillis()));
                JSONObject jSONObject3 = new JSONObject();
                String str2 = value.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject3.put("response", str2);
                jSONObject3.put("code", value.LIZ);
                if (value.LIZ == 1) {
                    str = "success";
                } else {
                    str = "fail";
                }
                jSONObject3.put("msg", str);
                jSONObject3.put("performance", jSONObject2);
                jSONObject.put("ecGuessData", jSONObject3);
            }
            jSONObject.put("enablePrefetchGuessWords", ECSearchGuessDataRequestPresenter.LIZLLL ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJJIIJ(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        boolean z = C018N.LIZ;
        if (z || C018P.LIZ) {
            C777040UTj value = ECSearchIntermediateBottomRequestPresenter.LIZ.getValue();
            if (value != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("requestTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZIZ));
                jSONObject2.put("responseTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZJ));
                jSONObject2.put("postDataTime", String.valueOf(System.currentTimeMillis()));
                JSONObject jSONObject3 = new JSONObject();
                String str3 = value.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject3.put("response", str3);
                jSONObject3.put("code", value.LIZ);
                if (value.LIZ == 1) {
                    str = "success";
                } else {
                    str = "fail";
                }
                jSONObject3.put("msg", str);
                jSONObject3.put("performance", jSONObject2);
                if (value.LIZJ == ECSearchIntermediateBottomRequestPresenter.ResultType.CATEGORY_WORDS) {
                    str2 = "ecCategoryData";
                } else {
                    str2 = "ecHotlistData";
                }
                jSONObject.put(str2, jSONObject3);
            }
            if (z) {
                jSONObject.put("enablePrefetchCategory", ECSearchIntermediateBottomRequestPresenter.LIZLLL ? 1 : 0);
            }
            if (C018P.LIZ) {
                jSONObject.put("enablePrefetchHotlist", ECSearchIntermediateBottomRequestPresenter.LJ ? 1 : 0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIIIIZZ(FeedModel feedModel, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        SearchBulletResourceLoaderTask.Companion.LIZ(feedModel, searchResultParam, "");
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C1186310grq LJIILL(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1186310grq(context, z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C894550YwM LJJIJIL(final Object obj, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C894550YwM(new IEvent(name, obj) { // from class: X.0Yy5
            public final String LIZ;
            public final Object LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                this.LIZIZ = obj;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LIZIZ(SearchEnterParam searchEnterParam, boolean z) throws JSONException {
        if (z) {
            SearchAdvanceNetRequestPresenter.LJII = false;
            return;
        }
        ECSearchGuessDataRequestPresenter.LIZJ();
        ECSearchGuessDataRequestPresenter.LIZIZ(searchEnterParam);
        ECSearchIntermediateBottomRequestPresenter.LIZIZ();
        ECSearchIntermediateBottomRequestPresenter.LIZ(searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final boolean LJII(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1167980gOH.LIZ.getClass();
        return C895630Yy6.LIZ(activity).LIZIZ(activity, searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final Uri LJIIJJI(DynamicPatch dynamicPatch, String str) {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        return SearchDynamicTools.LIZ.LJFF(dynamicPatch, str, false, null, null);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIIL(SearchResultParam searchResultParam, Object feedModel) {
        ECSearchCommodityResponse eCSearchCommodityResponse;
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        if (feedModel instanceof ECSearchCommodityResponse) {
            eCSearchCommodityResponse = (ECSearchCommodityResponse) feedModel;
        } else {
            eCSearchCommodityResponse = null;
        }
        SearchBulletResourceLoaderTask.Companion.LIZIZ(eCSearchCommodityResponse, searchResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C893560Yul LJJIIZI(DynamicDocument dynamicDocument, boolean z) {
        C893560Yul c893560YulLIZ;
        InterfaceC890160YpH interfaceC890160YpH;
        C893560Yul c893560Yul = null;
        if ((dynamicDocument instanceof DynamicDocument) && dynamicDocument != null && (interfaceC890160YpH = dynamicDocument.i) != null) {
            c893560YulLIZ = interfaceC890160YpH.LIZ();
        } else {
            c893560YulLIZ = null;
        }
        if ((c893560YulLIZ instanceof C893560Yul) && (c893560Yul = c893560YulLIZ) != null) {
            DynamicCardContext dynamicCardContext = c893560Yul.h;
            if (dynamicCardContext != null) {
                dynamicCardContext.LIZIZ(Boolean.valueOf(z), "extra_layout_full_span");
            }
            DynamicCardContext dynamicCardContext2 = c893560Yul.h;
            if (dynamicCardContext2 != null) {
                C892310Ysk.LIZJ(dynamicCardContext2, Boolean.valueOf(z));
            }
        }
        return c893560Yul;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LIZJ(FragmentActivity activity, String str, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1167980gOH.LIZ.LIZJ(activity, str, anchorView);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C882430Yco LJJJJ(CachalotContext cachalotContext, FeedModel feedModel, AbstractC1197570hA0 abstractC1197570hA0) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        C882430Yco c882430Yco = new C882430Yco(cachalotContext);
        c882430Yco.j = feedModel;
        c882430Yco.k = abstractC1197570hA0;
        return c882430Yco;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJJJJI(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1193130h2q.a.LIZLLL(i, context, z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJI(SearchEnterParam enterParam, SearchResultParam searchParam, String keyword) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Task.call(new ACallableS27S1200000_26(enterParam, keyword, searchParam, 0), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIIZILJ(int i, Aweme aweme, IHittingArea iHittingArea) {
        C0YVV c0yvv;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((iHittingArea instanceof C0YVV) && (c0yvv = (C0YVV) iHittingArea) != null) {
            c0yvv.LIZ(i, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIILJJIL(C893960YvP data, RecyclerView.ViewHolder viewHolder, int i) {
        C893560Yul c893560Yul;
        C893570Yum c893570Yum;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        if (viewHolder instanceof C893560Yul) {
            c893560Yul = (C893560Yul) viewHolder;
        } else {
            c893560Yul = null;
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        boolean z = true;
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindDynamicCard: ");
            if (c893560Yul != null) {
                z = false;
            }
            sb.append(z);
            sb.append("; DynamicData: ");
            sb.append(false);
            C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb));
        }
        if (c893560Yul != null) {
            DynamicCardContext dynamicCardContext = c893560Yul.h;
            if (dynamicCardContext != null && (c893570Yum = dynamicCardContext.j) != null) {
                c893570Yum.LJIILIIL = false;
            }
            c893560Yul.t2(data, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final JSONArray LJFF(SearchEnterParam enterParam, Integer num, Integer num2, List list) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(enterParam);
        Intrinsics.checkNotNull(iSearchHistoryManagerLJ);
        return C1167210gN2.LIZJ(iSearchHistoryManagerLJ, "", num, num2, null, list, null, false, false);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final HashMap LJJJJJ(Context context, Map map, LogPbBean logPbBean, ItemMobParam mobParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        return SearchCommodityBulletDelegateKt.LIZ(map, context, null, logPbBean, mobParam, null, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ybz, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea] */
    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C881920Ybz LJJIII(final C0ZF3 feedContainerEngine, a0 scrollStateManager, Function0 enable, Fragment fragment) {
        Intrinsics.checkNotNullParameter(feedContainerEngine, "feedContainerEngine");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        Intrinsics.checkNotNullParameter(enable, "enable");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        CachalotContext cachalotContext = feedContainerEngine.k;
        Intrinsics.checkNotNull(cachalotContext);
        ?? r1 = new SearchCommodityHittingArea(scrollStateManager, fragment, enable, cachalotContext.LIZJ, feedContainerEngine.b) { // from class: X.0Ybz
            public final /* synthetic */ Function0<Boolean> u;

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJIL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJIJI() {
                return this.u.invoke().booleanValue();
            }

            {
                FragmentActivity fragmentActivity;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
            }
        };
        r1.s = new AbstractC881790Ybm() { // from class: X.0Ybe
            @Override // X.AbstractC881790Ybm
            public final ScrollStateObserver LIZ(FeedStructModel structModel) {
                RecyclerView.ViewHolder holder;
                AbsSearchViewHolder absSearchViewHolder;
                C0YNN c0ynn;
                Intrinsics.checkNotNullParameter(structModel, "structModel");
                ItemEffectiveExposureListener itemEffectiveExposureListenerLLZLLIL = ((GeneralFeedContainerCore) feedContainerEngine).LLZLLIL(structModel);
                if ((itemEffectiveExposureListenerLLZLLIL instanceof C0YNN) && (c0ynn = (C0YNN) itemEffectiveExposureListenerLLZLLIL) != null) {
                    holder = c0ynn.getHolder();
                } else {
                    holder = null;
                }
                if (!(holder instanceof AbsSearchViewHolder) || (absSearchViewHolder = (AbsSearchViewHolder) holder) == null) {
                    return null;
                }
                return absSearchViewHolder.m2();
            }
        };
        r1.LJJIIJZLJL(C881700Ybd.LIZ());
        return r1;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final RecyclerView.ViewHolder LJJJJJL(Fragment fragment, ViewGroup parent, Object obj, Object obj2) throws Throwable {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class);
        searchRecomWordModel.gl1(fragment);
        int i = C0Y6Y.g8;
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj2;
        a0 a0Var = (a0) obj;
        if (interfaceC872300Y3t == null) {
            int i2 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        if (a0Var == null) {
            int i3 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1178, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
        return new C0Y6Y((FollowFeedLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var, new InterfaceC872790Y5q() { // from class: X.0Yy3
            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ void LJJJZ(long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ String LLILLL() {
                return null;
            }

            @Override // X.InterfaceC872790Y5q
            public final void LLLLIL(String str, int i4, long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final void P(Aweme aweme, int i4, String str, long j, Map map) {
            }
        }, searchRecomWordModel);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Yby, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea] */
    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C881910Yby LJIILLIIL(RecyclerView recyclerView, Fragment fragment, FragmentActivity fragmentActivity, a0 scrollStateManager, final Function0 enable) {
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        Intrinsics.checkNotNullParameter(enable, "enable");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(scrollStateManager instanceof a0) || recyclerView == null) {
            return null;
        }
        ?? r1 = new SearchCommodityHittingArea(recyclerView, fragment, fragmentActivity, scrollStateManager) { // from class: X.0Yby
            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJIL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJIJI() {
                return enable.invoke().booleanValue();
            }
        };
        r1.LJJIIJZLJL(C881700Ybd.LIZ());
        return r1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ybb, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea] */
    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final C881680Ybb LJIIIZ(String str, FragmentActivity fragmentActivity, RecyclerView view, C881690Ybc scrollManager, final Function1 holdPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(holdPosition, "holdPosition");
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ?? r1 = new C881660YbZ(fragmentActivity, view, scrollManager) { // from class: X.0Ybb
            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final boolean LJIL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea, com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 555) {
                    long j = AnonymousClass0131.LIZ;
                    if (j > 0) {
                        LJJII(j);
                    } else {
                        LJJII(0L);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
            public final void LJJIJ(ScrollStateObserver scrollStateObserver) {
                if (scrollStateObserver == null) {
                    return;
                }
                int i = AnonymousClass0131.LIZ;
                long j = AnonymousClass0131.LIZ;
                if (j > 0) {
                    if (scrollStateObserver instanceof SearchAutoPlayScrollStateObserver) {
                        LJJIIZI(this.h.getAutoPlaySession() + j);
                        return;
                    } else {
                        super.LJJIJ(scrollStateObserver);
                        return;
                    }
                }
                super.LJJIJ(scrollStateObserver);
            }

            {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(scrollManager, "manager");
            }
        };
        r1.p = new Function1<Aweme, Integer>() { // from class: com.ss.android.ugc.aweme.discover.commodity.spi.CommodityBusinessService$getHittingArea$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    return holdPosition.invoke(aweme2);
                }
                return null;
            }
        };
        if (Intrinsics.areEqual(str, "single_column")) {
            SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig = C882030YcA.LIZ;
            ABManager aBManager = ABManager.getInstance();
            SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig2 = C882030YcA.LIZ;
            SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig3 = (SearchCommodityAutoPlayConfig) aBManager.getValueSafely(true, "search_goods_single_card_auto_play_config", 31744, SearchCommodityAutoPlayConfig.class, searchCommodityAutoPlayConfig2);
            if (searchCommodityAutoPlayConfig3 != null) {
                searchCommodityAutoPlayConfig2 = searchCommodityAutoPlayConfig3;
            }
            r1.LJJIIJZLJL(searchCommodityAutoPlayConfig2);
            return r1;
        }
        r1.LJJIIJZLJL(C881700Ybd.LIZ());
        return r1;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void sendMaskedSearchEvent(String str, String str2, String str3, String str4, String str5) {
        boolean z;
        String strLIZJ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            strLIZJ = "";
        } else {
            strLIZJ = SearchMaskMobParams.LIZJ(str2, "keywords_recom");
        }
        if (strLIZJ.length() == 0) {
            return;
        }
        MaskSearchMobEvent maskSearchMobEvent = new MaskSearchMobEvent();
        if (str == null) {
            str = "";
        }
        maskSearchMobEvent.LJJIJIIJI(str);
        if (str3 == null) {
            str3 = "";
        }
        maskSearchMobEvent.LJJLL(str3);
        if (str5 == null) {
            str5 = "";
        }
        maskSearchMobEvent.LJJZ(str5);
        if (str4 == null) {
            str4 = "";
        }
        maskSearchMobEvent.LJJI("search_source", str4);
        if (str2 == null) {
            str2 = "";
        }
        maskSearchMobEvent.LJJIJIL(str2);
        maskSearchMobEvent.LJJI("masked_recom_keywords", strLIZJ);
        maskSearchMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final Bundle LJJII(boolean z, boolean z2, String str, Integer num, int i, boolean z3) {
        return C899040Z8p.LIZ(z, z2, str, num, i, z3, 64);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final void LJIJJ(View view, Aweme aweme, String str, String str2, String str3, String str4) {
        C0YSV.LJFF(-1, 0L, view, aweme, str, str2, str3, "", "", "", str4, ProfileManager.VERSION, "");
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final Object getSearchCommodityDoubleLynxViewHolder(RecyclerView recyclerView, ViewGroup parent, Object obj, String str, AbstractC1023460cdB<?, ?> abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = SearchCommodityLynxViewHolder.R;
        return C889730Yoa.LIZ(recyclerView, parent, str, abstractC1023460cdB, iSearchCommodityAdapter, fragment, z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService
    public final Object getSearchCommoditySingleLynxViewHolder(RecyclerView recyclerView, ViewGroup parent, Object obj, String str, AbstractC1023460cdB<?, ?> abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C889880Yop.Z;
        return C889870Yoo.LIZ(recyclerView, parent, (a0) obj, str, abstractC1023460cdB, iSearchCommodityAdapter, fragment, z);
    }
}
