package com.ss.android.ugc.aweme.search.api.business;

import X.C0YBH;
import X.C0Z5S;
import X.C0ZJ4;
import X.C0ZJA;
import X.C1164630gIs;
import X.C1175870gb0;
import X.C1186290gro;
import X.C1196550h8M;
import X.C1B0H;
import X.C877210YMq;
import X.C878160YQh;
import X.C889210Ynk;
import X.InterfaceC1017790cU2;
import X.InterfaceC1168100gOT;
import X.InterfaceC901590ZIk;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.request.BaseSearchCommodityListRequest;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.ambient.ResourceHolder;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface ISearchBusinessService {
    public static final C877210YMq LIZ = C877210YMq.LIZ;

    C878160YQh LIZ();

    String LIZIZ(SearchEnterParam searchEnterParam);

    C0YBH LIZJ();

    SearchBackgroundConfig LIZLLL(Context context);

    void LJ(SearchResultParam searchResultParam);

    C0ZJA LJFF(FragmentActivity fragmentActivity);

    C1186290gro LJI(int i, Context context, boolean z);

    void LJII();

    Uri LJIIIIZZ(Uri uri, String str);

    void LJIIIZ();

    JSONObject LJIIJ(DynamicPatch dynamicPatch, FragmentActivity fragmentActivity);

    String LJIIJJI();

    C889210Ynk LJIIL(Context context);

    Task LJIILIIL(SearchToken searchToken, AbstractSearchRequest abstractSearchRequest);

    Integer LJIILJJIL(int i, int i2, Context context);

    void LJIILL(int i, SearchEnterParam searchEnterParam);

    void LJIILLIIL(C1175870gb0 c1175870gb0);

    <T> T LJIIZILJ(Class<T> cls);

    boolean LJIJ(SearchEnterParam searchEnterParam);

    InterfaceC1168100gOT LJIJI(Context context);

    C1196550h8M LJIJJ();

    void LJIJJLI(FragmentActivity fragmentActivity);

    SearchResultParam LJIL(Context context);

    C0Z5S LJJ();

    void LJJI();

    void LJJIFFI(FragmentActivity fragmentActivity, List<Aweme> list, List<Aweme> list2);

    ScrollBackgroundManager LJJII(FragmentActivity fragmentActivity);

    SearchResultSessionFinishMobEvent LJJIII();

    void LJJIIJ(Uri uri);

    void LJJIIJZLJL(FragmentActivity fragmentActivity, SearchEnterParam searchEnterParam);

    boolean LJJIIZ();

    String LJJIIZI(int i);

    SlidesPhotosView LJJIJ(ViewGroup viewGroup, Fragment fragment, SlidesPhotosConfig slidesPhotosConfig);

    void LJJIJIIJI(Context context, SearchResultParam searchResultParam, SearchEnterParam searchEnterParam, Bundle bundle, Uri uri);

    void LJJIJIIJIL(C1B0H c1b0h, Aweme aweme);

    boolean LJJIJIL(Context context);

    MultiColumnViewModel LJJIJL(Context context);

    FragmentActivity LJJIJLIJ();

    void LJJIL();

    void LJJIZ(FragmentActivity fragmentActivity, Object obj);

    IRetrofit LJJJ();

    TabFeedManager LJJJI(FragmentActivity fragmentActivity);

    int LJJJIL();

    void LJJJJ(Fragment fragment, String str, String str2, String str3);

    String LJJJJI(int i);

    NextLiveData<Integer> LJJJJIZL(FragmentActivity fragmentActivity);

    View LJJJJJ(int i, ViewGroup viewGroup);

    C0ZJ4 LJJJJJL();

    void LJJJJL();

    void LJJJJLI(FragmentActivity fragmentActivity);

    void LJJJJLL(String str, String str2);

    int LJJJJZ();

    C1164630gIs LJJJJZI(FragmentActivity fragmentActivity);

    InterfaceC901590ZIk LJJJLIIL(FragmentActivity fragmentActivity, String str);

    Task LJJJLL(SearchToken searchToken, BaseSearchCommodityListRequest baseSearchCommodityListRequest);

    void LJJJLZIJ();

    SearchEnterParam LJJJZ(Context context);

    void clearSearchResultActivityInfo(int i);

    IGuideSearchAmbientHelper createGuideSearchAmbientHelper(TextView textView, int i, int i2, int i3, int i4, ResourceHolder resourceHolder);

    Interceptor createSearchVideoAbInterceptor();

    InterfaceC1017790cU2 getAsyncInflater(Context context);

    String getCurrentBcmChain();

    Integer getOppositeColor(Context context, int i);

    Drawable getOppositeDrawable(Context context, int i);

    Integer getResourceWithTheme(Context context, int i, int i2);

    JSONArray getTabGuideExitGuideIdList(boolean z);

    String getTabName();

    boolean isCustomCrashInfoOpen();

    boolean isSearchScreenshotBubbleMobOpen();

    void onTabGuideRequestStart(FragmentActivity fragmentActivity);

    void onTabGuideRequestSuccess(FragmentActivity fragmentActivity, GuideIconInfo guideIconInfo, String str, String str2);
}
