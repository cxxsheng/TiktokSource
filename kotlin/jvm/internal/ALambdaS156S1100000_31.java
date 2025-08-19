package kotlin.jvm.internal;

import O.O;
import X.AbstractC1530860ppZ;
import X.C1501060p3V;
import X.C1524050pea;
import X.C1525300pgb;
import X.C1556020qU9;
import X.C1558000qXL;
import X.C1558100qXV;
import X.C1558130qXY;
import X.C1559640qZz;
import X.C1559860qaL;
import X.C1559930qaS;
import X.C1559990qaY;
import X.C345870DaQ;
import X.InterfaceC1501050p3U;
import X.InterfaceC1524250peu;
import X.InterfaceC1548070qHK;
import Y.ACallableS125S0200000_31;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.perf.RifleAdPerfMonitor;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.live.lynx.ui.LiveLynxAlphaPlayer;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.RequestExecutor;
import com.bytedance.geckox.net.Response;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.iesgurd.core.ReportNode;
import com.bytedance.iesgurd.model.ResponseBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.widget.AdLightWebPageComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.aistream.SSERequestManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS156S1100000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, C1525300pgb c1525300pgb, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1525300pgb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, State state, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, DynamicComponentFetcher.LoadedHandler loadedHandler, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = loadedHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, AdLightWebPageComponent adLightWebPageComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = adLightWebPageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        ((C1558130qXY) obj).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        C1558100qXV fill = (C1558100qXV) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        LifecycleOwner lifecycleOwner;
        C1556020qU9 fill = (C1556020qU9) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        String str = aLambdaS156S1100000_31.s0;
        Intrinsics.checkNotNull(str);
        fill.LIZ(str);
        ComponentCallbacks2 componentCallbacks2 = (Activity) aLambdaS156S1100000_31.l1;
        if (componentCallbacks2 instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) componentCallbacks2;
        } else {
            lifecycleOwner = null;
        }
        fill.LIZIZ = lifecycleOwner;
        fill.LJ = false;
        fill.LIZLLL = Integer.valueOf(R.id._0f_res_0x7f0a0476);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        C1524050pea payload = (C1524050pea) obj;
        Intrinsics.checkNotNullParameter(payload, "payload");
        String str = aLambdaS156S1100000_31.s0;
        C1525300pgb c1525300pgb = (C1525300pgb) aLambdaS156S1100000_31.l1;
        if (str != null) {
            payload.LIZ.put("url", str);
        } else {
            payload.getClass();
        }
        InterfaceC1524250peu interfaceC1524250peu = null;
        if (c1525300pgb != null) {
            String str2 = c1525300pgb.LIZ;
            if (str2 != null) {
                payload.LIZ.put("sec_link_scene", str2);
            }
            if (c1525300pgb != null) {
                interfaceC1524250peu = c1525300pgb.LIZIZ;
            }
        }
        payload.LIZIZ = interfaceC1524250peu;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        C1556020qU9 fill = (C1556020qU9) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZLLL = Integer.valueOf(R.id._0f_res_0x7f0a0476);
        fill.LIZ(aLambdaS156S1100000_31.s0);
        fill.LIZIZ = ((AdLightWebPageComponent) aLambdaS156S1100000_31.l1).a.getFragment();
        fill.LIZJ = ((AdLightWebPageComponent) aLambdaS156S1100000_31.l1).a.getAweme();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("jsb_name", "registerBtmPage");
        jSONObject.put("btm", aLambdaS156S1100000_31.s0);
        String pageUrl = HybridContainerContextManager.INSTANCE.getPageUrl(((XCoreBridgeMethod) aLambdaS156S1100000_31.l1).getContextProviderFactory());
        if (pageUrl != null) {
            jSONObject.put("url", pageUrl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        String strOptString;
        CJJs2NativeEvent it = (CJJs2NativeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject params = it.getParams();
        if (params != null) {
            strOptString = params.optString("container_id");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, aLambdaS156S1100000_31.s0)) {
            ((State) aLambdaS156S1100000_31.l1).LIZLLL.set(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ACallableS125S0200000_31 aCallableS125S0200000_31 = new ACallableS125S0200000_31(it, (DynamicComponentFetcher.LoadedHandler) aLambdaS156S1100000_31.l1, 2);
        if (Intrinsics.areEqual(aLambdaS156S1100000_31.s0, SyncSampleEntry.TYPE)) {
            aCallableS125S0200000_31.call();
        } else {
            Task.call(aCallableS125S0200000_31, Task.BACKGROUND_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        ((Number) obj).longValue();
        if (((RifleAdPerfMonitor) aLambdaS156S1100000_31.l1).LJI.compareAndSet(false, true)) {
            ((RifleAdPerfMonitor) aLambdaS156S1100000_31.l1).LIZJ.put("load_fail", Long.valueOf(SystemClock.elapsedRealtime() - ((RifleAdPerfMonitor) aLambdaS156S1100000_31.l1).LIZ));
            ((RifleAdPerfMonitor) aLambdaS156S1100000_31.l1).LJIIJ();
        }
        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) aLambdaS156S1100000_31.l1;
        rifleAdPerfMonitor.LJ = aLambdaS156S1100000_31.s0;
        InterfaceC1548070qHK interfaceC1548070qHK = rifleAdPerfMonitor.LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadFailed               :: [error = ");
            sb.append(aLambdaS156S1100000_31.s0);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS156S1100000_31.l1).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.e(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        ReportInfo tracertTimeline = (ReportInfo) obj;
        Intrinsics.checkNotNullParameter(tracertTimeline, "tracertTimeline");
        try {
            JSONObject metrics = tracertTimeline.getMetrics();
            if (metrics != null) {
                LynxDevtool lynxDevtool = (LynxDevtool) aLambdaS156S1100000_31.l1;
                String str = aLambdaS156S1100000_31.s0;
                MonitorManager.LIZ.getClass();
                Method method = (Method) MonitorManager.LJIILJJIL.getValue();
                if (method != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, lynxDevtool, new Object[]{tracertTimeline.getEventName(), metrics});
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Report info to lynx devtool ");
                sb.append(str);
                sb.append(" : ");
                sb.append(metrics);
                StringBuilderCache.release(sb);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.MonitorManager$onTimingSetup$1$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        String resourcePath;
        XResourceLoadInfo it = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLynxAlphaPlayer liveLynxAlphaPlayer = (LiveLynxAlphaPlayer) aLambdaS156S1100000_31.l1;
        liveLynxAlphaPlayer.useResourceImg = true;
        liveLynxAlphaPlayer.resourceFrom = it.getResourceFrom();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load resource success: ");
        sb.append(it.getResourcePath());
        sb.append(", ");
        sb.append(it.getResourceType());
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        XResourceFrom resourceFrom = it.getResourceFrom();
        if (resourceFrom != null) {
            int i = C1559640qZz.LIZ[resourceFrom.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3 && (resourcePath = it.getResourcePath()) != null) {
                    ((LiveLynxAlphaPlayer) aLambdaS156S1100000_31.l1).legacySetSrc(resourcePath);
                }
            } else {
                String resourcePath2 = it.getResourcePath();
                if (resourcePath2 != null) {
                    LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = (LiveLynxAlphaPlayer) aLambdaS156S1100000_31.l1;
                    String str = aLambdaS156S1100000_31.s0;
                    Intrinsics.checkNotNull(str);
                    liveLynxAlphaPlayer2.resolveResAndTryPlay(resourcePath2, str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        HttpResponseCache httpResponseCache = (HttpResponseCache) obj;
        if (Intrinsics.areEqual(httpResponseCache.LIZIZ(), aLambdaS156S1100000_31.s0)) {
            ((Ref.ObjectRef) aLambdaS156S1100000_31.l1).element = Boolean.valueOf(httpResponseCache.LJ());
            return new Pair(Boolean.TRUE, Boolean.FALSE);
        }
        WeakReference<AbstractC1530860ppZ> weakReference = httpResponseCache.LJI;
        if (weakReference != null) {
            boolean zBooleanValue = false;
            if (weakReference.get() != null) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS156S1100000_31.l1;
                Boolean bool = (Boolean) objectRef.element;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                objectRef.element = Boolean.valueOf(httpResponseCache.LJ() | zBooleanValue);
            }
        }
        Boolean bool2 = Boolean.FALSE;
        return new Pair(bool2, bool2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) {
        long jLongValue;
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRequest error, ");
        sb.append(th.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS156S1100000_31.l1;
        Iterator<InterfaceC1501050p3U> it = ((C1501060p3V) objectRef.element).LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onError(((C1501060p3V) objectRef.element).LIZ, 1, String.valueOf(th.getMessage()));
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openRequest error, uniqueId = ");
        sb2.append(aLambdaS156S1100000_31.s0);
        sb2.append(", cost = ");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = ((C1501060p3V) ((Ref.ObjectRef) aLambdaS156S1100000_31.l1).element).LJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        sb2.append(jElapsedRealtime - jLongValue);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        SSERequestManager sSERequestManager = SSERequestManager.LIZ;
        String str = aLambdaS156S1100000_31.s0;
        sSERequestManager.getClass();
        C1501060p3V c1501060p3V = (C1501060p3V) ((ConcurrentHashMap) SSERequestManager.LIZIZ.getValue()).remove(str);
        if (c1501060p3V != null) {
            c1501060p3V.LIZIZ.clear();
            c1501060p3V.LIZLLL = null;
            c1501060p3V.LIZJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS156S1100000_31 aLambdaS156S1100000_31, Object obj) throws Throwable {
        Response response = (Response) obj;
        C1559860qaL c1559860qaL = ((UpdateRequest) aLambdaS156S1100000_31.l1).LIZLLL;
        c1559860qaL.LIZIZ = response.code;
        c1559860qaL.LJ = response.msg;
        int i = RequestExecutor.LJFF;
        c1559860qaL.LJFF = C1559990qaY.LIZ(response);
        GeckoLogger geckoLogger = GeckoLogger.LIZJ;
        GeckoLogger.LIZJ(ReportNode.CHECK_UPDATE_RESPONSE, O.C("response,logId: ", ((UpdateRequest) aLambdaS156S1100000_31.l1).LIZLLL.LJFF));
        if (response.code == 200) {
            C1559930qaS c1559930qaS = ((UpdateRequest) aLambdaS156S1100000_31.l1).LIZJ.LIZIZ;
            if (c1559930qaS != null) {
                synchronized (c1559930qaS) {
                    C1559930qaS.LIZJ = 0;
                }
            }
            try {
                UpdateRequest updateRequest = (UpdateRequest) aLambdaS156S1100000_31.l1;
                Object objFromJson = C345870DaQ.LIZIZ.LIZ.fromJson(response.body, ResponseBodyUpdate.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "GsonUtil.inst().gson().f…seBodyUpdate::class.java)");
                updateRequest.LJIIIIZZ = (ResponseBodyUpdate) objFromJson;
                return Unit.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.iesgurd.req1.UpdateRequest$doRequest$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                throw new Throwable(O.C("json parse failed, url: ", aLambdaS156S1100000_31.s0, ", msg: ", e.getMessage(), ", content: ", response.body));
            }
        }
        throw new Throwable(O.C("check update error, url: ", aLambdaS156S1100000_31.s0, ", code: ", Integer.valueOf(response.code), ", msg: ", response.msg));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(LiveLynxAlphaPlayer liveLynxAlphaPlayer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveLynxAlphaPlayer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(RifleAdPerfMonitor rifleAdPerfMonitor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = rifleAdPerfMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(UpdateRequest updateRequest, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = updateRequest;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(LynxDevtool lynxDevtool, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lynxDevtool;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(C1558000qXL c1558000qXL, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1558000qXL;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S1100000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<C1501060p3V> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S1100000_31(String str, XCoreBridgeMethod xCoreBridgeMethod, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = xCoreBridgeMethod;
    }
}
