package com.tt.miniapp.business.media;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.tt.miniapp.video.format.TTVideoFormat;
import com.tt.miniapp.video.preload.TTVideoPreloadHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class VideoServiceImpl extends VideoService {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "VideoServiceImpl";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService
    public BaseOperateResult cancelPreloadVideoTask(int i) {
        if (TTVideoPreloadHelper.cancelPreloadVideoTask(i)) {
            return BaseOperateResult.Companion.createOK();
        }
        return BaseOperateResult.Companion.createInternalError("not success");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService
    public void getSupportFormat(Function1<? super List<String>, Unit> onSucceed, Function1<? super ErrorInfo, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(onSucceed, "onSucceed");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        TTVideoFormat.INSTANCE.getSupportFormat(getAppContext(), onSucceed, onFailed);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService
    public void saveVideoToAlbum(final String filePath, final VideoService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.ALBUM);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setMediaTypes(CollectionsKt__CollectionsJVMKt.listOf(MediaType.WRITE_MEDIA));
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(10));
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listListOf, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.business.media.VideoServiceImpl.saveVideoToAlbum.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) throws IllegalArgumentException {
                Intrinsics.checkNotNullParameter(result, "result");
                VideoServiceImpl.this.doSaveVideoToAlbum(filePath, callback);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "onDenied", result);
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    callback.onFailed(2, "user reject", ResultType.ERROR_USER_AUTH_DENY);
                } else {
                    callback.onFailed(2, "user reject", ResultType.ERROR_SYSTEM_AUTH_DENY);
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.e("AppAuthorizeCallback", "onFail");
                String str = "";
                if (!result.isCustomerBizError()) {
                    VideoService.ResultLessCallback resultLessCallback = callback;
                    String errMsg = result.getErrMsg();
                    if (errMsg != null) {
                        str = errMsg;
                    }
                    resultLessCallback.onFailed(2, str, result.getResultType());
                    return;
                }
                VideoService.ResultLessCallback resultLessCallback2 = callback;
                String errMsg2 = result.getErrMsg();
                if (errMsg2 != null) {
                    str = errMsg2;
                }
                resultLessCallback2.onFailed(2, str, null);
            }
        }, "bpea-miniapp_previewImage_saveToAlbum");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1 A[Catch: RuntimeException -> 0x011b, FileNotFoundException -> 0x0125, TryCatch #2 {FileNotFoundException -> 0x0125, RuntimeException -> 0x011b, blocks: (B:15:0x004a, B:17:0x0060, B:19:0x0064, B:39:0x0117, B:21:0x006e, B:23:0x0082, B:25:0x0088, B:27:0x0095, B:29:0x00a1, B:31:0x00c4, B:32:0x00d0, B:33:0x00db, B:35:0x00f5, B:36:0x00f8), top: B:47:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db A[Catch: RuntimeException -> 0x011b, FileNotFoundException -> 0x0125, TryCatch #2 {FileNotFoundException -> 0x0125, RuntimeException -> 0x011b, blocks: (B:15:0x004a, B:17:0x0060, B:19:0x0064, B:39:0x0117, B:21:0x006e, B:23:0x0082, B:25:0x0088, B:27:0x0095, B:29:0x00a1, B:31:0x00c4, B:32:0x00d0, B:33:0x00db, B:35:0x00f5, B:36:0x00f8), top: B:47:0x004a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doSaveVideoToAlbum(java.lang.String r22, com.bytedance.bdp.appbase.service.protocol.media.VideoService.ResultLessCallback r23) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.media.VideoServiceImpl.doSaveVideoToAlbum(java.lang.String, com.bytedance.bdp.appbase.service.protocol.media.VideoService$ResultLessCallback):void");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService
    public void chooseVideo(int i, int i2, final VideoService.ResultCallback<List<String>> callback) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed(3, "Can't get current activity.");
            return;
        }
        if ((i & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        BdpChooseMediaCallback bdpChooseMediaCallback = new BdpChooseMediaCallback() { // from class: com.tt.miniapp.business.media.VideoServiceImpl$chooseVideo$bdpChooseMediaCallback$1
            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public void onCancel() {
                callback.onFailed(7, "Canceled");
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public void onSuccess(List<BdpMediaEntity> list) {
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<BdpMediaEntity> it = list.iterator();
                    while (it.hasNext()) {
                        String str = it.next().path;
                        Intrinsics.checkNotNullExpressionValue(str, "entity.path");
                        arrayList.add(str);
                    }
                    callback.onSucceed(arrayList);
                    return;
                }
                callback.onFailed(7, new String());
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public /* bridge */ /* synthetic */ void onFail(Integer num, String str) {
                onFail(num.intValue(), str);
            }

            public void onFail(int i3, String str) {
                if (i3 == 10) {
                    callback.onFailed(10, "");
                    return;
                }
                VideoService.ResultCallback<List<String>> resultCallback = callback;
                if (str == null) {
                    str = "Choose media unknown error";
                }
                resultCallback.onFailed(3, str);
            }
        };
        if (z2) {
            if (!z) {
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openVideoCapture(currentActivity, i2, bdpChooseMediaCallback);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(currentActivity, 102, 1, i2, z, z2, null, bdpChooseMediaCallback));
                return;
            }
        }
        if (!z) {
            return;
        }
        BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
        builder.setPickMediaType(102);
        builder.setMaxDuration(i2);
        builder.setSelectMaxCount(1);
        ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).startMediaPickActivity(currentActivity, builder.build(), bdpChooseMediaCallback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService
    public DataFetchResult<Integer> createPreloadVideoTask(long j, String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String str6, String str7, final Function1<? super Integer, Unit> function1, final Function2<? super Integer, ? super Exception, Unit> function2) {
        return DataFetchResult.Companion.createOK(Integer.valueOf(TTVideoPreloadHelper.createPreloadVideoTask(getAppContext(), j, str, jSONObject, str2, str3, str4, str5, str6, str7, new TTVideoPreloadHelper.PreloadVideoTaskListener() { // from class: com.tt.miniapp.business.media.VideoServiceImpl$createPreloadVideoTask$task$1
            @Override // com.tt.miniapp.video.preload.TTVideoPreloadHelper.PreloadVideoTaskListener
            public void onSuccess(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }

            @Override // com.tt.miniapp.video.preload.TTVideoPreloadHelper.PreloadVideoTaskListener
            public void onError(int i, Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<Integer, Exception, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(i), e);
                }
            }
        }).getTaskId()));
    }
}
