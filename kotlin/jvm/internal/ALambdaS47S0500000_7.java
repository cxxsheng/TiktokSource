package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C0E26;
import X.C0E28;
import X.C0E2A;
import X.C0E3E;
import X.C0E62;
import X.C327830CmQ;
import X.C328860Co5;
import X.C353250DmK;
import X.C363140E5l;
import X.C363190E5q;
import X.C363210E5s;
import X.C389440F8p;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataUplinkPerfMonitor;
import com.bytedance.android.ec.yata.event.ability.uplink.UplinkEventSubscribe;
import com.bytedance.android.ec.yata.event.ability.uplink.response.HandleUplinkResponseHandler;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.slice.action.PdpHandleActionIndexHandler;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public class ALambdaS47S0500000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S0500000_7 aLambdaS47S0500000_7) {
        ExecuteContext executeContext = (ExecuteContext) aLambdaS47S0500000_7.l3;
        if (executeContext != null) {
            AbstractC327660Cm9.LIZ((C327830CmQ) aLambdaS47S0500000_7.l4, executeContext);
        }
        CommonActionHandler.reportActionError$default((C327830CmQ) aLambdaS47S0500000_7.l4, "check login failed", (ActionContext) aLambdaS47S0500000_7.l1, (SlcCommonAction) aLambdaS47S0500000_7.l0, (ActionUIContext) aLambdaS47S0500000_7.l2, (ExecuteContext) aLambdaS47S0500000_7.l3, "1004", null, 64, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS47S0500000_7 aLambdaS47S0500000_7) {
        Lazy lazy = UIUtils.LIZ;
        final PdpHandleActionIndexHandler pdpHandleActionIndexHandler = (PdpHandleActionIndexHandler) aLambdaS47S0500000_7.l4;
        final ActionContext actionContext = (ActionContext) aLambdaS47S0500000_7.l1;
        final SlcCommonAction slcCommonAction = (SlcCommonAction) aLambdaS47S0500000_7.l0;
        final C328860Co5 c328860Co5 = (C328860Co5) aLambdaS47S0500000_7.l2;
        final ActionUIContext actionUIContext = (ActionUIContext) aLambdaS47S0500000_7.l3;
        UIUtils.LIZLLL(new Runnable() { // from class: X.0Co4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                pdpHandleActionIndexHandler.LIZ(actionContext, slcCommonAction, c328860Co5, actionUIContext, true);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0500000_7 aLambdaS47S0500000_7) {
        ViewModelStore viewModelStore = (ViewModelStore) aLambdaS47S0500000_7.l3;
        ViewModelProvider.Factory reflectViewModelFactory = (ViewModelProvider.Factory) aLambdaS47S0500000_7.l2;
        if (reflectViewModelFactory == null) {
            reflectViewModelFactory = new ReflectViewModelFactory();
        }
        ViewModel viewModel = new ViewModelProvider(viewModelStore, reflectViewModelFactory, C389440F8p.LIZIZ).get(((BaseProductDetailPage) aLambdaS47S0500000_7.l4).e, (Class<ViewModel>) JvmClassMappingKt.getJavaClass((KClass) aLambdaS47S0500000_7.l1));
        Function2 function2 = (Function2) aLambdaS47S0500000_7.l0;
        JediViewModel jediViewModel = (JediViewModel) viewModel;
        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(AnchorV4VM.class);
        if (middlewareBindingCreate != null) {
            middlewareBindingCreate.binding(jediViewModel);
        }
        jediViewModel.initialize(new ALambdaS891S0100000_7(function2, 130));
        return jediViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0500000_7 aLambdaS47S0500000_7) {
        Object obj;
        Object obj2;
        String string;
        UplinkEventSubscribe uplinkEventSubscribe = (UplinkEventSubscribe) aLambdaS47S0500000_7.l4;
        C363190E5q c363190E5q = (C363190E5q) aLambdaS47S0500000_7.l2;
        YataUplinkPerfMonitor yataUplinkPerfMonitor = (YataUplinkPerfMonitor) aLambdaS47S0500000_7.l3;
        C0E62 c0e62 = (C0E62) aLambdaS47S0500000_7.l1;
        uplinkEventSubscribe.getClass();
        C0E3E c0e3e = c363190E5q.LIZIZ;
        C353250DmK c353250DmK = c363190E5q.LIZLLL;
        String strLIZ = C363210E5s.LIZ(c0e3e, uplinkEventSubscribe.LIZ, c0e62, yataUplinkPerfMonitor);
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("query");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map = (Map) obj;
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("body");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map mapEmptyMap = (Map) obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strLIZ == null) {
            strLIZ = "";
        }
        linkedHashMap.put("yata_param", strLIZ);
        Map<String, Object> map2 = c353250DmK.LIZIZ;
        if (map2 != null) {
            linkedHashMap.put("ex_params", map2);
        }
        linkedHashMap.put("yata_protocol_info", c363190E5q.LIZJ);
        linkedHashMap.put("yata_version", "1.21.0");
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        String string2 = c353250DmK.LIZ;
        if (map != null && !map.isEmpty()) {
            Uri.Builder builderBuildUpon = Uri.parse(string2).buildUpon();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                builderBuildUpon.appendQueryParameter(str, string);
            }
            string2 = builderBuildUpon.build().toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "uriBuilder.build().toString()");
        }
        C363140E5l c363140E5l = new C363140E5l(c353250DmK, string2, linkedHashMap, c363190E5q.LIZ);
        AbsPerfMonitor.recodeEnd$default((YataUplinkPerfMonitor) aLambdaS47S0500000_7.l3, YataPerfNode.LJI, 0L, 2, null);
        new HandleUplinkResponseHandler(((UplinkEventSubscribe) aLambdaS47S0500000_7.l4).LIZ, (C0E62) aLambdaS47S0500000_7.l1, c363140E5l, (YataUplinkPerfMonitor) aLambdaS47S0500000_7.l3).LIZIZ(new ALambdaS891S0100000_7(aLambdaS47S0500000_7, 42), new ALambdaS944S0100000_7(aLambdaS47S0500000_7, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0500000_7 aLambdaS47S0500000_7) {
        C0E28 c0e28 = (C0E28) aLambdaS47S0500000_7.l0;
        C0E28 c0e282 = (C0E28) aLambdaS47S0500000_7.l2;
        C0E28 c0e283 = (C0E28) aLambdaS47S0500000_7.l3;
        C0E2A c0e2a = (C0E2A) aLambdaS47S0500000_7.l1;
        List list = (List) aLambdaS47S0500000_7.l4;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("badgeStyle:");
        sb2.append(c0e28);
        sb2.append("  normalButtonStyle:");
        sb2.append(c0e282);
        sb2.append("  ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("selectedButtonStyle:");
        sb3.append(c0e283);
        sb3.append("  indicatorStyle:");
        sb3.append(c0e2a);
        sb3.append("  ");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("tabItemList:");
        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(254), 31, null));
        sb.append(StringBuilderCache.release(sb4));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0500000_7(PdpHandleActionIndexHandler pdpHandleActionIndexHandler, ActionContext actionContext, SlcCommonAction slcCommonAction, C328860Co5 c328860Co5, ActionUIContext actionUIContext, int i) {
        super(0);
        this.$t = i;
        this.l4 = pdpHandleActionIndexHandler;
        this.l1 = actionContext;
        this.l0 = slcCommonAction;
        this.l2 = c328860Co5;
        this.l3 = actionUIContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0500000_7(ViewModelStore viewModelStore, ViewModelProvider.Factory factory, KClass kClass, Function2 function2, BaseProductDetailPage baseProductDetailPage, int i) {
        super(0);
        this.$t = i;
        this.l3 = viewModelStore;
        this.l2 = factory;
        this.l1 = kClass;
        this.l0 = function2;
        this.l4 = baseProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0500000_7(UplinkEventSubscribe uplinkEventSubscribe, C363190E5q c363190E5q, YataUplinkPerfMonitor yataUplinkPerfMonitor, C0E62 c0e62, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l4 = uplinkEventSubscribe;
        this.l2 = c363190E5q;
        this.l3 = yataUplinkPerfMonitor;
        this.l1 = c0e62;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0500000_7(C0E28 c0e28, C0E28 c0e282, C0E28 c0e283, C0E28 c0e284, C0E2A c0e2a, List<C0E26> list) {
        super(0);
        this.$t = list;
        this.l0 = c0e28;
        this.l2 = c0e282;
        this.l3 = c0e283;
        this.l1 = c0e284;
        this.l4 = c0e2a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0500000_7(ExecuteContext executeContext, C327830CmQ c327830CmQ, ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, int i) {
        super(0);
        this.$t = i;
        this.l3 = executeContext;
        this.l4 = c327830CmQ;
        this.l1 = actionContext;
        this.l0 = slcCommonAction;
        this.l2 = actionUIContext;
    }
}
