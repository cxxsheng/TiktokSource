package com.ss.android.ugc.aweme.search;

import X.AbstractC1023460cdB;
import X.C013J;
import X.C0Y0O;
import X.C0Y1Q;
import X.C0YG3;
import X.C1060930dbc;
import X.C1070730drQ;
import X.C1169680gR1;
import X.C1191020gzR;
import X.C1191080gzX;
import X.C1191400h03;
import X.C1191630h0Q;
import X.C1200960hFT;
import X.C1430510nDi;
import X.C1DNK;
import X.C878090YQa;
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
import X.InterfaceC1333260kgr;
import X.InterfaceC1351250l9s;
import X.InterfaceC1351340lA1;
import X.InterfaceC1655880t5D;
import X.InterfaceC1894300zHl;
import X.InterfaceC20711315uO;
import X.InterfaceC2258751DMg;
import X.InterfaceC2359801HIx;
import X.InterfaceC411160FxX;
import X.InterfaceC714370RtQ;
import X.InterfaceC872060Y2v;
import X.InterfaceC878110YQc;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.agilelogger.ALog;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService;
import com.ss.android.ugc.aweme.search.ai.router.SearchAiRouterInterceptor;
import com.ss.android.ugc.aweme.search.ai.router.SearchOriginalPageRouterInterceptor;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.search.episode.IEpisodeProvider;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchPoiResultDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.interceptor.SearchInterceptor;
import com.ss.android.ugc.aweme.search.interceptor.SearchSwitchTabInterceptor;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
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
import com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class DownGradeSearchService implements ISearchService {
    public final C1169680gR1 LIZIZ = new InterfaceC1169670gR0() { // from class: X.0gR1
        @Override // X.InterfaceC1169670gR0
        public final boolean LIZ(SearchEnterParam searchEnterParam, String str) {
            Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
            return false;
        }

        @Override // X.InterfaceC1169670gR0
        public final void cancel() {
        }

        {
            new MutableLiveData();
        }
    };
    public final C1070730drQ LIZJ = new InterfaceC1070720drP() { // from class: X.0drQ
        @Override // X.InterfaceC1070720drP
        public final void LIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    };

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void A(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void B(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void C() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchPartShowService D() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String E() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean G(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void H(Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean J() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String K(int i) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void L(C1191020gzR startParam) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZJ(DMTJsBridge dmtJsBridge, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final AbstractC1023460cdB<?, ?> LIZLLL(InterfaceC411160FxX dataFetcher, List<? extends Aweme> awemes, boolean z) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final int LJ(DynamicPatch dynamicPatch) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final InterfaceC1333260kgr LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJJIII(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLJLLL(long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLL(FragmentActivity fragmentActivity) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLI(Aweme aweme, Context context, String str, View view, Boolean bool) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLJ(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLL(String path, String key, Map<String, ? extends Object> requestParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLL(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLLLL(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLZ(FragmentActivity fragmentActivity, View view, Aweme aweme, String str, ISearchService.HandleProfileCardClick4aiTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiOriginalPageRouterService LJZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGuessTouchPrefetchHelper LJZI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLD(boolean z) {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLF() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFFF(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFII(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFZ(int i, String status, String str, String awemeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiRouterService LLI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchEnterParam LLIIIILZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1430510nDi LLIIIL(Uri uri) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC20711315uO LLIIIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJI(View view, View view2) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJLIL(FragmentActivity fragmentActivity, Object obj, Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILII(String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILZL(Aweme aweme, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIZ(WeakReference<Activity> weakReference) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILII(long j) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInterDataPrefetchHelper LLILIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILL(String str, Map<String, ? extends Set<String>> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Bitmap LLILLIZIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLILLL(String searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Float LLILZIL(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILZLL(int i, View view) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIZ(Context context, VisualTextSearchEnterParams enterParams, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final FrameLayout LLIZLLLIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IHeaderViewDependency LLJ(Fragment fragment, Comment comment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONArray LLJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLJILJIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLJILLL(Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2258751DMg LLJJ(Context context, ChooseMusicFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJI(Context context, CharSequence text, List<? extends TextExtraStruct> structs, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJIII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJI(String tagId, boolean z) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJIIJIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJJIJIL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJIL(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJ(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Fragment LLJJJJJIL(C1191080gzX enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Class<? extends CommonPageFragment> LLJJLIIIJLLLLLLLZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJL(List<String> aidList) {
        Intrinsics.checkNotNullParameter(aidList, "aidList");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJLIL(int i) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLILLLLZIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLL(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLLIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZ(int i, String str, View view) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZIJLIL(Context context, CharSequence text, List<? extends TextExtraStruct> structs, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLL(Comment comment, Function1<? super C1060930dbc, Unit> callback) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLiveStatusPrefetchHelper LLLF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFFI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLFZ(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLI() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLIIII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIIL(C1200960hFT params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIILIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIL(Fragment fragment, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZ(float f, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Aweme> LLLILZJ(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZLLLI(ContextProviderFactory contextProviderFactory, JSONObject params) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC872060Y2v LLLIZZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLJ(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191300gzt LLLJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLJL(Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLII(int i, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIIILLL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIILL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLIILLL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLLLIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLILI() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLLJ(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLJI(Context context, User user) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLLLL(String str) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String[] LLLLLIL() {
        return new String[0];
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Observable LLLLLILLIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLLJIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLJLJLL(Context activity, VisualSearchParams params, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLIL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLJ(Aweme aweme, ItemMobParam itemMobParam) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLL(FragmentActivity fragmentActivity, SmartRoute smartRoute) {
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLLL(FragmentActivity context, Object videoItemParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLZ(Context context, Aweme aweme, String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLLLZZ(Aweme aweme) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchResultParam LLLLLZ(Context context, String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1167330gNE LLLLLZIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0YG3 LLLLLZL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Runnable LLLLZ(SearchEnterParam searchEnterParam) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZIL(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLZLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLIL(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLLI() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIIL(Activity activity, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIL(Aweme consumeAweme) {
        Intrinsics.checkNotNullParameter(consumeAweme, "consumeAweme");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZL(Challenge challenge, TextExtraStruct textExtraStruct) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Aweme LLLZLZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final AbstractPreloadForecastContext LLLZZ(String keyword, String searchSource, String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZZIL(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, Map map) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchPoiResultDataPrefetchHelper LLZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLZIL(Aweme aweme, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLL(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View LLZLLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Task LLZZ(Aweme aweme, String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZLLIL(int i) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZZZ(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1072010dtU M() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean N(MotionEvent motionEvent, View v, Aweme aweme, String str, String str2, boolean z, boolean z2, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Unit> onSearchClick) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void O(Context context, MentionTextView mentionTextView, Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void P(String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final WeakReference<Activity> Q() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void R(String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1DNK S(SearchChooseMusicExtraInfo extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean T() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean W(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void X(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod Y(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final long Z(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a0(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean b(Context context) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void c(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1075960dzr e(FragmentActivity fragmentActivity) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void f(String predictId, String cancelReason) {
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IVisualSearchService g() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchId(String str) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchSessionId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void i() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchTvSelectionService k() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y1Q l() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String n() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final <T> T niceSearch(SearchServiceToken token, AbstractSearchRequest<T> request) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void o(ItemMobParam itemMobParam, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void p(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void q(Context context, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ItemMobParam r() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1296560jjf s(InterfaceC1191310gzu componentContext) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendFollowEvent(C1191630h0Q searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1189660gxF t() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void u(Context context, User user, String str, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String w() {
        return "off";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean x(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void y(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLILLLL() {
        return C013J.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1070720drP LL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1169670gR0 LLJILJILJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y0O F() {
        return new C0Y0O() { // from class: X.0Y0N
            @Override // X.C0Y0O
            public final Map<String, String> LIZIZ(Activity activity, String eventName, ParamsBundle paramsBundle) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                return new LinkedHashMap();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Class<? extends IDLXBridgeMethod>> I() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351340lA1 LIZIZ() {
        return new InterfaceC1351340lA1() { // from class: X.0h08
            @Override // X.InterfaceC1351340lA1
            public final void LIZ() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final LegoTask LJZL() {
        return new LegoTask() { // from class: com.ss.android.ugc.aweme.search.DownGradeSearchService$provideSyncPrivacySearchTask$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.MAIN;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchXProvider LLFF() {
        return new ISearchXProvider() { // from class: X.0gzw
            @Override // com.ss.android.ugc.aweme.search.ISearchXProvider
            public final List<AbstractC1559250qZM> getBehaviorWrappers(ContextProviderFactory contextProviderFactory) {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.ss.android.ugc.aweme.search.ISearchXProvider
            public final List<Behavior> getBehaviors(ContextProviderFactory contextProviderFactory) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final HashMap<String, ArrayList<Comment>> LLIFFJFJJ() {
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1210770hVI LLILLJJLI() {
        return new InterfaceC1210770hVI() { // from class: X.0Jd0
            @Override // X.InterfaceC1210770hVI
            public final void LIZ(FragmentActivity activity, C0KK2 config, Map map, Map map2, Map map3) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC1210770hVI
            public final void LIZIZ(FragmentActivity activity, String effectID) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(effectID, "effectID");
            }

            @Override // X.InterfaceC1210770hVI
            public final void LIZJ(FragmentActivity activity, Bitmap inputImageBitmap, String effectID, boolean z, long j, C1210630hV4 callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(inputImageBitmap, "inputImageBitmap");
                Intrinsics.checkNotNullParameter(effectID, "effectID");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // X.InterfaceC1210770hVI
            public final void LIZLLL(FragmentActivity activity, String scene, String videoPath, Map map, Map map2, Map map3) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(videoPath, "videoPath");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1220510hl0 LLILZ() {
        return new InterfaceC1220510hl0() { // from class: X.0h02
            @Override // X.InterfaceC1220510hl0
            public final void LIZ(Aweme aweme, String enterFrom, String reactId) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(reactId, "reactId");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchMobEventService LLLII() {
        return new ISearchMobEventService() { // from class: X.0gyM
            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobClickTickerIconEntrance(Aweme aweme, String str, String str2, Fragment fragment) {
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobGeneralEvent(String eventName, AbstractC20793016Ib<?> originEvent, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(originEvent, "originEvent");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobShowTickerIconEntrance(Aweme aweme, String str, Fragment fragment) {
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobTrendingShow(int i, String wordsSource, String searchPosition, String enterGroupId, String str, String str2, String str3, Map<String, String> map, Fragment fragment) {
                Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
                Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
                Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobTrendingShowMasked(int i, String wordsSource, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
                Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
                Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
                Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobTrendingWordsClick(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
                Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
                Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
                Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobTrendingWordsShow(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
                Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
                Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
                Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void mobTrendingWordsShowMasked(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
                Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
                Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
                Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void onSearchEntranceShow(String str, Aweme aweme, Map<String, String> map) {
            }

            @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
            public final void searchEtPasteText(String enterFrom, String actionType, String str, String str2) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchRouteService LLLLLL() {
        return new ISearchRouteService() { // from class: X.0gg9
            @Override // com.ss.android.ugc.aweme.service.ISearchRouteService
            public final String appendClientEngineExtra(String str, Aweme aweme) {
                return str;
            }

            @Override // com.ss.android.ugc.aweme.service.ISearchRouteService
            public final String appendSeriesInfo(String str, SearchEnterParam searchEnterParam) {
                return str;
            }

            @Override // com.ss.android.ugc.aweme.service.ISearchRouteService
            public final String getSeriesInfo(String str) {
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1655880t5D LLLLLLLZIL() {
        return new InterfaceC1655880t5D() { // from class: X.0gzx
            @Override // X.InterfaceC1655880t5D
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC1655880t5D
            public final void LIZIZ(ViewGroup viewGroup, View view, Aweme aweme, String str, InterfaceC867220XtN interfaceC867220XtN) {
            }

            @Override // X.InterfaceC1655880t5D
            public final void LIZJ(String str, LinkedHashMap<String, String> linkedHashMap) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGoldService LLLLZI() {
        return new ISearchGoldService() { // from class: X.0gM9
            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final String getGoldTaskTypeParam() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final String getGoldTypeMobParam(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return "";
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final C1166630gM6 getSearchTaskModel() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final boolean hasSearchCoinTask(SearchResultParam searchResultParam, String str, String str2) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final void initSearchGoldBusiness(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final boolean isRepeatSearch(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final boolean isShowCoinIcon(String source, Boolean bool, String str, String str2) {
                Intrinsics.checkNotNullParameter(source, "source");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final boolean isShowing(FragmentActivity fragmentActivity) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final void registerCoinTaskRequestCallback(Function1<? super JSONObject, Unit> action, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final boolean toolABShowEntrance() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final void waitSearchTaskModel(InterfaceC1166690gMC<C1166630gM6> onDoneListener) {
                Intrinsics.checkNotNullParameter(onDoneListener, "onDoneListener");
            }

            @Override // com.ss.android.ugc.aweme.service.lite.ISearchGoldService
            public final ISearchTaskTipsPopupWindow initButtonTipsPopupWindow(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return new ISearchTaskTipsPopupWindow() { // from class: X.0gMD
                    @Override // com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow
                    public final void LIZ(String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                    }

                    @Override // com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow
                    public final void LIZIZ(View view, int i, int i2, int i3) {
                    }

                    @Override // com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow
                    public final void dismiss() {
                    }

                    @Override // com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow
                    public final View getRootView() {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow
                    public final boolean isShowing() {
                        return true;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchResultStatistics LLLZ() {
        return new ISearchResultStatistics() { // from class: X.0gzz
            @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
            public final void sendFollowEvent(C1191630h0Q params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
            public final void sendMusicFavouriteEvent(C1191480h0B c1191480h0B) {
                Intrinsics.checkNotNullParameter(null, "params");
            }

            @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
            public final void sendVideoPlayEvent(C1191620h0P params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchExperimentService LLZILL() {
        return new ISearchExperimentService() { // from class: X.0h09
            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean canLynxPreloadLayoutAsync() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final int doubleColumnExperienceOptimize() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean enableSearchGsTouchPrefetchV2() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean feedAiAutoOpenKeyboard() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean feedAiInsertSummaryCard() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean feedAiPrefetchRSData() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean feedAiSevenSplitScreenStyle() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isCommentParagraphComponentEnable() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isScanIconNewStyleOpen() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isSearchAddGeneralMobForVideo() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isSearchAmbientRefactorEnable() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isSearchIconOpen() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isThemeSettingOpen() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isVisualSearchBmpPreviewOptOpen() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean isVisualSearchEntranceOptOpen() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService
            public final boolean showFeedAISearchEntrance(String str) {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1894300zHl LLZLI() {
        return new InterfaceC1894300zHl() { // from class: X.0hly
            @Override // X.InterfaceC1894300zHl
            public final void LIZ(Context context, ImageView imageView) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(imageView, "imageView");
            }

            @Override // X.InterfaceC1894300zHl
            public final void LIZIZ(Context context, ImageView imageView, C1893200zFz imageConfig) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
            }

            @Override // X.InterfaceC1894300zHl
            public final void LIZLLL(ImageView imageView, C1893210zG0 imageCommand) {
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                Intrinsics.checkNotNullParameter(imageCommand, "imageCommand");
            }

            @Override // X.InterfaceC1894300zHl
            public final ImageView LIZJ(int i, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ImageView(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC878110YQc LLZZJLIL() {
        return new C878090YQa();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final BaseComponentGroup<? extends ViewModel> LLZZZIL() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0h04
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191280gzr getExperimentApi() {
        return new InterfaceC1191280gzr() { // from class: X.0h07
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchJson h() {
        return new ISearchJson() { // from class: X.0h22
            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final Type buildGenericArrayType(Type componentType) {
                Intrinsics.checkNotNullParameter(componentType, "componentType");
                return componentType;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final Type buildParameterizedType(Type rawType, Type... actualTypes) {
                Intrinsics.checkNotNullParameter(rawType, "rawType");
                Intrinsics.checkNotNullParameter(actualTypes, "actualTypes");
                return rawType;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final <T> T fromJson(Object obj, Type type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final String toJson(Object obj) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final JSONArray jsonArray(String str) {
                if (str != null) {
                    try {
                        return new JSONArray(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.api.is", "jar", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return new JSONArray();
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final JSONObject jsonObject(String str) {
                if (str != null) {
                    try {
                        return new JSONObject(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.api.is", "job", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return new JSONObject();
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final <T> ArrayList<T> fromJsonAsArrayList(Object obj, Type actualType) {
                Intrinsics.checkNotNullParameter(actualType, "actualType");
                return new ArrayList<>();
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final JSONObject anyToJsonObject(Object obj, Gson gson) {
                if (obj != null) {
                    try {
                        if (gson != null) {
                            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gson, obj);
                            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                            return jSONObjectAnyToJSONObject;
                        }
                        JSONObject jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(obj);
                        Intrinsics.checkNotNull(jSONObjectAnyToJSONObject2);
                        return jSONObjectAnyToJSONObject2;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.api.is", "anyToJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return new JSONObject();
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
            public final JSONObject put(JSONObject jSONObject, String str, Object obj) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (str == null) {
                    return jSONObject;
                }
                try {
                    jSONObject.put(str, obj);
                    return jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.api.is", "pu", "java/lang/Throwable", ProfileManager.VERSION);
                    return jSONObject;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInitService initService() {
        return new ISearchInitService() { // from class: X.0h01
            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchInitService
            public final void initSettings(JsonObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2359801HIx j() {
        InterfaceC2359801HIx.LIZ.getClass();
        return C1191400h03.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLegacyService legacyService() {
        return new ISearchLegacyService() { // from class: X.0gzv
            @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
            public final void bindHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder, List<HotSearchItem> list) {
            }

            @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
            public final RecyclerView.ViewHolder createHotSearchImageViewHolder(ViewGroup viewGroup, String str, InterfaceC1320880kMt interfaceC1320880kMt, LifecycleOwner lifecycleOwner) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
            public final boolean isHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
            public final InterfaceC1351310l9y getItemListChangeViewRefHolder() {
                return new InterfaceC1351310l9y() { // from class: X.0h00
                    @Override // X.InterfaceC1351310l9y
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1351310l9y
                    public final void LIZIZ(Aweme aweme, String enterFrom) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchSettings settingsService() {
        return new ISearchSettings() { // from class: X.02Tu
            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final boolean getBoolean(String str, boolean z) {
                return z;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final double getDouble(String str, double d) {
                return d;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final float getFloat(String str, float f) {
                return f;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final int getInt(String str, int i) {
                return i;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final long getLong(String str, long j) {
                return j;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final Object getRawData(String str) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final String getString(String str, String str2) {
                return str2;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final <T> T getValue(String str, Type type, T t2) {
                Intrinsics.checkNotNullParameter(type, "type");
                return t2;
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final void register(InterfaceC636602Tp listener, boolean z) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final void unregister(InterfaceC636602Tp listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.ss.android.ugc.aweme.search.op.api.ISearchSettings
            public final <T> InterfaceC637002Tt<T> buildItem(final String key, final T t2, Type type, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(t2, "default");
                Intrinsics.checkNotNullParameter(type, "type");
                return new InterfaceC637002Tt<T>(key, t2) { // from class: X.02Tv
                    public final T LIZ;

                    @Override // X.InterfaceC637002Tt
                    public final T value() {
                        return this.LIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(t2, "default");
                        this.LIZ = t2;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchCaptionHelper z() {
        return new ISearchCaptionHelper() { // from class: X.0h05
            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final long getAutoDismissTime() {
                return 8000L;
            }

            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final boolean isAllowShowNewCaption(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final void mobBubbleHide(Aweme aweme, String str, String disappearReason) {
                Intrinsics.checkNotNullParameter(disappearReason, "disappearReason");
            }

            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final void mobBubbleShow(Aweme aweme, String str) {
            }

            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final void onCaptionClickClose() {
            }

            @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
            public final void saveStateAfterAnimaForAwemeCaption() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLLIL() {
        CrashlyticsWrapper.log("SearchLog", "registerSearchInterceptors");
        SmartRouter.addInterceptor(new SearchInterceptor());
        SmartRouter.addInterceptor(new SearchOriginalPageRouterInterceptor());
        SmartRouter.addInterceptor(new SearchAiRouterInterceptor());
        SmartRouter.addInterceptor(new SearchOriginalPageRouterInterceptor());
        SmartRouter.addInterceptor(new SearchSwitchTabInterceptor());
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLLIIIIL(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        return new InterfaceC1351250l9s() { // from class: X.0LiD
            @Override // X.InterfaceC1351250l9s
            public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
                Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadLatest() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadMore() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean deleteItem(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean deleteItemByUid(String str) {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return -1;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean inOriginState() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean init(Fragment owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isDataEmpty() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isHasMore() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isLoadMoreWhileDelete() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isLoading() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            }

            @Override // X.InterfaceC1351250l9s
            public final void unInit() {
            }

            @Override // X.InterfaceC1351250l9s
            public final Object getViewModel() {
                return new Object();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean d(String str) {
        return TextUtils.equals(str, "general_search");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLIL(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new InterfaceC1351250l9s() { // from class: X.0LiC
            @Override // X.InterfaceC1351250l9s
            public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
                Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadLatest() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean cannotLoadMore() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean deleteItem(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean deleteItemByUid(String str) {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return -1;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean inOriginState() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean init(Fragment owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isDataEmpty() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isHasMore() {
                return true;
            }

            @Override // X.InterfaceC1351250l9s
            public final /* synthetic */ boolean isLoadMoreWhileDelete() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final boolean isLoading() {
                return false;
            }

            @Override // X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            }

            @Override // X.InterfaceC1351250l9s
            public final void unInit() {
            }

            @Override // X.InterfaceC1351250l9s
            public final Object getViewModel() {
                return new Object();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IEpisodeProvider U(IEpisodeProvider.EpisodeType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new IEpisodeProvider() { // from class: X.0h27
            @Override // com.ss.android.ugc.aweme.search.episode.IEpisodeProvider
            public final RecyclerView.LayoutManager LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LinearLayoutManager(context);
            }

            @Override // com.ss.android.ugc.aweme.search.episode.IEpisodeProvider
            public final RecyclerView.ItemDecoration LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new RecyclerView.ItemDecoration() { // from class: X.0h2C
                };
            }

            @Override // com.ss.android.ugc.aweme.search.episode.IEpisodeProvider
            public final RecyclerView.Adapter<?> LIZJ(final Context context, List<EpisodeData> initialData, Function2<? super Integer, ? super EpisodeData, Unit> itemClickListener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(initialData, "initialData");
                Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
                return new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0h29
                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return 0;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        final View view = new View(context);
                        return new RecyclerView.ViewHolder(view) { // from class: X.0h2B
                        };
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IBridgeMethod V(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IBridgeMethod() { // from class: X.0gzy
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "";
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final boolean getNeedCallback() {
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return IBridgeMethod.Access.PUBLIC;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<IBridgeMethod> v(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Map<String, String> LLZL(Context context, Aweme aweme) {
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SmartRoute LLIIII(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new SmartRoute(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Intent LLLIIIL(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new Intent();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLL(Bitmap bitmap, Function2<? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(Boolean.TRUE, Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View m(int i, ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        ALog.d("search", "inflateLayoutFromCache from downgrade service");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), i, root, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
