package kotlin.jvm.internal;

import X.C0D19;
import X.C0D1I;
import X.C0D1J;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C1774450wAS;
import X.C280700Asb;
import X.C336380D0n;
import X.C336420D0r;
import X.C337620D5h;
import X.C363060E5d;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.event.core.YataEventCenterV1;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS34S1400000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.0E7i] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S1400000_7 aLambdaS34S1400000_7) {
        Map<String, Object> mapLIZ;
        C1774450wAS c1774450wAS = (C1774450wAS) aLambdaS34S1400000_7.l3;
        C0E62 c0e62 = (C0E62) aLambdaS34S1400000_7.l2;
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(aLambdaS34S1400000_7, 45);
        final Map<String, Object> map = c1774450wAS.LIZLLL;
        C363730E7s c363730E7sLIZ = c1774450wAS.LIZJ.LIZ();
        C363060E5d c363060E5dLJJI = c0e62.LJJI();
        if (c363730E7sLIZ.LIZ) {
            final IYaTaInstance iYaTaInstance = c1774450wAS.LIZ;
            ?? r2 = new Object(iYaTaInstance, map) { // from class: X.0E7i
                public final IExprFunctionAbility LIZ;
                public final IYaTaInstance LIZIZ;
                public final Map<String, Object> LIZJ;

                {
                    this.LIZIZ = iYaTaInstance;
                    this.LIZJ = map;
                    this.LIZ = iYaTaInstance.LJIIJJI().LIZLLL();
                }

                public final Map<String, Object> LIZ(C0E62 c0e622, Map<String, ? extends Object> map2, List<String> list) {
                    if (map2 == null) {
                        return null;
                    }
                    if (map2.isEmpty()) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                        if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), Constants.COLON_SEPARATOR, false, 2, null)) {
                            YataExprResult yataExprResultEvaluate = this.LIZ.evaluate(String.valueOf(entry.getValue()), this.LIZJ);
                            if (yataExprResultEvaluate.LIZ) {
                                YataErrorManager yataErrorManagerLIZLLL = this.LIZIZ.LIZLLL();
                                C363660E7l c363660E7lLJI = C363640E7j.LJI();
                                c363660E7lLJI.LIZ("common_expr_handle_error");
                                C363340E6f.LIZ(c363660E7lLJI, c0e622);
                                c363660E7lLJI.LJFF(yataExprResultEvaluate);
                                c363660E7lLJI.LJIIIZ = true;
                                c363660E7lLJI.LJIIJ = "表达式执行异常";
                                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJI);
                            } else {
                                linkedHashMap.put(StringsKt___StringsKt.drop(entry.getKey(), 1), yataExprResultEvaluate.LIZJ);
                            }
                        } else if (list.contains(entry.getKey())) {
                            Object obj = map2.get(entry.getKey());
                            if (!(obj instanceof Map)) {
                                obj = null;
                            }
                            linkedHashMap.put(entry.getKey(), LIZ(c0e622, (Map) obj, CollectionsKt__CollectionsKt.emptyList()));
                        } else {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return linkedHashMap;
                }
            };
            if (c363060E5dLJJI != null) {
                mapLIZ = c363060E5dLJJI.LIZ();
            } else {
                mapLIZ = null;
            }
            Map<String, ? extends Object> mapLIZ2 = r2.LIZ(c0e62, mapLIZ, c363730E7sLIZ.LIZIZ);
            if (c363060E5dLJJI != null) {
                c363060E5dLJJI.LIZ = mapLIZ2;
            }
        } else if (c363060E5dLJJI != null) {
            c363060E5dLJJI.LIZ = c363060E5dLJJI.LIZ();
        }
        try {
            c1774450wAS.LIZJ.LIZIZ(c0e62, new ALambdaS925S0100000_41(aLambdaS891S0100000_7, 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.ev.co.SafeWrapperWithExprFunctionV1", "doFlowEmpty", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = c1774450wAS.LIZ.LIZLLL();
            C363660E7l c363660E7lLJ = C363640E7j.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1774450wAS.LIZIZ);
            sb.append("_crash");
            c363660E7lLJ.LIZ(StringBuilderCache.release(sb));
            C363340E6f.LIZ(c363660E7lLJ, c0e62);
            c363660E7lLJ.LJ(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1774450wAS.LIZIZ);
            sb2.append("原子事件执行Crash");
            String strRelease = StringBuilderCache.release(sb2);
            c363660E7lLJ.LJIIIZ = true;
            c363660E7lLJ.LJIIJ = strRelease;
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("crash=");
            sb3.append(e.getMessage());
            C0E66 c0e66LIZIZ = C0E67.LIZIZ(false, false, StringBuilderCache.release(sb3), e, 51);
            c0e62.LJJIJIIJI(c0e66LIZIZ);
            aLambdaS891S0100000_7.invoke(c0e66LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S1400000_7 aLambdaS34S1400000_7) {
        View view;
        String str;
        Map<String, String> mapLIZIZ;
        Map<String, String> mapLJI;
        C336380D0n c336380D0n = (C336380D0n) aLambdaS34S1400000_7.l4;
        String str2 = aLambdaS34S1400000_7.s0;
        C336420D0r c336420D0r = (C336420D0r) aLambdaS34S1400000_7.l1;
        ActionUIContext actionUIContext = (ActionUIContext) aLambdaS34S1400000_7.l2;
        if (actionUIContext != null) {
            view = actionUIContext.getView();
        } else {
            view = null;
        }
        C0D19 c0d19LIZ = c336380D0n.LIZ(str2, c336420D0r, view);
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            ((C336380D0n) aLambdaS34S1400000_7.l4).getClass();
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                str = "schema_report_localtest";
            } else {
                str = "schema_report";
            }
            JSONObject jSONObject = new JSONObject();
            Uri uri = (Uri) aLambdaS34S1400000_7.l3;
            C336380D0n c336380D0n2 = (C336380D0n) aLambdaS34S1400000_7.l4;
            JSONObject jSONObjectLIZJ = C280700Asb.LIZJ(uri);
            C0D1I.LIZJ(jSONObjectLIZJ);
            KtSafeMethodExtensionKt.safePut(jSONObject, "in_schema", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
            if (c0d19LIZ != null && (mapLJI = ((C0D1J) c0d19LIZ).LJI()) != null) {
                mapLIZIZ = C0D1I.LIZIZ(mapLJI);
            } else {
                mapLIZIZ = null;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "out_schema", C337620D5h.LJIJJ(mapLIZIZ));
            KtSafeMethodExtensionKt.safePut(jSONObject, "location", "schemaSkuOpt");
            KtSafeMethodExtensionKt.safePut(jSONObject, "business", "productDetail");
            KtSafeMethodExtensionKt.safePut(jSONObject, "log_id", c336380D0n2.a.vl1().LIZIZ);
            iECMonitorService.monitorEvent(str, jSONObject, null, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1400000_7(YataEventCenterV1 yataEventCenterV1, C1774450wAS c1774450wAS, C0E62 c0e62, String str, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l4 = yataEventCenterV1;
        this.l3 = c1774450wAS;
        this.l2 = c0e62;
        this.s0 = str;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1400000_7(C336380D0n c336380D0n, String str, C336420D0r c336420D0r, ActionUIContext actionUIContext, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l4 = c336380D0n;
        this.s0 = str;
        this.l1 = c336420D0r;
        this.l2 = actionUIContext;
        this.l3 = uri;
    }
}
