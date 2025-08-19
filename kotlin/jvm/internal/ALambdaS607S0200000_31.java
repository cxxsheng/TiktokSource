package kotlin.jvm.internal;

import X.C1572910qvO;
import android.view.View;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.BaseLatchProcess;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeScope;
import com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS607S0200000_31 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS607S0200000_31(WebKitView webKitView, SSWebView sSWebView, int i) {
        super(2);
        this.$t = i;
        this.l1 = webKitView;
        this.l0 = sSWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS607S0200000_31(Function1 function1, Function1<? super String, Unit> function12, BaseLatchProcess baseLatchProcess) {
        super(2);
        this.$t = baseLatchProcess;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS607S0200000_31(IEventHandler iEventHandler, View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = iEventHandler;
        this.l1 = view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((IEventHandler) aLambdaS607S0200000_31.l0).sendEvent(eventName, obj2, (View) aLambdaS607S0200000_31.l1);
        } catch (Exception e) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error converting params: ");
            sb.append(e.getMessage());
            sb.append(" params: ");
            sb.append(obj2);
            hybridLogger.e("WebcastContainerInitializer", StringBuilderCache.release(sb), null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((IEventHandler) aLambdaS607S0200000_31.l0).sendEvent(eventName, obj2, (View) aLambdaS607S0200000_31.l1);
        } catch (Exception e) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error converting params: ");
            sb.append(e.getMessage());
            sb.append(" params: ");
            sb.append(obj2);
            hybridLogger.e("WebcastContainerInitializer", StringBuilderCache.release(sb), null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        String content = (String) obj;
        LatchOptions.ScriptContentLoader.Source from = (LatchOptions.ScriptContentLoader.Source) obj2;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(from, "from");
        ((Function1) aLambdaS607S0200000_31.l0).invoke(content);
        ((BaseLatchProcess) aLambdaS607S0200000_31.l1).f.put("prefetch_from", Integer.valueOf(from.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        LatchStateHolder.JsonPath jsonPath = (LatchStateHolder.JsonPath) obj;
        JSONObject jsonObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ((LatchStateHolder) aLambdaS607S0200000_31.l1).getClass();
        if (!Intrinsics.areEqual(jsonObject.optString("__type"), "jsb")) {
            return Boolean.FALSE;
        }
        ((List) aLambdaS607S0200000_31.l0).add(TuplesKt.to(jsonPath, jsonObject));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        List list = (List) obj;
        IGenericBridgeMethod bridge = (IGenericBridgeMethod) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Function2 function2 = (Function2) aLambdaS607S0200000_31.l0;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf((BridgeScope) aLambdaS607S0200000_31.l1);
        listMutableListOf.addAll(list);
        function2.invoke(listMutableListOf, bridge);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS607S0200000_31 aLambdaS607S0200000_31, Object obj, Object obj2) {
        QArchLiveData<Object> qArchLiveData;
        ((Number) obj2).longValue();
        AdMixCardComponent adMixCardComponent = (AdMixCardComponent) aLambdaS607S0200000_31.l1;
        adMixCardComponent.LJJZZI((C1572910qvO) aLambdaS607S0200000_31.l0, (View) adMixCardComponent.F.getValue());
        C1572910qvO c1572910qvO = ((AdMixCardComponent) aLambdaS607S0200000_31.l1).A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.d) != null) {
            qArchLiveData.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS607S0200000_31(Function2 function2, Function2<? super List<? extends IBridgeScope>, ? super IGenericBridgeMethod, Unit> function22, BridgeScope bridgeScope) {
        super(2);
        this.$t = bridgeScope;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS607S0200000_31(AdMixCardComponent adMixCardComponent, C1572910qvO c1572910qvO, int i) {
        super(2);
        this.$t = i;
        this.l1 = adMixCardComponent;
        this.l0 = c1572910qvO;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS607S0200000_31 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            java.lang.String r13 = (java.lang.String) r13
            java.util.Map r14 = (java.util.Map) r14
            java.lang.Object r1 = r12.l1
            com.bytedance.ies.bullet.kit.web.WebKitView r1 = (com.bytedance.ies.bullet.kit.web.WebKitView) r1
            android.net.Uri r0 = android.net.Uri.parse(r13)
            r1.n = r0
            java.lang.Object r1 = r12.l1
            com.bytedance.ies.bullet.kit.web.WebKitView r1 = (com.bytedance.ies.bullet.kit.web.WebKitView) r1
            android.net.Uri r0 = r1.n
            r1.LIZLLL(r0)
            java.lang.Object r0 = r12.l1
            com.bytedance.ies.bullet.kit.web.WebKitView r0 = (com.bytedance.ies.bullet.kit.web.WebKitView) r0
            kotlin.Pair r1 = r0.LJ(r13, r14)
            java.lang.Object r0 = r1.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r1.getSecond()
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r1 = r12.l1
            com.bytedance.ies.bullet.kit.web.WebKitView r1 = (com.bytedance.ies.bullet.kit.web.WebKitView) r1
            com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate r1 = r1.g
            boolean r1 = r1.isDelegateLoadUrl(r0)
            if (r1 == 0) goto L47
            java.lang.Object r1 = r12.l1
            com.bytedance.ies.bullet.kit.web.WebKitView r1 = (com.bytedance.ies.bullet.kit.web.WebKitView) r1
            com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate r3 = r1.g
            java.lang.Object r1 = r12.l0
            com.bytedance.ies.bullet.kit.web.SSWebView r1 = (com.bytedance.ies.bullet.kit.web.SSWebView) r1
            r3.delegateLoadUrl(r1, r0, r2)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            r7 = 1
            r4 = 0
            if (r14 == 0) goto L95
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto L95
            r1 = 0
        L52:
            r5 = -1952158046(0xffffffff8ba46ea2, float:-6.3336964E-32)
            r6 = 2
            r8 = 8400104(0x802ce8, float:1.1771053E-38)
            if (r1 == 0) goto L9b
            java.lang.Object r11 = r12.l0
            com.bytedance.ies.bullet.kit.web.SSWebView r11 = (com.bytedance.ies.bullet.kit.web.SSWebView) r11
            X.1JNY[] r2 = new X.C1JNY[r4]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r11)
            if (r1 != 0) goto L97
            java.lang.Object[] r12 = new java.lang.Object[r6]
            r12[r4] = r0
            r12[r7] = r2
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r11, r12)
            if (r1 != 0) goto L97
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "(Ljava/lang/String;[Lcom/bytedance/webx/ExtensionParam;)V"
            r14.<init>(r4, r1)
            r14.setHashTokenValue(r5)
            r14.psm = r4
            java.lang.String r9 = "com/bytedance/ies/bullet/kit/web/SSWebView"
            java.lang.String r10 = "loadUrl"
            java.lang.String r13 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r1 = r1.isIntercept()
            if (r1 == 0) goto L97
            goto L44
        L95:
            r1 = 1
            goto L52
        L97:
            r11.loadUrl(r0, r2)
            goto L44
        L9b:
            java.lang.Object r10 = r12.l0
            com.bytedance.ies.bullet.kit.web.SSWebView r10 = (com.bytedance.ies.bullet.kit.web.SSWebView) r10
            X.1JNY[] r3 = new X.C1JNY[r4]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r10)
            if (r1 != 0) goto Ldc
            r1 = 3
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r4] = r0
            r11[r7] = r2
            r11[r6] = r3
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r10, r11)
            if (r1 != 0) goto Ldc
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "(Ljava/lang/String;Ljava/util/Map;[Lcom/bytedance/webx/ExtensionParam;)V"
            r13.<init>(r4, r1)
            r13.setHashTokenValue(r5)
            r13.psm = r4
            r7 = 8400104(0x802ce8, float:1.1771053E-38)
            java.lang.String r8 = "com/bytedance/ies/bullet/kit/web/SSWebView"
            java.lang.String r9 = "loadUrl"
            java.lang.String r12 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r1 = r1.isIntercept()
            if (r1 == 0) goto Ldc
            goto L44
        Ldc:
            r10.LL(r0, r2, r3)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS607S0200000_31.invoke$5(kotlin.jvm.internal.ALambdaS607S0200000_31, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS607S0200000_31(LatchStateHolder latchStateHolder, LatchStateHolder latchStateHolder2, List<Pair<LatchStateHolder.JsonPath, JSONObject>> list) {
        super(2);
        this.$t = list;
        this.l1 = latchStateHolder;
        this.l0 = latchStateHolder2;
    }
}
