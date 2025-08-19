package com.bytedance.minigame.merge.app.minigame.basic.volume;

import X.C484670Iso;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VolumeControlService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final int CAUSE_TRANSFORM_FAILED = 1;
    public static final int CAUSE_NULL_STREAM_TYPE = 2;
    public static final int CAUSE_INTERNAL_ERROR = 3;

    /* loaded from: classes30.dex */
    public interface ResultCallback<T> {
        void onFailed(int i, String str);

        void onNativeException(Throwable th);

        void onSucceed(T t2);
    }

    /* loaded from: classes30.dex */
    public interface ResultLessCallback {
        void onFailed(int i, String str);

        void onNativeException(Throwable th);

        void onSucceed();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static final class Companion {
        public final int getCAUSE_INTERNAL_ERROR() {
            return VolumeControlService.CAUSE_INTERNAL_ERROR;
        }

        public final int getCAUSE_NULL_STREAM_TYPE() {
            return VolumeControlService.CAUSE_NULL_STREAM_TYPE;
        }

        public final int getCAUSE_TRANSFORM_FAILED() {
            return VolumeControlService.CAUSE_TRANSFORM_FAILED;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeControlService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void getVolumeControlStream(ResultCallback<Integer> callback) {
        int volumeStreamType;
        VolumeCtrlInterface volumeCtrlInterface;
        Intrinsics.checkNotNullParameter(callback, "callback");
        VolumeStreamHelper volumeStreamHelper = VolumeStreamHelper.INSTANCE;
        BdpAppContext appContext = getAppContext();
        if ((appContext instanceof C484670Iso) && appContext != null && (volumeCtrlInterface = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getVolumeCtrlInterface()) != null) {
            volumeStreamType = volumeCtrlInterface.getVolumeStreamType();
        } else {
            volumeStreamType = CAUSE_INTERNAL_ERROR;
        }
        callback.onSucceed(Integer.valueOf(volumeStreamHelper.reTransformType(volumeStreamType)));
    }

    public final void setVolumeControlStream(int i, ResultLessCallback resultLessCallback) {
        VolumeCtrlInterface volumeCtrlInterface;
        int iTransformType = VolumeStreamHelper.INSTANCE.transformType(i, -1);
        if (iTransformType == -1) {
            if (resultLessCallback != null) {
                resultLessCallback.onFailed(CAUSE_TRANSFORM_FAILED, "");
            }
        } else {
            BdpAppContext appContext = getAppContext();
            if ((appContext instanceof C484670Iso) && appContext != null && (volumeCtrlInterface = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getVolumeCtrlInterface()) != null) {
                volumeCtrlInterface.setVolumeStreamType(iTransformType);
            }
        }
    }
}
