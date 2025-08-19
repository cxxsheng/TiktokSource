package com.bytedance.android.shopping.mall.feed;

import X.AbstractC586030Mru;
import X.AbstractC587510MuI;
import X.C02IH;
import X.C0FVW;
import X.C0N1J;
import X.C0N5Q;
import X.C0NFS;
import X.C2068807wp;
import X.C5643021u;
import X.C582430Mm6;
import X.C582480MmB;
import X.C583450Mnk;
import X.C583840MoN;
import X.C584360MpD;
import X.C584560MpX;
import X.C585220Mqb;
import X.C585850Mrc;
import X.C585860Mrd;
import X.C585930Mrk;
import X.C586050Mrw;
import X.C586240MsF;
import X.C586370MsS;
import X.C586440MsZ;
import X.C586480Msd;
import X.C586500Msf;
import X.C586530Msi;
import X.C586550Msk;
import X.C586590Mso;
import X.C586870MtG;
import X.C587040MtX;
import X.C587130Mtg;
import X.C587220Mtp;
import X.C587290Mtw;
import X.C587370Mu4;
import X.C587450MuC;
import X.C587560MuN;
import X.C587590MuQ;
import X.C588060MvB;
import X.C588210MvQ;
import X.C588560Mvz;
import X.C588590Mw2;
import X.C588930Mwa;
import X.C588940Mwb;
import X.C588990Mwg;
import X.C589700Mxp;
import X.C590020MyL;
import X.C590100MyT;
import X.C590240Myh;
import X.C591040Mzz;
import X.C591350N1e;
import X.C591760N2t;
import X.C592080N3z;
import X.C800602xl;
import X.C813102zm;
import X.InterfaceC583600Mnz;
import X.InterfaceC584480MpP;
import X.InterfaceC584540MpV;
import X.InterfaceC586000Mrr;
import X.InterfaceC586110Ms2;
import X.InterfaceC586210MsC;
import X.InterfaceC586220MsD;
import X.InterfaceC586400MsV;
import X.InterfaceC586790Mt8;
import X.InterfaceC586820MtB;
import X.InterfaceC586980MtR;
import X.InterfaceC586990MtS;
import X.InterfaceC587460MuD;
import X.InterfaceC587680MuZ;
import X.InterfaceC590270Myk;
import X.RunnableC583880MoR;
import X.RunnableC584500MpR;
import X.RunnableC586620Msr;
import X.RunnableC586640Mst;
import Y.ACallableS111S0200000_14;
import Y.AConsumerS101S0100000_14;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECMallConfigs;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IListDataAbility;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECParamsFromClientVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.prebind.ECHybridRecyclerViewPreBindHelper;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.android.ec.hybrid.monitor.HybridRecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.android.shopping.api.mall.model.DynamicApiDTO;
import com.bytedance.android.shopping.api.mall.model.DynamicApiParamDTO;
import com.bytedance.android.shopping.api.mall.model.ImpressionItem;
import com.bytedance.android.shopping.api.mall.model.PreloadGeckoConfig;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ability.AbstractMallFeedReportAbility;
import com.bytedance.android.shopping.mall.feed.ability.ECMallFeedLynxOpenSchema;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh;
import com.bytedance.android.shopping.mall.feed.help.EventExposureTime;
import com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp;
import com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedFrameLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.android.shopping.mall.homepage.pagecard.PageCard;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineExtKt;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.model.ECMallGeckoPreloadConfig;
import com.bytedance.android.shopping.mall.opt.MallGulRequestUtil;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.android.shopping.mall.settings.MallSettings;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.android.shopping.mall.utils.ECMallVideoPreLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS127S0110000_14;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS159S0101000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS22S0410000_14;
import kotlin.jvm.internal.ALambdaS33S0300100_14;
import kotlin.jvm.internal.ALambdaS35S0301000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS84S0110000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECMallFeed {
    public static final /* synthetic */ int LLIL = 0;
    public final ECHybridListContainer LIZ;
    public final InterfaceC586110Ms2 LIZIZ;
    public final C586370MsS LIZJ;
    public DataEngineWrapper LIZLLL;
    public final Integer LJ;
    public final C0N1J LJFF;
    public final ECAppStateManager LJI;
    public final C588060MvB LJII;
    public final C582480MmB LJIIIIZZ;
    public final long LJIIIZ;
    public InterfaceC586790Mt8 LJIIJ;
    public InterfaceC584480MpP LJIIJJI;
    public InterfaceC586210MsC LJIIL;
    public InterfaceC586220MsD LJIILIIL;
    public InterfaceC586000Mrr LJIILJJIL;
    public InterfaceC584540MpV LJIILL;
    public final Lazy LJIILLIIL;
    public final TransmitHandler LJIIZILJ;
    public final TransmitHandler LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public final List<String> LJJIJLIJ;
    public ECHybridListEngine LJJIL;
    public ECHybridDataEngine LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public boolean LJJJIL;
    public int LJJJJ;
    public boolean LJJJJI;
    public int LJJJJIZL;
    public Integer LJJJJJ;
    public String LJJJJJL;
    public final ConcurrentHashMap<Integer, Boolean> LJJJJL;
    public boolean LJJJJLI;
    public final ECMallFavoriteSectionHelper LJJJJLL;
    public long LJJJJZ;
    public C587290Mtw LJJJJZI;
    public final List<ImpressionItem> LJJJLIIL;
    public final List<ImpressionItem> LJJJLL;
    public final Set<String> LJJJLZIJ;
    public boolean LJJJZ;
    public final List<Map<String, Object>> LJJL;
    public int LJJLI;
    public final C586590Mso LJJLIIIIJ;
    public final C591040Mzz LJJLIIIJ;
    public final ReportAbility LJJLIIIJILLIZJL;
    public final Lazy LJJLIIIJJI;
    public InterfaceC590270Myk LJJLIIIJJIZ;
    public final C586500Msf LJJLIIIJL;
    public boolean LJJLIIIJLJLI;
    public boolean LJJLIIIJLLLLLLLZ;
    public RunnableC586640Mst LJJLIIJ;
    public InterfaceC586400MsV LJJLIL;
    public final List<InterfaceC583600Mnz> LJJLJ;
    public final Lazy LJJLJLI;
    public final int LJJLL;
    public final int LJJZ;
    public final Lazy LJJZZI;
    public final Lazy LJJZZIII;
    public final Lazy LJL;
    public final Lazy LJLI;
    public RunnableC584500MpR LJLIIIL;
    public final C0FVW LJLIIL;
    public int LJLIL;
    public String LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public boolean LJLJJL;
    public String LJLJJLL;
    public boolean LJLJL;
    public final ECMallFeed$scrollEventHandler$funcHandler$1 LJLJLJ;
    public ECHybridRecyclerViewPreBindHelper LJLJLLL;
    public C590020MyL LJLL;
    public final Lazy LJLLI;
    public final Lazy LJLLILLLL;
    public final int LJLLJ;
    public int LJLLL;
    public int LJLLLL;
    public int LJLLLLLL;
    public boolean LJLZ;
    public boolean LJZ;
    public boolean LJZI;
    public boolean LJZL;
    public C585930Mrk LL;
    public final CompositeDisposable LLD;
    public final MutableLiveData<Float> LLF;
    public final Lazy LLFF;
    public boolean LLFFF;
    public long LLFII;
    public ECMallFeedLynxOpenSchema LLFZ;
    public Map<String, ? extends Object> LLI;
    public final Lazy LLIFFJFJJ;
    public final Lazy LLII;
    public final Lazy LLIIII;
    public final Lazy LLIIIILZ;
    public List<PreloadGeckoConfig> LLIIIJ;
    public Function0<Unit> LLIIIL;
    public final Lazy LLIIIZ;
    public volatile ECHybridListVO LLIIJI;
    public volatile ECHybridListVO LLIIJLIL;
    public C587040MtX LLIIL;
    public final RunnableC583880MoR LLIILII;
    public final Lazy LLIILZL;
    public RunnableC586620Msr LLIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0347  */
    /* JADX WARN: Type inference failed for: r0v185, types: [X.0MoR] */
    /* JADX WARN: Type inference failed for: r3v41, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v43, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v65, types: [X.0Mrk, com.bytedance.android.ec.hybrid.data.INetworkExtraApplier] */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.0MpR] */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.0FVW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ECMallFeed(com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer r23, X.InterfaceC586110Ms2 r24, X.C586370MsS r25, com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper r26, java.lang.Integer r27, com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper r28, X.C0N1J r29, com.bytedance.android.ec.hybrid.service.ECAppStateManager r30, X.C588060MvB r31, X.C582480MmB r32, int r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.<init>(com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer, X.0Ms2, X.0MsS, com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper, java.lang.Integer, com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper, X.0N1J, com.bytedance.android.ec.hybrid.service.ECAppStateManager, X.0MvB, X.0MmB, int):void");
    }

    static {
        new Object() { // from class: X.0MtD
        };
    }

    public final class FeedLifecycleObserver implements ByteXGenericLifecycleObserver {
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
            if (event == Lifecycle.Event.ON_CREATE) {
                onCreate();
                return;
            }
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
                return;
            }
            if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            } else if (event == Lifecycle.Event.ON_STOP) {
                onStop();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public final void onStop() {
            RunnableC586620Msr runnableC586620Msr = ECMallFeed.this.LLIIZ;
            if (runnableC586620Msr != null) {
                runnableC586620Msr.run();
            }
            ECMallFeed.this.LLIIZ = null;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() throws JSONException {
            ECMallFeed.this.LJJLIIIIJ.LIZ(false);
            ECMallFeed.this.LJIJ().LIZ();
            ECMallFeed.this.LJJIIZI(false);
            ECMallFeed.this.LJJLIIIJILLIZJL.LJI(true);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() throws JSONException {
            ECMallFeed eCMallFeed = ECMallFeed.this;
            eCMallFeed.LJLJJL = false;
            eCMallFeed.LJJLIIIIJ.LIZ(true);
            ECMallFeed.this.LJJIIZI(true);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public final void onCreate() {
            String str;
            final ECMallFeed eCMallFeed = ECMallFeed.this;
            C586590Mso c586590Mso = eCMallFeed.LJJLIIIIJ;
            InterfaceC586980MtR interfaceC586980MtR = new InterfaceC586980MtR() { // from class: X.0MtA
                @Override // X.InterfaceC586980MtR
                public final void LJ(boolean z) {
                    ECMallFeed eCMallFeed2 = eCMallFeed;
                    eCMallFeed2.LJZ = z;
                    eCMallFeed2.getClass();
                }
            };
            c586590Mso.getClass();
            c586590Mso.LIZ.add(interfaceC586980MtR);
            ECMallFeed eCMallFeed2 = ECMallFeed.this;
            InterfaceC586400MsV interfaceC586400MsV = eCMallFeed2.LJJLIL;
            if (interfaceC586400MsV != null) {
                C586370MsS c586370MsS = eCMallFeed2.LIZJ;
                String str2 = c586370MsS.LIZJ;
                C582430Mm6 c582430Mm6 = c586370MsS.LJJIFFI;
                if (c582430Mm6 != null) {
                    str = c582430Mm6.LIZ;
                } else {
                    str = null;
                }
                interfaceC586400MsV.LJIIIIZZ(str2, str);
            }
            ECMallFeed eCMallFeed3 = ECMallFeed.this;
            InterfaceC586400MsV interfaceC586400MsV2 = eCMallFeed3.LJJLIL;
            if (interfaceC586400MsV2 != null) {
                interfaceC586400MsV2.LIZLLL(new ECMallFeed$FeedLifecycleObserver$onCreate$2(eCMallFeed3, null), new ALambdaS1001S0100000_14(ECMallFeed.this, 5));
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            ECHybridDataEngine eCHybridDataEngine;
            C585220Mqb c585220Mqb = (C585220Mqb) ECMallFeed.this.LLIIIZ.getValue();
            if (c585220Mqb != null) {
                c585220Mqb.LIZ();
            }
            ECMallFeed eCMallFeed = ECMallFeed.this;
            eCMallFeed.LJLJJL = true;
            CoroutineScopeKt.cancel$default((CoroutineScope) eCMallFeed.LJJZZIII.getValue(), null, 1, null);
            C586550Msk c586550Msk = (C586550Msk) ECMallFeed.this.LJJLJLI.getValue();
            if (c586550Msk != null) {
                ECEventCenter.unregisterJsEventSubscriber("mallRefreshFeedData", c586550Msk.LJI);
                ECEventCenter.unregisterJsEventSubscriber("mallRequestFeedData", c586550Msk.LJII);
            }
            InterfaceC586400MsV interfaceC586400MsV = ECMallFeed.this.LJJLIL;
            if (interfaceC586400MsV != null) {
                interfaceC586400MsV.LIZLLL(null, null);
            }
            ECMallFeed.this.getClass();
            C586590Mso c586590Mso = ECMallFeed.this.LJJLIIIIJ;
            c586590Mso.LIZ.clear();
            c586590Mso.LIZIZ.clear();
            C586500Msf c586500Msf = ECMallFeed.this.LJJLIIIJL;
            Iterator it = ((ArrayList) c586500Msf.LIZ).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ECEventCenter.unregisterJsEventSubscriber((String) pair.getFirst(), (ECJsEventSubscriber) pair.getSecond());
            }
            WeakReference<Context> weakReference = c586500Msf.LIZIZ;
            if (weakReference != null) {
                weakReference.clear();
            }
            c586500Msf.LIZIZ = null;
            if (MallSettings.LIZ()) {
                QmiHandler.removeCallbacksAndMessages2(ECMallFeed.this.LJIIZILJ, null);
                ECMallFeed eCMallFeed2 = ECMallFeed.this;
                C585930Mrk c585930Mrk = eCMallFeed2.LL;
                if (c585930Mrk != null && (eCHybridDataEngine = eCMallFeed2.LJJIZ) != null && Intrinsics.areEqual(c585930Mrk, eCHybridDataEngine.LIZJ)) {
                    eCHybridDataEngine.LIZJ = null;
                    eCHybridDataEngine.LJI.LJFF(null);
                }
            }
            QmiHandler.removeCallbacksAndMessages2(ECMallFeed.this.LJIJ, null);
            ECMallFeed.this.LIZIZ.lifecycleOwner().getLifecycle().removeObserver(this);
            MallGulRequestUtil.INSTANCE.unRegisterListener(ECMallFeed.this.LIZJ.LIZJ);
            ECMallFeed.this.LLD.dispose();
            ECMallFeedLynxOpenSchema eCMallFeedLynxOpenSchema = ECMallFeed.this.LLFZ;
            if (eCMallFeedLynxOpenSchema != null) {
                C592080N3z.LIZJ(eCMallFeedLynxOpenSchema.LIZ);
            }
        }

        public FeedLifecycleObserver() {
        }
    }

    public final ECMallGulPrefetch LJIIJJI() {
        return (ECMallGulPrefetch) this.LJL.getValue();
    }

    public final ECMallGulRefresh LJIIL() {
        return (ECMallGulRefresh) this.LJLI.getValue();
    }

    public final boolean LJIILIIL() {
        return ((Boolean) this.LJIL.getValue()).booleanValue();
    }

    public final boolean LJIILJJIL() {
        return ((Boolean) this.LJJIFFI.getValue()).booleanValue();
    }

    public final boolean LJIILL() {
        return ((Boolean) this.LJJ.getValue()).booleanValue();
    }

    public final String LJIILLIIL() {
        return (String) this.LJJIJIIJI.getValue();
    }

    public final C586870MtG LJIIZILJ() {
        return (C586870MtG) this.LLIFFJFJJ.getValue();
    }

    public final ECMallVideoPreLoader LJIJ() {
        return (ECMallVideoPreLoader) this.LLFF.getValue();
    }

    public final Context LJJJJIZL() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final List<String> LJIJJ() {
        List<String> loadMoreApiKeyList;
        ArrayList arrayList = new ArrayList();
        ECHybridDataEngine eCHybridDataEngine = this.LJJIZ;
        if (eCHybridDataEngine != null && (loadMoreApiKeyList = eCHybridDataEngine.getLoadMoreApiKeyList()) != null) {
            arrayList.addAll(loadMoreApiKeyList);
        }
        return arrayList;
    }

    public final void LJJJZ() {
        this.LJJJJI = false;
        C586550Msk c586550Msk = (C586550Msk) this.LJJLJLI.getValue();
        if (c586550Msk != null) {
            c586550Msk.LIZIZ(false);
        }
    }

    public final void LJFF() throws JSONException {
        if (((Boolean) this.LLIILZL.getValue()).booleanValue()) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeed$checkPitayaInfoAndRefresh$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zLIZ = C586240MsF.LIZ(this.a.LIZIZ.getPageInfo());
                    ECMallFeed eCMallFeed = this.a;
                    ECMallFeed.LJJJJJL(eCMallFeed, new ALambdaS127S0110000_14(zLIZ, eCMallFeed, 1));
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ThreadPoolHelper.getDefaultExecutor().submit(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        LJIJJLI(this, null, null, 3);
    }

    public final void LJIL() throws Throwable {
        BaseViewHolder baseViewHolderLIZ;
        Integer numValueOf;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager;
        ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
        if (eCHybridListEngine2 != null && (baseViewHolderLIZ = eCHybridListEngine2.LIZ(0, "favorite_section")) != null && (numValueOf = Integer.valueOf(baseViewHolderLIZ.getAdapterPosition())) != null && ((eCHybridListEngine = this.LJJIL) == null || (recyclerView = eCHybridListEngine.getRecyclerView()) == null || (layoutManager = recyclerView.getLayoutManager()) == null || layoutManager.findFirstVisibleItemPosition() < numValueOf.intValue())) {
            return;
        }
        LJJJJL(this, "favorite_section", 0, false, 0.0f, null, 24);
    }

    public final void LJJ() {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "gecko finish");
        this.LJJIJIL = true;
        RunnableC586640Mst runnableC586640Mst = this.LJJLIIJ;
        if (runnableC586640Mst != null) {
            runnableC586640Mst.run();
        }
        this.LJJLIIJ = null;
        RunnableC584500MpR runnableC584500MpR = this.LJLIIIL;
        if (runnableC584500MpR != null) {
            QmiHandler.removeCallbacks2(this.LJIIZILJ, runnableC584500MpR);
            this.LJLIIIL = null;
        }
    }

    public final void LJJIIJZLJL() {
        this.LJJJJI = true;
        if (LJIILIIL() || LJIIJJI() != null || LJIILL()) {
            this.LJIIZILJ.postDelayed(this.LLIILII, ((Number) this.LJJII.getValue()).intValue() * 1000);
        }
    }

    public final void LJJJ() {
        ECHybridRecyclerView recyclerView;
        ECHybridListVO data;
        if (((Boolean) this.LJIJJLI.getValue()).booleanValue()) {
            ECHybridListEngine eCHybridListEngine = this.LJJIL;
            if (eCHybridListEngine != null && (data = eCHybridListEngine.getData()) != null) {
                eCHybridListEngine.setData(data, false, "refreshLayout");
                return;
            }
            return;
        }
        ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
        if (eCHybridListEngine2 == null || (recyclerView = eCHybridListEngine2.getRecyclerView()) == null) {
            return;
        }
        recyclerView.requestLayout();
    }

    public final void LJJJJJ() {
        this.LJJJ = 0;
        this.LJJJI = 0;
        this.LJJJIL = true;
        this.LJJJJLL.LJFF();
        if (!this.LJJJJLI) {
            int i = this.LJ;
            if (i == null) {
                i = 0;
            }
            this.LJJJJJ = i;
        }
        LJIJ().LIZ();
    }

    public final void LJJLIIIJJIZ() {
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        String str = MallOptUtil.LIZ;
        C590240Myh c590240Myh = (C590240Myh) MallOptUtil.LJIIJ.getValue();
        Integer numLIZ = c590240Myh.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            String str2 = this.LIZJ.LIZJ;
            if (!Intrinsics.areEqual(str2, "xtab_homepage")) {
                if (Intrinsics.areEqual(str2, "order_homepage")) {
                    iIntValue >>= 1;
                } else {
                    iIntValue >>= 2;
                }
            }
            if ((iIntValue & 1) == 1 && (eCHybridListEngine = this.LJJIL) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                recyclerView.R = c590240Myh;
            }
        }
    }

    public final void LJJLIIIJLJLI() {
        ECHybridRecyclerView recyclerView;
        List<BaseViewHolder> playingViewHolderList;
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (playingViewHolderList = recyclerView.getPlayingViewHolderList()) != null && (!(playingViewHolderList instanceof Collection) || !playingViewHolderList.isEmpty())) {
            Iterator<T> it = playingViewHolderList.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof NativeVideoCard) {
                    LJIJ().LIZ();
                    return;
                }
            }
        }
        LJJLIIIJL();
    }

    public final void LIZJ() throws JSONException {
        String strValueOf;
        ECHybridRecyclerView recyclerView;
        IHybridHostService iHybridHostServiceObtainECHostService;
        String str;
        Long l = this.LIZJ.LJIJI;
        if (l != null) {
            strValueOf = String.valueOf(l);
        } else {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("res_version", strValueOf);
        jSONObject.putOpt("na_page_name", this.LIZJ.LIZJ);
        C582430Mm6 c582430Mm6 = this.LIZJ.LJJIFFI;
        if (c582430Mm6 != null && (str = c582430Mm6.LIZ) != null) {
            jSONObject.putOpt("enter_from", str);
        }
        LJJJI(new HybridRecyclerViewPerformanceMonitor(new HybridMonitorSceneWrapper("homepage_mall_native", jSONObject, new ALambdaS832S0100000_1(this, 27))));
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_mall_feed_");
            sb.append(this.LIZJ.LIZJ);
            iHybridHostServiceObtainECHostService.attachDropFrameMonitorTo(StringBuilderCache.release(sb), recyclerView);
        }
    }

    public final void LJIJI() {
        IListDataAbility iListDataAbility;
        this.LJJLI++;
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null && (iListDataAbility = (IListDataAbility) eCHybridListEngine.getAbility(IListDataAbility.class)) != null) {
            iListDataAbility.setData("favoriteShowCount", Integer.valueOf(this.LJJLI));
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.mallGetFavoriteShowCount", LJIILLIIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("count", Integer.valueOf(this.LJJLI))), false, false));
    }

    public final void LJJIFFI() {
        QmiHandler.removeCallbacksAndMessages2(this.LJIJ, null);
        this.LJIJ.postDelayed(new Runnable() { // from class: X.0Mt0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIFFI();
            }
        }, 5000L);
        if (((CopyOnWriteArrayList) this.LJJJLIIL).isEmpty()) {
            return;
        }
        ((ArrayList) this.LJJJLL).clear();
        Iterator it = ((CopyOnWriteArrayList) this.LJJJLIIL).iterator();
        while (it.hasNext()) {
            ImpressionItem impressionItem = (ImpressionItem) it.next();
            ((ArrayList) this.LJJJLL).add(new ImpressionItem(impressionItem.getType(), impressionItem.getId()));
        }
        ECHybridDataEngine eCHybridDataEngine = this.LJJIZ;
        if (eCHybridDataEngine != null) {
            eCHybridDataEngine.fetchList(CollectionsKt__CollectionsJVMKt.listOf("common_impression"), new ECHybridNetworkTask.Callback() { // from class: X.0Msb
                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
                    C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
                    C582800Mmh.LIZJ(str, str2, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    final ECMallFeed eCMallFeed = this.LIZ;
                    eCMallFeed.LJIIZILJ.post(new Runnable() { // from class: X.0Msu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ECMallFeed eCMallFeed2 = eCMallFeed;
                            ((CopyOnWriteArrayList) eCMallFeed2.LJJJLIIL).removeAll(eCMallFeed2.LJJJLL);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ() {
        /*
            r16 = this;
            r10 = r16
            boolean r0 = r10.LLFFF
            if (r0 == 0) goto L28
            com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch r3 = r10.LJIIJJI()
            if (r3 == 0) goto L28
            java.lang.Object r2 = r3.LIZ
            monitor-enter(r2)
            java.lang.String r1 = r3.LJI     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "init"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L32
            java.lang.String r1 = r3.LJI     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "finish"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L25:
            if (r0 != 0) goto L32
            monitor-exit(r2)
        L28:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NBA r1 = X.C0NBA.LIZIZ
            java.lang.String r0 = "not all prefetch"
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r1, r0)
            return
        L32:
            monitor-exit(r2)
            boolean r0 = r10.LJJJJI
            if (r0 != 0) goto L28
            com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch r9 = r10.LJIIJJI()
            if (r9 == 0) goto L7f
            java.util.List r7 = r10.LJIJJ()
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NBA r2 = X.C0NBA.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start prefetch gul ,page num is "
            r1.append(r0)
            int r0 = r10.LJJJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
            com.bytedance.android.ec.hybrid.data.ECHybridDataEngine r2 = r10.LJJIZ
            if (r2 == 0) goto L7c
            X.0MvB r3 = r10.LJII
            java.lang.Integer r13 = r10.LJJJJJ
            java.lang.String r15 = r10.LJJJJJL
            int r11 = r10.LJJJ
            int r12 = r10.LJJJI
            r14 = 0
            java.util.Map r4 = r10.LJI(r11, r12, r13, r14, r15)
            X.0MsS r0 = r10.LIZJ
            long r5 = r0.LJIL
            X.07wp r8 = new X.07wp
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0 = 3
            r8.<init>(r14, r1, r14, r0)
            com.bytedance.android.shopping.mall.homepage.tools.DataEngineExtKt.LIZ(r2, r3, r4, r5, r7, r8, r9)
        L7c:
            r9.LJI()
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJIIJ():void");
    }

    public final void LJJJJLL() {
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager;
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            Iterator<InterfaceC586990MtS> it = this.LJJLIIIIJ.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().c1();
            }
            C5643021u.LIZIZ(new ALambdaS133S0400000_14(layoutManager, (VirtualLayoutManager) this, (ECMallFeed) new ALambdaS539S0200000_14(this, layoutManager, 51), (Function0<Unit>) recyclerView, (ECHybridRecyclerView) 3));
            InterfaceC584540MpV interfaceC584540MpV = this.LJIILL;
            if (interfaceC584540MpV != null) {
                interfaceC584540MpV.LIZ();
            }
            ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
            if (eCHybridListEngine2 != null) {
                eCHybridListEngine2.LJII = null;
                eCHybridListEngine2.LJIIIIZZ = null;
            }
        }
    }

    public final void LJJLIIIJL() {
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager;
        ECHybridRecyclerView recyclerView2;
        VirtualLayoutManager layoutManager2;
        DataResolver dataResolver;
        ArrayList<ECHybridListItemVO> arrayList;
        int iCoerceAtMost;
        ArrayList<Integer> arrayListLIZ;
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            Integer numValueOf = Integer.valueOf(layoutManager.findFirstVisibleItemPosition());
            if (numValueOf.intValue() >= 0 && 1 != 0) {
                int iIntValue = numValueOf.intValue();
                ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
                if (eCHybridListEngine2 != null && (recyclerView2 = eCHybridListEngine2.getRecyclerView()) != null && (layoutManager2 = recyclerView2.getLayoutManager()) != null) {
                    Integer numValueOf2 = Integer.valueOf(layoutManager2.findLastVisibleItemPosition());
                    if (numValueOf2.intValue() >= 0) {
                        int iIntValue2 = numValueOf2.intValue();
                        ECHybridListEngine eCHybridListEngine3 = this.LJJIL;
                        if (eCHybridListEngine3 != null && (dataResolver = eCHybridListEngine3.LJFF) != null && (arrayList = dataResolver.k) != null) {
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            if ((!arrayList2.isEmpty()) && iIntValue < (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue2 + 20, arrayList2.size() - 1))) {
                                List listSubList = arrayList2.subList(iIntValue, iCoerceAtMost);
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it = listSubList.iterator();
                                while (it.hasNext()) {
                                    Object itemData = ((ECHybridListItemVO) it.next()).getItemData();
                                    if ((itemData instanceof VideoCardData) && itemData != null) {
                                        arrayList3.add(itemData);
                                    }
                                }
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                                ArrayList<Integer> arrayListLIZ2 = LJIIZILJ().LIZ();
                                if (arrayListLIZ2 != null && !arrayListLIZ2.isEmpty()) {
                                    List listSubList2 = arrayList2.subList(iIntValue, iCoerceAtMost);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj : listSubList2) {
                                        ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) obj;
                                        if (eCHybridListItemVO.getItemType() != null && (arrayListLIZ = LJIIZILJ().LIZ()) != null && CollectionsKt___CollectionsKt.contains(arrayListLIZ, eCHybridListItemVO.getItemType())) {
                                            arrayList4.add(obj);
                                        }
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    Iterator it2 = arrayList4.iterator();
                                    while (it2.hasNext()) {
                                        ECHybridListItemVO eCHybridListItemVO2 = (ECHybridListItemVO) it2.next();
                                        eCHybridListItemVO2.getClass();
                                        Object obj2 = eCHybridListItemVO2.T;
                                        if (obj2 == null) {
                                            try {
                                                String strLJIIIIZZ = eCHybridListItemVO2.LJIIIIZZ();
                                                if (strLJIIIIZZ != null) {
                                                    eCHybridListItemVO2.T = C0N5Q.LIZ(strLJIIIIZZ, VideoCardData.class);
                                                }
                                                obj2 = eCHybridListItemVO2.T;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ent1.ech5", "getItemDataObject", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                obj2 = null;
                                            }
                                        }
                                        if ((obj2 instanceof VideoCardData) && obj2 != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    mutableList.addAll(arrayList5);
                                }
                                ECMallVideoPreLoader eCMallVideoPreLoaderLJIJ = LJIJ();
                                List listTake = CollectionsKt___CollectionsKt.take(mutableList, LJIIZILJ().LIZJ());
                                if (((C586870MtG) eCMallVideoPreLoaderLJIJ.LIZJ.getValue()).LIZLLL() && listTake != null && !listTake.isEmpty()) {
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj3 : listTake) {
                                        if (!eCMallVideoPreLoaderLJIJ.LIZ.contains(obj3)) {
                                            arrayList6.add(obj3);
                                        }
                                    }
                                    eCMallVideoPreLoaderLJIJ.LIZ.addAll(arrayList6);
                                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                                    Iterator it3 = arrayList6.iterator();
                                    while (it3.hasNext()) {
                                        arrayList7.add(eCMallVideoPreLoaderLJIJ.LIZIZ((VideoCardData) it3.next()));
                                    }
                                    InterfaceC586820MtB interfaceC586820MtB = (InterfaceC586820MtB) eCMallVideoPreLoaderLJIJ.LIZIZ.getValue();
                                    if (interfaceC586820MtB != null) {
                                        interfaceC586820MtB.LIZIZ(((C586870MtG) eCMallVideoPreLoaderLJIJ.LIZJ.getValue()).LIZIZ(), arrayList7);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final class CardOnShowAbility implements CardOnShowMonitorAbility {
        @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
        public final void release() {
        }

        public CardOnShowAbility() {
        }

        public final void LIZIZ(int i, List list, Map map) {
            ECMallFeed eCMallFeed = ECMallFeed.this;
            if (eCMallFeed.LIZJ.LJIILL) {
                Intrinsics.checkNotNull(Single.just(1).observeOn(Schedulers.computation()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS35S0301000_14(ECMallFeed.this, (ECMallFeed) list, (List<ECExposureDataVO>) i, (int) map, (Map<String, ? extends Object>) 2), 34), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(101), 34)));
            } else {
                eCMallFeed.LJJLIIIJILLIZJL.LIZJ(i, list, map);
            }
        }

        @Override // com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility
        public final void HC(BaseViewHolder card, int i, List<String> list, Map<String, ? extends Object> map) {
            ECTrackDataVO trackData;
            List<ECExposureDataVO> list2;
            ECTrackDataVO trackData2;
            HashMap<String, Object> trackCommonData;
            Map<String, Object> params;
            Intrinsics.checkNotNullParameter(card, "card");
            ECHybridListItemVO itemData = card.getItemData();
            if (itemData != null && (trackData = itemData.getTrackData()) != null && (list2 = trackData.e) != null) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        String eventName = ((ECExposureDataVO) obj).getEventName();
                        if (eventName == null) {
                            eventName = " ";
                        }
                        if (list.contains(eventName)) {
                            arrayList.add(obj);
                        }
                    }
                    list2 = arrayList;
                }
                for (ECExposureDataVO eCExposureDataVO : list2) {
                    ECHybridListItemVO itemData2 = card.getItemData();
                    if (itemData2 != null && (trackData2 = itemData2.getTrackData()) != null && (trackCommonData = trackData2.getTrackCommonData()) != null && (params = eCExposureDataVO.getParams()) != null) {
                        params.putAll(trackCommonData);
                    }
                }
                LIZIZ(i, list2, map);
            }
        }

        /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
        public final void LIZ(BaseViewHolder card, final List<ECExposureDataVO> showProductData, final int i, String str, String str2) {
            IBstReporter iBstReporter;
            if (str == null || str2 == null) {
                return;
            }
            final ECMallFeed ecMallFeed = ECMallFeed.this;
            Set<String> set = C588990Mwg.LIZ;
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(showProductData, "showProductData");
            Intrinsics.checkNotNullParameter(ecMallFeed, "ecMallFeed");
            String strLIZJ = C588990Mwg.LIZJ(card);
            if (strLIZJ != null && strLIZJ.length() != 0 && (!showProductData.isEmpty())) {
                if (MallSettings.LIZ()) {
                    C588930Mwa c588930Mwa = new C588930Mwa(i, ecMallFeed, showProductData);
                    C588940Mwb c588940MwbD7 = ecMallFeed.LIZIZ.D7();
                    iBstReporter = c588930Mwa;
                    if (c588940MwbD7 != null) {
                        c588940MwbD7.LIZ(c588930Mwa);
                        iBstReporter = c588930Mwa;
                    }
                } else {
                    iBstReporter = new IBstReporter() { // from class: X.0MwY
                        @Override // com.bytedance.android.bst.api.IBstReporter
                        public final void report(String eventName, Map<Object, ? extends Object> params) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Intrinsics.checkNotNullParameter(params, "params");
                            ArrayList arrayList = new ArrayList();
                            for (ECExposureDataVO eCExposureDataVO : showProductData) {
                                ECExposureDataVO eCExposureDataVO2 = new ECExposureDataVO();
                                eCExposureDataVO2.a = eventName;
                                Map<String, Object> mapLIZIZ = eCExposureDataVO.LIZIZ();
                                if (mapLIZIZ != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.putAll(mapLIZIZ);
                                    ArrayList arrayList2 = new ArrayList(params.size());
                                    for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                                        arrayList2.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                                    }
                                    MapsKt__MapsKt.putAll(linkedHashMap, arrayList2);
                                    eCExposureDataVO2.b = linkedHashMap;
                                }
                                eCExposureDataVO2.d = eCExposureDataVO.getExtra();
                                eCExposureDataVO2.c = eCExposureDataVO.getParamsFromClient();
                                arrayList.add(eCExposureDataVO2);
                            }
                            ecMallFeed.LJJLIIIJILLIZJL.LIZJ(i, arrayList, null);
                        }
                    };
                }
                View itemView = card.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                BstItemBuilder bstItemBuilder = new BstItemBuilder(itemView);
                bstItemBuilder.setBtm(strLIZJ);
                bstItemBuilder.setRuleKey(str2);
                bstItemBuilder.setEvent(str);
                bstItemBuilder.setUniqueKey(card.getItemData());
                bstItemBuilder.setReporter(iBstReporter);
                if (MallSettings.LIZ()) {
                    bstItemBuilder.LJI = ecMallFeed.LIZIZ.D7();
                }
                BstItem bstItemBuild = bstItemBuilder.build();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                return;
            }
            LIZIZ(i, showProductData, null);
        }

        @Override // com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility
        public final void DM(BaseViewHolder card, ECHybridListItemVO itemDataVO, int i, int i2, int i3, boolean z) {
            ECTrackDataVO trackData;
            List<ECExposureDataVO> exposureData;
            List<ECExposureDataVO> exposureData2;
            ECExposureDataVO eCExposureDataVO;
            HashMap<String, Object> trackCommonData;
            List<ECExposureDataVO> exposureData3;
            HashMap<String, Object> trackCommonData2;
            ECHybridListEngine eCHybridListEngine;
            IDataResolver iDataResolver;
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(itemDataVO, "itemDataVO");
            ECTrackDataVO trackData2 = itemDataVO.getTrackData();
            if (trackData2 != null && (trackCommonData2 = trackData2.getTrackCommonData()) != null && trackCommonData2.get("guess_favorite_impression_flag") != null && !itemDataVO.v && (eCHybridListEngine = ECMallFeed.this.LJJIL) != null && (iDataResolver = (IDataResolver) eCHybridListEngine.getAbility(IDataResolver.class)) != null) {
                iDataResolver.getIndexInSectionByPosition(i3);
            }
            if ((z || itemDataVO.getFirstBind()) && !itemDataVO.v && (trackData = itemDataVO.getTrackData()) != null && (exposureData = trackData.getExposureData()) != null) {
                ECTrackDataVO trackData3 = itemDataVO.getTrackData();
                if (trackData3 != null && (exposureData3 = trackData3.getExposureData()) != null) {
                    Iterator<T> it = exposureData3.iterator();
                    while (it.hasNext()) {
                        ((ECExposureDataVO) it.next()).h = Integer.valueOf(itemDataVO.hashCode());
                    }
                }
                ECTrackDataVO trackData4 = itemDataVO.getTrackData();
                if (trackData4 != null && (trackCommonData = trackData4.getTrackCommonData()) != null && trackCommonData.get("guess_favorite_impression_flag") != null) {
                    ECMallFeed.this.LJIJI();
                }
                ECTrackDataVO eCTrackDataVO = itemDataVO.f5307m;
                if (eCTrackDataVO != null && (exposureData2 = eCTrackDataVO.getExposureData()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(exposureData2, 10)), 16));
                    for (ECExposureDataVO eCExposureDataVO2 : exposureData2) {
                        linkedHashMap.put(eCExposureDataVO2.getEventName(), eCExposureDataVO2);
                    }
                    for (ECExposureDataVO eCExposureDataVO3 : exposureData2) {
                        String str = eCExposureDataVO3.g;
                        if (str != null && (eCExposureDataVO = (ECExposureDataVO) linkedHashMap.get(str)) != null) {
                            eCExposureDataVO3.b = eCExposureDataVO.getParams();
                            eCExposureDataVO3.c = eCExposureDataVO.getParamsFromClient();
                            eCExposureDataVO3.d = eCExposureDataVO.getExtra();
                        }
                    }
                }
                View itemView = card.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                if (!C588990Mwg.LIZ(itemView)) {
                    LIZIZ(i2, exposureData, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(exposureData);
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS368S0000000_14.get$arr$(100));
                    LIZIZ(i2, arrayList, null);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : exposureData) {
                        if (Intrinsics.areEqual(((ECExposureDataVO) obj).getEventName(), "show_product")) {
                            arrayList2.add(obj);
                        }
                    }
                    LIZ(card, arrayList2, i2, "show_product", "like_shopping");
                    for (ECExposureDataVO eCExposureDataVO4 : exposureData) {
                        if (!Intrinsics.areEqual(eCExposureDataVO4.getEventName(), "show_product") && LoaderUtils.INSTANCE.isNotNullOrEmpty(eCExposureDataVO4.f)) {
                            LIZ(card, CollectionsKt__CollectionsJVMKt.listOf(eCExposureDataVO4), i2, eCExposureDataVO4.getEventName(), eCExposureDataVO4.f);
                        }
                    }
                }
                Iterator<InterfaceC583600Mnz> it2 = ECMallFeed.this.LJJLJ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(card, itemDataVO, i, i2, i3);
                }
                C587040MtX c587040MtX = ECMallFeed.this.LLIIL;
                if (c587040MtX != null && i2 == c587040MtX.LJI + 20 + 1) {
                    c587040MtX.LIZ("no_click");
                }
            }
        }
    }

    public final class LynxViewHolderCreator extends LynxHolderCreator {
        public LynxViewHolderCreator() {
        }

        @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
        public final ECLynxCardHolder createLynxHolder(Context context) {
            String str;
            C583840MoN c583840MoN;
            Integer num;
            Intrinsics.checkNotNullParameter(context, "context");
            ECLynxCardHolder.BuiltinResourceMatchParams builtinResourceMatchParams = null;
            ECRoundedFrameLayout eCRoundedFrameLayout = new ECRoundedFrameLayout(context, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedFrameLayout, new RecyclerView.LayoutParams(-1, -2));
            String strLJIILLIIL = ECMallFeed.this.LJIILLIIL();
            ECMallFeed eCMallFeed = ECMallFeed.this;
            C586370MsS c586370MsS = eCMallFeed.LIZJ;
            Long l = c586370MsS.LJIJI;
            Integer num2 = c586370MsS.LJIJ;
            Integer num3 = c586370MsS.LJIIJ;
            C590100MyT c590100MyT = C590100MyT.LIZ;
            String str2 = c586370MsS.LIZJ;
            Lifecycle lifecycle = eCMallFeed.LIZIZ.lifecycleOwner().getLifecycle();
            if (ECMallConfigs.INSTANCE.getLegouBuiltinResourceEnable()) {
                NativeMallGeckoHelper nativeMallGeckoHelper = NativeMallGeckoHelper.LIZ;
                builtinResourceMatchParams = new ECLynxCardHolder.BuiltinResourceMatchParams(nativeMallGeckoHelper.LIZ(), nativeMallGeckoHelper.LIZIZ());
            }
            ECMallFeed eCMallFeed2 = ECMallFeed.this;
            C586370MsS c586370MsS2 = eCMallFeed2.LIZJ;
            Map<String, Object> mapMutableMapOf = null;
            ECLynxCardMonitorHolder eCLynxCardMonitorHolder = new ECLynxCardMonitorHolder(eCRoundedFrameLayout, strLJIILLIIL, l, num2, num3, c590100MyT, str2, lifecycle, builtinResourceMatchParams, c586370MsS2.LJ, c586370MsS2.LIZLLL, eCMallFeed2.LJI, eCMallFeed2.LLF, new ALambdaS951S0100000_14(eCMallFeed2, 32), ECMallFeed.this.LIZIZ.lifecycleOwner(), ECMallFeed.this.LIZIZ);
            eCLynxCardMonitorHolder.setGlobalProps(ECMallFeed.this.LIZIZ.getGlobalProps());
            if (ECMallFeed.this.LIZIZ.isDarkMode()) {
                str = "dark";
            } else {
                str = "light";
            }
            HybridAppInfoService.INSTANCE.getClass();
            if (HybridAppInfoService.LJII()) {
                mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", str));
                C587220Mtp c587220MtpLLIIIL = ECMallFeed.this.LIZIZ.LLIIIL();
                if (c587220MtpLLIIIL != null && (c583840MoN = c587220MtpLLIIIL.LIZ) != null && (num = c583840MoN.LIZ) != null && num.intValue() > 0) {
                    mapMutableMapOf.put("mallContainerRealWidth", num);
                }
            }
            eCLynxCardMonitorHolder.B = mapMutableMapOf;
            return eCLynxCardMonitorHolder;
        }
    }

    public final class ScrollListener extends RecyclerView.OnScrollListener {
        public int a;
        public boolean b;
        public boolean c;

        public ScrollListener() {
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r6v2, types: [X.0Mtb] */
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r21, int r22) {
            /*
                Method dump skipped, instructions count: 379
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.ScrollListener.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            long jLongValue;
            String str;
            ECHybridListVO data;
            ArrayList<ECHybridListSectionVO> sections;
            ECHybridListSectionVO next;
            ArrayList<ECHybridListItemVO> items;
            JSONObject jSONObjectOptJSONObject;
            String strOptString;
            C583450Mnk c583450Mnk;
            Long lLJIJI;
            ECHybridRecyclerView recyclerView2;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            ECMallFeed eCMallFeed = ECMallFeed.this;
            eCMallFeed.getClass();
            this.a = i2;
            eCMallFeed.LJJJJIZL += i2;
            ECMallFeed$scrollEventHandler$funcHandler$1 eCMallFeed$scrollEventHandler$funcHandler$1 = eCMallFeed.LJLJLJ;
            if (eCMallFeed$scrollEventHandler$funcHandler$1 != null) {
                eCMallFeed$scrollEventHandler$funcHandler$1.invoke(Integer.valueOf(UIUtils.px2dip(recyclerView.getContext(), ECMallFeed.this.LJJJJIZL)), Boolean.FALSE);
            }
            ECMallFeed eCMallFeed2 = ECMallFeed.this;
            boolean z = false;
            if (eCMallFeed2.LJJJJI) {
                ECHybridListEngine eCHybridListEngine = eCMallFeed2.LJJIL;
                if (eCHybridListEngine != null && (recyclerView2 = eCHybridListEngine.getRecyclerView()) != null && !recyclerView2.canScrollVertically(1)) {
                    ECMallFeed eCMallFeed3 = ECMallFeed.this;
                    if (eCMallFeed3.LJJJJZ < 0) {
                        eCMallFeed3.LJJJJZ = System.currentTimeMillis();
                    }
                }
            } else {
                eCMallFeed2.LJJJJZ = -1L;
            }
            if (!Intrinsics.areEqual(getValue(), Boolean.TRUE)) {
                ECMallFeed eCMallFeed4 = ECMallFeed.this;
                int i3 = eCMallFeed4.LJLIL + i2;
                eCMallFeed4.LJLIL = i3;
                String str2 = "";
                if (Math.abs(i3) > 130 && !this.b) {
                    this.b = true;
                    ReportAbility reportAbility = ECMallFeed.this.LJJLIIIJILLIZJL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ECMallFeed eCMallFeed5 = ECMallFeed.this;
                    linkedHashMap.put("eventName", "ecom_page_slide");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    DataEngineWrapper dataEngineWrapper = eCMallFeed5.LIZLLL;
                    if (dataEngineWrapper != null && (c583450Mnk = dataEngineWrapper.LIZJ) != null && (lLJIJI = c583450Mnk.LJIJI()) != null) {
                        jLongValue = lLJIJI.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    linkedHashMap2.put("timestamp", Long.valueOf(jCurrentTimeMillis - jLongValue));
                    linkedHashMap2.put("sliding_distance", Integer.valueOf(Math.abs(eCMallFeed5.LJLIL)));
                    linkedHashMap2.put("request_id", eCMallFeed5.LJJJJLL.LJIJI);
                    linkedHashMap2.put("user_id", C591760N2t.LIZIZ.getIHybridHostUserService().getCurrentUserId());
                    if (i2 > 0) {
                        str = "down";
                    } else {
                        str = "up";
                    }
                    linkedHashMap2.put("slide_direction", str);
                    if (HybridAppInfoService.INSTANCE.isToutiao() || ((Boolean) HybridAppInfoService.LJIIIZ.getValue()).booleanValue()) {
                        ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = eCMallFeed5.LJJJJLL;
                        ECHybridListEngine eCHybridListEngine2 = eCMallFeed5.LJJIL;
                        eCMallFavoriteSectionHelper.getClass();
                        if (eCHybridListEngine2 != null && (data = eCHybridListEngine2.getData()) != null && (sections = data.getSections()) != null) {
                            Iterator<ECHybridListSectionVO> it = sections.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(next.getSectionId(), "favorite_section")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            ECHybridListSectionVO eCHybridListSectionVO = next;
                            if (eCHybridListSectionVO != null && (items = eCHybridListSectionVO.getItems()) != null) {
                                List<ECHybridListItemVO> listSubList = items.subList(0, Math.min(4, items.size()));
                                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                                Iterator<T> it2 = listSubList.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    try {
                                        String strLJIIIIZZ = ((ECHybridListItemVO) it2.next()).LJIIIIZZ();
                                        if (strLJIIIIZZ == null) {
                                            strLJIIIIZZ = "";
                                        }
                                        jSONObjectOptJSONObject = new JSONObject(strLJIIIIZZ).optJSONObject("product");
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.ecm8", "grec2iffavsec3", "org/json/JSONException", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                        z = false;
                                    }
                                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("recommend_info")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                                        linkedHashMap2.put("recommend_info", strOptString);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put("params", linkedHashMap2);
                    linkedHashMap.put("btm", "c0.d0");
                    reportAbility.LIZ(linkedHashMap, null, null, z);
                }
                if (((Boolean) ECMallFeed.this.LJJIIZI.getValue()).booleanValue() && !this.c) {
                    ECMallFeed eCMallFeed6 = ECMallFeed.this;
                    int i4 = eCMallFeed6.LJLIL;
                    int iIntValue = ((Number) eCMallFeed6.LJJIIZ.getValue()).intValue();
                    if (1 <= iIntValue && iIntValue < i4) {
                        this.c = true;
                        ReportAbility reportAbility2 = ECMallFeed.this.LJJLIIIJILLIZJL;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        ECMallFeed eCMallFeed7 = ECMallFeed.this;
                        linkedHashMap3.put("eventName", "ecom_mall_gyl_slide");
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        Object obj = eCMallFeed7.LIZIZ.getGlobalProps().get("traffic_from");
                        if (!(obj instanceof String) || obj == null) {
                            obj = "";
                        }
                        linkedHashMap4.put("traffic_from", obj);
                        Object obj2 = eCMallFeed7.LIZIZ.getGlobalProps().get("traffic_from_second");
                        if ((obj2 instanceof String) && obj2 != 0) {
                            str2 = obj2;
                        }
                        linkedHashMap4.put("traffic_from_second", str2);
                        linkedHashMap3.put("params", linkedHashMap4);
                        linkedHashMap3.put("btm", "c0.d0");
                        reportAbility2.LIZ(linkedHashMap3, null, null, false);
                    }
                }
            }
            ECMallFeed eCMallFeed8 = ECMallFeed.this;
            C587040MtX c587040MtX = eCMallFeed8.LLIIL;
            if (c587040MtX != null) {
                int i5 = eCMallFeed8.LJJJJIZL;
                c587040MtX.LJFF = i5;
                if (c587040MtX.LIZIZ) {
                    c587040MtX.LIZIZ = false;
                    c587040MtX.LIZLLL = Long.valueOf(System.currentTimeMillis());
                    c587040MtX.LIZJ = i5;
                }
                Long l = c587040MtX.LIZLLL;
                if (l != null) {
                    if (System.currentTimeMillis() - l.longValue() > 250) {
                        c587040MtX.LIZLLL = null;
                        c587040MtX.LJ = i5 - c587040MtX.LIZJ;
                    }
                }
            }
        }
    }

    public final void LJJIIZ(boolean z) {
        LegouMallServiceDefaultImpl.LIZ().LJ();
    }

    public final void LJJIJL(int i) {
        if (i > 0) {
            CommonUtilKt.postFrameCallbackCompat(new ALambdaS159S0101000_14(this, i, 1));
        }
    }

    public final void LJJJI(RecyclerView.OnScrollListener scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null) {
            eCHybridListEngine.LJ.addOnScrollListener(scrollListener);
        }
    }

    public final void LJJL(RecyclerView.OnScrollListener scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null) {
            eCHybridListEngine.LJ.removeOnScrollListener(scrollListener);
        }
    }

    public final class ReportAbility implements InterfaceC587680MuZ {
        public final InterfaceC587460MuD LIZ;
        public final List<C813102zm> LIZIZ = new ArrayList();
        public final Lazy LIZJ;
        public final Lazy LIZLLL;

        public final void LJI(boolean z) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZIZ);
            ((ArrayList) this.LIZIZ).clear();
            if (z) {
                LIZLLL(arrayList);
            } else {
                Single.fromCallable(new ACallableS111S0200000_14(this, arrayList, 1)).subscribeOn(Schedulers.single()).subscribe();
            }
        }

        public static void LIZLLL(List list) {
            Object objCreateFailure;
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C813102zm c813102zm = (C813102zm) it.next();
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(c813102zm.LIZ, ECHybridGsonUtilKt.toJSONObject(c813102zm.LIZIZ), "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed$ReportAbility", "reportEventByCatch", "(Ljava/util/List;)V", "0");
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ECMallFeed$ReportAbility", "reportEventByCatch", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void LJII(C587450MuC params) {
            String reportKey;
            Object obj;
            Intrinsics.checkNotNullParameter(params, "params");
            Map<String, Object> map = params.LIZJ;
            if (map == null || params.LIZIZ == null) {
                return;
            }
            Map<String, Object> globalProps = params.LJ;
            if (globalProps == null) {
                globalProps = ECMallFeed.this.LIZIZ.getGlobalProps();
            }
            List<ECParamsFromClientVO> list = params.LIZIZ;
            ECMallFeed eCMallFeed = ECMallFeed.this;
            for (ECParamsFromClientVO eCParamsFromClientVO : list) {
                String clientKey = eCParamsFromClientVO.getClientKey();
                if (clientKey != null && (reportKey = eCParamsFromClientVO.getReportKey()) != null) {
                    if (globalProps.containsKey(clientKey)) {
                        map.put(reportKey, globalProps.get(clientKey));
                    } else {
                        switch (clientKey.hashCode()) {
                            case -1119704095:
                                if (clientKey.equals("last_item_list")) {
                                    if (Intrinsics.areEqual(params.LIZ, "show_ecom_card_list")) {
                                        map.put(reportKey, eCMallFeed.LJLJI);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            case -1030806959:
                                if (clientKey.equals("recommend_info")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -777455388:
                                if (clientKey.equals("click_area")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 39426542:
                                if (clientKey.equals("btm_index")) {
                                    map.put(reportKey, String.valueOf(params.LIZLLL + 1));
                                    break;
                                } else {
                                    continue;
                                }
                            case 100346066:
                                if (clientKey.equals("index")) {
                                    map.put(reportKey, String.valueOf(params.LIZLLL));
                                    break;
                                } else {
                                    continue;
                                }
                            case 1644800532:
                                if (clientKey.equals("last_request_id")) {
                                    if (Intrinsics.areEqual(params.LIZ, "show_ecom_card_list")) {
                                        map.put(reportKey, eCMallFeed.LJLILLLLZI);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                        }
                        Map<String, Object> map2 = params.LJFF;
                        if (map2 != null && (obj = map2.get(clientKey)) != null) {
                            map.put(reportKey, obj);
                        }
                    }
                }
            }
        }

        public ReportAbility(ShelterEventHelp shelterEventHelp) {
            this.LIZ = shelterEventHelp;
            this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(ECMallFeed.this, 222));
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(ECMallFeed.this, 223));
        }

        public final void LIZIZ(String str, JSONObject jSONObject) {
            InterfaceC587460MuD interfaceC587460MuD;
            Lazy<Boolean> lazy = AbstractMallFeedReportAbility.LIZ;
            if (AbstractMallFeedReportAbility.LIZIZ.getValue().contains(str) && (interfaceC587460MuD = this.LIZ) != null) {
                if (!interfaceC587460MuD.LIZ(str, jSONObject)) {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed$ReportAbility", "reportByCheckShelter", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    return;
                }
                return;
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed$ReportAbility", "reportByCheckShelter", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        }

        public final void LJ(Map params, boolean z, Map map) {
            Intrinsics.checkNotNullParameter(params, "params");
            LJFF(params, map, null, z);
        }

        public final void LIZJ(int i, List data, Map map) {
            Map<String, ? extends Object> globalProps;
            Object obj;
            Map<String, ? extends Object> globalProps2;
            Map<String, Object> params;
            Object obj2;
            String str;
            Object obj3;
            String str2;
            Map map2;
            Map map3;
            String str3;
            Map<String, Object> params2;
            String str4;
            String str5;
            Intrinsics.checkNotNullParameter(data, "data");
            if (!data.isEmpty()) {
                Map map4 = null;
                if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                    globalProps = ECMallFeed.this.LIZIZ.getGlobalProps();
                } else {
                    globalProps = null;
                }
                C800602xl c800602xl = new C800602xl(null);
                if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
                    ECMallFeed eCMallFeed = ECMallFeed.this;
                    Iterator it = data.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map<String, Object> extra = ((ECExposureDataVO) it.next()).getExtra();
                        if (extra != null) {
                            Object obj4 = extra.get("btm");
                            if (obj4 instanceof String) {
                                str4 = (String) obj4;
                            } else {
                                str4 = null;
                            }
                            Object obj5 = extra.get("bcm");
                            if (obj5 instanceof String) {
                                str5 = (String) obj5;
                            } else {
                                str5 = null;
                            }
                            if (str4 != null && str4.length() != 0) {
                                if (str4 == null) {
                                    str4 = "";
                                }
                                if (str5 == null) {
                                    str5 = "";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str4);
                                sb.append("-----");
                                sb.append(str5);
                                c800602xl.LIZ.put(StringBuilderCache.release(sb), eCMallFeed.LIZIZ.iK(MapsKt__MapsKt.toMap(extra), false));
                            }
                        }
                    }
                }
                ECMallFeed eCMallFeed2 = ECMallFeed.this;
                Iterator it2 = data.iterator();
                while (it2.hasNext()) {
                    ECExposureDataVO eCExposureDataVO = (ECExposureDataVO) it2.next();
                    if (Intrinsics.areEqual(eCExposureDataVO.getEventName(), "common_impression") && (params2 = eCExposureDataVO.getParams()) != null && !params2.isEmpty()) {
                        eCMallFeed2.LIZIZ(eCExposureDataVO.getParams());
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("item_data_flag", eCExposureDataVO.h);
                        linkedHashMap.put("params", linkedHashMap2);
                        linkedHashMap.put("eventName", eCExposureDataVO.getEventName());
                        Map<String, Object> extra2 = eCExposureDataVO.getExtra();
                        if (extra2 != null) {
                            obj = extra2.get("btm");
                        } else {
                            obj = map4;
                        }
                        if ((obj instanceof String) && (str3 = (String) obj) != null && str3.length() > 0) {
                            linkedHashMap.put("btm", str3);
                        }
                        if (eCExposureDataVO.getParams() != null && (!r0.isEmpty())) {
                            Object obj6 = linkedHashMap.get("params");
                            if (TypeIntrinsics.isMutableMap(obj6) && (map3 = (Map) obj6) != null) {
                                Map<String, Object> mapLIZIZ = eCExposureDataVO.LIZIZ();
                                Intrinsics.checkNotNull(mapLIZIZ);
                                map3.putAll(mapLIZIZ);
                            }
                        }
                        if (globalProps == null) {
                            globalProps2 = ECMallFeed.this.LIZIZ.getGlobalProps();
                        } else {
                            globalProps2 = globalProps;
                        }
                        if (eCExposureDataVO.getParamsFromClient() != null && (!r0.isEmpty()) && (!globalProps2.isEmpty())) {
                            String eventName = eCExposureDataVO.getEventName();
                            List<ECParamsFromClientVO> paramsFromClient = eCExposureDataVO.getParamsFromClient();
                            Object obj7 = linkedHashMap.get("params");
                            if (TypeIntrinsics.isMutableMap(obj7)) {
                                map2 = (Map) obj7;
                            } else {
                                map2 = map4;
                            }
                            LJII(new C587450MuC(eventName, paramsFromClient, map2, i, globalProps, map));
                        }
                        if (Intrinsics.areEqual(eCExposureDataVO.getEventName(), "show_ecom_card_list") && (params = eCExposureDataVO.getParams()) != null && (!params.isEmpty())) {
                            ECMallFeed eCMallFeed3 = ECMallFeed.this;
                            Map<String, Object> params3 = eCExposureDataVO.getParams();
                            if (params3 != null) {
                                obj2 = params3.get("request_id");
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof String) {
                                str = (String) obj2;
                            } else {
                                str = null;
                            }
                            eCMallFeed3.LJLILLLLZI = str;
                            ECMallFeed eCMallFeed4 = ECMallFeed.this;
                            Map<String, Object> params4 = eCExposureDataVO.getParams();
                            if (params4 != null) {
                                obj3 = params4.get("item_list");
                            } else {
                                obj3 = null;
                            }
                            if (obj3 instanceof String) {
                                str2 = (String) obj3;
                            } else {
                                str2 = null;
                            }
                            eCMallFeed4.LJLJI = str2;
                        }
                        LIZ(linkedHashMap, globalProps, c800602xl, false);
                    }
                    map4 = null;
                }
            }
        }

        @Override // X.InterfaceC587680MuZ
        public final void LIZ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C800602xl c800602xl, boolean z) {
            C583450Mnk c583450Mnk;
            Intrinsics.checkNotNullParameter(map, "map");
            DataEngineWrapper dataEngineWrapper = ECMallFeed.this.LIZLLL;
            if (dataEngineWrapper == null || (c583450Mnk = dataEngineWrapper.LIZJ) == null || c583450Mnk.LJIIJJI() == null) {
                ECMallFeed eCMallFeed = ECMallFeed.this;
                if (!eCMallFeed.LJJLIIIJLLLLLLLZ) {
                    ((CopyOnWriteArrayList) eCMallFeed.LJJL).add(map);
                    return;
                }
            }
            LJFF(map, map2, c800602xl, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0091 A[PHI: r1
          0x0091: PHI (r1v13 java.lang.String) = 
          (r1v12 java.lang.String)
          (r1v12 java.lang.String)
          (r1v12 java.lang.String)
          (r1v12 java.lang.String)
          (r1v18 java.lang.String)
         binds: [B:21:0x0075, B:23:0x007b, B:25:0x0081, B:27:0x0089, B:30:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[PHI: r1
          0x0099: PHI (r1v15 java.lang.String) = (r1v13 java.lang.String), (r1v13 java.lang.String), (r1v17 java.lang.String) binds: [B:31:0x0091, B:33:0x0097, B:41:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[PHI: r1
          0x00a0: PHI (r1v14 java.lang.String) = (r1v13 java.lang.String), (r1v15 java.lang.String), (r1v16 java.lang.String) binds: [B:33:0x0097, B:39:0x00a4, B:37:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0130 A[Catch: all -> 0x0148, TryCatch #0 {all -> 0x0148, blocks: (B:83:0x012a, B:85:0x0130, B:86:0x0139), top: B:101:0x012a, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0159 A[Catch: all -> 0x0168, TryCatch #1 {all -> 0x0168, blocks: (B:44:0x00ad, B:46:0x00bb, B:48:0x00bf, B:50:0x00c7, B:57:0x00d6, B:59:0x00da, B:64:0x00e3, B:71:0x00f2, B:75:0x0102, B:77:0x0115, B:79:0x0119, B:81:0x0120, B:89:0x0153, B:91:0x0159, B:92:0x015c, B:88:0x0149, B:74:0x00fa, B:93:0x0164, B:56:0x00d2, B:83:0x012a, B:85:0x0130, B:86:0x0139), top: B:103:0x00ad, inners: #0 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJFF(java.util.Map<java.lang.String, ? extends java.lang.Object> r15, final java.util.Map<java.lang.String, ? extends java.lang.Object> r16, final X.C800602xl r17, final boolean r18) {
            /*
                Method dump skipped, instructions count: 381
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.ReportAbility.LJFF(java.util.Map, java.util.Map, X.02xl, boolean):void");
        }

        @Override // X.InterfaceC587680MuZ
        public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
            ECMallFeed.this.LIZIZ.LJJLIIIIJ(trackLabel, list, l, str, jSONObject);
        }

        @Override // X.InterfaceC587680MuZ
        public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            ECMallFeed.this.LIZIZ.LJJJJZ(tag, label, str, creativeId, str2, str3, str4, map);
        }
    }

    public static String LJJIJIL(String str) {
        String strOptString = null;
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            Intrinsics.checkNotNull(bArrDecode);
            JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8)).optJSONObject("0");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            strOptString = jSONObjectOptJSONObject.optString("sid");
            return strOptString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm2", "pasid1fpobac", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return strOptString;
        }
    }

    public final void LIZIZ(Map<String, ? extends Object> map) {
        try {
            ImpressionItem impressionItem = (ImpressionItem) C591350N1e.LIZIZ(C591350N1e.LIZLLL(map), ImpressionItem.class);
            if (!((CopyOnWriteArrayList) this.LJJJLIIL).contains(impressionItem)) {
                List<ImpressionItem> list = this.LJJJLIIL;
                Intrinsics.checkNotNull(impressionItem);
                ((CopyOnWriteArrayList) list).add(impressionItem);
            }
            LIZ(impressionItem);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.ecm2", "aimp2p", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void LJJIII(boolean z) {
        EventExposureTime eventExposureTime = (EventExposureTime) this.LJJIJIIJIL.getValue();
        if (eventExposureTime != null) {
            eventExposureTime.LJIILL();
            eventExposureTime.LIZJ.clear();
            ((LinkedHashMap) eventExposureTime.LJIIJJI).clear();
            eventExposureTime.LJIIL = false;
            eventExposureTime.LJFF = -1;
            eventExposureTime.LJI = -1;
            if (!z) {
                eventExposureTime.LJIIIZ(eventExposureTime.LIZLLL, System.currentTimeMillis());
                eventExposureTime.LIZLLL = 0L;
                eventExposureTime.LJ = 0;
            }
            eventExposureTime.LJIIIZ = 0;
            eventExposureTime.LJIIIIZZ = 0;
            eventExposureTime.LJII = 0;
            eventExposureTime.LJIIJ = "";
        }
    }

    public final void LJJIIZI(boolean z) throws JSONException {
        View view;
        int iIntValue;
        BaseViewHolder baseViewHolderLIZ;
        InterfaceC586400MsV interfaceC586400MsV = this.LJJLIL;
        if (interfaceC586400MsV != null) {
            ECHybridListEngine eCHybridListEngine = this.LJJIL;
            if (eCHybridListEngine != null && (baseViewHolderLIZ = eCHybridListEngine.LIZ(0, "multi_in_one_section")) != null) {
                view = baseViewHolderLIZ.itemView;
            } else {
                view = null;
            }
            Integer num = this.LJJJJJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            interfaceC586400MsV.LJFF(iIntValue, view);
            interfaceC586400MsV.LJ(view, LJIILLIIL(), z);
        }
        ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
        if (iLegouMallServiceLIZ != null) {
            iLegouMallServiceLIZ.LIZIZ(LJIILLIIL());
        }
        this.LJZ = z;
        if (z) {
            if (this.LJZL) {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "need refresh gul by pitaya when visible");
                this.LJZL = false;
                LJFF();
                return;
            }
            return;
        }
        this.LJZI = false;
        this.LJZL = false;
    }

    public final void LJJIJ(int i) {
        IHybridHostService iHybridHostServiceObtainECHostService;
        C583840MoN c583840MoN;
        Integer num;
        if (((Boolean) this.LLIIII.getValue()).booleanValue()) {
            return;
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if ((iHybridHostServiceObtainECHostService2 != null && iHybridHostServiceObtainECHostService2.isPadDevice()) || ((iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService()) != null && iHybridHostServiceObtainECHostService.isFoldDevice() && i > ECDensityUtil.INSTANCE.getDp(600))) {
            C587220Mtp c587220MtpLLIIIL = this.LIZIZ.LLIIIL();
            if (c587220MtpLLIIIL != null && (c583840MoN = c587220MtpLLIIIL.LIZ) != null && (num = c583840MoN.LIZ) != null && num.intValue() > 0) {
                i = ECDensityUtil.INSTANCE.getDp(num);
            }
            this.LLF.setValue(Float.valueOf(i / ECDensityUtil.INSTANCE.getDp(375)));
            return;
        }
        this.LLF.setValue(Float.valueOf(1.0f));
    }

    public final void LJJJIL(Map<String, Object> map) {
        String str;
        List<String> listLIZIZ;
        List<String> listLIZ;
        C582430Mm6 c582430Mm6 = this.LIZJ.LJJIFFI;
        if (c582430Mm6 != null && (str = c582430Mm6.LIZ) != null) {
            Object obj = this.LIZIZ.getPageInfo().get("enterMethod");
            if ((obj instanceof String) && obj != null && (listLIZIZ = ((C586440MsZ) this.LLIIIILZ.getValue()).LIZIZ()) != null && (listLIZ = ((C586440MsZ) this.LLIIIILZ.getValue()).LIZ()) != null && !listLIZ.contains(obj) && StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null).size() > 1 && this.LJLZ) {
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    map.remove(it.next());
                }
            }
        }
    }

    public final void LJJJJLI(boolean z) {
        ECHybridRecyclerView recyclerView;
        ECHybridRecyclerView recyclerView2;
        Iterator<InterfaceC586990MtS> it = this.LJJLIIIIJ.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().c1();
        }
        if (z) {
            ECHybridListEngine eCHybridListEngine = this.LJJIL;
            if (eCHybridListEngine != null && (recyclerView2 = eCHybridListEngine.getRecyclerView()) != null) {
                recyclerView2.smoothScrollToPosition(0);
            }
        } else {
            ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
            if (eCHybridListEngine2 != null && (recyclerView = eCHybridListEngine2.getRecyclerView()) != null) {
                recyclerView.scrollToPosition(0);
            }
            this.LJJJJIZL = 0;
            ECMallFeed$scrollEventHandler$funcHandler$1 eCMallFeed$scrollEventHandler$funcHandler$1 = this.LJLJLJ;
            if (eCMallFeed$scrollEventHandler$funcHandler$1 != null) {
                eCMallFeed$scrollEventHandler$funcHandler$1.invoke(0, Boolean.TRUE);
            }
        }
        InterfaceC584540MpV interfaceC584540MpV = this.LJIILL;
        if (interfaceC584540MpV != null) {
            interfaceC584540MpV.LIZ();
        }
        ECHybridListEngine eCHybridListEngine3 = this.LJJIL;
        if (eCHybridListEngine3 != null) {
            eCHybridListEngine3.LJII = null;
            eCHybridListEngine3.LJIIIIZZ = null;
        }
    }

    public final void LJJLIIIJJI(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = ECMallLogUtil.LIZ;
        C587560MuN c587560MuN = new AbstractC587510MuI() { // from class: X.0MuN
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFeedbackInfo params: ");
        sb.append(params);
        sb.append(' ');
        ECMallLogUtil.LIZLLL(c587560MuN, StringBuilderCache.release(sb));
        Set<String> set = this.LJJJLZIJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(params.get("type"));
        sb2.append('_');
        sb2.append(params.get("itemType"));
        sb2.append('_');
        sb2.append(params.get("itemId"));
        set.add(StringBuilderCache.release(sb2));
    }

    public final void LIZ(ImpressionItem impressionItem) {
        if (impressionItem != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(impressionItem.getId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(impressionItem.getType());
            sb.append('_');
            sb.append(impressionItem.getId());
            String strRelease = StringBuilderCache.release(sb);
            this.LJJJJLL.LIZIZ(strRelease);
            Integer num = this.LJJJJJ;
            if (num != null) {
                num.intValue();
                this.LJJJJLL.LIZJ(String.valueOf(this.LJJJJJ), strRelease);
            }
            if (impressionItem.getType() == 1) {
                Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
                if (C585850Mrc.LIZ().LIZJ() != null) {
                    this.LJJJJLL.LIZ("live_filters", String.valueOf(impressionItem.getId()));
                    return;
                }
            }
            if (impressionItem.getType() != 2) {
                return;
            }
            Lazy<List<String>> lazy2 = ECMallFavoriteSectionHelper.LJJII;
            if (C585850Mrc.LIZ().LJ() == null) {
                return;
            }
            this.LJJJJLL.LIZ("product_filters", String.valueOf(impressionItem.getId()));
        }
    }

    public final void LJJIJLIJ(String componentId) {
        Object next;
        GeckoGlobalConfig.ENVType env;
        final String accessKeyOnline;
        String str;
        final String str2;
        Map<String, ECMallGeckoPreloadConfig.ItemConfig> itemConfigMap;
        Collection<ECMallGeckoPreloadConfig.ItemConfig> collectionValues;
        Object next2;
        String accessKeyDebug;
        String channelName;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
        Lazy lazy = ECMallGeckoResourceHelper.b;
        if (((ECMallGeckoPreloadConfig) lazy.getValue()).getExposureExecuteEnable() && componentId.length() != 0 && (itemConfigMap = ((ECMallGeckoPreloadConfig) lazy.getValue()).getItemConfigMap()) != null && (collectionValues = itemConfigMap.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (Intrinsics.areEqual(((ECMallGeckoPreloadConfig.ItemConfig) next2).getComponentId(), componentId)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            ECMallGeckoPreloadConfig.ItemConfig itemConfig = (ECMallGeckoPreloadConfig.ItemConfig) next2;
            if (itemConfig != null) {
                if (((Boolean) ECMallGeckoResourceHelper.c.getValue()).booleanValue()) {
                    accessKeyDebug = itemConfig.getAccessKeyOnline();
                } else {
                    accessKeyDebug = itemConfig.getAccessKeyDebug();
                }
                if (accessKeyDebug != null && (channelName = itemConfig.getChannelName()) != null) {
                    ECMallGeckoResourceHelper.LIZIZ(accessKeyDebug, channelName);
                    return;
                }
            }
        }
        List<PreloadGeckoConfig> list = this.LLIIIJ;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((PreloadGeckoConfig) next).getComponentId(), componentId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PreloadGeckoConfig preloadGeckoConfig = (PreloadGeckoConfig) next;
            if (preloadGeckoConfig != null) {
                GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
                if (globalConfig != null) {
                    env = globalConfig.getEnv();
                } else {
                    env = null;
                }
                if (env != GeckoGlobalConfig.ENVType.PROD) {
                    accessKeyOnline = preloadGeckoConfig.getAccessKeyDebug();
                } else {
                    accessKeyOnline = preloadGeckoConfig.getAccessKeyOnline();
                }
                final String channelName2 = preloadGeckoConfig.getChannelName();
                final GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(accessKeyOnline);
                final Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(accessKeyOnline, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(preloadGeckoConfig.getChannelName()))));
                final OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                optionCheckUpdateParams.setLazyUpdate(false);
                optionCheckUpdateParams.setEnableDownloadAutoRetry(true);
                optionCheckUpdateParams.setChannelUpdatePriority(3);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("load_tag", "first"));
                Pair[] pairArr = new Pair[1];
                final String str3 = "";
                if (accessKeyOnline == null) {
                    str = "";
                } else {
                    str = accessKeyOnline;
                }
                pairArr[0] = TuplesKt.to(str, mapMutableMapOf);
                optionCheckUpdateParams.setCustomParam(MapsKt__MapsKt.mutableMapOf(pairArr));
                if (accessKeyOnline == null) {
                    str2 = "";
                } else {
                    str2 = accessKeyOnline;
                }
                if (channelName2 != null) {
                    str3 = channelName2;
                }
                optionCheckUpdateParams.setListener(new C02IH(str2, str3) { // from class: X.0MwH
                    @Override // X.C02IH
                    public final void LJIIIZ() {
                        final ECMallFeed eCMallFeed = this.LIZJ;
                        TransmitHandler transmitHandler = eCMallFeed.LJIIZILJ;
                        final String str4 = channelName2;
                        final String str5 = accessKeyOnline;
                        final OptionCheckUpdateParams optionCheckUpdateParams2 = optionCheckUpdateParams;
                        final GeckoClient geckoClient = geckoClientFromRegister;
                        final Map<String, List<CheckRequestBodyModel.TargetChannel>> map = mapMapOf;
                        transmitHandler.post(new Runnable() { // from class: X.0MwG
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:16:0x008a A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:3:0x002d, B:5:0x004d, B:11:0x005a, B:13:0x0062, B:14:0x0068, B:16:0x008a, B:17:0x008c), top: B:22:0x002d }] */
                            /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r9 = this;
                                    java.lang.String r4 = "1"
                                    kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
                                    X.0NFS r2 = X.C0NFS.LIZIZ
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "gecko update failed, channel:"
                                    r1.append(r0)
                                    java.lang.String r0 = r1
                                    r1.append(r0)
                                    java.lang.String r0 = ",ak:"
                                    r1.append(r0)
                                    java.lang.String r0 = r2
                                    r1.append(r0)
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
                                    java.lang.String r1 = r1
                                    java.lang.String r8 = r2
                                    com.bytedance.geckox.OptionCheckUpdateParams r7 = r4
                                    com.bytedance.android.shopping.mall.feed.ECMallFeed r6 = r3
                                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9d
                                    r3.<init>()     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r0 = "channel_name"
                                    r3.put(r0, r1)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r0 = "access_key"
                                    r3.put(r0, r8)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r1 = "preload_status"
                                    java.lang.String r0 = "fail"
                                    r3.put(r1, r0)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r0 = "preload_type"
                                    r3.put(r0, r4)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r2 = "tag"
                                    r5 = 0
                                    if (r7 == 0) goto L56
                                    java.util.Map r0 = r7.getCustomParam()     // Catch: java.lang.Throwable -> L9d
                                    if (r0 == 0) goto L56
                                    if (r8 != 0) goto L5a
                                    goto L58
                                L56:
                                    r0 = r5
                                    goto L68
                                L58:
                                    java.lang.String r8 = ""
                                L5a:
                                    java.lang.Object r1 = r0.get(r8)     // Catch: java.lang.Throwable -> L9d
                                    java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L9d
                                    if (r1 == 0) goto L56
                                    java.lang.String r0 = "load_tag"
                                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L9d
                                L68:
                                    r3.put(r2, r0)     // Catch: java.lang.Throwable -> L9d
                                    X.0NFK r2 = X.C0NFK.LIZ     // Catch: java.lang.Throwable -> L9d
                                    r1 = 0
                                    r0 = 6
                                    java.lang.String r0 = com.bytedance.android.shopping.mall.feed.ECMallFeed.LJIIJ(r6, r1, r0)     // Catch: java.lang.Throwable -> L9d
                                    r2.getClass()     // Catch: java.lang.Throwable -> L9d
                                    X.C0NFK.LJ(r0, r3)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r1 = "page_name"
                                    X.0MsS r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L9d
                                    r3.put(r1, r0)     // Catch: java.lang.Throwable -> L9d
                                    java.lang.String r1 = "enter_from"
                                    X.0MsS r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L9d
                                    X.0Mm6 r0 = r0.LJJIFFI     // Catch: java.lang.Throwable -> L9d
                                    if (r0 == 0) goto L8c
                                    java.lang.String r5 = r0.LIZ     // Catch: java.lang.Throwable -> L9d
                                L8c:
                                    r3.putOpt(r1, r5)     // Catch: java.lang.Throwable -> L9d
                                    X.0Mwm r0 = X.C589050Mwm.LIZ     // Catch: java.lang.Throwable -> L9d
                                    r0.getClass()     // Catch: java.lang.Throwable -> L9d
                                    X.C589050Mwm.LIZ(r3)     // Catch: java.lang.Throwable -> L9d
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
                                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9d
                                    goto Lae
                                L9d:
                                    r3 = move-exception
                                    java.lang.String r2 = "java/lang/Throwable"
                                    java.lang.String r1 = "c.b.a.sh.ma.f.ECMallFeed$preloadGeckoWhenShow$2$1$onFail$1"
                                    java.lang.String r0 = "ru"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
                                    kotlin.Result.m1866constructorimpl(r0)
                                Lae:
                                    com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = r3
                                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r5 = r0.LJIIZILJ
                                    X.0MwI r4 = new X.0MwI
                                    com.bytedance.geckox.OptionCheckUpdateParams r3 = r4
                                    java.lang.String r2 = r2
                                    com.bytedance.geckox.GeckoClient r1 = r5
                                    java.util.Map<java.lang.String, java.util.List<com.bytedance.geckox.model.CheckRequestBodyModel$TargetChannel>> r0 = r6
                                    r4.<init>()
                                    r0 = 60000(0xea60, double:2.9644E-319)
                                    r5.postDelayed(r4, r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC588730MwG.run():void");
                            }
                        });
                    }

                    @Override // X.C02IH
                    public final void LJIIJ() {
                        final ECMallFeed eCMallFeed = this.LIZJ;
                        TransmitHandler transmitHandler = eCMallFeed.LJIIZILJ;
                        final String str4 = channelName2;
                        final String str5 = accessKeyOnline;
                        final OptionCheckUpdateParams optionCheckUpdateParams2 = optionCheckUpdateParams;
                        transmitHandler.post(new Runnable() { // from class: X.0MwE
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[Catch: all -> 0x007a, TryCatch #0 {all -> 0x007a, blocks: (B:3:0x000a, B:5:0x002a, B:11:0x0037, B:13:0x003f, B:14:0x0045, B:16:0x0067, B:17:0x0069), top: B:22:0x000a }] */
                            /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r9 = this;
                                    java.lang.String r4 = "1"
                                    java.lang.String r1 = r1
                                    java.lang.String r8 = r2
                                    com.bytedance.geckox.OptionCheckUpdateParams r7 = r3
                                    com.bytedance.android.shopping.mall.feed.ECMallFeed r6 = r4
                                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7a
                                    r3.<init>()     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r0 = "channel_name"
                                    r3.put(r0, r1)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r0 = "access_key"
                                    r3.put(r0, r8)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r1 = "preload_status"
                                    java.lang.String r0 = "success"
                                    r3.put(r1, r0)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r0 = "preload_type"
                                    r3.put(r0, r4)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r2 = "tag"
                                    r5 = 0
                                    if (r7 == 0) goto L33
                                    java.util.Map r0 = r7.getCustomParam()     // Catch: java.lang.Throwable -> L7a
                                    if (r0 == 0) goto L33
                                    if (r8 != 0) goto L37
                                    goto L35
                                L33:
                                    r0 = r5
                                    goto L45
                                L35:
                                    java.lang.String r8 = ""
                                L37:
                                    java.lang.Object r1 = r0.get(r8)     // Catch: java.lang.Throwable -> L7a
                                    java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L7a
                                    if (r1 == 0) goto L33
                                    java.lang.String r0 = "load_tag"
                                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L7a
                                L45:
                                    r3.put(r2, r0)     // Catch: java.lang.Throwable -> L7a
                                    X.0NFK r2 = X.C0NFK.LIZ     // Catch: java.lang.Throwable -> L7a
                                    r1 = 0
                                    r0 = 6
                                    java.lang.String r0 = com.bytedance.android.shopping.mall.feed.ECMallFeed.LJIIJ(r6, r1, r0)     // Catch: java.lang.Throwable -> L7a
                                    r2.getClass()     // Catch: java.lang.Throwable -> L7a
                                    X.C0NFK.LJ(r0, r3)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r1 = "page_name"
                                    X.0MsS r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L7a
                                    r3.put(r1, r0)     // Catch: java.lang.Throwable -> L7a
                                    java.lang.String r1 = "enter_from"
                                    X.0MsS r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L7a
                                    X.0Mm6 r0 = r0.LJJIFFI     // Catch: java.lang.Throwable -> L7a
                                    if (r0 == 0) goto L69
                                    java.lang.String r5 = r0.LIZ     // Catch: java.lang.Throwable -> L7a
                                L69:
                                    r3.putOpt(r1, r5)     // Catch: java.lang.Throwable -> L7a
                                    X.0Mwm r0 = X.C589050Mwm.LIZ     // Catch: java.lang.Throwable -> L7a
                                    r0.getClass()     // Catch: java.lang.Throwable -> L7a
                                    X.C589050Mwm.LIZ(r3)     // Catch: java.lang.Throwable -> L7a
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
                                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7a
                                    goto L8b
                                L7a:
                                    r3 = move-exception
                                    java.lang.String r2 = "java/lang/Throwable"
                                    java.lang.String r1 = "c.b.a.sh.ma.f.ECMallFeed$preloadGeckoWhenShow$2$1$onSuccess$1"
                                    java.lang.String r0 = "ru"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
                                    kotlin.Result.m1866constructorimpl(r0)
                                L8b:
                                    kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
                                    X.0NFS r2 = X.C0NFS.LIZIZ
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "gecko update success, channel:"
                                    r1.append(r0)
                                    java.lang.String r0 = r1
                                    r1.append(r0)
                                    java.lang.String r0 = ",ak:"
                                    r1.append(r0)
                                    java.lang.String r0 = r2
                                    r1.append(r0)
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC588710MwE.run():void");
                            }
                        });
                    }
                });
                if (geckoClientFromRegister != null) {
                    geckoClientFromRegister.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJJJ(java.lang.String):void");
    }

    public static void LJJJJJL(ECMallFeed eCMallFeed, final Function0 function0) {
        eCMallFeed.getClass();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            eCMallFeed.LJIIZILJ.postDelayed(new Runnable() { // from class: X.0Mt3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, 0L);
        }
    }

    public final void LJJIL(long j, List list) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real start to load more fetch, apikey is ");
        sb.append(C589700Mxp.LJIIJ(list));
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        ECHybridDataEngine eCHybridDataEngine = this.LJJIZ;
        if (eCHybridDataEngine != null) {
            DataEngineExtKt.LIZ(eCHybridDataEngine, this.LJII, LJI(this.LJJJ, this.LJJJI, this.LJJJJJ, null, this.LJJJJJL), this.LIZJ.LJIL, list, new C2068807wp(null, Boolean.TRUE, null, 3), new C586050Mrw(this, j));
        }
    }

    public final void onSlideEvent(C586480Msd c586480Msd, String str) throws JSONException {
        String str2;
        String string;
        Integer numValueOf;
        Integer num;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("previous_page", this.LIZIZ.getGlobalProps().get("previous_page"));
        jSONObject.put("page_name", this.LIZIZ.getGlobalProps().get("page_name"));
        jSONObject.put("click_type", "draw");
        jSONObject.put("action", str);
        String string2 = null;
        if (c586480Msd != null) {
            str2 = c586480Msd.LIZIZ;
        } else {
            str2 = null;
        }
        jSONObject.put("tab_name", str2);
        if (c586480Msd != null && (num = c586480Msd.LIZLLL) != null) {
            string = num.toString();
        } else {
            string = null;
        }
        jSONObject.put("tab_type", string);
        if (c586480Msd != null) {
            numValueOf = Integer.valueOf(c586480Msd.LIZJ);
        } else {
            numValueOf = null;
        }
        jSONObject.put("order", numValueOf);
        if (c586480Msd != null) {
            string2 = Integer.valueOf(c586480Msd.LIZ).toString();
        }
        jSONObject.put("tab_id", string2);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_ecommerce_module_entrance", jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed", "onSlideEvent", "(Lcom/bytedance/android/shopping/mall/homepage/tools/CategoryTabItem;Ljava/lang/String;)V", "0");
    }

    public static String LJIIJ(ECMallFeed eCMallFeed, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return eCMallFeed.LIZIZ.EF(z, null);
    }

    public final void LJJJJZ(ECHybridListVO listVO, int i, boolean z) {
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        LJJJLL(listVO, i, z, true, "cache", false);
    }

    public final void LJ(String str, Function0 function0, boolean z) {
        int iLIZ = ((C584360MpD) this.LJIILLIIL.getValue()).LIZ(this.LIZJ.LIZJ);
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            } else if (!z) {
                LIZLLL(str, function0, true);
                return;
            } else {
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
        }
        LIZLLL(str, function0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIIJIL(String apiKey, String result, Map<String, ? extends Object> map) {
        String strLJJIIZ;
        C588210MvQ c588210MvQLIZ;
        DynamicApiDTO dynamicApiDTO;
        DynamicApiParamDTO bffDynamicStruct;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        if ((map == null && ((dynamicApiDTO = (DynamicApiDTO) GsonProtectorUtils.fromJson(new Gson(), result, DynamicApiDTO.class)) == null || (bffDynamicStruct = dynamicApiDTO.getBffDynamicStruct()) == 0 || (map = bffDynamicStruct.getDynamicParams()) == null)) || (strLJJIIZ = ToolsKt.LJJIIZ(map)) == null) {
            strLJJIIZ = "";
        }
        C588060MvB c588060MvB = this.LJII;
        if (c588060MvB != null && (c588210MvQLIZ = c588060MvB.LIZ()) != null) {
            c588210MvQLIZ.LIZLLL(apiKey, strLJJIIZ);
        }
    }

    public final void LIZLLL(String lastAction, Function0 function0, boolean z) {
        boolean z2;
        Object objCreateFailure;
        ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.LJJJJLL;
        eCMallFavoriteSectionHelper.getClass();
        Intrinsics.checkNotNullParameter(lastAction, "lastAction");
        if (eCMallFavoriteSectionHelper.LJIILLIIL.get(lastAction) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        eCMallFavoriteSectionHelper.LJIILLIIL.put(lastAction, C587370Mu4.LIZ);
        if (z2) {
            try {
                LJJJJ(lastAction);
                LJIIIZ(lastAction, function0, z);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm2", "checkFetchByUserRepeat", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && function0 != null) {
                function0.invoke();
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LJIIIZ(final String str, final Function0 function0, final boolean z) {
        if (this.LIZIZ.VA() && this.LLIIJLIL == null && this.LJJJIL) {
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.LJJJJLL;
            Integer num = this.LJJJJJ;
            if (num == null) {
                eCMallFavoriteSectionHelper.getClass();
            } else if (eCMallFavoriteSectionHelper.LJIIL.get(num.intValue())) {
                return;
            }
            LJJIIJZLJL();
            if (this.LJJJJZI == null) {
                this.LJJJJZI = new C587290Mtw(LJJJJIZL(), this);
            }
            C587290Mtw c587290Mtw = this.LJJJJZI;
            if (c587290Mtw != null) {
                c587290Mtw.LIZ(true);
            }
            List<String> listLJIJJ = LJIJJ();
            ECHybridDataEngine eCHybridDataEngine = this.LJJIZ;
            if (eCHybridDataEngine != null) {
                DataEngineExtKt.LIZ(eCHybridDataEngine, this.LJII, LJI(this.LJJJ, this.LJJJI, this.LJJJJJ, null, this.LJJJJJL), this.LIZJ.LJIL, listLJIJJ, null, new AbstractC586030Mru(this, str, z, function0) { // from class: X.0Ms1
                    public final String LIZJ;
                    public final boolean LIZLLL;
                    public final Function0<Unit> LJ;
                    public final String LJFF;
                    public final int LJI;
                    public final /* synthetic */ ECMallFeed LJII;

                    public final void LJI(boolean z2) {
                        String str2;
                        if (!this.LIZLLL) {
                            return;
                        }
                        if (this.LJII.LIZIZ.dS()) {
                            C020L.LIZ("block_instant", this.LIZJ, this.LJII.LIZJ.LIZJ, z2);
                            return;
                        }
                        if (!z2) {
                            str2 = "net_error";
                        } else {
                            str2 = null;
                        }
                        C020L.LIZ(str2, this.LIZJ, this.LJII.LIZJ.LIZJ, z2);
                        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), this.LJFF, this.LJII.LJIILLIIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", this.LIZJ)), false, false));
                    }

                    @Override // X.AbstractC586030Mru
                    public final void LIZ(String apiKey, Throwable t2) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        LJI(false);
                        Function0<Unit> function02 = this.LJ;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }

                    @Override // X.AbstractC586030Mru
                    public final void LJFF(ECHybridNetworkVO requestVO, String apiKey, String result) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                        if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
                            this.LJII.LJJII(result, requestVO, "fetch_by_user_behavior", null);
                            LJI(true);
                            Function0<Unit> function02 = this.LJ;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            this.LJII.LJJIJL(this.LJI);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this, "fetch_by_user_behavior");
                        Intrinsics.checkNotNullParameter(str, "lastActionInfo");
                        this.LJII = this;
                        this.LIZJ = str;
                        this.LIZLLL = z;
                        this.LJ = function0;
                        this.LJFF = "ec.allowInstantFetch";
                        String str2 = MallOptUtil.LIZ;
                        this.LJI = MallOptUtil.LJIIIIZZ(1, this.LIZJ.LIZJ);
                    }
                });
            }
        }
    }

    public final void LJJIZ(String lastActionInfo, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(lastActionInfo, "lastActionInfo");
        while (((ArrayList) this.LJJIJLIJ).size() >= this.LIZJ.LJIIZILJ && (!((ArrayList) this.LJJIJLIJ).isEmpty())) {
            ((ArrayList) this.LJJIJLIJ).remove(0);
        }
        ((ArrayList) this.LJJIJLIJ).add(lastActionInfo);
        if (((C584560MpX) MallOptUtil.LJI.getValue()).LIZ(this.LIZJ.LIZJ)) {
            this.LLIIZ = new RunnableC586620Msr(this, lastActionInfo, z, function0);
        } else {
            LJ(lastActionInfo, function0, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(X.C586530Msi r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<java.lang.Boolean> r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJIIIIZZ(X.0Msi, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):boolean");
    }

    public final void LJJJLZIJ(final String action, final C586480Msd c586480Msd, boolean z) {
        Object obj;
        String strJx;
        BaseViewHolder baseViewHolder;
        ECHybridListSectionVO eCHybridListSectionVO;
        ArrayList<ECHybridListItemVO> items;
        ECHybridListItemVO eCHybridListItemVO;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJJIL == null) {
            return;
        }
        ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.LJJJJLL;
        int i = c586480Msd.LIZ;
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) eCMallFavoriteSectionHelper.LJIIIIZZ).entrySet());
        if (entry != null && (eCHybridListSectionVO = (ECHybridListSectionVO) entry.getValue()) != null && (items = eCHybridListSectionVO.getItems()) != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            obj = eCHybridListItemVO.P;
        } else {
            obj = null;
        }
        if ((obj instanceof BaseViewHolder) && (baseViewHolder = (BaseViewHolder) obj) != null) {
            baseViewHolder.i2(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_id", Integer.valueOf(i))));
        }
        final ALambdaS84S0110000_14 aLambdaS84S0110000_14 = new ALambdaS84S0110000_14(this, z, 0);
        final ArrayList arrayList = new ArrayList();
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null) {
            List<View> listLIZJ = C589700Mxp.LIZJ(eCHybridListEngine.getRecyclerView());
            ArrayList arrayList2 = new ArrayList();
            int iMax = 0;
            for (Object obj2 : listLIZJ) {
                View view = (View) obj2;
                ECHybridListEngine eCHybridListEngine2 = this.LJJIL;
                if (eCHybridListEngine2 != null) {
                    RecyclerView.ViewHolder viewHolderFindContainingViewHolder = eCHybridListEngine2.getRecyclerView().findContainingViewHolder(view);
                    Intrinsics.checkNotNull(viewHolderFindContainingViewHolder, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                    int adapterPosition = viewHolderFindContainingViewHolder.getAdapterPosition();
                    iMax = Math.max(adapterPosition, iMax);
                    if (view.getTranslationX() == 0.0f) {
                        ECHybridListEngine eCHybridListEngine3 = this.LJJIL;
                        if (eCHybridListEngine3 != null) {
                            IDataResolver iDataResolver = (IDataResolver) eCHybridListEngine3.getAbility(IDataResolver.class);
                            if (iDataResolver != null) {
                                strJx = iDataResolver.Jx(adapterPosition);
                            } else {
                                strJx = null;
                            }
                            if (Intrinsics.areEqual(strJx, "favorite_section")) {
                                arrayList2.add(obj2);
                            }
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            arrayList.addAll(arrayList2);
            final Integer num = this.LJJJJJ;
            this.LJJJJJ = Integer.valueOf(c586480Msd.LIZ);
            ECHybridListEngine eCHybridListEngine4 = this.LJJIL;
            if (eCHybridListEngine4 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(eCHybridListEngine4.getRecyclerView(), new View.OnTouchListener() { // from class: X.0MtI
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
                ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper2 = this.LJJJJLL;
                Context context = LJJJJIZL();
                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeed$switchTab$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        ECMallFeed eCMallFeed = this.this$0;
                        ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper3 = eCMallFeed.LJJJJLL;
                        ECHybridListEngine eCHybridListEngine5 = eCMallFeed.LJJIL;
                        eCMallFavoriteSectionHelper3.getClass();
                        ECMallFavoriteSectionHelper.LJJII(eCHybridListEngine5, 1, 1);
                        if (!Intrinsics.areEqual(num, this.this$0.LJJJJJ)) {
                            this.this$0.LJJIIJZLJL();
                        }
                        aLambdaS84S0110000_14.invoke(new ALambdaS33S0300100_14(this.this$0, (ECMallFeed) num, (Integer) jCurrentTimeMillis, (long) arrayList, (List<View>) 0));
                        ECHybridListEngine eCHybridListEngine6 = this.this$0.LJJIL;
                        if (eCHybridListEngine6 != null) {
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(eCHybridListEngine6.getRecyclerView(), null);
                            this.this$0.onSlideEvent(c586480Msd, action);
                            return Unit.INSTANCE;
                        }
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                };
                eCMallFavoriteSectionHelper2.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(action, "action");
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                int screenWidth = UIUtils.getScreenWidth(context);
                if (Intrinsics.areEqual(action, "next") || Intrinsics.areEqual(action, "landing")) {
                    screenWidth = -screenWidth;
                }
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(screenWidth, arrayList, 3));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04YN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        function0.invoke();
                    }
                });
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
                return;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJLI(ECMallFeed eCMallFeed, C586530Msi c586530Msi, Function0 function0, int i) throws JSONException {
        if ((i & 1) != 0) {
            c586530Msi = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        eCMallFeed.getClass();
        eCMallFeed.LJIIIIZZ(c586530Msi, function0, new ALambdaS845S0100000_14(eCMallFeed, 229));
    }

    public final void LJJI(C587130Mtg jobResult, boolean z, Function0<Boolean> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(jobResult, "jobResult");
        LJJJJJL(this, new ALambdaS22S0410000_14(this, (ECMallFeed) function0, (Function0<Boolean>) z, (boolean) jobResult, (C587130Mtg) function02, (Function0<Unit>) 1));
    }

    public final void LJJIJIIJI(int i, int i2, int i3, int i4) throws JSONException {
        ECHybridListSectionVO eCHybridListSectionVO;
        Object obj;
        RecyclerView.ViewHolder viewHolder;
        View view;
        ECHybridListItemVO eCHybridListItemVO;
        String str;
        BaseViewHolder baseViewHolderLIZ;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI() && (!this.LJJJJLL.LJIIIIZZ.isEmpty())) {
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.LJJJJLL;
            ECHybridListEngine eCHybridListEngine = this.LJJIL;
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) eCMallFavoriteSectionHelper.LJIIIIZZ).entrySet());
            if (entry != null) {
                eCHybridListSectionVO = (ECHybridListSectionVO) entry.getValue();
            } else {
                eCHybridListSectionVO = null;
            }
            if (eCHybridListSectionVO == null) {
                if (eCHybridListEngine == null || (baseViewHolderLIZ = eCHybridListEngine.LIZ(0, "multi_in_one_section")) == null || (view = baseViewHolderLIZ.itemView) == null) {
                    return;
                }
            } else {
                View view2 = eCMallFavoriteSectionHelper.LJIIIZ;
                if (view2 != null && view2.isAttachedToWindow()) {
                    view = eCMallFavoriteSectionHelper.LJIIIZ;
                    if (view == null) {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else {
                    eCMallFavoriteSectionHelper.LJIIIZ = null;
                    ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO.getItems();
                    if (items != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
                        obj = eCHybridListItemVO.P;
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof BaseViewHolder) || (viewHolder = (RecyclerView.ViewHolder) obj) == null || (view = viewHolder.itemView) == null) {
                        return;
                    }
                }
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int height = iArr[1] + view.getHeight();
            if (i2 <= height || i4 <= height) {
                return;
            }
            if (i > i3) {
                str = "next";
            } else {
                str = "pre";
            }
            if (this.LJJJJLL.LJIIIZ()) {
                this.LIZIZ.qu("guess_you_like_change_tab", "guess_you_like_change_tab", new ALambdaS190S1100000_14(this, str, 14), AFLambdaS368S0000000_14.get$arr$(103));
            } else {
                onSlideEvent(null, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0217 A[PHI: r7
      0x0217: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v9 java.lang.String) binds: [B:34:0x0074, B:36:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0364 A[PHI: r6
      0x0364: PHI (r6v4 java.lang.Integer) = (r6v6 java.lang.Integer), (r6v7 java.lang.Integer), (r6v7 java.lang.Integer) binds: [B:221:0x0362, B:142:0x0232, B:144:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x033b A[EDGE_INSN: B:245:0x033b->B:206:0x033b BREAK  A[LOOP:3: B:200:0x0315->B:247:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076 A[PHI: r7
      0x0076: PHI (r7v9 java.lang.String) = (r7v0 java.lang.String), (r7v10 java.lang.String) binds: [B:34:0x0074, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJJII(java.lang.String r15, com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO r16, java.lang.String r17, com.bytedance.android.shopping.api.mall.model.HomePageDTO r18) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJII(java.lang.String, com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO, java.lang.String, com.bytedance.android.shopping.api.mall.model.HomePageDTO):java.lang.Integer");
    }

    public final void LJJLIIIIJ(final Integer num, final Long l, final boolean z, final String str, final Function0<Unit> function0) {
        C588210MvQ c588210MvQLIZ;
        boolean z2;
        PageCard pageCard;
        PageCard pageCard2;
        Integer num2 = this.LJJJJJ;
        if (num2 != null) {
            final int iIntValue = num2.intValue();
            C588060MvB c588060MvB = this.LJII;
            if (c588060MvB != null) {
                c588210MvQLIZ = c588060MvB.LIZ();
            } else {
                c588210MvQLIZ = null;
            }
            if (c588210MvQLIZ != null && (pageCard2 = c588210MvQLIZ.LIZIZ) != null && !pageCard2.LIZJ() && LJIILJJIL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c588210MvQLIZ != null && !z2 && (pageCard = c588210MvQLIZ.LIZIZ) != null && !pageCard.LIZ()) {
                c588210MvQLIZ.LJFF(CollectionsKt__CollectionsJVMKt.listOf("favorite_feed"), LJI(this.LJJJ, this.LJJJI, this.LJJJJJ, null, this.LJJJJJL), this.LIZJ.LJIL, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeed$updateFavoriteSection$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        this.this$0.LJJLI(iIntValue, num, l, z, str, false, function0);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                LJJLI(iIntValue, num, l, z, str, z2, function0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(boolean r17, com.bytedance.android.shopping.api.mall.model.HomePageDTO r18, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJJJZI(boolean, com.bytedance.android.shopping.api.mall.model.HomePageDTO, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final Map LJI(int i, int i2, Integer num, Integer num2, String str) throws JSONException {
        int iIntValue;
        int iIntValue2;
        IHybridECSdkService hybridECSdkService;
        String strJoinToString$default;
        ?? LJII;
        int iIntValue3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page_num", String.valueOf(i2 + 1));
        linkedHashMap.put("cursor", String.valueOf(i));
        linkedHashMap.put("recommend_back_up_offset", String.valueOf(this.LJJJJLL.LJIIZILJ));
        linkedHashMap.put("feed", this.LJJJLL);
        linkedHashMap.put("feedbacks", CollectionsKt___CollectionsKt.joinToString$default(this.LJJJLZIJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        LegouMallServiceDefaultImpl.LIZ().LJII();
        String str2 = this.LJJJJLL.LJIJ;
        if (str2 != null) {
            linkedHashMap.put("post_back", str2);
        }
        if (!this.LJJJJLL.LJIIIIZZ.isEmpty()) {
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.LJJJJLL;
            if (num != null && (iIntValue3 = num.intValue()) > 0) {
                eCMallFavoriteSectionHelper.getClass();
                LJII = new LinkedHashMap();
                Map map = (Map) ((LinkedHashMap) eCMallFavoriteSectionHelper.LJI).get(String.valueOf(iIntValue3));
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        LJII.put(entry.getKey(), CollectionsKt___CollectionsKt.joinToString$default(((LruCache) entry.getValue()).snapshot().keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    }
                }
            } else {
                LJII = eCMallFavoriteSectionHelper.LJII();
            }
            for (Map.Entry entry2 : LJII.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        } else {
            for (Map.Entry entry3 : ((LinkedHashMap) this.LJJJJLL.LJII()).entrySet()) {
                linkedHashMap.put(entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry entry4 : ((LinkedHashMap) this.LJJJJLL.LJI()).entrySet()) {
                linkedHashMap.put(entry4.getKey(), entry4.getValue());
            }
        }
        for (Map.Entry<String, Object> entry5 : this.LIZIZ.getGlobalProps().entrySet()) {
            String key = entry5.getKey();
            Object value = entry5.getValue();
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, value);
            }
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("tab_id", Integer.valueOf(iIntValue));
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 0;
        }
        linkedHashMap.put("tab_id", Integer.valueOf(iIntValue2));
        if (num != null) {
            jSONObject.put("tab_id", String.valueOf(num.intValue()));
        }
        if (str != null) {
            jSONObject.put("tab_name", str);
        }
        if (num2 != null) {
            jSONObject.put("tab_order", String.valueOf(num2.intValue()));
        }
        Map<String, String> mapWi = this.LIZIZ.Wi();
        Integer numValueOf = null;
        if (!mapWi.isEmpty()) {
            jSONObject.put("video_guide_mall", mapWi.get("video_guide_mall"));
            jSONObject.put("xtab_toast_info", mapWi.get("xtab_toast_info"));
        }
        linkedHashMap.put("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (this.LIZJ.LJIILLIIL) {
            if (((ArrayList) this.LJJIJLIJ).isEmpty()) {
                strJoinToString$default = "";
            } else {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LJJIJLIJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            linkedHashMap.put("last_actions", strJoinToString$default);
        }
        for (Map.Entry<String, Object> entry6 : this.LIZIZ.KG().entrySet()) {
            linkedHashMap.put(entry6.getKey(), entry6.getValue());
        }
        if (TextUtils.equals(this.LIZJ.LIZJ, "xtab_homepage") || TextUtils.equals(this.LIZJ.LIZJ, "order_homepage")) {
            C585860Mrd.LIZ.getClass();
            String str3 = C585860Mrd.LIZLLL;
            if (str3.length() > 0) {
                linkedHashMap.put("pitaya_info", str3);
            }
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            numValueOf = Integer.valueOf(hybridECSdkService.getHomePageMallSource());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                linkedHashMap.put("business_id", "30103");
            } else if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                linkedHashMap.put("business_id", "90247");
            }
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJII(C588560Mvz.LIZIZ, linkedHashMap, "request extra params is : ");
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r9, int r10, boolean r11, boolean r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJJLL(com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO, int, boolean, boolean, java.lang.String, boolean):void");
    }

    public final void LJJLI(final int i, final Integer num, final Long l, final boolean z, final String str, boolean z2, final Function0<Unit> function0) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C588590Mw2 c588590Mw2 = C588590Mw2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start update feed tab: ");
        sb.append(i);
        ECMallLogUtil.LIZLLL(c588590Mw2, StringBuilderCache.release(sb));
        this.LJJJJL.put(Integer.valueOf(i), Boolean.TRUE);
        boolean zLJIIIZ = this.LJJJJLL.LJIIIZ();
        this.LJJJJLL.LJJIII(i, this.LIZIZ.isAttached(), zLJIIIZ ? 1 : 0, this.LJJIL, z2, new Function3<Boolean, Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeed$updateFavoriteSection$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3) {
                final Long l2;
                Boolean bool4 = bool;
                final boolean zBooleanValue = bool2.booleanValue();
                final boolean zBooleanValue2 = bool3.booleanValue();
                Boolean bool5 = Boolean.FALSE;
                if (!Intrinsics.areEqual(bool4, bool5)) {
                    ECMallFeed eCMallFeed = this.this$0;
                    eCMallFeed.LJJJI = eCMallFeed.LJJJJLL.LJIILIIL(i);
                    ECMallFeed eCMallFeed2 = this.this$0;
                    eCMallFeed2.LJJJ = eCMallFeed2.LJJJJLL.LJIIJ(i);
                    ECMallFeed eCMallFeed3 = this.this$0;
                    eCMallFeed3.LJJJIL = eCMallFeed3.LJJJJLL.LJIIL(i);
                }
                if (bool4 != null) {
                    this.this$0.LJJJZ();
                    this.this$0.LJJJJL.put(Integer.valueOf(i), bool5);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                if (Intrinsics.areEqual(bool4, Boolean.TRUE) && (l2 = l) != null) {
                    final ECMallFeed eCMallFeed4 = this.this$0;
                    TransmitHandler transmitHandler = eCMallFeed4.LJIIZILJ;
                    final int i2 = i;
                    final Integer num2 = num;
                    final boolean z3 = z;
                    final String str2 = str;
                    transmitHandler.post(new Runnable() { // from class: X.0MsU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            Integer num3 = num2;
                            int i3 = i2;
                            Long l3 = l2;
                            boolean z4 = z3;
                            boolean z5 = zBooleanValue;
                            boolean z6 = zBooleanValue2;
                            String str3 = str2;
                            jSONObject.put("from_tab_id", num3);
                            jSONObject.put("to_tab_id", i3);
                            jSONObject.put("duration", System.currentTimeMillis() - l3.longValue());
                            jSONObject.put("is_force_refresh", z4 ? 1 : 0);
                            jSONObject.put("is_cache", z5 ? 1 : 0);
                            jSONObject.put("is_first", z6 ? 1 : 0);
                            jSONObject.put("click_type", str3);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("performance_mall_switch_tab", jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed$updateFavoriteSection$1$1", "run", "()V", "0");
                            if (((Boolean) eCMallFeed4.LJJI.getValue()).booleanValue() && eCMallFeed4.LJIILJJIL()) {
                                eCMallFeed4.LJJJJLL.LJIJI(i2);
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
        ECHybridListEngine eCHybridListEngine = this.LJJIL;
        if (eCHybridListEngine != null) {
            eCHybridListEngine.LJII = null;
            eCHybridListEngine.LJIIIIZZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJJJL(final com.bytedance.android.shopping.mall.feed.ECMallFeed r12, final java.lang.String r13, final int r14, boolean r15, float r16, X.C587200Mtn r17, int r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJJJL(com.bytedance.android.shopping.mall.feed.ECMallFeed, java.lang.String, int, boolean, float, X.0Mtn, int):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|2|(1:4)(1:6)|5|(12:82|7|(1:12)(1:11)|13|(2:15|17)(1:16)|18|(1:24)|25|(1:31)|32|(1:38)|39)|(1:41)(16:42|(1:44)|46|84|47|(7:49|50|(2:52|54)(1:53)|55|56|(2:58|61)(1:59)|62)(1:60)|63|66|(1:68)(1:77)|69|(1:71)(1:76)|72|(1:74)|75|80|81)|(1:46)|84|47|(0)(0)|63|66|(0)(0)|69|(0)(0)|72|(0)|75|80|81) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0120, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.sh.ma.f.ecm2", "rlomor", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r1));
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0 A[Catch: all -> 0x011f, TRY_LEAVE, TryCatch #1 {all -> 0x011f, blocks: (B:47:0x00d5, B:49:0x00e0, B:54:0x00f4, B:55:0x00fc, B:61:0x010a, B:62:0x0112, B:63:0x011b), top: B:84:0x00d5, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b A[Catch: Exception -> 0x0198, TryCatch #0 {Exception -> 0x0198, blocks: (B:7:0x0018, B:17:0x004c, B:18:0x0050, B:20:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0082, B:27:0x0086, B:29:0x008a, B:31:0x0090, B:32:0x009d, B:34:0x00a1, B:36:0x00a5, B:38:0x00ab, B:39:0x00b8, B:41:0x00bc, B:46:0x00cd, B:66:0x012c, B:68:0x013b, B:69:0x013d, B:71:0x0153, B:72:0x0155, B:74:0x0160, B:75:0x0162, B:65:0x0120, B:42:0x00c3, B:44:0x00c9, B:47:0x00d5, B:49:0x00e0, B:54:0x00f4, B:55:0x00fc, B:61:0x010a, B:62:0x0112, B:63:0x011b), top: B:82:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153 A[Catch: Exception -> 0x0198, TryCatch #0 {Exception -> 0x0198, blocks: (B:7:0x0018, B:17:0x004c, B:18:0x0050, B:20:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0082, B:27:0x0086, B:29:0x008a, B:31:0x0090, B:32:0x009d, B:34:0x00a1, B:36:0x00a5, B:38:0x00ab, B:39:0x00b8, B:41:0x00bc, B:46:0x00cd, B:66:0x012c, B:68:0x013b, B:69:0x013d, B:71:0x0153, B:72:0x0155, B:74:0x0160, B:75:0x0162, B:65:0x0120, B:42:0x00c3, B:44:0x00c9, B:47:0x00d5, B:49:0x00e0, B:54:0x00f4, B:55:0x00fc, B:61:0x010a, B:62:0x0112, B:63:0x011b), top: B:82:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0160 A[Catch: Exception -> 0x0198, TryCatch #0 {Exception -> 0x0198, blocks: (B:7:0x0018, B:17:0x004c, B:18:0x0050, B:20:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0082, B:27:0x0086, B:29:0x008a, B:31:0x0090, B:32:0x009d, B:34:0x00a1, B:36:0x00a5, B:38:0x00ab, B:39:0x00b8, B:41:0x00bc, B:46:0x00cd, B:66:0x012c, B:68:0x013b, B:69:0x013d, B:71:0x0153, B:72:0x0155, B:74:0x0160, B:75:0x0162, B:65:0x0120, B:42:0x00c3, B:44:0x00c9, B:47:0x00d5, B:49:0x00e0, B:54:0x00f4, B:55:0x00fc, B:61:0x010a, B:62:0x0112, B:63:0x011b), top: B:82:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(int r21, long r22, java.lang.Long r24, java.lang.Integer r25, java.lang.String r26, int r27, java.lang.Long r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.ECMallFeed.LJJJJI(int, long, java.lang.Long, java.lang.Integer, java.lang.String, int, java.lang.Long):void");
    }
}
