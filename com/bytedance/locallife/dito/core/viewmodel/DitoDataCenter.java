package com.bytedance.locallife.dito.core.viewmodel;

import X.C1490440omN;
import X.C1758190vkE;
import X.C1906380zbF;
import X.C1907990zdq;
import X.C1908100ze1;
import X.C1908110ze2;
import X.C1908120ze3;
import X.C1908380zeT;
import X.C1908520zeh;
import X.C1908940zfN;
import X.C1909490zgG;
import X.C1909570zgO;
import X.C1909660zgX;
import X.C1909830zgo;
import X.C1909860zgr;
import X.C1909880zgt;
import X.C1910300zhZ;
import X.C1910980zif;
import X.C1911200zj1;
import X.C1911500zjV;
import X.C1911520zjX;
import X.C1912750zlW;
import X.C1912830zle;
import X.C1912860zlh;
import X.C1913500zmj;
import X.C1915880zqZ;
import X.C1915930zqe;
import X.C1915940zqf;
import X.C1915950zqg;
import X.C1916040zqp;
import X.C1916390zrO;
import X.InterfaceC1911230zj4;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.data.LayoutTypology;
import com.bytedance.locallife.dito.model.BaseDitoModel;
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
public final class DitoDataCenter implements InterfaceC1911230zj4 {
    public static final /* synthetic */ int d = 0;
    public InterfaceC1911230zj4 a;
    public final C1910980zif<C1908940zfN> createDitoComponentModel;
    public final C1910980zif<C1908940zfN> ditoDataParse;
    public final C1910980zif<C1908940zfN> ditoDataRefresh;
    public final C1910980zif<C1908940zfN> ditoDataUpdate;
    public final C1910980zif<C1908940zfN> ditoLayoutInflate;
    public final C1910980zif<C1909880zgt> ditoParamsBuild;
    public final C1910980zif<C1908940zfN> ditoParamsInit;
    public final C1910980zif<C1908940zfN> ditoParseBuildNodeTree;
    public final C1910980zif<C1908940zfN> ditoParseCreateModel;
    public final C1910980zif<C1908940zfN> ditoParseMergeNodeTree;
    public final C1910980zif<C1908940zfN> ditoViewInit;
    public C1915940zqf<Object> highlight;
    public final C1915930zqe<Map<String, DitoActionModel>> pageStatusViewActions;
    public final Map<String, MutableLiveData<JSONObject>> b = new LinkedHashMap();
    public final Map<String, MutableLiveData<Object>> c = new LinkedHashMap();
    public final C1915940zqf<Pair<Integer, Integer>> pageStatusLiveData = new C1915940zqf<>(null, null);
    public final C1915940zqf<Pair<String, Integer>> updateStatusView = new C1915940zqf<>(null, null);
    public final C1915940zqf<LayoutTypology> layoutTypology = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onAttach = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onCreate = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onCreateView = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onViewCreate = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onActivityCreate = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onStart = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onResume = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1916040zqp> onFmp = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onPause = new C1915940zqf<>(null, null);
    public final C1915940zqf<Boolean> onAppEnterBackground = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onStop = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onDestroyView = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onDestroy = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1906380zbF> onDetach = new C1915940zqf<>(null, null);
    public final C1915940zqf<Boolean> onHiddenChanged = new C1915940zqf<>(null, null);
    public final C1915940zqf<DitoPageInfo> pageInfoCreate = new C1915940zqf<>(null, null);
    public final C1915930zqe<C1909570zgO> componentCreate = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentPreload = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentBindData = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentBindFinish = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentResume = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentFcp = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentPause = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentUnBindData = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentDestroy = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentShow = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentCompleteShow = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentStatusCompleteShow = new C1915930zqe<>();
    public final C1915930zqe<C1909570zgO> componentSizeChange = new C1915930zqe<>();
    public final C1910980zif<BaseDitoModel<?>> modelCreate = new C1910980zif<>();
    public final C1915930zqe<BaseDitoModel<?>> modelDestroy = new C1915930zqe<>();
    public final C1915940zqf<Object> pageErrorLiveData = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1909490zgG> actionCallback = new C1915940zqf<>(null, null);
    public final C1910980zif<C1908520zeh> ditoRequestProcess = new C1910980zif<>();
    public final C1910980zif<C1913500zmj> ditoExceptionLiveData = new C1910980zif<>();
    public final C1915930zqe<C1907990zdq> listScroll = new C1915930zqe<>();
    public final C1915930zqe<Integer> listScrollState = new C1915930zqe<>();
    public final C1915930zqe<Pair<Integer, Integer>> updateRecyclePoolSize = new C1915930zqe<>();
    public final C1915930zqe<Boolean> slideToBottom = new C1915930zqe<>();
    public final C1915930zqe<C1909830zgo> cacheGroup = new C1915930zqe<>();
    public final C1915930zqe<C1909860zgr> getCacheGroup = new C1915930zqe<>();
    public final C1915930zqe<Boolean> request = new C1915930zqe<>();
    public final C1915930zqe<C1908380zeT> requestParams = new C1915930zqe<>();
    public C1915930zqe<C1912830zle> updateStickView = new C1915930zqe<>();
    public C1915930zqe<C1911200zj1> hasStick = new C1915930zqe<>();
    public final C1915930zqe<C1908100ze1> stickState = new C1915930zqe<>();
    public C1915930zqe<C1908120ze3> scrollSubStickView = new C1915930zqe<>();
    public C1915930zqe<C1912860zlh> subStickViewHeightChanged = new C1915930zqe<>();
    public C1915930zqe<C1912750zlW> subStickState = new C1915930zqe<>();
    public final C1915930zqe<C1908110ze2> updateStickViewWrapperBackground = new C1915930zqe<>();
    public C1915930zqe<C1490440omN> appendModel = new C1915930zqe<>();
    public C1915930zqe<BaseDitoModel<?>> removeModel = new C1915930zqe<>();
    public final C1915930zqe<BaseDitoModel<?>> updateModel = new C1915930zqe<>();
    public final C1915930zqe<C1911500zjV> topModel = new C1915930zqe<>();
    public final C1915930zqe<C1911500zjV> smoothTopModel = new C1915930zqe<>();
    public final C1915930zqe<C1911520zjX> anchorPageTopModel = new C1915930zqe<>();
    public final C1915930zqe<Integer> smoothScrollState = new C1915930zqe<>();
    public C1915930zqe<Boolean> backClickLiveData = new C1915930zqe<>();
    public final C1915940zqf<C1909660zgX> ditoRequestLiveData = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1758190vkE> ditoTreeNodeWakeUpLiveData = new C1915940zqf<>(null, null);
    public final C1915940zqf<List<BaseDitoModel<?>>> updateHeaderContainer = new C1915940zqf<>(null, null);
    public final C1915940zqf<List<BaseDitoModel<?>>> updateFloatContainer = new C1915940zqf<>(null, null);
    public final C1915940zqf<List<BaseDitoModel<?>>> updateBackgroundContainer = new C1915940zqf<>(null, null);
    public final C1915940zqf<List<BaseDitoModel<?>>> updateFooterContainer = new C1915940zqf<>(null, null);
    public final C1915940zqf<Pair<List<BaseDitoModel<?>>, List<DitoUpdateData>>> updateBodyContainer = new C1915940zqf<>(null, null);
    public final C1915930zqe<List<BaseDitoModel<?>>> updateBodyData = new C1915930zqe<>();
    public final C1915940zqf<C1910300zhZ> updateHeaderContainerNew = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1910300zhZ> updateBodyContainerNew = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1910300zhZ> updateFooterContainerNew = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1910300zhZ> updateFloatContainerNew = new C1915940zqf<>(null, null);
    public final C1915940zqf<C1910300zhZ> updateBackgroundContainerNew = new C1915940zqf<>(null, null);
    public final C1915940zqf<Integer> headContainerHeightChanged = new C1915940zqf<>(null, null);
    public final C1915930zqe<Function1<DitoFragment, Unit>> getFragment = new C1915930zqe<>();
    public final C1915940zqf<Function1<Map<String, ? extends View>, Unit>> getContainerMap = new C1915940zqf<>(null, null);
    public final C1915930zqe<Function1<List<? extends ViewGroup>, Unit>> getRecycleVisibleList = new C1915930zqe<>();
    public final C1915930zqe<C1907990zdq> ditoContainerScrollDistance = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerCollapsedOffset = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerHalfExpandedOffset = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerScrollState = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerRvTop = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerStartClose = new C1915930zqe<>();
    public final C1915930zqe<Integer> halfContainerStartShow = new C1915930zqe<>();
    public final C1915930zqe<Integer> fullPageUnfold = new C1915930zqe<>();
    public final C1915930zqe<Integer> fullPageScrollBack = new C1915930zqe<>();

