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
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class SearchServiceDelegate implements ISearchService {
    public static final SearchServiceDelegate LIZIZ = new SearchServiceDelegate();

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void C() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).C();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchPartShowService D() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).D();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String E() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).E();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y0O F() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).F();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Class<? extends IDLXBridgeMethod>> I() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).I();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean J() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZ() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351340lA1 LIZIZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final InterfaceC1333260kgr LJFF() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLILLLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLILLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiOriginalPageRouterService LJZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGuessTouchPrefetchHelper LJZI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJZI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final LegoTask LJZL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJZL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1070720drP LL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLF() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchXProvider LLFF() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiRouterService LLI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final HashMap<String, ArrayList<Comment>> LLIFFJFJJ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIFFJFJJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLII() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchEnterParam LLIIIILZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIILZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIIJ() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC20711315uO LLIIIZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIL() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInterDataPrefetchHelper LLILIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Bitmap LLILLIZIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILLIZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1210770hVI LLILLJJLI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILLJJLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1220510hl0 LLILZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONArray LLJI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJIJIL() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1169670gR0 LLJILJILJ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJILJILJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJIII() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJIII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJJIJIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Class<? extends CommonPageFragment> LLJJLIIIJLLLLLLLZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLILLLLZIIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLILLLLZIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLiveStatusPrefetchHelper LLLF() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFF() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFFI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLFFI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchMobEventService LLLII() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLIIII() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIILIL() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIILIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC872060Y2v LLLIZZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIZZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIILL() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLIILL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLIILLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLIILLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLILI() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLILI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String[] LLLLLIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Observable LLLLLILLIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLILLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLLJIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchRouteService LLLLLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1655880t5D LLLLLLLZIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLLZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1167330gNE LLLLLZIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0YG3 LLLLLZL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLZL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGoldService LLLLZI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLZLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLLI() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZLLLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchResultStatistics LLLZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchPoiResultDataPrefetchHelper LLZ() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchExperimentService LLZILL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1894300zHl LLZLI() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLLIL() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLZLLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View LLZLLLL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZLLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC878110YQc LLZZJLIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final BaseComponentGroup<? extends ViewModel> LLZZZIL() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1072010dtU M() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).M();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final WeakReference<Activity> Q() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).Q();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean T() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).T();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IVisualSearchService g() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).g();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191280gzr getExperimentApi() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).getExperimentApi();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchSessionId() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchSessionId();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchJson h() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).h();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void i() {
        ISearchService.Companion.LIZ(ISearchService.LIZ).i();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInitService initService() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).initService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2359801HIx j() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).j();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y1Q l() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).l();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLegacyService legacyService() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).legacyService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String n() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).n();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ItemMobParam r() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).r();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchSettings settingsService() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).settingsService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1189660gxF t() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).t();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String w() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).w();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchCaptionHelper z() {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).z();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchTvSelectionService k() {
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null) {
            return iSearchServiceLIZIZ.k();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean G(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).G(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void H(Object obj) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).H(obj);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String K(int i) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).K(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void L(C1191020gzR startParam) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        ISearchService.Companion.LIZ(ISearchService.LIZ).L(startParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final int LJ(DynamicPatch dynamicPatch) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJ(dynamicPatch);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLL(FragmentActivity fragmentActivity) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJLL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLJ(Activity activity) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLL(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLLLL(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLLLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLD(boolean z) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLD(z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFII(boolean z) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLFII(z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1430510nDi LLIIIL(Uri uri) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIIL(uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILII(String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIILII(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIZ(WeakReference<Activity> weakReference) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIZ(weakReference);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLIL(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIL(model);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILII(long j) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLILII(j);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLILLL(String searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILLL(searchSource);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Float LLILZIL(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLILZIL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final FrameLayout LLIZLLLIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIZLLLIL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLJILJIL(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJILJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLJILLL(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJILLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJIIJIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJIJIIJIL(aid);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJIL(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJ(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJJ(param);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Fragment LLJJJJJIL(C1191080gzX enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJJJIL(enterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJL(List<String> aidList) {
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJL(aidList);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJLIL(int i) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLIL(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLL(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLL(streamData);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLLIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLLIL(aid);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJLLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLFZ(IESJsBridge iESJsBridge) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLFZ(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLLIIIIL(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIIIL(abstractC1023460cdB);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIIL(C1200960hFT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIL(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Aweme> LLLILZJ(int i) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLILZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLJ(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLJ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191300gzt LLLJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLJIL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLJL(Object obj) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLJL(obj);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLL(VideoItemParams videoItemParams) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIIILLL(VideoItemParams videoItemParams) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLIIIILLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLLLIL(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLLJ(IESJsBridge iESJsBridge) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLJ(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLLLL(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLIL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLIL(map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLLLZZ(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Runnable LLLLZ(SearchEnterParam searchEnterParam) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZ(searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZIL(Aweme aweme) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZI(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIL(Aweme consumeAweme) {
        Intrinsics.checkNotNullParameter(consumeAweme, "consumeAweme");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZIL(consumeAweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Aweme LLLZLZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZLZ(data);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZLLIL(int i) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZLLIL(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void P(String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).P(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void R(String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).R(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1DNK S(SearchChooseMusicExtraInfo extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).S(extraInfo);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IEpisodeProvider U(IEpisodeProvider.EpisodeType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).U(type);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IBridgeMethod V(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).V(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean W(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).W(className);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod Y(IESJsBridge iESJsBridge) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).Y(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final long Z(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).Z(qContext);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a0(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ISearchService.Companion.LIZ(ISearchService.LIZ).a0(v);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean b(Context context) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).b(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).coverSearchHistoryData(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean d(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).d(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1075960dzr e(FragmentActivity fragmentActivity) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).e(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchHistoryData(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchId(String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchId(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void p(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ISearchService.Companion.LIZ(ISearchService.LIZ).p(e);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1296560jjf s(InterfaceC1191310gzu componentContext) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).s(componentContext);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendFollowEvent(C1191630h0Q searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        ISearchService.Companion.LIZ(ISearchService.LIZ).sendFollowEvent(searchParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<IBridgeMethod> v(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).v(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean x(Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).x(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void y(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ISearchService.Companion.LIZ(ISearchService.LIZ).y(action);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void B(Aweme aweme, String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).B(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJJIII(Aweme aweme, String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJJIII(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLJLLL(long j, long j2) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJLJLLL(j, j2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJI(View view, View view2) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIJI(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILZLL(int i, View view) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLILZLL(i, view);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJI(String tagId, boolean z) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJIJI(tagId, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZ(float f, String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLILZ(f, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLII(int i, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLII(i, list);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLJI(Context context, User user) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLJI(context, user);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLJ(Aweme aweme, ItemMobParam itemMobParam) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLJ(aweme, itemMobParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLL(FragmentActivity fragmentActivity, SmartRoute smartRoute) {
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLL(fragmentActivity, smartRoute);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLL(Bitmap bitmap, Function2<? super Boolean, ? super Boolean, Unit> performClick) {
        Intrinsics.checkNotNullParameter(performClick, "performClick");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLLLL(bitmap, performClick);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLIL(Aweme aweme, String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZLLIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIIL(Activity activity, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZIIL(activity, searchResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZL(Challenge challenge, TextExtraStruct textExtraStruct) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZL(challenge, textExtraStruct);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLZIL(Aweme aweme, String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Map<String, String> LLZL(Context context, Aweme aweme) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Task LLZZ(Aweme aweme, String str) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void X(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ISearchService.Companion.LIZ(ISearchService.LIZ).X(activity, listener);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ISearchService.Companion.LIZ(ISearchService.LIZ).a(activity, listener);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void c(int i, int i2) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).c(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View m(int i, ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).m(i, root);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void q(Context context, JSONObject jSONObject) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).q(context, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZJ(DMTJsBridge dmtJsBridge, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LIZJ(dmtJsBridge, contextRef);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SmartRoute LLIIII(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIII(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IHeaderViewDependency LLJ(Fragment fragment, Comment comment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJ(fragment, comment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2258751DMg LLJJ(Context context, ChooseMusicFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJ(context, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLL(Comment comment, Function1<? super C1060930dbc, Unit> callback) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLL(comment, callback);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Intent LLLIIIL(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIIL(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZLLLI(ContextProviderFactory contextProviderFactory, JSONObject params) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLILZLLLI(contextProviderFactory, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLLL(FragmentActivity context, Object videoItemParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLLLLL(context, videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchResultParam LLLLLZ(Context context, String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLZ(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void f(String predictId, String cancelReason) {
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        ISearchService.Companion.LIZ(ISearchService.LIZ).f(predictId, cancelReason);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public <T> T niceSearch(SearchServiceToken token, AbstractSearchRequest<T> request) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        return (T) ISearchService.Companion.LIZ(ISearchService.LIZ).niceSearch(token, request);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).onInterceptRoute(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJLIL(FragmentActivity fragmentActivity, Object obj, Map<String, String> map) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIIJLIL(fragmentActivity, obj, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILZL(Aweme aweme, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIILZL(aweme, z, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILL(String str, Map<String, ? extends Set<String>> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLILL(str, params, false);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZ(int i, String str, View view) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJZ(i, str, view);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIL(Fragment fragment, long j, long j2) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIL(fragment, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZZIL(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, Map map) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZZIL(fragmentActivity, videoItemParams, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void o(ItemMobParam itemMobParam, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        ISearchService.Companion.LIZ(ISearchService.LIZ).o(itemMobParam, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void A(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).A(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final AbstractC1023460cdB<?, ?> LIZLLL(InterfaceC411160FxX dataFetcher, List<? extends Aweme> awemes, boolean z) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LIZLLL(dataFetcher, awemes, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLL(String path, String key, Map<String, ? extends Object> requestParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLL(path, key, requestParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFFF(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLFFF(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIZ(Context context, VisualTextSearchEnterParams enterParams, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLIZ(context, enterParams, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLJLJLL(Context activity, VisualSearchParams params, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLJLJLL(activity, params, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLL(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLZLL(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZZZ(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZZZ(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLZ(Context context, Aweme aweme, String str, String str2) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLLLZ(context, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void O(Context context, MentionTextView mentionTextView, Aweme aweme, String str) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).O(context, mentionTextView, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void u(Context context, User user, String str, Bundle bundle) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).u(context, user, str, bundle);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJI(Context context, CharSequence text, List<? extends TextExtraStruct> structs, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJI(context, text, structs, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLI(Aweme aweme, Context context, String str, View view, Boolean bool) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLI(aweme, context, str, view, bool);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLZ(FragmentActivity fragmentActivity, View view, Aweme aweme, String str, ISearchService.HandleProfileCardClick4aiTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LJLZ(fragmentActivity, view, aweme, str, tab);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFZ(int i, String status, String str, String awemeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLFZ(i, status, str, awemeType, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZIJLIL(Context context, CharSequence text, List<? extends TextExtraStruct> structs, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJZIJLIL(context, text, structs, z, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final AbstractPreloadForecastContext LLLZZ(String keyword, String searchSource, String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZZ(keyword, searchSource, scene, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJJLIIL(i, view, view2, view3, view4, appBarLayout, view5, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
        ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLIIL(i, view, view2, view3, view4, appBarLayout, view5, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean N(MotionEvent motionEvent, View v, Aweme aweme, String str, String str2, boolean z, boolean z2, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Unit> onSearchClick) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).N(motionEvent, v, aweme, str, str2, z, z2, onSearchClick);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ISearchService.Companion.LIZ(ISearchService.LIZ).sendEnterPersonalDetailForAddFriend(i, keyword, i2, str, uid, enterMethod, str2, null);
    }
}
