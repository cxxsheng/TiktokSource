package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N07;
import X.C584940Mq9;
import X.C587710Muc;
import X.C588990Mwg;
import X.C589700Mxp;
import X.InterfaceC586110Ms2;
import android.view.View;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes7.dex */
public final class ECMallReportJsb extends C0N07 {
    public static final /* synthetic */ int f = 0;
    public final Lazy d;
    public final String e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallReportJsb(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(253));
        this.e = "ec.mallReport";
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(final C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        String string;
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC586110Ms2 interfaceC586110Ms2 = mallJsbContext.LIZIZ.LIZIZ;
        if (interfaceC586110Ms2.isAttached() && !params.isEmpty() && params.get("eventName") != null) {
            if (!TypeIntrinsics.isMutableMap(params)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(params);
                params = linkedHashMap;
            }
            C587710Muc.LIZ(params, mallJsbContext);
            final Map<String, ? extends Object> globalProps = interfaceC586110Ms2.getGlobalProps();
            Object obj = globalProps.get("video_guide_mall");
            if (obj != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            String strLJIIJJI = C589700Mxp.LJIIJJI(string);
            if (strLJIIJJI != null) {
                params.put("video_guide_mall", strLJIIJJI);
            }
            View engineView = bridgeContext.getEngineView();
            if (engineView == null) {
                ExtKt.bstLog("NativeMallHomePage", "engineView is null");
            }
            Object obj2 = params.get("eventName");
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            if (!Intrinsics.areEqual(obj2, "click_product")) {
                ECMallFeed.ReportAbility reportAbility = mallJsbContext.LIZIZ.LJJLIIIJILLIZJL;
                if (!((Boolean) this.d.getValue()).booleanValue()) {
                    globalProps = null;
                }
                reportAbility.LIZ(params, globalProps, null, false);
            } else {
                final boolean zBooleanValue = ((Boolean) this.d.getValue()).booleanValue();
                Set<String> set = C588990Mwg.LIZ;
                Object obj3 = params.get("btm");
                if (engineView != null && obj3 != null && (obj3 instanceof String) && Intrinsics.areEqual(params.get("eventName"), "click_product") && C588990Mwg.LIZ(engineView)) {
                    final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(params);
                    IBstReporter iBstReporter = new IBstReporter() { // from class: X.0Mpl
                        @Override // com.bytedance.android.bst.api.IBstReporter
                        public final void report(String eventName, Map<Object, ? extends Object> params2) {
                            Map<String, ? extends Object> map;
                            Map map2;
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            linkedHashMap2.put("eventName", eventName);
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            Object obj4 = linkedHashMap2.get("params");
                            if ((obj4 instanceof Map) && (map2 = (Map) obj4) != null) {
                                linkedHashMap3.putAll(map2);
                            }
                            ArrayList arrayList = new ArrayList(params2.size());
                            for (Map.Entry<Object, ? extends Object> entry : params2.entrySet()) {
                                arrayList.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                            }
                            MapsKt__MapsKt.putAll(linkedHashMap3, arrayList);
                            linkedHashMap2.put("params", linkedHashMap3);
                            ECMallFeed.ReportAbility reportAbility2 = mallJsbContext.LIZIZ.LJJLIIIJILLIZJL;
                            Map<String, ? extends Object> map3 = linkedHashMap2;
                            if (zBooleanValue) {
                                map = globalProps;
                            } else {
                                map = null;
                            }
                            reportAbility2.LIZ(map3, map, null, false);
                        }
                    };
                    BstItemBuilder bstItemBuilder = new BstItemBuilder(engineView);
                    bstItemBuilder.setBtm((String) obj3);
                    bstItemBuilder.setRuleKey("like_shopping");
                    bstItemBuilder.setEvent("click_product");
                    bstItemBuilder.setReporter(iBstReporter);
                    BstItem bstItemBuild = bstItemBuilder.build();
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        BstSDK.INSTANCE.clickTrack(bstItemBuild);
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                } else {
                    ECMallFeed.ReportAbility reportAbility2 = mallJsbContext.LIZIZ.LJJLIIIJILLIZJL;
                    if (!((Boolean) this.d.getValue()).booleanValue()) {
                        globalProps = null;
                    }
                    reportAbility2.LIZ(params, globalProps, null, false);
                }
            }
            return C0N07.LJFF(this);
        }
        return C0N07.LIZLLL("container is not attached or params is empty or eventName is null");
    }
}