    public final C1915940zqf<C1909490zgG> LIZJ() {
        return this.actionCallback;
    }

    public final C1915930zqe<C1911520zjX> LIZLLL() {
        return this.anchorPageTopModel;
    }

    public final C1915930zqe<C1490440omN> LJ() {
        return this.appendModel;
    }

    public final C1915930zqe<Boolean> LJFF() {
        return this.backClickLiveData;
    }

    public final C1915930zqe<C1909830zgo> LJI() {
        return this.cacheGroup;
    }

    public final C1915930zqe<C1909570zgO> LJII() {
        return this.componentBindData;
    }

    public final C1915930zqe<C1909570zgO> LJIIIIZZ() {
        return this.componentBindFinish;
    }

    public final C1915930zqe<C1909570zgO> LJIIIZ() {
        return this.componentCompleteShow;
    }

    public final C1915930zqe<C1909570zgO> LJIIJ() {
        return this.componentCreate;
    }

    public final C1915930zqe<C1909570zgO> LJIIJJI() {
        return this.componentDestroy;
    }

    public final C1915930zqe<C1909570zgO> LJIIL() {
        return this.componentFcp;
    }

    public final C1915930zqe<C1909570zgO> LJIILIIL() {
        return this.componentPause;
    }

    public final C1915930zqe<C1909570zgO> LJIILJJIL() {
        return this.componentPreload;
    }

