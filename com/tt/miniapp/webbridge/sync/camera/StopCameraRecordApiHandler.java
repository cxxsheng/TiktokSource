package com.tt.miniapp.webbridge.sync.camera;

import X.AbstractC1793200weh;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StopCameraRecordApiHandler extends AbstractC1793200weh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StopCameraRecordApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // X.AbstractC1793200weh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(X.C1793230wek r4, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r5) {
        /*
            r3 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.getContext()
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r2 = (com.tt.miniapp.component.nativeview.NativeComponentService) r2
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.CAMERA
            boolean r0 = r2.isComponentExperiment(r0)
            if (r0 == 0) goto L46
            java.lang.Object r1 = r4.LIZIZ
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r1 = r2.getComponentViewV1(r1)
            boolean r0 = r1.isSuccess()
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r1.getData()
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.camera.Camera
            if (r0 == 0) goto L7b
            com.tt.miniapp.component.nativeview.camera.Camera r1 = (com.tt.miniapp.component.nativeview.camera.Camera) r1
        L3b:
            if (r1 == 0) goto L7b
            com.tt.miniapp.webbridge.sync.camera.StopCameraRecordApiHandler$handleApi$1$1 r0 = new com.tt.miniapp.webbridge.sync.camera.StopCameraRecordApiHandler$handleApi$1$1
            r0.<init>()
            r1.stopRecord(r0)
            return
        L46:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L68
            java.lang.String r0 = "paramParser.cameraId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Integer r1 = r2.mapToViewId(r1)
        L57:
            if (r1 == 0) goto L7f
            int r0 = r1.intValue()
            android.view.View r1 = r2.getComponentView(r0)
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.camera.Camera
            if (r0 == 0) goto L7b
            com.tt.miniapp.component.nativeview.camera.Camera r1 = (com.tt.miniapp.component.nativeview.camera.Camera) r1
            goto L3b
        L68:
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L7f
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L57
        L6f:
            java.lang.String r0 = r1.getErrMsg()
            if (r0 != 0) goto L77
            java.lang.String r0 = ""
        L77:
            r3.callbackInternalError(r0)
            return
        L7b:
            r3.callbackCameraIdInvalid()
            return
        L7f:
            java.lang.String r0 = "invalid cameraId"
            r3.callbackInternalError(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.camera.StopCameraRecordApiHandler.handleApi(X.0wek, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
