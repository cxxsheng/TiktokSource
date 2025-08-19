package com.bytedance.xbridge.cn.gen;

import X.AbstractC1008290cEi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class xbridge3_Creator_refreshNearbyCommonDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1008290cEi() { // from class: X.0cEg
            /* JADX WARN: Type inference failed for: r0v26, types: [X.0cEh] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iIntValue;
                ArrayList arrayList;
                boolean zBooleanValue;
                InterfaceC1008300cEj params = (InterfaceC1008300cEj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1008290cEi() { // from class: X.0cEh
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r10v2, types: [org.json.JSONArray] */
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1008300cEj params2, CompletionBlock<InterfaceC1008310cEk> callback2) {
                            int iIntValue2;
                            ArrayList arrayList2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Object refreshScene = params2.getRefreshScene();
                            Object jSONArray = "";
                            if (refreshScene == null) {
                                refreshScene = "";
                            }
                            int iIntValue3 = params2.getRefreshAction().intValue();
                            Number refreshPageType = params2.getRefreshPageType();
                            if (refreshPageType != null) {
                                iIntValue2 = refreshPageType.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            List<Number> refreshResourceType = params2.getRefreshResourceType();
                            if (refreshResourceType != null) {
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(refreshResourceType, 10));
                                Iterator<T> it = refreshResourceType.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(Integer.valueOf(((Number) it.next()).intValue()));
                                }
                            } else {
                                arrayList2 = null;
                            }
                            params2.getExtraRequestParam();
                            Object objLIZLLL = bridgeContext2.getBridgeCall().LIZLLL();
                            Boolean feedPartlyRefresh = params2.getFeedPartlyRefresh();
                            if (feedPartlyRefresh != null) {
                                feedPartlyRefresh.booleanValue();
                            }
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("name", "refreshNearbyCommonDialog");
                                jSONObject.put("url", objLIZLLL);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("refresh_page_type", iIntValue2);
                                if (arrayList2 != null) {
                                    jSONArray = new JSONArray();
                                    Iterator it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        jSONArray.put(it2.next());
                                    }
                                }
                                jSONObject2.put("refresh_resource_type", jSONArray);
                                jSONObject2.put("refresh_action", iIntValue3);
                                jSONObject2.put("refresh_scene", refreshScene);
                                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                                C1015280cPz.LIZLLL("nearby_jsb_call_monitor", jSONObject);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.br.groupon.met.ref20", "me", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            if (iIntValue2 < 0) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, -100, null, null, 6, null);
                                return;
                            }
                            InterfaceC1006410cBg interfaceC1006410cBg = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                            if (interfaceC1006410cBg != null && interfaceC1006410cBg.LIZIZ()) {
                                InterfaceC1006410cBg interfaceC1006410cBg2 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                if (interfaceC1006410cBg2 != null) {
                                    interfaceC1006410cBg2.LJIIJJI();
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1008310cEk.class), null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -101, null, null, 6, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String refreshScene = params.getRefreshScene();
                Object objLJI = "";
                if (refreshScene == null) {
                    refreshScene = "";
                }
                int iIntValue2 = params.getRefreshAction().intValue();
                Number refreshPageType = params.getRefreshPageType();
                if (refreshPageType != null) {
                    iIntValue = refreshPageType.intValue();
                } else {
                    iIntValue = 0;
                }
                List<Number> refreshResourceType = params.getRefreshResourceType();
                if (refreshResourceType != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(refreshResourceType, 10));
                    Iterator<T> it = refreshResourceType.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((Number) it.next()).intValue()));
                    }
                } else {
                    arrayList = null;
                }
                String extraRequestParam = params.getExtraRequestParam();
                String strLIZLLL = bridgeContext.getBridgeCall().LIZLLL();
                Boolean feedPartlyRefresh = params.getFeedPartlyRefresh();
                if (feedPartlyRefresh != null) {
                    zBooleanValue = feedPartlyRefresh.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "refreshNearbyCommonDialog");
                    jSONObject.put("url", strLIZLLL);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("refresh_page_type", iIntValue);
                    if (arrayList != null) {
                        objLJI = C021S.LJI(arrayList);
                    }
                    jSONObject2.put("refresh_resource_type", objLJI);
                    jSONObject2.put("refresh_action", iIntValue2);
                    jSONObject2.put("refresh_scene", refreshScene);
                    jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                    C1002310c54.LIZLLL("nearby_jsb_call_monitor", jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.bri.ref20", "me", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (iIntValue < 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -100, null, null, 6, null);
                    return;
                }
                RefreshType refreshTypeLIZIZ = C975660bO5.LIZIZ(iIntValue2);
                if (refreshTypeLIZIZ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -101, null, null, 6, null);
                } else {
                    C1009660cGv.LIZ(new C979910bUw(iIntValue, arrayList, refreshTypeLIZIZ, extraRequestParam, zBooleanValue));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1008310cEk.class), null, 2, null);
                }
            }
        };
    }
}
