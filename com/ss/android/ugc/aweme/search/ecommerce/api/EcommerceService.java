package com.ss.android.ugc.aweme.search.ecommerce.api;

import X.AbstractC1023460cdB;
import X.AbstractC1198160hAx;
import X.C0BNZ;
import X.C0QLV;
import X.C0YLT;
import X.C0Z39;
import X.C0ZJ9;
import X.C0ZK7;
import X.C1017030cSo;
import X.C1170610gSW;
import X.C1178130gee;
import X.C1180010ghg;
import X.C1180110ghq;
import X.C1181600gkF;
import X.C1181640gkJ;
import X.C1182470gle;
import X.C1189180gwT;
import X.C1199050hCO;
import X.C614260NwL;
import X.C886260Yiz;
import X.C895310Yxa;
import X.C896760Yzv;
import X.C901750ZJa;
import X.InterfaceC1175980gbB;
import X.InterfaceC1195620h6r;
import X.InterfaceC886250Yiy;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.common.ECHybridSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface EcommerceService {
    public static final C895310Yxa LIZ = C895310Yxa.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static EcommerceService getOrCrash() {
            EcommerceService.LIZ.getClass();
            return C895310Yxa.LIZ();
        }

        @JvmStatic
        public static EcommerceService getOrNull() {
            EcommerceService.LIZ.getClass();
            return C895310Yxa.LIZIZ();
        }
    }

    /* loaded from: classes20.dex */
    public static final class DefaultImpls {
    }

    String LIZ(FragmentActivity fragmentActivity);

    C0YLT LIZIZ();

    void LIZJ();

    SelectStatusViewModel LIZLLL(Context context);

    C1181640gkJ LJ(SearchResultParam searchResultParam, int i, int i2, String str, String str2, String str3, String str4, int i3, String str5, String str6, String str7, String str8, String str9, int i4, String str10, int i5, RealTimePushTriggerInfo realTimePushTriggerInfo, String str11, String str12, Integer num, String str13, Integer num2, String str14, Integer num3, boolean z, int i6);

    boolean LJFF(Fragment fragment);

    void LJI(SearchResultParam searchResultParam);

    C1170610gSW LJII(String str, String str2, String str3, boolean z);

    boolean LJIIIIZZ();

    String LJIIIZ(Aweme aweme);

    Map<String, Object> LJIIJ(SearchResultParam searchResultParam);

    C1181640gkJ LJIIJJI(SearchResultParam searchResultParam);

    AbstractC1198160hAx LJIIL(FragmentActivity fragmentActivity, String str);

    String LJIILIIL(Aweme aweme);

    void LJIILJJIL(ArrayList<IBridgeMethod> arrayList, ContextProviderFactory contextProviderFactory);

    boolean LJIILL(SearchAggregateCommodity searchAggregateCommodity);

    int LJIILLIIL(InterfaceC1195620h6r interfaceC1195620h6r);

    C1017030cSo LJIIZILJ(SearchGridCommodityFragment searchGridCommodityFragment);

    C901750ZJa LJIJ();

    void LJIJI();

    MarketingRitService LJIJJ();

    C1199050hCO LJIJJLI(FragmentActivity fragmentActivity);

    C886260Yiz LJIL(View view, SearchRecomWordModel searchRecomWordModel, InterfaceC886250Yiy interfaceC886250Yiy);

    boolean LJJ();

    void LJJI(C0QLV c0qlv);

    void LJJIFFI(Fragment fragment);

    boolean LJJII(SearchResultParam searchResultParam);

    String LJJIII(SearchAggregateCommodity searchAggregateCommodity);

    void LJJIIJ();

    C1181600gkF LJJIIJZLJL(FragmentActivity fragmentActivity);

    boolean LJJIIZ(Context context);

    MarketingRitService LJJIIZI(Object obj);

    boolean LJJIJ();

    Boolean LJJIJIIJI(ScrollStateObserver scrollStateObserver);

    C0Z39 LJJIJIIJIL(AbstractC1023460cdB abstractC1023460cdB);

    void LJJIJIL();

    C1182470gle LJJIJL(Context context, SearchGridCommodityFragment searchGridCommodityFragment);

    C0ZK7 LJJIJLIJ();

    void LJJIL(Fragment fragment);

    String LJJIZ(Context context, SearchAggregateCommodity searchAggregateCommodity);

    void LJJJ();

    int LJJJI();

    C1189180gwT LJJJIL(FragmentActivity fragmentActivity);

    void LJJJJ();

    Pair<Integer, Integer> LJJJJI();

    Intent LJJJJIZL(Context context, Uri uri, boolean z);

    boolean LJJJJJ();

    void LJJJJJL(int i);

    View LJJJJL(ViewGroup viewGroup, boolean z, boolean z2, boolean z3);

    Map LJJJJLI(View view, String str);

    C1178130gee LJJJJLL();

    String LJJJJZ(Context context);

    void LJJJJZI(String str, String str2, String str3);

    void LJJJLIIL();

    boolean LJJJLL(SearchEnterParam searchEnterParam);

    void LJJJLZIJ();

    boolean LJJJZ(ScrollStateObserver scrollStateObserver);

    C0BNZ LJJL(float f, float f2, float f3);

    void LJJLI(Object obj);

    boolean LJJLIIIIJ(String str);

    void LJJLIIIJ(View view);

    InterfaceC1175980gbB LJJLIIIJILLIZJL(SearchResultActivity searchResultActivity);

    boolean LJJLIIIJJI(String str);

    C1180110ghq LJJLIIIJJIZ(Context context);

    boolean LJJLIIIJL(Aweme aweme);

    C1180010ghg LJJLIIIJLJLI(Context context);

    boolean LJJLIIIJLLLLLLLZ(SearchAggregateCommodity searchAggregateCommodity);

    String LJJLIIJ(Aweme aweme);

    C896760Yzv LJJLIL(Fragment fragment, View view);

    ECHybridSearchResultFragment LJJLJ();

    void LJJLJLI(ScrollStateObserver scrollStateObserver);

    ISearchCommodityTabViewModel LJJLL(FragmentActivity fragmentActivity);

    void LJJZ(List list, JSONObject jSONObject, Context context);

    void LJJZZI();

    void LJJZZIII();

    boolean LJL(RecyclerView.ViewHolder viewHolder);

    boolean LJLI(SearchAggregateCommodity searchAggregateCommodity);

    Boolean LJLIIIL(ScrollStateObserver scrollStateObserver);

    void LJLIIL(Object obj);

    ECSearchParam LJLIL();

    String LJLILLLLZI(SearchAggregateCommodity searchAggregateCommodity);

    PhotoSearchBaseFragment LJLJI(String str);

    View createFallBackStatusView(ViewGroup viewGroup, boolean z, boolean z2);

    RecyclerView.ItemDecoration createStaggeredGridDoubleColumnDecoration(int i);

    boolean fromPhotoSearch(Context context);

    Fragment getAbFragment(FragmentManager fragmentManager);

    String getAdId();

    List<Behavior> getBehaviors(ContextProviderFactory contextProviderFactory);

    C614260NwL getECMarketingService();

    MarketingLynxService getMarketingLynxService();

    IEcMiddlePageBffCenter getMiddlePageBffCenter();

    String getSearchResultPageAllTabBtm(String str);

    C0ZJ9 getTabFeedManager(FragmentActivity fragmentActivity, Fragment fragment);

    boolean onScreenShotInterceptor(String str, FragmentActivity fragmentActivity, Fragment fragment);

    void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String str, String str2, String str3);

    void setAdId(String str);

    void snapBoostEcomSearchClass();

    void switchEcomTab(String str, String str2, String str3, String str4);
}
