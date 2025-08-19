package com.bytedance.ies.ugc.aweme.dito.core.viewmodel;

import X.C1758200vkF;
import X.C1906430zbK;
import X.C1906790zbu;
import X.C1908070zdy;
import X.C1908080zdz;
import X.C1908090ze0;
import X.C1908480zed;
import X.C1908530zei;
import X.C1908960zfP;
import X.C1909340zg1;
import X.C1909560zgN;
import X.C1909670zgY;
import X.C1909770zgi;
import X.C1909810zgm;
import X.C1909820zgn;
import X.C1909850zgq;
import X.C1909870zgs;
import X.C1910280zhX;
import X.C1910940zib;
import X.C1911190zj0;
import X.C1911490zjU;
import X.C1911510zjW;
import X.C1912740zlV;
import X.C1912820zld;
import X.C1912840zlf;
import X.C1913510zmk;
import X.C1915890zqa;
import X.C1915900zqb;
import X.C1915910zqc;
import X.C1915920zqd;
import X.C1916670zrq;
import X.InterfaceC1910930zia;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoDataCenter implements InterfaceC1910930zia {
    public static final /* synthetic */ int d = 0;
    public InterfaceC1910930zia a;
    public final C1910940zib<C1908960zfP> createDitoComponentModel;
    public final C1910940zib<C1908960zfP> ditoDataParse;
    public final C1910940zib<C1908960zfP> ditoDataRefresh;
    public final C1910940zib<C1908960zfP> ditoDataUpdate;
    public final C1910940zib<C1908960zfP> ditoLayoutInflate;
    public final C1910940zib<C1909870zgs> ditoParamsBuild;
    public final C1910940zib<C1908960zfP> ditoParamsInit;
    public final C1910940zib<C1908960zfP> ditoParseBuildNodeTree;
    public final C1910940zib<C1908960zfP> ditoParseCreateModel;
    public final C1910940zib<C1908960zfP> ditoParseMergeNodeTree;
    public final C1910940zib<C1908960zfP> ditoViewInit;
    public C1915910zqc<Object> highlight;
    public final C1915920zqd<Map<String, DitoActionModel>> pageStatusViewActions;
    public final Map<String, MutableLiveData<JSONObject>> b = new LinkedHashMap();
    public final Map<String, MutableLiveData<Object>> c = new LinkedHashMap();
    public final C1915910zqc<Pair<Integer, Integer>> pageStatusLiveData = new C1915910zqc<>(null, null);
    public final C1915910zqc<Pair<String, Integer>> updateStatusView = new C1915910zqc<>(null, null);
    public final C1915910zqc<LayoutTypology> layoutTypology = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onAttach = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onCreate = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onCreateView = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onViewCreate = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onActivityCreate = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onStart = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onResume = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906790zbu> onFmp = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onPause = new C1915910zqc<>(null, null);
    public final C1915910zqc<Boolean> onAppEnterBackground = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onStop = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onDestroyView = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onDestroy = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1906430zbK> onDetach = new C1915910zqc<>(null, null);
    public final C1915910zqc<Boolean> onHiddenChanged = new C1915910zqc<>(null, null);
    public final C1915910zqc<DitoPageInfo> pageInfoCreate = new C1915910zqc<>(null, null);
    public final C1915920zqd<C1909560zgN> componentCreate = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentPreload = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentBindData = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentBindFinish = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentResume = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentFcp = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentPause = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentUnBindData = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentDestroy = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentShow = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentCompleteShow = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentStatusCompleteShow = new C1915920zqd<>();
    public final C1915920zqd<C1909560zgN> componentSizeChange = new C1915920zqd<>();
    public final C1910940zib<BaseDitoModel<?>> modelCreate = new C1910940zib<>();
    public final C1915920zqd<BaseDitoModel<?>> modelDestroy = new C1915920zqd<>();
    public final C1915910zqc<Object> pageErrorLiveData = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1909340zg1> actionCallback = new C1915910zqc<>(null, null);
    public final C1910940zib<C1908530zei> ditoRequestProcess = new C1910940zib<>();
    public final C1910940zib<C1913510zmk> ditoExceptionLiveData = new C1910940zib<>();
    public final C1915920zqd<C1909810zgm> listScroll = new C1915920zqd<>();
    public final C1915920zqd<Integer> listScrollState = new C1915920zqd<>();
    public final C1915920zqd<Pair<Integer, Integer>> updateRecyclePoolSize = new C1915920zqd<>();
    public final C1915920zqd<Boolean> slideToBottom = new C1915920zqd<>();
    public final C1915920zqd<C1909820zgn> cacheGroup = new C1915920zqd<>();
    public final C1915920zqd<C1909850zgq> getCacheGroup = new C1915920zqd<>();
    public final C1915920zqd<Boolean> request = new C1915920zqd<>();
    public final C1915920zqd<C1908480zed> requestParams = new C1915920zqd<>();
    public C1915920zqd<C1912820zld> updateStickView = new C1915920zqd<>();
    public C1915920zqd<C1911190zj0> hasStick = new C1915920zqd<>();
    public final C1915920zqd<C1908080zdz> stickState = new C1915920zqd<>();
    public C1915920zqd<C1908090ze0> scrollSubStickView = new C1915920zqd<>();
    public C1915920zqd<C1912740zlV> subStickState = new C1915920zqd<>();
    public C1915920zqd<C1912840zlf> subStickViewHeightChanged = new C1915920zqd<>();
    public final C1915920zqd<C1908070zdy> updateStickViewWrapperBackground = new C1915920zqd<>();
    public C1915920zqd<C1909770zgi> appendModel = new C1915920zqd<>();
    public C1915920zqd<BaseDitoModel<?>> removeModel = new C1915920zqd<>();
    public final C1915920zqd<BaseDitoModel<?>> updateModel = new C1915920zqd<>();
    public final C1915920zqd<C1911490zjU> topModel = new C1915920zqd<>();
    public final C1915920zqd<C1911490zjU> smoothTopModel = new C1915920zqd<>();
    public final C1915920zqd<C1911510zjW> anchorPageTopModel = new C1915920zqd<>();
    public final C1915920zqd<Integer> smoothScrollState = new C1915920zqd<>();
    public C1915920zqd<Boolean> backClickLiveData = new C1915920zqd<>();
    public final C1915910zqc<C1909670zgY> ditoRequestLiveData = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1758200vkF> ditoTreeNodeWakeUpLiveData = new C1915910zqc<>(null, null);
    public final C1915910zqc<List<BaseDitoModel<?>>> updateHeaderContainer = new C1915910zqc<>(null, null);
    public final C1915910zqc<List<BaseDitoModel<?>>> updateFloatContainer = new C1915910zqc<>(null, null);
    public final C1915910zqc<List<BaseDitoModel<?>>> updateBackgroundContainer = new C1915910zqc<>(null, null);
    public final C1915910zqc<List<BaseDitoModel<?>>> updateFooterContainer = new C1915910zqc<>(null, null);
    public final C1915910zqc<Pair<List<BaseDitoModel<?>>, List<DitoUpdateData>>> updateBodyContainer = new C1915910zqc<>(null, null);
    public final C1915920zqd<List<BaseDitoModel<?>>> updateBodyData = new C1915920zqd<>();
    public final C1915910zqc<C1910280zhX> updateHeaderContainerNew = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1910280zhX> updateBodyContainerNew = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1910280zhX> updateFooterContainerNew = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1910280zhX> updateFloatContainerNew = new C1915910zqc<>(null, null);
    public final C1915910zqc<C1910280zhX> updateBackgroundContainerNew = new C1915910zqc<>(null, null);
    public final C1915910zqc<Integer> headContainerHeightChanged = new C1915910zqc<>(null, null);
    public final C1915920zqd<Function1<DitoFragment, Unit>> getFragment = new C1915920zqd<>();
    public final C1915910zqc<Function1<Map<String, ? extends View>, Unit>> getContainerMap = new C1915910zqc<>(null, null);
    public final C1915920zqd<Function1<List<? extends ViewGroup>, Unit>> getRecycleVisibleList = new C1915920zqd<>();
    public final C1915920zqd<C1909810zgm> ditoContainerScrollDistance = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerCollapsedOffset = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerHalfExpandedOffset = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerScrollState = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerRvTop = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerStartClose = new C1915920zqd<>();
    public final C1915920zqd<Integer> halfContainerStartShow = new C1915920zqd<>();
    public final C1915920zqd<Integer> fullPageUnfold = new C1915920zqd<>();
    public final C1915920zqd<Integer> fullPageScrollBack = new C1915920zqd<>();

    public final C1915910zqc<C1909340zg1> LIZJ() {
        return this.actionCallback;
    }

    public final C1915920zqd<C1911510zjW> LIZLLL() {
        return this.anchorPageTopModel;
    }

    public final C1915920zqd<C1909770zgi> LJ() {
        return this.appendModel;
    }

    public final C1915920zqd<Boolean> LJFF() {
        return this.backClickLiveData;
    }

    public final C1915920zqd<C1909820zgn> LJI() {
        return this.cacheGroup;
    }

    public final C1915920zqd<C1909560zgN> LJII() {
        return this.componentBindData;
    }

    public final C1915920zqd<C1909560zgN> LJIIIIZZ() {
        return this.componentBindFinish;
    }

    public final C1915920zqd<C1909560zgN> LJIIIZ() {
        return this.componentCompleteShow;
    }

    public final C1915920zqd<C1909560zgN> LJIIJ() {
        return this.componentCreate;
    }

    public final C1915920zqd<C1909560zgN> LJIIJJI() {
        return this.componentDestroy;
    }

    public final C1915920zqd<C1909560zgN> LJIIL() {
        return this.componentFcp;
    }

    public final C1915920zqd<C1909560zgN> LJIILIIL() {
        return this.componentPause;
    }

    public final C1915920zqd<C1909560zgN> LJIILJJIL() {
        return this.componentPreload;
    }

    public final C1915920zqd<C1909560zgN> LJIILL() {
        return this.componentResume;
    }

    public final C1915920zqd<C1909560zgN> LJIILLIIL() {
        return this.componentShow;
    }

    public final C1915920zqd<C1909560zgN> LJIIZILJ() {
        return this.componentSizeChange;
    }

    public final C1915920zqd<C1909560zgN> LJIJ() {
        return this.componentStatusCompleteShow;
    }

    public final C1915920zqd<C1909560zgN> LJIJI() {
        return this.componentUnBindData;
    }

    public final C1910940zib<C1908960zfP> LJIJJ() {
        return this.createDitoComponentModel;
    }

    public final C1915920zqd<C1909810zgm> LJIJJLI() {
        return this.ditoContainerScrollDistance;
    }

    public final C1910940zib<C1908960zfP> LJIL() {
        return this.ditoDataParse;
    }

    public final C1910940zib<C1908960zfP> LJJ() {
        return this.ditoDataRefresh;
    }

    public final C1910940zib<C1908960zfP> LJJI() {
        return this.ditoDataUpdate;
    }

    public final C1910940zib<C1913510zmk> LJJIFFI() {
        return this.ditoExceptionLiveData;
    }

    public final C1910940zib<C1908960zfP> LJJII() {
        return this.ditoLayoutInflate;
    }

    public final C1910940zib<C1909870zgs> LJJIII() {
        return this.ditoParamsBuild;
    }

    public final C1910940zib<C1908960zfP> LJJIIJ() {
        return this.ditoParamsInit;
    }

    public final C1910940zib<C1908960zfP> LJJIIJZLJL() {
        return this.ditoParseBuildNodeTree;
    }

    public final C1910940zib<C1908960zfP> LJJIIZ() {
        return this.ditoParseCreateModel;
    }

    public final C1910940zib<C1908960zfP> LJJIIZI() {
        return this.ditoParseMergeNodeTree;
    }

    public final C1915910zqc<C1909670zgY> LJJIJ() {
        return this.ditoRequestLiveData;
    }

    public final C1910940zib<C1908530zei> LJJIJIIJI() {
        return this.ditoRequestProcess;
    }

    public final C1915910zqc<C1758200vkF> LJJIJIIJIL() {
        return this.ditoTreeNodeWakeUpLiveData;
    }

    public final C1910940zib<C1908960zfP> LJJIJIL() {
        return this.ditoViewInit;
    }

    public final C1915920zqd<Integer> LJJIJL() {
        return this.fullPageScrollBack;
    }

    public final C1915920zqd<C1909850zgq> LJJIJLIJ() {
        return this.getCacheGroup;
    }

    public final C1915910zqc<Function1<Map<String, ? extends View>, Unit>> LJJIL() {
        return this.getContainerMap;
    }

    public final C1915920zqd<Function1<List<? extends ViewGroup>, Unit>> LJJIZ() {
        return this.getRecycleVisibleList;
    }

    public final C1915920zqd<Integer> LJJJ() {
        return this.halfContainerCollapsedOffset;
    }

    public final C1915920zqd<Integer> LJJJI() {
        return this.halfContainerHalfExpandedOffset;
    }

    public final C1915920zqd<Integer> LJJJIL() {
        return this.halfContainerRvTop;
    }

    public final C1915920zqd<Integer> LJJJJ() {
        return this.halfContainerScrollState;
    }

    public final C1915920zqd<Integer> LJJJJI() {
        return this.halfContainerStartClose;
    }

    public final C1915920zqd<Integer> LJJJJIZL() {
        return this.halfContainerStartShow;
    }

    public final C1915920zqd<C1911190zj0> LJJJJJ() {
        return this.hasStick;
    }

    public final C1915910zqc<Integer> LJJJJJL() {
        return this.headContainerHeightChanged;
    }

    public final C1915910zqc<LayoutTypology> LJJJJL() {
        return this.layoutTypology;
    }

    public final C1915920zqd<C1909810zgm> LJJJJLI() {
        return this.listScroll;
    }

    public final C1915920zqd<Integer> LJJJJLL() {
        return this.listScrollState;
    }

    public final C1910940zib<BaseDitoModel<?>> LJJJJZI() {
        return this.modelCreate;
    }

    public final C1915910zqc<C1906430zbK> LJJJLIIL() {
        return this.onActivityCreate;
    }

    public final C1915910zqc<Boolean> LJJJLL() {
        return this.onAppEnterBackground;
    }

    public final C1915910zqc<C1906430zbK> LJJJLZIJ() {
        return this.onAttach;
    }

    public final C1915910zqc<C1906430zbK> LJJJZ() {
        return this.onCreate;
    }

    public final C1915910zqc<C1906430zbK> LJJL() {
        return this.onCreateView;
    }

    public final C1915910zqc<C1906430zbK> LJJLI() {
        return this.onDestroy;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIIJ() {
        return this.onDestroyView;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIJ() {
        return this.onDetach;
    }

    public final C1915910zqc<C1906790zbu> LJJLIIIJILLIZJL() {
        return this.onFmp;
    }

    public final C1915910zqc<Boolean> LJJLIIIJJI() {
        return this.onHiddenChanged;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIJJIZ() {
        return this.onPause;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIJL() {
        return this.onResume;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIJLJLI() {
        return this.onStart;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIIJLLLLLLLZ() {
        return this.onStop;
    }

    public final C1915910zqc<C1906430zbK> LJJLIIJ() {
        return this.onViewCreate;
    }

    public final C1915910zqc<DitoPageInfo> LJJLJ() {
        return this.pageInfoCreate;
    }

    public final C1915910zqc<Pair<Integer, Integer>> LJJLJLI() {
        return this.pageStatusLiveData;
    }

    public final C1915920zqd<Map<String, DitoActionModel>> LJJLL() {
        return this.pageStatusViewActions;
    }

    public final C1915920zqd<BaseDitoModel<?>> LJJZ() {
        return this.removeModel;
    }

    public final C1915920zqd<Boolean> LJJZZI() {
        return this.request;
    }

    public final C1915920zqd<C1908480zed> LJJZZIII() {
        return this.requestParams;
    }

    public final C1915920zqd<C1908090ze0> LJL() {
        return this.scrollSubStickView;
    }

    public final C1915920zqd<Boolean> LJLI() {
        return this.slideToBottom;
    }

    public final C1915920zqd<Integer> LJLIIIL() {
        return this.smoothScrollState;
    }

    public final C1915920zqd<C1911490zjU> LJLIIL() {
        return this.smoothTopModel;
    }

    public final C1915920zqd<C1908080zdz> LJLIL() {
        return this.stickState;
    }

    public final C1915920zqd<C1912740zlV> LJLILLLLZI() {
        return this.subStickState;
    }

    public final C1915920zqd<C1912840zlf> LJLJI() {
        return this.subStickViewHeightChanged;
    }

    public final C1915920zqd<C1911490zjU> LJLJJI() {
        return this.topModel;
    }

    public final C1915910zqc<List<BaseDitoModel<?>>> LJLJJL() {
        return this.updateBackgroundContainer;
    }

    public final C1915910zqc<C1910280zhX> LJLJJLL() {
        return this.updateBackgroundContainerNew;
    }

    public final C1915910zqc<Pair<List<BaseDitoModel<?>>, List<DitoUpdateData>>> LJLJL() {
        return this.updateBodyContainer;
    }

    public final C1915910zqc<C1910280zhX> LJLJLJ() {
        return this.updateBodyContainerNew;
    }

    public final C1915920zqd<List<BaseDitoModel<?>>> LJLJLLL() {
        return this.updateBodyData;
    }

    public final C1915910zqc<List<BaseDitoModel<?>>> LJLL() {
        return this.updateFloatContainer;
    }

    public final C1915910zqc<C1910280zhX> LJLLI() {
        return this.updateFloatContainerNew;
    }

    public final C1915910zqc<List<BaseDitoModel<?>>> LJLLILLLL() {
        return this.updateFooterContainer;
    }

    public final C1915910zqc<C1910280zhX> LJLLJ() {
        return this.updateFooterContainerNew;
    }

    public final C1915910zqc<List<BaseDitoModel<?>>> LJLLL() {
        return this.updateHeaderContainer;
    }

    public final C1915910zqc<C1910280zhX> LJLLLL() {
        return this.updateHeaderContainerNew;
    }

    public final C1915920zqd<BaseDitoModel<?>> LJLLLLLL() {
        return this.updateModel;
    }

    public final C1915920zqd<Pair<Integer, Integer>> LJLZ() {
        return this.updateRecyclePoolSize;
    }

    public final C1915910zqc<Pair<String, Integer>> LJZ() {
        return this.updateStatusView;
    }

    public final C1915920zqd<C1912820zld> LJZI() {
        return this.updateStickView;
    }

    public final C1915920zqd<C1908070zdy> LJZL() {
        return this.updateStickViewWrapperBackground;
    }

    public DitoDataCenter() {
        Object objCreateFailure;
        C1915920zqd<Map<String, DitoActionModel>> c1915920zqd = new C1915920zqd<>();
        c1915920zqd.setValue(new LinkedHashMap());
        this.pageStatusViewActions = c1915920zqd;
        this.highlight = new C1915910zqc<>(null, null);
        this.createDitoComponentModel = new C1910940zib<>();
        this.ditoParamsInit = new C1910940zib<>();
        this.ditoParamsBuild = new C1910940zib<>();
        this.ditoLayoutInflate = new C1910940zib<>();
        this.ditoViewInit = new C1910940zib<>();
        this.ditoDataRefresh = new C1910940zib<>();
        this.ditoDataUpdate = new C1910940zib<>();
        this.ditoDataParse = new C1910940zib<>();
        this.ditoParseBuildNodeTree = new C1910940zib<>();
        this.ditoParseMergeNodeTree = new C1910940zib<>();
        this.ditoParseCreateModel = new C1910940zib<>();
        Field[] declaredFields = DitoDataCenter.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            try {
                Object obj = field.get(this);
                if (obj instanceof C1915900zqb) {
                    ((C1915900zqb) obj).b = this;
                    ((C1915900zqb) obj).a = field.getName();
                } else if (obj instanceof C1915910zqc) {
                    ((C1915910zqc) obj).b = this;
                    ((C1915910zqc) obj).a = field.getName();
                } else {
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("======> 没有纳入统计的LiveData: ");
                    sb.append(field.getName());
                    c1916670zrq.i("Dito", StringBuilderCache.release(sb));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.co.vie1.dit24", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ditoDataCenter declaredFields init error:");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                sb2.append(',');
                sb2.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
                c1916670zrq2.e("Dito", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.InterfaceC1910930zia
    public final void LIZ(C1915890zqa<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1910930zia interfaceC1910930zia = this.a;
        if (interfaceC1910930zia != null) {
            interfaceC1910930zia.LIZ(observer);
        }
    }

    @Override // X.InterfaceC1910930zia
    public final void LIZIZ(C1915890zqa<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1910930zia interfaceC1910930zia = this.a;
        if (interfaceC1910930zia != null) {
            interfaceC1910930zia.LIZIZ(observer);
        }
    }

    public final MutableLiveData LJJJJZ(int i, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        MutableLiveData<JSONObject> c1915920zqd = (MutableLiveData) ((LinkedHashMap) this.b).get(actionName);
        if (c1915920zqd == null) {
            if (i != 1) {
                if (i != 2) {
                    c1915920zqd = new C1915910zqc<>(actionName, this);
                } else {
                    c1915920zqd = new C1910940zib<>(actionName, this);
                }
            } else {
                c1915920zqd = new C1915920zqd<>();
            }
            this.b.put(actionName, c1915920zqd);
        }
        return c1915920zqd;
    }

    public final MutableLiveData LJJLIL(int i, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        MutableLiveData<Object> c1915920zqd = (MutableLiveData) ((LinkedHashMap) this.c).get(actionName);
        if (c1915920zqd == null) {
            if (i != 1) {
                if (i != 2) {
                    c1915920zqd = new C1915910zqc<>(actionName, this);
                } else {
                    c1915920zqd = new C1910940zib<>(actionName, this);
                }
            } else {
                c1915920zqd = new C1915920zqd<>();
            }
            this.c.put(actionName, c1915920zqd);
        }
        return c1915920zqd;
    }
}