    public final C1915930zqe<C1909570zgO> LJIILL() {
        return this.componentResume;
    }

    public final C1915930zqe<C1909570zgO> LJIILLIIL() {
        return this.componentShow;
    }

    public final C1915930zqe<C1909570zgO> LJIIZILJ() {
        return this.componentSizeChange;
    }

    public final C1915930zqe<C1909570zgO> LJIJ() {
        return this.componentStatusCompleteShow;
    }

    public final C1915930zqe<C1909570zgO> LJIJI() {
        return this.componentUnBindData;
    }

    public final C1910980zif<C1908940zfN> LJIJJ() {
        return this.createDitoComponentModel;
    }

    public final C1915930zqe<C1907990zdq> LJIJJLI() {
        return this.ditoContainerScrollDistance;
    }

    public final C1910980zif<C1908940zfN> LJIL() {
        return this.ditoDataParse;
    }

    public final C1910980zif<C1908940zfN> LJJ() {
        return this.ditoDataRefresh;
    }

    public final C1910980zif<C1908940zfN> LJJI() {
        return this.ditoDataUpdate;
    }

    public final C1910980zif<C1913500zmj> LJJIFFI() {
        return this.ditoExceptionLiveData;
    }

    public final C1910980zif<C1908940zfN> LJJII() {
        return this.ditoLayoutInflate;
    }

    public final C1910980zif<C1909880zgt> LJJIII() {
        return this.ditoParamsBuild;
    }

    public final C1910980zif<C1908940zfN> LJJIIJ() {
        return this.ditoParamsInit;
    }

    public final C1910980zif<C1908940zfN> LJJIIJZLJL() {
        return this.ditoParseBuildNodeTree;
    }

    public final C1910980zif<C1908940zfN> LJJIIZ() {
        return this.ditoParseCreateModel;
    }

    public final C1910980zif<C1908940zfN> LJJIIZI() {
        return this.ditoParseMergeNodeTree;
    }

    public final C1915940zqf<C1909660zgX> LJJIJ() {
        return this.ditoRequestLiveData;
    }

    public final C1910980zif<C1908520zeh> LJJIJIIJI() {
        return this.ditoRequestProcess;
    }

    public final C1915940zqf<C1758190vkE> LJJIJIIJIL() {
        return this.ditoTreeNodeWakeUpLiveData;
    }

    public final C1910980zif<C1908940zfN> LJJIJIL() {
        return this.ditoViewInit;
    }

    public final C1915930zqe<Integer> LJJIJL() {
        return this.fullPageScrollBack;
    }

    public final C1915930zqe<Integer> LJJIJLIJ() {
        return this.fullPageUnfold;
    }

    public final C1915930zqe<C1909860zgr> LJJIL() {
        return this.getCacheGroup;
    }

    public final C1915940zqf<Function1<Map<String, ? extends View>, Unit>> LJJIZ() {
        return this.getContainerMap;
    }

    public final C1915930zqe<Function1<List<? extends ViewGroup>, Unit>> LJJJ() {
        return this.getRecycleVisibleList;
    }

    public final C1915930zqe<Integer> LJJJI() {
        return this.halfContainerCollapsedOffset;
    }

    public final C1915930zqe<Integer> LJJJIL() {
        return this.halfContainerHalfExpandedOffset;
    }

    public final C1915930zqe<Integer> LJJJJ() {
        return this.halfContainerRvTop;
    }

    public final C1915930zqe<Integer> LJJJJI() {
        return this.halfContainerScrollState;
    }

