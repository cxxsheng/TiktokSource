package kotlin.jvm.internal;

import X.C1022980ccP;
import X.C1022990ccQ;
import X.C1501880p4p;
import X.C1501890p4q;
import X.C1501900p4r;
import X.C1501910p4s;
import X.C1519360pX1;
import X.C1525890phY;
import X.C1546740qFB;
import X.C1546800qFH;
import X.C1546810qFI;
import X.C167H;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C16VJ;
import X.C16VK;
import X.C966870b9u;
import X.InterfaceC1492840oqF;
import X.InterfaceC20802916Lw;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.bdp.app.minigame.lynx.bdpservice.impl.BdpGameBulletServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.HttpResponseCache$updateFromOnline$1;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.PreloadJsConfig;
import com.bytedance.ies.bullet.service.base.PreloadResourceInfo;
import com.bytedance.ies.bullet.service.base.PreloadStrategy;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBizWebViewClientDelegate;
import com.ss.android.ugc.aweme.poi.bullet.MultiPoiPopupFragment;
import com.ss.android.ugc.aweme.trade.goods.collectguide.GuideFrequencyHelper;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS159S1200000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1200000_31(SSWebView sSWebView, SSWebView sSWebView2, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = sSWebView;
        this.s0 = sSWebView2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(PreLoadService preLoadService, String str, PreloadJsConfig preloadJsConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = preLoadService;
        this.s0 = str;
        this.l1 = preloadJsConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(InteractiveActivity interactiveActivity, Bundle bundle, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = interactiveActivity;
        this.l1 = bundle;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(AdBizWebViewClientDelegate adBizWebViewClientDelegate, WebView webView, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = adBizWebViewClientDelegate;
        this.l1 = webView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(MultiPoiPopupFragment multiPoiPopupFragment, FragmentManager fragmentManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = multiPoiPopupFragment;
        this.l1 = fragmentManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1200000_31(String str, String str2, Pair<String, Integer> pair, Uri uri) {
        super(0);
        this.$t = uri;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(JSONObject jSONObject, BdpGameBulletServiceImpl bdpGameBulletServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = bdpGameBulletServiceImpl;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        return Boolean.valueOf(((AdBizWebViewClientDelegate) aLambdaS159S1200000_31.l2).LJIILIIL(aLambdaS159S1200000_31.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        super/*androidx.fragment.app.DialogFragment*/.show((FragmentManager) aLambdaS159S1200000_31.l1, aLambdaS159S1200000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
        return C1525890phY.LIZIZ((Uri) aLambdaS159S1200000_31.l2, aLambdaS159S1200000_31.s0, ((UIShowConfig) aLambdaS159S1200000_31.l1).getSessionId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS159S1200000_31.l2).a;
        if (iGameContainer != null) {
            iGameContainer.onCreate((Bundle) aLambdaS159S1200000_31.l1, aLambdaS159S1200000_31.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        Map mapLIZ = C1501880p4p.LIZ((Map) aLambdaS159S1200000_31.l1, new ALambdaS903S0100000_19((JSONObject) aLambdaS159S1200000_31.l2, 63));
        if (!C16PJ.LIZJ() && C966870b9u.LIZ()) {
            C16VJ.LIZ(aLambdaS159S1200000_31.s0, mapLIZ);
        }
        return mapLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        Map mapLIZ = C1501900p4r.LIZ((Map) aLambdaS159S1200000_31.l1, new ALambdaS903S0100000_19((JSONObject) aLambdaS159S1200000_31.l2, 658));
        if (!C16PJ.LIZJ() && C966870b9u.LIZ()) {
            C16VK.LIZ(aLambdaS159S1200000_31.s0, mapLIZ);
        }
        return mapLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(aLambdaS159S1200000_31.s0, IPreRenderService.class);
        if (iPreRenderService != null) {
            iPreRenderService.preRender((Uri) aLambdaS159S1200000_31.l2, (Context) aLambdaS159S1200000_31.l1, ImSdkSlowDbOpCostLimitSettings.DEFAULT, new IPreRenderCallback() { // from class: X.0qDO
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str) {
                    Intrinsics.checkNotNullParameter(result, "result");
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("json recorded: ");
        sb.append(aLambdaS159S1200000_31.s0);
        sb.append(" for key:");
        sb.append((String) ((HttpResponseCache$updateFromOnline$1) aLambdaS159S1200000_31.l2).b.element);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("json recorded: ");
        sb.append(aLambdaS159S1200000_31.s0);
        sb.append(" for key:");
        sb.append((String) ((HttpResponseCache$updateFromOnline$1) aLambdaS159S1200000_31.l2).b.element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        C1519360pX1.LIZ((LokiComponentContextHolder) aLambdaS159S1200000_31.l1, aLambdaS159S1200000_31.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("params", ((ReadableMap) aLambdaS159S1200000_31.l2).toString())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS159S1200000_31 aLambdaS159S1200000_31) throws JSONException {
        TraceEvent.enableTrace();
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZLLL;
        String str = aLambdaS159S1200000_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(aLambdaS159S1200000_31.s0, MonitorManager.LJ);
        C1546740qFB.LIZIZ((Map) aLambdaS159S1200000_31.l2, c1546810qFILJJL, c1546800qFHLIZIZ);
        MonitorManager.LIZ(aLambdaS159S1200000_31.s0).addAndGet(1);
        MonitorManager.LJJIL(aLambdaS159S1200000_31.s0);
        MonitorManager.LJFF(aLambdaS159S1200000_31.s0).LIZIZ(null, C1546740qFB.LJFF(c1546810qFILJJL, c1546800qFHLIZIZ));
        LynxDevtool lynxDevtool = (LynxDevtool) aLambdaS159S1200000_31.l1;
        String str2 = aLambdaS159S1200000_31.s0;
        if (!TraceEvent.enableTrace() && lynxDevtool != null && lynxDevtool.LJFF() != null && MonitorManager.LJIILJJIL.getValue() != null) {
            MonitorManager.LJJJLL(monitorManager, str2, false, new ALambdaS156S1100000_31(lynxDevtool, str2, 1), null, false, 10);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        try {
            JSONObject jSONObject = (JSONObject) aLambdaS159S1200000_31.l1;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            Event event = new Event(aLambdaS159S1200000_31.s0, System.currentTimeMillis(), new ReadableMapImpl(jSONObject));
            EventCenter.enqueueEvent(event);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event_name=");
            sb.append(event.getEventName());
            sb.append(" param=");
            sb.append(jSONObject);
            BdpLogger.i("GameBullet_EVENT", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.bdp26.im.BdpGameBulletServiceImpl$publishBulletEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((BdpGameBulletServiceImpl) aLambdaS159S1200000_31.l2).getClass();
            BdpLogger.e("BdpGameBulletServiceImpl", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS159S1200000_31 r11) {
        /*
            java.lang.Object r8 = r11.l2
            com.bytedance.ies.bullet.kit.web.SSWebView r8 = (com.bytedance.ies.bullet.kit.web.SSWebView) r8
            java.lang.String r2 = r11.s0
            java.lang.Object r3 = r11.l1
            java.util.Map r3 = (java.util.Map) r3
            r5 = 0
            X.1JNY[] r1 = new X.C1JNY[r5]
            r4 = 8400104(0x802ce8, float:1.1771053E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r0 != 0) goto L51
            r0 = 3
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r5] = r2
            r0 = 1
            r9[r0] = r3
            r0 = 2
            r9[r0] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L51
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;Ljava/util/Map;[Lcom/bytedance/webx/ExtensionParam;)V"
            r11.<init>(r5, r0)
            r0 = -1424160654(0xffffffffab1d0872, float:-5.5789325E-13)
            r11.setHashTokenValue(r0)
            r11.psm = r5
            java.lang.String r6 = "com/bytedance/ies/bullet/kit/web/SSWebView"
            java.lang.String r7 = "loadUrl"
            java.lang.String r10 = "void"
            r5 = 8400104(0x802ce8, float:1.1771053E-38)
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L51
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            r8.LL(r2, r3, r1)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS159S1200000_31.invoke$4(kotlin.jvm.internal.ALambdaS159S1200000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS159S1200000_31 aLambdaS159S1200000_31) throws JSONException {
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((PreLoadService) aLambdaS159S1200000_31.l2).getBid(), "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        String str = aLambdaS159S1200000_31.s0;
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO));
        taskConfig.setChannel(str);
        taskConfig.setDynamic(2);
        taskConfig.setLoaderConfig(customLoaderConfig);
        String str2 = "";
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync("", taskConfig);
        if (resourceInfoLoadSync == null) {
            return null;
        }
        List list = (List) aLambdaS159S1200000_31.l1;
        PreLoadService preLoadService = (PreLoadService) aLambdaS159S1200000_31.l2;
        String str3 = aLambdaS159S1200000_31.s0;
        PreloadResourceInfo preloadResourceInfo = new PreloadResourceInfo(resourceInfoLoadSync.getSrcUri(), resourceInfoLoadSync.getFilePath(), resourceInfoLoadSync.isCache());
        if (list != null) {
            list.add(preloadResourceInfo);
        }
        String filePath = resourceInfoLoadSync.getFilePath();
        if (filePath != null) {
            str2 = filePath;
        }
        if (new File(str2).exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download gecko ");
            sb.append(str3);
            sb.append(" success");
            preLoadService.printInfo(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        String string;
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObjectLJ;
        List<String> listLJJJJLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1022990ccQ.LIZJ("product_id", aLambdaS159S1200000_31.s0, linkedHashMap);
        C1022990ccQ.LIZJ("source_id", (String) ((Pair) aLambdaS159S1200000_31.l1).getFirst(), linkedHashMap);
        Integer num = (Integer) ((Pair) aLambdaS159S1200000_31.l1).getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022990ccQ.LIZJ("source_type", string, linkedHashMap);
        DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = DeliveryGoodsDetailPrefetchDataManager.LIZ;
        try {
            objCreateFailure = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("poi_id");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.pd.del1.DeliveryGoodsDetailPrefetchDataManager$tryRequestGoodsDetailOpt$1$requestParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1022990ccQ.LIZJ("from_poi_id", (String) objCreateFailure, linkedHashMap);
        DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager2 = DeliveryGoodsDetailPrefetchDataManager.LIZ;
        try {
            objCreateFailure2 = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("order_id");
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.hos.p.plu.pd.del1.DeliveryGoodsDetailPrefetchDataManager$tryRequestGoodsDetailOpt$1$requestParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        C1022990ccQ.LIZJ("order_id", (String) objCreateFailure2, linkedHashMap);
        C1022990ccQ.LIZJ("collect_new_user_guide", String.valueOf(C1501890p4q.LIZ()), linkedHashMap);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        linkedHashMap.putAll(((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZIZ());
        String queryParameter = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("trace_session_id");
        if (queryParameter != null) {
            jSONObjectLJ = C167H.LJ(queryParameter);
        } else {
            jSONObjectLJ = null;
        }
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (listLJJJJLL = c16pi.LJJJJLL()) == null) {
            listLJJJJLL = C16PK.LIZIZ;
        }
        if (listLJJJJLL != null) {
            Uri uri = (Uri) aLambdaS159S1200000_31.l2;
            for (String str : listLJJJJLL) {
                String queryParameter2 = uri.getQueryParameter(str);
                if (queryParameter2 == null) {
                    if (jSONObjectLJ != null) {
                        queryParameter2 = jSONObjectLJ.optString(str);
                    } else {
                        queryParameter2 = null;
                    }
                }
                C1022990ccQ.LIZJ(str, queryParameter2, linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS159S1200000_31 aLambdaS159S1200000_31) {
        String string;
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObjectLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1022980ccP.LIZIZ("product_id", aLambdaS159S1200000_31.s0, linkedHashMap);
        C1022980ccP.LIZIZ("source_id", (String) ((Pair) aLambdaS159S1200000_31.l1).getFirst(), linkedHashMap);
        Integer num = (Integer) ((Pair) aLambdaS159S1200000_31.l1).getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022980ccP.LIZIZ("source_type", string, linkedHashMap);
        com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ;
        try {
            objCreateFailure = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("poi_id");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.DeliveryGoodsDetailPrefetchDataManager$tryRequestGoodsDetailOpt$1$requestParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1022980ccP.LIZIZ("from_poi_id", (String) objCreateFailure, linkedHashMap);
        com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager2 = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ;
        try {
            objCreateFailure2 = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("order_id");
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.DeliveryGoodsDetailPrefetchDataManager$tryRequestGoodsDetailOpt$1$requestParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        C1022980ccP.LIZIZ("order_id", (String) objCreateFailure2, linkedHashMap);
        Lazy<InterfaceC20802916Lw> lazy = GuideFrequencyHelper.LIZ;
        C1022980ccP.LIZIZ("collect_new_user_guide", String.valueOf(C1501910p4s.LIZ()), linkedHashMap);
        String queryParameter = ((Uri) aLambdaS159S1200000_31.l2).getQueryParameter("trace_session_id");
        if (queryParameter != null) {
            jSONObjectLJ = C167H.LJ(queryParameter);
        } else {
            jSONObjectLJ = null;
        }
        List<String> listLJIIIIZZ = C16PJ.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            Uri uri = (Uri) aLambdaS159S1200000_31.l2;
            for (String str : listLJIIIIZZ) {
                String queryParameter2 = uri.getQueryParameter(str);
                if (queryParameter2 == null) {
                    if (jSONObjectLJ != null) {
                        queryParameter2 = jSONObjectLJ.optString(str);
                    } else {
                        queryParameter2 = null;
                    }
                }
                C1022980ccP.LIZIZ(str, queryParameter2, linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS159S1200000_31 aLambdaS159S1200000_31) throws JSONException {
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((PreLoadService) aLambdaS159S1200000_31.l2).getBid(), "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setCdnUrl(aLambdaS159S1200000_31.s0);
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.CDN));
        taskConfig.setDynamic(2);
        taskConfig.setLoaderConfig(customLoaderConfig);
        String str = "";
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync("", taskConfig);
        if (resourceInfoLoadSync == null) {
            return null;
        }
        List list = (List) aLambdaS159S1200000_31.l1;
        PreLoadService preLoadService = (PreLoadService) aLambdaS159S1200000_31.l2;
        String str2 = aLambdaS159S1200000_31.s0;
        PreloadResourceInfo preloadResourceInfo = new PreloadResourceInfo(resourceInfoLoadSync.getSrcUri(), resourceInfoLoadSync.getFilePath(), resourceInfoLoadSync.isCache());
        if (list != null) {
            list.add(preloadResourceInfo);
        }
        String filePath = resourceInfoLoadSync.getFilePath();
        if (filePath != null) {
            str = filePath;
        }
        if (new File(str).exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download cdn ");
            sb.append(str2);
            sb.append(" success");
            preLoadService.printInfo(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS159S1200000_31 aLambdaS159S1200000_31) throws JSONException {
        InputStream inputStreamProvideInputStream;
        Throwable th = null;
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((PreLoadService) aLambdaS159S1200000_31.l2).getBid(), "default_bid");
        String str = aLambdaS159S1200000_31.s0;
        TaskConfig taskConfig = new TaskConfig("");
        PreloadJsConfig preloadJsConfig = (PreloadJsConfig) aLambdaS159S1200000_31.l1;
        taskConfig.setResTag("external_js");
        try {
            Uri uri = Uri.parse(preloadJsConfig.getUrl());
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String cdn = ExtKt.getCDN(uri, "default_bid");
            if (cdn != null) {
                taskConfig.setCdnUrl(cdn);
            }
            String queryParameter = uri.getQueryParameter("channel");
            if (queryParameter != null) {
                taskConfig.setChannel(queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter2 != null) {
                taskConfig.setBundle(queryParameter2);
            }
            taskConfig.setDynamic(1);
            String queryParameter3 = uri.getQueryParameter("dynamic");
            if (queryParameter3 != null) {
                taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter3)));
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.bul.se.pre1.PreLoadService$preloadJs$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(str, taskConfig);
        if (resourceInfoLoadSync == null || (inputStreamProvideInputStream = resourceInfoLoadSync.provideInputStream()) == null) {
            return null;
        }
        try {
            byte[] bytes = ByteStreamsKt.readBytes(inputStreamProvideInputStream);
            CloseableKt.closeFinally(inputStreamProvideInputStream, null);
            return bytes;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d7 A[PHI: r6 r14 r16
      0x01d7: PHI (r6v3 char) = (r6v2 char), (r6v9 char) binds: [B:64:0x01c8, B:67:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d7: PHI (r14v3 char) = (r14v2 char), (r14v7 char) binds: [B:64:0x01c8, B:67:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d7: PHI (r16v1 char) = (r16v0 char), (r16v5 char) binds: [B:64:0x01c8, B:67:0x01d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS159S1200000_31 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS159S1200000_31.invoke$10(kotlin.jvm.internal.ALambdaS159S1200000_31):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(LokiComponentContextHolder lokiComponentContextHolder, String str, ReadableMap readableMap, int i) {
        super(0);
        this.$t = i;
        this.l1 = lokiComponentContextHolder;
        this.s0 = str;
        this.l2 = readableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1200000_31(Map map, Map<String, String> map2, String str, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l1 = map;
        this.s0 = map2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1200000_31(String str, String str2, Map<String, Object> map, LynxDevtool lynxDevtool) {
        super(0);
        this.$t = lynxDevtool;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(String str, PreLoadService preLoadService, PreloadStrategy preloadStrategy, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = preLoadService;
        this.l1 = preloadStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(String str, Uri uri, Context context, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = uri;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(String str, Uri uri, UIShowConfig uIShowConfig, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = uri;
        this.l1 = uIShowConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S1200000_31(String str, HttpResponseCache$updateFromOnline$1 httpResponseCache$updateFromOnline$1, File file, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = httpResponseCache$updateFromOnline$1;
        this.l1 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS159S1200000_31(PreLoadService preLoadService, PreLoadService preLoadService2, String str, List<PreloadResourceInfo> list) {
        super(0);
        this.$t = list;
        this.l2 = preLoadService;
        this.s0 = preLoadService2;
        this.l1 = str;
    }
}
