package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1803560wvP;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetLocMarkerIconHandler extends AbstractC1803560wvP {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetLocMarkerIconHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    @Override // X.AbstractC1803560wvP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(X.C1803570wvQ r6, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r7) {
        /*
            r5 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r4 = r6.LIZJ
            java.lang.String r0 = "paramParser.iconPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r2 = (com.tt.miniapp.component.nativeview.NativeComponentService) r2
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.MAP
            boolean r0 = r2.isComponentExperiment(r0)
            java.lang.String r1 = "paramParser.mapId"
            r3 = 0
            if (r0 == 0) goto L4f
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.tt.miniapp.component.nativeview.BaseAppComponent r0 = r2.getComponentV1(r0)
            if (r0 == 0) goto L4d
            android.view.View r1 = r0.getView()
        L37:
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto L95
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
        L3d:
            if (r1 == 0) goto L95
            com.bytedance.bdp.service.plug.map.model.BdpMap r2 = r1.getMapContext()
            boolean r0 = r2.isMyLocationShowing()
            if (r0 != 0) goto L77
            r5.callbackShowLocationFalse()
            return
        L4d:
            r1 = r3
            goto L37
        L4f:
            java.lang.String r0 = r6.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Integer r0 = r2.mapToViewId(r0)
            if (r0 != 0) goto L60
            java.lang.String r0 = "mapId invalid"
            r5.callbackInternalError(r0)
            return
        L60:
            int r0 = r0.intValue()
            com.tt.miniapp.component.nativeview.BaseAppComponent r0 = r2.getComponent(r0)
            if (r0 == 0) goto L75
            android.view.View r1 = r0.getView()
        L6e:
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.map.Map
            if (r0 == 0) goto L95
            com.tt.miniapp.component.nativeview.map.Map r1 = (com.tt.miniapp.component.nativeview.map.Map) r1
            goto L3d
        L75:
            r1 = r3
            goto L6e
        L77:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getContext()
            r0 = 0
            android.graphics.Bitmap r1 = com.tt.miniapp.component.nativeview.map.MapUtil.parseMiniAppImagePath(r1, r4, r3, r0, r0)
            if (r1 != 0) goto L86
            r5.callbackIconPathInvalid()
            return
        L86:
            com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle r0 = new com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle
            r0.<init>()
            r0.locationIcon(r1)
            r2.setMyLocatePointStyle(r0)
            r5.callbackOk()
            return
        L95:
            java.lang.String r0 = "mapId is invalid"
            r5.callbackInternalError(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.map.SetLocMarkerIconHandler.handleApi(X.0wvQ, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
