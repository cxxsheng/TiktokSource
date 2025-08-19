package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1795950wj8;
import X.C1795940wj7;
import android.view.View;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RemoveGroundOverlayHandler extends AbstractC1795950wj8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveGroundOverlayHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1795950wj8
    public void handleApi(C1795940wj7 paramParser, ApiInvokeInfo apiInvokeInfo) {
        BaseAppComponent component;
        Map map;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).use3DMap()) {
            callbackFeatureNotSupport();
            return;
        }
        NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
            String str = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.mapId");
            component = nativeComponentService.getComponentV1(str);
        } else {
            String str2 = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.mapId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId == null) {
                callbackInternalError("mapId invalid");
                return;
            }
            component = nativeComponentService.getComponent(numMapToViewId.intValue());
        }
        View view = null;
        if (component != null) {
            view = component.getView();
        }
        if ((view instanceof Map) && (map = (Map) view) != null) {
            map.getMapContext().removeGroundOverlay(paramParser.LIZJ);
            callbackOk();
        } else {
            callbackInternalError("mapId invalid");
        }
    }
}