    public final C1915930zqe<Integer> LJJJJIZL() {
        return this.halfContainerStartClose;
    }

    public final C1915930zqe<Integer> LJJJJJ() {
        return this.halfContainerStartShow;
    }

    public final C1915930zqe<C1911200zj1> LJJJJJL() {
        return this.hasStick;
    }

    public final C1915940zqf<Integer> LJJJJL() {
        return this.headContainerHeightChanged;
    }

    public final C1915940zqf<LayoutTypology> LJJJJLI() {
        return this.layoutTypology;
    }

    public final C1915930zqe<C1907990zdq> LJJJJLL() {
        return this.listScroll;
    }

    public final C1915930zqe<Integer> LJJJJZ() {
        return this.listScrollState;
    }

    public final C1910980zif<BaseDitoModel<?>> LJJJLIIL() {
        return this.modelCreate;
    }

    public final C1915940zqf<C1906380zbF> LJJJLL() {
        return this.onActivityCreate;
    }

    public final C1915940zqf<Boolean> LJJJLZIJ() {
        return this.onAppEnterBackground;
    }

    public final C1915940zqf<C1906380zbF> LJJJZ() {
        return this.onAttach;
    }

    public final C1915940zqf<C1906380zbF> LJJL() {
        return this.onCreate;
    }

