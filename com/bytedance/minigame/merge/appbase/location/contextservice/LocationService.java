package com.bytedance.minigame.merge.appbase.location.contextservice;

import android.app.Activity;
import com.byted.mgl.merge.service.api.location.BdpHostMapNativeService;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.ChooseLocationEntity;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.OpenLocationEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class LocationService extends ContextService<BdpAppContext> {
    public abstract void chooseLocation(ChooseLocationEntity chooseLocationEntity, SimpleDataFetchListener<ChooseLocationEntity> simpleDataFetchListener);

    public abstract void getLocation(String str, ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> extendDataFetchListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void openLocation(OpenLocationEntity param, SimpleOperateListener callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity"));
            return;
        }
        BdpMapService bdpMapService = (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
        if (bdpMapService == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("fetch bdp service error"));
            return;
        }
        if (bdpMapService.createMapInstance() == null) {
            callback.onCompleted(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            return;
        }
        BdpHostMapNativeService bdpHostMapNativeService = (BdpHostMapNativeService) BdpManager.getInst().getService(BdpHostMapNativeService.class);
        if (bdpHostMapNativeService == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("fetch bdp service error"));
        } else if (!bdpHostMapNativeService.openLocation(currentActivity, param.name, param.address, param.latitude, param.longitude, param.scale, param.extraInfo)) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("open location fail"));
        } else {
            callback.onCompleted(BaseOperateResult.Companion.createOK());
        }
    }
}
