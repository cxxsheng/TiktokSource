package com.tt.miniapp.component.nativeview.liveplayer.apihandler;

import X.AbstractC1793860wfl;
import X.C1793870wfm;
import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OperateLivePlayerContextApiHandler extends AbstractC1793860wfl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateLivePlayerContextApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793860wfl
    public void handleApi(C1793870wfm paramParser, ApiInvokeInfo apiInvokeInfo) {
        int iIntValue;
        View componentView;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpLivePlayerService) BdpManager.getInst().getService(BdpLivePlayerService.class)).isSupportNativeLivePlayer()) {
            callbackFeatureNotSupport();
            return;
        }
        NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.LIVE_PLAYER)) {
            NativeComponentService nativeComponentService2 = (NativeComponentService) getContext().getService(NativeComponentService.class);
            String str = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.livePlayerId");
            ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService2.getComponentViewV1(str);
            componentView = componentViewV1.getData();
            if (componentView == null) {
                String errMsg = componentViewV1.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                callbackInternalError(errMsg);
                return;
            }
        } else {
            String str2 = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.livePlayerId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId != null) {
                iIntValue = numMapToViewId.intValue();
            } else {
                iIntValue = -1;
            }
            componentView = ((NativeComponentService) getContext().getService(NativeComponentService.class)).getComponentView(iIntValue);
            if (componentView != null) {
            }
            callbackLivePlayerIdInvalid();
        }
        if (componentView instanceof BaseLivePlayer) {
            BdpPool.runOnMain(new ALambdaS309S0300000_35(paramParser, componentView, this, 31));
            return;
        }
        callbackLivePlayerIdInvalid();
    }
}
