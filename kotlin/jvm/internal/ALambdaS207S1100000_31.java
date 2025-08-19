package kotlin.jvm.internal;

import X.AbstractC1524090pee;
import X.C03BY;
import X.C1224980hsD;
import X.C1519360pX1;
import X.C1519400pX5;
import X.C1523850peG;
import X.C1523870peI;
import X.C1524030peY;
import X.C1525210pgS;
import X.C1539550q3a;
import X.C1546850qFM;
import X.C1575310qzG;
import X.InterfaceC21510018zv;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.SHCreateDSLViewCallback;
import com.bytedance.android.ad.sheo.SHEngineBuilder;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.anniex.monitor.AnnieXCardScene;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_lynx.anniex.AnnieXLokiBridgeCallback;
import com.bytedance.ies.android.loki_lynx.bridge.LokiBridgeModule;
import com.bytedance.ies.android.loki_sheo.LokiSheoView;
import com.bytedance.ies.argus.api.params.ArgusWebResourceRequestParams;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfig;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletLogger$onLog$1$WhenMappings;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS207S1100000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(GeckoFetcher.AnonymousClass4.AnonymousClass1 anonymousClass1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(LokiBridgeModule.AnonymousClass3 anonymousClass3, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass3;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(PrefetchConfig prefetchConfig, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = prefetchConfig;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(InteractiveActivity interactiveActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(String str, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(String str, Response response, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(String str, ArgusWebResourceRequestParams argusWebResourceRequestParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = argusWebResourceRequestParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(Throwable th, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = th;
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

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        JSONObject jSONObject = new JSONObject();
        C1523870peI c1523870peI = (C1523870peI) aLambdaS207S1100000_31.l1;
        String str = aLambdaS207S1100000_31.s0;
        C03BY.LIZJ("origin_sec_link_scene", c1523870peI.LIZLLL, jSONObject);
        C03BY.LIZJ("sec_link_scene", str, jSONObject);
        C03BY.LIZIZ("url", c1523870peI.LIZJ, jSONObject);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        final C1524030peY<REWRITE_PAYLOAD> c1524030peY = ((AspectContext.a) aLambdaS207S1100000_31.l1).LIZIZ;
        final String str = aLambdaS207S1100000_31.s0;
        return new C1525210pgS(new AbstractC1524090pee(c1524030peY, str) { // from class: X.0peZ
            public final String LIZ;
            public final /* synthetic */ C1524030peY<REWRITE_PAYLOAD> LIZIZ;

            @Override // X.AbstractC1524090pee
            public final Object LJ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                int iHashCode = key.hashCode();
                if (iHashCode != -1422950858) {
                    if (iHashCode != 3237038) {
                        if (iHashCode == 556642914 && key.equals("rewritePayload")) {
                            REWRITE_PAYLOAD rewrite_payload = this.LIZIZ.LIZIZ;
                            if (rewrite_payload != 0) {
                                return rewrite_payload.LIZ;
                            }
                            return null;
                        }
                    } else if (key.equals("info")) {
                        return this.LIZIZ.LJFF;
                    }
                } else if (key.equals("action")) {
                    return this.LIZIZ.LIZ.getStrValue();
                }
                return Unit.INSTANCE;
            }

            {
                Intrinsics.checkNotNullParameter(str, "ruleName");
                this.LIZ = str;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // X.AbstractC1524090pee
            public final boolean LJFF(Object value, String key) {
                String str2;
                HashMap map;
                REWRITE_PAYLOAD rewrite_payload;
                Integer num;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                boolean zLJLJLLL = false;
                switch (key.hashCode()) {
                    case -1422950858:
                        if (key.equals("action")) {
                            ArgusVerifyAction argusVerifyAction = ArgusVerifyAction.PASS;
                            if (Intrinsics.areEqual(value, argusVerifyAction.getStrValue())) {
                                this.LIZIZ.LIZ = argusVerifyAction;
                                return true;
                            }
                            ArgusVerifyAction argusVerifyAction2 = ArgusVerifyAction.REWRITE;
                            if (Intrinsics.areEqual(value, argusVerifyAction2.getStrValue())) {
                                this.LIZIZ.LIZ = argusVerifyAction2;
                                return true;
                            }
                            ArgusVerifyAction argusVerifyAction3 = ArgusVerifyAction.BLOCK;
                            if (Intrinsics.areEqual(value, argusVerifyAction3.getStrValue())) {
                                this.LIZIZ.LIZ = argusVerifyAction3;
                                return true;
                            }
                        }
                        return zLJLJLLL;
                    case -934964668:
                        if (key.equals(MiPushCommandMessage.KEY_REASON) && (value instanceof String) && (str2 = (String) value) != null) {
                            C1524030peY<REWRITE_PAYLOAD> c1524030peY2 = this.LIZIZ;
                            c1524030peY2.getClass();
                            c1524030peY2.LIZLLL = str2;
                            return true;
                        }
                        return zLJLJLLL;
                    case 3237038:
                        if (key.equals("info") && (value instanceof HashMap)) {
                            C1524030peY<REWRITE_PAYLOAD> c1524030peY3 = this.LIZIZ;
                            String key2 = this.LIZ;
                            c1524030peY3.getClass();
                            Intrinsics.checkNotNullParameter(key2, "key");
                            c1524030peY3.LJFF.put(key2, value);
                            return true;
                        }
                        return zLJLJLLL;
                    case 556642914:
                        if (key.equals("rewritePayload") && (value instanceof HashMap) && (map = (HashMap) value) != null && (rewrite_payload = this.LIZIZ.LIZIZ) != 0) {
                            for (Map.Entry entry : map.entrySet()) {
                                Object k = entry.getKey();
                                Object value2 = entry.getValue();
                                if ((k instanceof String) && k != null && value2 != null) {
                                    Intrinsics.checkNotNullExpressionValue(k, "k");
                                    zLJLJLLL = rewrite_payload.LJLJLLL(value2, (String) k);
                                }
                            }
                        }
                        return zLJLJLLL;
                    case 722137681:
                        if (key.equals("reasonCode") && (value instanceof Integer) && (num = (Integer) value) != null) {
                            this.LIZIZ.LJ = num.intValue();
                            return true;
                        }
                        return zLJLJLLL;
                    default:
                        return zLJLJLLL;
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS207S1100000_31.l1).a;
        if (iGameContainer != null) {
            iGameContainer.onInteractionGameFail(-1, aLambdaS207S1100000_31.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = aLambdaS207S1100000_31.s0;
        monitorManager.getClass();
        MonitorManager.LJFF(str).LJIIJJI = new C1224980hsD((Uri) aLambdaS207S1100000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        WeakReference<IAnnieXLifeCycle> weakReference = ((C1539550q3a) aLambdaS207S1100000_31.l1).f;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = ((C1539550q3a) aLambdaS207S1100000_31.l1).g;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onLoadFailed(annieXLynxView, aLambdaS207S1100000_31.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        LokiBridgeModule.AnonymousClass3 anonymousClass3 = (LokiBridgeModule.AnonymousClass3) aLambdaS207S1100000_31.l1;
        C1519360pX1.LIZ(anonymousClass3.LIZJ, anonymousClass3.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", aLambdaS207S1100000_31.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        boolean zLIZ;
        ArgusWebResourceRequestParams argusWebResourceRequestParams;
        String str;
        String str2 = aLambdaS207S1100000_31.s0;
        if (str2 != null && (str = (argusWebResourceRequestParams = (ArgusWebResourceRequestParams) aLambdaS207S1100000_31.l1).LJIIIIZZ) != null) {
            zLIZ = new C1523850peG().LIZ(str2, str, (String) argusWebResourceRequestParams.LJIIIZ.getValue());
        } else {
            zLIZ = false;
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("命中预取配置缓存: ");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((PrefetchConfig) aLambdaS207S1100000_31.l1).LIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(", identifier: ");
        sb.append(aLambdaS207S1100000_31.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        int i = BulletLogger$onLog$1$WhenMappings.$EnumSwitchMapping$0[((LogLevel) aLambdaS207S1100000_31.l1).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    BulletLogger.INSTANCE.innerLogI(aLambdaS207S1100000_31.s0);
                } else {
                    BulletLogger.INSTANCE.innerLogW(aLambdaS207S1100000_31.s0);
                }
            } else {
                BulletLogger.INSTANCE.innerLogE(aLambdaS207S1100000_31.s0);
            }
        } else {
            BulletLogger.INSTANCE.innerLogD(aLambdaS207S1100000_31.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReject: ");
        sb.append(((Throwable) aLambdaS207S1100000_31.l1).getMessage());
        sb.append(", extra: ");
        sb.append(aLambdaS207S1100000_31.s0);
        bulletLogger.innerLogE(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download failed with accessKey=");
        sb.append(GeckoFetcher.AnonymousClass4.this.$loaderConfig.getAccessKey());
        sb.append(",channel = ");
        sb.append(aLambdaS207S1100000_31.s0);
        sb.append(",bundle = ");
        sb.append(GeckoFetcher.AnonymousClass4.this.$bundle);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateSuccess with accessKey=");
        sb.append(GeckoFetcher.AnonymousClass4.this.$loaderConfig.getAccessKey());
        sb.append(", channel=");
        sb.append(aLambdaS207S1100000_31.s0);
        sb.append(",bundle=");
        sb.append(GeckoFetcher.AnonymousClass4.this.$bundle);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("redirect to ");
        sb.append(aLambdaS207S1100000_31.s0);
        sb.append(", source url: ");
        sb.append(((Response) aLambdaS207S1100000_31.l1).LJIILLIIL.getOriginUrl());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        AnnieXLokiBridgeCallback annieXLokiBridgeCallback = (AnnieXLokiBridgeCallback) aLambdaS207S1100000_31.l1;
        C1519360pX1.LIZ(annieXLokiBridgeCallback.LIZJ, annieXLokiBridgeCallback.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", aLambdaS207S1100000_31.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        AnnieXLokiBridgeCallback annieXLokiBridgeCallback = (AnnieXLokiBridgeCallback) aLambdaS207S1100000_31.l1;
        C1519360pX1.LIZ(annieXLokiBridgeCallback.LIZJ, annieXLokiBridgeCallback.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", aLambdaS207S1100000_31.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        LokiBridgeModule.AnonymousClass3 anonymousClass3 = (LokiBridgeModule.AnonymousClass3) aLambdaS207S1100000_31.l1;
        C1519360pX1.LIZ(anonymousClass3.LIZJ, anonymousClass3.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", aLambdaS207S1100000_31.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        AnnieXCardScene annieXCardScene = (AnnieXCardScene) aLambdaS207S1100000_31.l1;
        if (annieXCardScene != AnnieXCardScene.NEW && annieXCardScene != AnnieXCardScene.RELOAD && annieXCardScene != AnnieXCardScene.REUSE) {
            if (annieXCardScene == AnnieXCardScene.RESET_DATA || annieXCardScene == AnnieXCardScene.UPDATE_DATA || annieXCardScene == AnnieXCardScene.SSR) {
                C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS207S1100000_31.s0);
                if (c1546850qFM != null) {
                    c1546850qFM.LIZJ = "success";
                }
            }
        } else {
            Map<String, C1546850qFM> map = MonitorManager.LJIIJ;
            C1546850qFM c1546850qFM2 = (C1546850qFM) ((LinkedHashMap) map).get(aLambdaS207S1100000_31.s0);
            if (c1546850qFM2 != null) {
                c1546850qFM2.LIZJ = "cancel";
            }
            C1546850qFM c1546850qFM3 = (C1546850qFM) ((LinkedHashMap) map).get(aLambdaS207S1100000_31.s0);
            if (c1546850qFM3 != null) {
                c1546850qFM3.LIZJ = "load_template_start";
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS207S1100000_31 aLambdaS207S1100000_31) throws Throwable {
        String lowerCase;
        PreloadType preloadType;
        String queryParameter = ((Uri) aLambdaS207S1100000_31.l1).getQueryParameter("loader_name");
        if (queryParameter != null) {
            lowerCase = queryParameter.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "forest")) {
            BdpLogger.d("BdpDynamicContainerServicePlugImpl", "preload useForest=true");
            boolean zAreEqual = Intrinsics.areEqual(((Uri) aLambdaS207S1100000_31.l1).getQueryParameter("enable_preload"), "all");
            String host = ((Uri) aLambdaS207S1100000_31.l1).getHost();
            if (host != null && StringsKt__StringsJVMKt.startsWith$default(host, "webview", false, 2, null)) {
                preloadType = PreloadType.WEB;
            } else {
                preloadType = PreloadType.LYNX;
            }
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            String string = ((Uri) aLambdaS207S1100000_31.l1).toString();
            Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
            ForestLoader.LJ(forestLoader, null, string, zAreEqual, null, preloadType, true, "micro_app", null, false, 897);
        } else {
            BdpLogger.d("BdpDynamicContainerServicePlugImpl", "PreloadV2.preload");
            PreloadV2 preloadV2 = PreloadV2.LIZ;
            String string2 = ((Uri) aLambdaS207S1100000_31.l1).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "schema.toString()");
            String str = aLambdaS207S1100000_31.s0;
            preloadV2.getClass();
            PreloadV2.LJFF(string2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(final ALambdaS207S1100000_31 aLambdaS207S1100000_31) {
        Object objCreateFailure;
        int iIntValue;
        int iIntValue2;
        int i;
        InterfaceC21510018zv interfaceC21510018zv;
        Integer height;
        Integer width;
        InterfaceC21510018zv interfaceC21510018zv2;
        try {
            LokiComponentMonitorSession componentMonitorSession = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.loadTemplateFinish();
            }
            LokiComponentContextHolder contextHolder = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder();
            C1519400pX5 c1519400pX5 = contextHolder.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv2 = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                contextHolder.LJ.LJIIIIZZ().onLoadTemplateFinish(interfaceC21510018zv2);
            }
            LokiSheoView.LIZ((LokiSheoView) aLambdaS207S1100000_31.l1, "初始化Sheo引擎");
            Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
            LokiComponentMonitorSession componentMonitorSession2 = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().getComponentMonitorSession();
            if (componentMonitorSession2 != null) {
                linkedHashMap = componentMonitorSession2.LJJIIJ.LIZIZ;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap.put("lokiComponentId", componentMonitorSession2.LJJIFFI);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "android");
            LokiLayoutParams layout = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().LJFF.getLayout();
            int i2 = 0;
            if (layout != null && (width = layout.getWidth()) != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 0;
            }
            LokiLayoutParams layout2 = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().LJFF.getLayout();
            if (layout2 != null && (height = layout2.getHeight()) != null) {
                iIntValue2 = height.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue > 0) {
                i = 1;
            } else {
                i = 0;
            }
            if (iIntValue2 > 0) {
                i2 = 1;
            }
            LokiSheoView lokiSheoView = (LokiSheoView) aLambdaS207S1100000_31.l1;
            SHEngineBuilder sHEngineBuilder = new SHEngineBuilder(lokiSheoView.LJII);
            sHEngineBuilder.lifecycleListener(((LokiSheoView) aLambdaS207S1100000_31.l1).LJI);
            sHEngineBuilder.jsbHandler(new C1575310qzG(((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder()));
            sHEngineBuilder.commonMonitorParams(linkedHashMap);
            sHEngineBuilder.size(iIntValue, iIntValue2, i, i2);
            String businessData = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().LJFF.getBusinessData();
            if (businessData == null) {
                businessData = "";
            }
            sHEngineBuilder.componentData(businessData);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "globalProps.toString()");
            sHEngineBuilder.globalProps(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            lokiSheoView.LIZIZ = sHEngineBuilder.build();
            LokiComponentMonitorSession componentMonitorSession3 = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder().getComponentMonitorSession();
            if (componentMonitorSession3 != null) {
                componentMonitorSession3.renderPageStart();
            }
            LokiComponentContextHolder contextHolder2 = ((LokiSheoView) aLambdaS207S1100000_31.l1).LJIIIIZZ.getContextHolder();
            C1519400pX5 c1519400pX52 = contextHolder2.LIZ;
            if (c1519400pX52 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX52.LIZ(InterfaceC21510018zv.class)) != null) {
                contextHolder2.LJ.LJIIIIZZ().onPageStart(interfaceC21510018zv);
            }
            LokiSheoView.LIZ((LokiSheoView) aLambdaS207S1100000_31.l1, "开始渲染Sheo模板");
            ISHEngine iSHEngine = ((LokiSheoView) aLambdaS207S1100000_31.l1).LIZIZ;
            if (iSHEngine != null) {
                iSHEngine.createDSLViewWithTemplateData(aLambdaS207S1100000_31.s0, new SHCreateDSLViewCallback() { // from class: X.0qzE
                    @Override // com.bytedance.android.ad.sheo.SHCreateDSLViewCallback
                    public final void onFailed(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        LokiSheoView lokiSheoView2 = (LokiSheoView) this.LIZ.l1;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed to create sheo dsl view: ");
                        sb.append(msg);
                        lokiSheoView2.logError(StringBuilderCache.release(sb));
                        ((LokiSheoView) this.LIZ.l1).triggerDSLRenderDowngrade(msg);
                    }

                    @Override // com.bytedance.android.ad.sheo.SHCreateDSLViewCallback
                    public final void onCreateSuccess(View dslView) throws JSONException {
                        InterfaceC21510018zv interfaceC21510018zv3;
                        Intrinsics.checkNotNullParameter(dslView, "dslView");
                        LokiSheoView lokiSheoView2 = (LokiSheoView) this.LIZ.l1;
                        lokiSheoView2.LIZJ = dslView;
                        C1519400pX5 c1519400pX53 = lokiSheoView2.LJIIIIZZ.getContextHolder().LIZ;
                        if (c1519400pX53 != null) {
                            interfaceC21510018zv3 = (InterfaceC21510018zv) c1519400pX53.LIZ(InterfaceC21510018zv.class);
                            if (interfaceC21510018zv3 != null) {
                                ComponentLifecycleWrapper componentLifecycleWrapperLJIIIIZZ = ((LokiSheoView) this.LIZ.l1).LJIIIIZZ.getContextHolder().LJ.LJIIIIZZ();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("source", ((LokiSheoView) this.LIZ.l1).LJIIIIZZ.getContextHolder().LIZJ);
                                componentLifecycleWrapperLJIIIIZZ.LJII(interfaceC21510018zv3, jSONObject2);
                            }
                        } else {
                            interfaceC21510018zv3 = null;
                        }
                        Function1<? super View, Unit> function1 = ((LokiSheoView) this.LIZ.l1).LJ;
                        if (function1 != null) {
                            function1.invoke(dslView);
                        }
                        if (interfaceC21510018zv3 != null) {
                            ((LokiSheoView) this.LIZ.l1).LJIIIIZZ.getContextHolder().LJ.LJIIIIZZ().onRenderSuccess(interfaceC21510018zv3);
                        }
                    }
                });
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_sheo.LokiSheoView$configSheoView$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LokiSheoView lokiSheoView2 = (LokiSheoView) aLambdaS207S1100000_31.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to create sheo dsl view: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            lokiSheoView2.logError(StringBuilderCache.release(sb));
            ((LokiSheoView) aLambdaS207S1100000_31.l1).triggerDSLRenderDowngrade("failed to create sheo dsl view");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS207S1100000_31(AspectContext.a aVar, AspectContext<?, ?>.a aVar2, String str) {
        super(0);
        this.$t = str;
        this.l1 = aVar;
        this.s0 = aVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(AnnieXLokiBridgeCallback annieXLokiBridgeCallback, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = annieXLokiBridgeCallback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(C1523870peI c1523870peI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1523870peI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(LokiSheoView lokiSheoView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lokiSheoView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(C1539550q3a c1539550q3a, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1539550q3a;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(LogLevel logLevel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = logLevel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(Uri uri, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = uri;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S1100000_31(AnnieXCardScene annieXCardScene, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = annieXCardScene;
        this.s0 = str;
    }
}
