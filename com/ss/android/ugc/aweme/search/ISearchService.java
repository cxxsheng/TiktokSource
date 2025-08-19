package com.ss.android.ugc.aweme.search;

import X.AbstractC1023460cdB;
import X.C0Y0O;
import X.C0Y1Q;
import X.C0YG3;
import X.C1060930dbc;
import X.C1191020gzR;
import X.C1191080gzX;
import X.C1191630h0Q;
import X.C1200960hFT;
import X.C1430510nDi;
import X.C1DNK;
import X.InterfaceC1070720drP;
import X.InterfaceC1072010dtU;
import X.InterfaceC1075960dzr;
import X.InterfaceC1167330gNE;
import X.InterfaceC1169670gR0;
import X.InterfaceC1189660gxF;
import X.InterfaceC1191280gzr;
import X.InterfaceC1191300gzt;
import X.InterfaceC1191310gzu;
import X.InterfaceC1210770hVI;
import X.InterfaceC1220510hl0;
import X.InterfaceC1296560jjf;
import X.InterfaceC1351250l9s;
import X.InterfaceC1351340lA1;
import X.InterfaceC1655880t5D;
import X.InterfaceC1894300zHl;
import X.InterfaceC20711315uO;
import X.InterfaceC2258751DMg;
import X.InterfaceC2359801HIx;
import X.InterfaceC714370RtQ;
import X.InterfaceC872060Y2v;
import X.InterfaceC878110YQc;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.search.episode.IEpisodeProvider;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchPoiResultDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SearchRunInfoCache;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.search.op.api.ISearchInitService;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import com.ss.android.ugc.aweme.search.op.api.ISearchSettings;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.ss.android.ugc.aweme.service.ISearchRouteService;
import com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService;
import com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.views.MentionTextView;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface ISearchService extends ISearchServiceAttendant {
    public static final Companion LIZ = Companion.LIZ;

    void A(ViewGroup viewGroup, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    void B(Aweme aweme, String str);

    void C();

    SearchPartShowService D();

    String E();

    C0Y0O F();

    boolean G(Aweme aweme);

    void H(Object obj);

    List<Class<? extends IDLXBridgeMethod>> I();

    boolean J();

    String K(int i);

    void L(C1191020gzR c1191020gzR);

    void LIZ();

    InterfaceC1351340lA1 LIZIZ();

    void LIZJ(DMTJsBridge dMTJsBridge, WeakReference<Context> weakReference);

    void LJJIII(Aweme aweme, String str);

    void LJLJLLL(long j, long j2);

    void LJLL(FragmentActivity fragmentActivity);

    void LJLLI(Aweme aweme, Context context, String str, View view, Boolean bool);

    boolean LJLLILLLL();

    boolean LJLLJ(Activity activity);

    void LJLLL(String str, String str2, Map<String, ? extends Object> map);

    boolean LJLLLL(Aweme aweme);

    boolean LJLLLLLL(Aweme aweme);

    boolean LJLZ(FragmentActivity fragmentActivity, View view, Aweme aweme, String str, HandleProfileCardClick4aiTab handleProfileCardClick4aiTab);

    ISearchAiOriginalPageRouterService LJZ();

    ISearchGuessTouchPrefetchHelper LJZI();

    LegoTask LJZL();

    InterfaceC1070720drP LL();

    int LLD(boolean z);

    void LLF();

    ISearchXProvider LLFF();

    void LLFFF(ViewGroup viewGroup, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    void LLFII(boolean z);

    void LLFZ(int i, String str, String str2, String str3, String str4);

    ISearchAiRouterService LLI();

    HashMap<String, ArrayList<Comment>> LLIFFJFJJ();

    boolean LLII();

    SmartRoute LLIIII(Context context, Uri uri);

    SearchEnterParam LLIIIILZ();

    void LLIIIJ();

    C1430510nDi LLIIIL(Uri uri);

    InterfaceC20711315uO LLIIIZ();

    void LLIIJI(View view, View view2);

    void LLIIJLIL(FragmentActivity fragmentActivity, Object obj, Map<String, String> map);

    void LLIIL();

    void LLIILII(String str);

    void LLIILZL(Aweme aweme, boolean z, String str);

    void LLIIZ(WeakReference<Activity> weakReference);

    InterfaceC1351250l9s LLIL(AbstractC1023460cdB<?, ?> abstractC1023460cdB);

    void LLILII(long j);

    ISearchInterDataPrefetchHelper LLILIL();

    void LLILL(String str, Map<String, ? extends Set<String>> map, boolean z);

    Bitmap LLILLIZIL();

    InterfaceC1210770hVI LLILLJJLI();

    boolean LLILLL(String str);

    InterfaceC1220510hl0 LLILZ();

    Float LLILZIL(String str);

    void LLILZLL(int i, View view);

    void LLIZ(Context context, VisualTextSearchEnterParams visualTextSearchEnterParams, Bitmap bitmap);

    FrameLayout LLIZLLLIL(Context context);

    IHeaderViewDependency LLJ(Fragment fragment, Comment comment);

    JSONArray LLJI();

    void LLJIJIL();

    List<QUIModule> LLJILJIL(Aweme aweme);

    InterfaceC1169670gR0 LLJILJILJ();

    int LLJILLL(Aweme aweme);

    InterfaceC2258751DMg LLJJ(Context context, ChooseMusicFragment chooseMusicFragment);

    void LLJJI(Context context, CharSequence charSequence, List<? extends TextExtraStruct> list, Map<String, String> map);

    boolean LLJJIII();

    void LLJJIJI(String str, boolean z);

    void LLJJIJIIJIL(String str);

    String LLJJIJIL();

    boolean LLJJJ();

    boolean LLJJJIL(String str);

    void LLJJJJ(SearchResultParam searchResultParam);

    Fragment LLJJJJJIL(C1191080gzX c1191080gzX);

    void LLJJJJLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment);

    boolean LLJJL();

    Class<? extends CommonPageFragment> LLJJLIIIJLLLLLLLZ();

    void LLJL(List<String> list);

    String LLJLIL(int i);

    boolean LLJLILLLLZIIL();

    void LLJLL(String str);

    void LLJLLIL(String str);

    boolean LLJLLL(Activity activity);

    void LLJZ(int i, String str, View view);

    void LLJZIJLIL(Context context, CharSequence charSequence, List<? extends TextExtraStruct> list, boolean z, Map<String, String> map);

    void LLL(Comment comment, Function1<? super C1060930dbc, Unit> function1);

    ISearchLiveStatusPrefetchHelper LLLF();

    boolean LLLFF();

    boolean LLLFFI();

    IJavaMethod LLLFZ(IESJsBridge iESJsBridge);

    String LLLI();

    ISearchMobEventService LLLII();

    boolean LLLIIII();

    InterfaceC1351250l9s LLLIIIIL(AbstractC1023460cdB<?, ?> abstractC1023460cdB);

    Intent LLLIIIL(Context context, Uri uri);

    void LLLIIL(C1200960hFT c1200960hFT);

    void LLLIILIL();

    void LLLIL(Fragment fragment, long j, long j2);

    void LLLILZ(float f, String str);

    List<Aweme> LLLILZJ(int i);

    void LLLILZLLLI(ContextProviderFactory contextProviderFactory, JSONObject jSONObject);

    InterfaceC872060Y2v LLLIZZ();

    boolean LLLJ(String str);

    InterfaceC1191300gzt LLLJIL(Context context);

    void LLLJL(Object obj);

    void LLLL(VideoItemParams videoItemParams);

    void LLLLII(int i, List<? extends Aweme> list);

    void LLLLIIIILLL(VideoItemParams videoItemParams);

    void LLLLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment);

    void LLLLIILL();

    String LLLLIILLL();

    List<QUIModule> LLLLIL(Aweme aweme);

    void LLLLILI();

    IJavaMethod LLLLJ(IESJsBridge iESJsBridge);

    String LLLLJI(Context context, User user);

    int LLLLL(String str);

    String[] LLLLLIL();

    Observable LLLLLILLIL();

    boolean LLLLLJIL();

    void LLLLLJLJLL(Context context, VisualSearchParams visualSearchParams, Bitmap bitmap);

    ISearchRouteService LLLLLL();

    void LLLLLLIL(Map<String, String> map);

    void LLLLLLJ(Aweme aweme, ItemMobParam itemMobParam);

    void LLLLLLL(FragmentActivity fragmentActivity, SmartRoute smartRoute);

    void LLLLLLLLL(Bitmap bitmap, Function2<? super Boolean, ? super Boolean, Unit> function2);

    void LLLLLLLLLL(FragmentActivity fragmentActivity, Object obj);

    InterfaceC1655880t5D LLLLLLLZIL();

    void LLLLLLZ(Context context, Aweme aweme, String str, String str2);

    String LLLLLLZZ(Aweme aweme);

    SearchResultParam LLLLLZ(Context context, String str);

    InterfaceC1167330gNE LLLLLZIL();

    C0YG3 LLLLLZL();

    Runnable LLLLZ(SearchEnterParam searchEnterParam);

    ISearchGoldService LLLLZI();

    void LLLLZIL(Aweme aweme);

    boolean LLLLZLL();

    void LLLLZLLIL(Aweme aweme, String str);

    void LLLLZLLLI();

    ISearchResultStatistics LLLZ();

    boolean LLLZI(String str);

    void LLLZIIL(Activity activity, SearchResultParam searchResultParam);

    void LLLZIL(Aweme aweme);

    boolean LLLZL(Challenge challenge, TextExtraStruct textExtraStruct);

    boolean LLLZLL();

    Aweme LLLZLZ(Object obj);

    AbstractPreloadForecastContext LLLZZ(String str, String str2, String str3, String str4, String str5);

    void LLLZZIL(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, Map map);

    ISearchPoiResultDataPrefetchHelper LLZ();

    boolean LLZIL(Aweme aweme, String str);

    ISearchExperimentService LLZILL();

    Map<String, String> LLZL(Context context, Aweme aweme);

    InterfaceC1894300zHl LLZLI();

    void LLZLL(ViewGroup viewGroup, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    void LLZLLIL();

    View LLZLLLL();

    Task LLZZ(Aweme aweme, String str);

    InterfaceC878110YQc LLZZJLIL();

    void LLZZLLIL(int i);

    BaseComponentGroup<? extends ViewModel> LLZZZIL();

    void LLZZZZ(ViewGroup viewGroup, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    InterfaceC1072010dtU M();

    boolean N(MotionEvent motionEvent, View view, Aweme aweme, String str, String str2, boolean z, boolean z2, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Unit> function5);

    void O(Context context, MentionTextView mentionTextView, Aweme aweme, String str);

    void P(String str);

    WeakReference<Activity> Q();

    void R(String str);

    C1DNK S(SearchChooseMusicExtraInfo searchChooseMusicExtraInfo);

    boolean T();

    IEpisodeProvider U(IEpisodeProvider.EpisodeType episodeType);

    IBridgeMethod V(ContextProviderFactory contextProviderFactory);

    boolean W(String str);

    void X(Activity activity, InterfaceC714370RtQ interfaceC714370RtQ);

    IJavaMethod Y(IESJsBridge iESJsBridge);

    long Z(QContext qContext);

    void a(Activity activity, InterfaceC714370RtQ interfaceC714370RtQ);

    void a0(String str);

    boolean b(Context context);

    void c(int i, int i2);

    JSONObject coverSearchHistoryData(JSONObject jSONObject);

    boolean d(String str);

    InterfaceC1075960dzr e(FragmentActivity fragmentActivity);

    void f(String str, String str2);

    IVisualSearchService g();

    InterfaceC1191280gzr getExperimentApi();

    JSONObject getSearchHistoryData(JSONObject jSONObject);

    String getSearchId(String str);

    String getSearchSessionId();

    ISearchJson h();

    void i();

    ISearchInitService initService();

    InterfaceC2359801HIx j();

    ISearchTvSelectionService k();

    C0Y1Q l();

    ISearchLegacyService legacyService();

    View m(int i, ViewGroup viewGroup);

    String n();

    <T> T niceSearch(SearchServiceToken searchServiceToken, AbstractSearchRequest<T> abstractSearchRequest);

    void o(ItemMobParam itemMobParam, Aweme aweme, boolean z);

    boolean onInterceptRoute(Context context, RouteIntent routeIntent);

    void p(Exception exc);

    void q(Context context, JSONObject jSONObject);

    ItemMobParam r();

    InterfaceC1296560jjf s(InterfaceC1191310gzu interfaceC1191310gzu);

    void sendEnterPersonalDetailForAddFriend(int i, String str, int i2, String str2, String str3, String str4, String str5, Boolean bool);

    void sendFollowEvent(C1191630h0Q c1191630h0Q);

    ISearchSettings settingsService();

    InterfaceC1189660gxF t();

    void u(Context context, User user, String str, Bundle bundle);

    List<IBridgeMethod> v(ContextProviderFactory contextProviderFactory);

    String w();

    boolean x(Aweme aweme);

    void y(String str);

    ISearchCaptionHelper z();

    /* renamed from: com.ss.android.ugc.aweme.search.ISearchService$-CC, reason: invalid class name */
    /* loaded from: classes15.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ISearchService.LIZ;
        }

        @JvmStatic
        public static ISearchService getOrDefault() {
            Companion companion = ISearchService.LIZ;
            companion.getClass();
            return Companion.LIZ(companion);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class HandleProfileCardClick4aiTab {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HandleProfileCardClick4aiTab[] $VALUES;
        public static final HandleProfileCardClick4aiTab COLLECT;
        public static final HandleProfileCardClick4aiTab FIRE_FOX;
        public static final HandleProfileCardClick4aiTab POST;
        public static final HandleProfileCardClick4aiTab RECOMMEND;
        public static final HandleProfileCardClick4aiTab STORY;

        public static EnumEntries<HandleProfileCardClick4aiTab> getEntries() {
            return $ENTRIES;
        }

        public static HandleProfileCardClick4aiTab[] values() {
            return (HandleProfileCardClick4aiTab[]) $VALUES.clone();
        }

        static {
            HandleProfileCardClick4aiTab handleProfileCardClick4aiTab = new HandleProfileCardClick4aiTab("POST", 0);
            POST = handleProfileCardClick4aiTab;
            HandleProfileCardClick4aiTab handleProfileCardClick4aiTab2 = new HandleProfileCardClick4aiTab("STORY", 1);
            STORY = handleProfileCardClick4aiTab2;
            HandleProfileCardClick4aiTab handleProfileCardClick4aiTab3 = new HandleProfileCardClick4aiTab("RECOMMEND", 2);
            RECOMMEND = handleProfileCardClick4aiTab3;
            HandleProfileCardClick4aiTab handleProfileCardClick4aiTab4 = new HandleProfileCardClick4aiTab("COLLECT", 3);
            COLLECT = handleProfileCardClick4aiTab4;
            HandleProfileCardClick4aiTab handleProfileCardClick4aiTab5 = new HandleProfileCardClick4aiTab("FIRE_FOX", 4);
            FIRE_FOX = handleProfileCardClick4aiTab5;
            HandleProfileCardClick4aiTab[] handleProfileCardClick4aiTabArr = {handleProfileCardClick4aiTab, handleProfileCardClick4aiTab2, handleProfileCardClick4aiTab3, handleProfileCardClick4aiTab4, handleProfileCardClick4aiTab5};
            $VALUES = handleProfileCardClick4aiTabArr;
            $ENTRIES = EnumEntriesKt.enumEntries(handleProfileCardClick4aiTabArr);
        }

        public static HandleProfileCardClick4aiTab valueOf(String str) {
            return (HandleProfileCardClick4aiTab) Enum.valueOf(HandleProfileCardClick4aiTab.class, str);
        }

        public HandleProfileCardClick4aiTab(String str, int i) {
        }
    }

    /* loaded from: classes44.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DownGradeSearchService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(112));
        public static ISearchService LIZJ;
        public static volatile int LIZLLL;

        public static ISearchService LIZIZ() {
            ISearchService iSearchService;
            if (SearchRunInfoCache.LIZIZ() && (iSearchService = LIZJ) != null) {
                return iSearchService;
            }
            ISearchService iSearchService2 = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
            if (SearchRunInfoCache.LIZIZ() && iSearchService2 != null) {
                LIZJ = iSearchService2;
            }
            return iSearchService2;
        }

        public static boolean LIZJ() {
            if (SearchRunInfoCache.LIZIZ() && LIZJ != null) {
                return true;
            }
            return ServiceManagerExt.isReady("com.ss.android.ugc.aweme.search_lite_plugin");
        }

        public static void LIZLLL(final Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ISearchService iSearchServiceLIZIZ = LIZIZ();
            if (iSearchServiceLIZIZ != null) {
                block.invoke(iSearchServiceLIZIZ);
            } else {
                LIZLLL++;
                ServiceManagerExt.registerPluginInitializer("com.ss.android.ugc.aweme.search_lite_plugin", new IPluginInitializer() { // from class: X.1CuX
                    @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer
                    public final void init() {
                        int i = ISearchService.Companion.LIZLLL;
                        ISearchService.Companion companion = ISearchService.Companion.LIZ;
                        ISearchService.Companion.LIZLLL = i - 1;
                        block.invoke(ISearchService.Companion.LIZ(ISearchService.Companion.LIZ));
                        if (ISearchService.Companion.LIZLLL == 0) {
                            ServiceManagerExt.unregisterPluginInitializer("com.ss.android.ugc.aweme.search_lite_plugin");
                        }
                    }
                });
            }
        }

        public static ISearchService LIZ(Companion companion) {
            companion.getClass();
            DownGradeSearchService defaultValue = LIZIZ.getValue();
            companion.getClass();
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            if (SearchRunInfoCache.LIZIZ()) {
                ISearchService iSearchService = LIZJ;
                if (iSearchService == null) {
                    ISearchService iSearchServiceLIZIZ = LIZIZ();
                    if (iSearchServiceLIZIZ != null) {
                        return iSearchServiceLIZIZ;
                    }
                    return defaultValue;
                }
                return iSearchService;
            }
            return (ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, defaultValue);
        }
    }
}