    public final C1915940zqf<C1906380zbF> LJJLI() {
        return this.onCreateView;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIIJ() {
        return this.onDestroy;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIJ() {
        return this.onDestroyView;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIJILLIZJL() {
        return this.onDetach;
    }

    public final C1915940zqf<C1916040zqp> LJJLIIIJJI() {
        return this.onFmp;
    }

    public final C1915940zqf<Boolean> LJJLIIIJJIZ() {
        return this.onHiddenChanged;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIJL() {
        return this.onPause;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIJLJLI() {
        return this.onResume;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIIJLLLLLLLZ() {
        return this.onStart;
    }

    public final C1915940zqf<C1906380zbF> LJJLIIJ() {
        return this.onStop;
    }

    public final C1915940zqf<C1906380zbF> LJJLIL() {
        return this.onViewCreate;
    }

    public final C1915940zqf<DitoPageInfo> LJJLJLI() {
        return this.pageInfoCreate;
    }

    public final C1915940zqf<Pair<Integer, Integer>> LJJLL() {
        return this.pageStatusLiveData;
    }

    public final C1915930zqe<Map<String, DitoActionModel>> LJJZ() {
        return this.pageStatusViewActions;
    }

    public final C1915930zqe<BaseDitoModel<?>> LJJZZI() {
        return this.removeModel;
    }

    public final C1915930zqe<Boolean> LJJZZIII() {
        return this.request;
    }

    public final C1915930zqe<C1908380zeT> LJL() {
        return this.requestParams;
    }

    public final C1915930zqe<C1908120ze3> LJLI() {
        return this.scrollSubStickView;
    }

    public final C1915930zqe<Boolean> LJLIIIL() {
        return this.slideToBottom;
    }

    public final C1915930zqe<Integer> LJLIIL() {
        return this.smoothScrollState;
    }

    public final C1915930zqe<C1911500zjV> LJLIL() {
        return this.smoothTopModel;
    }

    public final C1915930zqe<C1908100ze1> LJLILLLLZI() {
        return this.stickState;
    }

    public final C1915930zqe<C1912750zlW> LJLJI() {
        return this.subStickState;
    }

    public final C1915930zqe<C1912860zlh> LJLJJI() {
        return this.subStickViewHeightChanged;
    }

    public final C1915930zqe<C1911500zjV> LJLJJL() {
        return this.topModel;
    }

    public final C1915940zqf<List<BaseDitoModel<?>>> LJLJJLL() {
        return this.updateBackgroundContainer;
    }

    public final C1915940zqf<C1910300zhZ> LJLJL() {
        return this.updateBackgroundContainerNew;
    }

    public final C1915940zqf<Pair<List<BaseDitoModel<?>>, List<DitoUpdateData>>> LJLJLJ() {
        return this.updateBodyContainer;
    }

    public final C1915940zqf<C1910300zhZ> LJLJLLL() {
        return this.updateBodyContainerNew;
    }

    public final C1915930zqe<List<BaseDitoModel<?>>> LJLL() {
        return this.updateBodyData;
    }

    public final C1915940zqf<List<BaseDitoModel<?>>> LJLLI() {
        return this.updateFloatContainer;
    }

    public final C1915940zqf<C1910300zhZ> LJLLILLLL() {
        return this.updateFloatContainerNew;
    }

    public final C1915940zqf<List<BaseDitoModel<?>>> LJLLJ() {
        return this.updateFooterContainer;
    }

    public final C1915940zqf<C1910300zhZ> LJLLL() {
        return this.updateFooterContainerNew;
    }

    public final C1915940zqf<List<BaseDitoModel<?>>> LJLLLL() {
        return this.updateHeaderContainer;
    }

    public final C1915940zqf<C1910300zhZ> LJLLLLLL() {
        return this.updateHeaderContainerNew;
    }

    public final C1915930zqe<BaseDitoModel<?>> LJLZ() {
        return this.updateModel;
    }

    public final C1915930zqe<Pair<Integer, Integer>> LJZ() {
        return this.updateRecyclePoolSize;
    }

    public final C1915940zqf<Pair<String, Integer>> LJZI() {
        return this.updateStatusView;
    }

    public final C1915930zqe<C1912830zle> LJZL() {
        return this.updateStickView;
    }

    public final C1915930zqe<C1908110ze2> LL() {
        return this.updateStickViewWrapperBackground;
    }

    public DitoDataCenter() {
        Object objCreateFailure;
        C1915930zqe<Map<String, DitoActionModel>> c1915930zqe = new C1915930zqe<>();
        c1915930zqe.setValue(new LinkedHashMap());
        this.pageStatusViewActions = c1915930zqe;
        this.highlight = new C1915940zqf<>(null, null);
        this.createDitoComponentModel = new C1910980zif<>();
        this.ditoParamsInit = new C1910980zif<>();
        this.ditoParamsBuild = new C1910980zif<>();
        this.ditoLayoutInflate = new C1910980zif<>();
        this.ditoViewInit = new C1910980zif<>();
        this.ditoDataRefresh = new C1910980zif<>();
        this.ditoDataUpdate = new C1910980zif<>();
        this.ditoDataParse = new C1910980zif<>();
        this.ditoParseBuildNodeTree = new C1910980zif<>();
        this.ditoParseMergeNodeTree = new C1910980zif<>();
        this.ditoParseCreateModel = new C1910980zif<>();
        Field[] declaredFields = DitoDataCenter.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "this::class.java.declaredFields");
        for (Field field : declaredFields) {
            try {
                Object obj = field.get(this);
                if (obj instanceof C1915950zqg) {
                    ((C1915950zqg) obj).b = this;
                    ((C1915950zqg) obj).a = field.getName();
                } else if (obj instanceof C1915940zqf) {
                    ((C1915940zqf) obj).b = this;
                    ((C1915940zqf) obj).a = field.getName();
                } else {
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("======> 没有纳入统计的LiveData: ");
                    sb.append(field.getName());
                    c1916390zrO.i("Dito", StringBuilderCache.release(sb));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.vie1.dit24", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ditoDataCenter declaredFields init error:");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                sb2.append(',');
                sb2.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
                c1916390zrO2.e("Dito", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.InterfaceC1911230zj4
    public final void LIZ(C1915880zqZ<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1911230zj4 interfaceC1911230zj4 = this.a;
        if (interfaceC1911230zj4 != null) {
            interfaceC1911230zj4.LIZ(observer);
        }
    }

    @Override // X.InterfaceC1911230zj4
    public final void LIZIZ(C1915880zqZ<?> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1911230zj4 interfaceC1911230zj4 = this.a;
        if (interfaceC1911230zj4 != null) {
            interfaceC1911230zj4.LIZIZ(observer);
        }
    }

    public final MutableLiveData LJJJJZI(int i, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        MutableLiveData<JSONObject> c1915930zqe = (MutableLiveData) ((LinkedHashMap) this.b).get(actionName);
        if (c1915930zqe == null) {
            if (i != 1) {
                if (i != 2) {
                    c1915930zqe = new C1915940zqf<>(actionName, this);
                } else {
                    c1915930zqe = new C1910980zif<>(actionName, this);
                }
            } else {
                c1915930zqe = new C1915930zqe<>();
            }
            this.b.put(actionName, c1915930zqe);
        }
        return c1915930zqe;
    }

    public final MutableLiveData LJJLJ(int i, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        MutableLiveData<Object> c1915930zqe = (MutableLiveData) ((LinkedHashMap) this.c).get(actionName);
        if (c1915930zqe == null) {
            if (i != 1) {
                if (i != 2) {
                    c1915930zqe = new C1915940zqf<>(actionName, this);
                } else {
                    c1915930zqe = new C1910980zif<>(actionName, this);
                }
            } else {
                c1915930zqe = new C1915930zqe<>();
            }
            this.c.put(actionName, c1915930zqe);
        }
        return c1915930zqe;
    }
}
