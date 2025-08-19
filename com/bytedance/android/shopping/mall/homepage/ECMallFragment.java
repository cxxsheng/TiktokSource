package com.bytedance.android.shopping.mall.homepage;

import X.AbstractC582470MmA;
import X.AbstractC583000Mn1;
import X.C0N07;
import X.C0N1J;
import X.C0N2I;
import X.C0N2K;
import X.C0N2N;
import X.C0N3M;
import X.C0N3X;
import X.C0N68;
import X.C0NAA;
import X.C0NBR;
import X.C0NF3;
import X.C0NF5;
import X.C0NFK;
import X.C0NFR;
import X.C0NFS;
import X.C5643021u;
import X.C582200Mlj;
import X.C582210Mlk;
import X.C582270Mlq;
import X.C582310Mlu;
import X.C582320Mlv;
import X.C582330Mlw;
import X.C582340Mlx;
import X.C582350Mly;
import X.C582390Mm2;
import X.C582400Mm3;
import X.C582420Mm5;
import X.C582440Mm7;
import X.C582480MmB;
import X.C582510MmE;
import X.C582530MmG;
import X.C582540MmH;
import X.C582610MmO;
import X.C582620MmP;
import X.C582640MmR;
import X.C582680MmV;
import X.C582730Mma;
import X.C582740Mmb;
import X.C582800Mmh;
import X.C582850Mmm;
import X.C582970Mmy;
import X.C583010Mn2;
import X.C583020Mn3;
import X.C583030Mn4;
import X.C583200MnL;
import X.C583260MnR;
import X.C583280MnT;
import X.C583420Mnh;
import X.C583430Mni;
import X.C583440Mnj;
import X.C583450Mnk;
import X.C583670Mo6;
import X.C583750MoE;
import X.C583840MoN;
import X.C583850MoO;
import X.C583870MoQ;
import X.C583970Moa;
import X.C584020Mof;
import X.C584030Mog;
import X.C584180Mov;
import X.C584430MpK;
import X.C584440MpL;
import X.C584450MpM;
import X.C584550MpW;
import X.C584940Mq9;
import X.C585360Mqp;
import X.C585820MrZ;
import X.C586370MsS;
import X.C586590Mso;
import X.C587040MtX;
import X.C587150Mti;
import X.C587220Mtp;
import X.C587590MuQ;
import X.C587610MuS;
import X.C588060MvB;
import X.C588210MvQ;
import X.C588370Mvg;
import X.C588560Mvz;
import X.C588570Mw0;
import X.C588600Mw3;
import X.C588700MwD;
import X.C588900MwX;
import X.C588940Mwb;
import X.C589010Mwi;
import X.C589050Mwm;
import X.C589210Mx2;
import X.C589380MxJ;
import X.C589520MxX;
import X.C589700Mxp;
import X.C589710Mxq;
import X.C590460Mz3;
import X.C591040Mzz;
import X.C591350N1e;
import X.C591460N1p;
import X.C591760N2t;
import X.C591820N2z;
import X.C592080N3z;
import X.C592350N5a;
import X.C592880N7b;
import X.C593400N9b;
import X.C595200NFz;
import X.C626502Ps;
import X.InterfaceC582360Mlz;
import X.InterfaceC582490MmC;
import X.InterfaceC582710MmY;
import X.InterfaceC582750Mmc;
import X.InterfaceC582760Mmd;
import X.InterfaceC582780Mmf;
import X.InterfaceC582810Mmi;
import X.InterfaceC582900Mmr;
import X.InterfaceC582930Mmu;
import X.InterfaceC583220MnN;
import X.InterfaceC583310MnW;
import X.InterfaceC583330MnY;
import X.InterfaceC583500Mnp;
import X.InterfaceC584010Moe;
import X.InterfaceC584190Mow;
import X.InterfaceC586110Ms2;
import X.InterfaceC586400MsV;
import X.InterfaceC587300Mtx;
import X.InterfaceC587780Muj;
import X.InterfaceC588170MvM;
import X.InterfaceC588430Mvm;
import X.InterfaceC590070MyQ;
import X.InterfaceC593620N9x;
import X.InterfaceC594220NCf;
import X.RunnableC582230Mlm;
import X.RunnableC582570MmK;
import X.RunnableC582700MmX;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.ECMallConfigs;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.opt.ECMallPopupRenderOptConfig;
import com.bytedance.android.shopping.mall.background.SaasBackground;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ECMallFeedDataReuseHelper;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh;
import com.bytedance.android.shopping.mall.feed.help.MallShelterHelp;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback;
import com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware;
import com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent;
import com.bytedance.android.shopping.mall.homepage.init.MallInitTaskManager;
import com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException;
import com.bytedance.android.shopping.mall.homepage.opt.MallCrashListener;
import com.bytedance.android.shopping.mall.homepage.opt.MallDrainageOpt;
import com.bytedance.android.shopping.mall.homepage.pagecard.PageCard;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineExtKt;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.android.shopping.mall.homepage.tools.MallGrayUtil;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.android.shopping.mall.settings.MallSettings;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCep;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallHostService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS42S0210000_14;
import kotlin.jvm.internal.ALambdaS634S0200000_14;
import kotlin.jvm.internal.ALambdaS79S0210000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS84S0110000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECMallFragment extends Fragment implements InterfaceC583330MnY, InterfaceC586110Ms2, InterfaceC593620N9x, IECNativeHomeContainer, C0N1J, InterfaceC583310MnW, InterfaceC590070MyQ, C0N2K, SceneInterface {
    public static final /* synthetic */ int G5 = 0;
    public final C583440Mnj A;
    public final C582400Mm3 A4;
    public final C582200Mlj A5;
    public final C583030Mn4 B;
    public boolean B4;
    public final Lazy B5;
    public int C;
    public ECLynxCard C1;
    public int C2;
    public final CopyOnWriteArrayList<Map<String, Object>> C3;
    public HomePageDTO C4;
    public final RunnableC582570MmK C5;
    public int D;
    public volatile boolean D4;
    public boolean D5;
    public final ECMallFragment$pageStateHelper$1 E;
    public volatile HomePageDTO E4;
    public boolean E5;
    public final Lazy F;
    public HomepageChunkedCallback F4;
    public boolean F5;
    public final Lazy G;
    public boolean G2;
    public C584450MpM G3;
    public C583970Moa G4;
    public final Lazy H;
    public final Lazy H0;
    public ECLynxCard H1;
    public boolean H2;
    public boolean H3;
    public final Lazy H4;
    public final Lazy I;
    public final Lazy I4;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f7161J;
    public boolean J4;
    public final Lazy K;
    public long K4;
    public final Lazy L;
    public final C582510MmE L0;
    public boolean L1;
    public long L4;
    public volatile Boolean M;
    public long M4;
    public volatile ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1 N;
    public final C583010Mn2 N4;

    /* renamed from: O, reason: collision with root package name */
    public volatile ECMallFragment$firstScreenFetch$9$onResult$1 f7162O;
    public final Lazy O4;
    public volatile boolean P;
    public ECHybridListEngine P0;
    public boolean P1;
    public boolean P2;
    public ECHybridListContainer P3;
    public boolean P4;
    public String Q;
    public boolean Q4;
    public String R;
    public Pair<? extends MutableLiveData<Boolean>, ? extends Object> R4;
    public final Lazy S;
    public View S4;
    public final Lazy T;
    public C589520MxX T1;
    public boolean T2;
    public final boolean T4;
    public final C582390Mm2 U;
    public final C582730Mma U4;
    public final MallCrashListener V;
    public IECNativeHomeHost V0;
    public C582340Mlx V1;
    public final List<C582270Mlq> V2;
    public long V3;
    public final Lazy V4;
    public boolean W;
    public long W4;

    /* renamed from: X, reason: collision with root package name */
    public Lambda f7163X;
    public C595200NFz X4;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f7164Y;
    public final ECMallFragment$onThemeChangeListener$1 Y4;
    public final List<InterfaceC582780Mmf> Z;
    public final Lazy Z4;
    public boolean a5;
    public DataEngineWrapper b1;
    public C582320Mlv b2;
    public boolean b4;
    public boolean b5;
    public final ECFMiddleware c;
    public boolean c5;
    public final C582610MmO d;
    public boolean d5;
    public ECMallFeed e;
    public final C582530MmG e5;
    public IHybridHostABService f;
    public final C588700MwD f5;
    public InterfaceC582750Mmc g;
    public ECHybridDataEngine g1;
    public boolean g2;
    public boolean g5;
    public final C582480MmB h;
    public boolean h5;
    public InterfaceC586400MsV i5;
    public final C589010Mwi j;
    public final Lazy j5;
    public final String k;
    public boolean k4;
    public final Lazy k5;
    public final C582540MmH l;
    public boolean l4;
    public final Lazy l5;

    /* renamed from: m, reason: collision with root package name */
    public C585820MrZ f7165m;
    public volatile boolean m4;
    public final Lazy m5;
    public boolean n;
    public boolean n4;
    public final Lazy n5;
    public boolean o;
    public final Map<String, String> o3;
    public boolean o4;
    public int o5;
    public Boolean p;
    public SmartRefreshLayout p1;
    public int p2;
    public boolean p4;
    public boolean p5;
    public final C584180Mov q;
    public long q4;
    public boolean q5;
    public final C582640MmR r;
    public boolean r4;
    public final Lazy r5;
    public final C582680MmV s;
    public final Lazy s4;
    public boolean s5;

    /* renamed from: t, reason: collision with root package name */
    public final C582440Mm7 f7166t;
    public final C588600Mw3 t4;
    public String t5;
    public final C588940Mwb u;
    public RecyclerView.OnScrollListener u1;
    public final TransmitHandler u2;
    public AnchorPendantManager u4;
    public String u5;
    public final Lazy v;
    public Pair<String, String> v1;
    public final TransmitHandler v2;
    public final HashMap<String, String> v4;
    public String v5;
    public final ECMallFragment$hostSetupListener$1 w;
    public FrameLayout w4;
    public boolean w5;
    public final String x;
    public String x1;
    public boolean x2;
    public FrameLayout x4;
    public final Lazy x5;
    public final C583420Mnh y;
    public final List<String> y1;
    public boolean y2;
    public final C591040Mzz y4;
    public final Lazy y5;
    public final C583430Mni z;
    public final ECAppStateManager z4;
    public Pair<? extends Function0<Unit>, ? extends Function0<Unit>> z5;

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void Au() {
    }

    @Override // X.InterfaceC586110Ms2
    public final InterfaceC590070MyQ Up() {
        return this;
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean dE() {
        return false;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/mall/homepage/ECMallFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECMallFragment";
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean isAttached() {
        return true;
    }

    @Override // X.InterfaceC586110Ms2
    public final void og() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
    }

    @Override // X.InterfaceC586110Ms2
    public final void xo() {
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final boolean By() {
        return this.p4;
    }

    @Override // X.InterfaceC586110Ms2
    public final C588940Mwb D7() {
        return this.u;
    }

    @Override // X.InterfaceC586110Ms2
    public final C582400Mm3 Fh() {
        return this.A4;
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> KG() {
        return this.v4;
    }

    @Override // X.InterfaceC586110Ms2
    public final String Sj() {
        return this.R;
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean bO() {
        return this.x2;
    }

    @Override // X.InterfaceC590070MyQ
    public final boolean xH() {
        return this.H2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0b60  */
    /* JADX WARN: Type inference failed for: r1v120, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v171 */
    /* JADX WARN: Type inference failed for: r1v172 */
    /* JADX WARN: Type inference failed for: r1v173 */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v38, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, X.0MpK] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r53, android.os.Bundle r54) throws org.json.JSONException, com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException {
        /*
            Method dump skipped, instructions count: 2915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0642 A[EDGE_INSN: B:497:0x0642->B:327:0x0642 BREAK  A[LOOP:2: B:322:0x0627->B:499:?]] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x065b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x08d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fW(com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO r143, java.lang.String r144, java.lang.String r145, final boolean r146) throws com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException {
        /*
            Method dump skipped, instructions count: 2284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.fW(com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO, java.lang.String, java.lang.String, boolean):void");
    }

    static {
        new Object() { // from class: X.0Mmg
        };
    }

    public final String IV() {
        return this.c.LIZ();
    }

    @Override // X.InterfaceC586110Ms2
    public final void L1() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.L1();
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final Fragment LLLIIL() {
        return getParentFragment();
    }

    public final IECNativeHomeArgument MV() {
        return this.c.LJIIJJI();
    }

    public final InterfaceC582490MmC NV() {
        return this.c.LJIIL();
    }

    public final String OV() {
        return this.c.LJIILLIIL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final InterfaceC582490MmC Pe() {
        return NV();
    }

    @Override // X.InterfaceC586110Ms2
    public final void Yf() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.Lm();
        }
    }

    @Override // X.C0N2K
    public final void Yi() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.xh();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final boolean kc() {
        return this.c.LJIJ();
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean nq() {
        return this.c.LJIJJ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final C588060MvB se() {
        return this.c.LJJIJIIJI;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void F8() throws JSONException {
        if (this.G2 && this.J4) {
            lW(false, false, false);
            this.J4 = false;
        }
    }

    public final void FW() {
        this.x2 = false;
        QmiHandler.removeCallbacks2(this.u2, this.C5);
    }

    public final ECMallFavoriteSectionHelper JV() {
        return (ECMallFavoriteSectionHelper) this.c.LJJIIJ.getValue();
    }

    @Override // X.InterfaceC586110Ms2
    public final C587220Mtp LLIIIL() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.LLIIIL();
        }
        return null;
    }

    @Override // X.InterfaceC586110Ms2
    public final View LLLLII() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.LLLLII();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final View LLLLIIL() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g1a);
        }
        return null;
    }

    @Override // X.InterfaceC586110Ms2
    public final void Lr() {
        if (this.n) {
            return;
        }
        this.n = true;
    }

    @Override // X.InterfaceC586110Ms2
    public final InterfaceC588430Mvm Sl() {
        return (MallShelterHelp) this.v.getValue();
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean Xb() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.JB();
        }
        return false;
    }

    @Override // X.InterfaceC586110Ms2
    public final void closePage() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean dS() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.w2();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map<String, Object> getGlobalProps() {
        Map<String, Object> queryMap;
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost == null || (queryMap = iECNativeHomeHost.getQueryMap()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return queryMap;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final boolean isDarkMode() {
        return Intrinsics.areEqual(this.c.LJI(), "dark");
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final LifecycleOwner lifecycleOwner() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return viewLifecycleOwner;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final InterfaceC587300Mtx mB() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.ks();
        }
        return null;
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean mK() {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.oO();
        }
        return false;
    }

    @Override // X.InterfaceC586110Ms2
    public final InterfaceC588170MvM rh() {
        return this.c.LJJIJIIJI.LIZ();
    }

    @Override // X.InterfaceC593620N9x
    public final void sA() {
        C592880N7b ability = new InterfaceC586400MsV() { // from class: X.0N7b
            @Override // X.InterfaceC586400MsV
            public final boolean LIZ() {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LIZ();
                return false;
            }

            @Override // X.InterfaceC586400MsV
            public final boolean LIZJ() {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LIZJ();
                return false;
            }

            @Override // X.InterfaceC586400MsV
            public void onSearchEvent() {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().onSearchEvent();
            }

            @Override // X.InterfaceC586400MsV
            public final void LJI(String str) {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LJII();
            }

            @Override // X.InterfaceC586400MsV
            public final void LJFF(int i, View view) {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LJFF();
            }

            @Override // X.InterfaceC586400MsV
            public final void LJIIIIZZ(String str, String str2) {
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LJIIIIZZ();
            }

            @Override // X.InterfaceC586400MsV
            public final void LIZLLL(Function1<? super Continuation<? super C587130Mtg>, ? extends Object> function1, Function3<? super C587130Mtg, ? super Integer, ? super JSONObject, Unit> function3) {
                ILegouMallBizApi.LIZ.getClass();
                ILegouMallBizApi iLegouMallBizApiLIZ = C592910N7e.LIZ();
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(function3, 3);
                iLegouMallBizApiLIZ.LJIIIZ();
            }

            @Override // X.InterfaceC586400MsV
            public final void LJII(ECHybridListVO listVO, Map<String, ? extends Object> eventParams) {
                Intrinsics.checkNotNullParameter(listVO, "listVO");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LJI(listVO, eventParams);
            }

            @Override // X.InterfaceC586400MsV
            public final void LJ(View view, String sceneId, boolean z) {
                Intrinsics.checkNotNullParameter(sceneId, "sceneId");
                ILegouMallBizApi.LIZ.getClass();
                C592910N7e.LIZ().LIZIZ(sceneId);
            }
        };
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.i5 = ability;
    }

    public final void UV() {
        C584440MpL c584440MpL;
        C584450MpM c584450MpM = this.G3;
        if ((c584450MpM instanceof C584430MpK) && (c584440MpL = (C584440MpL) c584450MpM) != null) {
            String str = this.c.LJJII.LIZJ;
            if (!c584440MpL.LJIILL()) {
                c584440MpL.LJ(C583850MoO.LIZ(str));
            }
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, String> Wi() {
        Map<String, String> grassParams;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV == null || (grassParams = iECNativeHomeArgumentMV.getGrassParams()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return grassParams;
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> getPageInfo() {
        Map<String, Object> pageInfo;
        Map<String, Object> mutableMap;
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost == null || (pageInfo = iECNativeHomeHost.getPageInfo()) == null || (mutableMap = MapsKt__MapsKt.toMutableMap(pageInfo)) == null) {
            return new LinkedHashMap();
        }
        return mutableMap;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void pageRequestRetry() {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "start page request retry");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.ue();
        }
        dW(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment.pageRequestRetry.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ECMallFragment eCMallFragment = ECMallFragment.this;
                eCMallFragment.zV(null, new ALambdaS898S0100000_14(eCMallFragment, 250), true);
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment.pageRequestRetry.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ECMallFragment.this.showErrorView();
                IECNativeHomeHost iECNativeHomeHost2 = ECMallFragment.this.V0;
                if (iECNativeHomeHost2 != null) {
                    iECNativeHomeHost2.Jw();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void parentPause() throws JSONException {
        if (this.G2) {
            nW();
            MallShelterHelp mallShelterHelp = (MallShelterHelp) this.v.getValue();
            if (mallShelterHelp != null) {
                boolean z = mallShelterHelp.LJ;
                mallShelterHelp.LJ = false;
                if (z) {
                    this.J4 = true;
                    return;
                }
            }
            lW(false, false, false);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void parentResume() throws JSONException {
        if (this.G2) {
            mW();
            lW(true, false, false);
            ECMallFeed eCMallFeed = this.e;
            if (eCMallFeed != null) {
                eCMallFeed.LJJIJL(eCMallFeed.LJJLL);
            }
        }
    }

    public final boolean sW() {
        ECHybridDataEngine eCHybridDataEngine;
        String cacheByApiKey;
        InterfaceC582750Mmc interfaceC582750Mmc = this.g;
        if (interfaceC582750Mmc != null && interfaceC582750Mmc.wH() && (eCHybridDataEngine = this.g1) != null && (cacheByApiKey = eCHybridDataEngine.getCacheByApiKey("homepage")) != null && cacheByApiKey.length() != 0) {
            return true;
        }
        return false;
    }

    public final void showErrorView() {
        IECNativeHomeHost iECNativeHomeHost;
        ECHybridListEngine eCHybridListEngine = this.P0;
        if ((eCHybridListEngine == null || eCHybridListEngine.getData() == null) && (iECNativeHomeHost = this.V0) != null) {
            iECNativeHomeHost.showError((C2428091) new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment.showErrorView.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C0NEU
    public final boolean us() {
        InterfaceC582490MmC interfaceC582490MmCNV = NV();
        if (interfaceC582490MmCNV != null && interfaceC582490MmCNV.LIZ(this.C1)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> EP() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECMFTopBarComponent eCMFTopBarComponent = this.d.d;
        if (eCMFTopBarComponent != null) {
            linkedHashMap.put("t_top_bar_load", Long.valueOf(eCMFTopBarComponent.n));
            linkedHashMap.put("t_top_bar_create_view", Long.valueOf(eCMFTopBarComponent.f7188m));
        }
        return linkedHashMap;
    }

    public final void GV() {
        ECMallFeed.ReportAbility reportAbility;
        if (this.e != null && (!this.C3.isEmpty())) {
            Iterator<Map<String, Object>> it = this.C3.iterator();
            while (it.hasNext()) {
                Map<String, ? extends Object> next = it.next();
                ECMallFeed eCMallFeed = this.e;
                if (eCMallFeed != null && (reportAbility = eCMallFeed.LJJLIIIJILLIZJL) != null) {
                    Intrinsics.checkNotNull(next);
                    reportAbility.LIZ(next, null, null, false);
                }
            }
            this.C3.clear();
        }
    }

    @Override // X.InterfaceC593620N9x, com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void LLZZZIL() {
        String str;
        IHybridHostService iHybridHostServiceObtainECHostService;
        Map<String, String> landingInfo;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null && (landingInfo = iECNativeHomeArgumentMV.getLandingInfo()) != null) {
            str = landingInfo.get("schema");
        } else {
            str = null;
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && iHybridHostServiceObtainECHostService2.isSearchNewAbSchema(str) && (iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService()) != null && iHybridHostServiceObtainECHostService.resumeMallAfterFinish() && !this.h5) {
            this.h5 = true;
            kW();
        }
    }

    public final void cW() {
        IECNativeHomeHost iECNativeHomeHost;
        if (!this.B4 && (iECNativeHomeHost = this.V0) != null) {
            iECNativeHomeHost.showNormal();
        }
        Iterator<InterfaceC582780Mmf> it = this.Z.iterator();
        while (it.hasNext()) {
            it.next().LJFF(false);
        }
    }

    public final boolean hW() {
        String str;
        Map<String, String> landingInfo;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null && (landingInfo = iECNativeHomeArgumentMV.getLandingInfo()) != null) {
            str = landingInfo.get("schema");
        } else {
            str = null;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.isSearchNewAbSchema(str);
        }
        return false;
    }

    public final boolean jW() {
        Boolean bool;
        IHybridHostABService hostAB;
        C583670Mo6 c583670Mo6 = ECMallPopupRenderOptConfig.Companion;
        String strLJIIJ = this.c.LJIIJ();
        c583670Mo6.getClass();
        if (C583670Mo6.LIZIZ(strLJIIJ) > 0) {
            return true;
        }
        if (this.f == null) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                hostAB = iHybridHostServiceObtainECHostService.getHostAB();
            } else {
                hostAB = null;
            }
            this.f = hostAB;
        }
        IHybridHostABService iHybridHostABService = this.f;
        if (iHybridHostABService != null && (bool = (Boolean) iHybridHostABService.getValue("mall_api_pre_main_process_enabled", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC586110Ms2
    public final ViewGroup oF() {
        View view;
        Fragment parentFragment;
        if (this.c.LIZJ()) {
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null && (parentFragment = parentFragment2.getParentFragment()) != null) {
                view = parentFragment.getView();
            } else {
                view = null;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            return (ViewGroup) view;
        }
        return this.w4;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ECLynxCard eCLynxCard;
        final View viewKitRealView;
        super.onDestroyView();
        final ViewGroup viewGroup = this.c.LJJ;
        if (viewGroup != null && (eCLynxCard = this.C1) != null && (viewKitRealView = eCLynxCard.kitRealView()) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.07lE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewKitRealView);
                }
            });
        }
        this.d.onDestroyView();
    }

    public final void uW() {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "refreshFromSearch");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refresh_source", "search_pitaya_signal");
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            eCMallFeed.LJZI = true;
        }
        uk(linkedHashMap, true, false, false, false, AFLambdaS368S0000000_14.get$arr$(119));
    }

    public final void HW() {
        List<String> listLIZIZ;
        List<String> listLJ;
        String str = MallOptUtil.LIZ;
        String strLJIIJ = this.c.LJIIJ();
        if (strLJIIJ != null && (listLIZIZ = MallOptUtil.LJ().LIZIZ()) != null && listLIZIZ.contains(strLJIIJ) && (listLJ = MallOptUtil.LJ().LJ()) != null) {
            ECEventCenter.LIZ.getClass();
            ECEventCenter.LIZIZ().LIZIZ(listLJ, true);
        } else {
            ECEventCenter.LIZ.getClass();
            ECEventCenter.LIZIZ().LIZIZ(null, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // X.InterfaceC586110Ms2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean VA() {
        /*
            r4 = this;
            X.0N2t r0 = X.C591760N2t.LIZIZ
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService r0 = r0.getIHybridHostUserService()
            boolean r0 = r0.isLogin()
            r3 = 0
            if (r0 != 0) goto L6b
            kotlin.Lazy r0 = r4.k5
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L69
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = r4.e
            if (r0 == 0) goto L67
            int r1 = r0.LJJJI
        L21:
            kotlin.Lazy r0 = r4.k5
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 < r0) goto L69
            r2 = 0
        L30:
            kotlin.Lazy r0 = r4.l5
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L65
            int r1 = r4.o5
            kotlin.Lazy r0 = r4.l5
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 < r0) goto L65
            r1 = 0
        L4f:
            boolean r0 = r4.m4
            if (r0 != 0) goto L57
            boolean r0 = r4.n4
            if (r0 == 0) goto L64
        L57:
            boolean r0 = r4.o4
            if (r0 != 0) goto L64
            boolean r0 = r4.x2
            if (r0 != 0) goto L64
            if (r2 == 0) goto L64
            if (r1 == 0) goto L64
            r3 = 1
        L64:
            return r3
        L65:
            r1 = 1
            goto L4f
        L67:
            r1 = 0
            goto L21
        L69:
            r2 = 1
            goto L30
        L6b:
            r2 = 1
            r1 = 1
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.VA():boolean");
    }

    public final void VV() throws JSONException {
        if (this.P2) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "gecko finish");
        this.P2 = true;
        boolean zHW = true ^ hW();
        if (hW()) {
            if (zHW && this.d5) {
                this.d5 = false;
            } else {
                return;
            }
        }
        Iterator it = ((ArrayList) this.V2).iterator();
        while (it.hasNext()) {
            C582270Mlq c582270Mlq = (C582270Mlq) it.next();
            if (c582270Mlq.LIZIZ != null) {
                String str = c582270Mlq.LIZ;
                Intrinsics.checkNotNull(str);
                String str2 = c582270Mlq.LIZIZ;
                Function1<Boolean, Unit> function1 = c582270Mlq.LIZLLL;
                Intrinsics.checkNotNull(function1);
                CV(str, str2, null, function1, "");
            } else {
                String str3 = c582270Mlq.LIZ;
                Intrinsics.checkNotNull(str3);
                Throwable th = c582270Mlq.LIZJ;
                Intrinsics.checkNotNull(th);
                Function1<Boolean, Unit> function12 = c582270Mlq.LIZLLL;
                Intrinsics.checkNotNull(function12);
                AV(function12, str3, th);
            }
        }
        ((ArrayList) this.V2).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC590070MyQ
    public final boolean Yt() {
        IHybridHostABService hostAB;
        Object value;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.W4;
        Integer num = 1000;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("na_mall_straight_dispatch_opt_least_duration", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("na_mall_straight_dispatch_opt_least_duration");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (jCurrentTimeMillis > num.intValue()) {
            return true;
        }
        return false;
    }

    public final void eW() {
        final Boolean boolValueOf;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null) {
            boolValueOf = Boolean.valueOf(iECNativeHomeArgumentMV.getEnableFirstScreenStraightOut());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C582740Mmb c582740Mmb = C582740Mmb.LIZ;
            String tag = OV();
            c582740Mmb.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            ConcurrentHashMap<String, InterfaceC594220NCf> concurrentHashMap = C582740Mmb.LIZIZ;
            if (concurrentHashMap.containsKey(tag)) {
                concurrentHashMap.remove(tag);
            }
            EW(null);
        }
        IECMallHostService iECMallHostServiceLJIIIZ = ECMallHostService.LJIIIZ();
        if (iECMallHostServiceLJIIIZ != null) {
            iECMallHostServiceLJIIIZ.LIZJ();
        }
        dW(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$initDataOnCreate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment$initDataOnCreate$1.invoke():java.lang.Object");
            }
        }, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$initDataOnCreate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.showErrorView();
                IECNativeHomeHost iECNativeHomeHost = this.this$0.V0;
                if (iECNativeHomeHost != null) {
                    iECNativeHomeHost.Jw();
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZIZ(C0NFR.LIZIZ, "init data failed");
                return Unit.INSTANCE;
            }
        });
    }

    public final void nW() {
        ECMallFragment$pageStateHelper$1 eCMallFragment$pageStateHelper$1 = this.E;
        Iterator it = ((ArrayList) eCMallFragment$pageStateHelper$1.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC582810Mmi) it.next()).LJIILJJIL(eCMallFragment$pageStateHelper$1.LIZ());
        }
        MallCrashListener mallCrashListener = this.V;
        mallCrashListener.getClass();
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL() && mallCrashListener.LIZ) {
            Npth.unregisterCrashCallback(mallCrashListener.LIZJ, CrashType.ALL);
            mallCrashListener.LIZ = true;
        }
        Iterator it2 = ((ArrayList) this.Z).iterator();
        while (it2.hasNext()) {
            ((InterfaceC582780Mmf) it2.next()).LJ(false);
        }
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            eCMallFeed.LJJLIIIJILLIZJL.LJI(false);
        }
        Lazy lazy = ECMallFeedDataReuseHelper.LIZ;
        ECMallFeedDataReuseHelper.LIZIZ(this.c.LJIIJ(), IV());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() throws org.json.JSONException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r5 = this;
            super.onPause()
            com.bytedance.android.ec.hybrid.card.event.ECEventCenter r0 = com.bytedance.android.ec.hybrid.card.event.ECEventCenter.LIZ
            r0.getClass()
            com.bytedance.android.ec.hybrid.service.IECEventCenterService r0 = com.bytedance.android.ec.hybrid.card.event.ECEventCenter.LIZIZ()
            r3 = 0
            r4 = 0
            r0.LIZIZ(r3, r4)
            kotlin.Lazy r0 = r5.T
            java.lang.Object r0 = r0.getValue()
            X.0Moe r0 = (X.InterfaceC584010Moe) r0
            if (r0 == 0) goto L1e
            r0.LIZ()
        L1e:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NF3 r2 = X.C0NF3.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ECMallFragment#onPause()@"
            r1.append(r0)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
            boolean r0 = r5.G2
            if (r0 != 0) goto L53
            r5.nW()
            kotlin.Lazy r0 = r5.v
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.shopping.mall.feed.help.MallShelterHelp r2 = (com.bytedance.android.shopping.mall.feed.help.MallShelterHelp) r2
            r1 = 1
            if (r2 == 0) goto L5b
            boolean r0 = r2.LJ
            r2.LJ = r4
            if (r0 != r1) goto L5b
            r5.J4 = r1
        L53:
            X.0N2z r0 = X.C591820N2z.LIZ
            r0.getClass()
            X.C591820N2z.LIZIZ = r3
            return
        L5b:
            r5.lW(r4, r4, r4)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.onPause():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() throws JSONException {
        super.onStop();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFragment#onStop()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        this.d.onStop();
        if (!this.G2 && this.J4) {
            lW(false, false, false);
            this.J4 = false;
        }
        C593400N9b c593400N9b = C593400N9b.LIZ;
        Context context = getContext();
        String pageName = this.c.LJIIJ();
        c593400N9b.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        synchronized (C593400N9b.LIZJ) {
            C593400N9b.LIZIZ.remove(pageName);
        }
        if (context != null) {
            C593400N9b.LIZIZ(context, pageName);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final String wT() {
        ECHybridListAdapter adapter;
        ECLynxCardHolder eCLynxCardHolder;
        ECLynxCard lynxCard;
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        ECHybridListContainer eCHybridListContainer = this.P3;
        ECHybridRecyclerView recyclerView = null;
        if (eCHybridListContainer != null) {
            recyclerView = eCHybridListContainer.getRecyclerView();
        }
        C582350Mly c582350Mly = new C582350Mly(iECNativeHomeHost, recyclerView);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C582310Mlu c582310Mlu = new C582310Mlu(c582350Mly);
        ECHybridRecyclerView eCHybridRecyclerView = c582310Mlu.LIZ.LIZIZ;
        if (eCHybridRecyclerView != null && (adapter = eCHybridRecyclerView.getAdapter()) != null) {
            Iterator<BaseViewHolder> it = adapter.g.iterator();
            while (it.hasNext()) {
                BaseViewHolder next = it.next();
                if ((next instanceof ECLynxCardHolder) && (eCLynxCardHolder = (ECLynxCardHolder) next) != null && (lynxCard = eCLynxCardHolder.getLynxCard()) != null) {
                    lynxCard.i = true;
                    ((ArrayList) c582310Mlu.LIZIZ).add(lynxCard);
                }
            }
        }
        C582310Mlu.LIZJ.put(string, c582310Mlu);
        return string;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        String str;
        Map<String, Object> queryMap;
        Map<String, String> landingInfo;
        C583450Mnk c583450Mnk;
        super.onResume();
        Lazy lazy = ECImageCustomDiskCacheHelper.LIZ;
        ECImageCustomDiskCacheHelper.LIZJ(hashCode(), this.c.LJIIJ(), this.c.LJIIIIZZ());
        DataEngineWrapper dataEngineWrapper = this.b1;
        if (dataEngineWrapper != null && (c583450Mnk = dataEngineWrapper.LIZJ) != null && c583450Mnk.LLILLJJLI) {
            HW();
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFragment#onResume()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        if (!this.G2) {
            mW();
            lW(true, false, false);
            ECMallFeed eCMallFeed = this.e;
            if (eCMallFeed != null) {
                eCMallFeed.LJJIJL(eCMallFeed.LJJLL);
            }
        }
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        LinkedHashMap linkedHashMap = null;
        if (iECNativeHomeArgumentMV != null && (landingInfo = iECNativeHomeArgumentMV.getLandingInfo()) != null) {
            str = landingInfo.get("schema");
        } else {
            str = null;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && iHybridHostServiceObtainECHostService.isSearchNewAbSchema(str)) {
            if (!this.g5) {
                this.g5 = true;
            } else if (!this.h5) {
                this.h5 = true;
                kW();
            }
        }
        C591820N2z c591820N2z = C591820N2z.LIZ;
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            queryMap = iECNativeHomeHost.getQueryMap();
        } else {
            queryMap = null;
        }
        c591820N2z.getClass();
        if (queryMap != null) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(queryMap);
        }
        C591820N2z.LIZIZ = linkedHashMap;
        InterfaceC584010Moe interfaceC584010Moe = (InterfaceC584010Moe) this.T.getValue();
        if (interfaceC584010Moe != null) {
            interfaceC584010Moe.LIZ();
        }
    }

    public final void kW() {
        DataEngineWrapper dataEngineWrapper = this.b1;
        if (dataEngineWrapper != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (dataEngineWrapper.LIZJ.LJIIJ() == null) {
                dataEngineWrapper.LIZJ = C583450Mnk.LIZ(dataEngineWrapper.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(jCurrentTimeMillis), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -33, 1073741823);
            }
        }
        DataEngineWrapper dataEngineWrapper2 = this.b1;
        if (dataEngineWrapper2 != null && dataEngineWrapper2.LIZJ.LJIIIZ() == null) {
            dataEngineWrapper2.LIZJ = C583450Mnk.LIZ(dataEngineWrapper2.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "new_ab_resume_bind_data", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -65, 1073741823);
        }
        vV("new_ab_resume_bind_data", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mW() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.mW():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void oW() {
        Object value;
        FragmentActivity activity;
        List listLJ;
        List<ECPreloadConfigItemV3> preloadTemplateConfigV3;
        Map<String, Object> queryMap;
        ListIterator listIterator;
        Object obj;
        String string;
        Object objCreateFailure;
        String preloadTemplateConfig;
        IHybridHostABService hostAB;
        if (getContext() != null && getActivity() != null) {
            FragmentActivity activity2 = getActivity();
            boolean z = false;
            if (activity2 != null && activity2.isFinishing()) {
                return;
            }
            this.W = true;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService == null || (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) == null || (value = hostAB.getValue("ec_mall_useless_logic_opt", 0)) == null) {
                value = 0;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_useless_logic_opt");
            sb.append(", Value: ");
            sb.append(value);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            if (((Number) value).intValue() <= 0) {
                if (getContext() == null || getActivity() == null || ((activity = getActivity()) != null && activity.isFinishing())) {
                    ECMallLogUtil.LJIIIIZZ(C0NFR.LIZIZ, "tryPreloadTemplates context is null");
                } else {
                    ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "start preload template");
                    Object obj2 = null;
                    try {
                        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
                        if (iECNativeHomeArgumentMV != null) {
                            preloadTemplateConfig = iECNativeHomeArgumentMV.getPreloadTemplateConfig();
                        } else {
                            preloadTemplateConfig = null;
                        }
                        listLJ = C591350N1e.LJ(preloadTemplateConfig, ECPreloadConfigItemV3[].class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ecm", "inprei", "java/lang/Throwable", ProfileManager.VERSION);
                        listLJ = null;
                    }
                    C588600Mw3 c588600Mw3 = this.t4;
                    ECHybridDataEngine eCHybridDataEngine = this.g1;
                    Intrinsics.checkNotNull(eCHybridDataEngine);
                    ECHybridConfigDTO eCHybridConfigDTO = eCHybridDataEngine.LJIIIZ;
                    if (eCHybridConfigDTO != null) {
                        preloadTemplateConfigV3 = eCHybridConfigDTO.getPreloadTemplateConfigV3();
                    } else {
                        preloadTemplateConfigV3 = null;
                    }
                    IECNativeHomeHost iECNativeHomeHost = this.V0;
                    if (iECNativeHomeHost != null) {
                        queryMap = iECNativeHomeHost.getQueryMap();
                    } else {
                        queryMap = null;
                    }
                    ((ArrayList) c588600Mw3.LIZ).clear();
                    if (queryMap != null && (obj = queryMap.get("ec_device_score")) != null && (string = obj.toString()) != null) {
                        try {
                            objCreateFailure = Double.valueOf(Double.parseDouble(string));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.ho.t.mal53", "sepreset1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj2 = objCreateFailure;
                        }
                        c588600Mw3.LIZJ = (Double) obj2;
                    }
                    if (listLJ != null && (!listLJ.isEmpty())) {
                        for (Object obj3 : listLJ) {
                            if (obj3 instanceof ECPreloadConfigItemV3) {
                                ((ArrayList) c588600Mw3.LIZIZ).add(obj3);
                                if (c588600Mw3.LIZ((ECPreloadConfigItemV3) obj3)) {
                                    ((ArrayList) c588600Mw3.LIZ).add(obj3);
                                }
                            }
                        }
                    } else if (preloadTemplateConfigV3 != null) {
                        for (ECPreloadConfigItemV3 eCPreloadConfigItemV3 : preloadTemplateConfigV3) {
                            ((ArrayList) c588600Mw3.LIZIZ).add(eCPreloadConfigItemV3);
                            if (c588600Mw3.LIZ(eCPreloadConfigItemV3)) {
                                ((ArrayList) c588600Mw3.LIZ).add(eCPreloadConfigItemV3);
                            }
                        }
                    }
                    if (!this.g2 && this.P0 != null && (!((ArrayList) this.t4.LIZ).isEmpty())) {
                        this.g2 = true;
                        ECHybridListEngine eCHybridListEngine = this.P0;
                        Intrinsics.checkNotNull(eCHybridListEngine);
                        C588600Mw3 c588600Mw32 = this.t4;
                        c588600Mw32.getClass();
                        C591760N2t c591760N2t = C591760N2t.LIZIZ;
                        if (!c591760N2t.getMallShowFeedTabs()) {
                            c588600Mw32.LIZIZ("category_tab");
                        }
                        if (c591760N2t.getMallUseNewHeaderCard()) {
                            c588600Mw32.LIZIZ("header_card");
                        } else {
                            c588600Mw32.LIZIZ("header_card_v2");
                        }
                        List<ECPreloadConfigItemV3> list = c588600Mw32.LIZ;
                        C589210Mx2 c589210Mx2 = eCHybridListEngine.LJIIIZ;
                        c589210Mx2.getClass();
                        Logger.debug();
                        ((LinkedHashMap) c589210Mx2.LIZLLL).clear();
                        if (list != null && (listIterator = ((ArrayList) list).listIterator()) != null) {
                            while (listIterator.hasNext()) {
                                c589210Mx2.LIZLLL.put(listIterator.next(), 0);
                            }
                        }
                    }
                }
            }
            C582510MmE c582510MmE = this.L0;
            IECNativeHomeArgument iECNativeHomeArgumentMV2 = MV();
            if (iECNativeHomeArgumentMV2 != null && iECNativeHomeArgumentMV2.getEnableFirstScreenStraightOut()) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (C583750MoE.LIZ(contextRequireContext, IV()).length() > 0 && !sW()) {
                    z = true;
                }
            }
            c582510MmE.LJFF(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFragment#onStart()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        if (!this.c.LJIJI()) {
            Lazy<String> lazy2 = ECMallHomepageService.LJIIIZ;
            ECMallFeed eCMallFeed = this.e;
            InterfaceC582490MmC interfaceC582490MmCNV = NV();
            Object obj = null;
            ECMallHomepageService eCMallHomepageServiceLIZ = C583200MnL.LIZ(null);
            if (eCMallHomepageServiceLIZ != null && !Intrinsics.areEqual(this, eCMallHomepageServiceLIZ.LIZ)) {
                Map<String, Object> globalProps = getGlobalProps();
                if (globalProps != null) {
                    obj = globalProps.get("page_name");
                }
                String strValueOf = String.valueOf(obj);
                if (!Intrinsics.areEqual(strValueOf, ECMallHomepageService.LJIIIZ.getValue())) {
                    C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ECMallHomepageService#setupInstance(), pageName is not matched, pageName = ");
                    sb2.append(strValueOf);
                    sb2.append(", instance = homepage@");
                    sb2.append(hashCode());
                    ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb2));
                    return;
                }
                C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ECMallHomepageService#setupInstance(), setup with homepage@");
                sb3.append(hashCode());
                ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb3));
                eCMallHomepageServiceLIZ.LIZ = this;
                eCMallHomepageServiceLIZ.LIZIZ = interfaceC582490MmCNV;
                if (eCMallFeed == null) {
                    return;
                }
                Iterator<RecyclerView.OnScrollListener> it = eCMallHomepageServiceLIZ.LJII.iterator();
                while (it.hasNext()) {
                    RecyclerView.OnScrollListener next = it.next();
                    int iHashCode = eCMallFeed.hashCode();
                    Integer num = eCMallHomepageServiceLIZ.LJIIIIZZ.get(next);
                    if (num == null || iHashCode != num.intValue()) {
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        C589380MxJ c589380MxJ3 = C589380MxJ.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ECMallHomepageService#setupInstance(), recover scrollListener@");
                        sb4.append(next.hashCode());
                        sb4.append(" to homepage@");
                        sb4.append(hashCode());
                        ECMallLogUtil.LIZLLL(c589380MxJ3, StringBuilderCache.release(sb4));
                        Intrinsics.checkNotNull(next);
                        eCMallFeed.LJJJI(next);
                        eCMallHomepageServiceLIZ.LJIIIIZZ.put(next, Integer.valueOf(eCMallFeed.hashCode()));
                    }
                }
                C583260MnR exposeListener = eCMallHomepageServiceLIZ.LJFF;
                Intrinsics.checkNotNullParameter(exposeListener, "exposeListener");
                ((ArrayList) eCMallFeed.LJJLJ).add(exposeListener);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$hostSetupListener$1] */
    /* JADX WARN: Type inference failed for: r0v131, types: [X.0Mlj] */
    /* JADX WARN: Type inference failed for: r0v136, types: [X.0MmK] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Mnh] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Mni] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Mnj] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0Mn4] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$pageStateHelper$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Mwi] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0MmR] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Mm7] */
    /* JADX WARN: Type inference failed for: r0v89, types: [X.0Mn2] */
    /* JADX WARN: Type inference failed for: r0v97, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$onThemeChangeListener$1] */
    public ECMallFragment() {
        ECFMiddleware eCFMiddleware = new ECFMiddleware(this);
        this.c = eCFMiddleware;
        this.d = new C582610MmO(this, eCFMiddleware);
        this.h = new C582480MmB();
        this.j = new Object() { // from class: X.0Mwi
            public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"btm_show_id", "btm_instance_id", "btm", "btm_unit_id", "btm_pre", "btm_pre_unit_id"});
        };
        this.k = "homepage";
        this.l = new C582540MmH();
        this.q = new C584180Mov();
        this.r = new InterfaceC584190Mow() { // from class: X.0MmR
            @Override // X.InterfaceC584190Mow
            public final void invoke(boolean z) {
                ECMallFragment eCMallFragment = this.LIZ;
                if (!eCMallFragment.n && z) {
                    if (eCMallFragment.r4) {
                        eCMallFragment.uW();
                    } else {
                        eCMallFragment.o = true;
                    }
                }
            }
        };
        this.s = new C582680MmV();
        this.f7166t = new InterfaceC582900Mmr() { // from class: X.0Mm7
            @Override // X.InterfaceC582900Mmr
            public final void invoke() {
                this.LIZ.uk(new LinkedHashMap(), true, false, false, false, null);
            }
        };
        this.u = new C588940Mwb();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 268));
        this.w = new HostSetupListener() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$hostSetupListener$1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    ECMallFragment eCMallFragment = this.this$0;
                    eCMallFragment.q.LIZ(eCMallFragment.r);
                }
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.x = string;
        this.y = new JsEventSubscriber() { // from class: X.0Mnh
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string2;
                ECMallFragment eCMallFragment;
                IECNativeHomeHost iECNativeHomeHost;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string2 = params.getString("page_name");
                } else {
                    string2 = null;
                }
                if (Intrinsics.areEqual(string2, "xtab_homepage") && (iECNativeHomeHost = (eCMallFragment = this.a).V0) != null) {
                    iECNativeHomeHost.LLLZI(eCMallFragment.x);
                }
            }
        };
        this.z = new JsEventSubscriber() { // from class: X.0Mni
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string2;
                String string3;
                List<View> listLIZJ;
                Object next;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string2 = params.getString("page_name");
                } else {
                    string2 = null;
                }
                if (Intrinsics.areEqual(string2, "xtab_homepage")) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        string3 = params2.getString("layoutType");
                    } else {
                        string3 = null;
                    }
                    if (Intrinsics.areEqual(string3, "left")) {
                        ECMallFragment eCMallFragment = this.a;
                        eCMallFragment.getClass();
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.annie.card.AnnieCard");
                            FrameLayout frameLayout = eCMallFragment.w4;
                            if (frameLayout != null && (listLIZJ = C589700Mxp.LIZJ(frameLayout)) != null) {
                                Iterator<T> it = listLIZJ.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.isInstance((View) next)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                final View view = (View) next;
                                if (view != null) {
                                    final ECMallFragment eCMallFragment2 = this.a;
                                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Mpj
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws JSONException {
                                            LynxView lynxView;
                                            View viewFindViewByIdSelector;
                                            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) C589700Mxp.LIZJ(view));
                                            if ((objFirstOrNull instanceof LynxView) && (lynxView = (LynxView) objFirstOrNull) != null && (viewFindViewByIdSelector = lynxView.findViewByIdSelector("coin-real-container")) != null) {
                                                ECMallFragment eCMallFragment3 = eCMallFragment2;
                                                JSONObject jSONObject = new JSONObject();
                                                int[] iArr = new int[2];
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByIdSelector, iArr);
                                                jSONObject.put("x", iArr[0]);
                                                jSONObject.put("y", iArr[1]);
                                                jSONObject.put("width", viewFindViewByIdSelector.getMeasuredWidth());
                                                jSONObject.put("height", viewFindViewByIdSelector.getMeasuredHeight());
                                                IECNativeHomeHost iECNativeHomeHost = eCMallFragment3.V0;
                                                if (iECNativeHomeHost != null) {
                                                    iECNativeHomeHost.p3(eCMallFragment3.x, Boolean.FALSE, jSONObject);
                                                }
                                            }
                                        }
                                    }, 1000L);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ecm", "gcoicon4v", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        };
        this.A = new ECJsEventSubscriber() { // from class: X.0Mnj
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                ECMallFragment eCMallFragment;
                Map<String, Object> params;
                long jCurrentTimeMillis;
                Long l;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (this.LIZ.c.LJIJJ()) {
                    C0N6B c0n6bLJ = C585360Mqp.LJ();
                    Fragment fragmentWy = null;
                    if (c0n6bLJ != null) {
                        fragmentWy = c0n6bLJ.Wy();
                    }
                    if ((fragmentWy instanceof ECMallFragment) && (eCMallFragment = (ECMallFragment) fragmentWy) != null && (params = jsEvent.getParams()) != null) {
                        boolean zAreEqual = Intrinsics.areEqual(params.get("force_refresh"), Boolean.TRUE);
                        Object obj = params.get("click_time");
                        if ((obj instanceof Long) && (l = (Long) obj) != null) {
                            jCurrentTimeMillis = l.longValue();
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        ECMallFeed eCMallFeed = eCMallFragment.e;
                        if (eCMallFeed != null) {
                            ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(eCMallFragment, 270);
                            Integer num = eCMallFeed.LJJJJJ;
                            if (num != null && zAreEqual) {
                                aLambdaS845S0100000_14.invoke();
                                eCMallFeed.LJJJJLL.LJIJJ(num.intValue());
                                eCMallFeed.LJJLIIIIJ(num, Long.valueOf(jCurrentTimeMillis), true, "click", null);
                            }
                        }
                    }
                }
            }
        };
        this.B = new ECJsEventSubscriber() { // from class: X.0Mn4
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(final ECJs2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                final ECMallFragment eCMallFragment = this.LIZ;
                eCMallFragment.v2.post(new Runnable() { // from class: X.0Mn5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj;
                        Map<String, Object> params = jsEvent.getParams();
                        if (params == null || (obj = params.get("component_id")) == null) {
                            obj = "";
                        }
                        String string2 = obj.toString();
                        ECMallFeed eCMallFeed = eCMallFragment.e;
                        if (eCMallFeed != null) {
                            eCMallFeed.LJJIJLIJ(string2);
                        }
                    }
                });
            }
        };
        this.E = new AbstractC582470MmA() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$pageStateHelper$1
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(272));

            @Override // X.AbstractC582470MmA
            public final boolean LIZ() {
                IECNativeHomeHost iECNativeHomeHost;
                if (!this.LIZJ.a5) {
                    return false;
                }
                if (((Boolean) this.LIZIZ.getValue()).booleanValue() && ((iECNativeHomeHost = this.LIZJ.V0) == null || !iECNativeHomeHost.w2())) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC582470MmA
            public final boolean LIZIZ() {
                if (this.LIZJ.c.LJIJJ()) {
                    InterfaceC583500Mnp interfaceC583500MnpLJFF = this.LIZJ.c.LJFF();
                    if (interfaceC583500MnpLJFF == null || !interfaceC583500MnpLJFF.LS()) {
                        return false;
                    }
                    return true;
                }
                return LIZ();
            }
        };
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(265));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(266));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(259));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(262));
        this.f7161J = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(258));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(261));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(271));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 258));
        this.T = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC584010Moe>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$preloadTaskManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC584010Moe invoke() {
                return (InterfaceC584010Moe) this.this$0.c.LJII.getValue();
            }
        });
        this.U = new C582390Mm2();
        this.V = new MallCrashListener();
        this.f7164Y = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(273));
        this.Z = new ArrayList();
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 271));
        this.L0 = eCFMiddleware.LJIIIIZZ;
        this.y1 = new ArrayList();
        this.P1 = true;
        this.T1 = new C589520MxX(null, 50001, null, null, null, null, null, null, "popup", null, null, null, null, null, null, null, null, null, null, null, null, -1, false);
        this.V1 = new C582340Mlx(null, null, null, null, null);
        this.b2 = new C582320Mlv(null, null, null);
        this.u2 = eCFMiddleware.LJIIJ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECMallFragment_<init>_oneTimeHandler");
        this.v2 = transmitHandler;
        this.V2 = new ArrayList();
        this.o3 = new LinkedHashMap();
        this.C3 = new CopyOnWriteArrayList<>();
        this.V3 = -1L;
        this.q4 = System.currentTimeMillis();
        this.r4 = true;
        this.s4 = LazyKt__LazyJVMKt.lazy((ECMallFragment$grayUtil$2) new Function0<MallGrayUtil>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$grayUtil$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MallGrayUtil invoke() {
                return new MallGrayUtil();
            }
        });
        this.t4 = new C588600Mw3();
        this.v4 = new HashMap<>();
        this.y4 = new C591040Mzz();
        this.z4 = eCFMiddleware.LJIIIZ;
        this.A4 = new C582400Mm3();
        this.H4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(260));
        this.I4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(274));
        this.K4 = -1L;
        this.L4 = -1L;
        this.M4 = -1L;
        this.N4 = new ECJsEventSubscriber() { // from class: X.0Mn2
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Object obj;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Map<String, Object> params = jsEvent.getParams();
                if (params == null || (obj = params.get("neednot_refresh")) == null) {
                    obj = Boolean.FALSE;
                }
                boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
                Map<String, Object> params2 = jsEvent.getParams();
                if (params2 != null) {
                    ECMallFragment eCMallFragment = this.LIZ;
                    for (Map.Entry<String, Object> entry : params2.entrySet()) {
                        Object value = entry.getValue();
                        if (value != null && (string2 = value.toString()) != null) {
                            eCMallFragment.v4.put(entry.getKey(), string2);
                        }
                    }
                }
                if (!zAreEqual) {
                    this.LIZ.uk(new LinkedHashMap(), true, false, false, false, null);
                }
            }
        };
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 274));
        this.T4 = C591760N2t.LIZIZ.needCheckLoginState();
        this.U4 = new C582730Mma(this);
        this.V4 = LazyKt__LazyJVMKt.lazy(new Function0<MallInitTaskManager>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$mallInitTaskManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MallInitTaskManager invoke() {
                C584550MpW c584550MpW = MallInitTaskManager.f;
                String tag = this.this$0.c.LJIIJ();
                c584550MpW.getClass();
                Intrinsics.checkNotNullParameter(tag, "tag");
                Map<String, MallInitTaskManager> map = MallInitTaskManager.g;
                MallInitTaskManager mallInitTaskManager = (MallInitTaskManager) ((LinkedHashMap) map).get(tag);
                if (mallInitTaskManager == null) {
                    MallInitTaskManager mallInitTaskManager2 = new MallInitTaskManager();
                    map.put(tag, mallInitTaskManager2);
                    return mallInitTaskManager2;
                }
                return mallInitTaskManager;
            }
        });
        this.W4 = -1L;
        this.Y4 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$onThemeChangeListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                SaasBackground saasBackground;
                bool.booleanValue();
                C584450MpM c584450MpM = this.this$0.G3;
                if ((c584450MpM instanceof SaasBackground) && (saasBackground = (SaasBackground) c584450MpM) != null) {
                    saasBackground.LJIIJ();
                }
                ECMallFragment eCMallFragment = this.this$0;
                C595200NFz c595200NFz = eCMallFragment.X4;
                if (c595200NFz != null) {
                    ECFMiddleware eCFMiddleware2 = eCMallFragment.c;
                    boolean z = false;
                    if (eCFMiddleware2 != null && eCFMiddleware2.LJIJ()) {
                        z = true;
                    }
                    c595200NFz.setNightMode(z);
                }
                return Unit.INSTANCE;
            }
        };
        this.Z4 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 257));
        this.a5 = true;
        this.d5 = true;
        this.e5 = new C582530MmG();
        this.f5 = new C588700MwD();
        this.j5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(264));
        this.k5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(270));
        this.l5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(269));
        this.m5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(268));
        this.n5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(263));
        this.r5 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 267));
        this.x5 = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(85));
        this.y5 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 269));
        this.A5 = new InterfaceC587780Muj() { // from class: X.0Mlj
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) throws JSONException {
                Function0<Unit> second;
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NFS c0nfs = C0NFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init data in na mall page failed, from: ");
                sb.append(str);
                sb.append(", version: ");
                sb.append(l);
                ECMallLogUtil.LIZIZ(c0nfs, StringBuilderCache.release(sb));
                this.LIZ.getClass();
                DataEngineWrapper dataEngineWrapper = this.LIZ.b1;
                if (dataEngineWrapper != null) {
                    dataEngineWrapper.onBundleStart(System.currentTimeMillis());
                }
                ECMallFragment eCMallFragment = this.LIZ;
                if (eCMallFragment.z5 != null) {
                    DataEngineWrapper dataEngineWrapper2 = eCMallFragment.b1;
                    if (dataEngineWrapper2 != null) {
                        dataEngineWrapper2.onBundleError(System.currentTimeMillis(), 100);
                    }
                    Pair<? extends Function0<Unit>, ? extends Function0<Unit>> pair = eCMallFragment.z5;
                    if (pair != null && (second = pair.getSecond()) != null) {
                        second.invoke();
                    }
                    eCMallFragment.z5 = null;
                    eCMallFragment.yW(2, null);
                    ECMallLogUtil.LIZIZ(c0nfs, "check gecko version failed");
                }
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NFS c0nfs = C0NFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init data in na mall page success, from: ");
                sb.append(str);
                sb.append(", version: ");
                sb.append(l);
                ECMallLogUtil.LIZIZ(c0nfs, StringBuilderCache.release(sb));
                this.LIZ.getClass();
                DataEngineWrapper dataEngineWrapper = this.LIZ.b1;
                if (dataEngineWrapper != null) {
                    dataEngineWrapper.onBundleStart(System.currentTimeMillis());
                }
                this.LIZ.SV(l, str);
            }
        };
        this.B5 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(267));
        this.C5 = new Runnable() { // from class: X.0MmK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.m4 = true;
                this.a.FW();
            }
        };
        this.E5 = true;
    }

    public final void AW() {
        long j;
        String str;
        DataEngineWrapper dataEngineWrapper;
        DataEngineWrapper dataEngineWrapper2;
        DataEngineWrapper dataEngineWrapper3;
        Map<String, Object> queryMap;
        long jLongValue;
        String string;
        Long longOrNull;
        String string2;
        Long longOrNull2;
        String string3;
        Long longOrNull3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        long jLongValue2 = -1;
        if (iECNativeHomeHost != null && (queryMap = iECNativeHomeHost.getQueryMap()) != null && Intrinsics.areEqual(queryMap.get("is_mall_multi_tab"), ProfileManager.VERSION)) {
            Object obj = queryMap.get("multi_tab_open_time");
            if (obj != null && (string3 = obj.toString()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(string3)) != null) {
                jCurrentTimeMillis = longOrNull3.longValue();
            }
            Object obj2 = queryMap.get("t_tab_click_time");
            if (obj2 != null && (string2 = obj2.toString()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string2)) != null) {
                jLongValue = longOrNull2.longValue();
            } else {
                jLongValue = -1;
            }
            Object obj3 = queryMap.get("t_mall_frame_time");
            if (obj3 != null && (string = obj3.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
                jLongValue2 = longOrNull.longValue();
            }
            j = jLongValue2;
            jLongValue2 = jLongValue;
        } else {
            j = -1;
        }
        if (jCurrentTimeMillis > 0 && (dataEngineWrapper3 = this.b1) != null) {
            dataEngineWrapper3.onOpenTime(jCurrentTimeMillis);
        }
        if (jLongValue2 > 0 && (dataEngineWrapper2 = this.b1) != null && dataEngineWrapper2.LIZJ.LJJIJLIJ() == null) {
            dataEngineWrapper2.LIZJ = C583450Mnk.LIZ(dataEngineWrapper2.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(jLongValue2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -5, 1073741823);
        }
        if (j > 0 && (dataEngineWrapper = this.b1) != null && dataEngineWrapper.LIZJ.LJIILL() == null) {
            dataEngineWrapper.LIZJ = C583450Mnk.LIZ(dataEngineWrapper.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -9, 1073741823);
        }
        IECNativeHomeHost iECNativeHomeHost2 = this.V0;
        if (iECNativeHomeHost2 != null) {
            iECNativeHomeHost2.Vs();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("eventName", "page_view");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap2.put("enter_type", LiveAudienceAvatarConfig.DEFAULT);
        if (isDarkMode()) {
            str = "dark";
        } else {
            str = "light";
        }
        linkedHashMap2.put("theme_style", str);
        linkedHashMap2.put("page_version", 1);
        linkedHashMap.put("params", linkedHashMap2);
        linkedHashMap.put("btm", "c0.d0");
        wW(linkedHashMap);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentActivity activity;
        Object second;
        IHybridHostABService hostAB;
        IHybridHostService iHybridHostServiceObtainECHostService;
        IHybridECSdkService hybridECSdkService;
        HomepageChunkedCallback homepageChunkedCallback;
        C583970Moa c583970Moa;
        ECHybridDataEngine eCHybridDataEngine;
        String dataEngineTag;
        super.onDestroy();
        Lazy lazy = ECMallFeedDataReuseHelper.LIZ;
        ECMallFeedDataReuseHelper.LIZIZ(this.c.LJIIJ(), IV());
        CoroutineScopeKt.cancel$default((CoroutineScope) this.x5.getValue(), null, 1, null);
        MallShelterHelp mallShelterHelp = (MallShelterHelp) this.v.getValue();
        if (mallShelterHelp != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.on_popup_show", (ECJsEventSubscriber) mallShelterHelp.LJIIIIZZ.getValue());
            ECEventCenter.unregisterJsEventSubscriber("ec.on_popup_dismiss", (ECJsEventSubscriber) mallShelterHelp.LJIIIZ.getValue());
            if (MallSettings.LIZ()) {
                mallShelterHelp.LIZ.LIZ.getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(mallShelterHelp.LJIIJ);
            }
        }
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            eCMallFeed.LJJL(this.l.LIZJ);
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFragment#onDestroy()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        Lazy<String> lazy3 = ECMallHomepageService.LJIIIZ;
        ECMallFeed eCMallFeed2 = this.e;
        ECMallHomepageService eCMallHomepageServiceLIZ = C583200MnL.LIZ(null);
        if (eCMallHomepageServiceLIZ != null) {
            if (eCMallFeed2 != null) {
                C583260MnR exposeListener = eCMallHomepageServiceLIZ.LJFF;
                Intrinsics.checkNotNullParameter(exposeListener, "exposeListener");
                ((ArrayList) eCMallFeed2.LJJLJ).remove(exposeListener);
                Iterator<RecyclerView.OnScrollListener> it = eCMallHomepageServiceLIZ.LJII.iterator();
                while (it.hasNext()) {
                    RecyclerView.OnScrollListener next = it.next();
                    Intrinsics.checkNotNull(next);
                    eCMallFeed2.LJJL(next);
                }
            }
            if (!Intrinsics.areEqual(this, eCMallHomepageServiceLIZ.LIZ)) {
                Lazy lazy4 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECMallHomepageService#releaseInstance(), instance is not matched, instance = homepage@");
                sb2.append(hashCode());
                ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb2));
            } else {
                Lazy lazy5 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ECMallHomepageService#releaseInstance(), release with homepage@");
                sb3.append(hashCode());
                ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb3));
                eCMallHomepageServiceLIZ.LIZ = null;
            }
        }
        YV(false);
        QmiHandler.removeCallbacksAndMessages2(this.u2, null);
        QmiHandler.removeCallbacksAndMessages2(this.v2, null);
        C584450MpM c584450MpM = this.G3;
        if (c584450MpM != null) {
            c584450MpM.LJIIIZ();
        }
        JV().LJFF();
        FragmentActivity activity2 = getActivity();
        if ((activity2 != null && activity2.isFinishing()) || ((activity = getActivity()) != null && activity.isDestroyed())) {
            ECHybridDataEngine eCHybridDataEngine2 = this.g1;
            if (eCHybridDataEngine2 != null) {
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIJJI() && eCHybridDataEngine2.LJIILJJIL.contains(this)) {
                    eCHybridDataEngine2.LJIILJJIL.remove(this);
                    int iDecrementAndGet = eCHybridDataEngine2.LJIILL.decrementAndGet();
                    Lazy lazy6 = ECMallLogUtil.LIZ;
                    C0NF3 c0nf32 = C0NF3.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("DataEngine#unbind(), target = ");
                    sb4.append(hashCode());
                    sb4.append(", times = ");
                    sb4.append(iDecrementAndGet);
                    sb4.append('}');
                    ECMallLogUtil.LIZLLL(c0nf32, StringBuilderCache.release(sb4));
                }
            }
            DataEngineMap dataEngineMap = DataEngineMap.LIZ;
            IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
            if (iECNativeHomeArgumentMV == null || (dataEngineTag = iECNativeHomeArgumentMV.getDataEngineTag()) == null) {
                dataEngineTag = "default";
            }
            dataEngineMap.getClass();
            DataEngineMap.LIZIZ(dataEngineTag);
        }
        if (MallSettings.LIZ()) {
            C585820MrZ c585820MrZ = this.f7165m;
            if (c585820MrZ != null && (eCHybridDataEngine = this.g1) != null && Intrinsics.areEqual(c585820MrZ, eCHybridDataEngine.LIZJ)) {
                eCHybridDataEngine.LIZJ = null;
                eCHybridDataEngine.LJI.LJFF(null);
            }
            if (((Boolean) MallSettings.LIZIZ.getValue()).booleanValue() && (homepageChunkedCallback = this.F4) != null && (c583970Moa = this.G4) != null) {
                synchronized (c583970Moa.LIZIZ) {
                    c583970Moa.LIZJ.remove(homepageChunkedCallback);
                }
            }
        }
        ECEventCenter.LIZ(new ALambdaS898S0100000_14(this, 248));
        ECBridgeMethodFinder.Companion companion = ECBridgeMethodFinder.Companion;
        String strOV = OV();
        companion.getClass();
        ECBridgeMethodFinder.Companion.LIZ(strOV);
        this.y4.getClass();
        C591040Mzz.LIZ.clear();
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && hostAB.LJIILJJIL() && (iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService()) != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            hybridECSdkService.LIZ();
        }
        this.L0.LIZ();
        ECEventCenter.unregisterJsEventSubscriber("mallRefreshHomepageEvent", this.N4);
        AbstractC583000Mn1 abstractC583000Mn1 = (AbstractC583000Mn1) this.y5.getValue();
        if (abstractC583000Mn1 != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.mall.marketingResource", abstractC583000Mn1);
        }
        ECEventCenter.unregisterJsEventSubscriber("ec.event.mallClickToolItem", (C583020Mn3) this.O4.getValue());
        ECEventCenter.unregisterJsEventSubscriber("ecom.mall.tool_show", this.B);
        ECEventCenter.unregisterJsEventSubscriber("mallTabSelectedEvent", this.A);
        EventCenter.unregisterJsEventSubscriber("ecom.mall.coin_pendant_show", this.z);
        EventCenter.unregisterJsEventSubscriber("ecom.mall.coin_pendant_dismissed", this.y);
        Lazy lazy7 = ECImageCustomDiskCacheHelper.LIZ;
        ECImageCustomDiskCacheHelper.LIZJ(hashCode(), null, null);
        IHybridHostUserService iHybridHostUserService = C591760N2t.LIZIZ.getIHybridHostUserService();
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = this.R4;
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        iHybridHostUserService.LIZ(second);
        C592080N3z.LIZJ(OV());
        AnchorPendantManager anchorPendantManager = this.u4;
        if (anchorPendantManager != null) {
            anchorPendantManager.LJIIIZ();
        }
        InterfaceC582490MmC interfaceC582490MmCNV = NV();
        if (interfaceC582490MmCNV != null) {
            interfaceC582490MmCNV.release();
        }
        this.z4.LIZ.clear();
        ((ArrayList) this.E.LIZ).clear();
        this.e5.LIZ.clear();
        this.A4.a.clear();
        if (C582210Mlk.LIZLLL() && C582210Mlk.LIZJ().contains(this.c.LJIIJ())) {
            PitayaCep pitayaCep = this.q.LIZ;
            if (pitayaCep != null) {
                pitayaCep.unregisterCallback(C582210Mlk.LIZ(), C582210Mlk.LIZIZ());
            }
            HostSetupWatcher.INSTANCE.unregisterHostSetupListener(this.w);
        }
        this.d.onDestroy();
        ECFMiddleware eCFMiddleware = this.c;
        eCFMiddleware.LJIL = null;
        eCFMiddleware.LJJI = null;
        this.u.onDestroy();
        if (((Number) this.n5.getValue()).intValue() == 0) {
            C582540MmH c582540MmH = this.l;
            ECMallFragment$releaseGetPositionEvent$1 callBack = (ECMallFragment$releaseGetPositionEvent$1) new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$releaseGetPositionEvent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                    Map<String, ? extends Object> it2 = map;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return new LinkedHashMap();
                }
            };
            c582540MmH.getClass();
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                iMarketingServiceV2LJIIIZ.LJII(callBack);
            }
        }
        C582680MmV c582680MmV = this.s;
        c582680MmV.getClass();
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(c582680MmV.LIZIZ);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void parentControlVisible(boolean z) {
        this.G2 = z;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void EC(boolean z) throws JSONException {
        lW(z, false, false);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.u1 = listener;
    }

    @Override // X.InterfaceC586110Ms2
    public final void LLJJIJIL(Object obj) {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.LLJJIJIL(obj);
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final void O2(Object obj) {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.O2(obj);
        }
    }

    @Override // X.InterfaceC593620N9x
    public final void Wa(InterfaceC582750Mmc prefetchAbility) {
        Intrinsics.checkNotNullParameter(prefetchAbility, "prefetchAbility");
        this.g = prefetchAbility;
    }

    @Override // X.InterfaceC586110Ms2
    public final void pu(int i) {
        boolean z = this.G3 instanceof C584440MpL;
    }

    public static ECLynxLoadType KV(ECMallFragment eCMallFragment) {
        eCMallFragment.getClass();
        return C588370Mvg.LIZ(C588370Mvg.LIZ, eCMallFragment.OV(), -1, 4);
    }

    @Override // X.InterfaceC593620N9x
    public final void A7(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.c.LJIJJ = container;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void HB(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard != null) {
            eCLynxCard.updateGlobalPropsByIncrement(data);
        }
    }

    @Override // X.InterfaceC593620N9x
    public final void RS(IECNativeHomeHost ecNativeHomeHost) {
        Intrinsics.checkNotNullParameter(ecNativeHomeHost, "ecNativeHomeHost");
        this.c.LIZJ = ecNativeHomeHost;
        this.V0 = ecNativeHomeHost;
    }

    @Override // X.InterfaceC593620N9x
    public final void bq(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.c.LJJ = container;
    }

    @Override // X.InterfaceC593620N9x
    public final void eM(C588060MvB pageCardManager) {
        Intrinsics.checkNotNullParameter(pageCardManager, "pageCardManager");
        ECFMiddleware eCFMiddleware = this.c;
        eCFMiddleware.getClass();
        eCFMiddleware.LJJIJIIJI = pageCardManager;
        eCFMiddleware.LJJIJIIJIL = true;
    }

    @Override // X.InterfaceC586110Ms2
    public final void lF(InterfaceC582780Mmf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.Z).add(listener);
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> p0(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.p0(apiKey);
        }
        return null;
    }

    @Override // X.InterfaceC593620N9x
    public final void pM(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.c.LJIJJLI = container;
    }

    public final void BW(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            this.u2.post(new Runnable() { // from class: X.0MmU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void LJJIIJZLJL(boolean z) {
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            if (eCMallFeed.LJIILL == null) {
                eCMallFeed.LJIILL = new C582420Mm5(this);
            }
            if (z) {
                eCMallFeed.LJJJJLL();
            } else {
                eCMallFeed.LJJJJLI(false);
            }
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final boolean Rj(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return ((InterfaceC582930Mmu) this.f7164Y.getValue()).LIZ(schema);
    }

    @Override // X.InterfaceC586110Ms2
    public final AnchorPendantManager Sz(boolean z) {
        AnchorPendantManager anchorPendantManagerC3;
        if (z) {
            InterfaceC582710MmY interfaceC582710MmYLIZIZ = this.c.LIZIZ();
            if (interfaceC582710MmYLIZIZ != null) {
                anchorPendantManagerC3 = interfaceC582710MmYLIZIZ.c3();
            } else {
                anchorPendantManagerC3 = null;
            }
            if (!(anchorPendantManagerC3 instanceof AnchorPendantManager)) {
                return null;
            }
            return anchorPendantManagerC3;
        }
        return this.u4;
    }

    @Override // X.InterfaceC586110Ms2
    public final void cn(Boolean bool) {
        C587040MtX c587040MtX;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ECMallFeed eCMallFeed = this.e;
            if (eCMallFeed != null && (c587040MtX = eCMallFeed.LLIIL) != null) {
                c587040MtX.LJIIIZ = zBooleanValue;
            }
        }
        uk(new LinkedHashMap(), true, false, false, true, null);
    }

    public final List<Object> gW(String str) {
        Lazy lazy = MallBehaviorUtil.LIZ;
        return MallBehaviorUtil.LIZ(new C588900MwX(this.c.LJIIJ(), str));
    }

    @Override // X.C0N2K
    public final void kT(C0N2N task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Xb()) {
            C588700MwD c588700MwD = this.f5;
            ArrayList arrayList = new ArrayList();
            arrayList.add(task);
            c588700MwD.getClass();
            C588700MwD.LIZ(arrayList);
        }
    }

    @Override // X.C0N2K
    public final void mR(List<? extends C0N2I> removeTasks) {
        Intrinsics.checkNotNullParameter(removeTasks, "removeTasks");
        if (Xb() && (!removeTasks.isEmpty())) {
            this.f5.getClass();
            C588700MwD.LIZ(removeTasks);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void C3(Map<String, ? extends Object> data) {
        ECHybridListAdapter adapter;
        ECLynxCard lynxCard;
        Intrinsics.checkNotNullParameter(data, "data");
        this.d.C3(data);
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard != null) {
            eCLynxCard.updateGlobalPropsByIncrement(data);
        }
        ECHybridListEngine eCHybridListEngine = this.P0;
        if (eCHybridListEngine != null && (adapter = eCHybridListEngine.getAdapter()) != null) {
            Iterator<BaseViewHolder> it = adapter.g.iterator();
            while (it.hasNext()) {
                BaseViewHolder next = it.next();
                if ((next instanceof ECLynxCardHolder) && (lynxCard = ((ECLynxCardHolder) next).getLynxCard()) != null) {
                    lynxCard.updateGlobalPropsByIncrement(data);
                }
            }
        }
    }

    public final void EW(Integer num) {
        IECNativeHomeHost iECNativeHomeHost;
        if (num != null && (iECNativeHomeHost = this.V0) != null) {
            iECNativeHomeHost.j3(num.intValue());
        }
        IECNativeHomeHost iECNativeHomeHost2 = this.V0;
        if (iECNativeHomeHost2 != null) {
            iECNativeHomeHost2.showLoading();
        }
        Iterator<InterfaceC582780Mmf> it = this.Z.iterator();
        while (it.hasNext()) {
            it.next().LJFF(true);
        }
    }

    @Override // X.InterfaceC593620N9x
    public final void iN(float f) {
        int panelTopOffset;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kg9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1 - f);
        }
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null) {
            panelTopOffset = iECNativeHomeArgumentMV.getPanelTopOffset();
        } else {
            panelTopOffset = 0;
        }
        Hx((int) ((statusBarHeight - panelTopOffset) * f), true);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        int dp = eCDensityUtil.getDp(Integer.valueOf(newConfig.screenWidthDp));
        int dp2 = eCDensityUtil.getDp(Integer.valueOf(newConfig.screenHeightDp));
        this.d.LJIIJ(newConfig, dp, dp2);
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard != null) {
            eCLynxCard.LIZIZ(dp, dp2);
        }
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            eCMallFeed.LJJIJ(dp);
        }
        this.z4.LIZJ(dp, dp2);
    }

    @Override // X.InterfaceC586110Ms2
    public final PageFinder rV(ECHybridRecyclerView listView) {
        PageFinder pageFinderWJ;
        Intrinsics.checkNotNullParameter(listView, "listView");
        if (((Boolean) this.K.getValue()).booleanValue() && this.c.LJIJJ()) {
            InterfaceC583500Mnp interfaceC583500MnpLJFF = this.c.LJFF();
            if (interfaceC583500MnpLJFF != null) {
                pageFinderWJ = interfaceC583500MnpLJFF.wJ();
            } else {
                pageFinderWJ = null;
            }
            if (!(pageFinderWJ instanceof PageFinder)) {
                PageFinder pageFinderVia = PageFinder.via((View) listView);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                return pageFinderVia;
            }
            return pageFinderWJ;
        }
        PageFinder pageFinderVia2 = PageFinder.via((View) listView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        return pageFinderVia2;
    }

    public final void wW(Map<String, ? extends Object> params) {
        ECMallFeed.ReportAbility reportAbility;
        Intrinsics.checkNotNullParameter(params, "params");
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null && (reportAbility = eCMallFeed.LJJLIIIJILLIZJL) != null) {
            reportAbility.LIZ(params, null, null, false);
        } else {
            this.C3.add(params);
            EnsureManager.ensureNotReachHere("ECMallFragment, invoke report method before ECMallFeed created");
        }
        GV();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void z3(C583870MoQ skinConfigModel) {
        Intrinsics.checkNotNullParameter(skinConfigModel, "skinConfigModel");
        this.c.LJJII.LIZJ = skinConfigModel.LIZIZ;
        if (isAdded() && !isDetached()) {
            TV(true);
            UV();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void z6(Map<String, Object> mutableMap) {
        Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
        Object string = mutableMap.get("schema");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strOV = OV();
        if (string instanceof Uri) {
            string = ((Uri) string).toString();
        } else if (!(string instanceof String)) {
            string = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "mall.closePopupPage", strOV, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", string)), false, false));
        this.A4.LJJLIL();
    }

    public final void CW(Boolean bool) {
        int i;
        Pair[] pairArr = new Pair[3];
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            i = eCMallFeed.LJJJI;
        } else {
            i = 0;
        }
        pairArr[0] = new Pair("pageNum", Integer.valueOf(i));
        pairArr[1] = new Pair("maxPageNum", Integer.valueOf(((Number) this.k5.getValue()).intValue()));
        pairArr[2] = new Pair("isLoggedIn", Integer.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0));
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard != null) {
            eCLynxCard.sendEventByMap("GlobalLoginPanelVisibility", mapMapOf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void GW(boolean z) {
        Integer numLIZ;
        IHybridHostABService hostAB;
        Object value;
        if (C582210Mlk.LIZ == null) {
            C582330Mlw c582330Mlw = new C582330Mlw(0, "", "", null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_pitaya_refresh_config", c582330Mlw)) != 0) {
                c582330Mlw = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_search_pitaya_refresh_config");
            sb.append(", Value: ");
            sb.append(c582330Mlw);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            C582210Mlk.LIZ = c582330Mlw;
        }
        C582330Mlw c582330Mlw2 = C582210Mlk.LIZ;
        if (c582330Mlw2 != null && (numLIZ = c582330Mlw2.LIZ()) != null && numLIZ.intValue() == 1 && z) {
            this.n = false;
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void Y3(final boolean z) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF5 c0nf5 = C0NF5.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app state has change: isEnter ");
        sb.append(z);
        ECMallLogUtil.LIZLLL(c0nf5, StringBuilderCache.release(sb));
        this.d.Y3(z);
        if (!z) {
            Set<String> set = C582620MmP.LIZ;
            String key = this.c.LJIIJ();
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$appStateSwitch$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    ECHybridDataEngine eCHybridDataEngine;
                    DataEngineWrapper dataEngineWrapper = this.this$0.b1;
                    if (dataEngineWrapper != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
                        eCHybridDataEngine.LJIJ();
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(key, "key");
            Set<String> set2 = C582620MmP.LIZ;
            if (!set2.contains(key)) {
                set2.add(key);
                function0.invoke();
            }
        }
        this.u2.post(new Runnable() { // from class: X.0MmS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.XV(z);
            }
        });
        this.z4.LIZIZ(z);
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            eCMallFeed.LJJIIZ(!z);
        }
        if (!z) {
            Lazy lazy2 = ECMallFeedDataReuseHelper.LIZ;
            ECMallFeedDataReuseHelper.LIZIZ(this.c.LJIIJ(), IV());
        }
    }

    public final void YV(boolean z) {
        String str;
        if (z) {
            IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
            if (iECNativeHomeArgumentMV != null && iECNativeHomeArgumentMV.isTopTabPage()) {
                str = "top";
            } else {
                str = "bottom";
            }
            C582970Mmy c582970Mmy = C582970Mmy.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage_");
            sb.append(str);
            String value = StringBuilderCache.release(sb);
            c582970Mmy.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_mall_scene", value)));
            return;
        }
        C582970Mmy.LIZ.getClass();
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_mall_scene", null)));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void bottomTabChange(boolean z) throws JSONException {
        ECHybrid eCHybrid;
        IHybridHostService iHybridHostServiceObtainECHostService;
        IHybridHostABService hostAB;
        IHybridHostService iHybridHostServiceObtainECHostService2;
        IHybridECSdkService hybridECSdkService;
        this.a5 = z;
        if (z) {
            mW();
        } else {
            nW();
        }
        this.d.bottomTabChange(z);
        Lazy lazy = ECMallLogUtil.LIZ;
        C587610MuS c587610MuS = C587610MuS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom tab change: ");
        sb.append(z);
        ECMallLogUtil.LIZLLL(c587610MuS, StringBuilderCache.release(sb));
        YV(z);
        lW(z, false, true);
        if (!z) {
            DataEngineWrapper dataEngineWrapper = this.b1;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.onLeave(2, System.currentTimeMillis());
            }
            yW(0, null);
        }
        XV(z);
        GW(z);
        if (!z && (iHybridHostServiceObtainECHostService = (eCHybrid = ECHybrid.INSTANCE).obtainECHostService()) != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LJIIZILJ() && (iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService()) != null && (hybridECSdkService = iHybridHostServiceObtainECHostService2.getHybridECSdkService()) != null) {
            hybridECSdkService.LIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void qD(C583840MoN screenModel) {
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        Integer num = screenModel.LIZ;
        if (num != null && num.intValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strOV = OV();
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mallContainerRealWidth", num));
            Float f = screenModel.LIZIZ;
            if (f != null) {
                mapMutableMapOf.put("mallContainerMarginLeft", Float.valueOf(f.floatValue()));
            }
            Float f2 = screenModel.LIZJ;
            if (f2 != null) {
                mapMutableMapOf.put("mallContainerMarginRight", Float.valueOf(f2.floatValue()));
            }
            ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.updateGlobalProps", strOV, mapMutableMapOf, false, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void WV(List list) {
        ArrayList<ECHybridListItemDTO> items;
        String itemData;
        IHybridHostABService hostAB;
        Object value;
        if (list != null && !list.isEmpty()) {
            HybridAppInfoService.INSTANCE.getClass();
            if (HybridAppInfoService.LJIIJJI()) {
                Integer num = 0;
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_coin_exit_opt", num)) != 0) {
                    num = value;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NBR c0nbr = C0NBR.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key : ");
                sb.append("mall_coin_exit_opt");
                sb.append(", Value: ");
                sb.append(num);
                ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
                if (num.intValue() == 1 && (items = ((ECHybridListSectionDTO) list.get(0)).getItems()) != null && items.size() > 0 && (itemData = items.get(0).getItemData()) != null) {
                    final JSONObject jSONObject = new JSONObject(itemData);
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Moi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strOptString;
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ab_value");
                            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("coin_entrance_status", "")) != null && strOptString.length() != 0) {
                                ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
                                ECHybridExtensionsKt.LJ(strOptString);
                                iLegouMallServiceLIZ.LJIIIIZZ();
                            }
                        }
                    });
                }
            }
        }
    }

    public final void XV(boolean z) throws JSONException {
        boolean zAreEqual;
        Long leaveTimeout;
        long jLongValue;
        Long leaveTimeout2;
        ECMallGulRefresh eCMallGulRefreshLJIIL;
        ECMallFeed eCMallFeed;
        ECMallGulRefresh eCMallGulRefreshLJIIL2;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null) {
            zAreEqual = Intrinsics.areEqual(iECNativeHomeArgumentMV.getNeedLeaveRefresh(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Long l = null;
        if (!zAreEqual && ((eCMallFeed = this.e) == null || (eCMallGulRefreshLJIIL2 = eCMallFeed.LJIIL()) == null || eCMallGulRefreshLJIIL2.LIZIZ == null)) {
            return;
        }
        if (!z) {
            this.q4 = System.currentTimeMillis();
            return;
        }
        if (!this.r4) {
            return;
        }
        long j = this.q4;
        IECNativeHomeArgument iECNativeHomeArgumentMV2 = MV();
        if (iECNativeHomeArgumentMV2 != null) {
            leaveTimeout = iECNativeHomeArgumentMV2.getLeaveTimeout();
        } else {
            leaveTimeout = null;
        }
        boolean zLJI = C589700Mxp.LJI(j, leaveTimeout);
        ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
        this.c.LJIIJ();
        iLegouMallServiceLIZ.LJ();
        long j2 = this.q4;
        ECMallFeed eCMallFeed2 = this.e;
        if (eCMallFeed2 != null && (eCMallGulRefreshLJIIL = eCMallFeed2.LJIIL()) != null) {
            l = eCMallGulRefreshLJIIL.LIZIZ;
        }
        boolean zLJI2 = C589700Mxp.LJI(j2, l);
        IECNativeHomeArgument iECNativeHomeArgumentMV3 = MV();
        if (iECNativeHomeArgumentMV3 != null && Intrinsics.areEqual(iECNativeHomeArgumentMV3.getNeedLeaveRefresh(), Boolean.TRUE) && zLJI) {
            IECNativeHomeArgument iECNativeHomeArgumentMV4 = MV();
            if (iECNativeHomeArgumentMV4 != null && (leaveTimeout2 = iECNativeHomeArgumentMV4.getLeaveTimeout()) != null) {
                jLongValue = leaveTimeout2.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            wW(MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "iesec_mall_timeout_refresh_event"), TuplesKt.to("params", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("timeout", Long.valueOf(jLongValue)))), TuplesKt.to("btm", "c0.d0")));
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "handleAutoRefresh");
            IECNativeHomeHost iECNativeHomeHost = this.V0;
            if (iECNativeHomeHost != null) {
                iECNativeHomeHost.mn();
            }
        } else if (zLJI2) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "handleGYLTimeOutAutoRefresh");
            ECMallFeed eCMallFeed3 = this.e;
            if (eCMallFeed3 != null) {
                eCMallFeed3.LJFF();
            }
        }
        this.q4 = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void topTabChange(boolean z) throws JSONException {
        ECHybrid eCHybrid;
        IHybridHostService iHybridHostServiceObtainECHostService;
        IHybridHostABService hostAB;
        IHybridHostService iHybridHostServiceObtainECHostService2;
        IHybridECSdkService hybridECSdkService;
        Map<String, Object> queryMap;
        LinkedHashMap linkedHashMap;
        this.a5 = z;
        Lazy lazy = ECMallLogUtil.LIZ;
        C587610MuS c587610MuS = C587610MuS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("top tab change: ");
        sb.append(z);
        ECMallLogUtil.LIZLLL(c587610MuS, StringBuilderCache.release(sb));
        if (z) {
            ECMFTopBarComponent eCMFTopBarComponent = this.d.d;
            if (eCMFTopBarComponent != null && eCMFTopBarComponent.r) {
                eCMFTopBarComponent.LJIILLIIL().LIZ = true;
            }
            mW();
        } else {
            ECMFTopBarComponent eCMFTopBarComponent2 = this.d.d;
            if (eCMFTopBarComponent2 != null && eCMFTopBarComponent2.r) {
                eCMFTopBarComponent2.LJIILLIIL().LIZIZ();
                eCMFTopBarComponent2.LJIILLIIL().LIZ = false;
            }
            nW();
        }
        this.d.topTabChange(z);
        if (z) {
            C591820N2z c591820N2z = C591820N2z.LIZ;
            IECNativeHomeHost iECNativeHomeHost = this.V0;
            if (iECNativeHomeHost != null) {
                queryMap = iECNativeHomeHost.getQueryMap();
            } else {
                queryMap = null;
            }
            c591820N2z.getClass();
            if (queryMap != null) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(queryMap);
            } else {
                linkedHashMap = null;
            }
            C591820N2z.LIZIZ = linkedHashMap;
        }
        YV(z);
        lW(z, true, false);
        if (!z) {
            DataEngineWrapper dataEngineWrapper = this.b1;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.onLeave(1, System.currentTimeMillis());
            }
            yW(0, null);
        }
        XV(z);
        GW(z);
        if (!z && (iHybridHostServiceObtainECHostService = (eCHybrid = ECHybrid.INSTANCE).obtainECHostService()) != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LJIIZILJ() && (iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService()) != null && (hybridECSdkService = iHybridHostServiceObtainECHostService2.getHybridECSdkService()) != null) {
            hybridECSdkService.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0Mlt] */
    public static void RV(final ECMallFragment eCMallFragment) throws NativeMallApiException {
        List<String> listLIZJ;
        C0N3X c0n3xLJIIJ;
        IHybridHostABService hostAB;
        Object value;
        eCMallFragment.getClass();
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_waiting_handle_cache_data_timeout", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_waiting_handle_cache_data_timeout");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        final int iIntValue = num.intValue();
        if (iIntValue <= 0) {
            C0NFR c0nfr = C0NFR.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invoke handleCacheData directly because disabled, timestamp = ");
            sb2.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb2));
            eCMallFragment.PV(false);
            return;
        }
        String strLJIIJ = eCMallFragment.c.LJIIJ();
        C593400N9b c593400N9b = C593400N9b.LIZ;
        String strLJIIJ2 = eCMallFragment.c.LJIIJ();
        c593400N9b.getClass();
        InterfaceC584010Moe interfaceC584010MoeLIZ = C593400N9b.LIZ(strLJIIJ2);
        if (interfaceC584010MoeLIZ == 0) {
            C0NFR c0nfr2 = C0NFR.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invoke handleCacheData directly because preloadTaskManager is null, timestamp = ");
            sb3.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nfr2, StringBuilderCache.release(sb3));
            eCMallFragment.PV(false);
            return;
        }
        C0NAA preloadConfig = interfaceC584010MoeLIZ.getPreloadConfig();
        if (preloadConfig != null && (listLIZJ = preloadConfig.LIZJ()) != null && listLIZJ.contains(eCMallFragment.c.LJIIJ()) && (c0n3xLJIIJ = preloadConfig.LJIIJ()) != null && c0n3xLJIIJ.LJ(strLJIIJ)) {
            final RunnableC582230Mlm runnableC582230Mlm = new RunnableC582230Mlm(eCMallFragment, false);
            C0NFR c0nfr3 = C0NFR.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("will try invoke handleCacheData after PreloadLynxViewTask end, timestamp = ");
            sb4.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nfr3, StringBuilderCache.release(sb4));
            interfaceC584010MoeLIZ.LJ(new C584020Mof() { // from class: X.0Mlt
                @Override // X.C584020Mof, X.C0NAI
                public final void onEnd() {
                    ECMallFragment eCMallFragment2 = this.LIZ;
                    final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(runnableC582230Mlm, 261);
                    eCMallFragment2.getClass();
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        aLambdaS845S0100000_14.invoke();
                    } else {
                        AsyncStackHandler.postAtFrontOfQueue(eCMallFragment2.u2, new Runnable() { // from class: X.0JZu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                aLambdaS845S0100000_14.invoke();
                            }
                        });
                    }
                }
            });
            C0N3M.LIZIZ().postDelayed(new Runnable() { // from class: X.0Mln
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NativeMallApiException {
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C0NFR c0nfr4 = C0NFR.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("try invoke handleCacheData after timeout, timestamp = ");
                    sb5.append(System.currentTimeMillis());
                    sb5.append(", timeout = ");
                    sb5.append(iIntValue);
                    ECMallLogUtil.LIZLLL(c0nfr4, StringBuilderCache.release(sb5));
                    runnableC582230Mlm.run();
                }
            }, iIntValue);
            return;
        }
        C0NFR c0nfr4 = C0NFR.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("invoke handleCacheData directly because there is no PreloadLynxViewTask, timestamp = ");
        sb5.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c0nfr4, StringBuilderCache.release(sb5));
        eCMallFragment.PV(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TV(boolean r7) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.TV(boolean):void");
    }

    public final void ZV(String str) {
        String str2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588570Mw0 c588570Mw0 = C588570Mw0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start handle popup schema is ");
        sb.append(str);
        ECMallLogUtil.LIZLLL(c588570Mw0, StringBuilderCache.release(sb));
        View view = getView();
        if (view == null) {
            return;
        }
        if (str == null && (str = this.x1) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s9__res_0x7f0a7e90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "start init pendant view");
        if (this.p2 <= 0) {
            if (this.H1 == null) {
                this.H1 = new ECLynxCard();
                View view2 = getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s9__res_0x7f0a7e90)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
            if (this.L1) {
                if (this.P1) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                String string = Uri.parse(str).buildUpon().appendQueryParameter("allow_popup", str2).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(getGlobalProps());
                mutableMap.put("allow_popup", str2);
                updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("allow_popup", str2)), null);
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Lifecycle lifecycle = getLifecycle();
                ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, lifecycle, viewGroup, ECMallGeckoResourceHelper.LIZ(string));
                builder.addConsumerBehavior(gW(str));
                builder.pageName(this.c.LJIIJ());
                builder.ecGlobalProps(mutableMap);
                builder.rootGlobalProps(this.c.LJIIIZ());
                final ECLynxCard eCLynxCard = this.H1;
                builder.lifecycle(new C590460Mz3(eCLynxCard) { // from class: X.0Mm0
                    @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadSuccess() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        super.onLoadSuccess();
                        View view3 = this.d.getView();
                        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s9__res_0x7f0a7e90)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                        }
                    }
                });
                builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                builder.LJIJI = C589700Mxp.LJII();
                builder.LIZ(this.c.LJIJJLI());
                builder.setLoadStrategy(KV(this));
                builder.sceneID(OV());
                ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(this.c.LJIIJ(), OV()));
                ECLynxCard eCLynxCard2 = this.H1;
                if (eCLynxCard2 != null) {
                    eCLynxCard2.load(builder.build());
                }
            }
        }
        this.x1 = null;
    }

    public final void aW(Pair<String, String> pair) {
        String first;
        final ViewGroup viewGroupLJIILJJIL;
        Pair<String, String> pair2 = pair;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588570Mw0 c588570Mw0 = C588570Mw0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start handle popup schema is ");
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        ECMallLogUtil.LIZLLL(c588570Mw0, StringBuilderCache.release(sb));
        if ((pair2 == null && (pair2 = this.v1) == null) || (viewGroupLJIILJJIL = this.c.LJIILJJIL()) == null) {
            return;
        }
        String first2 = pair2.getFirst();
        String second = pair2.getSecond();
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start init popup, schema is ");
        sb2.append(first2);
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb2));
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard == null) {
            this.T1 = C589520MxX.LIZ(this.T1, first2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388606);
            this.C1 = new ECLynxCard();
            viewGroupLJIILJJIL.setVisibility(8);
            Context context = viewGroupLJIILJJIL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Lifecycle lifecycle = getLifecycle();
            ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, lifecycle, viewGroupLJIILJJIL, ECMallGeckoResourceHelper.LIZ(first2));
            builder.initData(second);
            builder.pageName(this.c.LJIIJ());
            builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            builder.ecGlobalProps(getGlobalProps());
            builder.addConsumerBehavior(gW(first2));
            builder.rootGlobalProps(this.c.LJIIIZ());
            builder.setLoadStrategy(KV(this));
            builder.LJIJI = C589700Mxp.LJII();
            builder.LIZ(this.c.LJIJJLI());
            builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            final ECLynxCard eCLynxCard2 = this.C1;
            builder.lifecycle(new C590460Mz3(eCLynxCard2) { // from class: X.0Mm1
                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadSuccess() throws NumberFormatException {
                    super.onLoadSuccess();
                    this.d.HW();
                    C582390Mm2 c582390Mm2 = this.d.U;
                    c582390Mm2.getClass();
                    c582390Mm2.LIZ.put("mall_popup_card", Boolean.TRUE);
                    Set set = (Set) ((LinkedHashMap) c582390Mm2.LIZIZ).get("mall_popup_card");
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC582940Mmv) it.next()).run();
                        }
                    }
                    viewGroupLJIILJJIL.setVisibility(0);
                    this.d.zW(null, true);
                }

                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map) throws JSONException {
                    Object obj;
                    Map map2;
                    Long l;
                    Long l2;
                    super.onTimingSetup(map);
                    ECMallFragment eCMallFragment = this.d;
                    ECLynxCard eCLynxCard3 = eCMallFragment.C1;
                    if (eCLynxCard3 != null) {
                        ECLynxCard.LJII(eCLynxCard3, true, "page", ECLynxCard.Companion.getPageSource("page", eCMallFragment.b5, eCMallFragment.c5), true, false, false, this.d.p2, false, 176);
                    }
                    if (map != null) {
                        obj = map.get("setup_timing");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                        ECMallFragment eCMallFragment2 = this.d;
                        C589520MxX c589520MxX = eCMallFragment2.T1;
                        Object obj2 = map2.get("draw_end");
                        if (obj2 instanceof Long) {
                            l = (Long) obj2;
                        } else {
                            l = null;
                        }
                        Object obj3 = map2.get("load_template_start");
                        if (obj3 instanceof Long) {
                            l2 = (Long) obj3;
                        } else {
                            l2 = null;
                        }
                        eCMallFragment2.T1 = C589520MxX.LIZ(c589520MxX, null, null, 1, null, null, l2, l, null, map, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8387995);
                        ECMallFragment eCMallFragment3 = this.d;
                        eCMallFragment3.c.LJJ(eCMallFragment3.T1);
                        ECMallFragment eCMallFragment4 = this.d;
                        eCMallFragment4.T1 = C589520MxX.LIZ(eCMallFragment4.T1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, true, 4194303);
                    }
                }

                @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) throws JSONException, NumberFormatException {
                    Intrinsics.checkNotNullParameter(type, "type");
                    super.onLoadFailed(type, num, str);
                    ECMallFragment eCMallFragment = this.d;
                    eCMallFragment.T1 = C589520MxX.LIZ(eCMallFragment.T1, null, null, 0, num, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388579);
                    ECMallFragment eCMallFragment2 = this.d;
                    eCMallFragment2.c.LJJ(eCMallFragment2.T1);
                    ECMallFragment eCMallFragment3 = this.d;
                    eCMallFragment3.T1 = C589520MxX.LIZ(eCMallFragment3.T1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, true, 4194303);
                    this.d.zW(str, false);
                }
            });
            builder.LJJIIJZLJL = this.z4;
            Lazy lazy2 = MallUtil.LIZ;
            ECLynxCard eCLynxCard3 = this.C1;
            Intrinsics.checkNotNull(eCLynxCard3);
            builder.ecBridgeMap(MallUtil.LIZ(eCLynxCard3, null));
            builder.sceneID(OV());
            ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(this.c.LJIIJ(), OV()));
            ECLynxCard eCLynxCard4 = this.C1;
            if (eCLynxCard4 != null) {
                eCLynxCard4.load(builder.build());
            }
        } else {
            IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, ECLynxUpdateParam.Companion.fromStringAndAppendMap(second, new LinkedHashMap()), false, 2, null);
        }
        this.v1 = null;
    }

    @Override // X.InterfaceC586110Ms2
    public final String fv(Map<String, ? extends Object> params) {
        boolean z;
        String strLIZ;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = "";
        if (this.w4 == null || !isAdded()) {
            return "";
        }
        C582540MmH c582540MmH = this.l;
        FrameLayout frameLayout = this.x4;
        c582540MmH.getClass();
        try {
            ServiceBuilder serviceBuilder = new ServiceBuilder(null, this, 1);
            Object obj = params.get("pageData");
            if (obj != null && (obj instanceof Map)) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.putOpt(String.valueOf(entry.getKey()), new JSONObject(String.valueOf(entry.getValue())));
                }
                serviceBuilder.setPageData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            Object obj2 = params.get("bizParams");
            if (obj2 != null && (obj2 instanceof Map)) {
                for (Map.Entry entry2 : ((Map) obj2).entrySet()) {
                    Object key = entry2.getKey();
                    if (key == null || (string = key.toString()) == null) {
                        string = "";
                    }
                    Object value = entry2.getValue();
                    if (value != null) {
                        serviceBuilder.LJIIL.put(string, value);
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj3 = params.get("timestamp");
            if (obj3 != null) {
                if (obj3 instanceof Long) {
                    jCurrentTimeMillis = ((Number) obj3).longValue();
                } else if (obj3 instanceof Integer) {
                    jCurrentTimeMillis = ((Number) obj3).intValue();
                }
            }
            serviceBuilder.LJIILIIL = System.currentTimeMillis();
            if (frameLayout != null) {
                serviceBuilder.setPageContainer(frameLayout);
            }
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null && (strLIZ = iMarketingServiceV2LJIIIZ.LIZ(serviceBuilder, jCurrentTimeMillis, null, null, null)) != null) {
                str = strLIZ;
            }
            c582540MmH.LIZ = str;
            if (str.length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                c582540MmH.LIZIZ = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.ecm34", "loecmar1v", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return c582540MmH.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean PV(boolean z) throws NativeMallApiException {
        FragmentActivity activity;
        Object value;
        Object value2;
        Pair pair;
        IHybridHostABService hostAB;
        Object value3;
        DataEngineWrapper dataEngineWrapper;
        HomePageDTO homePageDTO;
        IHybridHostABService hostAB2;
        ECHybridListEngine eCHybridListEngine;
        IHybridHostABService hostAB3;
        DataEngineWrapper dataEngineWrapper2;
        C583450Mnk c583450Mnk;
        IHybridHostABService hostAB4;
        Object value4;
        ECHybridDataEngine eCHybridDataEngine;
        IECNativeHomeArgument iECNativeHomeArgumentMV;
        boolean z2 = false;
        Integer num = 0;
        if (getContext() == null || getActivity() == null || ((activity = getActivity()) != null && activity.isFinishing())) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C0NFR.LIZIZ, "handle cache data failed context is null");
            return false;
        }
        if (!z) {
            HybridAppInfoService.INSTANCE.getClass();
            if (HybridAppInfoService.LJIIJJI() && ECMallConfigs.INSTANCE.getLegouPrefetchFlowOptEnable() && (eCHybridDataEngine = this.g1) != null && eCHybridDataEngine.getCacheByApiKey(this.k) != null && ((iECNativeHomeArgumentMV = MV()) == null || !iECNativeHomeArgumentMV.getNeedRefreshPage())) {
                return false;
            }
        }
        if (((Number) C5643021u.LIZ(num, new ALambdaS845S0100000_14(this, 260))).intValue() == 1 && (dataEngineWrapper2 = this.b1) != null && (c583450Mnk = dataEngineWrapper2.LIZJ) != null && Intrinsics.areEqual(c583450Mnk.LJIJJ(), Boolean.TRUE)) {
            Boolean bool = Boolean.FALSE;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB4 = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value4 = hostAB4.getValue("ec_mall_popup_page_dispatch_loading_enable", bool)) != 0) {
                bool = value4;
            }
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_popup_page_dispatch_loading_enable");
            sb.append(", Value: ");
            sb.append(bool);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            if (bool.booleanValue()) {
                EW(null);
            }
            ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "skip render with cached data for popup page dispatch");
            return false;
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 == null || (hostAB3 = iHybridHostServiceObtainECHostService2.getHostAB()) == null || (value = hostAB3.getValue("ec_mall_legou_disable_cache_stright_out_exp", num)) == null) {
            value = num;
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        C0NBR c0nbr2 = C0NBR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Key : ");
        sb2.append("ec_mall_legou_disable_cache_stright_out_exp");
        sb2.append(", Value: ");
        sb2.append(value);
        ECMallLogUtil.LIZLLL(c0nbr2, StringBuilderCache.release(sb2));
        if (((Number) value).intValue() > 0) {
            ECMallLogUtil.LIZ(C0NFR.LIZIZ, "skip handle cache data");
            if (!this.o4 && ((eCHybridListEngine = this.P0) == null || eCHybridListEngine.getData() == null)) {
                EW(null);
            }
            return false;
        }
        if (!z && this.P) {
            ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "skip render with cached data");
            return false;
        }
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ECMallFragment#handleCacheData()@");
        sb3.append(hashCode());
        sb3.append(", going to render with cached data, duration = ");
        sb3.append(System.currentTimeMillis() - this.W4);
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb3));
        DataEngineWrapper dataEngineWrapper3 = this.b1;
        if (dataEngineWrapper3 != null) {
            dataEngineWrapper3.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(110));
        }
        IHybridHostService iHybridHostServiceObtainECHostService3 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService3 == null || (hostAB2 = iHybridHostServiceObtainECHostService3.getHostAB()) == null || (value2 = hostAB2.getValue("ec_mall_ai_prefetch_expired_data_reuse", num)) == null) {
            value2 = num;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Key : ");
        sb4.append("ec_mall_ai_prefetch_expired_data_reuse");
        sb4.append(", Value: ");
        sb4.append(value2);
        ECMallLogUtil.LIZLLL(c0nbr2, StringBuilderCache.release(sb4));
        if (((Number) value2).intValue() > 0 && (dataEngineWrapper = this.b1) != null && (homePageDTO = dataEngineWrapper.LJIJ) != null) {
            DataEngineWrapper dataEngineWrapper4 = this.b1;
            if (dataEngineWrapper4 != null) {
                dataEngineWrapper4.LJIJ = null;
            }
            DataEngineWrapper dataEngineWrapper5 = this.b1;
            if (dataEngineWrapper5 != null) {
                dataEngineWrapper5.LJJIJIL(System.currentTimeMillis());
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("ECMallFragment#handleCacheData()@");
            sb5.append(hashCode());
            sb5.append(", get cached homepage data from ai prefetch expired data");
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb5));
            DataEngineWrapper dataEngineWrapper6 = this.b1;
            if (dataEngineWrapper6 != null) {
                dataEngineWrapper6.LJIIZILJ(new ALambdaS898S0100000_14(homePageDTO, 243));
            }
            tW(homePageDTO, null);
            return true;
        }
        IHybridHostService iHybridHostServiceObtainECHostService4 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService4 != null && (hostAB = iHybridHostServiceObtainECHostService4.getHostAB()) != null && (value3 = hostAB.getValue("mall_straight_out_sync_preload", num)) != 0) {
            num = value3;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Key : ");
        sb6.append("mall_straight_out_sync_preload");
        sb6.append(", Value: ");
        sb6.append(num);
        ECMallLogUtil.LIZLLL(c0nbr2, StringBuilderCache.release(sb6));
        if (num.intValue() > 0) {
            String strIV = IV();
            if (strIV == null || strIV.length() == 0) {
                strIV = "homepage_cache";
            }
            InterfaceC584010Moe interfaceC584010Moe = (InterfaceC584010Moe) this.T.getValue();
            if (interfaceC584010Moe != null && (pair = (Pair) interfaceC584010Moe.LIZLLL("mall_straight_out", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_key", strIV)))) != null) {
                DataEngineWrapper dataEngineWrapper7 = this.b1;
                if (dataEngineWrapper7 != null) {
                    dataEngineWrapper7.LJJIJIL(System.currentTimeMillis());
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("ECMallFragment#handleCacheData()@");
                sb7.append(hashCode());
                sb7.append(", get cached homepage data from preload task");
                ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb7));
                DataEngineWrapper dataEngineWrapper8 = this.b1;
                if (dataEngineWrapper8 != null) {
                    dataEngineWrapper8.LJIIZILJ(new ALambdaS898S0100000_14(pair, (Pair<HomePageDTO, ECHybridListVO>) 244));
                }
                tW((HomePageDTO) pair.getFirst(), (ECHybridListVO) pair.getSecond());
                return true;
            }
        }
        if (Intrinsics.areEqual(this.c.LJIIJ(), "xtab_homepage")) {
            HomePageDTO homePageDTO2 = C582850Mmm.LIZ;
            C582850Mmm.LIZ = null;
            if (homePageDTO2 != null) {
                DataEngineWrapper dataEngineWrapper9 = this.b1;
                if (dataEngineWrapper9 != null) {
                    dataEngineWrapper9.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(111));
                }
                tW(homePageDTO2, null);
                return true;
            }
        }
        DataEngineWrapper dataEngineWrapper10 = this.b1;
        if (dataEngineWrapper10 != null) {
            dataEngineWrapper10.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(112));
        }
        String strIV2 = IV();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strLIZ = C583750MoE.LIZ(contextRequireContext, strIV2);
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(strLIZ)) {
            ECMallLogUtil.LIZLLL(c0nfr, "ECMallFragment#handleCacheData()@" + hashCode() + ", get cached homepage data from disk");
            DataEngineWrapper dataEngineWrapper11 = this.b1;
            if (dataEngineWrapper11 != null) {
                dataEngineWrapper11.LJJIJIL(System.currentTimeMillis());
            }
            try {
                HomePageDTO homePageDTO3 = (HomePageDTO) new Gson().fromJson(strLIZ, HomePageDTO.class);
                Intrinsics.checkNotNull(homePageDTO3);
                tW(homePageDTO3, null);
                z2 = true;
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.ecm", "hcad", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy4 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZIZ(C0NFR.LIZIZ, "handle cache data gson error, " + e.getMessage());
                return z2;
            }
        }
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.Jo();
        }
        if (!this.o4) {
            EW(null);
        }
        ECMallLogUtil.LIZIZ(c0nfr, "handle cache data failed, local data is null");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ab  */
    /* JADX WARN: Type inference failed for: r0v155, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v213, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v83, types: [T, java.lang.String] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC586110Ms2
    public final String EF(boolean z, BcmParams bcmParams) {
        return HV(z, bcmParams);
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map Ft(int i, String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map Xq(int i, String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    @Override // X.InterfaceC586110Ms2
    public final View J0(String str, String str2) {
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.J0(str, str2);
        }
        return null;
    }

    @Override // X.InterfaceC593620N9x
    public final void W7(Long l, String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "use preload check version");
        SV(l, str);
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> iK(Map<String, ? extends Object> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0NFK.LIZ.getClass();
        return C0NFK.LIZJ(this, params, z);
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
        BW(new ALambdaS288S0300000_14(this, (ECMallFragment) map, (Map<String, ? extends Object>) set, (Set<String>) 19));
    }

    @Override // X.InterfaceC586110Ms2
    public final void fT(String eventName, Map<String, ? extends Object> map) {
        PageCard pageCard;
        ECLynxCard eCLynxCard;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C588210MvQ c588210MvQLIZ = this.c.LJJIJIIJI.LIZ();
        if (c588210MvQLIZ != null && (pageCard = c588210MvQLIZ.LIZIZ) != null && (eCLynxCard = pageCard.LIZ) != null) {
            eCLynxCard.sendEventByMap(eventName, map);
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final Map<String, Object> k0(Map<String, ? extends Object> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC583500Mnp interfaceC583500MnpLJFF = this.c.LJFF();
        if (interfaceC583500MnpLJFF != null) {
            return interfaceC583500MnpLJFF.k0(params, z);
        }
        return null;
    }

    @Override // X.InterfaceC586110Ms2
    public final void kS(int i, int i2) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        ECMFTopBarComponent eCMFTopBarComponent = this.d.d;
        if (eCMFTopBarComponent != null && (function2 = eCMFTopBarComponent.q) != null) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public final void uV(final HomePageDTO homePageDTO, final String str) {
        Single.fromCallable(new Callable() { // from class: X.0MoG
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context context = this.a.getContext();
                if (context != null) {
                    ECMallFragment eCMallFragment = this.a;
                    HomePageDTO homePageDTO2 = homePageDTO;
                    String str2 = str;
                    String strIV = eCMallFragment.IV();
                    if (C583790MoI.LIZ(homePageDTO2)) {
                        C583750MoE.LJFF(context, TuplesKt.to(C589700Mxp.LJIIJJI(str2), homePageDTO2), strIV, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
    }

    public final String HV(boolean z, BcmParams bcmParams) {
        String str = (String) ((LinkedHashMap) this.o3).get("c0.d0");
        if (!z && str != null) {
            return str;
        }
        C0NFK c0nfk = C0NFK.LIZ;
        View view = getView();
        c0nfk.getClass();
        String strLIZ = C0NFK.LIZ("c0.d0", false, view, bcmParams);
        this.o3.put("c0.d0", strLIZ);
        return strLIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void Hx(int i, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int panelTopOffset;
        if (z) {
            IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
            if (iECNativeHomeArgumentMV != null) {
                panelTopOffset = iECNativeHomeArgumentMV.getPanelTopOffset();
            } else {
                panelTopOffset = 0;
            }
            i += panelTopOffset;
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qes)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void LLLLLLLLLL(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (z) {
            InterfaceC582490MmC interfaceC582490MmCNV = NV();
            if (interfaceC582490MmCNV != null) {
                interfaceC582490MmCNV.clear(false);
            }
            InterfaceC582490MmC interfaceC582490MmCNV2 = NV();
            if (interfaceC582490MmCNV2 != null) {
                interfaceC582490MmCNV2.LJII();
                return;
            }
            return;
        }
        InterfaceC582490MmC interfaceC582490MmCNV3 = NV();
        if (interfaceC582490MmCNV3 == null) {
            return;
        }
        interfaceC582490MmCNV3.LJIIIZ();
    }

    @Override // X.InterfaceC586110Ms2
    public final void f6(int i, int i2) {
        C0N68 c0n68LIZJ;
        if (this.c.LJIJI() && (c0n68LIZJ = C585360Mqp.LIZJ()) != null) {
            c0n68LIZJ.zK("ec.mallFeedDidScroll", MapsKt__MapsKt.mapOf(TuplesKt.to("y", Integer.valueOf(i)), TuplesKt.to("tabId", Integer.valueOf(i2))));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void notifyMallBlockPopups(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.blockMallPopupEvent", OV(), MapsKt__MapsKt.mapOf(TuplesKt.to("status", Integer.valueOf(z ? 1 : 0)), TuplesKt.to(Scene.SCENE_SERVICE, scene)), false, true));
    }

    @Override // X.InterfaceC586110Ms2
    public final void Gi(String apiKey, Map result) {
        String strYy;
        String strAi;
        String strGS;
        String strQ6;
        String strJb;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        ECFMiddleware eCFMiddleware = this.c;
        eCFMiddleware.getClass();
        if (Intrinsics.areEqual(apiKey, "homepage") && eCFMiddleware.LIZJ()) {
            InterfaceC582360Mlz interfaceC582360MlzLJ = eCFMiddleware.LJ();
            if (interfaceC582360MlzLJ != null && (strJb = interfaceC582360MlzLJ.Jb()) != null) {
                result.put("mall_category_tab_config", strJb);
            }
            InterfaceC582360Mlz interfaceC582360MlzLJ2 = eCFMiddleware.LJ();
            if (interfaceC582360MlzLJ2 != null && (strQ6 = interfaceC582360MlzLJ2.Q6()) != null) {
                result.put("mall_category_tab_animation_showed", strQ6);
            }
            InterfaceC582360Mlz interfaceC582360MlzLJ3 = eCFMiddleware.LJ();
            if (interfaceC582360MlzLJ3 != null && (strGS = interfaceC582360MlzLJ3.GS()) != null) {
                result.put("mall_category_tab_bubble_showed", strGS);
            }
            InterfaceC582360Mlz interfaceC582360MlzLJ4 = eCFMiddleware.LJ();
            if (interfaceC582360MlzLJ4 != null && (strAi = interfaceC582360MlzLJ4.Ai()) != null) {
                result.put("mall_category_tab_mask_guide", strAi);
            }
            InterfaceC582360Mlz interfaceC582360MlzLJ5 = eCFMiddleware.LJ();
            if (interfaceC582360MlzLJ5 != null && (strYy = interfaceC582360MlzLJ5.Yy()) != null) {
                result.put("mall_category_tab_guide_icon_filters", strYy);
            }
        }
    }

    public final void SV(Long l, String str) {
        Function0<Unit> first;
        C586370MsS c586370MsS;
        xV(l, str);
        if (this.z5 != null) {
            this.c.LJI = l;
            ECMallFeed eCMallFeed = this.e;
            if (eCMallFeed != null && (c586370MsS = eCMallFeed.LIZJ) != null && l != null) {
                l.longValue();
                c586370MsS.LJIJI = l;
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c586370MsS.LJ);
                mutableMap.put("na_offline_version", l.toString());
                c586370MsS.LJ = mutableMap;
            }
            DataEngineWrapper dataEngineWrapper = this.b1;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJII(System.currentTimeMillis(), str);
            }
            Pair<? extends Function0<Unit>, ? extends Function0<Unit>> pair = this.z5;
            if (pair != null && (first = pair.getFirst()) != null) {
                first.invoke();
            }
            this.z5 = null;
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFS c0nfs = C0NFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check gecko version success, from: ");
            sb.append(str);
            sb.append(", version: ");
            sb.append(l);
            ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
        }
    }

    public final void xV(Long l, String str) {
        ECHybridListEngine eCHybridListEngine;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI() ? !(!ECMallConfigs.INSTANCE.getLegouBuiltinResourceEnable() || str == null || (!StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "cdn", true) && !StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "builtin", true))) : !(l != null && l.longValue() > 0)) {
            if (((Boolean) this.H4.getValue()).booleanValue() && !this.c.LJIILIIL && (((eCHybridListEngine = this.P0) == null || eCHybridListEngine.getData() == null) && (this.P4 || !this.T4))) {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZ(C0NFR.LIZIZ, "going to keep loading view until load finished");
                this.B4 = true;
                EW(null);
                return;
            }
            this.B4 = false;
            return;
        }
        this.B4 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    @Override // X.InterfaceC586110Ms2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Xi(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback r5 = r7.F4
            r0 = 0
            if (r5 == 0) goto Le9
            if (r9 == 0) goto Lcf
            java.util.Map<java.lang.String, java.lang.String> r1 = r5.LJIIL
            if (r1 != 0) goto Ldf
            X.0Mog r1 = r5.LIZ
            kotlin.jvm.functions.Function0<com.bytedance.android.shopping.api.mall.model.HomePageDTO> r1 = r1.LIZ
            java.lang.Object r1 = r1.invoke()
            com.bytedance.android.shopping.api.mall.model.HomePageDTO r1 = (com.bytedance.android.shopping.api.mall.model.HomePageDTO) r1
            if (r1 == 0) goto Ldc
            java.util.List r1 = r1.getChunkDataList()
            if (r1 == 0) goto Ldc
            java.util.Iterator r4 = r1.iterator()
        L26:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r3 = r4.next()
            r1 = r3
            com.bytedance.android.shopping.api.mall.model.ChunkedSectionData r1 = (com.bytedance.android.shopping.api.mall.model.ChunkedSectionData) r1
            java.lang.String r2 = r1.getChunkSectionId()
            java.lang.String r1 = "multi_in_one_section"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L26
        L3f:
            com.bytedance.android.shopping.api.mall.model.ChunkedSectionData r3 = (com.bytedance.android.shopping.api.mall.model.ChunkedSectionData) r3
            if (r3 == 0) goto Ldc
            java.util.List r1 = r3.getChunkInfo()
            if (r1 == 0) goto Ldc
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r1.iterator()
        L52:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L6b
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec r1 = (com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec) r1
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L52
            r4.add(r2)
            goto L52
        L69:
            r3 = r0
            goto L3f
        L6b:
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r1)
            int r2 = kotlin.collections.MapsKt.mapCapacity(r1)
            r1 = 16
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r1)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r1)
            java.util.Iterator r3 = r4.iterator()
        L84:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L9c
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec r1 = (com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec) r1
            java.lang.String r1 = r1.getId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r6.put(r1, r2)
            goto L84
        L9c:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            int r1 = r6.size()
            int r1 = kotlin.collections.MapsKt.mapCapacity(r1)
            r4.<init>(r1)
            java.util.Set r1 = r6.entrySet()
            java.util.Iterator r3 = r1.iterator()
        Lb1:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Ldd
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec r1 = (com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec) r1
            java.lang.String r1 = r1.getRecommendInfo()
            r4.put(r2, r1)
            goto Lb1
        Lcf:
            java.util.Map<java.lang.String, java.lang.String> r1 = r5.LJIILIIL
            if (r1 == 0) goto Le9
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r8)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ldc:
            r4 = r0
        Ldd:
            r5.LJIIL = r4
        Ldf:
            java.util.Map<java.lang.String, java.lang.String> r1 = r5.LJIIL
            if (r1 == 0) goto Le9
            java.lang.Object r0 = r1.get(r8)
            java.lang.String r0 = (java.lang.String) r0
        Le9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.Xi(java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dW(Function0<Unit> function0, Function0<Unit> function02) {
        boolean zAreEqual;
        RequestParams requestParams;
        boolean z;
        ECHybridDataEngine eCHybridDataEngine;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        boolean z2 = false;
        if (iECNativeHomeArgumentMV != null) {
            zAreEqual = Intrinsics.areEqual(iECNativeHomeArgumentMV.getBundlePreloaded(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        int i = 1;
        Long naOfflineVersion = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (zAreEqual && (eCHybridDataEngine = this.g1) != null && eCHybridDataEngine.LJIIIZ != null && eCHybridDataEngine.LJIIJJI() != null) {
            ECFMiddleware eCFMiddleware = this.c;
            IECNativeHomeArgument iECNativeHomeArgumentMV2 = MV();
            if (iECNativeHomeArgumentMV2 != null) {
                naOfflineVersion = iECNativeHomeArgumentMV2.getNaOfflineVersion();
            }
            eCFMiddleware.LJI = naOfflineVersion;
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "bundle preload init data success, ");
            function0.invoke();
            return;
        }
        this.z5 = new Pair<>(function0, function02);
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI() && ECMallConfigs.INSTANCE.getLegouBuiltinResourceEnable()) {
            requestParams = NativeMallGeckoHelper.LIZ.LIZLLL();
        } else {
            requestParams = new RequestParams(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
            IECNativeHomeArgument iECNativeHomeArgumentMV3 = MV();
            if (iECNativeHomeArgumentMV3 != null && iECNativeHomeArgumentMV3.getDisableBuiltin()) {
                z = true;
            } else {
                z = false;
            }
            requestParams.setDisableBuiltin(z);
        }
        IECNativeHomeArgument iECNativeHomeArgumentMV4 = MV();
        if (iECNativeHomeArgumentMV4 != null && iECNativeHomeArgumentMV4.getEnableLoadGeckoInThread()) {
            z2 = true;
        }
        boolean z3 = !z2;
        ECHybridDataEngine eCHybridDataEngine2 = this.g1;
        if (eCHybridDataEngine2 != null) {
            eCHybridDataEngine2.LJIIJ(requestParams, z3, this.A5);
        }
    }

    public final void vV(final String str, boolean z) {
        ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI;
        List<String> firstScreenKeyList;
        final String cacheByApiKey;
        if (sW()) {
            return;
        }
        if (hW()) {
            if (z && this.d5) {
                this.d5 = false;
            } else {
                return;
            }
        }
        boolean zJW = jW();
        this.v2.post(new Runnable(this) { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$bindMallRealData$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ ECMallFragment b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String cacheByApiKey2;
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIJJI() && ECMallConfigs.INSTANCE.getLegouPrefetchFlowOptEnable()) {
                    if (Intrinsics.areEqual(str, "handle_init_data")) {
                        cacheByApiKey2 = this.b.Q;
                    } else {
                        ECMallFragment eCMallFragment = this.b;
                        cacheByApiKey2 = eCMallFragment.Q;
                        if (cacheByApiKey2 == null) {
                            ECHybridDataEngine eCHybridDataEngine = eCMallFragment.g1;
                            if (eCHybridDataEngine == null) {
                                return;
                            } else {
                                cacheByApiKey2 = eCHybridDataEngine.getCacheByApiKey(eCMallFragment.k);
                            }
                        }
                        ECMallFragment eCMallFragment2 = this.b;
                        eCMallFragment2.EV(eCMallFragment2.k, cacheByApiKey2, null, new ALambdaS898S0100000_14(eCMallFragment2, 241), str);
                        eCMallFragment2.Q = null;
                    }
                } else {
                    ECMallFragment eCMallFragment3 = this.b;
                    ECHybridDataEngine eCHybridDataEngine2 = eCMallFragment3.g1;
                    if (eCHybridDataEngine2 == null) {
                        return;
                    } else {
                        cacheByApiKey2 = eCHybridDataEngine2.getCacheByApiKey(eCMallFragment3.k);
                    }
                }
                if (cacheByApiKey2 == null) {
                    return;
                }
                ECMallFragment eCMallFragment22 = this.b;
                eCMallFragment22.EV(eCMallFragment22.k, cacheByApiKey2, null, new ALambdaS898S0100000_14(eCMallFragment22, 241), str);
                eCMallFragment22.Q = null;
            }
        });
        ECHybridDataEngine eCHybridDataEngine = this.g1;
        if (eCHybridDataEngine != null && (eCHybridApiConfigDTOLJIIJJI = eCHybridDataEngine.LJIIJJI()) != null && (firstScreenKeyList = eCHybridApiConfigDTOLJIIJJI.getFirstScreenKeyList()) != null) {
            for (final String str2 : firstScreenKeyList) {
                if (!zJW || !Intrinsics.areEqual(str2, "marketing_resource_get")) {
                    if (!Intrinsics.areEqual(str2, this.k)) {
                        ECHybridDataEngine eCHybridDataEngine2 = this.g1;
                        if (eCHybridDataEngine2 != null && (cacheByApiKey = eCHybridDataEngine2.getCacheByApiKey(str2)) != null && cacheByApiKey.length() != 0) {
                            this.v2.post(new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$handlePendingApis$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    this.a.EV(str2, cacheByApiKey, null, AFLambdaS368S0000000_14.get$arr$(113), "");
                                }
                            });
                        } else {
                            Lazy lazy = ECMallLogUtil.LIZ;
                            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start fetch api on create: ");
                            sb.append(str2);
                            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                            ECHybridDataEngine eCHybridDataEngine3 = this.g1;
                            if (eCHybridDataEngine3 != null) {
                                eCHybridDataEngine3.fetch(str2, null, null, new ECHybridNetworkTask.Callback() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$fetchApisOnCreate$1
                                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str3, String str4, boolean z2) {
                                        C582800Mmh.LIZIZ(str3, str4, eCHybridNetworkVO);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                    public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str3, String str4, boolean z2) {
                                        C582800Mmh.LIZJ(str3, str4, eCHybridNetworkVO);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z2) throws JSONException {
                                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                                        Lazy lazy2 = ECMallLogUtil.LIZ;
                                        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("fetch api on create ");
                                        sb2.append(apiKey);
                                        sb2.append(" success");
                                        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
                                        this.LIZ.EV(apiKey, result, requestVO, AFLambdaS368S0000000_14.get$arr$(109), "");
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z2) throws JSONException {
                                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        Lazy lazy2 = ECMallLogUtil.LIZ;
                                        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("fetch api on create ");
                                        sb2.append(apiKey);
                                        sb2.append(" error : ");
                                        sb2.append(t2.getMessage());
                                        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
                                        this.LIZ.BV(apiKey, t2, AFLambdaS368S0000000_14.get$arr$(108));
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }
    }

    public final void wV(HomePageDTO homePageDTO, boolean z) {
        HomePageBffDTO bff;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        ECHybridListItemDTO eCHybridListItemDTO;
        Object next;
        ArrayList<ECHybridListItemDTO> items;
        Integer itemType;
        int iIntValue;
        PageCard pageCard;
        if (homePageDTO != null && (bff = homePageDTO.getBff()) != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            while (true) {
                eCHybridListItemDTO = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ECHybridListSectionDTO) next).getSectionId(), "multi_in_one_section")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ECHybridListSectionDTO eCHybridListSectionDTO = (ECHybridListSectionDTO) next;
            if (eCHybridListSectionDTO != null && (items = eCHybridListSectionDTO.getItems()) != null) {
                Iterator<ECHybridListItemDTO> it2 = items.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ECHybridListItemDTO next2 = it2.next();
                    if (Intrinsics.areEqual(next2.getItemId(), "multi_in_one_item")) {
                        eCHybridListItemDTO = next2;
                        break;
                    }
                }
                ECHybridListItemDTO eCHybridListItemDTO2 = eCHybridListItemDTO;
                if (eCHybridListItemDTO2 != null && (itemType = eCHybridListItemDTO2.getItemType()) != null && (iIntValue = itemType.intValue()) > 0) {
                    if (z) {
                        this.C = iIntValue;
                    } else {
                        this.D = iIntValue;
                    }
                    InterfaceC588170MvM interfaceC588170MvMRh = rh();
                    if (interfaceC588170MvMRh != null && (pageCard = ((C588210MvQ) interfaceC588170MvMRh).LIZIZ) != null) {
                        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("header_card_type", Integer.valueOf(iIntValue)), TuplesKt.to("isCacheData", Boolean.valueOf(z)));
                        ECLynxCard eCLynxCard = pageCard.LIZ;
                        if (eCLynxCard != null) {
                            eCLynxCard.sendEventByMap("updateHeaderCardType", mapMapOf);
                        }
                    }
                }
            }
        }
    }

    public final void zW(String str, boolean z) throws NumberFormatException {
        Map<String, String> landingInfo;
        long j;
        String str2;
        String str3;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null && (landingInfo = iECNativeHomeArgumentMV.getLandingInfo()) != null) {
            String str4 = landingInfo.get("schema");
            if (str4 == null) {
                str4 = "";
            }
            long jCurrentTimeMillis = -1;
            try {
                str3 = landingInfo.get("begin_time");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.ecm", "rlanophalpag", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (str3 != null) {
                j = Long.parseLong(str3);
            } else {
                j = -1;
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(str4)) {
                Uri uri = Uri.parse(str4);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("eventName", "enter_ecom_intro_done");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (z) {
                    str2 = "success";
                } else {
                    str2 = "fail";
                }
                linkedHashMap2.put("result", str2);
                linkedHashMap2.put("step", "load_template");
                if (z) {
                    str = "";
                }
                linkedHashMap2.put("error_msg", str);
                Intrinsics.checkNotNull(uri);
                linkedHashMap2.put("delivery_type", C626502Ps.LJII(uri, "delivery_type"));
                if (j != -1) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
                linkedHashMap2.put("duration", Long.valueOf(jCurrentTimeMillis));
                linkedHashMap2.put("enter_from", C626502Ps.LJII(uri, "enter_from"));
                linkedHashMap2.put("enter_from_second", C626502Ps.LJII(uri, "enter_from_second"));
                linkedHashMap.put("params", linkedHashMap2);
                wW(linkedHashMap);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0515 A[Catch: Exception -> 0x0548, TRY_ENTER, TryCatch #0 {Exception -> 0x0548, blocks: (B:232:0x0515, B:235:0x0521, B:236:0x0525, B:238:0x052b, B:241:0x0533, B:243:0x0539, B:245:0x0544, B:244:0x053f, B:222:0x04fa, B:224:0x0506), top: B:299:0x04fa }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0525 A[Catch: Exception -> 0x0548, TryCatch #0 {Exception -> 0x0548, blocks: (B:232:0x0515, B:235:0x0521, B:236:0x0525, B:238:0x052b, B:241:0x0533, B:243:0x0539, B:245:0x0544, B:244:0x053f, B:222:0x04fa, B:224:0x0506), top: B:299:0x04fa }] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$refreshCacheHomepage$5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tW(com.bytedance.android.shopping.api.mall.model.HomePageDTO r32, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r33) throws com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException {
        /*
            Method dump skipped, instructions count: 1770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.tW(com.bytedance.android.shopping.api.mall.model.HomePageDTO, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO):void");
    }

    public final void yW(int i, ECFMPLynxLoadResult eCFMPLynxLoadResult) throws JSONException {
        String strLIZJ;
        Integer numLJJIIJ;
        int renderThreadStrategy;
        int i2;
        Long lLJIJI;
        Long lLJIIJJI;
        Object obj;
        Integer numLJI;
        int i3;
        JSONObject jSONObject;
        String str;
        Map<String, Object> queryMap;
        Boolean boolValueOf;
        ECHybridDataEngine eCHybridDataEngine;
        Map<String, Object> queryMap2;
        Map<String, Object> mapLJ;
        Long l;
        C583450Mnk c583450Mnk;
        Long lLJJIIZI;
        C583450Mnk c583450Mnk2;
        C583450Mnk c583450MnkLIZ;
        C583450Mnk c583450Mnk3;
        Map<String, Object> queryMap3;
        ECHybridNetworkVO.Metrics metrics;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        Integer numLJJIIJZLJL;
        Integer numLIZLLL;
        C583450Mnk c583450Mnk4;
        C583450Mnk c583450Mnk5;
        C583450Mnk c583450Mnk6;
        Long lLJJIJIL;
        C583450Mnk c583450Mnk7;
        Long lLJJIJL;
        C583450Mnk c583450Mnk8;
        Long lLJJIIZI2;
        C583450Mnk c583450Mnk9;
        Long lLJJIJ;
        C583450Mnk c583450Mnk10;
        Long lLJJIJIIJI;
        C583450Mnk c583450Mnk11;
        Long lLJJIJIIJIL;
        C583450Mnk c583450Mnk12;
        C583450Mnk c583450Mnk13;
        C583450Mnk c583450Mnk14;
        Map<String, Object> map;
        C589710Mxq c589710MxqFh;
        JSONObject jSONObject2;
        Iterator<String> itKeys;
        C583450Mnk c583450Mnk15;
        C583450Mnk c583450Mnk16;
        Map<String, Object> queryMap4;
        IECMallHostService iECMallHostServiceLJIIIZ;
        C583450Mnk c583450MnkLJFF;
        Map<String, String> landingInfo;
        String str2;
        DataEngineWrapper dataEngineWrapper;
        C583450Mnk c583450Mnk17;
        Intent intent;
        Bundle extras;
        String string;
        Unit unit;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        if (!this.Q4 && this.T4) {
            return;
        }
        FragmentActivity activity = getActivity();
        Integer reportSlardar = null;
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("schema", "")) != null && string.length() > 0) {
            try {
                String queryParameter = Uri.parse(string).getQueryParameter("delivery_session_id");
                if (queryParameter != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
                    mallDeliveryMonitorLJ.LJFF(queryParameter, "force_refresh_end_time");
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ecm", "recdel6rec", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        DataEngineWrapper dataEngineWrapper2 = this.b1;
        if (dataEngineWrapper2 != null && (c583450Mnk17 = dataEngineWrapper2.LIZJ) != null && c583450Mnk17.LLILLJJLI) {
            return;
        }
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        if (iECNativeHomeArgumentMV != null && (landingInfo = iECNativeHomeArgumentMV.getLandingInfo()) != null && (str2 = landingInfo.get("schema")) != null && ((InterfaceC582930Mmu) this.f7164Y.getValue()).LIZ(str2) && (dataEngineWrapper = this.b1) != null) {
            dataEngineWrapper.LJJIII();
        }
        DataEngineWrapper dataEngineWrapper3 = this.b1;
        if (dataEngineWrapper3 != null) {
            dataEngineWrapper3.onReport(i);
        }
        DataEngineWrapper dataEngineWrapper4 = this.b1;
        if (dataEngineWrapper4 != null && (iECMallHostServiceLJIIIZ = ECMallHostService.LJIIIZ()) != null && (c583450MnkLJFF = iECMallHostServiceLJIIIZ.LJFF(dataEngineWrapper4.LIZJ)) != null) {
            dataEngineWrapper4.LIZJ = c583450MnkLJFF;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "PERFORMANCE_LOG");
        jSONObject3.put("res_version", this.c.LJI);
        C0NFK c0nfk = C0NFK.LIZ;
        String strHV = HV(false, null);
        c0nfk.getClass();
        C0NFK.LJ(strHV, jSONObject3);
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null && (queryMap4 = iECNativeHomeHost.getQueryMap()) != null) {
            jSONObject3.put("page_name", queryMap4.get("page_name"));
            jSONObject3.putOpt("enter_from", queryMap4.get("enter_from"));
            jSONObject3.putOpt("enter_method", queryMap4.get("enter_method"));
        }
        jSONObject3.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject3.put("log_id", JV().LJIJI);
        DataEngineWrapper dataEngineWrapper5 = this.b1;
        if (dataEngineWrapper5 != null && (c583450Mnk16 = dataEngineWrapper5.LIZJ) != null) {
            strLIZJ = c583450Mnk16.LIZJ();
        } else {
            strLIZJ = null;
        }
        jSONObject3.put("error_msg", strLIZJ);
        DataEngineWrapper dataEngineWrapper6 = this.b1;
        if (dataEngineWrapper6 != null && (c583450Mnk15 = dataEngineWrapper6.LIZJ) != null) {
            numLJJIIJ = c583450Mnk15.LJJIIJ();
        } else {
            numLJJIIJ = null;
        }
        jSONObject3.put("status", numLJJIIJ);
        IECNativeHomeArgument iECNativeHomeArgumentMV2 = MV();
        if (iECNativeHomeArgumentMV2 != null) {
            renderThreadStrategy = iECNativeHomeArgumentMV2.getRenderThreadStrategy();
        } else {
            renderThreadStrategy = 0;
        }
        jSONObject3.put("render_thread_strategy", renderThreadStrategy);
        IECNativeHomeArgument iECNativeHomeArgumentMV3 = MV();
        if (iECNativeHomeArgumentMV3 != null && Intrinsics.areEqual(iECNativeHomeArgumentMV3.getBundlePreloaded(), Boolean.TRUE)) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        jSONObject3.put("load_bundle_type", i2);
        InterfaceC582750Mmc interfaceC582750Mmc = this.g;
        if (interfaceC582750Mmc != null && interfaceC582750Mmc.wH()) {
            jSONObject3.put("is_ai_prefetch", 1);
            InterfaceC582750Mmc interfaceC582750Mmc2 = this.g;
            if (interfaceC582750Mmc2 != null && (c589710MxqFh = interfaceC582750Mmc2.fh()) != null && (jSONObject2 = c589710MxqFh.LJI) != null && (itKeys = jSONObject2.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ai_prefetch_");
                    sb.append(next);
                    jSONObject3.put(StringBuilderCache.release(sb), jSONObject2.opt(next));
                }
            }
        }
        DataEngineWrapper dataEngineWrapper7 = this.b1;
        if (dataEngineWrapper7 != null && (c583450Mnk14 = dataEngineWrapper7.LIZJ) != null && (map = c583450Mnk14.LLILLIZIL) != null) {
            for (String str3 : map.keySet()) {
                jSONObject3.putOpt(str3, map.get(str3));
            }
        }
        DataEngineWrapper dataEngineWrapper8 = this.b1;
        if (dataEngineWrapper8 != null && (c583450Mnk13 = dataEngineWrapper8.LIZJ) != null) {
            lLJIJI = c583450Mnk13.LJIJI();
        } else {
            lLJIJI = null;
        }
        DataEngineWrapper dataEngineWrapper9 = this.b1;
        if (dataEngineWrapper9 != null && (c583450Mnk12 = dataEngineWrapper9.LIZJ) != null) {
            lLJIIJJI = c583450Mnk12.LJIIJJI();
        } else {
            lLJIIJJI = null;
        }
        long jLongValue9 = 0;
        if (numLJJIIJ != null && numLJJIIJ.intValue() == 1) {
            if (lLJIIJJI != null) {
                jLongValue = lLJIIJJI.longValue();
            } else {
                jLongValue = 0;
            }
            if (lLJIJI != null) {
                jLongValue2 = lLJIJI.longValue();
            } else {
                jLongValue2 = 0;
            }
            jSONObject3.put("first_screen_duration", jLongValue - jLongValue2);
            DataEngineWrapper dataEngineWrapper10 = this.b1;
            if (dataEngineWrapper10 != null && (c583450Mnk11 = dataEngineWrapper10.LIZJ) != null && (lLJJIJIIJIL = c583450Mnk11.LJJIJIIJIL()) != null) {
                jLongValue3 = lLJJIJIIJIL.longValue();
            } else {
                jLongValue3 = 0;
            }
            DataEngineWrapper dataEngineWrapper11 = this.b1;
            if (dataEngineWrapper11 != null && (c583450Mnk10 = dataEngineWrapper11.LIZJ) != null && (lLJJIJIIJI = c583450Mnk10.LJJIJIIJI()) != null) {
                jLongValue4 = lLJJIJIIJI.longValue();
            } else {
                jLongValue4 = 0;
            }
            long j = jLongValue4 - jLongValue3;
            if (j > 0) {
                jSONObject3.put("prepare_cached_data_duration", j);
            }
            DataEngineWrapper dataEngineWrapper12 = this.b1;
            if (dataEngineWrapper12 != null && (c583450Mnk9 = dataEngineWrapper12.LIZJ) != null && (lLJJIJ = c583450Mnk9.LJJIJ()) != null) {
                jLongValue5 = lLJJIJ.longValue();
            } else {
                jLongValue5 = 0;
            }
            DataEngineWrapper dataEngineWrapper13 = this.b1;
            if (dataEngineWrapper13 != null && (c583450Mnk8 = dataEngineWrapper13.LIZJ) != null && (lLJJIIZI2 = c583450Mnk8.LJJIIZI()) != null) {
                jLongValue6 = lLJJIIZI2.longValue();
            } else {
                jLongValue6 = 0;
            }
            long j2 = jLongValue6 - jLongValue5;
            if (j2 > 0) {
                jSONObject3.put("straight_out_duration", j2);
            }
            DataEngineWrapper dataEngineWrapper14 = this.b1;
            if (dataEngineWrapper14 != null && (c583450Mnk7 = dataEngineWrapper14.LIZJ) != null && (lLJJIJL = c583450Mnk7.LJJIJL()) != null) {
                jLongValue7 = lLJJIJL.longValue();
            } else {
                jLongValue7 = 0;
            }
            DataEngineWrapper dataEngineWrapper15 = this.b1;
            if (dataEngineWrapper15 != null && (c583450Mnk6 = dataEngineWrapper15.LIZJ) != null && (lLJJIJIL = c583450Mnk6.LJJIJIL()) != null) {
                jLongValue8 = lLJJIJIL.longValue();
            } else {
                jLongValue8 = 0;
            }
            long j3 = jLongValue8 - jLongValue7;
            if (j3 > 0) {
                jSONObject3.put("prepare_first_screen_data_duration", j3);
            }
            DataEngineWrapper dataEngineWrapper16 = this.b1;
            if (dataEngineWrapper16 != null && (c583450Mnk5 = dataEngineWrapper16.LIZJ) != null) {
                numLJJIIJZLJL = c583450Mnk5.LJJIIJZLJL();
            } else {
                numLJJIIJZLJL = null;
            }
            jSONObject3.put("straight_out_header_card_type", numLJJIIJZLJL);
            DataEngineWrapper dataEngineWrapper17 = this.b1;
            if (dataEngineWrapper17 != null && (c583450Mnk4 = dataEngineWrapper17.LIZJ) != null) {
                numLIZLLL = c583450Mnk4.LIZLLL();
            } else {
                numLIZLLL = null;
            }
            jSONObject3.put("first_screen_header_card_type", numLIZLLL);
        }
        DataEngineWrapper dataEngineWrapper18 = this.b1;
        if (dataEngineWrapper18 != null && (metrics = dataEngineWrapper18.LJIILL) != null) {
            Long waitingDuration = metrics.getWaitingDuration();
            if (waitingDuration != null) {
                jSONObject3.put("network_task_waiting_duration", waitingDuration.longValue());
            }
            jSONObject3.put("network_task_cookie_attached", metrics.isCookieAttached());
        }
        IECNativeHomeHost iECNativeHomeHost2 = this.V0;
        if (iECNativeHomeHost2 != null && (queryMap3 = iECNativeHomeHost2.getQueryMap()) != null) {
            obj = queryMap3.get("is_mall_multi_tab");
        } else {
            obj = null;
        }
        jSONObject3.put("is_mall_multi_tab", obj);
        DataEngineWrapper dataEngineWrapper19 = this.b1;
        if (dataEngineWrapper19 != null && (c583450Mnk3 = dataEngineWrapper19.LIZJ) != null) {
            numLJI = c583450Mnk3.LJI();
        } else {
            numLJI = null;
        }
        jSONObject3.putOpt("gyl_num_of_first_screen", numLJI);
        Boolean bool = this.p;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i3 = 1;
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            i3 = 0;
        } else if (bool == null) {
            i3 = -1;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        jSONObject3.putOpt("preload_lynx_view_task_status", Integer.valueOf(i3));
        DataEngineWrapper dataEngineWrapper20 = this.b1;
        if (dataEngineWrapper20 != null && (c583450Mnk2 = dataEngineWrapper20.LIZJ) != null && (c583450MnkLIZ = C583450Mnk.LIZ(c583450Mnk2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -671088641, -1, -17, 805306367)) != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c583450MnkLIZ)) != null) {
            ECHybridGsonUtilKt.LIZ(jSONObject, ECHybridGsonUtilKt.toJSONString(this.V1));
            ECHybridGsonUtilKt.LIZ(jSONObject, ECHybridGsonUtilKt.toJSONString(this.b2));
        } else {
            jSONObject = null;
        }
        if (eCFMPLynxLoadResult != null) {
            ECMFTopBarComponent eCMFTopBarComponent = this.d.d;
            if (eCMFTopBarComponent != null) {
                C587150Mti record = eCMFTopBarComponent.o;
                Intrinsics.checkNotNullParameter(record, "record");
                ECFMPLynxLoadResult.LIZ(eCFMPLynxLoadResult.LJII, record);
                if (jSONObject != null) {
                    jSONObject.put("t_top_bar_load", eCMFTopBarComponent.n);
                    jSONObject.put("t_top_bar_create_view", eCMFTopBarComponent.f7188m);
                    jSONObject.put("count_total", eCFMPLynxLoadResult.LIZIZ);
                    jSONObject.put("count_succ", eCFMPLynxLoadResult.LIZJ);
                    jSONObject.put("count_fail", eCFMPLynxLoadResult.LIZLLL);
                    jSONObject.put("t_all_lynx_card_load", eCFMPLynxLoadResult.LJ);
                    jSONObject.put("t_all_lynx_card_create_view", eCFMPLynxLoadResult.LJFF);
                }
                C587150Mti c587150Mti = eCFMPLynxLoadResult.LJI;
                jSONObject3.putOpt("header_use_cache", Integer.valueOf(c587150Mti.LIZJ + (c587150Mti.LIZLLL * 10) + (c587150Mti.LIZ * 100) + (c587150Mti.LIZIZ * 1000)));
                jSONObject3.putOpt("decode_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZLLL));
                jSONObject3.putOpt("kit_view_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZ));
                jSONObject3.putOpt("render_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZIZ));
                jSONObject3.putOpt("gecko_ues_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZJ));
                jSONObject3.putOpt("straight_out_trans_data_time", Long.valueOf(this.K4));
                jSONObject3.putOpt("straight_out_native_alter_time", Long.valueOf(this.L4));
                jSONObject3.putOpt("data_from_net_trans_time", Long.valueOf(this.M4));
            } else {
                if (jSONObject != null) {
                    jSONObject.put("count_total", eCFMPLynxLoadResult.LIZIZ);
                    jSONObject.put("count_succ", eCFMPLynxLoadResult.LIZJ);
                    jSONObject.put("count_fail", eCFMPLynxLoadResult.LIZLLL);
                    jSONObject.put("t_all_lynx_card_load", eCFMPLynxLoadResult.LJ);
                    jSONObject.put("t_all_lynx_card_create_view", eCFMPLynxLoadResult.LJFF);
                }
                C587150Mti c587150Mti2 = eCFMPLynxLoadResult.LJI;
                jSONObject3.putOpt("header_use_cache", Integer.valueOf(c587150Mti2.LIZJ + (c587150Mti2.LIZLLL * 10) + (c587150Mti2.LIZ * 100) + (c587150Mti2.LIZIZ * 1000)));
                jSONObject3.putOpt("decode_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZLLL));
                jSONObject3.putOpt("kit_view_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZ));
                jSONObject3.putOpt("render_use_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZIZ));
                jSONObject3.putOpt("gecko_ues_cache", Integer.valueOf(eCFMPLynxLoadResult.LJII.LIZJ));
                jSONObject3.putOpt("straight_out_trans_data_time", Long.valueOf(this.K4));
                jSONObject3.putOpt("straight_out_native_alter_time", Long.valueOf(this.L4));
                jSONObject3.putOpt("data_from_net_trans_time", Long.valueOf(this.M4));
            }
        }
        C591460N1p c591460N1p = this.c.LJJIII;
        if (c591460N1p != null) {
            jSONObject3.putOpt("native_open_dialog_result_code", Integer.valueOf(c591460N1p.LJIIIIZZ.LIZ));
            jSONObject3.putOpt("native_open_dialog_result_message", c591460N1p.LJIIIIZZ.LIZIZ);
            long j4 = c591460N1p.LJI.LIZLLL;
            if (j4 > 0 && jSONObject != null) {
                jSONObject.putOpt("t_handle_dialog_start", Long.valueOf(j4));
            }
            long j5 = c591460N1p.LJI.LJ;
            if (j5 > 0 && jSONObject != null) {
                jSONObject.putOpt("t_before_load_dialog", Long.valueOf(j5));
            }
            long j6 = c591460N1p.LJI.LJFF;
            if (j6 > 0 && jSONObject != null) {
                jSONObject.putOpt("t_load_dialog_success", Long.valueOf(j6));
            }
        }
        IECMallHostService iECMallHostServiceLJIIIZ2 = ECMallHostService.LJIIIZ();
        if (iECMallHostServiceLJIIIZ2 != null && (mapLJ = iECMallHostServiceLJIIIZ2.LJ()) != null) {
            for (String str4 : mapLJ.keySet()) {
                jSONObject3.putOpt(str4, mapLJ.get(str4));
            }
            Object obj2 = mapLJ.get("t_app_attach_base_context_begin");
            if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                if (lLJIIJJI != null) {
                    jLongValue9 = lLJIIJJI.longValue();
                }
                jSONObject3.putOpt("landing_first_screen_duration", Long.valueOf(jLongValue9 - l.longValue()));
                DataEngineWrapper dataEngineWrapper21 = this.b1;
                if (dataEngineWrapper21 != null && (c583450Mnk = dataEngineWrapper21.LIZJ) != null && (lLJJIIZI = c583450Mnk.LJJIIZI()) != null) {
                    jSONObject3.putOpt("landing_straight_out_duration", Long.valueOf(lLJJIIZI.longValue() - l.longValue()));
                }
            }
        }
        jSONObject3.put("detail", jSONObject);
        IECNativeHomeHost iECNativeHomeHost3 = this.V0;
        if (iECNativeHomeHost3 != null && (queryMap2 = iECNativeHomeHost3.getQueryMap()) != null && Intrinsics.areEqual(queryMap2.get("native_open_7_popup_page"), (Object) 1)) {
            str = "half_page_lazy";
        } else {
            IECNativeHomeHost iECNativeHomeHost4 = this.V0;
            if (iECNativeHomeHost4 != null && (queryMap = iECNativeHomeHost4.getQueryMap()) != null && Intrinsics.areEqual(queryMap.get("native_open_full_popup_page"), (Object) 1)) {
                str = "full_screen_lazy";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
        }
        jSONObject3.put("mall_load_type", str);
        DataEngineWrapper dataEngineWrapper22 = this.b1;
        if (dataEngineWrapper22 != null && (eCHybridDataEngine = dataEngineWrapper22.LIZ) != null) {
            boolValueOf = Boolean.valueOf(eCHybridDataEngine.LJII);
        } else {
            boolValueOf = null;
        }
        jSONObject3.putOpt("is_config_load_from_keva", boolValueOf);
        if (this.c.LJIJI()) {
            jSONObject3.put("tab_id", this.c.LJIIZILJ());
        }
        C589050Mwm c589050Mwm = C589050Mwm.LIZ;
        IECNativeHomeArgument iECNativeHomeArgumentMV4 = MV();
        if (iECNativeHomeArgumentMV4 != null) {
            reportSlardar = iECNativeHomeArgumentMV4.getReportSlardar();
        }
        C589050Mwm.LIZIZ(c589050Mwm, jSONObject3, reportSlardar, true, 8);
    }

    @Override // X.InterfaceC586110Ms2
    public final void CD(int i, int i2, String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        ECMFTopBarComponent eCMFTopBarComponent = this.d.d;
        if (eCMFTopBarComponent != null && eCMFTopBarComponent.r && i - i2 > 0) {
            eCMFTopBarComponent.LJIILLIIL().LIZIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void sd(String eventName, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, OV(), map, false, z));
    }

    public final void BV(String str, Throwable th, Function1 function1) throws JSONException {
        if (!isAdded()) {
            return;
        }
        if (!this.P2) {
            ((ArrayList) this.V2).add(new C582270Mlq(str, null, th, function1, 2));
            return;
        }
        AV(function1, str, th);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC586110Ms2
    public final View af(String str, String str2, String str3) {
        InterfaceC582760Mmd interfaceC582760MmdLIZLLL;
        ECMFTopBarComponent eCMFTopBarComponent;
        boolean z;
        AnchorPendantManager anchorPendantManager;
        AnchorPendant next;
        View view;
        LynxView lynxView;
        LynxView lynxView2;
        View viewFindViewByName;
        boolean z2;
        if (str != null) {
            boolean z3 = false;
            switch (str.hashCode()) {
                case -1928986619:
                    if (str.equals("popupLayer")) {
                        if (str3.length() == 0) {
                            z3 = true;
                        }
                        if (!z3) {
                            ECLynxCard eCLynxCard = this.C1;
                            if (eCLynxCard != null) {
                                return eCLynxCard.tryFindElementByName(str3);
                            }
                        } else {
                            ECLynxCard eCLynxCard2 = this.C1;
                            if (eCLynxCard2 != null) {
                                return eCLynxCard2.kitRealView();
                            }
                        }
                    }
                    break;
                case -1206962089:
                    if (!str.equals("multiTabs") || (interfaceC582760MmdLIZLLL = this.c.LIZLLL()) == null) {
                        return null;
                    }
                    return interfaceC582760MmdLIZLLL.LLZZ(str2);
                case -868071810:
                    if (!str.equals("topBar") || (eCMFTopBarComponent = this.d.d) == null || !Intrinsics.areEqual(str, "topBar")) {
                        return null;
                    }
                    if (str3.length() == 0) {
                        z3 = true;
                    }
                    if (!z3) {
                        ECLynxCard eCLynxCard3 = eCMFTopBarComponent.b;
                        if (eCLynxCard3 == null) {
                            return null;
                        }
                        return eCLynxCard3.tryFindElementByName(str3);
                    }
                    ECLynxCard eCLynxCard4 = eCMFTopBarComponent.b;
                    if (eCLynxCard4 == null) {
                        return null;
                    }
                    return eCLynxCard4.kitRealView();
                case -682595428:
                    if (str.equals("pendant")) {
                        try {
                            if (str3.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z && (anchorPendantManager = this.u4) != null) {
                                Iterator<AnchorPendant> it = anchorPendantManager.i.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        View view2 = next.g.LIZJ;
                                        if (view2 instanceof LynxView) {
                                            lynxView2 = (LynxView) view2;
                                        } else {
                                            lynxView2 = null;
                                        }
                                        if (lynxView2 != null) {
                                            viewFindViewByName = lynxView2.findViewByName(str3);
                                        } else {
                                            viewFindViewByName = null;
                                        }
                                        if (viewFindViewByName != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                AnchorPendant anchorPendant = next;
                                if (anchorPendant != null && (view = anchorPendant.g.LIZJ) != null) {
                                    if (view instanceof LynxView) {
                                        lynxView = (LynxView) view;
                                    } else {
                                        lynxView = null;
                                    }
                                    if (lynxView != null) {
                                        View viewFindViewByName2 = lynxView.findViewByName(str3);
                                        if (viewFindViewByName2 != null) {
                                            return viewFindViewByName2;
                                        }
                                    }
                                }
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ecm", "getTargetView", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return null;
                        }
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper r1 = r7.b1
            if (r1 == 0) goto L14
            r0 = 115(0x73, float:1.61E-43)
            kotlin.jvm.internal.AFLambdaS368S0000000_14 r0 = kotlin.jvm.internal.AFLambdaS368S0000000_14.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS368S0000000_14 r0 = (kotlin.jvm.internal.AFLambdaS368S0000000_14) r0
            r1.LJIIZILJ(r0)
        L14:
            X.0MmO r0 = r7.d
            r0.LIZJ(r8, r9, r10)
            kotlin.Lazy r0 = r7.m5
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3c
            r5 = 2131571774(0x7f0d343e, float:1.876924E38)
        L2a:
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            r6 = 0
            if (r0 == 0) goto L3a
            com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService r3 = r0.getHybridECSdkService()
        L37:
            if (r3 == 0) goto L4e
            goto L40
        L3a:
            r3 = r6
            goto L37
        L3c:
            r5 = 2131571773(0x7f0d343d, float:1.8769238E38)
            goto L2a
        L40:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L64
            android.view.View r2 = r3.LJ(r1, r5)     // Catch: java.lang.Exception -> L64
            goto L4f
        L4e:
            r2 = r6
        L4f:
            if (r2 != 0) goto L74
            if (r3 == 0) goto L73
            android.content.Context r1 = r7.requireContext()     // Catch: java.lang.Exception -> L61
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L61
            android.view.View r6 = r3.LIZLLL(r1, r5, r9)     // Catch: java.lang.Exception -> L61
            goto L73
        L61:
            r4 = move-exception
            r6 = r2
            goto L65
        L64:
            r4 = move-exception
        L65:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.ho.ecm"
            java.lang.String r0 = "getMallInflateView"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L73:
            r2 = r6
        L74:
            if (r2 != 0) goto L80
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r8, r5, r9, r0)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L80:
            X.0MmO r0 = r7.d
            r0.LJIIJJI(r8, r9, r10, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AV(kotlin.jvm.functions.Function1 r11, java.lang.String r12, java.lang.Throwable r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.ECMallFragment.AV(kotlin.jvm.functions.Function1, java.lang.String, java.lang.Throwable):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final void lW(boolean z, boolean z2, boolean z3) throws JSONException {
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ;
        C586590Mso c586590Mso;
        long jUptimeMillis;
        boolean z4;
        ECMallFeed eCMallFeed;
        synchronized (this.j) {
        }
        this.b5 = z2;
        this.c5 = z3;
        IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
        ?? r13 = 0;
        boolean z5 = z;
        if (iECNativeHomeArgumentMV != null && iECNativeHomeArgumentMV.getEnableCorrectShowReport() && (eCMallFeed = this.e) != null) {
            ECHybridListEngine eCHybridListEngine = eCMallFeed.LJJIL;
            if (eCHybridListEngine != null) {
                eCHybridListEngine.LJ.setCurrentListOnScreen(z5);
            }
            if (z5) {
                eCMallFeed.LJJLIIIJJIZ();
            }
        }
        ECLynxCard eCLynxCard = this.C1;
        if (eCLynxCard != null) {
            String pageSource = ECLynxCard.Companion.getPageSource("page", z2, z3);
            int i = this.p2;
            InterfaceC586400MsV interfaceC586400MsV = this.i5;
            if (interfaceC586400MsV != null && interfaceC586400MsV.LIZ()) {
                z4 = true;
            } else {
                z4 = false;
            }
            ECLynxCard.LJII(eCLynxCard, z5, "page", pageSource, false, false, false, i, z4, 56);
        }
        this.d.LJI(z5, z2, z3);
        ECHybridListEngine eCHybridListEngine2 = this.P0;
        if (eCHybridListEngine2 != null) {
            eCHybridListEngine2.onPageVisibleChange(z5, "page", z2, z3);
        }
        ECLynxCard eCLynxCard2 = this.H1;
        ?? r10 = z5;
        if (eCLynxCard2 != null) {
            String pageSource2 = ECLynxCard.Companion.getPageSource("page", z2, z3);
            boolean z6 = z5 ? 1 : 0;
            r13 = 0;
            ECLynxCard.LJII(eCLynxCard2, z6, "page", pageSource2, false, false, false, 0, false, 248);
            r10 = z6;
        }
        this.r4 = r10;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL()) {
            if (r10 != 0) {
                this.V3 = SystemClock.uptimeMillis();
            } else {
                Pair[] pairArr = new Pair[2];
                pairArr[r13] = TuplesKt.to("eventName", "ecom_stay_time");
                if (this.V3 != -1) {
                    jUptimeMillis = SystemClock.uptimeMillis() - this.V3;
                } else {
                    jUptimeMillis = 0;
                }
                pairArr[1] = TuplesKt.to("params", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(jUptimeMillis))));
                wW(MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        ECMallFeed eCMallFeed2 = this.e;
        if (eCMallFeed2 != null && (c586590Mso = eCMallFeed2.LJJLIIIIJ) != 0) {
            c586590Mso.LIZ(r10);
        }
        ECMallFeed eCMallFeed3 = this.e;
        if (eCMallFeed3 != 0) {
            eCMallFeed3.LJJIIZI(r10);
        }
        AnchorPendantManager anchorPendantManager = this.u4;
        if (anchorPendantManager != null) {
            AnchorPendantManager.LJIIIIZZ(anchorPendantManager, r10, ECLynxCard.Companion.getPageSource("page", z2, z3));
        }
        if (this.r4 && !this.n && this.o) {
            uW();
            this.o = r13;
        }
        InterfaceC582490MmC interfaceC582490MmCNV = NV();
        if (interfaceC582490MmCNV != 0) {
            interfaceC582490MmCNV.LJIIIIZZ(r10);
        }
        C582540MmH c582540MmH = this.l;
        if (c582540MmH.LIZIZ && (iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ()) != null) {
            String str = c582540MmH.LIZ;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("visible", Integer.valueOf((int) r10));
            jsonObject.addProperty("source", "page");
            iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jsonObject, null, null, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$1] */
    public final void zV(List list, final Function1 function1, boolean z) {
        boolean z2;
        DataEngineWrapper dataEngineWrapper;
        C583970Moa c583970Moa;
        C583970Moa c583970Moa2;
        DataEngineWrapper dataEngineWrapper2;
        IHybridHostABService hostAB;
        Object value;
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFragment#firstScreenFetch()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        HybridAppInfoService.INSTANCE.getClass();
        Integer numValueOf = Integer.valueOf(HybridAppInfoService.LJIIJJI() ? 1 : 0);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("na_mall_api_dispatch_opt", numValueOf)) != 0) {
            numValueOf = value;
        }
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Key : ");
        sb2.append("na_mall_api_dispatch_opt");
        sb2.append(", Value: ");
        sb2.append(numValueOf);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb2));
        int iIntValue = numValueOf.intValue();
        if (iIntValue > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.x2) {
            function1.invoke(Boolean.TRUE);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ECMallFragment#firstScreenFetch@");
            sb3.append(hashCode());
            sb3.append(", return because is requesting");
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb3));
            return;
        }
        this.x2 = true;
        if (((Number) this.B5.getValue()).longValue() > 0) {
            this.u2.postDelayed(this.C5, ((Number) this.B5.getValue()).longValue());
        }
        DataEngineWrapper dataEngineWrapper3 = this.b1;
        if (dataEngineWrapper3 != null) {
            dataEngineWrapper3.onNetStart(System.currentTimeMillis());
        }
        DataEngineWrapper dataEngineWrapper4 = this.b1;
        if ((dataEngineWrapper4 == null || !dataEngineWrapper4.LJIILLIIL) && (dataEngineWrapper = this.b1) != null) {
            dataEngineWrapper.LJJJJ();
        }
        if (this.m4 && (dataEngineWrapper2 = this.b1) != null) {
            dataEngineWrapper2.LJJJIL();
        }
        DataEngineWrapper dataEngineWrapper5 = this.b1;
        if (dataEngineWrapper5 == null || (c583970Moa = dataEngineWrapper5.LJIJJ) == null) {
            c583970Moa = new C583970Moa();
        }
        this.G4 = c583970Moa;
        DataEngineWrapper dataEngineWrapper6 = this.b1;
        if (dataEngineWrapper6 != null) {
            c583970Moa2 = dataEngineWrapper6.LJIJJ;
        } else {
            c583970Moa2 = null;
        }
        boolean z3 = !Intrinsics.areEqual(c583970Moa, c583970Moa2);
        this.E4 = null;
        HomepageChunkedCallback homepageChunkedCallback = new HomepageChunkedCallback(new C584030Mog(new Function0<HomePageDTO>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HomePageDTO invoke() {
                return this.this$0.C4;
            }
        }, new ECMallFragment$firstScreenFetch$2(this), z3, this.b1, new ALambdaS845S0100000_14(this, 259), new Function4<String, ECHybridNetworkVO, String, HomePageDTO, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, ECHybridNetworkVO eCHybridNetworkVO, String str2, HomePageDTO homePageDTO) throws JSONException {
                String apiKey = str;
                String chunkResult = str2;
                HomePageDTO chunkedData = homePageDTO;
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                Intrinsics.checkNotNullParameter(chunkResult, "chunkResult");
                Intrinsics.checkNotNullParameter(chunkedData, "chunkedData");
                this.this$0.D4 = true;
                ECMallFragment eCMallFragment = this.this$0;
                eCMallFragment.H2 = true;
                eCMallFragment.E4 = chunkedData;
                this.this$0.EV(apiKey, chunkResult, eCHybridNetworkVO, function1, "");
                return Unit.INSTANCE;
            }
        }, new ALambdaS84S0110000_14(this, z3, 1), new ALambdaS634S0200000_14(this, (ECMallFragment) function1, (Function1<? super Boolean, Unit>) 2), new ALambdaS898S0100000_14(this, 242)));
        c583970Moa.LIZ(homepageChunkedCallback);
        this.F4 = homepageChunkedCallback;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ECMallFragment#firstScreenFetch@");
        sb4.append(hashCode());
        sb4.append(", start prefetch, shouldNotifyHomepageChunkedDataProcessor = ");
        sb4.append(z3);
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb4));
        ECHybridDataEngine eCHybridDataEngine = this.g1;
        if (eCHybridDataEngine != null) {
            C583280MnT c583280MnT = new C583280MnT(z, this, z3, c583970Moa, z2, function1, iIntValue);
            Lazy<Boolean> lazy2 = ECHybridDataEngine.LJIJ;
            eCHybridDataEngine.LJIILJJIL(list, c583280MnT, false, null);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final Pair<Boolean, String> LLLZIL(String name, Object bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        IBDXBridgeContext iBDXBridgeContext;
        C0N07 c0n07;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(bridgeContext instanceof IBDXBridgeContext) || (iBDXBridgeContext = (IBDXBridgeContext) bridgeContext) == null) {
            return null;
        }
        C582480MmB c582480MmB = this.h;
        c582480MmB.getClass();
        C584940Mq9 c584940Mq9 = c582480MmB.LIZIZ;
        IDLXBridgeMethod iDLXBridgeMethod = c582480MmB.LIZ.get(name);
        if (iDLXBridgeMethod instanceof C0N07) {
            c0n07 = (C0N07) iDLXBridgeMethod;
        } else {
            c0n07 = null;
        }
        if (c584940Mq9 == null || c0n07 == null) {
            return null;
        }
        return c0n07.LJ(c584940Mq9, iBDXBridgeContext, params, result);
    }

    @Override // X.InterfaceC586110Ms2
    public final void qu(String enterFrom, String enterMethod, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        FragmentActivity fragmentActivityRequireActivity;
        String strLJIIJJI;
        String strLJIIJJI2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C591760N2t c591760N2t = C591760N2t.LIZIZ;
        if (c591760N2t.getIHybridHostUserService().isLogin()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || (fragmentActivityRequireActivity = parentFragment.requireActivity()) == null) {
            return;
        }
        IHybridHostUserService iHybridHostUserService = c591760N2t.getIHybridHostUserService();
        Bundle bundle = new Bundle();
        String str = this.u5;
        if (str != null && (strLJIIJJI2 = C589700Mxp.LJIIJJI(str)) != null) {
            bundle.putString("themeId", strLJIIJJI2);
        }
        String str2 = this.v5;
        if (str2 != null && (strLJIIJJI = C589700Mxp.LJIIJJI(str2)) != null) {
            bundle.putString("loginDesc", strLJIIJJI);
        }
        iHybridHostUserService.LJ(fragmentActivityRequireActivity, enterFrom, enterMethod, bundle, new ALambdaS845S0100000_14(function0, (Function0<Unit>) 256), new ALambdaS888S0100000_4((Function1) function1, 75));
    }

    @Override // X.InterfaceC586110Ms2
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.LJJLIIIIJ(trackLabel, list, l, str, jSONObject);
        }
    }

    public final void vW(List<String> list, final boolean z, final boolean z2, Map<String, ? extends Object> map, final Function1<? super Boolean, Unit> function1) throws JSONException {
        Map linkedHashMap;
        long pageCardDynamicParamTimeout;
        Set<String> setKeySet;
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null) {
            linkedHashMap = eCMallFeed.LJI(eCMallFeed.LJJJ, eCMallFeed.LJJJI, eCMallFeed.LJJJJJ, null, eCMallFeed.LJJJJJL);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (Object obj : setKeySet) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    linkedHashMap.put(obj, obj2);
                }
            }
        }
        ECHybridDataEngine eCHybridDataEngine = this.g1;
        if (eCHybridDataEngine != null) {
            C588060MvB c588060MvB = this.c.LJJIJIIJI;
            IECNativeHomeArgument iECNativeHomeArgumentMV = MV();
            if (iECNativeHomeArgumentMV != null) {
                pageCardDynamicParamTimeout = iECNativeHomeArgumentMV.getPageCardDynamicParamTimeout();
            } else {
                pageCardDynamicParamTimeout = 200;
            }
            DataEngineExtKt.LIZ(eCHybridDataEngine, c588060MvB, linkedHashMap, pageCardDynamicParamTimeout, list, null, new ECHybridNetworkTask.Callback() { // from class: X.0MmN
                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z3) {
                    C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z3) {
                    C582800Mmh.LIZJ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z3) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (!this.LIZ.isAdded()) {
                        return;
                    }
                    if (Intrinsics.areEqual(apiKey, this.LIZ.k)) {
                        this.LIZ.getClass();
                        this.LIZ.showErrorView();
                        function1.invoke(Boolean.FALSE);
                        this.LIZ.FW();
                    }
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh api ");
                    sb.append(apiKey);
                    sb.append(" , message is ");
                    sb.append(t2.getMessage());
                    ECMallLogUtil.LIZIZ(c588560Mvz, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z3) {
                    ECHybridListEngine eCHybridListEngine;
                    ECHybridRecyclerView recyclerView;
                    ECMallFragment eCMallFragment;
                    ECMallFeed eCMallFeed2;
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    if (!this.LIZ.isAdded()) {
                        return;
                    }
                    try {
                        this.LIZ.fW(requestVO, apiKey, result, true);
                        if (z && (eCMallFeed2 = (eCMallFragment = this.LIZ).e) != null) {
                            if (eCMallFeed2.LJIILL == null) {
                                eCMallFeed2.LJIILL = new C582420Mm5(eCMallFragment);
                            }
                            eCMallFeed2.LJJJJLI(false);
                        }
                        if (z2 && (eCHybridListEngine = this.LIZ.P0) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                            recyclerView.LJJJLZIJ();
                        }
                        AnchorPendantManager anchorPendantManager = this.LIZ.u4;
                        if (anchorPendantManager != null) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (AnchorPendant anchorPendant : anchorPendantManager.i) {
                                if (!anchorPendant.g.LJ) {
                                    anchorPendantManager.LJ(anchorPendant);
                                    linkedHashSet.add(anchorPendant);
                                }
                            }
                            anchorPendantManager.i.removeAll(linkedHashSet);
                            anchorPendantManager.LJIIL();
                        }
                        if (Intrinsics.areEqual(apiKey, this.LIZ.k)) {
                            function1.invoke(Boolean.TRUE);
                            this.LIZ.FW();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ECMallFragment$refreshMethod$2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        LJ(apiKey, th, requestVO, false);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void CV(String str, String str2, ECHybridNetworkVO eCHybridNetworkVO, Function1<? super Boolean, Unit> function1, String str3) throws JSONException {
        IHybridHostABService hostAB;
        Object value;
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "first screen fetch on success ");
        if (!isAdded()) {
            return;
        }
        Integer num = 0;
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_immerse_opt", num)) != 0) {
            num = value;
        }
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_immerse_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        boolean zIsEmpty = true;
        if (num.intValue() == 1) {
            if (this.M == null) {
                zIsEmpty = false;
            }
        } else {
            String strIV = IV();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strLIZ = C583750MoE.LIZ(contextRequireContext, strIV);
            IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService2 != null && iHybridHostServiceObtainECHostService2.forbidMallLoadInAbSchema()) {
                zIsEmpty = true ^ TextUtils.isEmpty(strLIZ);
            }
        }
        if (hW() && TextUtils.isEmpty(str3) && zIsEmpty) {
            return;
        }
        try {
            fW(eCHybridNetworkVO, str, str2, false);
            ECMallFeed eCMallFeed = this.e;
            if (eCMallFeed != null) {
                eCMallFeed.LJIJ.postDelayed(new RunnableC582700MmX(eCMallFeed), 5000L);
            }
            if (Intrinsics.areEqual(str, this.k)) {
                function1.invoke(Boolean.TRUE);
                FW();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ecm", "firscrfetosuc5", "java/lang/Throwable", ProfileManager.VERSION);
            AV(function1, str, th);
        }
    }

    public final void EV(String str, String str2, ECHybridNetworkVO eCHybridNetworkVO, Function1<? super Boolean, Unit> function1, String str3) throws JSONException {
        ECHybridListEngine eCHybridListEngine;
        MallDrainageOpt mallDrainageOpt;
        C582740Mmb c582740Mmb = C582740Mmb.LIZ;
        String tag = OV();
        c582740Mmb.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        ConcurrentHashMap<String, InterfaceC594220NCf> concurrentHashMap = C582740Mmb.LIZIZ;
        if (concurrentHashMap.containsKey(tag)) {
            concurrentHashMap.remove(tag);
        }
        if (!isAdded()) {
            return;
        }
        ECHybridListEngine eCHybridListEngine2 = this.P0;
        if (eCHybridListEngine2 != null && (mallDrainageOpt = (MallDrainageOpt) this.S.getValue()) != null && Intrinsics.areEqual(mallDrainageOpt.LIZIZ, ProfileManager.VERSION)) {
            mallDrainageOpt.LIZ(eCHybridListEngine2);
        }
        if (Intrinsics.areEqual(str, this.k) && ((eCHybridListEngine = this.P0) == null || eCHybridListEngine.getData() == null || this.E5)) {
            HybridAppInfoService.INSTANCE.getClass();
            if (HybridAppInfoService.LJIIJJI() && ECMallConfigs.INSTANCE.getLegouPrefetchFlowOptEnable() && Intrinsics.areEqual(str2, this.Q)) {
                DataEngineWrapper dataEngineWrapper = this.b1;
                if (dataEngineWrapper != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (dataEngineWrapper.LIZJ.LJIIIIZZ() == null) {
                        dataEngineWrapper.LIZJ = C583450Mnk.LIZ(dataEngineWrapper.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(jCurrentTimeMillis), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -4194305, -1, -1, 1073741823);
                    }
                }
            } else {
                DataEngineWrapper dataEngineWrapper2 = this.b1;
                if (dataEngineWrapper2 != null) {
                    dataEngineWrapper2.onNetEnd(System.currentTimeMillis());
                }
            }
        }
        if (!this.P2) {
            ((ArrayList) this.V2).add(new C582270Mlq(str, str2, null, function1, 4));
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "init gecko not finish yet, holding first screen data");
            return;
        }
        CV(str, str2, eCHybridNetworkVO, function1, str3);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
    public final void uk(Map<String, ? extends Object> reportExtraParams, boolean z, boolean z2, boolean z3, boolean z4, final Function1<? super Boolean, Unit> function1) {
        Function1<? super Boolean, Unit> function12;
        int i;
        Intrinsics.checkNotNullParameter(reportExtraParams, "reportExtraParams");
        if (z3) {
            SmartRefreshLayout smartRefreshLayout = this.p1;
            if (smartRefreshLayout != null) {
                if (smartRefreshLayout.V2) {
                    i = 0;
                } else {
                    i = 400;
                }
                int i2 = smartRefreshLayout.f;
                float f = (smartRefreshLayout.P1 / 2.0f) + 0.5f;
                int i3 = smartRefreshLayout.v1;
                float f2 = f * i3 * 1.0f;
                if (i3 == 0) {
                    i3 = 1;
                }
                smartRefreshLayout.LJIIJJI(f2 / i3, i, i2, true);
            }
            function12 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$pageRequestRefresh$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    Function1<Boolean, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(Boolean.valueOf(zBooleanValue));
                    }
                    SmartRefreshLayout smartRefreshLayout2 = this.p1;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishRefresh();
                    }
                    return Unit.INSTANCE;
                }
            };
        } else {
            function12 = function1;
        }
        pW(null, false, z, z2, reportExtraParams, z4, function12);
    }

    @Override // X.C0N1J
    public final ECLynxCard Hp(ViewGroup viewGroup, String schema, String str, Map map, ViewGroup.LayoutParams layoutParams, IECLynxCardLifeCycle iECLynxCardLifeCycle, Map map2) {
        C590460Mz3 c590460Mz3;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ECLynxCard eCLynxCard = new ECLynxCard();
        Map<String, ? extends Object> globalProps = getGlobalProps();
        String str2 = null;
        if (iECLynxCardLifeCycle == null) {
            iECLynxCardLifeCycle = new C590460Mz3(str2, 3);
        }
        if ((iECLynxCardLifeCycle instanceof C590460Mz3) && (c590460Mz3 = (C590460Mz3) iECLynxCardLifeCycle) != null) {
            c590460Mz3.a = eCLynxCard;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Lifecycle lifecycle = getLifecycle();
        ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, lifecycle, viewGroup, ECMallGeckoResourceHelper.LIZ(schema));
        if (str == null) {
            str = "";
        }
        builder.initData(str);
        builder.pageName(this.c.LJIIJ());
        builder.pageLifecycle(getLifecycle());
        builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        builder.ecGlobalProps(globalProps);
        builder.addConsumerBehavior(gW(schema));
        builder.rootGlobalProps(this.c.LJIIIZ());
        builder.LJIJI = C589700Mxp.LJII();
        builder.LIZ(this.c.LJIJJLI());
        builder.ecLayoutParams(layoutParams);
        builder.lifecycle(iECLynxCardLifeCycle);
        builder.setLoadStrategy(KV(this));
        builder.ecBridgeMap(MallUtil.LIZ(eCLynxCard, map2));
        builder.sceneID(OV());
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(this.c.LJIIJ(), OV()));
        if (map != null) {
            builder.appendInitData(map);
        }
        eCLynxCard.load(builder.build());
        return eCLynxCard;
    }

    public final void pW(final List<String> list, final boolean z, final boolean z2, final boolean z3, final Map<String, ? extends Object> map, final boolean z4, final Function1<? super Boolean, Unit> function1) {
        CopyOnWriteArraySet<InterfaceC583220MnN> copyOnWriteArraySet;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        Intrinsics.checkNotNullParameter(this, "homepage");
        ECMallHomepageService eCMallHomepageServiceLIZ = C583200MnL.LIZ(this);
        if (eCMallHomepageServiceLIZ != null && (copyOnWriteArraySet = eCMallHomepageServiceLIZ.LJI) != null) {
            Iterator<InterfaceC583220MnN> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ(z);
            }
        }
        if (!this.P4 && this.T4) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            Lazy<String> lazy2 = ECMallHomepageService.LJIIIZ;
            C583200MnL.LIZIZ(this, z, true);
            return;
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "pageRequestRefresh");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.ue();
        }
        this.p4 = z4;
        ECMallFeed eCMallFeed = this.e;
        if (eCMallFeed != null && eCMallFeed.LJJJI > 0) {
            dW(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$pageRequestRefreshInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    String str;
                    DataEngineWrapper dataEngineWrapper;
                    final ECMallFragment eCMallFragment = this.this$0;
                    List<String> list2 = list;
                    final boolean z5 = z2;
                    final boolean z6 = z3;
                    Map<String, Object> map2 = map;
                    boolean z7 = z4;
                    final ALambdaS42S0210000_14 aLambdaS42S0210000_14 = new ALambdaS42S0210000_14((Function1) function1, (Function1<? super Boolean, Unit>) eCMallFragment, (ECMallFragment) z, true);
                    if (eCMallFragment.x2) {
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "refreshFetch, return");
                        aLambdaS42S0210000_14.invoke(Boolean.TRUE);
                    } else {
                        Lazy lazy5 = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                        ECMallLogUtil.LIZLLL(c588560Mvz, "refreshFetch start refresh fetch ");
                        C588210MvQ c588210MvQLIZ = eCMallFragment.c.LJJIJIIJI.LIZ();
                        if (c588210MvQLIZ != null) {
                            c588210MvQLIZ.onRefresh();
                        }
                        eCMallFragment.A4.LJJIIJZLJL();
                        ECMallFeed eCMallFeed2 = eCMallFragment.e;
                        List<String> refreshApiKeyList = null;
                        if (eCMallFeed2 != null) {
                            eCMallFeed2.LJLZ = true;
                            ECMallGulPrefetch eCMallGulPrefetchLJIIJJI = eCMallFeed2.LJIIJJI();
                            if (eCMallGulPrefetchLJIIJJI != null) {
                                eCMallGulPrefetchLJIIJJI.LIZ();
                            }
                            ECMallGulRefresh eCMallGulRefreshLJIIL = eCMallFeed2.LJIIL();
                            if (eCMallGulRefreshLJIIL != null) {
                                eCMallGulRefreshLJIIL.LIZIZ();
                            }
                            eCMallFeed2.LJZI = true;
                            C587040MtX c587040MtX = eCMallFeed2.LLIIL;
                            if (c587040MtX != null) {
                                c587040MtX.LJI = -1;
                                c587040MtX.LJII = false;
                                if (c587040MtX.LJIIIZ) {
                                    c587040MtX.LJIIIZ = false;
                                    c587040MtX.LJIIIIZZ = Integer.valueOf(BuildConfig.VERSION_CODE);
                                } else {
                                    c587040MtX.LJIIIIZZ = null;
                                }
                            }
                        }
                        eCMallFragment.x2 = true;
                        if (((Number) eCMallFragment.B5.getValue()).longValue() > 0) {
                            eCMallFragment.u2.postDelayed(eCMallFragment.C5, ((Number) eCMallFragment.B5.getValue()).longValue());
                        }
                        eCMallFragment.o5 = 0;
                        eCMallFragment.p2++;
                        DataEngineWrapper dataEngineWrapper2 = eCMallFragment.b1;
                        if (dataEngineWrapper2 != null) {
                            dataEngineWrapper2.LJJJJ();
                        }
                        ECMallFeed eCMallFeed3 = eCMallFragment.e;
                        if (eCMallFeed3 != null) {
                            eCMallFeed3.LJJJJJ();
                        }
                        final ArrayList arrayList = new ArrayList();
                        if (list2 == null || !Boolean.valueOf(!list2.isEmpty()).booleanValue()) {
                            ECHybridDataEngine eCHybridDataEngine = eCMallFragment.g1;
                            if (eCHybridDataEngine != null) {
                                refreshApiKeyList = eCHybridDataEngine.getRefreshApiKeyList();
                            }
                            Intrinsics.checkNotNull(refreshApiKeyList);
                            list2 = refreshApiKeyList;
                        }
                        arrayList.addAll(list2);
                        ECMFTopBarComponent eCMFTopBarComponent = eCMallFragment.d.d;
                        if (eCMFTopBarComponent != null) {
                            int i = eCMallFragment.p2;
                            IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = eCMFTopBarComponent.LJIILJJIL();
                            if ((iECNativeHomeArgumentLJIILJJIL == null || !iECNativeHomeArgumentLJIILJJIL.getMallUpdateSuggestWorldByLynxCard()) && i % eCMFTopBarComponent.k == 0) {
                                arrayList.add("suggest_words");
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("realRefreshFetch apikey is ");
                        sb.append(C589700Mxp.LJIIJ(arrayList));
                        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                        if (eCMallFragment.m4 && (dataEngineWrapper = eCMallFragment.b1) != null) {
                            dataEngineWrapper.LJJJIL();
                        }
                        if (!z7) {
                            ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0Mnb
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C586240MsF.LIZ(eCMallFragment.getPageInfo())) {
                                        final ECMallFragment eCMallFragment2 = eCMallFragment;
                                        TransmitHandler transmitHandler = eCMallFragment2.u2;
                                        final List<String> list3 = arrayList;
                                        final boolean z8 = z5;
                                        final boolean z9 = z6;
                                        final Function1<Boolean, Unit> function12 = aLambdaS42S0210000_14;
                                        transmitHandler.post(new Runnable() { // from class: X.0Mnc
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() throws JSONException {
                                                eCMallFragment2.vW(list3, z8, z9, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skip_reset_params", Boolean.TRUE)), function12);
                                            }
                                        });
                                        return;
                                    }
                                    final ECMallFragment eCMallFragment3 = eCMallFragment;
                                    TransmitHandler transmitHandler2 = eCMallFragment3.u2;
                                    final List<String> list4 = arrayList;
                                    final boolean z10 = z5;
                                    final boolean z11 = z6;
                                    final Function1<Boolean, Unit> function13 = aLambdaS42S0210000_14;
                                    transmitHandler2.post(new Runnable() { // from class: X.0Mnd
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws JSONException {
                                            eCMallFragment3.vW(list4, z10, z11, null, function13);
                                        }
                                    });
                                }
                            });
                        } else {
                            eCMallFragment.vW(arrayList, z5, z6, null, aLambdaS42S0210000_14);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("eventName", "page_view_refresh");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        linkedHashMap2.put("enter_type", LiveAudienceAvatarConfig.DEFAULT);
                        if (eCMallFragment.isDarkMode()) {
                            str = "dark";
                        } else {
                            str = "light";
                        }
                        linkedHashMap2.put("theme_style", str);
                        linkedHashMap2.put("page_version", 1);
                        if (map2 != null) {
                            linkedHashMap2.putAll(map2);
                        }
                        linkedHashMap.put("params", linkedHashMap2);
                        linkedHashMap.put("btm", "c0.d0");
                        eCMallFragment.wW(linkedHashMap);
                    }
                    return Unit.INSTANCE;
                }
            }, new ALambdaS79S0210000_14(this, (ECMallFragment) function1, (Function1<? super Boolean, Unit>) z, true));
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "negfeedback_hide_notification", OV(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("triggerBy", 1)), false, false));
        } else {
            dW(new ALambdaS79S0210000_14(this, (ECMallFragment) function1, (Function1<? super Boolean, Unit>) z, true), new ALambdaS79S0210000_14(this, (ECMallFragment) function1, (Function1<? super Boolean, Unit>) z, true));
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.LJJJJZ(tag, label, str, creativeId, str2, str3, str4, map);
        }
    }

    @Override // X.InterfaceC586110Ms2
    public final void f2(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0<Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        IECNativeHomeHost iECNativeHomeHost = this.V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.f2(z, bubbleComponentID, bubbleIcon, bubbleText, i, i2, i3, onSuccess, onFail);
        }
    }
}
