package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1795920wj5;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetCenterOffsetHandler extends AbstractC1795920wj5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetCenterOffsetHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // X.AbstractC1795920wj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(X.C1795930wj6 r7, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r3 = (com.tt.miniapp.component.nativeview.NativeComponentService) r3
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.MAP
            boolean r0 = r3.isComponentExperiment(r0)
            java.lang.String r2 = "mapId invalid"
            java.lang.String r1 = "paramParser.mapId"
            if (r0 == 0) goto L49
            java.lang.String r0 = r7.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r1 = r3.getComponentViewV1(r0)
            boolean r0 = r1.isSuccess()
            if (r0 == 0) goto La0
            java.lang.Object r1 = r1.getData()
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto Lac
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
        L3b:
            if (r1 == 0) goto Lac
            org.json.JSONArray r5 = r7.LIZJ
            java.lang.String r0 = "paramParser.offset"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.bytedance.bdp.service.plug.map.model.BdpMap r4 = r1.getMapContext()
            goto L67
        L49:
            java.lang.String r0 = r7.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Integer r0 = r3.mapToViewId(r0)
            if (r0 != 0) goto L58
            r6.callbackInternalError(r2)
            return
        L58:
            int r0 = r0.intValue()
            android.view.View r1 = r3.getComponentView(r0)
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto Lac
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
            goto L3b
        L67:
            int r1 = r5.length()     // Catch: org.json.JSONException -> L8e
            r0 = 2
            if (r1 < r0) goto L86
            r0 = 0
            double r2 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getDouble(r5, r0)     // Catch: org.json.JSONException -> L8e
            r0 = 1
            double r0 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getDouble(r5, r0)     // Catch: org.json.JSONException -> L8e
            boolean r0 = r4.setCenterOffset(r2, r0)     // Catch: org.json.JSONException -> L8e
            if (r0 != 0) goto L82
            r6.callbackFeatureNotSupport()     // Catch: org.json.JSONException -> L8e
            return
        L82:
            r6.callbackOk()     // Catch: org.json.JSONException -> L8e
            return
        L86:
            org.json.JSONException r1 = new org.json.JSONException     // Catch: org.json.JSONException -> L8e
            java.lang.String r0 = "length invalid"
            r1.<init>(r0)     // Catch: org.json.JSONException -> L8e
            throw r1     // Catch: org.json.JSONException -> L8e
        L8e:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.web1.sy.map.set60"
            java.lang.String r0 = "hapi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "offset"
            r6.callbackParamsInvalid(r0)
            return
        La0:
            java.lang.String r0 = r1.getErrMsg()
            if (r0 != 0) goto La8
            java.lang.String r0 = ""
        La8:
            r6.callbackInternalError(r0)
            return
        Lac:
            r6.callbackInternalError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.map.SetCenterOffsetHandler.handleApi(X.0wj6, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
