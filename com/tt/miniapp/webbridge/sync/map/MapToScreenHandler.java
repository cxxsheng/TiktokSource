package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1795890wj2;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MapToScreenHandler extends AbstractC1795890wj2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapToScreenHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
    @Override // X.AbstractC1795890wj2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(X.C1795900wj3 r6, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.bdp.service.plug.map.model.BdpLatLng r2 = new com.bytedance.bdp.service.plug.map.model.BdpLatLng
            java.lang.Double r1 = r6.LIZJ
            java.lang.String r0 = "paramParser.latitude"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            double r3 = r1.doubleValue()
            java.lang.Double r1 = r6.LIZLLL
            java.lang.String r0 = "paramParser.longitude"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            double r0 = r1.doubleValue()
            r2.<init>(r3, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r3 = (com.tt.miniapp.component.nativeview.NativeComponentService) r3
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.MAP
            boolean r0 = r3.isComponentExperiment(r0)
            java.lang.String r1 = "paramParser.mapId"
            if (r0 == 0) goto L84
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r1 = r3.getComponentViewV1(r0)
            boolean r0 = r1.isSuccess()
            if (r0 == 0) goto La4
            java.lang.Object r1 = r1.getData()
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto Lb0
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
        L54:
            if (r1 == 0) goto Lb0
            com.bytedance.bdp.service.plug.map.model.BdpMap r0 = r1.getMapContext()
            android.graphics.Point r3 = r0.mapToScreen(r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            int r0 = r3.x
            int r1 = com.bytedance.bdp.appbase.base.utils.NativeDimenUtil.convertPxToRx(r0)
            java.lang.String r0 = "x"
            r2.put(r0, r1)
            int r0 = r3.y
            int r1 = com.bytedance.bdp.appbase.base.utils.NativeDimenUtil.convertPxToRx(r0)
            java.lang.String r0 = "y"
            r2.put(r0, r1)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
            r0.<init>(r2)
            r5.callbackOk(r0)
            return
        L84:
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Integer r0 = r3.mapToViewId(r0)
            if (r0 != 0) goto L95
            java.lang.String r0 = "mapId invalid"
            r5.callbackInternalError(r0)
            return
        L95:
            int r0 = r0.intValue()
            android.view.View r1 = r3.getComponentView(r0)
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto Lb0
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
            goto L54
        La4:
            java.lang.String r0 = r1.getErrMsg()
            if (r0 != 0) goto Lac
            java.lang.String r0 = ""
        Lac:
            r5.callbackInternalError(r0)
            return
        Lb0:
            com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler$Companion r2 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler.Companion
            java.lang.String r1 = r5.getApiName()
            java.lang.String r0 = "mapId"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.buildParamInvalid(r1, r0)
            r5.callbackData(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.map.MapToScreenHandler.handleApi(X.0wj3, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
