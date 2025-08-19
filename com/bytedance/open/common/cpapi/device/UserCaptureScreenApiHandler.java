package com.bytedance.open.common.cpapi.device;

import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UserCaptureScreenApiHandler extends AbsSyncApiHandler {
    public final IApiRuntime LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(final ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAppContext appContext = this.LIZ.getAppContext();
        ICaptureScreenManager captureScreenManager = ((DeviceServiceCn) appContext.getService(DeviceServiceCn.class)).getCaptureScreenManager();
        if (TextUtils.equals(getApiName(), "onUserCaptureScreen")) {
            if (Build.VERSION.SDK_INT >= 33 && appContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                str = "android.permission.READ_MEDIA_IMAGES";
            } else {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            if (ContextCompat.checkSelfPermission(appContext.getApplicationContext(), str) != 0) {
                return buildSystemAuthDeny();
            }
            captureScreenManager.registerCpApiCaptureScreenListener(new ICaptureScreenManager.CaptureScreenListener() { // from class: X.0IaN
                @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager.CaptureScreenListener
                public final void onCaptureScreen(String str2, long j) {
                    BdpAppContext appContext2 = this.LIZ.LIZ.getAppContext();
                    apiInvokeInfo.getJsonParams();
                    boolean zIsBackground = ((ForeBackgroundService) appContext2.getService(ForeBackgroundService.class)).isBackground();
                    if (zIsBackground) {
                        if (DebugUtil.DEBUGLOG) {
                            String str3 = this.LIZ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onUserCaptureScreen: isBackground = ");
                            sb.append(zIsBackground);
                            BdpLogger.d(str3, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(this.LIZ.getCurrentApiRuntime(), "userCaptureScreenObserved", BdpCpApiInvokeParam.EMPTY).build());
                }
            });
        } else {
            captureScreenManager.unregisterCpApiCaptureScreenListener();
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserCaptureScreenApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = sandboxAppApiRuntime;
        this.LIZIZ = "UserCaptureScreenApiHandler";
    }
}
