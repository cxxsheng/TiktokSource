package com.ss.android.ugc.aweme.discover.ui;

import X.AbstractC1172890gWC;
import X.AbstractC2128308Fi;
import X.AnonymousClass0852;
import X.C00EZ;
import X.C011T;
import X.C013Q;
import X.C0YDX;
import X.C0YQD;
import X.C0YVE;
import X.C0YYA;
import X.C0Z1B;
import X.C0Z8X;
import X.C0Z90;
import X.C0ZBA;
import X.C0ZDH;
import X.C0ZDI;
import X.C0ZIJ;
import X.C1018303rm;
import X.C1128280fMF;
import X.C1162300gF7;
import X.C1162430gFK;
import X.C1162450gFM;
import X.C1162460gFN;
import X.C1162570gFY;
import X.C1162650gFg;
import X.C1162660gFh;
import X.C1162670gFi;
import X.C1162680gFj;
import X.C1162710gFm;
import X.C1162720gFn;
import X.C1162760gFr;
import X.C1162790gFu;
import X.C1162840gFz;
import X.C1162850gG0;
import X.C1162860gG1;
import X.C1162870gG2;
import X.C1162890gG4;
import X.C1162970gGC;
import X.C1163010gGG;
import X.C1163020gGH;
import X.C1163230gGc;
import X.C1163380gGr;
import X.C1163630gHG;
import X.C1163720gHP;
import X.C1163730gHQ;
import X.C1163810gHY;
import X.C1163990gHq;
import X.C1164480gId;
import X.C1164670gIw;
import X.C1165660gKX;
import X.C1165780gKj;
import X.C1166270gLW;
import X.C1166280gLX;
import X.C1166300gLZ;
import X.C1166470gLq;
import X.C1166540gLx;
import X.C1166790gMM;
import X.C1166810gMO;
import X.C1166820gMP;
import X.C1166950gMc;
import X.C1167810gO0;
import X.C1167910gOA;
import X.C1168140gOX;
import X.C1170460gSH;
import X.C1170690gSe;
import X.C1172620gVl;
import X.C1172670gVq;
import X.C1175810gau;
import X.C1177310gdK;
import X.C1177650gds;
import X.C1178020geT;
import X.C1181120gjT;
import X.C1195900h7J;
import X.C1199890hDk;
import X.C1209850hTo;
import X.C1221030hlq;
import X.C1IUN;
import X.C21620319cc;
import X.C2218908fw;
import X.C288890BDw;
import X.C3263018g;
import X.C788130Up6;
import X.C8398039t;
import X.C880470YZe;
import X.C884030YfO;
import X.C884250Yfk;
import X.C884830Ygg;
import X.C888910YnG;
import X.C895310Yxa;
import X.C899600ZAt;
import X.C899620ZAv;
import X.C900280ZDj;
import X.C900880ZFr;
import X.InterfaceC1162390gFG;
import X.InterfaceC1162440gFL;
import X.InterfaceC1162990gGE;
import X.InterfaceC1163040gGJ;
import X.InterfaceC1163280gGh;
import X.InterfaceC1163360gGp;
import X.InterfaceC1177480gdb;
import X.InterfaceC1178520gfH;
import X.InterfaceC1350750l94;
import X.InterfaceC1992507kW;
import X.InterfaceC439080H3n;
import X.InterfaceC891270Yr4;
import X.InterfaceC897950Z4k;
import X.RunnableC1173490gXA;
import Y.ACListenerS2S0210000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import Y.ACallableS11S1000000_26;
import Y.ACallableS27S1200000_26;
import Y.ACallableS413S0100000_26;
import Y.AConsumerS113S0100000_26;
import Y.AContinuationS662S0100000_10;
import Y.AObjectS142S0100000_2;
import Y.AObjectS164S0100000_26;
import Y.AObjectS283S0000000_25;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DefaultSearchLuckyImpl;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.FragmentHolderMemoryOpt;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchHistoryCompleteIsolationExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotParamFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputMagnifierShowExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsHistorySyncExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchResultParamManagerExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchUserIconV4;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.discover.model.AISearchBarStateViewModel;
import com.ss.android.ugc.aweme.discover.model.CommoditySearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.GoodsTabSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.LifeTabSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.StayEnterSearchViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.KeyboardOperationType;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.PhotoSearchGuideHelper;
import com.ss.android.ugc.aweme.helper.SearchGlobalBgHolder;
import com.ss.android.ugc.aweme.helper.SearchNavDividerHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBgColorHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.hint.SearchHintPresenter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoKeyboardExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardComponentExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardDelayShow;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchPoiPredictSettings;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.SearchSpanLinkMovementMethod;
import com.ss.android.ugc.aweme.search.mob.ClickCapsuleWordMobEvent;
import com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchBarClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchKeyboardShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchMiddlePageClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchScreenShotMobEvent;
import com.ss.android.ugc.aweme.search.mob.SugInputClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.ScanShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SerializableJson;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.ui.SearchContainerConfigProvider;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchAdditionalImageGuide;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideFailEvent;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHideEvent;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideInIntermediate;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideTestExitEvent;
import com.ss.android.ugc.aweme.search.voice.asr.AsrRecorder;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.module.VosAsrModule;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.settings.GroupBuySearchResultPageBackToSugExp;
import com.ss.android.ugc.aweme.settings.SearchBackReflowSettings;
import com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS167S0110000_26;
import kotlin.jvm.internal.ALambdaS22S0120000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SearchResultFragment extends BaseDiscoveryAndSearchFragment implements InterfaceC891270Yr4, InterfaceC1163360gGp, InterfaceC1163280gGh {
    public static final /* synthetic */ int J4 = 0;
    public final C1163380gGr A4;
    public final C1166470gLq B4;
    public int C1;
    public boolean C2;
    public final C1162710gFm C4;
    public C1162660gFh D4;
    public final Lazy E4;
    public final Lazy F4;
    public boolean G2;
    public SearchResultParam G3;
    public final Lazy G4;
    public View H0;
    public int H1;
    public final Lazy H4;
    public boolean I4;
    public SmartImageView L0;
    public C899600ZAt L1;
    public ViewGroup P0;
    public SuggestViewModel P1;
    public String P3;
    public long T;
    public long U;
    public ViewGroup V;
    public FrameLayout V0;
    public SearchNewGoldTaskViewModel V2;
    public SearchEditTextViewModel V3;
    public ViewGroup W;

    /* renamed from: X, reason: collision with root package name */
    public ViewGroup f9496X;

    /* renamed from: Y, reason: collision with root package name */
    public ViewGroup f9497Y;
    public ViewGroup Z;
    public C884030YfO b2;
    public boolean b4;
    public ScrollBackgroundManager g2;
    public FragmentActivity l4;
    public Disposable m4;
    public ObjectAnimator n4;
    public boolean o3;
    public boolean o4;
    public LinearLayout p1;
    public boolean p2;
    public C880470YZe p4;
    public PhotoSearchGuideHelper q4;
    public final C1221030hlq r4;
    public boolean s4;
    public String t4;
    public FrameLayout u1;
    public SearchNavDividerHelper u2;
    public boolean u4;
    public VosComponentImpl v1;
    public boolean v4;
    public final Lazy w4;
    public C1163230gGc x1;
    public boolean x4;
    public boolean y1;
    public boolean y4;
    public boolean z4;
    public Map<Integer, View> S = new LinkedHashMap();
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 525));
    public final Lazy g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 291));
    public final Lazy T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 149));
    public final Lazy V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 148));
    public final Lazy v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 526));
    public final Lazy x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 527));
    public final Lazy y2 = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(184));
    public int H2 = -1;
    public int P2 = -1;
    public int T2 = -1;
    public int C3 = 1;
    public final Lazy H3 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 151));
    public final boolean k4 = ComplianceServiceProvider.businessService().isGuestMode();

    public void AX(int i, String searchKeyword, String rawQuery) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
    }

    public void BW(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void JV() {
    }

    public String bX() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public int getLayout() {
        return R.layout.__res_0x7f0d2ff6;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchResultFragment";
    }

    public boolean kX(SearchResultParam searchResultParam) {
        return false;
    }

    @Override // X.InterfaceC1163360gGp
    public final void onKeyboardClosed() {
    }

    public void registerBtm() {
    }

    public void zX(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public Map<String, Object> JW() {
        return MapsKt__MapsKt.emptyMap();
    }

    public void _$_clearFindViewByIdCache() {
        this.S.clear();
    }

    @Override // X.InterfaceC1163280gGh
    public final boolean isAttached() {
        return isAdded();
    }

    public static boolean LW() {
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            return C1167910gOA.LIZ(searchEnterParamLLIIIILZ);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String FV() {
        String strLIZ = VideoInfoExtraHelper.LIZ(cX());
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String IV() {
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX != null) {
            return searchEnterParamCX.getEnterGroupId();
        }
        return null;
    }

    public void IX() {
        C1162650gFg.LIZ(getActivity()).b = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String MV() {
        String keyword;
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX == null || (keyword = searchEnterParamCX.getKeyword()) == null) {
            return "";
        }
        return keyword;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String NV() {
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX != null) {
            return searchEnterParamCX.getPoiId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String OV() {
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX != null) {
            return searchEnterParamCX.getGroupId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String RV() {
        String lastScene;
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX == null || (lastScene = searchEnterParamCX.getLastScene()) == null) {
            return "";
        }
        return lastScene;
    }

    public final SearchKeyboardViewModel RW() {
        return (SearchKeyboardViewModel) this.V1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String SV() {
        String trendingWordsFrom;
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX == null || (trendingWordsFrom = searchEnterParamCX.getTrendingWordsFrom()) == null) {
            return "";
        }
        return trendingWordsFrom;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String UV() {
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX != null) {
            return searchEnterParamCX.getVideoPhWord();
        }
        return null;
    }

    public final C1172620gVl ZW() {
        return (C1172620gVl) this.H3.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void cW() {
        SearchResultParam searchResultParamLJJ = LJJ();
        if (searchResultParamLJJ != null) {
            lW(searchResultParamLJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String getAuthorId() {
        String authorId;
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX == null || (authorId = searchEnterParamCX.getAuthorId()) == null) {
            return "";
        }
        return authorId;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String getPreviousPage() {
        String previousPage;
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX == null || (previousPage = searchEnterParamCX.getPreviousPage()) == null) {
            return "";
        }
        return previousPage;
    }

    public String getScanPageParams() {
        return GsonUtil.toJson(getInitScanPageParams());
    }

    @Override // X.InterfaceC1163360gGp
    public final void onKeyboardOpened() {
        StayEnterSearchViewModel stayEnterSearchViewModel = this.y;
        if (stayEnterSearchViewModel != null) {
            stayEnterSearchViewModel.ml1(System.currentTimeMillis());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final boolean BV() {
        SearchEnterParam searchEnterParamCX = cX();
        if ((searchEnterParamCX == null || searchEnterParamCX.getShouldShowScanView()) && !this.k4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final boolean CV() {
        SearchEnterParam searchEnterParamCX = cX();
        if ((searchEnterParamCX == null || searchEnterParamCX.getShouldShowSug()) && !this.k4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String KV() {
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam != null && searchEnterParam.getHomepageMallSearchButton() != null) {
            return String.valueOf(searchEnterParam.getHomepageMallSearchButton());
        }
        return "";
    }

    public final C884030YfO MW() {
        C884030YfO c884030YfO;
        if (this.b2 == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                c884030YfO = (C884030YfO) ViewModelProviders.of(activity).get(C884030YfO.class);
            } else {
                c884030YfO = null;
            }
            this.b2 = c884030YfO;
        }
        return this.b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment OW() {
        /*
            r3 = this;
            X.0gau r0 = r3.VW()
            r2 = 0
            if (r0 == 0) goto L1d
            int r1 = r3.UW()
            X.0gSH r0 = r0.g
            if (r0 == 0) goto L1d
            androidx.fragment.app.Fragment r1 = r0.LJJII(r1)
            X.0Z4k r1 = (X.InterfaceC897950Z4k) r1
        L15:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L1c
            r2 = r1
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
        L1c:
            return r2
        L1d:
            r1 = r2
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.OW():androidx.fragment.app.Fragment");
    }

    public final boolean RX() {
        String searchFrom;
        SearchResultParam searchResultParamLJJ = LJJ();
        if (searchResultParamLJJ != null) {
            searchFrom = searchResultParamLJJ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        boolean zEX = eX(searchFrom);
        if (zEX) {
            GX();
        }
        return zEX;
    }

    public final boolean TX() {
        SearchIntermediateView searchIntermediateView = this.p;
        if (searchIntermediateView != null && searchIntermediateView.getOpenSugFromState() == 2 && C1162650gFg.LIZ(getActivity()).b) {
            return true;
        }
        return false;
    }

    public final int UW() {
        C1175810gau c1175810gauVW;
        if (VW() == null || (c1175810gauVW = VW()) == null) {
            return 0;
        }
        return c1175810gauVW.cF();
    }

    public final SuggestViewModel WW() {
        SuggestViewModel suggestViewModel;
        if (this.P1 == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                suggestViewModel = (SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class);
            } else {
                suggestViewModel = null;
            }
            this.P1 = suggestViewModel;
        }
        return this.P1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void XV() {
        EditText editText = this.f;
        if (editText == null) {
            C1181120gjT.LIZLLL("SearchLog", "handleSearchBarClick, mSearchInputView = null.");
        } else {
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0gF4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getCurrentState() == 2) {
                        C1175810gau c1175810gauVW = this.a.VW();
                        if (c1175810gauVW != null) {
                            c1175810gauVW.LJJJJI();
                        }
                        this.a.getClass();
                        if (!SearchResultFragment.LW()) {
                            this.a.MX(null, null);
                        } else {
                            this.a.MX("sug", "result_page");
                        }
                    }
                    SearchResultFragment searchResultFragment = this.a;
                    EditText editText2 = searchResultFragment.f;
                    if (editText2 != null) {
                        SearchTool.LIZ(new ALambdaS857S0100000_26(editText2, 152));
                        if (searchResultFragment.p.LIZIZ()) {
                            EcommerceService.LIZ.getClass();
                            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                            if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(searchResultFragment.getContext())) {
                                editText2.setSelection(editText2.length());
                            }
                        }
                        if (C147500ac.LIZ) {
                            EcommerceService.LIZ.getClass();
                            EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
                            if (ecommerceServiceLIZIZ2 != null && !ecommerceServiceLIZIZ2.LJJIIZ(searchResultFragment.getContext()) && !editText2.isCursorVisible()) {
                                C1167810gO0.LIZ(editText2);
                                editText2.setSelection(editText2.length());
                            }
                        }
                        editText2.setCursorVisible(true);
                    }
                    C1162760gFr.LJIIIIZZ();
                    if (!TextUtils.isEmpty(this.a.f.getText().toString())) {
                        if (!this.a.p.LIZJ()) {
                            SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this.a.getActivity()).a;
                            if (searchEnterParam != null) {
                                C1166270gLW.LIZIZ(searchEnterParam, true);
                            }
                            C1162650gFg.LIZ(this.a.getActivity()).b = true;
                        }
                        int selectionStart = this.a.f.getSelectionStart();
                        C1166280gLX c1166280gLX = C1166270gLW.LIZ;
                        if (c1166280gLX != null) {
                            c1166280gLX.LIZLLL(selectionStart);
                        }
                        this.a.nW(1);
                        return;
                    }
                    this.a.mW();
                }
            });
        }
    }

    public final SearchNewGoldTaskViewModel XW() {
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel;
        if (this.V2 == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                searchNewGoldTaskViewModel = (SearchNewGoldTaskViewModel) ViewModelProviders.of(activity).get(SearchNewGoldTaskViewModel.class);
            } else {
                searchNewGoldTaskViewModel = null;
            }
            this.V2 = searchNewGoldTaskViewModel;
        }
        return this.V2;
    }

    public final boolean ZX() {
        if (C1168140gOX.LJIIJ(getContext()) && AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
            return true;
        }
        return false;
    }

    public final boolean aY() {
        if (ZX() && VisualSearchImageGuideInIntermediate.LIZ()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                return C1162720gFn.LIZ(activity).LJIIIZ;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String getEnterFrom() {
        String enterSearchFrom;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return "";
        }
        return enterSearchFrom;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final String getEnterFromSecond() {
        String enterFromSecond;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam == null || (enterFromSecond = searchEnterParam.getEnterFromSecond()) == null) {
            return "";
        }
        return enterFromSecond;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean HW() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public void EW() {
        int i;
        ImageButton imageButton;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (((searchEnterParam != null && !searchEnterParam.getShouldShowScanView()) || (i = C3263018g.LIZ) == 0 || i == 1) && (imageButton = this.g) != null) {
            imageButton.setVisibility(0);
        }
    }

    public void FW() {
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f114f02);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new AbstractC2128308Fi() { // from class: X.0gHc
                public String b;

                @Override // X.AbstractViewOnTouchListenerC2128208Fh
                public final void LIZJ(MotionEvent event, View view) {
                    String str;
                    boolean zIsPersonalSearch;
                    boolean z;
                    C1166810gMO value;
                    String str2;
                    C0ZHL c0zhl;
                    C0ZHI c0zhi;
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    String strLIZJ = C21579419Qn.LIZJ();
                    this.b = strLIZJ;
                    SearchResultFragment searchResultFragment = this.c;
                    String str3 = searchResultFragment.L;
                    if (!C1168140gOX.LJIIJ(searchResultFragment.getContext()) && (!SearchPoiPredictSettings.INSTANCE.isOpen() || !C1168140gOX.LJIILIIL(searchResultFragment.getContext()))) {
                        C1181120gjT.LIZLLL("SearchLog", "skip predictSearchFromSearchView, not from normal search");
                        return;
                    }
                    C1166810gMO value2 = searchResultFragment.E.c.Yk1().getValue();
                    String strLJIIJ = null;
                    if (value2 != null) {
                        str = value2.LIZ;
                    } else {
                        str = null;
                    }
                    SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(searchResultFragment.getActivity());
                    if (searchEnterParamLJIJJLI != null) {
                        zIsPersonalSearch = searchEnterParamLJIJJLI.isPersonalSearch();
                    } else {
                        zIsPersonalSearch = false;
                    }
                    if ((str3 == null || str3.length() == 0) && str != null && str.length() != 0 && !zIsPersonalSearch && !searchResultFragment.E.LIZLLL(str)) {
                        str3 = str;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
                        return;
                    }
                    String string = StringsKt__StringsKt.trim((CharSequence) str3).toString();
                    SearchHintPresenter searchHintPresenter = searchResultFragment.E;
                    if (searchHintPresenter != null) {
                        value = searchHintPresenter.c.Yk1().getValue();
                    } else {
                        value = null;
                    }
                    if (z && (activity = searchResultFragment.getActivity()) != null) {
                        C0Z1B.LIZIZ(activity, new ALambdaS910S0100000_26(searchResultFragment, 82));
                    }
                    if (!z) {
                        str2 = "normal_search";
                    } else {
                        str2 = "default_search_keyword";
                    }
                    SearchResultParam searchResultParam = new SearchResultParam();
                    searchResultParam.setKeyword(string);
                    searchResultParam.setSearchFrom(str2);
                    searchResultParam.setOpenNewSearchContainer(false);
                    searchResultParam.setUniquePredictId(strLIZJ);
                    searchResultParam.setPrefetchType("press");
                    Map<String, C0ZDI> map = C1163810gHY.LIZ;
                    Intrinsics.checkNotNull(searchResultParam);
                    C1162890gG4.LIZLLL(searchResultParam, searchResultFragment.getContext(), "normal_search");
                    if (((Boolean) SearchHotSpotParamFixSettings.LIZIZ.getValue()).booleanValue()) {
                        C890450Ypk.LIZ(searchResultParam);
                    }
                    searchResultFragment.rW(string, searchResultParam);
                    if (SearchHintIconControlSettings.LIZ() && z && value != null) {
                        searchResultParam.setClientEngineExtra(value.LJIIIZ);
                        searchResultParam.setSaleType(SearchHintIconStrategy.LIZ(value));
                        searchResultParam.setSaleStyle(SearchHintIconStrategy.LIZIZ(value));
                        searchResultParam.setSaleTextContent(SearchHintIconStrategy.LIZJ(value));
                    }
                    Fragment fragmentOW = searchResultFragment.OW();
                    if ((fragmentOW instanceof TabSearchModuleFeedFragment) && (c0zhi = (C0ZHI) fragmentOW) != null) {
                        c0zhl = c0zhi.e;
                        if (c0zhl != null) {
                            strLJIIJ = C897930Z4i.LJIIJ(c0zhl);
                        }
                    } else {
                        c0zhl = null;
                    }
                    if (Intrinsics.areEqual(strLJIIJ, "poi")) {
                        searchResultParam.targetTab = "poi";
                    }
                    if (z) {
                        searchResultParam.setEnterPageType("middle_page");
                    } else {
                        SearchIntermediateViewModel searchIntermediateViewModel = searchResultFragment.A;
                        if (searchIntermediateViewModel != null && searchIntermediateViewModel.Gl1()) {
                            if (searchResultFragment.A.Cl1()) {
                                searchResultParam.setEnterPageType("middle_page");
                            } else if (searchResultFragment.A.Dl1() && TextUtils.equals(C1165780gKj.LJ(searchResultFragment.f9481t), "general")) {
                                searchResultParam.setEnterPageType("general_search");
                            }
                        } else if (TextUtils.equals(C1165780gKj.LJ(searchResultFragment.f9481t), "general")) {
                            searchResultParam.setEnterPageType("general_search");
                        }
                    }
                    C1162590gFa.LIZ(searchResultParam, searchResultFragment.A);
                    SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParam, c0zhl);
                }

                @Override // X.AbstractViewOnTouchListenerC2128208Fh
                public final void LIZ(boolean z, View view, MotionEvent event) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    long j = this.a;
                    this.a = 0L;
                    if (!z) {
                        String str = this.b;
                        if (str != null) {
                            SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                            SearchFeedPrefetcher.LIZJ(str, "slide");
                            this.b = null;
                            return;
                        }
                        return;
                    }
                    this.c.oX(Long.valueOf(j));
                }
            });
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1199890hDk.LIZJ(textView, activity.getString(R.string.__res_0x7f1177d4), activity.getString(R.string.__res_0x7f114f02));
            }
        }
    }

    public void GX() {
        FragmentActivity fragmentActivity;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Iterator<WeakReference<Activity>> it = SearchResultActivityStack.LIZ.iterator();
            while (it.hasNext()) {
                Activity activity2 = it.next().get();
                if (activity2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity2;
                } else {
                    fragmentActivity = null;
                }
                if (!Intrinsics.areEqual(fragmentActivity, activity)) {
                    C1162650gFg.LIZ(fragmentActivity).b = true;
                }
            }
        }
    }

    @Override // X.InterfaceC1163280gGh
    public final SearchResultParam LJJ() {
        boolean zLJJIIZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            C1172620gVl c1172620gVlZW = ZW();
            if (c1172620gVlZW != null) {
                return c1172620gVlZW.Zk1();
            }
            return null;
        }
        return this.G3;
    }

    public final void LX() {
        if (this.p2) {
            return;
        }
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(getActivity());
        if (searchImmersiveHelperLIZ != null) {
            searchImmersiveHelperLIZ.pl1(getActivity(), new AObjectS164S0100000_26((Object) this, 29));
        }
        this.p2 = true;
    }

    public final ISearchHistoryManager PW() {
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        if (C1162890gG4.LIZJ(getContext())) {
            String strLIZIZ = C1162890gG4.LIZIZ(getContext());
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            ISearchHistoryManager iSearchHistoryManagerLJFF = SearchHistoryManager.LJFF(cX(), strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLJFF, "inst(...)");
            return iSearchHistoryManagerLJFF;
        }
        ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(cX());
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLJ, "inst(...)");
        return iSearchHistoryManagerLJ;
    }

    public final C1165660gKX QW() {
        try {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("tag_intermediate");
            if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof C1165660gKX)) {
                C1165660gKX c1165660gKX = (C1165660gKX) fragmentFindFragmentByTag;
                if (!c1165660gKX.isDetached()) {
                    return c1165660gKX;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea22", "getIntermediateFragment", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final SearchResultParam TW() {
        boolean zLJJIIZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            C1172620gVl c1172620gVlZW = ZW();
            if (c1172620gVlZW != null) {
                return c1172620gVlZW.Zk1();
            }
            return null;
        }
        return this.G3;
    }

    public final C1175810gau VW() {
        try {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("Container");
            if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof C1175810gau)) {
                C1175810gau c1175810gau = (C1175810gau) fragmentFindFragmentByTag;
                if (!c1175810gau.isDetached()) {
                    return c1175810gau;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea22", "gmseafr", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchResultFragment", "", e);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public final void XX() {
        if (this.x4) {
            return;
        }
        this.x4 = true;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            this.u.searchState.observe(this, new AObjectS283S0000000_25(1));
            EventBusWrapper.post(new C1128280fMF(""));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final SearchEnterParam cX() {
        boolean zLJJIIZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            C1172620gVl c1172620gVlZW = ZW();
            if (c1172620gVlZW != null) {
                return c1172620gVlZW.al1();
            }
            return null;
        }
        SearchResultParam searchResultParam = this.G3;
        if (searchResultParam != null) {
            return searchResultParam.getSearchEnterParam();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void dW() {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Boolean> nextLiveDataFl1;
        this.y4 = true;
        Lazy lazy = SearchAutoKeyboardExperiment.LIZ;
        if (!SearchAutoKeyboardExperiment.LIZ(getContext()) && SearchUserIconV4.LIZ() && C1168140gOX.LJIIIZ(cX()) && (searchIntermediateViewModel = this.A) != null && (nextLiveDataFl1 = searchIntermediateViewModel.fl1()) != null) {
            nextLiveDataFl1.setValue(Boolean.FALSE);
        }
    }

    public final String getCurrentTabName() {
        int iIntValue;
        String str;
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataTl1;
        Integer value;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(activity);
            ContainerIntermediateFragment containerIntermediateFragmentNW = NW();
            if (containerIntermediateFragmentNW != null && (searchIntermediateViewModel = containerIntermediateFragmentNW.d) != null && (nextLiveDataTl1 = searchIntermediateViewModel.tl1()) != null && (value = nextLiveDataTl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            TabFeedModel tabFeedModelAl1 = tabFeedManagerLIZ.al1(iIntValue);
            if (tabFeedModelAl1 != null && (str = tabFeedModelAl1.tabType) != null) {
                return str;
            }
        }
        return "";
    }

    public final ScanPageParams getInitScanPageParams() {
        String strValueOf;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam != null) {
            ScanPageParams scanPageParams = new ScanPageParams();
            scanPageParams.setSearchEntranceStyle(searchEnterParam.getHomepageMallSearchStyle());
            if (searchEnterParam.getHomepageMallSearchButton() == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(searchEnterParam.getHomepageMallSearchButton());
            }
            scanPageParams.setSearchButton(strValueOf);
            scanPageParams.setEnterFromSecond(searchEnterParam.getEnterFromSecond());
            return scanPageParams;
        }
        return new ScanPageParams();
    }

    public final void uX() {
        FragmentActivity activity;
        C0YYA c0yya;
        if (this.u2 == null && (activity = getActivity()) != null) {
            SearchNavDividerHelper searchNavDividerHelper = (SearchNavDividerHelper) ViewModelProviders.of(activity).get(SearchNavDividerHelper.class);
            Lazy lazy = FragmentHolderMemoryOpt.LIZ;
            if (((Boolean) FragmentHolderMemoryOpt.LIZ.getValue()).booleanValue()) {
                final C1175810gau c1175810gauVW = VW();
                c0yya = new C0YYA(c1175810gauVW) { // from class: X.0gF9
                    public final WeakReference<C1175810gau> LIZ;

                    {
                        this.LIZ = new WeakReference<>(c1175810gauVW);
                    }

                    @Override // X.C0YYA
                    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
                        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
                        C1175810gau c1175810gau = this.LIZ.get();
                        if (c1175810gau != null) {
                            c1175810gau.r = onPageChangeListener;
                            ViewPager viewPager = c1175810gau.f;
                            if (viewPager != null) {
                                viewPager.addOnPageChangeListener(onPageChangeListener);
                            }
                        }
                    }

                    @Override // X.C0YYA
                    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
                        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
                        C1175810gau c1175810gau = this.LIZ.get();
                        if (c1175810gau != null) {
                            c1175810gau.r = null;
                            ViewPager viewPager = c1175810gau.f;
                            if (viewPager != null) {
                                viewPager.removeOnPageChangeListener(onPageChangeListener);
                            }
                        }
                    }
                };
            } else {
                c0yya = new C0YYA() { // from class: X.0gF8
                    @Override // X.C0YYA
                    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
                        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
                        C1175810gau c1175810gauVW2 = this.LIZ.VW();
                        if (c1175810gauVW2 != null) {
                            c1175810gauVW2.r = onPageChangeListener;
                            ViewPager viewPager = c1175810gauVW2.f;
                            if (viewPager != null) {
                                viewPager.addOnPageChangeListener(onPageChangeListener);
                            }
                        }
                    }

                    @Override // X.C0YYA
                    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
                        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
                        C1175810gau c1175810gauVW2 = this.LIZ.VW();
                        if (c1175810gauVW2 != null) {
                            c1175810gauVW2.r = null;
                            ViewPager viewPager = c1175810gauVW2.f;
                            if (viewPager != null) {
                                viewPager.removeOnPageChangeListener(onPageChangeListener);
                            }
                        }
                    }
                };
            }
            searchNavDividerHelper.getClass();
            searchNavDividerHelper.d = c0yya;
            this.u2 = searchNavDividerHelper;
        }
    }

    public final void DX() {
        int iZ80;
        boolean z;
        SearchTabStatusViewModel searchTabStatusViewModel;
        NextLiveData<TabInfo> nextLiveDataZk1;
        TabInfo value;
        if (C1168140gOX.LJIIJJI(cX())) {
            FragmentActivity activity = getActivity();
            Integer numValueOf = null;
            if (activity != null && (searchTabStatusViewModel = (SearchTabStatusViewModel) ViewModelProviders.of(activity).get(SearchTabStatusViewModel.class)) != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null && (value = nextLiveDataZk1.getValue()) != null) {
                numValueOf = Integer.valueOf(value.LIZ);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                iZ80 = C1163990gHq.LIZ(activity2).z80("general");
            } else {
                iZ80 = -1;
            }
            SearchIntermediateViewModel searchIntermediateViewModel = this.A;
            if (searchIntermediateViewModel != null) {
                if (numValueOf != null && numValueOf.intValue() != iZ80) {
                    z = true;
                } else {
                    z = false;
                }
                searchIntermediateViewModel.Jl1(Boolean.valueOf(z));
            }
        }
    }

    public final ContainerIntermediateFragment NW() {
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        try {
            List<String> list = SearchBackGestureOptAB.LIZ;
            if (SearchBackGestureOptAB.LIZJ(getActivity())) {
                C1165660gKX c1165660gKXQW = QW();
                if (c1165660gKXQW != null && (childFragmentManager = c1165660gKXQW.getChildFragmentManager()) != null) {
                    fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("RNtag_intermediate");
                } else {
                    fragmentFindFragmentByTag = null;
                }
            } else {
                fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("RNtag_intermediate");
            }
            if (fragmentFindFragmentByTag instanceof ContainerIntermediateFragment) {
                ContainerIntermediateFragment containerIntermediateFragment = (ContainerIntermediateFragment) fragmentFindFragmentByTag;
                if (!containerIntermediateFragment.isDetached()) {
                    return containerIntermediateFragment;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea22", "gcon4int11fr", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("searchIntermediateFragment", "", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer PV() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r1 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r4.LJJ()
            r3 = 0
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getSearchFrom()
        Ld:
            boolean r0 = r1.isNotNullOrEmpty(r0)
            r2 = 3
            if (r0 != 0) goto L26
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r4.LJJ()
            if (r0 == 0) goto L4e
            java.lang.String r1 = r0.getSearchFrom()
        L1e:
            java.lang.String r0 = "normal_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2a
        L26:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
        L2a:
            com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel r0 = r4.WW()
            if (r0 == 0) goto L47
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.bl1()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L47
            int r2 = r0.intValue()
        L42:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L47:
            if (r3 == 0) goto L42
            int r2 = r3.intValue()
            goto L42
        L4e:
            r1 = r3
            goto L1e
        L50:
            r0 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.PV():java.lang.Integer");
    }

    @Override // X.InterfaceC1163280gGh
    public final boolean an() {
        Integer value;
        NextLiveData<Integer> nextLiveDataYl1;
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        String enterSearchFrom = null;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
            value = nextLiveDataYl1.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            if (value.intValue() == 0) {
                if (!SX(C1168140gOX.LJIJI(requireActivity()).a) && C1168140gOX.LJIIJJI(cX()) && !RX() && (SearchResultActivityStack.LIZJ <= 1 || !(ActivityStack.getPreviousActivity() instanceof SearchResultActivity))) {
                    return true;
                }
            } else if (value.intValue() == 2 || value.intValue() == 3) {
                SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(requireActivity()).a;
                if (searchEnterParam != null) {
                    enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                }
                return UX(enterSearchFrom);
            }
        }
        return false;
    }

    public final C1164480gId fX() {
        return new C1164480gId(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.BGPrimary), new WeakReference(getActivity()), new WeakReference(this), new WeakReference(VW()), new WeakReference(QW()), new WeakReference(NW()), new WeakReference(this.p));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void jW() {
        String enterSearchFrom;
        if (C013Q.LIZ) {
            if (this.y1) {
                this.y1 = false;
                return;
            }
            SearchEnterParam searchEnterParamCX = cX();
            C1166540gLx.LIZIZ = System.currentTimeMillis();
            ISearchGuessTouchPrefetchHelper.Companion companion = ISearchGuessTouchPrefetchHelper.Companion;
            if (searchEnterParamCX == null || (enterSearchFrom = searchEnterParamCX.getEnterSearchFrom()) == null) {
                enterSearchFrom = "";
            }
            companion.sendGsTouchPrefetchMob("touch", enterSearchFrom, null, "result");
            if (NW() == null) {
                if (!C1166540gLx.LIZIZ(3, searchEnterParamCX)) {
                    return;
                }
            } else {
                C1166540gLx.LJFF(this, searchEnterParamCX, "prefetch");
            }
            SearchEnterParam searchEnterParamCX2 = cX();
            if (searchEnterParamCX2 == null) {
                return;
            }
            searchEnterParamCX2.setGsTouchPrefetch(true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        super.onStart();
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            SearchResultSessionFinishMobEvent.LJJIFFI.getClass();
            if (SearchResultSessionFinishMobEvent.LJJII == 0) {
                SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
            }
        }
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        searchResultSessionFinishMobEvent.getClass();
        SearchResultSessionFinishMobEvent.LJJIII = jCurrentTimeMillis;
        xX();
        JX(new ALambdaS857S0100000_26(this, 150));
        C1163230gGc c1163230gGc = this.x1;
        if (c1163230gGc != null) {
            Iterator it = ((ArrayList) c1163230gGc.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC1162390gFG) it.next()).onStart();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Long] */
    public final void rX() {
        if (!DefaultSearchLuckyImpl.LIZ().isSearchTask() && ZX()) {
            Runnable runnable = new Runnable() { // from class: X.0gG8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String enterSearchFrom;
                    String groupId;
                    if (this.a.k.getVisibility() == 0 && !this.a.aY()) {
                        SearchResultFragment searchResultFragment = this.a;
                        final C1221030hlq c1221030hlq = searchResultFragment.r4;
                        final FrameLayout mBtnScan = searchResultFragment.k;
                        Intrinsics.checkNotNullExpressionValue(mBtnScan, "mBtnScan");
                        final FragmentActivity activity = this.a.getActivity();
                        c1221030hlq.getClass();
                        Runnable runnable2 = new Runnable() { // from class: X.0hlp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String strLIZJ;
                                String str;
                                C1221030hlq c1221030hlq2 = c1221030hlq;
                                FragmentActivity fragmentActivity = activity;
                                if (fragmentActivity == null) {
                                    c1221030hlq2.getClass();
                                } else if (c1221030hlq2.LIZIZ == null && (strLIZJ = c1221030hlq2.LIZ.LIZJ()) != null) {
                                    DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                                    builder.setUseDefaultView(true);
                                    builder.setBubbleText(strLIZJ);
                                    c1221030hlq2.LIZIZ = builder.build();
                                }
                                DuxPopover duxPopover = c1221030hlq.LIZIZ;
                                if (duxPopover != null) {
                                    FragmentActivity fragmentActivity2 = activity;
                                    View view = mBtnScan;
                                    float bubbledWidth = (duxPopover.getBubbledWidth() / 2) - UIUtils.dip2Px(fragmentActivity2, 18.0f);
                                    duxPopover.show(view, 80, true, bubbledWidth, -((int) bubbledWidth), 0);
                                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "VisualSearchGuideHelper", 0);
                                    if (C013E.LIZ) {
                                        str = "SP_KEY_COUNT_NEW";
                                    } else {
                                        str = "SP_KEY_COUNT";
                                    }
                                    int i = sharedPreferences.getInt(str, 0);
                                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                    editorEdit.putInt(str, i + 1);
                                    editorEdit.putLong("SP_KEY_TIMESTAMP", System.currentTimeMillis());
                                    editorEdit.apply();
                                }
                            }
                        };
                        if (SearchStartupPerfOptExperiment.LIZIZ.LJ() == 1) {
                            Task.callInBackground(new ACallableS413S0100000_26(c1221030hlq, 1)).continueWith(new AContinuationS662S0100000_10(runnable2, 1));
                        } else if (c1221030hlq.LIZ()) {
                            runnable2.run();
                        }
                        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this.a.getActivity()).a;
                        ScanShowSearchMobEvent scanShowSearchMobEvent = new ScanShowSearchMobEvent();
                        String authorId = null;
                        if (searchEnterParam != null) {
                            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                        } else {
                            enterSearchFrom = null;
                        }
                        scanShowSearchMobEvent.LJJIJIIJI(enterSearchFrom);
                        if (searchEnterParam != null) {
                            groupId = searchEnterParam.getGroupId();
                        } else {
                            groupId = null;
                        }
                        scanShowSearchMobEvent.LJJIJIL(groupId);
                        if (searchEnterParam != null) {
                            authorId = searchEnterParam.getAuthorId();
                        }
                        scanShowSearchMobEvent.LJJIFFI(authorId);
                        scanShowSearchMobEvent.post();
                    }
                }
            };
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 100L;
            }
            ThreadUtils.LIZJ(((Number) callScope.getCallResult().value).longValue(), runnable);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).initService().init(11, "middle_page");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final boolean uW() {
        SearchEnterParam searchEnterParamCX;
        SearchEnterParam searchEnterParamLJIJJLI;
        String sugHint;
        SearchEnterParam searchEnterParamCX2 = cX();
        String enterSearchFrom = null;
        if (searchEnterParamCX2 != null) {
            enterSearchFrom = searchEnterParamCX2.getEnterSearchFrom();
        }
        if (TextUtils.equals(enterSearchFrom, "ecom_billion_subsidy") || (((searchEnterParamCX = cX()) != null && (sugHint = searchEnterParamCX.getSugHint()) != null && sugHint.length() != 0) || (C1168140gOX.LJIILIIL(getContext()) && (searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity())) != null && Intrinsics.areEqual(searchEnterParamLJIJJLI.isLifeActivity(), Boolean.TRUE)))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.0gLq] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0gFm] */
    public SearchResultFragment() {
        PhotoSearchGuideHelper photoSearchGuideHelper;
        if (SearchStartupPerfOptExperiment.isEnableV3) {
            photoSearchGuideHelper = null;
        } else {
            photoSearchGuideHelper = new PhotoSearchGuideHelper();
        }
        this.q4 = photoSearchGuideHelper;
        this.r4 = new C1221030hlq();
        this.u4 = true;
        this.v4 = true;
        this.w4 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(231));
        this.A4 = new C1163380gGr(this);
        this.B4 = new InterfaceC439080H3n() { // from class: X.0gLq
            @Override // X.InterfaceC439080H3n
            public final void onChange(String filePath) {
                String str;
                NextLiveData<Integer> nextLiveDataYl1;
                Integer value;
                String strCV;
                String str2;
                SearchCommonMobParam searchCommonMobParamLIZ;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                SearchIntermediateViewModel searchIntermediateViewModel = this.LIZ.A;
                boolean z = true;
                if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.LJJIIZ(this.LIZ.getContext())) {
                        z = false;
                    }
                    String str3 = null;
                    if (z) {
                        str2 = "search_order_center";
                    } else {
                        C1175810gau c1175810gauVW = this.LIZ.VW();
                        if (c1175810gauVW != null) {
                            strCV = c1175810gauVW.CV(c1175810gauVW.w);
                        } else {
                            strCV = null;
                        }
                        if (Intrinsics.areEqual(strCV, "综合")) {
                            str2 = "general_search";
                        } else {
                            str2 = "search_result";
                        }
                    }
                    SearchScreenShotMobEvent searchScreenShotMobEvent = new SearchScreenShotMobEvent();
                    searchScreenShotMobEvent.LJJIJIIJI(str2);
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                        str3 = searchCommonMobParamLIZ.LIZ;
                    }
                    searchScreenShotMobEvent.LJJLL(str3);
                    searchScreenShotMobEvent.post();
                    return;
                }
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ2 != null && ecommerceServiceLIZIZ2.LJJIIZ(this.LIZ.getContext())) {
                    str = "middle_page_order_center";
                } else {
                    str = "middle_page";
                }
                SearchScreenShotMobEvent searchScreenShotMobEvent2 = new SearchScreenShotMobEvent();
                searchScreenShotMobEvent2.LJJIJIIJI(str);
                searchScreenShotMobEvent2.post();
            }
        };
        this.C4 = new InterfaceC1178520gfH() { // from class: X.0gFm
            @Override // X.InterfaceC1178520gfH
            public final void onWindowFocusChanged(boolean z) {
                SearchResultFragment searchResultFragment = this.LIZ;
                searchResultFragment.getClass();
                SearchResultFragment.JX(new ALambdaS139S0110000_26(searchResultFragment, z, 1));
                C1169910gRO.LIZ(this.LIZ.getActivity()).LIZJ(When.SEARCH_PAGE_BOOT_KEYBOARD_ON_FOCUS, null);
            }
        };
        this.E4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 142));
        this.F4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 154));
        this.G4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 153));
        this.H4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 155));
        this.I4 = true;
    }

    public void IW() {
        EditText editText;
        String string;
        C1170460gSH c1170460gSH;
        String keyword;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        if (this.G2) {
            EditText mSearchInputView = this.f;
            Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
            if (C1209850hTo.LIZIZ(mSearchInputView, C1195900h7J.class)) {
                if (LJJ() == null) {
                    return;
                }
                SearchIntermediateViewModel searchIntermediateViewModel = this.A;
                if ((searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 1) || (editText = this.f) == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clearSpans();
                }
                SearchResultParam searchResultParamLJJ = LJJ();
                if (searchResultParamLJJ != null && (keyword = searchResultParamLJJ.getKeyword()) != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) keyword).toString();
                } else {
                    string = null;
                }
                editText.setText(string);
                editText.setSelection(editText.length());
                C1172620gVl c1172620gVlZW = ZW();
                Object obj = "";
                if (c1172620gVlZW != null) {
                    String[] strArr = new String[1];
                    Object text2 = editText.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    strArr[0] = text2.toString();
                    c1172620gVlZW.Yk1(CollectionsKt__CollectionsKt.mutableListOf(strArr), "update_keyword_list");
                }
                SearchResultParam searchResultParam = this.G3;
                if (searchResultParam != null) {
                    String[] strArr2 = new String[1];
                    Object text3 = editText.getText();
                    if (text3 == null) {
                        text3 = "";
                    }
                    strArr2[0] = text3.toString();
                    searchResultParam.setKeywordList(CollectionsKt__CollectionsKt.mutableListOf(strArr2));
                }
                C1175810gau c1175810gauVW = VW();
                if (c1175810gauVW != null) {
                    String[] strArr3 = new String[1];
                    Editable text4 = editText.getText();
                    if (text4 != null) {
                        obj = text4;
                    }
                    strArr3[0] = obj.toString();
                    List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(strArr3);
                    if (c1175810gauVW.isViewValid() && (c1170460gSH = c1175810gauVW.g) != null) {
                        T t2 = c1170460gSH.g;
                        Iterator it = ((ArrayList) c1170460gSH.LJJIFFI()).iterator();
                        while (it.hasNext()) {
                            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) it.next();
                            if (t2 != interfaceC897950Z4k) {
                                C1172670gVq c1172670gVq = c1175810gauVW.W;
                                if (c1172670gVq != null && (interfaceC897950Z4k instanceof TabSearchModuleFeedFragment)) {
                                    c1172670gVq.Zk1(listMutableListOf, C1175810gau.zV((TabSearchModuleFeedFragment) interfaceC897950Z4k), "update_keyword_list");
                                } else {
                                    SearchResultParam searchResultParamLJJ2 = interfaceC897950Z4k.LJJ();
                                    if (searchResultParamLJJ2 != null) {
                                        searchResultParamLJJ2.setKeywordList(listMutableListOf);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.G2 = true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        VosComponentImpl vosComponentImpl = this.v1;
        if (vosComponentImpl != null) {
            AbstractC1172890gWC abstractC1172890gWCLJIJ = vosComponentImpl.LJIJ();
            QmiHandler.removeCallbacks2(abstractC1172890gWCLJIJ.LIZLLL, abstractC1172890gWCLJIJ.LJ);
            QmiHandler.removeCallbacks2(abstractC1172890gWCLJIJ.LIZLLL, abstractC1172890gWCLJIJ.LJFF);
            VosAsrModule vosAsrModule = vosComponentImpl.f;
            if (vosAsrModule.LIZIZ) {
                vosAsrModule.LIZIZ().LIZJ.quitSafely();
            }
            if (vosAsrModule.LIZJ) {
                AsrRecorder asrRecorderLIZJ = vosAsrModule.LIZJ();
                asrRecorderLIZJ.LJIILLIIL = true;
                TransmitHandler transmitHandler = asrRecorderLIZJ.LJIIL;
                if (transmitHandler != null) {
                    transmitHandler.post(new RunnableC1173490gXA(asrRecorderLIZJ));
                }
            }
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1162990gGE.class, vosComponentImpl);
        }
        ISearchHistoryManager iSearchHistoryManagerPW = PW();
        iSearchHistoryManagerPW.LJ();
        if (SearchMiddleSupportMultiTabsExp.LIZ() && !SearchHistoryCompleteIsolationExp.LIZ()) {
            if (iSearchHistoryManagerPW instanceof LifeMallSearchHistoryManager) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIL().LJ();
            }
            if ((iSearchHistoryManagerPW instanceof CommoditySearchHistoryManager) && TextUtils.equals(getEnterFrom(), "search_order_center")) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIJ().LJ();
            }
            if (((Boolean) SearchMiddleSupportMultiTabsHistorySyncExp.LIZ.getValue()).booleanValue() && ((iSearchHistoryManagerPW instanceof LifeTabSearchHistoryManager) || (iSearchHistoryManagerPW instanceof GoodsTabSearchHistoryManager))) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIIZ().LJ();
            }
        }
        JatoSearchTool.LIZIZ(1, 16);
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r6 = this;
            super.onPause()
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r6.isRegisterEventBus()
            if (r0 == 0) goto L16
            boolean r0 = r1.isRegistered(r6)
            if (r0 == 0) goto L16
            r1.unregister(r6)
        L16:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r6.A
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L50
            int r0 = r0.intValue()
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent r3 = com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJIFFI
            com.ss.android.ugc.aweme.search.model.SearchResultParam r2 = r6.LJJ()
            int r0 = r6.UW()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            androidx.fragment.app.Fragment r0 = r6.OW()
            r3.logSearchSessionFinish(r2, r1, r0)
            com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent r2 = com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJIFFI
            long r0 = java.lang.System.currentTimeMillis()
            r2.getClass()
            com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJII = r0
        L50:
            android.content.Context r0 = r6.getContext()
            boolean r0 = X.C1168140gOX.LJIIJ(r0)
            if (r0 != 0) goto L6f
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r1 = X.C895310Yxa.LIZIZ()
            if (r1 == 0) goto L83
            android.content.Context r0 = r6.getContext()
            boolean r0 = r1.LJJIIZ(r0)
            if (r0 != r4) goto L83
        L6f:
            android.content.Context r1 = r6.getContext()
            if (r1 == 0) goto L83
            X.0H3m r0 = X.C441560HDb.LIZ
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment.LJ
            if (r0 == 0) goto Lc7
            X.0HDd r0 = new X.0HDd
            r0.<init>()
            X.C1169910gRO.LIZIZ(r0)
        L83:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r6.A
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L9e
            int r0 = r0.intValue()
            if (r0 != r4) goto L9e
            r6.sX(r5, r5)
        L9e:
            com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl r1 = r6.v1
            if (r1 == 0) goto Lab
            boolean r0 = r1.zR()
            if (r0 == 0) goto Lab
            r1.LJIIZILJ()
        Lab:
            X.0gGc r0 = r6.x1
            if (r0 == 0) goto Lcb
            java.util.List<X.0gFG> r0 = r0.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Lb7:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r1.next()
            X.0gFG r0 = (X.InterfaceC1162390gFG) r0
            r0.onPause()
            goto Lb7
        Lc7:
            X.C441560HDb.LIZLLL(r1)
            goto L83
        Lcb:
            com.ss.android.ugc.aweme.search.api.hubble.IHubbleNewStyleService r0 = com.ss.android.ugc.aweme.search.api.hubble.DefaultNewStyleServiceImpl.LIZJ()
            r0.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.onPause():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r7 = this;
            super.onResume()
            int r0 = r7.hashCode()
            X.C876030YIc.LJ = r0
            X.0gFI r1 = new java.lang.Runnable() { // from class: X.0gFI
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        X.0gFI r0 = new X.0gFI
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0gFI) X.0gFI.a X.0gFI
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1162410gFI.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1162410gFI.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r1 = this;
                        X.0gFO r0 = new X.0gFO
                        r0.<init>()
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1162410gFI.run():void");
                }
            }
            r0 = 100
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)
            r6 = 0
            r7.b4 = r6
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r1.isRegistered(r7)
            if (r0 != 0) goto L26
            boolean r0 = r7.isRegisterEventBus()
            if (r0 == 0) goto L26
            r1.register(r7)
        L26:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r7.A
            r5 = 1
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L52
            int r0 = r0.intValue()
            if (r0 != 0) goto L52
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent r0 = com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJIFFI
            r0.getClass()
            long r3 = com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJII
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L52
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJII = r0
        L52:
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent r2 = com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJIFFI
            long r0 = java.lang.System.currentTimeMillis()
            r2.getClass()
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJIII = r0
            r7.xX()
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1168140gOX.LJIIJ(r0)
            if (r0 != 0) goto L7f
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r1 = X.C895310Yxa.LIZIZ()
            if (r1 == 0) goto L9a
            android.content.Context r0 = r7.getContext()
            boolean r0 = r1.LJJIIZ(r0)
            if (r0 != r5) goto L9a
        L7f:
            android.content.Context r2 = r7.getContext()
            if (r2 == 0) goto L9a
            X.0H3m r0 = X.C441560HDb.LIZ
            X.0gLq r1 = r7.B4
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment.LJ
            if (r0 == 0) goto Le9
            X.0HDc r0 = new X.0HDc
            r0.<init>()
            X.C1169910gRO.LIZIZ(r0)
        L9a:
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker r0 = X.C1162720gFn.LIZIZ(r0)
            if (r0 == 0) goto La7
            r0.pageStart()
        La7:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r7.A
            if (r0 == 0) goto Lcb
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lcb
            int r0 = r0.intValue()
            if (r0 != r5) goto Lcb
            boolean r0 = r7.v4
            if (r0 != 0) goto Lc8
            android.widget.EditText r0 = r7.f
            r0.requestFocus()
        Lc8:
            r7.sX(r5, r6)
        Lcb:
            r7.v4 = r6
            X.0gGc r0 = r7.x1
            if (r0 == 0) goto Led
            java.util.List<X.0gFG> r0 = r0.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Ld9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Led
            java.lang.Object r0 = r1.next()
            X.0gFG r0 = (X.InterfaceC1162390gFG) r0
            r0.onResume()
            goto Ld9
        Le9:
            X.C441560HDb.LIZJ(r2, r1)
            goto L9a
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.onResume():void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        String localClassName;
        String localClassName2;
        String localClassName3;
        super.onStop();
        if (this.b4) {
            C1181120gjT.LIZLLL("SearchResultFragment", "close sug when go to profile");
            this.f.setText("");
            this.f.setCursorVisible(false);
        }
        this.b4 = false;
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            String localClassName4 = null;
            if (Intrinsics.areEqual(ActivityStack.getPreviousActivity(), getActivity())) {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    localClassName2 = topActivity.getLocalClassName();
                } else {
                    localClassName2 = null;
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    localClassName3 = activity.getLocalClassName();
                } else {
                    localClassName3 = null;
                }
                if (!Intrinsics.areEqual(localClassName2, localClassName3)) {
                    SearchResultBackSearchSessionMobEvent.LJJIFFI.getClass();
                    if (SearchResultBackSearchSessionMobEvent.LJJII == 0) {
                        SearchResultBackSearchSessionMobEvent.LJJII = System.currentTimeMillis();
                    }
                }
            }
            if (Intrinsics.areEqual(ActivityStack.getPreviousActivity(), getActivity())) {
                Activity topActivity2 = ActivityStack.getTopActivity();
                if (topActivity2 != null) {
                    localClassName = topActivity2.getLocalClassName();
                } else {
                    localClassName = null;
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    localClassName4 = activity2.getLocalClassName();
                }
                if (Intrinsics.areEqual(localClassName, localClassName4)) {
                    SearchResultBackSearchSessionMobEvent.LJJIFFI.getClass();
                    SearchResultBackSearchSessionMobEvent.LJJII = 0L;
                }
            }
        }
        C1163230gGc c1163230gGc = this.x1;
        if (c1163230gGc != null) {
            Iterator it = ((ArrayList) c1163230gGc.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC1162390gFG) it.next()).onStop();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xX() {
        /*
            r13 = this;
            androidx.fragment.app.Fragment r5 = r13.OW()
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment
            r10 = 0
            if (r0 == 0) goto Lae
            r0 = r5
            X.0ZHI r0 = (X.C0ZHI) r0
            if (r0 == 0) goto Lae
            X.0YAt r0 = r0.c
            if (r0 == 0) goto Lae
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC887880Ylb
            if (r0 == 0) goto L1a
        L28:
            boolean r0 = r1 instanceof X.InterfaceC887880Ylb
            if (r0 != 0) goto L2d
            r1 = r10
        L2d:
            X.0Ylb r1 = (X.InterfaceC887880Ylb) r1
            if (r1 == 0) goto Lae
            X.0Z6o r0 = r1.h()
            if (r0 == 0) goto Lae
            java.util.Map r4 = com.ss.android.ugc.aweme.discover.mob.MobUtilsKt.LIZJ(r0)
        L3b:
            com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent r8 = com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJIFFI
            com.ss.android.ugc.aweme.search.model.SearchResultParam r9 = r13.LJJ()
            int r0 = r13.UW()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r8.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJIII = r11
            long r1 = com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJII
            r6 = 0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto La4
            long r11 = r11 - r1
            r1 = 200(0xc8, double:9.9E-322)
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 <= 0) goto La4
            if (r9 == 0) goto L67
            java.lang.String r10 = r9.getSearchFrom()
        L67:
            java.lang.String r0 = ""
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.search.model.SearchResultParam r1 = com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJIIJZLJL
            int r0 = com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJIIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.LJLJL(r1, r0)
        L7a:
            com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent r3 = new com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent
            java.lang.String r0 = "back_search_session"
            r3.<init>(r0)
            r8.LJIJ()
            java.util.Map<java.lang.String, java.lang.String> r1 = r8.LJIILIIL
            r0 = 0
            r3.LJJ(r1, r0)
            r3.LJJ(r4, r0)
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r5)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "c0.d0"
            java.util.Map r0 = r2.createReportParams(r0, r1)
            r3.LJJIIZ(r0)
            r3.post()
        La4:
            com.ss.android.ugc.aweme.search.mob.SearchResultBackSearchSessionMobEvent.LJJII = r6
            return
        La7:
            r8.LJLJL(r9, r3)
            goto L7a
        Lab:
            r1 = r10
            goto L28
        Lae:
            r4 = r10
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.xX():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void eW() {
        String keyword;
        ViewTreeObserver viewTreeObserver;
        SearchEnterParam searchEnterParamCX;
        super.eW();
        View view = getView();
        if (view != null) {
            this.V = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jjg);
            this.W = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sf1);
            this.f9496X = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbb);
            this.Z = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbc);
            this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w4q);
            this.f9497Y = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fl_intput_hint_container);
            this.P0 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._002_res_0x7f0aafba);
            this.L0 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wyy);
            this.V0 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klc);
            this.p1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w3y);
            this.u1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w3x);
        }
        final SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(requireActivity()).a;
        C1166540gLx c1166540gLx = C1166540gLx.LIZ;
        ImageView mBackView = this.f9480m;
        Intrinsics.checkNotNullExpressionValue(mBackView, "mBackView");
        c1166540gLx.LIZJ(1, mBackView, this, cX());
        final boolean z = false;
        this.f9480m.setVisibility(0);
        this.f9480m.setContentDescription(getResources().getString(R.string.__res_0x7f1108d8));
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        if (searchEnterParamLJIJJLI != null && searchEnterParamLJIJJLI.isPersonalSearch()) {
            this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        }
        FW();
        final EditText editText = this.f;
        if (editText != null) {
            editText.setCursorVisible(true);
        }
        C1162760gFr.LJIIIIZZ();
        ImageButton mBtnClear = this.g;
        Intrinsics.checkNotNullExpressionValue(mBtnClear, "mBtnClear");
        c1166540gLx.LIZJ(2, mBtnClear, this, cX());
        if (this.h != null && C1163010gGG.LIZ(this.l4)) {
            FrameLayout btnClearContainer = this.h;
            Intrinsics.checkNotNullExpressionValue(btnClearContainer, "btnClearContainer");
            c1166540gLx.LIZJ(2, btnClearContainer, this, cX());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS40S0100000_2(this, 1872));
        SearchResultParam searchResultParamLJJ = LJJ();
        if (searchResultParamLJJ != null) {
            keyword = searchResultParamLJJ.getKeyword();
        } else {
            keyword = null;
        }
        if (TextUtils.isEmpty(keyword) && (searchEnterParamCX = cX()) != null && searchEnterParamCX.autoShowKeyboard()) {
            z = true;
        }
        if (editText != null && (viewTreeObserver = editText.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0gFy
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z2) {
                    if (z2) {
                        ViewTreeObserver viewTreeObserver2 = editText.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            viewTreeObserver2.removeOnWindowFocusChangeListener(this);
                        }
                        if (!this.isDestroyed() && z) {
                            final boolean z3 = false;
                            if ((C1168140gOX.LJIIJJI(searchEnterParam) || C1168140gOX.LJII(searchEnterParam)) && ((Number) SearchKeyboardDelayShow.LIZ.getValue()).intValue() != 0 && this.x1 != null) {
                                z3 = true;
                            }
                            final SearchResultFragment searchResultFragment = this;
                            Runnable runnable = new Runnable() { // from class: X.0gFx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (z3) {
                                        C1163230gGc c1163230gGc = searchResultFragment.x1;
                                        if (c1163230gGc != null && c1163230gGc.jI0()) {
                                            return;
                                        }
                                        SearchIntermediateViewModel searchIntermediateViewModel = searchResultFragment.A;
                                        if (searchIntermediateViewModel != null && searchIntermediateViewModel.Fl1()) {
                                            return;
                                        }
                                    }
                                    SearchKeyboardViewModel searchKeyboardViewModelRW = searchResultFragment.RW();
                                    if (searchKeyboardViewModelRW != null) {
                                        searchKeyboardViewModelRW.a = System.currentTimeMillis();
                                    }
                                    searchResultFragment.kW("first_window_focus_changed");
                                }
                            };
                            if (z3) {
                                TimonTransmit.android_view_View_postDelayed(editText, runnable, ((Number) SearchKeyboardDelayShow.LIZ.getValue()).intValue());
                            } else {
                                runnable.run();
                            }
                        }
                    }
                }
            });
        }
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null) {
            searchIntermediateViewModel.Vl1(z);
            searchIntermediateViewModel.el1().observe(this, new AObjectS142S0100000_2(this, 69));
            searchIntermediateViewModel.gl1().observe(this, new AObjectS164S0100000_26((Object) this, 28));
        }
        Context context = getContext();
        if (context != null && C1163720gHP.LIZIZ(context)) {
            int i = C2218908fw.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    EditText editText2 = this.f;
                    if (editText2 != null) {
                        AnonymousClass0852.LIZIZ(editText2, 15, FeedFontMode.SCALE_130.getValue());
                    }
                    TextView textView = this.l;
                    if (textView != null) {
                        AnonymousClass0852.LIZIZ(textView, 15, FeedFontMode.SCALE_130.getValue());
                        return;
                    }
                    return;
                }
                return;
            }
            EditText editText3 = this.f;
            if (editText3 != null) {
                AnonymousClass0852.LIZIZ(editText3, 15, FeedFontMode.SCALE_115.getValue());
            }
            TextView textView2 = this.l;
            if (textView2 == null) {
                return;
            }
            AnonymousClass0852.LIZIZ(textView2, 15, FeedFontMode.SCALE_115.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mW() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.mW():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00db A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:15:0x0075, B:17:0x0079, B:18:0x007c, B:20:0x0084, B:22:0x008a, B:23:0x008e, B:25:0x0094, B:26:0x0098, B:28:0x009e, B:32:0x00b1, B:34:0x00bd, B:35:0x00c1, B:37:0x00c7, B:40:0x00d6, B:43:0x00e4, B:45:0x00eb, B:47:0x00f1, B:48:0x00f5, B:50:0x00fb, B:51:0x00ff, B:53:0x0105, B:42:0x00db), top: B:67:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:15:0x0075, B:17:0x0079, B:18:0x007c, B:20:0x0084, B:22:0x008a, B:23:0x008e, B:25:0x0094, B:26:0x0098, B:28:0x009e, B:32:0x00b1, B:34:0x00bd, B:35:0x00c1, B:37:0x00c7, B:40:0x00d6, B:43:0x00e4, B:45:0x00eb, B:47:0x00f1, B:48:0x00f5, B:50:0x00fb, B:51:0x00ff, B:53:0x0105, B:42:0x00db), top: B:67:0x0075 }] */
    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.onDestroy():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mX() {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.mX():void");
    }

    public final void tX() {
        FragmentActivity activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (this.g2 != null || (activity = getActivity()) == null) {
            return;
        }
        ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(activity);
        SearchContainerConfigProvider searchContainerConfigProviderLIZIZ = C888910YnG.LIZIZ(activity);
        searchContainerConfigProviderLIZIZ.getClass();
        if (searchContainerConfigProviderLIZIZ.d == null) {
            searchContainerConfigProviderLIZIZ.d = searchContainerConfigProviderLIZIZ.a.LJ(activity);
        }
        InterfaceC1177480gdb interfaceC1177480gdb = searchContainerConfigProviderLIZIZ.d;
        Intrinsics.checkNotNull(interfaceC1177480gdb);
        scrollBackgroundManagerLIZIZ.bl1(activity, interfaceC1177480gdb);
        SmartImageView smartImageView = this.L0;
        if (smartImageView != null) {
            smartImageView.setActualImageScaleType(ScaleType.FIT_START);
            scrollBackgroundManagerLIZIZ.d = new WeakReference<>(smartImageView);
        }
        SearchGlobalBgHolder searchGlobalBgHolderFl1 = scrollBackgroundManagerLIZIZ.fl1();
        if (searchGlobalBgHolderFl1 != null) {
            C1177650gds c1177650gdsJl1 = searchGlobalBgHolderFl1.jl1();
            String enterFrom = getEnterFrom();
            c1177650gdsJl1.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "<set-?>");
            c1177650gdsJl1.LJJJJZ = enterFrom;
            searchGlobalBgHolderFl1.jl1().LIZ = this.P0;
            searchGlobalBgHolderFl1.jl1().LIZIZ = this.e;
            searchGlobalBgHolderFl1.jl1().LIZJ = this.f9496X;
            searchGlobalBgHolderFl1.jl1().LIZLLL = this.Z;
            searchGlobalBgHolderFl1.jl1().LJ = this.f;
            searchGlobalBgHolderFl1.jl1().LJFF = this.f9497Y;
            searchGlobalBgHolderFl1.jl1().LJI = this.l;
            searchGlobalBgHolderFl1.jl1().LJII = this.W;
            searchGlobalBgHolderFl1.jl1().LJIIJ = this.q;
            searchGlobalBgHolderFl1.jl1().LJIIJJI = this.f9480m;
            searchGlobalBgHolderFl1.jl1().LJIIL = this.g;
        }
        ScrollBgColorHelper scrollBgColorHelperEl1 = scrollBackgroundManagerLIZIZ.el1();
        if (scrollBgColorHelperEl1 != null) {
            C1177310gdK c1177310gdKKl1 = scrollBgColorHelperEl1.kl1();
            String enterFrom2 = getEnterFrom();
            c1177310gdKKl1.getClass();
            Intrinsics.checkNotNullParameter(enterFrom2, "<set-?>");
            c1177310gdKKl1.LJJJJLL = enterFrom2;
            scrollBgColorHelperEl1.kl1().LIZ = this.P0;
            scrollBgColorHelperEl1.kl1().LIZIZ = this.e;
            scrollBgColorHelperEl1.kl1().LIZJ = this.f9496X;
            scrollBgColorHelperEl1.kl1().LIZLLL = this.Z;
            scrollBgColorHelperEl1.kl1().LJ = this.f;
            scrollBgColorHelperEl1.kl1().LJFF = this.f9497Y;
            scrollBgColorHelperEl1.kl1().LJI = this.l;
            scrollBgColorHelperEl1.kl1().LJII = this.W;
            scrollBgColorHelperEl1.kl1().LJIIJ = this.q;
            scrollBgColorHelperEl1.kl1().LJIIJJI = this.f9480m;
            scrollBgColorHelperEl1.kl1().LJIIL = this.g;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        if (SearchAmbientRefactorAB.LIZ()) {
            AmbientBackgroundHelper ambientBackgroundHelper = scrollBackgroundManagerLIZIZ.f;
            if (ambientBackgroundHelper != null) {
                ViewGroup viewGroup = this.V;
                if (viewGroup != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._361_res_0x7f0ac38f);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                View view = getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_c_res_0x7f0a8bb3);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                CapsuleTextAmbientHelper capsuleTextAmbientHelper = new CapsuleTextAmbientHelper() { // from class: X.0gFE
                    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
                    public final void LIZ() throws Resources.NotFoundException {
                        SearchResultFragment searchResultFragment = this.LIZ;
                        searchResultFragment.C1 = 0;
                        searchResultFragment.H1 = 0;
                        searchResultFragment.jX(searchResultFragment.TW());
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
                    public final void inAmbient(int i, int i2) throws Resources.NotFoundException {
                        SearchResultFragment searchResultFragment = this.LIZ;
                        searchResultFragment.C1 = i;
                        searchResultFragment.H1 = i2;
                        searchResultFragment.jX(searchResultFragment.TW());
                    }
                };
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.INPUT_VIEW, this.f);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.INPUT_CONTAINER, this.f9497Y);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.BACK_ICON, this.f9480m);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.CLEAR_BUTTON, this.g);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SCAN_BUTTON, this.r);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SEARCH_BAR, this.H0);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SEARCH_BAR_BACKGROUND, this.Z);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SEARCH_BAR_ROOT, this.f9496X);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.GAP_STATUS_BAR, this.e);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.NESTED_REFRESH_LAYOUT, this.W);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SEARCH_ICON, this.q);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.SEARCH_BUTTON, this.l);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.ICON_DIVIDER, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                ambientBackgroundHelper.ul1().LIZ(PropertyHolderViewTag.QUALITY_UPGRADE_BG, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                ambientBackgroundHelper.ul1().LJL = capsuleTextAmbientHelper;
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl1 = ambientBackgroundHelper.ul1();
                String enterFrom3 = getEnterFrom();
                searchBoxHeaderAmbientHelperUl1.getClass();
                Intrinsics.checkNotNullParameter(enterFrom3, "<set-?>");
                searchBoxHeaderAmbientHelperUl1.LJJZ = enterFrom3;
                ambientBackgroundHelper.ul1().LJJZZI = getEnterFromSecond();
                ambientBackgroundHelper.ul1().LJII = this.P0;
                ambientBackgroundHelper.ul1().LJIIIIZZ = this.e;
                ambientBackgroundHelper.ul1().LJIIIZ = this.f9496X;
                ambientBackgroundHelper.ul1().LJIIJ = this.Z;
                ambientBackgroundHelper.ul1().LJIIJJI = this.H0;
                ambientBackgroundHelper.ul1().LJIIL = this.f;
                ambientBackgroundHelper.ul1().LJIILIIL = this.f9497Y;
                ambientBackgroundHelper.ul1().LJIILJJIL = this.l;
                ambientBackgroundHelper.ul1().LJIILL = this.W;
                ambientBackgroundHelper.ul1().LJIJI = this.q;
                ambientBackgroundHelper.ul1().LJIJJ = this.f9480m;
                ambientBackgroundHelper.ul1().LJIJJLI = this.g;
                ambientBackgroundHelper.ul1().LJIL = this.r;
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl12 = ambientBackgroundHelper.ul1();
                ViewGroup viewGroup2 = this.V;
                if (viewGroup2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.divider);
                }
                searchBoxHeaderAmbientHelperUl12.LJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                ambientBackgroundHelper.ul1().LJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                ambientBackgroundHelper.ul1().LIZ = this.V0;
                ambientBackgroundHelper.ul1().LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                ambientBackgroundHelper.ul1().LJFF = this.p1;
                ambientBackgroundHelper.ul1().LJI = this.u1;
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(requireActivity());
                if (searchImmersiveHelperLIZ != null) {
                    searchImmersiveHelperLIZ.s = ambientBackgroundHelper.ul1();
                }
            }
        } else {
            ScrollHeadBgHelper scrollHeadBgHelper = scrollBackgroundManagerLIZIZ.e;
            if (scrollHeadBgHelper != null) {
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper.tl1();
                String enterFrom4 = getEnterFrom();
                searchBoxHeaderAmbientHelperTl1.getClass();
                Intrinsics.checkNotNullParameter(enterFrom4, "<set-?>");
                searchBoxHeaderAmbientHelperTl1.LJJZ = enterFrom4;
                scrollHeadBgHelper.tl1().LJJZZI = getEnterFromSecond();
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl12 = scrollHeadBgHelper.tl1();
                LW();
                searchBoxHeaderAmbientHelperTl12.getClass();
                scrollHeadBgHelper.tl1().LJII = this.P0;
                scrollHeadBgHelper.tl1().LJIIIIZZ = this.e;
                scrollHeadBgHelper.tl1().LJIIIZ = this.f9496X;
                scrollHeadBgHelper.tl1().LJIIJ = this.Z;
                scrollHeadBgHelper.tl1().LJIIJJI = this.H0;
                scrollHeadBgHelper.tl1().LJIIL = this.f;
                scrollHeadBgHelper.tl1().LJIILIIL = this.f9497Y;
                scrollHeadBgHelper.tl1().LJIILJJIL = this.l;
                scrollHeadBgHelper.tl1().LJIILL = this.W;
                scrollHeadBgHelper.tl1().LJIJI = this.q;
                scrollHeadBgHelper.tl1().LJIJJ = this.f9480m;
                scrollHeadBgHelper.tl1().LJIJJLI = this.g;
                scrollHeadBgHelper.tl1().LJIL = this.r;
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl13 = scrollHeadBgHelper.tl1();
                ViewGroup viewGroup3 = this.V;
                if (viewGroup3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.divider);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                searchBoxHeaderAmbientHelperTl13.LJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl14 = scrollHeadBgHelper.tl1();
                ViewGroup viewGroup4 = this.V;
                if (viewGroup4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._361_res_0x7f0ac38f);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                searchBoxHeaderAmbientHelperTl14.LJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                scrollHeadBgHelper.tl1().LIZ = this.V0;
                SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl15 = scrollHeadBgHelper.tl1();
                View view2 = getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u_c_res_0x7f0a8bb3);
                }
                searchBoxHeaderAmbientHelperTl15.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                scrollHeadBgHelper.tl1().LJFF = this.p1;
                scrollHeadBgHelper.tl1().LJI = this.u1;
                scrollHeadBgHelper.f10358m = new CapsuleTextAmbientHelper() { // from class: X.0gFF
                    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
                    public final void LIZ() throws Resources.NotFoundException {
                        SearchResultFragment searchResultFragment = this.LIZ;
                        searchResultFragment.C1 = 0;
                        searchResultFragment.H1 = 0;
                        searchResultFragment.jX(searchResultFragment.TW());
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper
                    public final void inAmbient(int i, int i2) throws Resources.NotFoundException {
                        SearchResultFragment searchResultFragment = this.LIZ;
                        searchResultFragment.C1 = i;
                        searchResultFragment.H1 = i2;
                        searchResultFragment.jX(searchResultFragment.TW());
                    }
                };
                SearchImmersiveHelper searchImmersiveHelperLIZ2 = C0YQD.LIZ(requireActivity());
                if (searchImmersiveHelperLIZ2 != null) {
                    searchImmersiveHelperLIZ2.s = scrollHeadBgHelper.tl1();
                }
            }
        }
        this.g2 = scrollBackgroundManagerLIZIZ;
    }

    public static void JX(Function0 function0) {
        if (!SearchKeyboardComponentExp.LIZ()) {
            function0.invoke();
        }
    }

    public void PX(EditText it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(this.t4);
    }

    @Override // X.InterfaceC1163280gGh
    public void openVoiceSearch(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ViewGroup viewGroup = this.f9497Y;
        if (viewGroup != null) {
            viewGroup.clearFocus();
        }
        lW(param);
    }

    @Subscribe
    public final void recordSearchHistoryEvent(C0ZDH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GW(event.LIZ);
    }

    public final void YX(SearchHistory searchHistory) {
        if (C1168140gOX.LJIILJJIL(cX()) && SearchLifeHistorySettings.LIZ()) {
            SearchHistoryUtils.INSTANCE.getClass();
            searchHistory.LJIJI(SearchHistoryUtils.LJIIZILJ(searchHistory, "aweme_lifeservice_mall"));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void hW(CharSequence charSequence) {
        com.bytedance.ies.sdk.widgets.NextLiveData<String> nextLiveDataYk1;
        String string;
        super.hW(charSequence);
        FW();
        SearchEditTextViewModel searchEditTextViewModel = this.V3;
        if (searchEditTextViewModel != null && (nextLiveDataYk1 = searchEditTextViewModel.Yk1()) != null) {
            if (charSequence != null) {
                string = charSequence.toString();
            } else {
                string = null;
            }
            nextLiveDataYk1.setValue(string);
        }
    }

    @Subscribe
    public final void onInnerSearchEvent(C884830Ygg innerSearchEvent) {
        Intrinsics.checkNotNullParameter(innerSearchEvent, "innerSearchEvent");
        if (isResumed()) {
            lW(innerSearchEvent.LIZ);
        }
    }

    @Subscribe
    public final void onKeyboardEvent(C1162970gGC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == KeyboardOperationType.SHOW) {
            kW(event.LIZIZ);
        } else {
            AV(event.LIZIZ);
        }
    }

    @Subscribe
    public final void onUpdateSearchKeyWordEvent(C1162670gFi keyWordEvent) {
        Intrinsics.checkNotNullParameter(keyWordEvent, "keyWordEvent");
        if (isResumed()) {
            lW(keyWordEvent.LIZ);
        }
    }

    public C1175810gau wX(SearchResultParam searchResultParam) {
        int i = C1175810gau.P0;
        Bundle bundle = new Bundle();
        bundle.putSerializable("search_param", searchResultParam);
        C1175810gau c1175810gau = new C1175810gau();
        c1175810gau.setArguments(bundle);
        return c1175810gau;
    }

    public View _$_findCachedViewById(int i) {
        if (this.S == null) {
            this.S = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.S).get(Integer.valueOf(R.id.wbc));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbc)) != null) {
                this.S.put(Integer.valueOf(R.id.wbc), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, X.InterfaceC1164380gIT
    public final void dQ(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        boolean z = true;
        if (getCurrentState() == 3 && !TextUtils.isEmpty(param.getKeyword())) {
            if (Intrinsics.areEqual(param.getSearchFrom(), "hot_search_section_search")) {
                if (this.p.getOpenSugFromState() == 2) {
                    z = false;
                }
                param.setOpenNewSearchContainer(z);
            }
            lW(param);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void nW(Integer num) {
        super.nW(num);
        if (this.k4) {
            mW();
        }
        SearchIntermediateView searchIntermediateView = this.p;
        if (searchIntermediateView != null) {
            searchIntermediateView.setHasSugShowed(true);
        }
        if (num == null || num.intValue() != 3) {
            C1166950gMc.LJFF = true;
        }
        this.o3 = false;
    }

    @Subscribe
    public final void onGuideSearchEvent(C1162570gFY guideSearchEvent) {
        Intrinsics.checkNotNullParameter(guideSearchEvent, "guideSearchEvent");
        if (!isActive()) {
            return;
        }
        String string = this.f.getText().toString();
        if (TextUtils.isEmpty(string)) {
            throw null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(' ');
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        String searchFrom;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        SearchResultParam searchResultParamLJJ = LJJ();
        String keyword = null;
        if (searchResultParamLJJ != null) {
            searchFrom = searchResultParamLJJ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        outState.putString("previousSearchFrom", searchFrom);
        SearchResultParam searchResultParamLJJ2 = LJJ();
        if (searchResultParamLJJ2 != null) {
            keyword = searchResultParamLJJ2.getKeyword();
        }
        outState.putString("previousKeyword", keyword);
    }

    @Subscribe
    public final void onSearchCorrectEvent(C0ZBA searchCorrectEvent) {
        Intrinsics.checkNotNullParameter(searchCorrectEvent, "searchCorrectEvent");
        if (!isActive()) {
            return;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(searchCorrectEvent.LIZ);
        searchResultParam.setNeedCorrect(0);
        searchResultParam.setSearchFrom("correct_word");
        Intrinsics.checkNotNull(searchResultParam);
        lW(searchResultParam);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        String searchFrom;
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            String string = bundle.getString("previousSearchFrom");
            String string2 = bundle.getString("previousKeyword");
            SearchResultParam searchResultParamLJJ = LJJ();
            String keyword = null;
            if (searchResultParamLJJ != null) {
                searchFrom = searchResultParamLJJ.getSearchFrom();
            } else {
                searchFrom = null;
            }
            SearchResultParam searchResultParamLJJ2 = LJJ();
            if (searchResultParamLJJ2 != null) {
                keyword = searchResultParamLJJ2.getKeyword();
            }
            new C900280ZDj("SearchResultFragment", string, string2, searchFrom, keyword).LIZ();
        }
    }

    @Subscribe
    public final void setKeyword(C899620ZAv event) {
        QueryCorrectInfo queryCorrectInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C00EZ.LIZ && (queryCorrectInfo = event.LIZIZ) != null && queryCorrectInfo.getCorrectedLevel() == 1) {
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setKeyword(event.LIZ);
            searchResultParam.setNeedCorrect(0);
            searchResultParam.setSearchFrom("correct_word");
            Intrinsics.checkNotNull(searchResultParam);
            GW(searchResultParam);
        }
        String keyword = event.LIZ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.f.setText(keyword);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void AV(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (SearchKeyboardComponentExp.LIZ()) {
            C1163230gGc c1163230gGc = this.x1;
            if (c1163230gGc != null) {
                EditText mSearchInputView = this.f;
                Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
                c1163230gGc.RH0(mSearchInputView, scene);
                return;
            }
            return;
        }
        if (!isViewValid() || this.f == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request closeKeyboard on ");
        sb.append(scene);
        C1181120gjT.LIZLLL("search_keyboard", StringBuilderCache.release(sb));
        this.f.setCursorVisible(false);
        KeyboardUtils.dismissKeyboard(this.f);
    }

    public final void CX(SearchHistory searchHistory) {
        ISearchHistoryManager iSearchHistoryManagerPW = PW();
        iSearchHistoryManagerPW.LJI(searchHistory);
        if (SearchMiddleSupportMultiTabsExp.LIZ() && !SearchHistoryCompleteIsolationExp.LIZ()) {
            if (iSearchHistoryManagerPW instanceof LifeMallSearchHistoryManager) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIL().LJI(searchHistory);
            }
            if ((iSearchHistoryManagerPW instanceof CommoditySearchHistoryManager) && TextUtils.equals(getEnterFrom(), "search_order_center")) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIJ().LJI(searchHistory);
            }
            if (((Boolean) SearchMiddleSupportMultiTabsHistorySyncExp.LIZ.getValue()).booleanValue()) {
                if ((iSearchHistoryManagerPW instanceof LifeTabSearchHistoryManager) || (iSearchHistoryManagerPW instanceof GoodsTabSearchHistoryManager)) {
                    SearchHistoryUtils.INSTANCE.getClass();
                    SearchHistoryUtils.LJIIIZ().LJI(searchHistory);
                }
            }
        }
    }

    public final String GW(SearchResultParam param) {
        String searchFrom;
        String skipHistoryWordStoreEnterMethod;
        Intrinsics.checkNotNullParameter(param, "param");
        String keyword = param.getKeyword();
        String skipHistoryWordStoreEnterMethod2 = null;
        if (C1162430gFK.LIZ(keyword)) {
            return null;
        }
        if (!TextUtils.isEmpty(param.getEnterMethod())) {
            searchFrom = param.getEnterMethod();
        } else {
            searchFrom = param.getSearchFrom();
        }
        SearchEnterParam searchEnterParam = param.getSearchEnterParam();
        if (searchEnterParam != null) {
            skipHistoryWordStoreEnterMethod = searchEnterParam.getSkipHistoryWordStoreEnterMethod();
        } else {
            skipHistoryWordStoreEnterMethod = null;
        }
        if (!TextUtils.isEmpty(skipHistoryWordStoreEnterMethod)) {
            SearchEnterParam searchEnterParam2 = param.getSearchEnterParam();
            if (searchEnterParam2 != null) {
                skipHistoryWordStoreEnterMethod2 = searchEnterParam2.getSkipHistoryWordStoreEnterMethod();
            }
            if (Intrinsics.areEqual(skipHistoryWordStoreEnterMethod2, searchFrom)) {
                return keyword;
            }
        }
        if (!this.k4) {
            Task.call(new ACallableS27S1200000_26(param, keyword, this, 2), Task.BACKGROUND_EXECUTOR);
        }
        return keyword;
    }

    public boolean eX(String str) {
        if (C1162840gFz.LIZJ && C1168140gOX.LJIIJJI(cX()) && !C1162650gFg.LIZ(getActivity()).b && !this.k4) {
            if (Intrinsics.areEqual(str, "normal_search") || Intrinsics.areEqual(str, "search_sug") || Intrinsics.areEqual(this.P3, "normal_search") || Intrinsics.areEqual(this.P3, "search_sug")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void oX(Long l) {
        SearchResultSessionFinishMobEvent.LJJIFFI.logSearchSessionFinish(LJJ(), Integer.valueOf(UW()), OW());
        if (!isViewValid() || NoDoubleClickUtils.isDoubleClick(getView()) || !this.C.b) {
            return;
        }
        oW(this.L, false);
        YV(l, this.L);
        final C0Z90 c0z90 = this.C;
        if (c0z90.a > 0) {
            c0z90.b = false;
            QmiHandler.removeCallbacksAndMessages2(c0z90.c, null);
            c0z90.c.postDelayed(new Runnable() { // from class: X.0gFJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0z90.b = true;
                }
            }, c0z90.a);
        }
    }

    @Subscribe
    public final void onChangeBtnColorEvent(C1162460gFN event) {
        int i;
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        if (z == this.s) {
            return;
        }
        this.s = z;
        ObjectAnimator objectAnimator = this.n4;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            objectAnimator.cancel();
        }
        if (this.P2 == -1 && (context = getContext()) != null) {
            this.P2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            this.T2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        }
        if (event.LIZ) {
            i = this.T2;
        } else {
            i = this.P2;
        }
        if (event.LIZIZ) {
            TextView textView = this.l;
            ObjectAnimator duration = ObjectAnimator.ofArgb(textView, "textColor", textView.getCurrentTextColor(), i).setDuration(200L);
            duration.start();
            this.n4 = duration;
            return;
        }
        this.l.setTextColor(i);
    }

    @Subscribe
    public final void onSetOnPageChangeListener(C1162450gFM event) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetOnPageChangeListener: mCurrentTabIndex=");
        sb.append(UW());
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (isActive() && event.LIZIZ != null) {
            C1175810gau c1175810gauVW = VW();
            if (c1175810gauVW != null) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = event.LIZIZ;
                c1175810gauVW.r = null;
                ViewPager viewPager = c1175810gauVW.f;
                if (viewPager != null) {
                    viewPager.removeOnPageChangeListener(onPageChangeListener2);
                }
            }
            if (event.LIZ) {
                if (UW() != 0 && (onPageChangeListener = event.LIZIZ) != null) {
                    onPageChangeListener.onPageSelected(UW());
                }
                C1175810gau c1175810gauVW2 = VW();
                if (c1175810gauVW2 != null) {
                    ViewPager.OnPageChangeListener onPageChangeListener3 = event.LIZIZ;
                    c1175810gauVW2.r = onPageChangeListener3;
                    ViewPager viewPager2 = c1175810gauVW2.f;
                    if (viewPager2 != null) {
                        viewPager2.addOnPageChangeListener(onPageChangeListener3);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void setCurrentState(int i) {
        String str;
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModelXW;
        super.setCurrentState(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultFragment: setCurrentState: ");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            str = "";
                        } else {
                            str = "页面resume";
                        }
                    } else {
                        str = "页面hide";
                    }
                } else {
                    str = "中间结果页";
                }
            } else {
                str = "搜索结果页";
            }
        } else {
            str = "中间页隐藏";
        }
        sb.append(str);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (i == 3 && (searchNewGoldTaskViewModelXW = XW()) != null) {
            searchNewGoldTaskViewModelXW.cl1();
            searchNewGoldTaskViewModelXW.p = SearchNewGoldTaskViewModel.Companion.TaskState.STOP;
            searchNewGoldTaskViewModelXW.bl1().LIZ();
            InterfaceC1163040gGJ interfaceC1163040gGJ = searchNewGoldTaskViewModelXW.r;
            if (interfaceC1163040gGJ != null) {
                interfaceC1163040gGJ.onCancel();
            }
            searchNewGoldTaskViewModelXW.dl1();
        }
    }

    public final void setSoftInputMode(int i) {
        Integer numValueOf;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openKeyboard: enable bugfix,current softInputMode: ");
        FragmentActivity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            numValueOf = Integer.valueOf(attributes.softInputMode);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", will be set: ");
        sb.append(i);
        StringBuilderCache.release(sb);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setSoftInputMode(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void xV(View view) {
        super.xV(view);
        if (!((Boolean) SearchInputMagnifierShowExp.LIZ.getValue()).booleanValue() && C1168140gOX.LJIIJJI(cX()) && !C1163010gGG.LIZ(getContext())) {
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            EditText editText = this.f;
            if (editText != null) {
                editText.setPadding(UnitUtils.dp2px(12.0d), this.f.getPaddingTop(), this.f.getPaddingRight(), this.f.getPaddingBottom());
            }
        }
    }

    public final boolean BX(FragmentActivity fragmentActivity) throws JSONException {
        Activity previousActivity;
        SearchEnterParam searchEnterParamCX;
        SerializableJson penetrateParams;
        JSONObject jSONObject;
        String str;
        Object obj;
        if (fragmentActivity != null && Intrinsics.areEqual(getEnterFrom(), "search_toufang")) {
            synchronized (ActivityUtil.INSTANCE) {
                previousActivity = ActivityStack.getPreviousActivity();
            }
            if ((previousActivity == null || (previousActivity instanceof IMainActivity)) && (searchEnterParamCX = cX()) != null && (penetrateParams = searchEnterParamCX.getPenetrateParams()) != null && (jSONObject = penetrateParams.getJSONObject()) != null) {
                try {
                    obj = jSONObject.get("search_ad_deeplink");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea22", "opseaadfe", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    Uri uri = Uri.parse(str);
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.clearQuery();
                    for (String str2 : uri.getQueryParameterNames()) {
                        if (!Intrinsics.areEqual(str2, "search_keyword") && !Intrinsics.areEqual(str2, "search_ctr_value")) {
                            builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                        }
                    }
                    SmartRouter.buildRoute(fragmentActivity, builderBuildUpon.build().toString()).open();
                } else {
                    Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(fragmentActivity.getBaseContext().getPackageManager(), fragmentActivity.getPackageName());
                    if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(67108864);
                    }
                    startActivity(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                }
                fragmentActivity.finish();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean SX(com.ss.android.ugc.aweme.search.model.SearchEnterParam r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.LJJ()
            r5 = 0
            if (r0 == 0) goto Lc6
            java.lang.String r2 = r0.getSearchFrom()
        Lb:
            if (r7 == 0) goto Lc3
            java.lang.String r1 = r7.getEnterSearchFrom()
        L11:
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L76
            if (r7 == 0) goto Lc0
            java.lang.String r1 = r7.getEnterSearchFrom()
        L21:
            java.lang.String r0 = "familiar_search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L76
            if (r7 == 0) goto Lbd
            java.lang.String r1 = r7.getEnterSearchFrom()
        L2f:
            java.lang.String r0 = "personal_homepage_search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L76
            java.lang.String r0 = "click_recom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L76
            java.lang.String r0 = "related_search_keyword"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L76
            java.lang.String r0 = "related_search_keywords"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L76
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L5d
            int r0 = r0.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L5d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.util.CommentSuggestWordMap.LIZ
            if (r5 == 0) goto Lb3
            r5.intValue()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.util.CommentSuggestWordMap.LIZ
            java.lang.Object r1 = r0.getValue()
            android.util.SparseArray r1 = (android.util.SparseArray) r1
            int r0 = r5.intValue()
            int r0 = r1.indexOfKey(r0)
            if (r0 < 0) goto Lb3
        L76:
            r2 = 1
        L77:
            if (r7 == 0) goto Lb1
            boolean r1 = r7.getShouldDismissSearchResultPageWhenBack()
        L7d:
            boolean r0 = X.C1162840gFz.LIZJ
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView r0 = r6.p
            if (r0 == 0) goto L9f
            boolean r0 = r0.getHasSugShowed()
            if (r0 != r3) goto L9f
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            X.0gFf r0 = X.C1162650gFg.LIZ(r0)
            boolean r0 = r0.b
            if (r0 != 0) goto L9f
            boolean r0 = r6.C2
            if (r0 != 0) goto L9e
            if (r2 == 0) goto L9e
        L9d:
            r4 = 1
        L9e:
            return r4
        L9f:
            boolean r0 = r6.C2
            if (r0 != 0) goto L9e
            if (r2 != 0) goto L9d
            if (r1 == 0) goto L9e
            goto L9d
        La8:
            boolean r0 = r6.C2
            if (r0 != 0) goto L9e
            if (r2 != 0) goto L9d
            if (r1 == 0) goto L9e
            goto L9d
        Lb1:
            r1 = 0
            goto L7d
        Lb3:
            java.lang.String r0 = "comment_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L76
            r2 = 0
            goto L77
        Lbd:
            r1 = r5
            goto L2f
        Lc0:
            r1 = r5
            goto L21
        Lc3:
            r1 = r5
            goto L11
        Lc6:
            r2 = r5
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.SX(com.ss.android.ugc.aweme.search.model.SearchEnterParam):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean UX(java.lang.String r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r2 = r8.cX()
            r7 = 0
            if (r2 == 0) goto L86
            boolean r1 = r2.getShouldDismissSearchResultPageWhenBack()
        Lb:
            boolean r0 = X.C1162840gFz.LIZJ
            r3 = 3
            r6 = 1
            if (r0 == 0) goto L84
            boolean r0 = X.C1162840gFz.LIZ
            if (r0 == 0) goto L17
            if (r1 == 0) goto L2b
        L17:
            boolean r0 = X.C1162840gFz.LIZIZ
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView r0 = r8.p
            int r0 = r0.getOpenSugFromState()
            if (r0 == r3) goto L2b
            if (r2 == 0) goto L84
            int r0 = r2.isEntity()
            if (r0 != 0) goto L84
        L2b:
            r5 = 1
        L2c:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchSugBackStrategyExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
            int r0 = com.ss.android.ugc.aweme.utils.SearchResultActivityStack.LIZJ
            if (r0 == r6) goto L46
            if (r0 <= r6) goto L82
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.search.activity.SearchResultActivity
            if (r0 != 0) goto L82
        L46:
            r2 = 1
        L47:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchSugBackMidScopeExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            if (r1 == 0) goto L68
            if (r1 == r6) goto L6f
            r0 = 2
            if (r1 == r0) goto L79
        L5a:
            boolean r0 = r8.RX()
            if (r0 == 0) goto L67
        L60:
            if (r4 != 0) goto L64
            if (r5 == 0) goto L67
        L64:
            if (r2 == 0) goto L67
            r7 = 1
        L67:
            return r7
        L68:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            goto L77
        L6f:
            android.content.Context r0 = r8.getContext()
            boolean r0 = X.C1168140gOX.LJIIJ(r0)
        L77:
            if (r0 == 0) goto L5a
        L79:
            com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView r0 = r8.p
            int r0 = r0.getOpenSugFromState()
            if (r0 == r3) goto L60
            goto L5a
        L82:
            r2 = 0
            goto L47
        L84:
            r5 = 0
            goto L2c
        L86:
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.UX(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void WV(boolean z) {
        Integer value;
        List<List<SearchSugEntity>> listCl1;
        NextLiveData<Integer> nextLiveDataYl1;
        NextLiveData<Boolean> nextLiveDataUl1;
        SearchEnterParam searchEnterParamCX;
        LiveData liveData;
        LiveData liveData2;
        SearchKeyboardViewModel searchKeyboardViewModelRW = RW();
        if (searchKeyboardViewModelRW != null && (liveData = (LiveData) searchKeyboardViewModelRW.f.getValue()) != null && Intrinsics.areEqual(liveData.getValue(), Boolean.TRUE)) {
            SearchKeyboardViewModel searchKeyboardViewModelRW2 = RW();
            if (searchKeyboardViewModelRW2 != null && (liveData2 = (LiveData) searchKeyboardViewModelRW2.f.getValue()) != null) {
                liveData2.setValue(Boolean.FALSE);
            }
        } else {
            AV("click_back");
        }
        if (z && (searchEnterParamCX = cX()) != null) {
            searchEnterParamCX.setGsTouchPrefetch(true);
        }
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataUl1 = searchIntermediateViewModel.ul1()) != null) {
            nextLiveDataUl1.setValue(Boolean.TRUE);
        }
        FragmentActivity activity = getActivity();
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
        if (searchIntermediateViewModel2 != null && (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) != null) {
            value = nextLiveDataYl1.getValue();
        } else {
            value = null;
        }
        C1178020geT.LJ(activity, value, TriggerCloseHalfType.CLICK_CLOSE, this);
        if (Fo(false, false)) {
            return;
        }
        SuggestViewModel suggestViewModelWW = WW();
        if (suggestViewModelWW != null && (listCl1 = suggestViewModelWW.cl1()) != null) {
            listCl1.clear();
        }
        SearchPageSlideTool.LIZLLL(new WeakReference(getActivity()), new ALambdaS963S0100000_26(this, 7));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void kW(String scene) {
        View viewFindFocus;
        final String str;
        EditText editText;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (SearchKeyboardComponentExp.LIZ()) {
            C1163230gGc c1163230gGc = this.x1;
            if (c1163230gGc != null) {
                EditText mSearchInputView = this.f;
                Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
                c1163230gGc.KT(mSearchInputView, scene);
                return;
            }
            return;
        }
        setSoftInputMode(5);
        if (!isViewValid()) {
            return;
        }
        EditText editText2 = this.f;
        if (editText2 != null) {
            editText2.requestFocus();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mSearchInputView hasFocus ");
        ViewGroup viewGroup = this.V;
        if (viewGroup != null) {
            viewFindFocus = viewGroup.findFocus();
        } else {
            viewFindFocus = null;
        }
        sb.append(viewFindFocus);
        C1181120gjT.LIZLLL("search_keyboard", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request openKeyboard on ");
        sb2.append(scene);
        C1181120gjT.LIZLLL("search_keyboard", StringBuilderCache.release(sb2));
        KeyboardUtils.openKeyboardImplicit(this.f);
        EditText editText3 = this.f;
        if (editText3 != null) {
            editText3.setCursorVisible(true);
        }
        if (isViewValid()) {
            str = "2";
        } else {
            str = "3";
        }
        if (!this.y4) {
            return;
        }
        this.y4 = false;
        long j = C011T.LIZ;
        if (j < 0 || (editText = this.f) == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0gFp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                SearchKeyboardShowMobEvent searchKeyboardShowMobEvent = new SearchKeyboardShowMobEvent();
                String statusCode = str;
                Intrinsics.checkNotNullParameter(statusCode, "statusCode");
                searchKeyboardShowMobEvent.LJJI("keyboard_status", statusCode);
                if (this.z4) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                searchKeyboardShowMobEvent.LJJI("show_keyboard_success", str2);
                searchKeyboardShowMobEvent.LJJI("show_keyboard_duration", String.valueOf(this.U));
                Intrinsics.checkNotNull(searchKeyboardShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
                searchKeyboardShowMobEvent.post();
            }
        }, j);
    }

    @Subscribe
    public final void onChangeBgColorEvent(C1163730gHQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isActive()) {
            return;
        }
        if (!event.LIZIZ) {
            ViewGroup viewGroup = this.P0;
            if (viewGroup != null) {
                viewGroup.setBackground(null);
            }
            View view = this.e;
            if (view != null) {
                view.setBackground(null);
            }
            ViewGroup viewGroup2 = this.f9496X;
            if (viewGroup2 != null) {
                viewGroup2.setBackground(null);
            }
            ViewGroup viewGroup3 = this.Z;
            if (viewGroup3 != null) {
                viewGroup3.setBackground(null);
            }
            ViewGroup viewGroup4 = this.W;
            if (viewGroup4 != null) {
                viewGroup4.setBackground(null);
            }
            ViewGroup viewGroup5 = this.V;
            if (viewGroup5 != null) {
                viewGroup5.setBackground(event.LIZ);
                return;
            }
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (this.H2 == -1) {
            this.H2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
        }
        ViewGroup viewGroup6 = this.P0;
        if (viewGroup6 != null) {
            viewGroup6.setBackground(null);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setBackgroundColor(this.H2);
        }
        ViewGroup viewGroup7 = this.f9496X;
        if (viewGroup7 != null) {
            viewGroup7.setBackgroundColor(this.H2);
        }
        ViewGroup viewGroup8 = this.Z;
        if (viewGroup8 != null) {
            viewGroup8.setBackgroundColor(this.H2);
        }
        ViewGroup viewGroup9 = this.W;
        if (viewGroup9 != null) {
            viewGroup9.setBackgroundColor(this.H2);
        }
        ViewGroup viewGroup10 = this.V;
        if (viewGroup10 == null) {
            return;
        }
        viewGroup10.setBackgroundColor(this.H2);
    }

    @Subscribe
    public final void onSelectFeedTypeBeforeSearch(C1162680gFj event) {
        Map<String, String> map;
        String str;
        SearchEnterParam searchEnterParamAl1;
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(event, "event");
        this.f9481t = C1165780gKj.LIZIZ(event.LIZ);
        if (VW() == null) {
            SearchResultParam searchResultParam = this.G3;
            if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
                searchEnterParam.setTargetTabName(event.LIZ);
            }
            C1172620gVl c1172620gVlZW = ZW();
            if (c1172620gVlZW != null && (searchEnterParamAl1 = c1172620gVlZW.al1()) != null) {
                searchEnterParamAl1.setTargetTabName(event.LIZ);
            }
        } else {
            SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
            companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity).tl1().setValue(Integer.valueOf(C1165780gKj.LIZIZ(event.LIZ)));
        }
        TabFeedModel tabFeedModel = C1165780gKj.LIZLLL(getActivity()).get(C1165780gKj.LIZIZ(event.LIZ));
        if (tabFeedModel != null && (map = tabFeedModel.extra) != null && (str = map.get("search_placeholder")) != null) {
            EventBus.getDefault().post(new C1166820gMP(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void FX(java.lang.Integer r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.FX(java.lang.Integer):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getTargetTabName(com.ss.android.ugc.aweme.search.model.SearchResultParam r9) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.getTargetTabName(com.ss.android.ugc.aweme.search.model.SearchResultParam):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public boolean handleTouchEvent(MotionEvent event) {
        boolean z;
        SearchResultParam searchResultParamLJJ;
        Editable text;
        List<String> keywordList;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        NextLiveData<Integer> nextLiveDataYl12;
        Integer value2;
        NextLiveData<Integer> nextLiveDataYl13;
        Integer value3;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataYl13 = searchIntermediateViewModel.yl1()) != null && (value3 = nextLiveDataYl13.getValue()) != null && value3.intValue() == 1) {
            return false;
        }
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
        if (searchIntermediateViewModel2 != null && (nextLiveDataYl12 = searchIntermediateViewModel2.yl1()) != null && (value2 = nextLiveDataYl12.getValue()) != null && value2.intValue() == 2) {
            return false;
        }
        SearchIntermediateViewModel searchIntermediateViewModel3 = this.A;
        if (searchIntermediateViewModel3 != null && (nextLiveDataYl1 = searchIntermediateViewModel3.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 3) {
            return false;
        }
        this.f.onTouchEvent(event);
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.o4) {
                    this.o4 = false;
                }
                return false;
            }
            if (this.o4) {
                this.o4 = false;
                return true;
            }
            EditText mSearchInputView = this.f;
            Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
            if (C1209850hTo.LIZIZ(mSearchInputView, C1195900h7J.class)) {
                return true;
            }
            return false;
        }
        EditText mSearchInputView2 = this.f;
        Intrinsics.checkNotNullExpressionValue(mSearchInputView2, "mSearchInputView");
        CharacterStyle characterStyleLIZ = C1209850hTo.LIZ(event, mSearchInputView2, ClickableSpan.class);
        EditText mSearchInputView3 = this.f;
        Intrinsics.checkNotNullExpressionValue(mSearchInputView3, "mSearchInputView");
        CharacterStyle characterStyleLIZ2 = C1209850hTo.LIZ(event, mSearchInputView3, C1195900h7J.class);
        if (characterStyleLIZ == null && characterStyleLIZ2 == null) {
            EditText mSearchInputView4 = this.f;
            Intrinsics.checkNotNullExpressionValue(mSearchInputView4, "mSearchInputView");
            SearchTool.LIZ(new ALambdaS857S0100000_26(mSearchInputView4, 152));
            Editable text2 = this.f.getText();
            if (text2 != null) {
                text2.clearSpans();
            }
            if (SettingsManager.getInstance().getIntValue("fix_search_bar_text_input", 0) == 0) {
                z = true;
            } else {
                z = false;
            }
            CharSequence keyword = null;
            if (z && ((searchResultParamLJJ = LJJ()) == null || (keywordList = searchResultParamLJJ.getKeywordList()) == null || keywordList.isEmpty())) {
                EditText editText = this.f;
                if (editText != null && (text = editText.getText()) != null) {
                    keyword = StringsKt__StringsKt.trim(text);
                }
                editText.setText(keyword);
                EditText mSearchInputView5 = this.f;
                Intrinsics.checkNotNullExpressionValue(mSearchInputView5, "mSearchInputView");
                C1167810gO0.LIZ(mSearchInputView5);
                EditText editText2 = this.f;
                editText2.setSelection(editText2.length());
                return false;
            }
            EditText editText3 = this.f;
            SearchResultParam searchResultParamLJJ2 = LJJ();
            if (searchResultParamLJJ2 != null) {
                keyword = searchResultParamLJJ2.getKeyword();
            }
            editText3.setText(keyword);
            return false;
        }
        this.o4 = true;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void lW(final SearchResultParam param) throws Resources.NotFoundException {
        List<List<SearchSugEntity>> listCl1;
        boolean zRunBackFlow;
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultFragment: openSearch. index = ");
        sb.append(param.getIndex());
        sb.append(",keyword = ");
        sb.append(param.getKeyword());
        sb.append(",searchFrom = ");
        sb.append(param.getSearchFrom());
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        C1162790gFu c1162790gFu = C1162760gFr.LIZJ;
        c1162790gFu.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c1162790gFu.LJ;
        long j2 = 0;
        if (j != 0) {
            j2 = jCurrentTimeMillis - j;
        }
        c1162790gFu.LJFF = j2;
        boolean z = C1170690gSe.LIZJ;
        if (z) {
            KW(param);
        }
        if (param.getKeyword() != null && ShareUtilImpl.LJJJLIIL().LJJIIZ()) {
            String keyword = param.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            Bundle bundle = new Bundle();
            bundle.putString("backflow_check_clipmassage", keyword);
            bundle.putBoolean("backflow_check_banobserver", false);
            bundle.putBoolean("support_backflow_self", true);
            bundle.putBoolean("backflow_check_isdeeplink", false);
            bundle.putBoolean("backflow_check_iscanshow", false);
            bundle.putBoolean("backflow_check_isteenmodeon", false);
            bundle.putBoolean("backflow_check_orientation_landscape", false);
            bundle.putBoolean("support_read_clipboard", false);
            bundle.putString("reflowtime", "search");
            Lazy lazy = SearchBackReflowSettings.LIZ;
            try {
                if (SearchAbPreloadExp.LIZIZ) {
                    booleanValue = ((Boolean) SearchBackReflowSettings.LIZ.getValue()).booleanValue();
                } else {
                    booleanValue = SettingsManager.getInstance().getBooleanValue("search_back_reflow_by_async", true);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.sea427", "genaseabacref7bas", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (booleanValue) {
                C1181120gjT.LIZLLL("SearchLog", "Async search back reflow.");
                zRunBackFlow = ShareProxyService.shareService().runBackFlow(bundle, new InterfaceC1350750l94() { // from class: X.0gFA
                    @Override // X.InterfaceC1350750l94
                    public final void onSuccess() {
                        C1181120gjT.LIZLLL("SearchLog", "回流触发成功，不走 search");
                    }

                    @Override // X.InterfaceC1350750l94
                    public final void onFailure() throws Resources.NotFoundException {
                        if (this.LIZ.isAdded()) {
                            this.LIZ.KW(param);
                            C1181120gjT.LIZLLL("SearchLog", "回流失败，走 search");
                        } else {
                            C1181120gjT.LIZLLL("SearchLog", "Fragment is not attached to host.");
                        }
                    }
                });
            } else {
                C1181120gjT.LIZLLL("SearchLog", "sync search back reflow.");
                zRunBackFlow = ShareProxyService.shareService().runBackFlow(bundle, null);
            }
            if (zRunBackFlow) {
                C1181120gjT.LIZLLL("SearchLog", "openSearch: 为分享口令或链接，被拦截");
                return;
            }
        }
        if (!z) {
            KW(param);
        }
        this.H.LIZJ();
        SuggestViewModel suggestViewModelWW = WW();
        if (suggestViewModelWW != null && (listCl1 = suggestViewModelWW.cl1()) != null) {
            listCl1.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Boolean> nextLiveDataCl1;
        NextLiveData<Integer> nextLiveDataYl1;
        super.onCreate(bundle);
        registerBtm();
        this.B.c = System.currentTimeMillis();
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZ(getContext())) {
            this.A.yl1().observe(this, new C288890BDw(new ALambdaS910S0100000_26(this, 81)));
            SearchSwipeBackViewModel searchSwipeBackViewModel = (SearchSwipeBackViewModel) this.x2.getValue();
            if (searchSwipeBackViewModel != null) {
                searchSwipeBackViewModel.Zk1(this, new C1163630gHG<>(new ALambdaS963S0100000_26(this, 8)));
            }
        }
        this.A.Ol1(RW());
        C0YVE.LIZ.addLast(new WeakReference<>(this));
        this.T = System.currentTimeMillis();
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("searchParam");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
            OX(0, (SearchResultParam) serializable);
        }
        this.z.a.observe(this, this);
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJJJ(this);
        }
        this.l4 = getActivity();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            this.A = SearchIntermediateViewModel.Companion.LIZIZ(activity);
            this.p4 = (C880470YZe) ViewModelProviders.of(activity).get(C880470YZe.class);
            SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
            if (searchIntermediateViewModel2 != null && (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) != null) {
                nextLiveDataYl1.observe(activity, new AObjectS164S0100000_26((Object) this, 55));
            }
            this.V3 = (SearchEditTextViewModel) ViewModelProviders.of(activity).get(SearchEditTextViewModel.class);
            this.L1 = new C899600ZAt(activity);
            JX(new ALambdaS551S0200000_26(this, activity, 8));
            if (C1163010gGG.LIZIZ(cX()) && (searchIntermediateViewModel = this.A) != null && (nextLiveDataCl1 = searchIntermediateViewModel.cl1()) != null) {
                nextLiveDataCl1.observe(this, new C288890BDw(new ALambdaS910S0100000_26(this, 79)));
            }
        }
        this.m4 = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 76), 7));
        if (SearchKeyboardComponentExp.LIZ()) {
            SearchComponentContext componentContext = this.I;
            Intrinsics.checkNotNullExpressionValue(componentContext, "componentContext");
            C1163230gGc c1163230gGc = new C1163230gGc(componentContext);
            this.x1 = c1163230gGc;
            c1163230gGc.LIZ();
        }
        ((C900880ZFr) this.v2.getValue()).c.observe(this, new AObjectS164S0100000_26((Object) this, 46));
        KeyEventDispatcher.Component activity2 = getActivity();
        if (activity2 != null && (activity2 instanceof InterfaceC1162440gFL)) {
            ((InterfaceC1162440gFL) activity2).LLJJIJIL(this.C4);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            AISearchBarStateViewModel.Companion.getClass();
            AISearchBarStateViewModel aISearchBarStateViewModelLIZ = AISearchBarStateViewModel.Companion.LIZ(activity3);
            aISearchBarStateViewModelLIZ.bl1().observe(activity3, new C288890BDw(new ALambdaS499S0200000_26(aISearchBarStateViewModelLIZ, this, 18)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Double] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, java.lang.Double] */
    public boolean jX(final SearchResultParam searchResultParam) throws Resources.NotFoundException {
        final Context context;
        SearchIntermediateViewModel searchIntermediateViewModel;
        SearchIntermediateViewModel searchIntermediateViewModel2;
        final EditText editText;
        int iDp2px;
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int i;
        int i2;
        String string;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        NextLiveData<Integer> nextLiveDataYl12;
        Integer value2;
        int i3 = 0;
        if (searchResultParam != null && (context = getContext()) != null && (((searchIntermediateViewModel = this.A) == null || (nextLiveDataYl12 = searchIntermediateViewModel.yl1()) == null || (value2 = nextLiveDataYl12.getValue()) == null || value2.intValue() != 1) && (((searchIntermediateViewModel2 = this.A) == null || (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) == null || (value = nextLiveDataYl1.getValue()) == null || value.intValue() != 2) && (editText = this.f) != null))) {
            if (searchResultParam.getKeywordList().size() == 1) {
                Editable text = editText.getText();
                if (text != null) {
                    text.clearSpans();
                }
                String keyword = searchResultParam.getKeyword();
                if (keyword != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) keyword).toString();
                } else {
                    string = null;
                }
                editText.setText(string);
                editText.setSelection(editText.length());
                return true;
            }
            if (searchResultParam.getKeywordList().size() > 1) {
                editText.clearFocus();
                editText.setCursorVisible(false);
                SearchTool.LIZ(new ALambdaS857S0100000_26(editText, 143));
                Editable text2 = editText.getText();
                if (text2 != null) {
                    text2.clearSpans();
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Lazy lazy = SearchInputStyleAB.LIZ;
                double d = 12.0d;
                if (!SearchInputStyleAB.LIZLLL(getEnterFrom())) {
                    iDp2px = UnitUtils.dp2px(12.0d);
                } else {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Double.valueOf(2.0d);
                    }
                    iDp2px = UnitUtils.dp2px(((Number) callScope.getCallResult().value).doubleValue());
                }
                float f = iDp2px;
                int textSize = ((int) editText.getTextSize()) + (((int) editText.getLineSpacingExtra()) * 2);
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(context)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (SearchInputStyleAB.LIZIZ(getEnterFrom())) {
                        int i4 = this.C1;
                        if (i4 != 1) {
                            if (i4 != 2) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInput);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061826);
                            }
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061825);
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
                    }
                } else {
                    int i5 = this.C1;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            Resources resources = getResources();
                            CallScope callScope2 = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope2.getHasMatched()) {
                                CallResult callResult = callScope2.getCallResult();
                                if (C1163010gGG.LIZ(context)) {
                                    i = R.color.__res_0x7f060040;
                                } else {
                                    i = R.color.__res_0x7f061844;
                                }
                                callResult.value = Integer.valueOf(i);
                            }
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, ((Number) callScope2.getCallResult().value).intValue());
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061826);
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061825);
                    }
                }
                List<String> keywordList = searchResultParam.getKeywordList();
                Intrinsics.checkNotNullExpressionValue(keywordList, "getKeywordList(...)");
                int i6 = 0;
                int length = 0;
                for (String str : keywordList) {
                    if (str != null && str.length() != 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Integer.valueOf(UnitUtils.dp2px(d)));
                        arrayList.add(Integer.valueOf(UnitUtils.dp2px(16.0d)));
                        int iDp2px2 = UnitUtils.dp2px(164.0d);
                        TextPaint paint = editText.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        String strLIZJ = C1209850hTo.LIZJ(str, iDp2px2, arrayList, paint);
                        if (!C0Z8X.LIZ(context) && this.C1 != 1) {
                            i2 = R.drawable.__res_0x7f0854b7;
                        } else {
                            i2 = R.drawable.__res_0x7f0854b8;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZJ);
                        sb.append(' ');
                        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                        spannableStringBuilder.append((CharSequence) "\u200b");
                        int i7 = i6 + 1;
                        CallScope callScope3 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope3.getHasMatched()) {
                            callScope3.getCallResult().value = Double.valueOf(24.0d);
                        }
                        spannableStringBuilder.setSpan(new C1195900h7J(context, new C1164670gIw(i6, UnitUtils.dp2px(((Number) callScope3.getCallResult().value).doubleValue()), textSize, i2, UnitUtils.dp2px(d), UnitUtils.dp2px(d), f, UnitUtils.dp2px(16.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor)), length, strLIZJ.length() + length, 33);
                        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0gMe
                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setColor(0);
                                ds.setUnderlineText(false);
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                String str2;
                                String str3;
                                int i8;
                                SearchCommonMobParam searchCommonMobParamLJII;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Editable text3 = editText.getText();
                                if (text3 != null) {
                                    SearchResultParam searchResultParam2 = searchResultParam;
                                    SearchResultFragment searchResultFragment = this;
                                    Context context2 = context;
                                    int spanStart = text3.getSpanStart(this);
                                    int spanEnd = text3.getSpanEnd(this);
                                    text3.removeSpan(this);
                                    Object[] spans = text3.getSpans(spanStart - 1, spanEnd + 1, C1195900h7J.class);
                                    Intrinsics.checkNotNull(spans);
                                    C1195900h7J c1195900h7J = (C1195900h7J) ArraysKt___ArraysKt.firstOrNull(spans);
                                    if (c1195900h7J != null) {
                                        String keyword2 = searchResultParam2.getKeyword();
                                        if (keyword2 != null) {
                                            String str4 = searchResultParam2.getKeywordList().get(c1195900h7J.b.LIZ);
                                            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                                            searchResultFragment.AX(c1195900h7J.b.LIZ, str4, keyword2);
                                            if (C1168140gOX.LJIILIIL(context2)) {
                                                str2 = "life_mall_channel_search";
                                            } else {
                                                str2 = "search_result";
                                            }
                                            ClickCapsuleWordMobEvent clickCapsuleWordMobEvent = new ClickCapsuleWordMobEvent();
                                            clickCapsuleWordMobEvent.LJJZ(keyword2);
                                            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                                            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(searchResultFragment.UW())) != null) {
                                                str3 = searchCommonMobParamLJII.LIZ;
                                            } else {
                                                str3 = null;
                                            }
                                            clickCapsuleWordMobEvent.LJJLL(str3);
                                            String str5 = searchResultParam2.getKeywordList().get(c1195900h7J.b.LIZ);
                                            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                                            clickCapsuleWordMobEvent.LJ("capsule_word", str5, c8398039t);
                                            clickCapsuleWordMobEvent.LJ("capsule_rank", String.valueOf(c1195900h7J.b.LIZ), c8398039t);
                                            if (c1195900h7J.b.LIZ == searchResultParam2.getKeywordList().size() - 1) {
                                                i8 = 1;
                                            } else {
                                                i8 = 0;
                                            }
                                            clickCapsuleWordMobEvent.LJ("is_last", String.valueOf(i8), c8398039t);
                                            clickCapsuleWordMobEvent.LJ("enter_from", str2, c8398039t);
                                            clickCapsuleWordMobEvent.post();
                                        }
                                        if (c1195900h7J.b.LIZ == searchResultParam2.getKeywordList().size() - 1) {
                                            FragmentActivity activity = searchResultFragment.getActivity();
                                            if (activity != null) {
                                                activity.finish();
                                                return;
                                            }
                                            return;
                                        }
                                        text3.removeSpan(c1195900h7J);
                                        C1172620gVl c1172620gVlZW = searchResultFragment.ZW();
                                        if (c1172620gVlZW != null) {
                                            c1172620gVlZW.Yk1(Integer.valueOf(c1195900h7J.b.LIZ), "remove_keyword_list_index");
                                        }
                                        searchResultParam2.getKeywordList().remove(c1195900h7J.b.LIZ);
                                    }
                                    SearchResultParam searchResultParamCopy = searchResultParam2.copy();
                                    StringBuilder sb2 = new StringBuilder();
                                    List<String> keywordList2 = searchResultParam2.getKeywordList();
                                    Intrinsics.checkNotNullExpressionValue(keywordList2, "getKeywordList(...)");
                                    int i9 = 0;
                                    for (Object obj : keywordList2) {
                                        int i10 = i9 + 1;
                                        if (i9 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        String str6 = (String) obj;
                                        if (i9 != 0) {
                                            sb2.append(" ");
                                        }
                                        sb2.append(str6);
                                        i9 = i10;
                                    }
                                    searchResultParamCopy.setKeyword(sb2.toString());
                                    searchResultParamCopy.setSearchFrom("search_words_delete");
                                    if (!Intrinsics.areEqual(searchResultParam2.getSearchFrom(), "click_poicard_filter") && !Intrinsics.areEqual(searchResultParam2.getSearchFrom(), "photo_filter_search") && !Intrinsics.areEqual(searchResultParam2.getSearchFrom(), "capsule_clear")) {
                                        searchResultParamCopy.targetTab = "goods";
                                    } else {
                                        searchResultParamCopy.setSearchFrom("capsule_clear");
                                        searchResultParamCopy.setPreSearchKeyword(searchResultParam2.getKeyword());
                                    }
                                    searchResultParamCopy.setOpenNewSearchContainer(false);
                                    searchResultParamCopy.resetContentFilterResultParam();
                                    searchResultFragment.lW(searchResultParamCopy);
                                }
                            }
                        }, length + 1, strLIZJ.length() + length + 1, 33);
                        length += strLIZJ.length() + 2;
                        i6 = i7;
                    }
                    i3 = 0;
                    d = 12.0d;
                }
                editText.setText(spannableStringBuilder);
                editText.setHighlightColor(i3);
                editText.setMovementMethod(SearchSpanLinkMovementMethod.LIZJ.getValue());
                editText.setSelection(spannableStringBuilder.length());
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x067d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void KW(final com.ss.android.ugc.aweme.search.model.SearchResultParam r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.KW(com.ss.android.ugc.aweme.search.model.SearchResultParam):void");
    }

    public String aX(String currentTabName, SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(currentTabName, "currentTabName");
        if (!TextUtils.isEmpty(param.targetTab) && !TextUtils.equals(currentTabName, param.targetTab)) {
            String str = param.targetTab;
            Intrinsics.checkNotNull(str);
            return str;
        }
        return currentTabName;
    }

    public final void OX(int i, SearchResultParam searchResultParam) {
        boolean zLJJIIZ;
        String searchFrom = searchResultParam.getSearchFrom();
        if (!Intrinsics.areEqual(searchFrom, "guide_search")) {
            this.P3 = searchFrom;
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(getContext());
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            if (i < 0) {
                i = 0;
            }
            C1172620gVl c1172620gVlZW = ZW();
            if (c1172620gVlZW != null) {
                c1172620gVlZW.bl1(searchResultParam, i, getTargetTabName(searchResultParam));
                return;
            }
            return;
        }
        this.G3 = searchResultParam;
    }

    public final void qX(int i, SearchEnterParam searchEnterParam) {
        if (i != 1) {
            if (i == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS2S0210000_6(this, searchEnterParam, 0));
                FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS2S0210000_6(this, searchEnterParam, 1));
                    return;
                }
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f9480m, new ACListenerS6S0110000_2(this, 16));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void rW(String str, SearchResultParam searchResultParam) {
        EditText mSearchInputView = this.f;
        Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
        if (C1209850hTo.LIZIZ(mSearchInputView, C1195900h7J.class)) {
            SearchResultParam searchResultParamTW = TW();
            if (getCurrentState() == 2 && searchResultParamTW != null && Intrinsics.areEqual(searchResultParamTW.getKeyword(), str) && searchResultParam != null) {
                searchResultParam.setKeywordList(searchResultParamTW.getKeywordList());
                searchResultParam.setBaseKeyword(searchResultParamTW.getBaseKeyword());
            }
        }
    }

    public final boolean VX(View tempBg, Function1 callback) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(tempBg, "tempBg");
        View view = (View) this.b1.getValue();
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        FrameLayout frameLayout = this.V0;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || !z2) {
            return false;
        }
        FrameLayout frameLayout2 = this.V0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (frameLayout2 != null) {
            try {
                if (frameLayout2.getVisibility() == 0) {
                    Intrinsics.checkNotNullParameter(frameLayout2, "<this>");
                    if (frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        frameLayout2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    }
                    int height = tempBg.getHeight();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && height > 0) {
                        int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, RangesKt___RangesKt.coerceAtLeast(height2 - height, 0), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), height);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 != null) {
                            callback.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.SearchPageSwipeTool", "getTabBgBitmap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public boolean hX(boolean z, boolean z2) throws Resources.NotFoundException {
        C1175810gau c1175810gauVW;
        DmtTabLayout dmtTabLayout;
        if (!z2 && C884250Yfk.LIZ() && VW() != null && (c1175810gauVW = VW()) != null && (dmtTabLayout = c1175810gauVW.f2986m) != null && (!dmtTabLayout.isShown()) && C1168140gOX.LJIIJ(getContext()) && !TextUtils.equals("general", C1165780gKj.LJ(UW())) && C1165780gKj.LIZIZ != -1 && SearchInterestChannelViewModel.p != null) {
            C1175810gau c1175810gauVW2 = VW();
            if (c1175810gauVW2 != null) {
                c1175810gauVW2.aW(C1165780gKj.LIZIZ, false);
            }
            return true;
        }
        C1175810gau c1175810gauVW3 = VW();
        if (c1175810gauVW3 != null) {
            c1175810gauVW3.LJJJJI();
        }
        if (!SX(C1168140gOX.LJIJI(requireActivity()).a)) {
            lX(z, z2);
            return true;
        }
        if (!z2 && BX(getActivity())) {
            return true;
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return false, 当前在结果页, 直接关闭SearchResultActivity.");
        return false;
    }

    public void lX(boolean z, boolean z2) {
        List<C1166300gLZ> listLIZJ;
        if (!z2) {
            if (RX()) {
                C1162650gFg.LIZ(getActivity()).d = true;
                EditText editText = this.f;
                if (editText != null) {
                    SearchTool.LIZ(new ALambdaS857S0100000_26(editText, 152));
                    editText.getText().clearSpans();
                    PX(editText);
                }
                C1166280gLX c1166280gLX = C1166270gLW.LIZ;
                if (c1166280gLX != null && (listLIZJ = c1166280gLX.LIZJ()) != null) {
                    listLIZJ.clear();
                }
                SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
                if (searchEnterParam != null) {
                    C1166270gLW.LIZIZ(searchEnterParam, true);
                }
                SearchPageSlideTool.LJI(fX(), new ALambdaS167S0110000_26(this, z, 0));
                return;
            }
            if (SearchResultActivityStack.LIZJ > 1 && (ActivityStack.getPreviousActivity() instanceof SearchResultActivity)) {
                SearchPageSlideTool.LIZLLL(new WeakReference(getActivity()), new ALambdaS167S0110000_26(this, z, 1));
                return;
            }
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(requireActivity()).a;
        if (searchEnterParam2 != null) {
            searchEnterParam2.getEnterSearchFrom();
        }
        if (!z2 && HW()) {
            SearchPageSlideTool.LIZLLL(new WeakReference(getActivity()), new ALambdaS167S0110000_26(this, z, 2));
            return;
        }
        SearchSwipeBackViewModel searchSwipeBackViewModel = (SearchSwipeBackViewModel) this.x2.getValue();
        if (searchSwipeBackViewModel != null) {
            searchSwipeBackViewModel.c = z2;
        }
        SearchPageSlideTool.LJFF(!z2, fX(), new ALambdaS22S0120000_26(this, z, z2, 0));
    }

    public final void MX(String str, String str2) {
        String str3;
        String enterSearchFrom;
        boolean z;
        FragmentActivity fragmentActivity;
        Pair<Integer, Integer> pairMl1;
        Pair<Integer, Integer> pairMl12;
        int iUW = UW();
        if (iUW == C1165780gKj.LIZIZ) {
            str3 = "general_search";
        } else if (iUW == C1165780gKj.LIZLLL) {
            str3 = "search_user";
        } else if (iUW == C1165780gKj.LJI) {
            str3 = "search_tag";
        } else if (iUW == C1165780gKj.LJFF) {
            str3 = "search_music";
        } else if (iUW == C1165780gKj.LIZJ) {
            str3 = "search_video";
        } else if (iUW == C1165780gKj.LJ) {
            str3 = "search_poi";
        } else if (iUW == C1165780gKj.LJII) {
            str3 = "search_ecommerce";
        } else if (iUW == C1165780gKj.LJIIIIZZ) {
            str3 = "search_live";
        } else if (iUW != C1165780gKj.LJIIIZ) {
            return;
        } else {
            str3 = "search_experience";
        }
        SearchEnterParam searchEnterParamCX = cX();
        if (searchEnterParamCX != null) {
            enterSearchFrom = searchEnterParamCX.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        boolean z2 = false;
        if (searchIntermediateViewModel != null && (pairMl12 = searchIntermediateViewModel.ml1()) != null && pairMl12.getFirst().intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
        if (searchIntermediateViewModel2 != null && (pairMl1 = searchIntermediateViewModel2.ml1()) != null && pairMl1.getFirst().intValue() == 2) {
            z2 = true;
        }
        if ((LW() || C1168140gOX.LJIILIIL(getContext())) && enterSearchFrom != null) {
            C1163020gGH c1163020gGH = GroupBuySearchResultPageBackToSugExp.LIZ;
            if (GroupBuySearchResultPageBackToSugExp.LIZ(cX()) && z) {
                str3 = "search_result_page";
            } else if (GroupBuySearchResultPageBackToSugExp.LIZ(cX()) && z2) {
                str3 = "search_sug_page";
            } else {
                str3 = enterSearchFrom;
            }
        }
        Map<String, Object> mapJW = JW();
        ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
        EnterSearchMobEvent enterSearchMobEvent = new EnterSearchMobEvent();
        enterSearchMobEvent.LJJIIZ(mapJW);
        enterSearchMobEvent.LJJIJIIJI(str3);
        if (str != null) {
            enterSearchMobEvent.LIZLLL("enter_type", str);
        }
        if (str2 != null) {
            enterSearchMobEvent.LIZLLL("current_page", str2);
        }
        enterSearchMobEvent.LJLJL(cX());
        String goldTypeMobParam$default = ISearchGoldService.DefaultImpls.getGoldTypeMobParam$default(iSearchGoldServiceLLLLZI, null, 1, null);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        enterSearchMobEvent.LJ("is_coin", goldTypeMobParam$default, c8398039t);
        enterSearchMobEvent.LJ("is_ad_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ad"), c8398039t);
        enterSearchMobEvent.LJ("is_ecom_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ecom"), c8398039t);
        enterSearchMobEvent.LJ("task_type", iSearchGoldServiceLLLLZI.getGoldTaskTypeParam(), c8398039t);
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        Context context = getContext();
        int iUW2 = UW();
        if (context != null && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && C1162890gG4.LIZJ(context)) {
            SearchIntermediateViewModel.Companion.getClass();
            if (SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).nl1() == 0) {
                enterSearchMobEvent.LIZLLL("enter_page", C1165780gKj.LJ(iUW2));
            }
        }
        enterSearchMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public void YV(Long l, String str) {
        String str2;
        boolean zIsPersonalSearch;
        boolean z;
        SuggestViewModel suggestViewModelWW;
        List<List<SearchSugEntity>> listCl1;
        String word;
        String id;
        String homepageMallSearchStyle;
        Word wordLJI;
        C1166810gMO value = this.E.c.Yk1().getValue();
        if (value != null) {
            str2 = value.LIZ;
        } else {
            str2 = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        if (searchEnterParamLJIJJLI != null) {
            zIsPersonalSearch = searchEnterParamLJIJJLI.isPersonalSearch();
        } else {
            zIsPersonalSearch = false;
        }
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !zIsPersonalSearch && !this.E.LIZLLL(str2)) {
            z = true;
        } else {
            str2 = str;
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultFragment: searchText = ");
        sb.append(str2);
        sb.append(", hintWord = ");
        sb.append(z);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (str2 != null && getActivity() != null && (suggestViewModelWW = WW()) != null && (listCl1 = suggestViewModelWW.cl1()) != null) {
            String str3 = ProfileManager.VERSION;
            int i = 0;
            for (Object obj : listCl1) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i3 = 0;
                for (Object obj2 : (List) obj) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchSugEntity searchSugEntity = (SearchSugEntity) obj2;
                    if (searchSugEntity != null && (wordLJI = searchSugEntity.LJI()) != null) {
                        word = wordLJI.getWord();
                    } else {
                        word = null;
                    }
                    if (Intrinsics.areEqual(word, str2)) {
                        SugInputClickMobEvent sugInputClickMobEvent = new SugInputClickMobEvent();
                        Word wordLJI2 = searchSugEntity.LJI();
                        if (wordLJI2 != null) {
                            id = wordLJI2.getId();
                        } else {
                            id = null;
                        }
                        sugInputClickMobEvent.LJJIJIL(id);
                        sugInputClickMobEvent.LJJI("words_source", "sug");
                        sugInputClickMobEvent.LJJI("words_content", searchSugEntity.LIZ());
                        if (searchSugEntity.LIZIZ() != null && searchSugEntity.LIZIZ().size() != 0) {
                            sugInputClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
                        }
                        if (i == listCl1.size() - 1) {
                            sugInputClickMobEvent.LJJI("is_last", ProfileManager.VERSION);
                        } else {
                            sugInputClickMobEvent.LJJI("is_last", "0");
                        }
                        sugInputClickMobEvent.LJJI("is_first", str3);
                        sugInputClickMobEvent.LJJI("words_position", String.valueOf(i3));
                        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
                        if (searchEnterParam != null) {
                            homepageMallSearchStyle = searchEnterParam.getHomepageMallSearchStyle();
                        } else {
                            homepageMallSearchStyle = null;
                        }
                        sugInputClickMobEvent.LJJI("search_entrance_style", homepageMallSearchStyle);
                        Map<String, C0ZDI> map = C1163810gHY.LIZ;
                        C1162890gG4.LIZ(getContext(), sugInputClickMobEvent);
                        sugInputClickMobEvent.post();
                        str3 = "0";
                    }
                    i3 = i4;
                }
                i = i2;
            }
        }
        ZV(str2, l, z);
    }

    public final void sX(boolean z, boolean z2) {
        FragmentActivity activity;
        C1162870gG2 c1162870gG2;
        if (ZX() && VisualSearchImageGuideInIntermediate.LIZ() && isViewValid() && (activity = getActivity()) != null) {
            VisualSearchImageGuideHelper visualSearchImageGuideHelperLIZ = C1162720gFn.LIZ(activity);
            if (z) {
                VisualImageGuideTracker visualImageGuideTrackerLIZIZ = C1162720gFn.LIZIZ(activity);
                if (visualImageGuideTrackerLIZIZ != null) {
                    visualImageGuideTrackerLIZIZ.trigger();
                }
                Boolean bool = VisualSearchImageGuideHelper.LJIILIIL;
                if (((Boolean) VisualSearchAdditionalImageGuide.LIZIZ.getValue()).booleanValue()) {
                    if (VisualSearchImageGuideHelper.LJIILJJIL.getValue().getInt("additional_show_times", 0) >= C1162850gG0.LIZ.LJ()) {
                        new VisualSearchImageGuideTestExitEvent().post();
                        c1162870gG2 = C1162860gG1.LIZ;
                    } else {
                        c1162870gG2 = C1162850gG0.LIZ;
                    }
                } else {
                    c1162870gG2 = C1162860gG1.LIZ;
                }
                visualSearchImageGuideHelperLIZ.getClass();
                Intrinsics.checkNotNullParameter(c1162870gG2, "<set-?>");
                visualSearchImageGuideHelperLIZ.LJIIJJI = c1162870gG2;
                if (C1166790gMM.LIZIZ() && (Build.VERSION.SDK_INT < 33 || !SearchTarget15CompatExp.LIZ() ? !C1166790gMM.LIZJ(activity, "android.permission.READ_EXTERNAL_STORAGE") : !C1166790gMM.LIZJ(activity, "android.permission.READ_MEDIA_IMAGES")) && VisualSearchImageGuideHelper.LJIILL.getValue().isLogin()) {
                    if (visualSearchImageGuideHelperLIZ.LIZIZ().getInt("continuation_no_click_times", 0) >= visualSearchImageGuideHelperLIZ.LJIIJJI.LJI()) {
                        VisualSearchImageGuideFailEvent visualSearchImageGuideFailEvent = new VisualSearchImageGuideFailEvent();
                        visualSearchImageGuideFailEvent.LJLLI(visualSearchImageGuideHelperLIZ.LJIIJJI.LIZLLL());
                        int iLJI = visualSearchImageGuideHelperLIZ.LJIIJJI.LJI();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("conti_");
                        sb.append(iLJI);
                        sb.append("_miss_click");
                        visualSearchImageGuideFailEvent.LJJI("fail_type", StringBuilderCache.release(sb));
                        visualSearchImageGuideFailEvent.LJLJLJ(visualSearchImageGuideHelperLIZ.LJIIJJI.LJII);
                        visualSearchImageGuideFailEvent.post();
                    } else {
                        visualSearchImageGuideHelperLIZ.LIZJ(this.k, activity, new ALambdaS857S0100000_26(this, 144), new ALambdaS96S0110000_26(this, z2, 0));
                        return;
                    }
                }
                Task.callInBackground(new ACallableS11S1000000_26(null, 3));
                if (z2) {
                    rX();
                    return;
                }
                return;
            }
            DuxPopover duxPopover = visualSearchImageGuideHelperLIZ.LIZ;
            if (duxPopover == null || !duxPopover.isShowing() || !visualSearchImageGuideHelperLIZ.LJIIIZ) {
                return;
            }
            visualSearchImageGuideHelperLIZ.LJIIIIZZ = false;
            DuxPopover duxPopover2 = visualSearchImageGuideHelperLIZ.LIZ;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            VisualSearchImageGuideHideEvent visualSearchImageGuideHideEvent = new VisualSearchImageGuideHideEvent();
            visualSearchImageGuideHideEvent.LJLLI(visualSearchImageGuideHelperLIZ.LJIIJJI.LIZLLL());
            visualSearchImageGuideHideEvent.LJLJLLL(visualSearchImageGuideHelperLIZ.LJII);
            visualSearchImageGuideHideEvent.LJJI("hide_type", "loose_focus");
            visualSearchImageGuideHideEvent.LJLL(Long.valueOf(visualSearchImageGuideHelperLIZ.LIZLLL));
            visualSearchImageGuideHideEvent.LJLJLJ(visualSearchImageGuideHelperLIZ.LJIIJJI.LJII);
            visualSearchImageGuideHideEvent.post();
        }
    }

    public boolean Fo(boolean z, boolean z2) {
        String enterSearchFrom;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        String str2;
        String enterSearchFrom2;
        String groupId;
        Activity previousActivity;
        FragmentActivity activity;
        String keyword;
        String string;
        SearchEnterParam searchEnterParamCX;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        String enterSearchFrom3;
        String groupId2;
        String keyword2;
        String groupId3;
        Integer num;
        C880470YZe c880470YZe = this.p4;
        if (c880470YZe != null) {
            Integer value2 = c880470YZe.a.getValue();
            if (value2 != null && value2.intValue() == 0 && ((num = c880470YZe.b) == null || num.intValue() != 1)) {
                if (!z2) {
                    return true;
                }
            } else {
                c880470YZe.Yk1(1);
                c880470YZe.c = false;
            }
        }
        VosComponentImpl vosComponentImpl = this.v1;
        if (vosComponentImpl != null && vosComponentImpl.zR()) {
            VosComponentImpl vosComponentImpl2 = this.v1;
            if (vosComponentImpl2 != null) {
                vosComponentImpl2.LJIIZILJ();
            }
            if (!z2) {
                return true;
            }
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed. fromSystem=" + z);
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(requireActivity()).a;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        String str3 = "";
        if (TextUtils.equals(enterSearchFrom, "homepage_long_video")) {
            try {
                ViewGroup viewGroup = this.f9497Y;
                if (viewGroup != null) {
                    viewGroup.setTransitionName("");
                }
                View view = getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ka__res_0x7f0a4648)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTransitionName("");
                }
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea22", "hbacpre6", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.sea22", "hbacpre6", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        if (z) {
            str = "slip_back";
        } else {
            str = "click_back";
        }
        int currentState = getCurrentState();
        if (currentState != 2) {
            if (currentState != 3) {
                str2 = "";
            } else if (this.p.LIZJ()) {
                str2 = "sug";
            } else {
                str2 = "search_middle_page";
            }
        } else {
            str2 = "search_result_page";
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(requireActivity()).a;
        Map<String, Object> mapJW = JW();
        SearchBarClickMobEvent searchBarClickMobEvent = new SearchBarClickMobEvent(0);
        searchBarClickMobEvent.LJJIIZ(mapJW);
        if (searchEnterParam2 != null) {
            enterSearchFrom2 = searchEnterParam2.getEnterSearchFrom();
        } else {
            enterSearchFrom2 = null;
        }
        searchBarClickMobEvent.LJJIJIIJI(enterSearchFrom2);
        if (searchEnterParam2 != null) {
            groupId = searchEnterParam2.getGroupId();
        } else {
            groupId = null;
        }
        searchBarClickMobEvent.LJJIJIL(groupId);
        searchBarClickMobEvent.LJJI("bar_name", str);
        searchBarClickMobEvent.LJJI("search_current_page", str2);
        searchBarClickMobEvent.post();
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null) {
            if (value.intValue() == 0) {
                return hX(z, z2);
            }
            if (value.intValue() == 2 || value.intValue() == 3) {
                SuggestViewModel suggestViewModelWW = WW();
                if (suggestViewModelWW != null) {
                    SearchEnterParam searchEnterParam3 = C1168140gOX.LJIJI(getActivity()).a;
                    if (searchEnterParam3 != null) {
                        groupId3 = searchEnterParam3.getGroupId();
                    } else {
                        groupId3 = null;
                    }
                    suggestViewModelWW.fl1(enterSearchFrom, groupId3);
                }
                SuggestViewModel suggestViewModelWW2 = WW();
                if (suggestViewModelWW2 != null) {
                    suggestViewModelWW2.Zk1();
                }
                if (TX()) {
                    SearchPageSlideTool.LJII(!z2, fX(), new ALambdaS22S0120000_26(this, z, z2, 1));
                    StayEnterSearchViewModel stayEnterSearchViewModel = this.y;
                    if (stayEnterSearchViewModel != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        stayEnterSearchViewModel.gl1("sug");
                        stayEnterSearchViewModel.kl1(false);
                        SearchEnterParam searchEnterParamCX2 = cX();
                        if (searchEnterParamCX2 == null || (enterSearchFrom3 = searchEnterParamCX2.getEnterSearchFrom()) == null) {
                            enterSearchFrom3 = "";
                        }
                        stayEnterSearchViewModel.setEnterFrom(enterSearchFrom3);
                        SearchEnterParam searchEnterParamCX3 = cX();
                        if (searchEnterParamCX3 == null || (groupId2 = searchEnterParamCX3.getGroupId()) == null) {
                            groupId2 = "";
                        }
                        stayEnterSearchViewModel.dl1(groupId2);
                        stayEnterSearchViewModel.el1(jCurrentTimeMillis);
                        stayEnterSearchViewModel.ll1(jCurrentTimeMillis);
                        SearchResultParam searchResultParamLJJ = LJJ();
                        if (searchResultParamLJJ != null && (keyword2 = searchResultParamLJJ.getKeyword()) != null) {
                            str3 = keyword2;
                        }
                        stayEnterSearchViewModel.jl1(str3);
                        stayEnterSearchViewModel.hl1(jCurrentTimeMillis);
                        stayEnterSearchViewModel.al1();
                        return true;
                    }
                    return true;
                }
                if (!z2 && UX(enterSearchFrom)) {
                    if (HW()) {
                        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return false, 当前在中间页的Sug页, 点击返回 -> 跳过中间页");
                        return false;
                    }
                    SearchPageSlideTool.LJIIIIZZ(true, fX(), new ALambdaS22S0120000_26(this, z, z2, 2));
                    C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在中间页的Sug页, 返回到中间页");
                    return true;
                }
                C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return false, 当前在Sug页面, 返回上一个页面.");
                AV("close_sug");
                if (z2 || !BX(getActivity())) {
                    return false;
                }
                return true;
            }
        }
        if (Intrinsics.areEqual(getEnterFrom(), "search_widget") || Intrinsics.areEqual(getEnterFrom(), "ai_chat_setting") || Intrinsics.areEqual(getEnterFrom(), "search_ai_widget") || ((searchEnterParamCX = cX()) != null && searchEnterParamCX.getColdBack2Feed())) {
            C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在来自于Widget的结果页, 关闭SearchResultActivity.");
            synchronized (ActivityUtil.INSTANCE) {
                previousActivity = ActivityStack.getPreviousActivity();
            }
            if (previousActivity == null && (activity = getActivity()) != null) {
                Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(activity.getBaseContext().getPackageManager(), activity.getPackageName());
                if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                    intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(67108864);
                }
                startActivity(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                activity.finish();
                return true;
            }
        }
        if (!z2) {
            if (this.o3) {
                this.o3 = false;
                setCurrentState(2);
                this.f.setCursorVisible(false);
                aW(true);
                C1175810gau c1175810gauVW = VW();
                if (c1175810gauVW != null) {
                    Editable text = this.f.getText();
                    if (text == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    c1175810gauVW.NV(string);
                }
                if (!jX(LJJ()) && !kX(LJJ())) {
                    SearchResultParam searchResultParamLJJ2 = LJJ();
                    if (searchResultParamLJJ2 != null && (keyword = searchResultParamLJJ2.getKeyword()) != null) {
                        str3 = keyword;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        this.f.setText(str3);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            if (BX(getActivity())) {
                return true;
            }
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return false，返回中间页.");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0289  */
    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(final android.view.View r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchResultFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void iX(boolean z, String str, SearchEnterParam searchEnterParam) {
        String str2;
        String groupId;
        String str3;
        C1175810gau c1175810gauVW;
        SearchEnterParam searchEnterParamCX;
        if (z && (searchEnterParamCX = cX()) != null) {
            searchEnterParamCX.setGsTouchPrefetch(true);
        }
        int currentState = getCurrentState();
        if (currentState == 2) {
            str2 = "search_result_page";
        } else if (currentState != 3) {
            str2 = "";
        } else {
            str2 = "sug";
        }
        Map<String, Object> mapJW = JW();
        SearchBarClickMobEvent searchBarClickMobEvent = new SearchBarClickMobEvent(0);
        searchBarClickMobEvent.LJJIIZ(mapJW);
        searchBarClickMobEvent.LJJIJIIJI(str);
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        searchBarClickMobEvent.LJJIJIL(groupId);
        searchBarClickMobEvent.LJJI("bar_name", "click_clear");
        searchBarClickMobEvent.LJJI("search_current_page", str2);
        searchBarClickMobEvent.post();
        SearchMiddlePageClickMobEvent searchMiddlePageClickMobEvent = new SearchMiddlePageClickMobEvent();
        searchMiddlePageClickMobEvent.LJJLIIIJLLLLLLLZ(NV());
        searchMiddlePageClickMobEvent.LJJI("button_type", "clear_keywords");
        searchMiddlePageClickMobEvent.LJJIJIIJI(getEnterFrom());
        searchMiddlePageClickMobEvent.LJLJL();
        searchMiddlePageClickMobEvent.post();
        if (getCurrentState() == 2 && (c1175810gauVW = VW()) != null) {
            c1175810gauVW.LJJJJI();
        }
        this.f.setText("");
        this.f.requestFocus();
        EditText mSearchInputView = this.f;
        Intrinsics.checkNotNullExpressionValue(mSearchInputView, "mSearchInputView");
        SearchTool.LIZ(new ALambdaS857S0100000_26(mSearchInputView, 152));
        EditText editText = this.f;
        editText.setSelection(editText.length());
        this.f.setCursorVisible(true);
        C1162760gFr.LJIIIIZZ();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0Z1B.LIZIZ(activity, AFLambdaS384S0000000_26.get$arr$(25));
        }
        kW("click_clear");
        if (!LW()) {
            MX(null, null);
            return;
        }
        if (Intrinsics.areEqual(str2, "search_result_page")) {
            str3 = "result_page";
        } else {
            str3 = "middle_page";
        }
        MX("page", str3);
    }

    public final void nX(int i, Integer num, C1018303rm c1018303rm, C1018303rm c1018303rm2) {
        C1162300gF7 c1162300gF7;
        C1162300gF7 c1162300gF72;
        C1162300gF7 c1162300gF73;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    this.D4 = null;
                    ViewGroup viewGroup = this.P0;
                    if (viewGroup != null && (c1162300gF73 = (C1162300gF7) this.E4.getValue()) != null) {
                        c1162300gF73.LIZ(viewGroup);
                    }
                    if (c1018303rm2 != null) {
                        c1018303rm2.LJ();
                        c1018303rm2.LIZJ();
                    }
                    if (c1018303rm != null) {
                        c1018303rm.LIZJ();
                        return;
                    }
                    return;
                }
                return;
            }
            if (num != null && (num.intValue() == 1 || num.intValue() == 2)) {
                return;
            }
            ViewGroup viewGroup2 = this.P0;
            if (viewGroup2 != null && (c1162300gF72 = (C1162300gF7) this.E4.getValue()) != null) {
                if (c1162300gF72.LIZIZ.containsKey(viewGroup2)) {
                    c1162300gF72.LIZ(viewGroup2);
                }
                final Context context = c1162300gF72.LIZ;
                View view = new View(context) { // from class: X.03w9
                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (Boolean.TRUE != null) {
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                                    v2.LIZJ(true, event, this);
                                    return true;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.ClickInterceptorView$disableClicks$overlay$1", "com_ss_android_ugc_aweme_search_swipeback_ClickInterceptorView$disableClicks$overlay$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(viewGroup2.getWidth(), viewGroup2.getHeight()));
                view.setX(0.0f);
                view.setY(0.0f);
                viewGroup2.addView(view);
                c1162300gF72.LIZIZ.put(viewGroup2, view);
            }
            if (c1018303rm2 != null) {
                c1018303rm2.LIZIZ();
            }
            if (c1018303rm != null) {
                c1018303rm.LIZIZ();
            }
            if (c1018303rm2 != null) {
                c1018303rm2.LIZ();
            }
            if (c1018303rm == null) {
                return;
            }
            c1018303rm.LIZ();
            return;
        }
        this.D4 = null;
        ViewGroup viewGroup3 = this.P0;
        if (viewGroup3 != null && (c1162300gF7 = (C1162300gF7) this.E4.getValue()) != null) {
            c1162300gF7.LIZ(viewGroup3);
        }
        if (c1018303rm2 != null) {
            c1018303rm2.LJ();
        }
        if (c1018303rm != null) {
            c1018303rm.LJ();
        }
        if (c1018303rm2 != null) {
            c1018303rm2.LIZJ();
        }
        if (c1018303rm == null) {
            return;
        }
        c1018303rm.LIZJ();
    }

    public final void CW(String str, String str2, String str3, boolean z, boolean z2) {
        SearchResultActivity searchResultActivity;
        FragmentActivity activity = getActivity();
        if ((activity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) activity) != null) {
            searchResultActivity.c4(str, str2, str3, z, z2);
        }
    }
}
