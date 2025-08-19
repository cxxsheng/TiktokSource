package kotlin.jvm.internal;

import X.AbstractC1808180x2r;
import X.C0SU7;
import X.C1771900w6L;
import X.C1805760wyx;
import X.C1807130x1A;
import X.C1807630x1y;
import X.C1807690x24;
import X.C1807720x27;
import X.C1807840x2J;
import X.C479190Ijy;
import X.C481660Inx;
import X.InterfaceC1807680x23;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import com.bytedance.bdp.app.miniapp.se.mount.UnmountType;
import com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService;
import com.bytedance.bdp.app.miniapp.se.video.GetUserInfoError;
import com.bytedance.bdp.app.miniapp.se.video.PathVerifyError;
import com.bytedance.bdp.app.miniapp.se.video.UserHasNoPermissionError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessPipeline;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.processor.VideoStickersMarkersProcessor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.SuspendEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ALambdaS350S0300000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS350S0300000_35(RandomAnimViewModel randomAnimViewModel, RandomAnimViewModel randomAnimViewModel2, Function0<Unit> function0, Context context) {
        super(2);
        this.$t = context;
        this.l2 = randomAnimViewModel;
        this.l0 = randomAnimViewModel2;
        this.l1 = function0;
    }

    public static Intent com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1_698592612_android_media_projection_MediaProjectionManager_createScreenCaptureIntent$0(MediaProjectionManager mediaProjectionManager) {
        if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager)) {
            return mediaProjectionManager.createScreenCaptureIntent();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.createScreenCaptureIntent();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/content/Intent;");
        extraInfo.setHashTokenValue(698592612);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102100, "android/media/projection/MediaProjectionManager", "createScreenCaptureIntent", mediaProjectionManager, objArr, "android.content.Intent", extraInfo);
        return resultPreInvoke.isIntercept() ? (Intent) resultPreInvoke.getReturnValue() : mediaProjectionManager.createScreenCaptureIntent();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((BdpVideoProcessService) BdpManager.getInst().getService(BdpVideoProcessService.class)).videoPublish(((C1807840x2J) aLambdaS350S0300000_35.l2).LIZ, (Activity) aLambdaS350S0300000_35.l0, (VideoPublishInfo) aLambdaS350S0300000_35.l1, new InterfaceC1807680x23() { // from class: X.0x2P
            @Override // X.InterfaceC1807680x23
            public final void onCancel() {
                puppetValueSuspendChain.resume(Boolean.FALSE);
            }

            @Override // X.InterfaceC1807680x23
            public final void onSuccess() {
                puppetValueSuspendChain.resume(Boolean.TRUE);
            }

            @Override // X.InterfaceC1807680x23
            public final void LIZ(VideoProcessError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                puppetValueSuspendChain.resume(error);
            }

            @Override // X.InterfaceC1807680x23
            public final void LIZIZ(VideoPublishCallbackData result) {
                Intrinsics.checkNotNullParameter(result, "result");
                puppetValueSuspendChain.resume(result);
            }
        });
        return puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS350S0300000_35((C1807840x2J) aLambdaS350S0300000_35.l2, (Activity) aLambdaS350S0300000_35.l0, (VideoPublishInfo) aLambdaS350S0300000_35.l1, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        VideoStickersMarkersProcessor videoStickersMarkersProcessor = (VideoStickersMarkersProcessor) aLambdaS350S0300000_35.l2;
        String appId = ((VideoPublishInfo) aLambdaS350S0300000_35.l1).getAppInfo().getAppId();
        String openId = ((MentionTitleMarker) aLambdaS350S0300000_35.l0).getOpenId();
        if (openId == null) {
            openId = "";
        }
        return videoStickersMarkersProcessor.LJI(appId, openId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbstractC1808180x2r) aLambdaS350S0300000_35.l0).LIZ());
        sb.append(" processVideoMessageError");
        BdpLogger.i("miniapp_video_process_VideoProcessPipeline", StringBuilderCache.release(sb));
        return ((AbstractC1808180x2r) aLambdaS350S0300000_35.l0).LJFF(obj2, (C479190Ijy) aLambdaS350S0300000_35.l1).map(new ALambdaS611S0200000_35((VideoProcessPipeline) aLambdaS350S0300000_35.l2, (VideoProcessPipeline<Object, Object>) obj2, (Object) 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convert open id: ");
        sb.append(((MentionSticker) aLambdaS350S0300000_35.l0).getOpenId());
        BdpLogger.i("miniapp_video_process_VideoStickersMarkersProcessor", StringBuilderCache.release(sb));
        VideoStickersMarkersProcessor videoStickersMarkersProcessor = (VideoStickersMarkersProcessor) aLambdaS350S0300000_35.l2;
        String appId = ((VideoPublishInfo) aLambdaS350S0300000_35.l1).getAppInfo().getAppId();
        String openId = ((MentionSticker) aLambdaS350S0300000_35.l0).getOpenId();
        if (openId == null) {
            openId = "";
        }
        return videoStickersMarkersProcessor.LJI(appId, openId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        BdpLogger.i("VideoInspireManager", "requestShareMessage");
        ShareInfoModel shareInfoModel = (ShareInfoModel) param.data;
        if (shareInfoModel != null) {
            C1805760wyx c1805760wyx = (C1805760wyx) aLambdaS350S0300000_35.l1;
            VideoInspireManager videoInspireManager = (VideoInspireManager) aLambdaS350S0300000_35.l2;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS350S0300000_35.l0;
            c1805760wyx.LIZ("success", null);
            BdpPool.postMain(new ALambdaS309S0300000_35(videoInspireManager, bdpAppContext, shareInfoModel, 9));
            return (ShareInfoModel) param.data;
        }
        ErrorInfo errorInfo = param.errInfo;
        if (errorInfo.tr != null) {
            C1805760wyx c1805760wyx2 = (C1805760wyx) aLambdaS350S0300000_35.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get share info exception: ");
            sb.append(param.errInfo.tr);
            c1805760wyx2.LIZ("fail", StringBuilderCache.release(sb));
        } else {
            ((C1805760wyx) aLambdaS350S0300000_35.l1).LIZ("fail", errorInfo.msg);
        }
        VideoInspireManager videoInspireManager2 = (VideoInspireManager) aLambdaS350S0300000_35.l2;
        BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS350S0300000_35.l0;
        videoInspireManager2.getClass();
        VideoInspireManager.LJII(bdpAppContext2);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            Object systemService = ((Application) aLambdaS350S0300000_35.l1).getSystemService("media_projection");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            final MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) systemService;
            Intent intentCom_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1_698592612_android_media_projection_MediaProjectionManager_createScreenCaptureIntent$0 = com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1_698592612_android_media_projection_MediaProjectionManager_createScreenCaptureIntent$0(mediaProjectionManager);
            Intrinsics.checkNotNullExpressionValue(intentCom_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1_698592612_android_media_projection_MediaProjectionManager_createScreenCaptureIntent$0, "mediaProjectionManager.createScreenCaptureIntent()");
            BdpActivityResultRequest bdpActivityResultRequest = new BdpActivityResultRequest((Activity) aLambdaS350S0300000_35.l0);
            final PuppetValue puppetValueSuspendChain = map.suspendChain();
            final MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS350S0300000_35.l2;
            bdpActivityResultRequest.startForResult(intentCom_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1_698592612_android_media_projection_MediaProjectionManager_createScreenCaptureIntent$0, 1005, new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.livecast.core.MediaProjectorLiveCaster$prepareLiveCaster$1$2
                /* renamed from: com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$prepareLiveCaster$1$2_-1532726827_android_media_projection_MediaProjectionManager_getMediaProjection, reason: not valid java name */
                public static MediaProjection m1060x9d381261(MediaProjectionManager mediaProjectionManager2, int i, Intent intent) {
                    if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager2)) {
                        return mediaProjectionManager2.getMediaProjection(i, intent);
                    }
                    Object[] objArr = {Integer.valueOf(i), intent};
                    if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager2, objArr)) {
                        return mediaProjectionManager2.getMediaProjection(i, intent);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
                    extraInfo.setHashTokenValue(-1532726827);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager2, objArr, "android.media.projection.MediaProjection", extraInfo);
                    return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager2.getMediaProjection(i, intent);
                }

                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i, int i2, Intent intent) {
                    if (i == 1005 && i2 == -1 && intent != null) {
                        MediaProjection mediaProjectionM1060x9d381261 = m1060x9d381261(mediaProjectionManager, i2, intent);
                        if (mediaProjectionM1060x9d381261 != null) {
                            Object mLock = mediaProjectorLiveCaster.getMLock();
                            MediaProjectorLiveCaster mediaProjectorLiveCaster2 = mediaProjectorLiveCaster;
                            synchronized (mLock) {
                                mediaProjectorLiveCaster2.mMediaProjection = mediaProjectionM1060x9d381261;
                            }
                            puppetValueSuspendChain.resume(null);
                            return;
                        }
                        puppetValueSuspendChain.error(new IllegalStateException("getMediaProjection fail device unsupported screen record"));
                        return;
                    }
                    puppetValueSuspendChain.error(new IllegalStateException("getMediaProjection fail device unsupported screen record"));
                }
            });
            return (Throwable) puppetValueSuspendChain.suspend();
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) throws UserHasNoPermissionError, PathVerifyError, GetUserInfoError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C479190Ijy c479190Ijy = (C479190Ijy) aLambdaS350S0300000_35.l1;
        int i = (int) c479190Ijy.LIZ;
        if (i != C1807630x1y.LIZJ.code) {
            if (i != C1807630x1y.LIZIZ.code) {
                ErrorCode errorCode = C1807630x1y.LIZLLL;
                if (i != errorCode.code && i != C1807630x1y.LJ.code) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get share/video_message fail: err_no = ");
                    sb.append(((C479190Ijy) aLambdaS350S0300000_35.l1).LIZ);
                    throw new InternalError(StringBuilderCache.release(sb));
                }
                ToastManager.Companion.getGlobalInstance().showToast(((C1807720x27) aLambdaS350S0300000_35.l2).LIZ.getApplicationContext(), errorCode.msg, 1000L);
                throw new PathVerifyError(((VideoMountInfo) aLambdaS350S0300000_35.l0).getExtraInfo().getMicroAppAnchorInfo().getAnchorPath(), errorCode.msg);
            }
            throw new GetUserInfoError();
        }
        C481660Inx.LIZ(((C1807720x27) aLambdaS350S0300000_35.l2).LIZ, c479190Ijy.LIZIZ.LIZJ, null);
        throw new UserHasNoPermissionError();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) throws SuspendEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        int i = (int) ((C479190Ijy) aLambdaS350S0300000_35.l1).LIZ;
        boolean z = false;
        int i2 = 0;
        if (i == C1807630x1y.LIZJ.code) {
            C1807130x1A c1807130x1A = UnmountType.Companion;
            UnmountType unmountType = null;
            String type = VideoExtraInfo.optString$default(((VideoPublishInfo) aLambdaS350S0300000_35.l0).getExtraInfo(), "unmount_type", null, 2, null);
            c1807130x1A.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            UnmountType[] unmountTypeArrValues = UnmountType.values();
            int length = unmountTypeArrValues.length;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                UnmountType unmountType2 = unmountTypeArrValues[i2];
                if (Intrinsics.areEqual(unmountType2.getType(), type)) {
                    unmountType = unmountType2;
                    break;
                }
                i2++;
            }
            if (unmountType != UnmountType.USER_NO_PERMISSION && unmountType != UnmountType.NOT_MOUNT_SELF) {
                final PuppetValue puppetValueSuspendChain = map.suspendChain();
                C481660Inx.LIZ(((C1807690x24) aLambdaS350S0300000_35.l2).LIZ, ((C479190Ijy) aLambdaS350S0300000_35.l1).LIZIZ.LIZJ, new BdpShowModalCallback() { // from class: X.0x1x
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                        puppetValueSuspendChain.resume(Boolean.TRUE);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        puppetValueSuspendChain.resume(Boolean.TRUE);
                    }
                });
                puppetValueSuspendChain.suspend();
            }
        } else {
            ErrorCode errorCode = C1807630x1y.LIZLLL;
            if (i == errorCode.code) {
                ToastManager.Companion.getGlobalInstance().showToast(((C1807690x24) aLambdaS350S0300000_35.l2).LIZ.getApplicationContext(), errorCode.msg, 1000L);
            } else {
                ErrorCode errorCode2 = C1807630x1y.LJ;
                if (i == errorCode2.code) {
                    ToastManager.Companion.getGlobalInstance().showToast(((C1807690x24) aLambdaS350S0300000_35.l2).LIZ.getApplicationContext(), errorCode2.msg, 1000L);
                } else {
                    if (i == C1807630x1y.LIZIZ.code || i == C1807630x1y.LJFF.code) {
                    }
                    return Boolean.valueOf(z);
                }
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS350S0300000_35 aLambdaS350S0300000_35, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List list = (List) obj2;
        if (list != null) {
            RandomAnimViewModel randomAnimViewModel = (RandomAnimViewModel) aLambdaS350S0300000_35.l2;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                MediaModel mediaModel = (MediaModel) obj3;
                randomAnimViewModel.getClass();
                if (mediaModel.getWidth() >= 125 && mediaModel.getHeight() >= 125 && mediaModel.getWidth() / mediaModel.getHeight() <= 5.5d && mediaModel.getHeight() / mediaModel.getWidth() <= 8.0f) {
                    arrayList.add(obj3);
                }
            }
            if (!arrayList.isEmpty()) {
                list = arrayList;
            }
        }
        if (zBooleanValue && list != null && (!list.isEmpty())) {
            ((ArrayList) ((RandomAnimViewModel) aLambdaS350S0300000_35.l2).h).clear();
            ((ArrayList) ((RandomAnimViewModel) aLambdaS350S0300000_35.l2).h).addAll(list);
            Function0<Unit> function0 = (Function0) aLambdaS350S0300000_35.l0;
            if (function0 != null) {
                RandomAnimViewModel randomAnimViewModel2 = (RandomAnimViewModel) aLambdaS350S0300000_35.l2;
                randomAnimViewModel2.Zk1((Context) aLambdaS350S0300000_35.l1, randomAnimViewModel2.h, function0);
            }
        } else {
            RandomAnimViewModel randomAnimViewModel3 = (RandomAnimViewModel) aLambdaS350S0300000_35.l2;
            randomAnimViewModel3.d = false;
            if (((ArrayList) randomAnimViewModel3.h).isEmpty()) {
                C0SU7.LIZIZ(R.string.__res_0x7f11114a);
                C1771900w6L.LIZ.onEventV3("random_album_empty_toast");
            }
            Function0 function02 = (Function0) aLambdaS350S0300000_35.l0;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(C479190Ijy c479190Ijy, C1807720x27 c1807720x27, VideoMountInfo videoMountInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = c479190Ijy;
        this.l2 = c1807720x27;
        this.l0 = videoMountInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(VideoStickersMarkersProcessor videoStickersMarkersProcessor, VideoPublishInfo videoPublishInfo, MentionTitleMarker mentionTitleMarker, int i) {
        super(2);
        this.$t = i;
        this.l2 = videoStickersMarkersProcessor;
        this.l1 = videoPublishInfo;
        this.l0 = mentionTitleMarker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(MentionSticker mentionSticker, VideoStickersMarkersProcessor videoStickersMarkersProcessor, VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = mentionSticker;
        this.l2 = videoStickersMarkersProcessor;
        this.l1 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(C479190Ijy c479190Ijy, VideoPublishInfo videoPublishInfo, C1807690x24 c1807690x24, int i) {
        super(2);
        this.$t = i;
        this.l1 = c479190Ijy;
        this.l0 = videoPublishInfo;
        this.l2 = c1807690x24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS350S0300000_35(AbstractC1808180x2r abstractC1808180x2r, AbstractC1808180x2r<Object, Object> abstractC1808180x2r2, C479190Ijy c479190Ijy, VideoProcessPipeline<Object, Object> videoProcessPipeline) {
        super(2);
        this.$t = videoProcessPipeline;
        this.l0 = abstractC1808180x2r;
        this.l1 = abstractC1808180x2r2;
        this.l2 = c479190Ijy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(C1807840x2J c1807840x2J, Activity activity, VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.l2 = c1807840x2J;
        this.l0 = activity;
        this.l1 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(C1805760wyx c1805760wyx, VideoInspireManager videoInspireManager, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1805760wyx;
        this.l2 = videoInspireManager;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS350S0300000_35(Application application, Activity activity, MediaProjectorLiveCaster mediaProjectorLiveCaster, int i) {
        super(2);
        this.$t = i;
        this.l1 = application;
        this.l0 = activity;
        this.l2 = mediaProjectorLiveCaster;
    }
}
