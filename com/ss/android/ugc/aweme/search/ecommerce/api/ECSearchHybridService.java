package com.ss.android.ugc.aweme.search.ecommerce.api;

import X.AbstractC1023460cdB;
import X.C0YDX;
import X.C0ZB3;
import X.C0ZK4;
import X.C1163790gHW;
import X.C1165190gJm;
import X.C1165520gKJ;
import X.C1167980gOH;
import X.C1168690gPQ;
import X.C1170200gRr;
import X.C1170210gRs;
import X.C1170220gRt;
import X.C885570Yhs;
import X.C892380Ysr;
import X.C901500ZIb;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.OpenDetailMethod;
import com.ss.android.ugc.aweme.discover.commodity.viewmodel.SearchActionViewModel;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.CommodityCorrectHeadViewHelper;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vision.OrderSearchMiddleActivity;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGrid;
import com.ss.android.ugc.aweme.xsearch.commoditylist.LynxSearchCommodityList;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public interface ECSearchHybridService {
    public static final C0YDX LIZ = C0YDX.LIZ;

    List<TabFeedModel> LIZ();

    void LIZIZ(SearchEnterParam searchEnterParam, boolean z);

    C1165520gKJ LIZJ(Context context, SearchResultParam searchResultParam);

    ECGenericDynamicCardFactory LIZLLL(Object obj);

    LynxSearchCommodityList LJ(LynxContext lynxContext);

    boolean LJFF(FragmentActivity fragmentActivity);

    void LJI(FragmentActivity fragmentActivity);

    LogPbBean LJII(SearchBaseFragment searchBaseFragment);

    void LJIIIIZZ(RecyclerView.LayoutManager layoutManager, C901500ZIb c901500ZIb);

    boolean LJIIIZ(SearchEnterParam searchEnterParam);

    String LJIIJ(SearchBaseFragment searchBaseFragment);

    ECGenericDynamicDataProvider LJIIJJI();

    void LJIIL(String str);

    void LJIILIIL(View view);

    int LJIILJJIL(FragmentActivity fragmentActivity, boolean z);

    C1170200gRr LJIILL();

    Drawable LJIILLIIL(FragmentActivity fragmentActivity, boolean z);

    void LJIIZILJ(SearchEnterParam searchEnterParam);

    C1170210gRs LJIJ();

    C1165190gJm LJIJI(View view, Object obj, C1163790gHW c1163790gHW);

    void LJIJJ(FragmentActivity fragmentActivity, boolean z);

    TemplateBundle LJIJJLI(String str, String str2);

    void LJIL(RecyclerView.LayoutManager layoutManager, C901500ZIb c901500ZIb);

    void LJJ(SearchEnterParam searchEnterParam);

    void LJJI();

    boolean LJJIFFI(SearchEnterParam searchEnterParam);

    void LJJII(Context context, Intent intent, SearchEnterParam searchEnterParam);

    C1168690gPQ LJJIII(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView bulletWrapperView, CachalotContext cachalotContext);

    void LJJIIJ(FragmentActivity fragmentActivity, Object obj);

    SearchActionViewModel LJJIIJZLJL(FragmentActivity fragmentActivity);

    C1167980gOH LJJIIZ();

    C892380Ysr LJJIIZI(Context context, DynamicDocument dynamicDocument);

    C0ZK4 LJJIJ(AbstractC1023460cdB abstractC1023460cdB);

    boolean LJJIJIIJI(Activity activity);

    CommodityCorrectHeadViewHelper LJJIJIIJIL(C0ZB3 c0zb3);

    Object LJJIJIL(OrderSearchMiddleActivity orderSearchMiddleActivity, String str, Continuation continuation);

    void LJJIJL(long j);

    boolean LJJIJLIJ(Fragment fragment);

    CommodityGrid LJJIL(LynxContext lynxContext);

    boolean LJJIZ(Fragment fragment);

    OpenDetailMethod LJJJ(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory);

    boolean LJJJI(SearchBaseFragment searchBaseFragment);

    C1170220gRt LJJJIL();

    void LJJJJ(Fragment fragment);

    SearchClickLinkConfig LJJJJI(SearchBaseFragment searchBaseFragment);
}
