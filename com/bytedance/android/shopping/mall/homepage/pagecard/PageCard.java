package com.bytedance.android.shopping.mall.homepage.pagecard;

import O.O;
import X.C0JY7;
import X.C0N0N;
import X.C588040Mv9;
import X.C588060MvB;
import X.C588230MvS;
import X.C588370Mvg;
import X.C589360MxH;
import X.C590460Mz3;
import X.C591350N1e;
import X.C592350N5a;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.pagecard.bridge.LynxSubscribeEventListBridge;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.DynamicParamsController;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.WhiteBoardDynamicParamsController;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonSyntaxException;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class PageCard {
    public ECLynxCard LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LJII;
    public Disposable LJIIJ;
    public boolean LJIILIIL;
    public volatile boolean LJIILJJIL;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(311));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(312));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(313));
    public ConcurrentHashMap<String, Map<String, Object>> LJI = new ConcurrentHashMap<>();
    public final ArrayList<ECEvent> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<Pair<String, Map<String, Object>>> LJIIIZ = new ArrayList<>();
    public final List<IECLynxCardLifeCycle> LJIIJJI = new ArrayList();
    public final C588230MvS LJIIL = new C588230MvS();

    static {
        new Object() { // from class: X.0MvU
        };
    }

    public final boolean LIZ() {
        if (((Number) this.LJ.getValue()).intValue() == 1 && ((WhiteBoardDynamicParamsController) this.LJFF.getValue()).LJI && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        DynamicParamsController dynamicParamsController = (DynamicParamsController) this.LIZLLL.getValue();
        if (dynamicParamsController.LIZJ.isEmpty() && dynamicParamsController.LIZ.isEmpty() && dynamicParamsController.LIZIZ.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(String eventName, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJ(C589360MxH.LIZIZ, new ALambdaS190S1100000_14(eventName, (String) map, (Map<String, ? extends Object>) 23));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        ECEvent eCEvent = new ECEvent(jCurrentTimeMillis, eventName, str, map, false, false);
        if (!this.LJIILIIL && z) {
            this.LJIIIIZZ.add(eCEvent);
        } else {
            ECEventCenter.enqueueEvent(eCEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0MvT] */
    public final void LIZIZ(final Context context, final ViewGroup container, final Lifecycle lifecycle, String str, final boolean z, final Map<String, ? extends Object> globalProps, final String bid, final Map<String, String> consumerMonitor, final Map<String, ? extends Object> map, String initData) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(consumerMonitor, "consumerMonitor");
        Intrinsics.checkNotNullParameter(initData, "initData");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C588060MvB.LIZJ.getClass();
        objectRef.element = C588040Mv9.LIZ();
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if (loaderUtils.isNotNullOrEmpty(str)) {
            objectRef.element = str;
            C588230MvS c588230MvS = this.LJIIL;
            c588230MvS.getClass();
            c588230MvS.LIZ.setSchemaType("settings");
        } else if (loaderUtils.isNotNullOrEmpty((String) objectRef.element)) {
            C588230MvS c588230MvS2 = this.LJIIL;
            c588230MvS2.getClass();
            c588230MvS2.LIZ.setSchemaType("default");
        } else {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C589360MxH c589360MxH = C589360MxH.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageCard load,schema = ");
        sb.append((String) objectRef.element);
        ECMallLogUtil.LIZLLL(c589360MxH, StringBuilderCache.release(sb));
        C588230MvS c588230MvS3 = this.LJIIL;
        boolean z2 = !z;
        c588230MvS3.LIZ.setTLoadStart(Long.valueOf(System.currentTimeMillis()));
        if (z2) {
            c588230MvS3.LIZ.setFirstLoad(1);
        } else {
            c588230MvS3.LIZ.setFirstLoad(2);
        }
        ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, lifecycle, container, ECMallGeckoResourceHelper.LIZ((String) t2));
        Object obj = globalProps.get("page_name");
        String str3 = null;
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        builder.pageName(str2);
        builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("ec.mallDynamicParamsChanged", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.mall.homepage.pagecard.PageCard$makeJsBridgeMap$1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map2) {
                String str4;
                Map<String, ? extends Object> map3 = map2;
                Intrinsics.checkNotNullParameter(map3, "map");
                PageCard pageCard = this.this$0;
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, O.C("pageCard handleUpdateApiParams  : ", ToolsKt.LJJIIZ(map3)));
                Object obj2 = map3.get("apiKey");
                Map map4 = null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    Object obj3 = map3.get("paramString");
                    if (obj3 instanceof String) {
                        str4 = (String) obj3;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        try {
                            Object objLIZIZ = C591350N1e.LIZIZ(str4, Map.class);
                            if (objLIZIZ instanceof Map) {
                                map4 = (Map) objLIZIZ;
                            }
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pag1.PageCard", "handleUpdateApiParams", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "pagecard handleUpdateApiParams with error params,params = ".concat(str4));
                        }
                        if (map4 != null && (!map4.isEmpty())) {
                            Map<String, Object> map5 = pageCard.LJI.get("apiKey");
                            if (map5 == null) {
                                pageCard.LJI.put(obj2, map4);
                            } else {
                                pageCard.LJI.put(obj2, MapsKt__MapsKt.plus(map5, map4));
                            }
                        }
                    }
                }
                return new LinkedHashMap();
            }
        }, "ec.mallDynamicParamsChanged"));
        pairArr[1] = TuplesKt.to("ec.mallFlushDynamicParam", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.mall.homepage.pagecard.PageCard$makeJsBridgeMap$2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map2) throws JSONException {
                Map map3;
                Map<String, ? extends Object> map4 = map2;
                Intrinsics.checkNotNullParameter(map4, "map");
                PageCard pageCard = this.this$0;
                pageCard.getClass();
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C589360MxH c589360MxH2 = C589360MxH.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pagecard  handleFlushApiParams  : ");
                sb2.append(ToolsKt.LJJIIZ(map4));
                ECMallLogUtil.LIZLLL(c589360MxH2, StringBuilderCache.release(sb2));
                Object obj2 = map4.get("params");
                if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                    for (Map.Entry entry : map3.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if ((value instanceof Map) && value != null) {
                            pageCard.LJI.put(key, value);
                        }
                    }
                }
                Disposable disposable = pageCard.LJIIJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                Function0<Unit> function0 = pageCard.LJII;
                if (function0 != null) {
                    function0.invoke();
                    pageCard.LJIIL.LIZ(true, false);
                    Lazy lazy3 = ECMallLogUtil.LIZ;
                    C589360MxH c589360MxH3 = C589360MxH.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("pagecard  asyncGetDynamicParams success ,data = ");
                    sb3.append(ToolsKt.LJJIIZ(map4));
                    ECMallLogUtil.LIZLLL(c589360MxH3, StringBuilderCache.release(sb3));
                }
                pageCard.LJII = null;
                return new LinkedHashMap();
            }
        }, "ec.mallFlushDynamicParam"));
        pairArr[2] = TuplesKt.to("ec.mallSyncDynamicParams", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.mall.homepage.pagecard.PageCard$makeJsBridgeMap$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map2) {
                Map<String, ? extends Object> map3 = map2;
                Intrinsics.checkNotNullParameter(map3, "map");
                ((DynamicParamsController) this.this$0.LIZLLL.getValue()).LIZIZ(map3);
                return new LinkedHashMap();
            }
        }, "ec.mallSyncDynamicParams"));
        ?? r4 = new C0JY7() { // from class: X.0MvT
            @Override // X.C0JY7
            public final void LIZ(String eventName, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ECLynxCard eCLynxCard = this.LIZ.LIZ;
                if (eCLynxCard != null) {
                    eCLynxCard.sendEventByMap(eventName, map2);
                }
            }
        };
        String str4 = this.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[3] = TuplesKt.to("ec.subscribeEventList", new LynxSubscribeEventListBridge(r4, str4, String.valueOf(hashCode()), new ALambdaS898S0100000_14(this, 261)));
        String str5 = this.LIZIZ;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[4] = TuplesKt.to("ec.unsubscribeEventList", new C0N0N(str5, String.valueOf(hashCode())));
        builder.ecBridgeMap(MapsKt__MapsKt.mutableMapOf(pairArr));
        builder.LJIJI = bid;
        builder.LJIJ = consumerMonitor;
        String str6 = this.LIZIZ;
        if (str6 == null) {
            str6 = "";
        }
        builder.sceneID(str6);
        Object obj2 = globalProps.get("page_name");
        if (obj2 instanceof String) {
            str3 = (String) obj2;
        }
        String str7 = this.LIZIZ;
        if (str7 == null) {
            str7 = "";
        }
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(str3, str7));
        builder.ecGlobalProps(globalProps);
        C588370Mvg c588370Mvg = C588370Mvg.LIZ;
        String str8 = this.LIZIZ;
        if (str8 == null) {
            str8 = "no scene";
        }
        builder.setLoadStrategy(C588370Mvg.LIZ(c588370Mvg, str8, 0, 6));
        final ECLynxCard eCLynxCard = this.LIZ;
        builder.lifecycle(new C590460Mz3(eCLynxCard) { // from class: X.0MvR
            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                IVerseService iVerseService;
                super.onFirstScreen();
                if (this.LIZ != null && (iVerseService = ECLynxCard.j) != null) {
                    iVerseService.getMallDebugService();
                }
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() {
                super.onRuntimeReady();
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, "pageCard onRuntimeReady");
                this.getClass();
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                this.getClass();
                C588230MvS c588230MvS4 = this.LJIIL;
                c588230MvS4.LIZ.setTLoadFinish(Long.valueOf(System.currentTimeMillis()));
                c588230MvS4.LIZ.setStatus(1);
                Iterator it = ((ArrayList) this.LJIIJJI).iterator();
                while (it.hasNext()) {
                    ((IECLynxCardLifeCycle) it.next()).onLoadSuccess();
                }
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, "pageCard onLoadSuccess");
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onReceivedError(LynxServiceError lynxServiceError) {
                super.onReceivedError(lynxServiceError);
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C589360MxH c589360MxH2 = C589360MxH.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pageCard onReceivedError , type = ");
                sb2.append(lynxServiceError);
                ECMallLogUtil.LIZLLL(c589360MxH2, StringBuilderCache.release(sb2));
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str9) throws JSONException {
                Intrinsics.checkNotNullParameter(type, "type");
                super.onLoadFailed(type, num, str9);
                if (!z) {
                    this.LIZIZ(context, container, lifecycle, objectRef.element, true, globalProps, bid, consumerMonitor, map, "");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, "pageCard onLoadFailed , retry");
                }
                C588230MvS c588230MvS4 = this.LJIIL;
                c588230MvS4.LIZ.setStatus(2);
                c588230MvS4.LIZ.setErrorCode(num);
                c588230MvS4.LIZ.setErrorMsg(str9);
                c588230MvS4.LIZIZ();
                Iterator it = ((ArrayList) this.LJIIJJI).iterator();
                while (it.hasNext()) {
                    ((IECLynxCardLifeCycle) it.next()).onLoadFailed(type, num, str9);
                }
                Lazy lazy3 = ECMallLogUtil.LIZ;
                C589360MxH c589360MxH2 = C589360MxH.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pageCard onLoadFailed , type = ");
                sb2.append(type);
                sb2.append(" , errorCode =");
                sb2.append(num);
                sb2.append(" , errorMsg = ");
                sb2.append(str9);
                ECMallLogUtil.LIZLLL(c589360MxH2, StringBuilderCache.release(sb2));
            }
        });
        if (initData.length() > 0) {
            builder.initData(initData);
        }
        if (map != null) {
            builder.rootGlobalProps(map);
        }
        ECLynxCard eCLynxCard2 = this.LIZ;
        if (eCLynxCard2 != null) {
            eCLynxCard2.load(builder.build());
        }
        this.LJIIL.LIZ.setTNativeLoadFinish(Long.valueOf(System.currentTimeMillis()));
    }
}
