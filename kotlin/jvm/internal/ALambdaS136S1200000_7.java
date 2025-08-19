package kotlin.jvm.internal;

import X.AbstractC356710Dru;
import X.C0D1I;
import X.C0D86;
import X.C0E62;
import X.C0E67;
import X.C0E6Y;
import X.C280700Asb;
import X.C335780CzF;
import X.C353180DmD;
import X.C357790Dte;
import X.C359490DwO;
import X.C363370E6i;
import X.InterfaceC359500DwP;
import android.content.ClipData;
import android.content.ClipboardManager;
import com.bytedance.android.ec.core.anchorv3.PdpPendantVmSDKManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerComponent;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager;
import com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter;
import com.bytedance.android.shopping.orderlist.common.eventcenter.model.OrderCommonJsFuncType;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.sku.common.data.Sku;
import com.bytedance.android.shopping.sku.common.data.SkuCommonSpecCalcHelper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS136S1200000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(C363370E6i c363370E6i, String str, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = c363370E6i;
        this.s0 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(ClipboardManager clipboardManager, ClipData clipData, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l2 = clipData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(PdpPreloadDataManager pdpPreloadDataManager, PdpPreloadDataManager pdpPreloadDataManager2, String str, List<C335780CzF> list) {
        super(0);
        this.$t = list;
        this.l2 = pdpPreloadDataManager;
        this.s0 = pdpPreloadDataManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(SkuCommonSpecCalcHelper skuCommonSpecCalcHelper, String str, Sku sku, int i) {
        super(0);
        this.$t = i;
        this.l2 = skuCommonSpecCalcHelper;
        this.s0 = str;
        this.l1 = sku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(String str, String str2, PdpPackRequestParam pdpPackRequestParam, Function1<? super Throwable, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = pdpPackRequestParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(String str, SkuCommonSpecCalcHelper skuCommonSpecCalcHelper, C353180DmD c353180DmD, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = skuCommonSpecCalcHelper;
        this.l1 = c353180DmD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(String str, SkuCommonSpecCalcHelper skuCommonSpecCalcHelper, Sku sku, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = skuCommonSpecCalcHelper;
        this.l1 = sku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(Function0 function0, Function0<? extends JSONObject> function02, ECParamTracker eCParamTracker, String str) {
        super(0);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = eCParamTracker;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        return ((AbstractC356710Dru) aLambdaS136S1200000_7.l1).LJIIIZ(aLambdaS136S1200000_7.s0, (Map) aLambdaS136S1200000_7.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        ((PdpPreloadDataManager) aLambdaS136S1200000_7.l2).LJ(aLambdaS136S1200000_7.s0, (List) aLambdaS136S1200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        ClipboardManager clipboardManager = (ClipboardManager) aLambdaS136S1200000_7.l1;
        if (clipboardManager != null) {
            ClipboardEntry.Companion.setPrimaryClip(clipboardManager, (ClipData) aLambdaS136S1200000_7.l2, TokenCert.Companion.with(aLambdaS136S1200000_7.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        ((Function1) aLambdaS136S1200000_7.l1).invoke(C0E67.LIZIZ(false, false, aLambdaS136S1200000_7.s0, (Throwable) aLambdaS136S1200000_7.l2, 51));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String str = aLambdaS136S1200000_7.s0;
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJII(str).LJJIFFI((PdpPackRequestParam) aLambdaS136S1200000_7.l2, false, (Function1) aLambdaS136S1200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        PdpPendantVmSDKManager pdpPendantVmSDKManager = ((PendantContainerComponent) aLambdaS136S1200000_7.l2).LJIILIIL;
        if (pdpPendantVmSDKManager != null) {
            String string = ((JsonObject) aLambdaS136S1200000_7.l1).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            pdpPendantVmSDKManager.LIZIZ(string, aLambdaS136S1200000_7.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YATA-");
            sb.append(aLambdaS136S1200000_7.s0);
            iYataLogInterfaceLJFF.e(StringBuilderCache.release(sb), (String) ((Function0) aLambdaS136S1200000_7.l1).invoke(), (Throwable) aLambdaS136S1200000_7.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        String strLJIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfControlFrequency, node_name: ");
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS136S1200000_7.l2).LJIJI();
        if (c0e6yLJIJI != null) {
            strLJIJ = c0e6yLJIJI.LJIJ();
        } else {
            strLJIJ = null;
        }
        String str = "";
        if (strLJIJ == null) {
            strLJIJ = "";
        }
        sb.append(strLJIJ);
        sb.append(", fields: ");
        sb.append((Map) aLambdaS136S1200000_7.l1);
        sb.append(", action: ");
        String str2 = aLambdaS136S1200000_7.s0;
        if (str2 != null) {
            str = str2;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS136S1200000_7.s0);
        sb.append("  ");
        sb.append(SkuCommonSpecCalcHelper.LIZIZ(30, ((SkuCommonSpecCalcHelper) aLambdaS136S1200000_7.l2).LIZLLL(aLambdaS136S1200000_7.s0)));
        sb.append("  ");
        sb.append(((C353180DmD) aLambdaS136S1200000_7.l1).LIZ);
        sb.append("  ");
        sb.append(((C353180DmD) aLambdaS136S1200000_7.l1).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SkuCommonSpecCalcHelper.LIZIZ(50, ((SkuCommonSpecCalcHelper) aLambdaS136S1200000_7.l2).LIZJ(aLambdaS136S1200000_7.s0)));
        sb.append("  ");
        sb.append(((Sku) aLambdaS136S1200000_7.l1).getCanSelect());
        sb.append("  ");
        sb.append(((Sku) aLambdaS136S1200000_7.l1).getSkuStatus());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownLinkDataResponse.error ");
        sb.append(aLambdaS136S1200000_7.s0);
        sb.append(", logID: ");
        sb.append(((DownLinkDataResponse) aLambdaS136S1200000_7.l2).getLogId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS136S1200000_7.s0);
        sb.append("   ");
        sb.append(SkuCommonSpecCalcHelper.LIZIZ(50, ((SkuCommonSpecCalcHelper) aLambdaS136S1200000_7.l2).LIZJ(aLambdaS136S1200000_7.s0)));
        sb.append("  ");
        sb.append(((Sku) aLambdaS136S1200000_7.l1).getCanSelect());
        sb.append("  ");
        sb.append(((Sku) aLambdaS136S1200000_7.l1).getSkuStatus());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request end ");
        sb.append(aLambdaS136S1200000_7.s0);
        sb.append(" with status=");
        sb.append(((C357790Dte) ((Ref.ObjectRef) aLambdaS136S1200000_7.l1).element).LIZIZ);
        sb.append("  statusCode=");
        Map<String, ? extends Object> map = ((C363370E6i) aLambdaS136S1200000_7.l2).LIZJ;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("status_code");
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append("    statusMsg=");
        Map<String, ? extends Object> map2 = ((C363370E6i) aLambdaS136S1200000_7.l2).LIZJ;
        if (map2 != null) {
            obj2 = map2.get("status_msg");
        }
        sb.append(obj2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        Object objCreateFailure;
        Float defaultSample;
        float fFloatValue;
        Map<String, Float> map;
        Function0 function0 = (Function0) aLambdaS136S1200000_7.l1;
        ECParamTracker eCParamTracker = (ECParamTracker) aLambdaS136S1200000_7.l2;
        String str = aLambdaS136S1200000_7.s0;
        try {
            JSONObject jSONObject = (JSONObject) function0.invoke();
            if (jSONObject != null) {
                C0D1I.LIZJ(jSONObject);
                C0D1I.LIZ(jSONObject);
            }
            Iterator it = ((ArrayList) eCParamTracker.e).iterator();
            while (it.hasNext()) {
                C0D86 c0d86 = (C0D86) it.next();
                if (c0d86.match(str)) {
                    c0d86.LIZ(str, eCParamTracker.d, jSONObject);
                }
            }
            if (jSONObject != null) {
                Map<String, Map<String, Float>> sampleConfigMap = eCParamTracker.c.getSampleConfigMap();
                if (sampleConfigMap == null || (map = sampleConfigMap.get(eCParamTracker.a)) == null || (defaultSample = map.get(str)) == null) {
                    defaultSample = eCParamTracker.c.getDefaultSample();
                }
                float fNextFloat = Random.Default.nextFloat();
                if (defaultSample != null) {
                    fFloatValue = defaultSample.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                if (fNextFloat < fFloatValue) {
                    if (((JSONObject) ((ConcurrentHashMap) eCParamTracker.d).get(str)) != null) {
                        Map<String, JSONObject> map2 = eCParamTracker.d;
                        JSONObject jSONObject2 = (JSONObject) ((ConcurrentHashMap) map2).get(str);
                        if (jSONObject2 != null) {
                            C280700Asb.LIZIZ(jSONObject2, jSONObject, false);
                        } else {
                            jSONObject2 = null;
                        }
                        ((ConcurrentHashMap) map2).put(str, jSONObject2);
                    } else {
                        ((ConcurrentHashMap) eCParamTracker.d).put(str, jSONObject);
                    }
                }
                if (Intrinsics.areEqual(eCParamTracker.getBaseParams().get("page_type"), "for_diff")) {
                    Map<String, ECParamTracker> map3 = ECParamTrackerCenter.LIZ;
                    ECParamTrackerCenter.LIZ(eCParamTracker.b);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.par1.ECParamTracker$putParams$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS136S1200000_7 aLambdaS136S1200000_7) throws JSONException {
        Map map;
        Map<String, Object> mapLIZJ;
        JSONObject jSONObject = new JSONObject();
        OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS136S1200000_7.l2;
        Function0 function0 = (Function0) aLambdaS136S1200000_7.l1;
        InterfaceC359500DwP interfaceC359500DwP = orderCommonBusinessMonitor.LIZ.get();
        if (interfaceC359500DwP != null && (mapLIZJ = interfaceC359500DwP.LIZJ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZJ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (function0 != null && (map = (Map) function0.invoke()) != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        InterfaceC359500DwP interfaceC359500DwP2 = ((OrderCommonBusinessMonitor) aLambdaS136S1200000_7.l2).LIZ.get();
        if (interfaceC359500DwP2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = aLambdaS136S1200000_7.s0;
            Map<String, String> map2 = C359490DwO.LIZ;
            for (Map.Entry<String, String> entry3 : C359490DwO.LIZ.entrySet()) {
                linkedHashMap.put(entry3.getKey(), entry3.getValue());
            }
            linkedHashMap.put("type", str);
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, jSONObject);
            interfaceC359500DwP2.LIZ("order_list_business_monitor", linkedHashMap);
        } else {
            String str2 = aLambdaS136S1200000_7.s0;
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject2 = new JSONObject();
            Map<String, String> map3 = C359490DwO.LIZ;
            for (Map.Entry<String, String> entry4 : C359490DwO.LIZ.entrySet()) {
                jSONObject2.put(entry4.getKey(), entry4.getValue());
            }
            jSONObject2.put("type", str2);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            eCEventService.logV3("order_list_business_monitor", jSONObject2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS136S1200000_7 aLambdaS136S1200000_7) {
        String strOptString = ((JSONObject) aLambdaS136S1200000_7.l1).optString("type");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonEventCenter", new ALambdaS37S2000000_7(aLambdaS136S1200000_7.s0, strOptString, 3));
        if (Intrinsics.areEqual(aLambdaS136S1200000_7.s0, "ecomSkuAddCart")) {
            ((OrderCommonEventCenter) aLambdaS136S1200000_7.l2).LIZLLL.LJIIJ((JSONObject) aLambdaS136S1200000_7.l1);
        } else if (Intrinsics.areEqual(strOptString, OrderCommonJsFuncType.TYPE_REFRESH.getType())) {
            ((OrderCommonEventCenter) aLambdaS136S1200000_7.l2).LIZLLL.LIZJ();
        } else if (Intrinsics.areEqual(strOptString, OrderCommonJsFuncType.TYPE_YATA_EVENT.getType())) {
            ((OrderCommonEventCenter) aLambdaS136S1200000_7.l2).LIZLLL.LJIIIZ((JSONObject) aLambdaS136S1200000_7.l1);
        } else if (Intrinsics.areEqual(strOptString, OrderCommonJsFuncType.TYPE_SEARCH_FEEDS_REQUEST_FINISH.getType())) {
            ((OrderCommonEventCenter) aLambdaS136S1200000_7.l2).LIZLLL.LJIILJJIL();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OrderCommonEventCenter-");
            sb.append(aLambdaS136S1200000_7.s0);
            sb.append(": type(");
            sb.append(strOptString);
            sb.append(") is not refresh  ");
            sb.append((JSONObject) aLambdaS136S1200000_7.l1);
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonEventCenter) aLambdaS136S1200000_7.l2).LIZLLL.LJI(), "LYNX_DIALOG_EVENT_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, String str, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = abstractC356710Dru;
        this.s0 = abstractC356710Dru2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(Function1 function1, String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = function1;
        this.s0 = str;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(JSONObject jSONObject, String str, OrderCommonEventCenter orderCommonEventCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.s0 = str;
        this.l2 = orderCommonEventCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(String str, Function0 function0, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = function0;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(DownLinkDataResponse downLinkDataResponse, List list, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = downLinkDataResponse;
        this.l1 = list;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(OrderCommonBusinessMonitor orderCommonBusinessMonitor, OrderCommonBusinessMonitor orderCommonBusinessMonitor2, Function0<? extends Map<String, ? extends Object>> function0, String str) {
        super(0);
        this.$t = str;
        this.l2 = orderCommonBusinessMonitor;
        this.l1 = orderCommonBusinessMonitor2;
        this.s0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1200000_7(PendantContainerComponent pendantContainerComponent, JsonObject jsonObject, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = pendantContainerComponent;
        this.l1 = jsonObject;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1200000_7(C0E62 c0e62, C0E62 c0e622, Map<String, ? extends Object> map, String str) {
        super(0);
        this.$t = str;
        this.l2 = c0e62;
        this.l1 = c0e622;
        this.s0 = map;
    }
}
