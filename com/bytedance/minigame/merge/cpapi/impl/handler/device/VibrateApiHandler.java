package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IVibrateManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsVibrateLongApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VibrateApiHandler extends AbsVibrateLongApiHandler {
    public final long VIBREATE_LONG_TIME;
    public final long VIBREATE_SHORT_TIME;

    public final long getVIBREATE_LONG_TIME() {
        return this.VIBREATE_LONG_TIME;
    }

    public final long getVIBREATE_SHORT_TIME() {
        return this.VIBREATE_SHORT_TIME;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        long j;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IVibrateManager vibrateManager = ((DeviceService) getContext().getService(DeviceService.class)).getVibrateManager();
        if (!vibrateManager.isVibratorEnable()) {
            callbackVibratorDisable();
            return;
        }
        if (TextUtils.equals(getApiName(), "vibrateLong")) {
            j = this.VIBREATE_LONG_TIME;
        } else {
            j = this.VIBREATE_SHORT_TIME;
        }
        vibrateManager.vibrate(j);
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VibrateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.VIBREATE_LONG_TIME = 400L;
        this.VIBREATE_SHORT_TIME = 30L;
    }
}
