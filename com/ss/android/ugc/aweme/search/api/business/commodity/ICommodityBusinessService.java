package com.ss.android.ugc.aweme.search.api.business.commodity;

import X.AbstractC1023460cdB;
import X.AbstractC1197570hA0;
import X.C0ZF3;
import X.C1186310grq;
import X.C877770YOu;
import X.C881680Ybb;
import X.C881690Ybc;
import X.C881910Yby;
import X.C881920Ybz;
import X.C882430Yco;
import X.C890900YqT;
import X.C893560Yul;
import X.C893960YvP;
import X.C894550YwM;
import X.C894870Yws;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface ICommodityBusinessService {
    public static final C877770YOu LIZ = C877770YOu.LIZ;

    String LIZ(String str);

    void LIZIZ(SearchEnterParam searchEnterParam, boolean z);

    void LIZJ(FragmentActivity fragmentActivity, String str, View view);

    void LIZLLL();

    @Deprecated(message = "尽量使用SearchSkinHelper.currentSkinName，此方法用于降低迁仓风险不进行代码的改造")
    String LJ(SearchEnterParam searchEnterParam);

    JSONArray LJFF(SearchEnterParam searchEnterParam, Integer num, Integer num2, List list);

    void LJI(SearchEnterParam searchEnterParam, SearchResultParam searchResultParam, String str);

    boolean LJII(FragmentActivity fragmentActivity, SearchEnterParam searchEnterParam);

    void LJIIIIZZ(FeedModel feedModel, SearchResultParam searchResultParam);

    C881680Ybb LJIIIZ(String str, FragmentActivity fragmentActivity, RecyclerView recyclerView, C881690Ybc c881690Ybc, Function1 function1);

    boolean LJIIJ();

    Uri LJIIJJI(DynamicPatch dynamicPatch, String str);

    void LJIIL(SearchResultParam searchResultParam, Object obj);

    void LJIILIIL(long j);

    void LJIILJJIL(C893960YvP c893960YvP, RecyclerView.ViewHolder viewHolder, int i);

    C1186310grq LJIILL(Context context, boolean z);

    C881910Yby LJIILLIIL(RecyclerView recyclerView, Fragment fragment, FragmentActivity fragmentActivity, a0 a0Var, Function0 function0);

    void LJIIZILJ(int i, Aweme aweme, IHittingArea iHittingArea);

    VisualSearchViewModel LJIJ(FragmentActivity fragmentActivity);

    C890900YqT LJIJI();

    void LJIJJ(View view, Aweme aweme, String str, String str2, String str3, String str4);

    String LJIJJLI(Context context);

    void LJIL();

    FeedModel LJJ();

    List<Object> LJJI(SearchEnterParam searchEnterParam);

    void LJJIFFI();

    Bundle LJJII(boolean z, boolean z2, String str, Integer num, int i, boolean z3);

    C881920Ybz LJJIII(C0ZF3 c0zf3, a0 a0Var, Function0 function0, Fragment fragment);

    void LJJIIJ(JSONObject jSONObject);

    SearchAdBulletDelegate LJJIIJZLJL();

    byte[] LJJIIZ(String str);

    C893560Yul LJJIIZI(DynamicDocument dynamicDocument, boolean z);

    boolean LJJIJ();

    boolean LJJIJIIJI(ScrollStateObserver scrollStateObserver);

    boolean LJJIJIIJIL(RecyclerView.ViewHolder viewHolder);

    C894550YwM LJJIJIL(Object obj, String str);

    C894870Yws LJJIJL(String str);

    VisualSearchResultViewModel LJJIJLIJ(FragmentActivity fragmentActivity);

    ContextProviderFactory LJJIL(DynamicPatch dynamicPatch);

    boolean LJJIZ();

    void LJJJ();

    ICommodityTabScrollListener LJJJI(FragmentActivity fragmentActivity);

    void LJJJIL(JSONObject jSONObject);

    C882430Yco LJJJJ(CachalotContext cachalotContext, FeedModel feedModel, AbstractC1197570hA0 abstractC1197570hA0);

    void LJJJJI(int i, Context context, boolean z);

    String LJJJJIZL(FragmentActivity fragmentActivity);

    HashMap LJJJJJ(Context context, Map map, LogPbBean logPbBean, ItemMobParam itemMobParam);

    RecyclerView.ViewHolder LJJJJJL(Fragment fragment, ViewGroup viewGroup, Object obj, Object obj2);

    boolean LJJJJL(Context context);

    boolean LJJJJLI();

    String LJJJJLL();

    Object getSearchCommodityDoubleLynxViewHolder(RecyclerView recyclerView, ViewGroup viewGroup, Object obj, String str, AbstractC1023460cdB<?, ?> abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, Fragment fragment, boolean z);

    Object getSearchCommoditySingleLynxViewHolder(RecyclerView recyclerView, ViewGroup viewGroup, Object obj, String str, AbstractC1023460cdB<?, ?> abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, Fragment fragment, boolean z);

    Object getSearchResultShowEventListener(String str);

    void sendMaskedSearchEvent(String str, String str2, String str3, String str4, String str5);

    public static final class DefaultImpls {
        public static /* synthetic */ Object getSearchResultShowEventListener$default(ICommodityBusinessService iCommodityBusinessService, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "";
                }
                return iCommodityBusinessService.getSearchResultShowEventListener(str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSearchResultShowEventListener");
        }
    }
}
