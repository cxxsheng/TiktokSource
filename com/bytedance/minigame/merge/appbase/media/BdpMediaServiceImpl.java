package com.bytedance.minigame.merge.appbase.media;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaCaptureUtils;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickActivity;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickConfig;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpChooseMediaParam;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaHandleHelper;
import com.bytedance.minigame.merge.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class BdpMediaServiceImpl implements BdpMediaService {
    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public BdpFileChooseHandler createChooseFileHandler(Activity activity) {
        return new BdpFileChooseHandlerImpl(activity);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void openImageCapture(Activity activity, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        BdpMediaCaptureUtils.openImageCapture(activity, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.7
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == -1) {
                    ArrayList arrayList = new ArrayList();
                    String str = BdpMediaPickConfig.currentCameraPhotoPath;
                    if (!TextUtils.isEmpty(str)) {
                        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(str);
                        if (finalCanonicalFile != null && finalCanonicalFile.exists()) {
                            arrayList.add(new BdpMediaEntity(str, finalCanonicalFile.getName(), 0L, 0, finalCanonicalFile.length(), 0, "", 1));
                            bdpChooseMediaCallback.onSuccess(arrayList);
                            return;
                        }
                        BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file not exist path:");
                        sb.append(str);
                        bdpChooseMediaCallback2.onFail(3, StringBuilderCache.release(sb));
                        return;
                    }
                    bdpChooseMediaCallback.onFail(3, "file path is empty");
                    return;
                }
                bdpChooseMediaCallback.onCancel();
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void openVideoCapture(Activity activity, int i, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        BdpMediaCaptureUtils.openVideoCapture(activity, i, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.8
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i2, int i3, Intent intent) {
                if (i3 == -1) {
                    ArrayList arrayList = new ArrayList();
                    String str = BdpMediaPickConfig.currentCameraVideoPath;
                    if (!TextUtils.isEmpty(str)) {
                        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(str);
                        if (finalCanonicalFile != null && finalCanonicalFile.exists()) {
                            arrayList.add(new BdpMediaEntity(str, finalCanonicalFile.getName(), 0L, 0, finalCanonicalFile.length(), 0, "", 2));
                            bdpChooseMediaCallback.onSuccess(arrayList);
                            return;
                        }
                        BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file not exist path:");
                        sb.append(str);
                        bdpChooseMediaCallback2.onFail(3, StringBuilderCache.release(sb));
                        return;
                    }
                    bdpChooseMediaCallback.onFail(3, "file path is empty");
                    return;
                }
                bdpChooseMediaCallback.onCancel();
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void startMediaPickActivity(Activity activity, BdpAlbumConfig bdpAlbumConfig, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", bdpAlbumConfig.getPickMediaType());
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", bdpAlbumConfig.getSelectMaxCount());
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.9
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent2) {
                if (i2 == 19901026 && intent2 != null) {
                    ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("select_result");
                    if (bdpChooseMediaCallback != null) {
                        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                            bdpChooseMediaCallback.onSuccess(parcelableArrayListExtra);
                            return;
                        } else {
                            bdpChooseMediaCallback.onCancel();
                            return;
                        }
                    }
                    return;
                }
                bdpChooseMediaCallback.onFail(3, "error");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void chooseMedia(final Activity activity, final BdpAppContext bdpAppContext, final BdpChooseMediaParam bdpChooseMediaParam, final String str, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        BdpPool.runOnMain(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                boolean z;
                boolean z2;
                int i;
                int iMin;
                BdpMediaHandleHelper.Companion companion = BdpMediaHandleHelper.Companion;
                int iHandleSourceType = companion.handleSourceType(bdpChooseMediaParam.getSourceType());
                boolean z3 = false;
                boolean z4 = true;
                if ((iHandleSourceType & 2) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((iHandleSourceType & 1) > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int iHandleSelectMaxCount = companion.handleSelectMaxCount(bdpChooseMediaParam.getCount());
                JSONArray mediaType = bdpChooseMediaParam.getMediaType();
                if (mediaType.length() == 1 && mediaType.opt(0).equals("image")) {
                    i = 100;
                    z4 = false;
                    z3 = true;
                } else if (mediaType.length() == 1 && mediaType.opt(0).equals(UGCMonitor.TYPE_VIDEO)) {
                    i = 102;
                } else {
                    if (!z) {
                        i = 103;
                    } else {
                        i = 101;
                    }
                    z3 = true;
                }
                BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
                builder.setSelectMaxCount(iHandleSelectMaxCount);
                builder.setPickMediaType(i);
                builder.setAlbumMode(AlbumMode.CHOICE_COMPRESS);
                int maxDuration = (int) bdpChooseMediaParam.getMaxDuration();
                if (z && !z2) {
                    iMin = UserPublishActiveness.INVALID_VALUE;
                } else {
                    iMin = Math.min(Math.max(maxDuration, 3), 60);
                }
                if (z3) {
                    if (!z4) {
                        if (z) {
                            if (!z2) {
                                ChooseMediaMenuDialog.takeFromAlbum(activity, bdpAppContext, str, builder.build(), bdpChooseMediaCallback);
                                return;
                            }
                        } else if (z2) {
                            ChooseMediaMenuDialog.takePhoto(activity, bdpAppContext, str, bdpChooseMediaCallback);
                            return;
                        }
                    } else if (z && !z2) {
                        ChooseMediaMenuDialog.takeFromAlbum(activity, bdpAppContext, str, builder.build(), bdpChooseMediaCallback);
                        return;
                    }
                } else if (z) {
                    if (!z2) {
                        ChooseMediaMenuDialog.takeFromAlbum(activity, bdpAppContext, str, builder.build(), bdpChooseMediaCallback);
                        return;
                    }
                } else if (z2) {
                    ChooseMediaMenuDialog.takeVideo(activity, bdpAppContext, str, iMin, bdpChooseMediaCallback);
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(activity, bdpAppContext, i, iHandleSelectMaxCount, iMin, str, null, bdpChooseMediaCallback));
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void chooseVideo(Activity activity, int i, boolean z, boolean z2, final BdpChooseVideoCallback bdpChooseVideoCallback) {
        if (z2 && !z) {
            BdpMediaCaptureUtils.openVideoCapture(activity, i, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.4
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public void onActivityResult(int i2, int i3, Intent intent) {
                    if (i3 == -1) {
                        ArrayList arrayList = new ArrayList();
                        String str = BdpMediaPickConfig.currentCameraVideoPath;
                        if (!TextUtils.isEmpty(str)) {
                            File file = new File(str);
                            if (file.exists()) {
                                arrayList.add(new BdpMediaEntity(str, file.getName(), 0L, 0, file.length(), 0, ""));
                                bdpChooseVideoCallback.onSuccess(arrayList);
                                return;
                            }
                            BdpChooseVideoCallback bdpChooseVideoCallback2 = bdpChooseVideoCallback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file not exist path:");
                            sb.append(str);
                            bdpChooseVideoCallback2.onFail(StringBuilderCache.release(sb));
                            return;
                        }
                        bdpChooseVideoCallback.onFail("file path is empty");
                        return;
                    }
                    bdpChooseVideoCallback.onCancel();
                }
            });
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", 102);
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", 1);
        if (z2 || !z) {
            intent.putExtra("camera_type", 2);
        }
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.5
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i2, int i3, Intent intent2) {
                if (i3 == 19901026 && intent2 != null) {
                    ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("select_result");
                    if (bdpChooseVideoCallback != null) {
                        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                            bdpChooseVideoCallback.onSuccess(parcelableArrayListExtra);
                            return;
                        } else {
                            bdpChooseVideoCallback.onCancel();
                            return;
                        }
                    }
                    return;
                }
                bdpChooseVideoCallback.onFail("error");
            }
        });
    }

    public void doChooseImage(Activity activity, int i, boolean z, boolean z2, final BdpChooseImageCallback bdpChooseImageCallback) {
        if (z2 && !z) {
            BdpMediaCaptureUtils.openImageCapture(activity, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.2
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public void onActivityResult(int i2, int i3, Intent intent) {
                    if (i3 == -1) {
                        ArrayList arrayList = new ArrayList();
                        String str = BdpMediaPickConfig.currentCameraPhotoPath;
                        if (!TextUtils.isEmpty(str)) {
                            File file = new File(str);
                            if (file.exists()) {
                                arrayList.add(new BdpMediaEntity(str, file.getName(), 0L, 0, file.length(), 0, ""));
                                bdpChooseImageCallback.onSuccess(arrayList);
                                return;
                            }
                            BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file not exist path:");
                            sb.append(str);
                            bdpChooseImageCallback2.onFail(StringBuilderCache.release(sb));
                            return;
                        }
                        bdpChooseImageCallback.onFail("file path is empty");
                        return;
                    }
                    bdpChooseImageCallback.onCancel();
                }
            });
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) BdpMediaPickActivity.class);
        intent.putExtra("select_mode", 100);
        intent.putExtra("max_select_size", 2147483647L);
        intent.putExtra("max_select_count", i);
        if (z2 || !z) {
            intent.putExtra("camera_type", 1);
        }
        ActivityUtil.startActivityWithResultCallback(activity, intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.3
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i2, int i3, Intent intent2) {
                if (i3 == 19901026 && intent2 != null) {
                    ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("select_result");
                    if (bdpChooseImageCallback != null) {
                        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                            bdpChooseImageCallback.onSuccess(parcelableArrayListExtra);
                            return;
                        } else {
                            bdpChooseImageCallback.onCancel();
                            return;
                        }
                    }
                    return;
                }
                bdpChooseImageCallback.onFail("error");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public void chooseImage(final Activity activity, BdpAppContext bdpAppContext, final int i, final boolean z, final boolean z2, String str, final BdpChooseImageCallback bdpChooseImageCallback) {
        ArrayList arrayList = new ArrayList(2);
        if (z2) {
            arrayList.add(MiniGamePermissions.CAMERA);
        } else if (z) {
            arrayList.add(MiniGamePermissions.ALBUM);
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        new AppPermissionSerialRequester(bdpAppContext, new AppPermissionRequest(arrayList, builder.build()), true, str).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                bdpChooseImageCallback.onDenied(appPermissionResult);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                bdpChooseImageCallback.onFail(extendDataFetchResult.getErrMsg());
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                BdpMediaServiceImpl.this.doChooseImage(activity, i, z, z2, bdpChooseImageCallback);
            }
        });
    }
}
