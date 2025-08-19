package kotlin.jvm.internal;

import X.C1509930pHo;
import X.C1517060pTJ;
import X.C1517530pU4;
import X.C1546360qEZ;
import X.C2321491FnE;
import X.C2321541FnJ;
import X.InterfaceC1542170q7o;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpWorkerBridgeModule;
import com.bytedance.android.ec.core.eztf.EZTFBridgeModule;
import com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession;
import com.ss.android.ugc.aweme.hybrid.monitor.ReactNativeMonitorSession;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AFLambdaS488S0000000_31 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(14);
    public final int $t;

    public static AFLambdaS488S0000000_31 get$arr$(int i) {
        AFLambdaS488S0000000_31 aFLambdaS488S0000000_31 = (AFLambdaS488S0000000_31) arr$.get(i);
        if (aFLambdaS488S0000000_31 != null) {
            return aFLambdaS488S0000000_31;
        }
        arr$.compareAndSet(i, null, new AFLambdaS488S0000000_31(i));
        return (AFLambdaS488S0000000_31) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS488S0000000_31(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        final String accessKey = (String) obj;
        final String str = (String) obj2;
        final Context context = (Context) obj3;
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC1542170q7o() { // from class: X.0q7x
            @Override // X.InterfaceC1542170q7o
            public final String getGeckoHost() {
                return "gecko.zijieapi.com";
            }

            @Override // X.InterfaceC1542170q7o
            public final String getGeckoAccessKey() {
                return accessKey;
            }

            @Override // X.InterfaceC1542170q7o
            public final List<String> getOfflineHostPrefix() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1542170q7o
            public final GeckoXResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // X.InterfaceC1542170q7o
            public final String getOfflineRootDir() {
                String str2 = str;
                if (str2 == null) {
                    Context context2 = context;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2), "offlineX");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    String path = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "offline.path");
                    return path;
                }
                return str2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DMTJsBridge.BridgeAccess) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        JSModuleManager jsModuleManager = (JSModuleManager) obj;
        C1517530pU4 workerBridge = (C1517530pU4) obj2;
        String name = (String) obj3;
        Intrinsics.checkNotNullParameter(jsModuleManager, "jsModuleManager");
        Intrinsics.checkNotNullParameter(workerBridge, "workerBridge");
        Intrinsics.checkNotNullParameter(name, "name");
        jsModuleManager.registerModule("bridge", PdpWorkerBridgeModule.class, new C1517060pTJ(workerBridge, name));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        JSModuleManager jsModuleManager = (JSModuleManager) obj;
        C1517530pU4 workerBridge = (C1517530pU4) obj2;
        String name = (String) obj3;
        Intrinsics.checkNotNullParameter(jsModuleManager, "jsModuleManager");
        Intrinsics.checkNotNullParameter(workerBridge, "workerBridge");
        Intrinsics.checkNotNullParameter(name, "name");
        jsModuleManager.registerModule("bridge", EZTFBridgeModule.class, new C1517060pTJ(workerBridge, name));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        Uri uri = (Uri) obj;
        C1546360qEZ providerFactory = (C1546360qEZ) obj2;
        Map customCategories = (Map) obj3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(customCategories, "customCategories");
        if (!Intrinsics.areEqual(uri.getScheme(), "react-native")) {
            return null;
        }
        return new ReactNativeMonitorSession(uri, providerFactory, customCategories);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321491FnE c2321491FnE;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321491FnE.class);
        if (provider != null && (c2321491FnE = (C2321491FnE) provider.provideInstance()) != null) {
            c2321491FnE.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321491FnE c2321491FnE;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321491FnE.class);
        if (provider != null && (c2321491FnE = (C2321491FnE) provider.provideInstance()) != null) {
            c2321491FnE.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321491FnE c2321491FnE;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321491FnE.class);
        if (provider != null && (c2321491FnE = (C2321491FnE) provider.provideInstance()) != null) {
            c2321491FnE.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321541FnJ c2321541FnJ;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321541FnJ.class);
        if (provider != null && (c2321541FnJ = (C2321541FnJ) provider.provideInstance()) != null) {
            c2321541FnJ.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321541FnJ c2321541FnJ;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321541FnJ.class);
        if (provider != null && (c2321541FnJ = (C2321541FnJ) provider.provideInstance()) != null) {
            c2321541FnJ.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        List<? extends Object> listListOf;
        Object obj4;
        String str;
        C2321541FnJ c2321541FnJ;
        String name = (String) obj;
        Map map = (Map) obj2;
        Map map2 = (Map) obj3;
        Intrinsics.checkNotNullParameter(name, "name");
        if (map != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(map);
        } else {
            listListOf = null;
        }
        if (map2 != null) {
            obj4 = map2.get("containerID");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        IContextProvider provider = C1509930pHo.LIZ(str).getProvider(C2321541FnJ.class);
        if (provider != null && (c2321541FnJ = (C2321541FnJ) provider.provideInstance()) != null) {
            c2321541FnJ.onEvent(name, listListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        Uri uri = (Uri) obj;
        C1546360qEZ providerFactory = (C1546360qEZ) obj2;
        Map customCategories = (Map) obj3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(customCategories, "customCategories");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https") && 0 == 0) {
            return null;
        }
        return new H5MonitorSession(uri, providerFactory, customCategories);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS488S0000000_31 aFLambdaS488S0000000_31, Object obj, Object obj2, Object obj3) {
        Object obj4;
        String str;
        String str2;
        int iIntValue = ((Number) obj).intValue();
        String tag = (String) obj2;
        Map map = (Map) obj3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        HybridLogger.INSTANCE.getClass();
        Object obj5 = null;
        if (map != null) {
            obj4 = map.get("name");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        LoggerContext loggerContext = new LoggerContext();
        if (map != null) {
            obj5 = map.get("session_id");
        }
        if ((obj5 instanceof String) && (str2 = (String) obj5) != null) {
            str3 = str2;
        }
        loggerContext.pushStage("session_id", str3);
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        HybridLogger.LJ(false, tag, str, map, loggerContext);
                    }
                } else {
                    HybridLogger.LJIIIZ(false, tag, str, map, loggerContext);
                }
            } else {
                HybridLogger.LJII(false, tag, str, map, loggerContext);
            }
        } else {
            HybridLogger.LIZJ(false, tag, str, map, loggerContext);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.AFLambdaS488S0000000_31 r6, java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = (java.lang.String) r9
            com.bytedance.ies.bullet.service.base.standard.StandardServiceManager r1 = com.bytedance.ies.bullet.service.base.standard.StandardServiceManager.INSTANCE
            java.lang.Class<com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService> r0 = com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService.class
            java.lang.Object r1 = r1.get(r0)
            com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService r1 = (com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService) r1
            if (r1 == 0) goto L1c
            java.lang.Class<com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig> r0 = com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig.class
            java.lang.Object r5 = r1.obtainSettings(r0)
            com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig r5 = (com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig) r5
            if (r5 != 0) goto L1e
        L1c:
            com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig r5 = com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig.LJIIIZ
        L1e:
            java.lang.String[] r0 = r5.LIZJ()
            r4 = 1
            r6 = 0
            if (r0 == 0) goto L32
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r7)
            if (r0 != r4) goto L32
        L2c:
            r4 = 0
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L32:
            java.lang.String[] r0 = r5.LIZLLL()
            if (r0 == 0) goto L3f
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r7)
            if (r0 != r4) goto L3f
            goto L2d
        L3f:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.service.monitor.intercept.BulletTeaReporter.LIZ
            java.lang.String[] r1 = r5.LJI()
            r3 = 0
            if (r1 == 0) goto L70
            if (r9 == 0) goto L70
            android.net.Uri r0 = android.net.Uri.parse(r9)
            if (r0 == 0) goto L70
            boolean r0 = r0.isHierarchical()
            if (r0 == 0) goto L70
            java.util.Iterator r2 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r1)
        L5a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r8 == 0) goto L5a
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r1, r6, r0, r3)
            if (r0 != r4) goto L5a
            goto L2d
        L70:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.service.monitor.intercept.BulletTeaReporter.LIZ
            java.lang.String[] r5 = r5.LIZ()
            if (r5 == 0) goto L2c
            if (r8 == 0) goto L2c
            android.net.Uri r3 = android.net.Uri.parse(r8)
            if (r3 == 0) goto L2c
            java.lang.String r2 = r3.getScheme()
            if (r2 == 0) goto L2c
            int r1 = r2.hashCode()
            r0 = -1772600516(0xffffffff9658433c, float:-1.7469556E-25)
            if (r1 == r0) goto La2
            r0 = 3213448(0x310888, float:4.503E-39)
            if (r1 == r0) goto L9f
            r0 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r1 != r0) goto L2c
            java.lang.String r0 = "https"
        L9b:
            r2.equals(r0)
            goto L2c
        L9f:
            java.lang.String r0 = "http"
            goto L9b
        La2:
            java.lang.String r0 = "lynxview"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2c
            java.lang.String r0 = r3.getHost()
            boolean r0 = kotlin.collections.ArraysKt.contains(r5, r0)
            if (r0 == 0) goto L2c
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS488S0000000_31.invoke$3(kotlin.jvm.internal.AFLambdaS488S0000000_31, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
