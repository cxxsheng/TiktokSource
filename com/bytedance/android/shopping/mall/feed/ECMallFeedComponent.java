package com.bytedance.android.shopping.mall.feed;

import X.C0N1J;
import X.C0N3M;
import X.C0NFK;
import X.C501530Jeu;
import X.C582400Mm3;
import X.C583450Mnk;
import X.C586370MsS;
import X.C587220Mtp;
import X.C587390Mu6;
import X.C587890Muu;
import X.C587900Muv;
import X.C587920Mux;
import X.C587960Mv1;
import X.C588000Mv5;
import X.C588010Mv6;
import X.C588060MvB;
import X.C588120MvH;
import X.C588370Mvg;
import X.C588940Mwb;
import X.C589050Mwm;
import X.C589700Mxp;
import X.C589820My1;
import X.C592080N3z;
import X.InterfaceC582780Mmf;
import X.InterfaceC586110Ms2;
import X.InterfaceC587300Mtx;
import X.InterfaceC587780Muj;
import X.InterfaceC588170MvM;
import X.InterfaceC588380Mvh;
import X.InterfaceC588430Mvm;
import X.InterfaceC590070MyQ;
import X.RunnableC588080MvD;
import X.RunnableC589060Mwn;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.api.mall.IECMallAdService;
import com.bytedance.android.shopping.api.mall.IECMallGeckoService;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedApiCacheConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAdService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallGeckoService;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECMallFeedComponent implements IECMallFeedComponent {
    public static final Lazy<IVerseService> L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(232));
    public Function0<Unit> A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public String G;
    public final Lazy H;
    public volatile List<Integer> H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final List<String> f7155J;
    public final List<String> K;
    public final Lazy L;
    public boolean M;
    public C588010Mv6 N;

    /* renamed from: O, reason: collision with root package name */
    public volatile C588000Mv5 f7156O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public boolean T;
    public boolean U;
    public boolean V;
    public long W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f7157X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f7158Y;
    public RunnableC588080MvD Z;
    public final Context a;
    public final ECMallFeedConfig b;
    public final IECMallFeedContainerAbility c;
    public Integer d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 242));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 247));
    public final C588060MvB g;
    public final Lazy h;
    public final C586370MsS i;
    public final FeedContainerAbility j;
    public final ECAppStateManager k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC582780Mmf> f7159m;
    public final ECMallFeed n;
    public final Lazy o;
    public final FeedLifecycleObserver p;
    public final C587920Mux q;
    public DataEngineWrapper r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7160t;
    public Boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZ() {
        this.F = true;
    }

    public final class FeedContainerAbility implements InterfaceC586110Ms2 {
        public final Map<String, String> a = new LinkedHashMap();
        public final Lazy b;

        @Override // X.InterfaceC586110Ms2
        public final C588940Mwb D7() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> EP() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final C582400Mm3 Fh() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final View J0(String str, String str2) {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void L1() {
        }

        @Override // X.InterfaceC586110Ms2
        public final C587220Mtp LLIIIL() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void LLJJIJIL(Object obj) {
        }

        @Override // X.InterfaceC586110Ms2
        public final Fragment LLLIIL() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final View LLLLII() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void Lr() {
        }

        @Override // X.InterfaceC586110Ms2
        public final void O2(Object obj) {
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean Rj(String schema) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            return false;
        }

        @Override // X.InterfaceC586110Ms2
        public final InterfaceC588430Mvm Sl() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final AnchorPendantManager Sz(boolean z) {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final InterfaceC590070MyQ Up() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean Xb() {
            return false;
        }

        @Override // X.InterfaceC586110Ms2
        public final void Yf() {
        }

        @Override // X.InterfaceC586110Ms2
        public final View af(String str, String str2, String str3) {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean bO() {
            return false;
        }

        @Override // X.InterfaceC586110Ms2
        public final void closePage() {
        }

        @Override // X.InterfaceC586110Ms2
        public final void cn(Boolean bool) {
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean dE() {
            return true;
        }

        @Override // X.InterfaceC586110Ms2
        public final void f6(int i, int i2) {
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean isAttached() {
            return true;
        }

        @Override // X.InterfaceC586110Ms2
        public final void kS(int i, int i2) {
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean mK() {
            return false;
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean nq() {
            return false;
        }

        @Override // X.InterfaceC586110Ms2
        public final ViewGroup oF() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void og() {
        }

        @Override // X.InterfaceC586110Ms2
        public final void pu(int i) {
        }

        @Override // X.InterfaceC586110Ms2
        public final void qu(String enterFrom, String enterMethod, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        @Override // X.InterfaceC586110Ms2
        public final InterfaceC588170MvM rh() {
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void xo() {
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> KG() {
            return MapsKt__MapsKt.emptyMap();
        }

        @Override // X.InterfaceC586110Ms2
        public final String Sj() {
            return ECMallFeedComponent.this.G;
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean VA() {
            return ECMallFeedComponent.this.E;
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, String> Wi() {
            return MapsKt__MapsKt.emptyMap();
        }

        @Override // X.InterfaceC586110Ms2
        public final boolean dS() {
            return ECMallFeedComponent.this.M;
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> getPageInfo() {
            return new LinkedHashMap();
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final boolean By() {
            return ECMallFeedComponent.this.c.By();
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final Map<String, Object> getGlobalProps() {
            return ECMallFeedComponent.this.c.getGlobalProps();
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final boolean isDarkMode() {
            return ECMallFeedComponent.this.c.isDarkMode();
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final LifecycleOwner lifecycleOwner() {
            return ECMallFeedComponent.this.c.lifecycleOwner();
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final InterfaceC587300Mtx mB() {
            InterfaceC587300Mtx interfaceC587300MtxMB = ECMallFeedComponent.this.c.mB();
            if (interfaceC587300MtxMB == null) {
                return (C587390Mu6) this.b.getValue();
            }
            return interfaceC587300MtxMB;
        }

        @Override // X.InterfaceC586110Ms2
        public final String fv(Map<String, ? extends Object> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return "";
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> p0(String apiKey) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void lF(InterfaceC582780Mmf listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) ECMallFeedComponent.this.f7159m).add(listener);
        }

        @Override // X.InterfaceC586110Ms2
        public final PageFinder rV(ECHybridRecyclerView listView) {
            Intrinsics.checkNotNullParameter(listView, "listView");
            PageFinder pageFinderVia = PageFinder.via((View) listView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            return pageFinderVia;
        }

        public FeedContainerAbility() {
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(ECMallFeedComponent.this, 239));
        }

        @Override // X.InterfaceC586110Ms2
        public final String Xi(String id, boolean z) {
            Intrinsics.checkNotNullParameter(id, "id");
            return null;
        }

        @Override // X.InterfaceC586110Ms2
        public final void fT(String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> k0(Map<String, ? extends Object> params, boolean z) {
            Intrinsics.checkNotNullParameter(params, "params");
            return null;
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final Map Ft(int i, String apiKey) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            return ECMallFeedComponent.this.c.Ft(i, apiKey);
        }

        @Override // X.InterfaceC586110Ms2
        public final void Gi(String apiKey, Map result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final Map Xq(int i, String apiKey) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            return ECMallFeedComponent.this.c.Xq(i, apiKey);
        }

        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
        public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
            C0N3M.LIZJ(new ALambdaS288S0300000_14(ECMallFeedComponent.this, (ECMallFeedComponent) map, (Map<String, ? extends Object>) set, (Set<String>) 16));
        }

        @Override // X.InterfaceC586110Ms2
        public final String EF(boolean z, BcmParams bcmParams) {
            if (!z && this.a.containsKey("c0.d0")) {
                String str = (String) ((LinkedHashMap) this.a).get("c0.d0");
                if (str == null) {
                    return "";
                }
                return str;
            }
            C0NFK c0nfk = C0NFK.LIZ;
            ECHybridListContainer eCHybridListContainerLJ = ECMallFeedComponent.this.LJ();
            c0nfk.getClass();
            String strLIZ = C0NFK.LIZ("c0.d0", false, eCHybridListContainerLJ, bcmParams);
            this.a.put("c0.d0", strLIZ);
            return strLIZ;
        }

        @Override // X.InterfaceC586110Ms2
        public final Map<String, Object> iK(Map<String, ? extends Object> params, boolean z) {
            Intrinsics.checkNotNullParameter(params, "params");
            C0NFK c0nfk = C0NFK.LIZ;
            ECHybridListContainer view = ECMallFeedComponent.this.LJ();
            c0nfk.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            PageFinder pageFinderVia = PageFinder.via((View) view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            return C0NFK.LIZLLL(pageFinderVia, params, z);
        }

        @Override // X.InterfaceC586110Ms2
        public final void CD(int i, int i2, String sectionId) {
            Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        }

        @Override // X.InterfaceC586110Ms2
        public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
            IECMallAdService iECMallAdServiceLIZ;
            Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallAdService.class, false);
            if (serviceFromMap != null) {
                iECMallAdServiceLIZ = (IECMallAdService) serviceFromMap;
            } else {
                iECMallAdServiceLIZ = ECMallAdService.LIZ();
            }
            if (iECMallAdServiceLIZ != null) {
                iECMallAdServiceLIZ.LJJLIIIIJ(trackLabel, list, l, str, jSONObject);
            }
        }

        @Override // X.InterfaceC586110Ms2
        public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
            IECMallAdService iECMallAdServiceLIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallAdService.class, false);
            if (serviceFromMap != null) {
                iECMallAdServiceLIZ = (IECMallAdService) serviceFromMap;
            } else {
                iECMallAdServiceLIZ = ECMallAdService.LIZ();
            }
            if (iECMallAdServiceLIZ != null) {
                iECMallAdServiceLIZ.LJJJJZ(tag, label, str, creativeId, str2, str3, str4, map);
            }
        }

        @Override // X.InterfaceC586110Ms2
        public final void f2(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0<Unit> onSuccess, Function1<? super String, Unit> onFail) {
            Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
            Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
            Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFail, "onFail");
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final String getSceneId() {
        return this.i.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final View getView() {
        return LJ();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void refreshLayout() {
        this.n.LJJJ();
    }

    public final ECHybridListContainer LJ() {
        return (ECHybridListContainer) this.e.getValue();
    }

    public final C587890Muu LJFF() {
        return (C587890Muu) this.s.getValue();
    }

    public final InterfaceC588170MvM LJII() {
        return (InterfaceC588170MvM) this.h.getValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final RecyclerView getFeedView() {
        ECHybridListEngine eCHybridListEngine = this.n.LJJIL;
        if (eCHybridListEngine != null) {
            return eCHybridListEngine.getRecyclerView();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZLLL() {
        this.W = System.currentTimeMillis();
        DataEngineWrapper dataEngineWrapper = this.r;
        if (dataEngineWrapper != null) {
            dataEngineWrapper.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(104));
        }
        this.f7158Y = true;
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_mall_feed_");
        sb.append(this.b.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void prefetch() {
        DataEngineWrapper dataEngineWrapper;
        ECHybridDataEngine eCHybridDataEngine;
        this.v = true;
        if (!this.y && (dataEngineWrapper = this.r) != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
            ECHybridDataEngine.LJIILL(eCHybridDataEngine, new C587900Muv(this, null));
        }
    }

    public final void LJIIIZ() {
        InterfaceC588170MvM interfaceC588170MvMLJII;
        if (!this.V && (interfaceC588170MvMLJII = LJII()) != null) {
            interfaceC588170MvMLJII.LIZIZ(this.a, this.c.lifecycleOwner().getLifecycle(), (ViewGroup) this.f.getValue(), this.c.getGlobalProps(), LJI(), MapsKt__MapsKt.emptyMap(), null, "");
            this.V = true;
        }
    }

    public final class FeedLifecycleObserver implements ByteXGenericLifecycleObserver {
        public final Set<Disposable> a = new LinkedHashSet();

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            ECEventCenter.LIZ(new ALambdaS898S0100000_14(ECMallFeedComponent.this, 235));
            ECBridgeMethodFinder.Companion companion = ECBridgeMethodFinder.Companion;
            String str = ECMallFeedComponent.this.i.LIZ;
            companion.getClass();
            ECBridgeMethodFinder.Companion.LIZ(str);
            InterfaceC588170MvM interfaceC588170MvMLJII = ECMallFeedComponent.this.LJII();
            if (interfaceC588170MvMLJII != null) {
                interfaceC588170MvMLJII.onDestroy();
            }
            C592080N3z.LIZJ(ECMallFeedComponent.this.i.LIZ);
            for (Disposable disposable : this.a) {
                if (!disposable.isDisposed()) {
                    disposable.dispose();
                }
            }
            this.a.clear();
            ECMallFeedComponent.this.c.lifecycleOwner().getLifecycle().removeObserver(this);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() throws JSONException {
            ECHybridListEngine eCHybridListEngine;
            ECMallFeedComponent eCMallFeedComponent = ECMallFeedComponent.this;
            if (!eCMallFeedComponent.D) {
                return;
            }
            eCMallFeedComponent.M = false;
            InterfaceC588170MvM interfaceC588170MvMLJII = eCMallFeedComponent.LJII();
            if (interfaceC588170MvMLJII != null) {
                interfaceC588170MvMLJII.LIZ(false, false);
            }
            Iterator it = ((ArrayList) ECMallFeedComponent.this.f7159m).iterator();
            while (it.hasNext()) {
                ((InterfaceC582780Mmf) it.next()).LJ(false);
            }
            ECMallFeedComponent eCMallFeedComponent2 = ECMallFeedComponent.this;
            if (eCMallFeedComponent2.i.LJIIIZ && (eCHybridListEngine = eCMallFeedComponent2.n.LJJIL) != null) {
                eCHybridListEngine.onPageVisibleChange(false, "page", false, false);
            }
            ECMallFeedComponent.this.n.LJJLIIIIJ.LIZ(false);
            ECMallFeedComponent.this.n.LJJIIZI(false);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() throws JSONException {
            ECHybridListEngine eCHybridListEngine;
            C583450Mnk c583450Mnk;
            ECMallFeedComponent eCMallFeedComponent = ECMallFeedComponent.this;
            if (!eCMallFeedComponent.D) {
                return;
            }
            eCMallFeedComponent.M = true;
            InterfaceC588170MvM interfaceC588170MvMLJII = eCMallFeedComponent.LJII();
            if (interfaceC588170MvMLJII != null) {
                interfaceC588170MvMLJII.LIZ(true, false);
            }
            ECMallFeedComponent eCMallFeedComponent2 = ECMallFeedComponent.this;
            DataEngineWrapper dataEngineWrapper = eCMallFeedComponent2.r;
            if (dataEngineWrapper != null && (c583450Mnk = dataEngineWrapper.LIZJ) != null && c583450Mnk.LLILLJJLI) {
                Iterator it = ((ArrayList) eCMallFeedComponent2.f7159m).iterator();
                while (it.hasNext()) {
                    ((InterfaceC582780Mmf) it.next()).LJ(true);
                }
            }
            ECMallFeedComponent eCMallFeedComponent3 = ECMallFeedComponent.this;
            if (eCMallFeedComponent3.i.LJIIIZ && (eCHybridListEngine = eCMallFeedComponent3.n.LJJIL) != null) {
                eCHybridListEngine.onPageVisibleChange(true, "page", false, false);
            }
            ECMallFeedComponent.this.n.LJJLIIIIJ.LIZ(true);
            ECMallFeedComponent.this.n.LJJIIZI(true);
        }

        public FeedLifecycleObserver() {
        }

        public final void LIZ(Disposable disposable) {
            Intrinsics.checkNotNullParameter(disposable, "disposable");
            if (disposable.isDisposed()) {
                return;
            }
            this.a.add(disposable);
        }
    }

    public final void LJIILJJIL() {
        Object objCreateFailure;
        RecyclerView feedView;
        RecyclerView.Adapter adapter;
        if ((!this.f7160t && this.b.LJ != null) || this.b.LJ == null) {
            return;
        }
        if (this.x && (feedView = getFeedView()) != null && (adapter = feedView.getAdapter()) != null && adapter.getItemCount() > 4) {
            return;
        }
        try {
            LJIIJ(LJIIIIZZ("homepage"));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm7", "trrenwcacapires1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            System.currentTimeMillis();
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x011e A[PHI: r7
      0x011e: PHI (r7v1 com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService) = 
      (r7v0 com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService)
      (r7v3 com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService)
      (r7v3 com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService)
     binds: [B:38:0x00b3, B:40:0x00b9, B:45:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initOrRefresh() {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeedComponent.initOrRefresh():void");
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZIZ(Integer num) {
        this.d = num;
        initOrRefresh();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void setFeedStateListener(IECMallFeedStateListener iECMallFeedStateListener) {
        this.q.LIZ = iECMallFeedStateListener;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void initOrRefreshWithBehavior(String behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.l = behavior;
        initOrRefresh();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZJ(Long l) {
        ECHybridDataEngine eCHybridDataEngine;
        if (!this.v && this.y) {
            this.v = true;
            this.x = true;
            DataEngineWrapper dataEngineWrapper = this.r;
            if (dataEngineWrapper != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
                ECHybridDataEngine.LJIILL(eCHybridDataEngine, new C587900Muv(this, l));
            }
        }
    }

    public final String LJIIIIZZ(String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig = this.b.LJ;
        if (eCMallFeedApiCacheConfig == null || (str2 = eCMallFeedApiCacheConfig.LIZ) == null) {
            str2 = "";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(HomePageDTO homePageDTO) {
        if (this.T) {
            return;
        }
        this.T = true;
        ECMallFeedConfig eCMallFeedConfig = this.b;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig = eCMallFeedConfig.LJFF;
        if (eCMallFeedImagePrefetchConfig == null || !eCMallFeedImagePrefetchConfig.LIZ) {
            return;
        }
        if (Intrinsics.areEqual(eCMallFeedConfig.LIZ, "personal_homepage_ecom") && ((Boolean) this.R.getValue()).booleanValue()) {
            TransmitHandler transmitHandler = C501530Jeu.LIZ;
            C501530Jeu.LIZJ(0L, new ALambdaS288S0300000_14(this, homePageDTO, eCMallFeedImagePrefetchConfig, 17));
        } else {
            DataEngineWrapper dataEngineWrapper = this.r;
            if (dataEngineWrapper == null) {
                return;
            }
            DataEngineWrapper.LJJIL(dataEngineWrapper, homePageDTO, eCMallFeedImagePrefetchConfig.LIZIZ);
        }
    }

    public final void LJIIJ(String str) {
        boolean z;
        String strLJIIJJI;
        ECHybridListDTO feed;
        BffBizInfo bizInfo;
        String strLIZJ;
        boolean zLIZ;
        if (this.N == null) {
            this.N = ECMallFeedService.LIZJ().optServiceForFirstScreen().LIZJ(this.b.LIZ, str);
        }
        C588010Mv6 c588010Mv6 = this.N;
        int i = 1;
        if (c588010Mv6 != null) {
            ECMallFeedLocalStorage eCMallFeedLocalStorage = (ECMallFeedLocalStorage) this.L.getValue();
            if (eCMallFeedLocalStorage != null) {
                zLIZ = eCMallFeedLocalStorage.LIZ(c588010Mv6.LIZLLL);
            } else {
                zLIZ = true;
            }
            z = !zLIZ;
        } else {
            z = false;
        }
        C588010Mv6 c588010Mv62 = this.N;
        String ecSceneId = null;
        if (c588010Mv62 != null && z) {
            this.B = true;
            LJIIJJI(c588010Mv62.LIZ, c588010Mv62.LIZIZ, c588010Mv62.LIZJ);
            this.N = null;
            return;
        }
        try {
            ECMallFeedLocalStorage eCMallFeedLocalStorage2 = (ECMallFeedLocalStorage) this.L.getValue();
            if (eCMallFeedLocalStorage2 != null && (strLIZJ = eCMallFeedLocalStorage2.LIZJ(str)) != null) {
                strLJIIJJI = C589700Mxp.LJIIJJI(strLIZJ);
            } else {
                strLJIIJJI = null;
            }
            if (!this.C && strLJIIJJI != null) {
                HomePageDTO homePageDTO = (HomePageDTO) new Gson().fromJson(strLJIIJJI, HomePageDTO.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read homepage cached api response success at ");
                sb.append(System.currentTimeMillis());
                sb.append(", cacheKey = ");
                sb.append(str);
                StringBuilderCache.release(sb);
                HomePageBffDTO bff = homePageDTO.getBff();
                if (bff != null && (feed = bff.getFeed()) != null) {
                    ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                    HomePageBffDTO bff2 = homePageDTO.getBff();
                    if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
                        ecSceneId = bizInfo.getEcSceneId();
                    }
                    C589820My1 c589820My1 = new C589820My1(i, ecSceneId, 62);
                    companion.getClass();
                    LJIIJJI(ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1), feed.getCursor(), feed.getHasMore());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm7", "renca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIIL(final int i, final ECFMPLynxLoadResult eCFMPLynxLoadResult) throws JSONException {
        ECHybridRecyclerView recyclerView;
        String strLIZJ;
        Integer numLJJIIJ;
        int iIntValue;
        int i2;
        int i3;
        JSONObject jSONObject;
        Integer numLJJII;
        ECHybridDataEngine eCHybridDataEngine;
        C583450Mnk c583450Mnk;
        C583450Mnk c583450Mnk2;
        C583450Mnk c583450MnkLIZ;
        List<Long> list;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        C583450Mnk c583450Mnk3;
        Long lLJIIJJI;
        C583450Mnk c583450Mnk4;
        Long lLJIIL;
        C583450Mnk c583450Mnk5;
        Long lLJIILLIIL;
        C583450Mnk c583450Mnk6;
        Long lLJIJ;
        C583450Mnk c583450Mnk7;
        Long lLJIIJJI2;
        C583450Mnk c583450Mnk8;
        Long lLJIJI;
        C583450Mnk c583450Mnk9;
        C583450Mnk c583450Mnk10;
        ECHybridListEngine eCHybridListEngine = this.n.LJJIL;
        Boolean boolValueOf = null;
        if (eCHybridListEngine != null) {
            recyclerView = eCHybridListEngine.getRecyclerView();
        } else {
            recyclerView = null;
        }
        if (recyclerView != null && recyclerView.getChildCount() <= 0 && this.I <= 5) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0MvA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    DataEngineWrapper dataEngineWrapper = this.a.r;
                    if (dataEngineWrapper != null) {
                        dataEngineWrapper.onFirstScreen(jCurrentTimeMillis);
                    }
                    DataEngineWrapper dataEngineWrapper2 = this.a.r;
                    if (dataEngineWrapper2 != null) {
                        dataEngineWrapper2.LJJIIJ(jCurrentTimeMillis);
                    }
                    this.a.LJIIL(i, eCFMPLynxLoadResult);
                }
            });
            this.I++;
            return;
        }
        DataEngineWrapper dataEngineWrapper = this.r;
        if (dataEngineWrapper != null) {
            C583450Mnk c583450Mnk11 = dataEngineWrapper.LIZJ;
            if (c583450Mnk11 != null && c583450Mnk11.LLILLJJLI) {
                return;
            } else {
                dataEngineWrapper.onReport(i);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", "PERFORMANCE_LOG");
            jSONObject2.put("res_version", this.i.LJIJI);
            jSONObject2.put("page_name", this.j.getGlobalProps().get("page_name"));
            jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject2.put("log_id", this.n.LJJJJLL.LJIJI);
            DataEngineWrapper dataEngineWrapper2 = this.r;
            if (dataEngineWrapper2 != null && (c583450Mnk10 = dataEngineWrapper2.LIZJ) != null) {
                strLIZJ = c583450Mnk10.LIZJ();
            } else {
                strLIZJ = null;
            }
            jSONObject2.put("error_msg", strLIZJ);
            DataEngineWrapper dataEngineWrapper3 = this.r;
            if (dataEngineWrapper3 != null && (c583450Mnk9 = dataEngineWrapper3.LIZJ) != null) {
                numLJJIIJ = c583450Mnk9.LJJIIJ();
            } else {
                numLJJIIJ = null;
            }
            jSONObject2.put("status", numLJJIIJ);
            Integer num = this.i.LJIIJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            jSONObject2.put("render_thread_strategy", iIntValue);
            jSONObject2.putOpt("open_gyl_behavior", this.l);
            jSONObject2.putOpt("prefetch_for_gyl", Boolean.valueOf(this.v));
            jSONObject2.putOpt("prefetch_fot_gyl_v2", Boolean.valueOf(this.w));
            if (this.w) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject2.putOpt("data_is_prefetch", Integer.valueOf(i2));
            jSONObject2.putOpt("tab_id", this.d);
            long j = this.z;
            long jLongValue7 = 0;
            if (j > 0) {
                jSONObject2.put("t_invoke_init", j);
            }
            if (numLJJIIJ != null && numLJJIIJ.intValue() == 1) {
                DataEngineWrapper dataEngineWrapper4 = this.r;
                if (dataEngineWrapper4 != null && (c583450Mnk8 = dataEngineWrapper4.LIZJ) != null && (lLJIJI = c583450Mnk8.LJIJI()) != null) {
                    jLongValue = lLJIJI.longValue();
                } else {
                    jLongValue = 0;
                }
                DataEngineWrapper dataEngineWrapper5 = this.r;
                if (dataEngineWrapper5 != null && (c583450Mnk7 = dataEngineWrapper5.LIZJ) != null && (lLJIIJJI2 = c583450Mnk7.LJIIJJI()) != null) {
                    jLongValue2 = lLJIIJJI2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                jSONObject2.put("first_screen_duration", jLongValue2 - jLongValue);
                DataEngineWrapper dataEngineWrapper6 = this.r;
                if (dataEngineWrapper6 != null && (c583450Mnk6 = dataEngineWrapper6.LIZJ) != null && (lLJIJ = c583450Mnk6.LJIJ()) != null) {
                    jLongValue3 = lLJIJ.longValue();
                } else {
                    jLongValue3 = 0;
                }
                DataEngineWrapper dataEngineWrapper7 = this.r;
                if (dataEngineWrapper7 != null && (c583450Mnk5 = dataEngineWrapper7.LIZJ) != null && (lLJIILLIIL = c583450Mnk5.LJIILLIIL()) != null) {
                    jLongValue4 = lLJIILLIIL.longValue();
                } else {
                    jLongValue4 = 0;
                }
                jSONObject2.put("first_screen_net_duration", jLongValue4 - jLongValue3);
                DataEngineWrapper dataEngineWrapper8 = this.r;
                if (dataEngineWrapper8 != null && (c583450Mnk4 = dataEngineWrapper8.LIZJ) != null && (lLJIIL = c583450Mnk4.LJIIL()) != null) {
                    jLongValue5 = lLJIIL.longValue();
                } else {
                    jLongValue5 = 0;
                }
                DataEngineWrapper dataEngineWrapper9 = this.r;
                if (dataEngineWrapper9 != null && (c583450Mnk3 = dataEngineWrapper9.LIZJ) != null && (lLJIIJJI = c583450Mnk3.LJIIJJI()) != null) {
                    jLongValue6 = lLJIIJJI.longValue();
                } else {
                    jLongValue6 = 0;
                }
                jSONObject2.put("first_screen_render_duration", jLongValue6 - jLongValue5);
            }
            DataEngineWrapper dataEngineWrapper10 = this.r;
            if (dataEngineWrapper10 != null) {
                ECFMPLynxLoadResult eCFMPLynxLoadResult2 = dataEngineWrapper10.LJI;
                dataEngineWrapper10.LJI = null;
                if (eCFMPLynxLoadResult2 != null && (list = eCFMPLynxLoadResult2.LJIIIIZZ) != null && list.size() == 2) {
                    jSONObject2.putOpt("first_item_load_start", list.get(0));
                    jSONObject2.putOpt("first_item_load_end", list.get(1));
                }
            }
            if (this.C) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject2.put("flag_render_with_cache", i3);
            DataEngineWrapper dataEngineWrapper11 = this.r;
            if (dataEngineWrapper11 != null && (c583450Mnk2 = dataEngineWrapper11.LIZJ) != null && (c583450MnkLIZ = C583450Mnk.LIZ(c583450Mnk2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -671088641, -1, -1, 1073741823)) != null) {
                jSONObject = ECHybridGsonUtilKt.toJSONObject(c583450MnkLIZ);
            } else {
                jSONObject = null;
            }
            if (eCFMPLynxLoadResult != null && jSONObject != null) {
                jSONObject.put("count_total", eCFMPLynxLoadResult.LIZIZ);
                jSONObject.put("count_succ", eCFMPLynxLoadResult.LIZJ);
                jSONObject.put("count_fail", eCFMPLynxLoadResult.LIZLLL);
                jSONObject.put("t_all_lynx_card_load", eCFMPLynxLoadResult.LJ);
                jSONObject.put("t_all_lynx_card_create_view", eCFMPLynxLoadResult.LJFF);
            }
            jSONObject2.put("detail", jSONObject);
            jSONObject2.putOpt("parent_create_time", Long.valueOf(this.W));
            DataEngineWrapper dataEngineWrapper12 = this.r;
            if (dataEngineWrapper12 != null && (c583450Mnk = dataEngineWrapper12.LIZJ) != null) {
                numLJJII = c583450Mnk.LJJII();
            } else {
                numLJJII = null;
            }
            jSONObject2.putOpt("rebuild_scene", numLJJII);
            Long openTime = LJ().getOpenTime();
            if (openTime != null) {
                jLongValue7 = openTime.longValue();
            }
            jSONObject2.putOpt("t_recommend_open_time", Long.valueOf(jLongValue7));
            DataEngineWrapper dataEngineWrapper13 = this.r;
            if (dataEngineWrapper13 != null && (eCHybridDataEngine = dataEngineWrapper13.LIZ) != null) {
                boolValueOf = Boolean.valueOf(eCHybridDataEngine.LJII);
            }
            jSONObject2.putOpt("is_config_load_from_keva", boolValueOf);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.ecm7", "rfirscr", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        C589050Mwm c589050Mwm = C589050Mwm.LIZ;
        Integer num2 = this.i.LJIJ;
        c589050Mwm.getClass();
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new RunnableC589060Mwn(jSONObject2, num2, true, false));
        this.f7158Y = false;
    }

    public final void LJIIJJI(ECHybridListVO eCHybridListVO, int i, boolean z) {
        Object objCreateFailure;
        try {
            DataEngineWrapper dataEngineWrapper = this.r;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJJIJIL(System.currentTimeMillis());
            }
            this.n.LJJJJZ(eCHybridListVO, i, z);
            this.q.onFeedStateChanged(ECMallFeedState.INIT_WITH_CACHE_SUCCESS);
            this.C = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render with cached api response at ");
            sb.append(System.currentTimeMillis());
            StringBuilderCache.release(sb);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm7", "renwcacfed", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("render with cached api response failed at ");
            sb2.append(System.currentTimeMillis());
            StringBuilderCache.release(sb2);
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public ECMallFeedComponent(Context context, ECMallFeedConfig eCMallFeedConfig, IECMallFeedContainerAbility iECMallFeedContainerAbility, IECMallFeedStateListener iECMallFeedStateListener) {
        Lifecycle lifecycle;
        boolean zLIZIZ;
        boolean z;
        int iIntValue;
        Integer numValueOf;
        ListEngineOptConfig listEngineOptConfig;
        ECHybridDataEngine eCHybridDataEngine;
        IVerseService value;
        LifecycleOwner lifecycleOwner;
        this.a = context;
        this.b = eCMallFeedConfig;
        this.c = iECMallFeedContainerAbility;
        C588060MvB c588060MvB = new C588060MvB();
        this.g = c588060MvB;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 248));
        new LinkedHashSet();
        final String sceneId = String.valueOf(hashCode());
        String pageName = eCMallFeedConfig.LIZ;
        C588120MvH util = new InterfaceC588380Mvh() { // from class: X.0MvH
            @Override // X.InterfaceC588380Mvh
            public final ECLynxLoadType LIZ(int i) {
                return ECLynxLoadType.PRE_CREATE_VIEW;
            }
        };
        ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(context);
        if ((componentCallbacks2FindActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2FindActivity) != null) {
            lifecycle = lifecycleOwner.getLifecycle();
        } else {
            lifecycle = null;
        }
        if (lifecycle != null) {
            C588370Mvg.LIZ.getClass();
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            Intrinsics.checkNotNullParameter(util, "util");
            C588370Mvg.LIZIZ.put(sceneId, util);
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Mv8
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C588370Mvg c588370Mvg = C588370Mvg.LIZ;
                    String sceneId2 = sceneId;
                    c588370Mvg.getClass();
                    Intrinsics.checkNotNullParameter(sceneId2, "sceneId");
                    Map<String, InterfaceC588380Mvh> map = C588370Mvg.LIZIZ;
                    if (map.containsKey(sceneId2)) {
                        map.remove(sceneId2);
                    }
                }
            });
        } else {
            C588370Mvg.LIZ.getClass();
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            Intrinsics.checkNotNullParameter(util, "util");
            C588370Mvg.LIZIZ.put(sceneId, util);
        }
        IECMallGeckoService iECMallGeckoServiceLIZJ = ECMallGeckoService.LIZJ();
        if (iECMallGeckoServiceLIZJ != null) {
            zLIZIZ = iECMallGeckoServiceLIZJ.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        String strLJI = LJI();
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        String strLJ = eCMallFeedConfig.LJII;
        if (strLJ == null) {
            if (StringsKt__StringsKt.isBlank(eCMallFeedConfig.LIZ)) {
                strLJ = null;
            } else {
                strLJ = NativeMallGeckoHelper.LIZ.LJ(eCMallFeedConfig.LIZ);
                if (HybridAppInfoService.INSTANCE.isLocalTest() && (value = L0.getValue()) != null) {
                    value.getMallDebugService();
                }
            }
        }
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        if (!HybridAppInfoService.LJIIIZ() && !hybridAppInfoService.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        Integer num = eCMallFeedConfig.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        Lazy<ArrayList<String>> lazy = ListEngineOptConfig.LJIIL;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig = eCMallFeedConfig.LJFF;
        if (eCMallFeedImagePrefetchConfig != null) {
            numValueOf = Integer.valueOf(eCMallFeedImagePrefetchConfig.LJ);
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        boolean zContains = ListEngineOptConfig.LJIIL.getValue().contains(pageName);
        if (numValueOf == null && !zContains) {
            listEngineOptConfig = null;
        } else {
            listEngineOptConfig = new ListEngineOptConfig(null, null, null, null, null, null, Boolean.valueOf(zContains), null, null, numValueOf, null, null, 3519);
        }
        C586370MsS c586370MsS = new C586370MsS(sceneId, null, pageName, strLJI, mapEmptyMap, strLJ, zLIZIZ, z, false, 0, true, true, 0, false, false, true, 2, 1, null, iIntValue, 150L, 200L, null, listEngineOptConfig, null, eCMallFeedConfig.LJI, eCMallFeedConfig.LJIIIZ, eCMallFeedConfig.LJIIJ, 83886080);
        this.i = c586370MsS;
        FeedContainerAbility feedContainerAbility = new FeedContainerAbility();
        this.j = feedContainerAbility;
        C0N1J c0n1j = new C0N1J() { // from class: X.0Mu5
            @Override // X.C0N1J
            public final ECLynxCard Hp(ViewGroup viewGroup, String schema, String str, Map map, ViewGroup.LayoutParams layoutParams, IECLynxCardLifeCycle iECLynxCardLifeCycle, Map map2) {
                String str2;
                C590460Mz3 c590460Mz3;
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                Intrinsics.checkNotNullParameter(schema, "schema");
                ECLynxCard eCLynxCard = new ECLynxCard();
                Map<String, ? extends Object> globalProps = this.a.c.getGlobalProps();
                Map<String, ? extends Object> mapMapOf = null;
                if (iECLynxCardLifeCycle == null) {
                    iECLynxCardLifeCycle = new C590460Mz3((String) null, 3);
                }
                if ((iECLynxCardLifeCycle instanceof C590460Mz3) && (c590460Mz3 = (C590460Mz3) iECLynxCardLifeCycle) != null) {
                    c590460Mz3.a = eCLynxCard;
                }
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Lifecycle lifecycle2 = this.a.c.lifecycleOwner().getLifecycle();
                ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context2, lifecycle2, viewGroup, ECMallGeckoResourceHelper.LIZ(schema));
                if (str == null) {
                    str = "";
                }
                builder.initData(str);
                builder.pageName(this.a.b.LIZ);
                builder.pageLifecycle(this.a.c.lifecycleOwner().getLifecycle());
                builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                builder.ecGlobalProps(globalProps);
                Lazy lazy2 = MallBehaviorUtil.LIZ;
                builder.addConsumerBehavior(MallBehaviorUtil.LIZ(new C588900MwX(this.a.b.LIZ, schema)));
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJII()) {
                    if (this.a.c.isDarkMode()) {
                        str2 = "dark";
                    } else {
                        str2 = "light";
                    }
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", str2));
                }
                builder.rootGlobalProps(mapMapOf);
                builder.LJIJI = this.a.LJI();
                builder.LIZ(MapsKt__MapsKt.emptyMap());
                builder.ecLayoutParams(layoutParams);
                builder.lifecycle(iECLynxCardLifeCycle);
                ECMallFeedComponent eCMallFeedComponent = this.a;
                ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(eCMallFeedComponent.b.LIZ, eCMallFeedComponent.i.LIZ));
                builder.setLoadStrategy(ECLynxLoadType.PRE_CREATE_VIEW);
                HashMap map3 = new HashMap();
                map3.put("ec.lynxCardSetData", new C584970MqC(eCLynxCard));
                if (map2 != null && !map2.isEmpty()) {
                    map3.putAll(map2);
                }
                builder.ecBridgeMap(map3);
                builder.sceneID(this.a.i.LIZ);
                if (map != null) {
                    builder.appendInitData(map);
                }
                eCLynxCard.load(builder.build());
                return eCLynxCard;
            }
        };
        ECAppStateManager eCAppStateManager = new ECAppStateManager();
        this.k = eCAppStateManager;
        this.l = "";
        this.f7159m = new ArrayList();
        ECMallFeed eCMallFeed = new ECMallFeed(LJ(), feedContainerAbility, c586370MsS, null, null, null, c0n1j, eCAppStateManager, c588060MvB, null, 1536);
        this.n = eCMallFeed;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 241));
        FeedLifecycleObserver feedLifecycleObserver = new FeedLifecycleObserver();
        this.p = feedLifecycleObserver;
        C587920Mux c587920Mux = new C587920Mux(this);
        this.q = c587920Mux;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 243));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 246));
        this.f7155J = new ArrayList();
        this.K = new ArrayList();
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, ReportExperiment.MASK_REPORT));
        this.M = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.P = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 244));
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 249));
        this.R = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(416));
        this.S = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(415));
        this.W = -1L;
        this.f7157X = true;
        this.H0 = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare start at ");
        sb.append(System.currentTimeMillis());
        StringBuilderCache.release(sb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(), new ViewGroup.LayoutParams(-1, -1));
        iECMallFeedContainerAbility.lifecycleOwner().getLifecycle().addObserver(feedLifecycleObserver);
        c587920Mux.LIZ = iECMallFeedStateListener;
        InterfaceC587780Muj interfaceC587780Muj = new InterfaceC587780Muj() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeedComponent$configDTOCallback$1
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) {
                C0N3M.LIZJ(new ALambdaS143S1200000_14(this.LIZ, str, l, 10));
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                C0N3M.LIZJ(new ALambdaS143S1200000_14(this.LIZ, str, l, 11));
            }
        };
        this.r = eCMallFeed.LIZLLL;
        c587920Mux.onFeedStateChanged(ECMallFeedState.PREPARING);
        DataEngineWrapper dataEngineWrapper = this.r;
        if (dataEngineWrapper != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
            dataEngineWrapper.onBundleStart(System.currentTimeMillis());
            ConcurrentHashMap<String, C587960Mv1> concurrentHashMap = ECHybridDataEngine.LJJ;
            C587960Mv1 c587960Mv1 = concurrentHashMap.get(eCHybridDataEngine.LIZ);
            if (c587960Mv1 != null) {
                eCHybridDataEngine.LJIILIIL(c587960Mv1.LIZJ, c587960Mv1.LIZLLL);
                ECHybridConfigDTO eCHybridConfigDTO = c587960Mv1.LIZJ;
                eCHybridDataEngine.LJIIIZ = eCHybridConfigDTO;
                interfaceC587780Muj.LIZIZ(c587960Mv1.LIZ, c587960Mv1.LIZIZ, eCHybridConfigDTO, null);
                concurrentHashMap.remove(eCHybridDataEngine.LIZ);
                return;
            }
            eCHybridDataEngine.LJIIJ(null, ((Boolean) eCHybridDataEngine.LJIIL.getValue()).booleanValue() ? false : true, interfaceC587780Muj);
            return;
        }
        interfaceC587780Muj.LIZJ(null, null, null);
    }
}
