package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1795970wjA;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ScreenToMapHandler extends AbstractC1795970wjA {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenToMapHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    @Override // X.AbstractC1795970wjA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(X.C1795960wj9 r6, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.graphics.Point r3 = new android.graphics.Point
            java.lang.Integer r0 = r6.LIZJ
            int r0 = r0.intValue()
            double r0 = (double) r0
            int r2 = com.bytedance.bdp.appbase.base.utils.NativeDimenUtil.convertRxToPx(r0)
            java.lang.Integer r0 = r6.LIZLLL
            int r0 = r0.intValue()
            double r0 = (double) r0
            int r0 = com.bytedance.bdp.appbase.base.utils.NativeDimenUtil.convertRxToPx(r0)
            r3.<init>(r2, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r4 = (com.tt.miniapp.component.nativeview.NativeComponentService) r4
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.MAP
            boolean r0 = r4.isComponentExperiment(r0)
            java.lang.String r2 = "paramParser.mapId"
            r1 = 0
            if (r0 == 0) goto L77
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.tt.miniapp.component.nativeview.BaseAppComponent r0 = r4.getComponentV1(r0)
            if (r0 == 0) goto L4b
            android.view.View r1 = r0.getView()
        L4b:
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto L9d
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
        L51:
            if (r1 == 0) goto L9d
            com.bytedance.bdp.service.plug.map.model.BdpMap r0 = r1.getMapContext()
            com.bytedance.bdp.service.plug.map.model.BdpLatLng r4 = r0.screenToMap(r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            double r1 = r4.latitude
            java.lang.String r0 = "latitude"
            r3.put(r0, r1)
            java.lang.String r2 = "longitude"
            double r0 = r4.longitude
            r3.put(r2, r0)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
            r0.<init>(r3)
            r5.callbackOk(r0)
            return
        L77:
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.Integer r0 = r4.mapToViewId(r0)
            if (r0 != 0) goto L88
            java.lang.String r0 = "mapId invalid"
            r5.callbackInternalError(r0)
            return
        L88:
            int r0 = r0.intValue()
            com.tt.miniapp.component.nativeview.BaseAppComponent r0 = r4.getComponent(r0)
            if (r0 == 0) goto L96
            android.view.View r1 = r0.getView()
        L96:
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto L9d
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
            goto L51
        L9d:
            com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler$Companion r2 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler.Companion
            java.lang.String r1 = r5.getApiName()
            java.lang.String r0 = "mapId"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.buildParamInvalid(r1, r0)
            r5.callbackData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.map.ScreenToMapHandler.handleApi(X.0wj9, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
