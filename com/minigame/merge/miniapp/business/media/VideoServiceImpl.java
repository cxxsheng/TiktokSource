package com.minigame.merge.miniapp.business.media;

import X.C1798990wo2;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.media.BdpChooseVideoCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.BdpMediaService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.business.media.VideoServiceImpl;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidItemListener;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS181S0400000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoServiceImpl extends VideoService {
    public final List<String> a;
    public final Lazy b;
    public int c;

    public final ArrayList<VideoPreloadTask> getPreloadTasks() {
        return (ArrayList) this.b.getValue();
    }

    public static final class VideoPreloadTask {
        public final int LIZ;
        public final long LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final String LJFF;
        public final String LJI;
        public final String LJII;
        public final String LJIIIIZZ;
        public Function2<? super State, ? super Exception, Unit> LJIIIZ;
        public String LJIIJ;

        public enum State {
            SUCCEED,
            ERROR
        }

        public final void LIZ() {
            Function2<? super State, ? super Exception, Unit> function2 = this.LJIIIZ;
            if (function2 != null) {
                function2.invoke(State.ERROR, new RuntimeException("preload failed or canceled."));
            }
        }

        public VideoPreloadTask(String keyPrefix, int i, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
            this.LIZ = i;
            this.LIZIZ = j;
            this.LIZJ = str;
            this.LIZLLL = str2;
            this.LJ = str3;
            this.LJFF = str4;
            this.LJI = str5;
            this.LJII = str6;
            this.LJIIIIZZ = str7;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        Iterator<VideoPreloadTask> it = getPreloadTasks().iterator();
        while (it.hasNext()) {
            TTVideoEngine.cancelPreloadTask(it.next().LJIIJ);
        }
        getPreloadTasks().clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".mp4", ".3gp", ".mpeg", ".avi", ".mov", ".wmv", ".vob", ".m4v", ".webm", ".rmvb", ".mkv", ".f4v", ".flv"});
        C1798990wo2.LIZIZ(context);
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(78));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService
    public BaseOperateResult cancelPreloadVideoTask(int i) {
        VideoPreloadTask next;
        Iterator<VideoPreloadTask> it = getPreloadTasks().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        VideoPreloadTask videoPreloadTask = next;
        if (videoPreloadTask == null) {
            return BaseOperateResult.Companion.createOK();
        }
        TTVideoEngine.cancelPreloadTask(videoPreloadTask.LJIIJ);
        getPreloadTasks().remove(videoPreloadTask);
        return BaseOperateResult.Companion.createOK();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService
    public void chooseVideo(int i, int i2, final VideoService.ResultCallback<List<String>> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed(VideoService.Companion.getCAUSE_INTERNAL_ERROR(), "Can't get current activity.");
            return;
        }
        BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
        VideoService.Companion companion = VideoService.Companion;
        boolean z2 = false;
        if ((companion.getSOURCE_GALLERY() & i) > 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & companion.getSOURCE_CAMERA()) > 0) {
            z2 = true;
        }
        bdpMediaService.chooseVideo(currentActivity, i2, z, z2, new BdpChooseVideoCallback() { // from class: X.0wf8
            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseVideoCallback
            public final void onCancel() {
                callback.onFailed(VideoService.Companion.getCAUSE_CANCEL(), "Canceled");
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseVideoCallback
            public final void onFail(String str) {
                callback.onFailed(VideoService.Companion.getCAUSE_INTERNAL_ERROR(), "Choose failed");
            }

            @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseVideoCallback
            public final void onSuccess(List<BdpMediaEntity> list) {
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
                callback.onFailed(VideoService.Companion.getCAUSE_INTERNAL_ERROR(), "No result return");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService
    public void saveVideoToAlbum(final String filePath, final boolean z, final VideoService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Build.VERSION.SDK_INT < 29) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(MiniGamePermissions.ALBUM);
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setAutoSystemAuth(true);
            new AppPermissionSerialRequester(getAppContext(), new AppPermissionRequest(arrayList, builder.build()), true, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game.inner")).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0wfA
                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.onFailed(VideoService.Companion.getCAUSE_FILE_PERMISSION_DENIED(), "user reject.");
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    VideoService.ResultLessCallback resultLessCallback = callback;
                    int cause_internal_error = VideoService.Companion.getCAUSE_INTERNAL_ERROR();
                    String errMsg = result.getErrMsg();
                    if (errMsg == null) {
                        errMsg = "";
                    }
                    resultLessCallback.onFailed(cause_internal_error, errMsg);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.doSaveVideoToAlbum(filePath, z, callback);
                }
            });
            return;
        }
        doSaveVideoToAlbum(filePath, z, callback);
    }

    public final void doSaveVideoToAlbum(String str, boolean z, VideoService.ResultLessCallback resultLessCallback) {
        File file;
        if (TextUtils.isEmpty(str)) {
            resultLessCallback.onFailed(VideoService.Companion.getCAUSE_NO_SUCH_FILE(), "No such file.");
            return;
        }
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        if (!pathService.isReadable(str)) {
            resultLessCallback.onFailed(VideoService.Companion.getCAUSE_FILE_PERMISSION_DENIED(), "No read permission.");
            return;
        }
        if (z) {
            file = new File(str);
        } else {
            file = new File(pathService.toRealPath(str));
        }
        if (!file.exists()) {
            resultLessCallback.onFailed(VideoService.Companion.getCAUSE_NO_SUCH_FILE(), "No such file.");
            return;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0) {
            List<String> list = this.a;
            String strSubstring = str.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (list.contains(lowerCase)) {
                try {
                    Application applicationContext = getAppContext().getApplicationContext();
                    if (Build.VERSION.SDK_INT >= 29) {
                        ContentResolver contentResolver = applicationContext.getContentResolver();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(MiPushMessage.KEY_TITLE, file.getName());
                        contentValues.put("mime_type", MimeTypeUtil.getMimeType(file));
                        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
                            IOUtils.copy(new FileInputStream(file), contentResolver.openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert));
                        } else {
                            resultLessCallback.onFailed(VideoService.Companion.getCAUSE_NO_SUCH_FILE(), "No such file.");
                            return;
                        }
                    } else {
                        File file2 = new File(MglPathUtil.LIZ(), file.getName());
                        IOUtils.copyFile(file, file2, false);
                        applicationContext.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file2)));
                    }
                    resultLessCallback.onSucceed();
                    return;
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.vid94", "doSaveVideoToAlbum", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    resultLessCallback.onFailed(VideoService.Companion.getCAUSE_NO_SUCH_FILE(), "File not exists");
                    return;
                } catch (RuntimeException e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.med.vid94", "doSaveVideoToAlbum", "java/lang/RuntimeException", ProfileManager.VERSION);
                    resultLessCallback.onFailed(VideoService.Companion.getCAUSE_FORMAT_NOT_SUPPORT(), "Format not support");
                    return;
                }
            }
        }
        resultLessCallback.onFailed(VideoService.Companion.getCAUSE_FORMAT_NOT_SUPPORT(), "Format not support");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService
    public DataFetchResult<Integer> createPreloadVideoTask(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super Exception, Unit> function2) throws NoSuchAlgorithmException {
        Resolution resolution;
        boolean z;
        boolean z2;
        int i;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        int i2 = this.c;
        this.c = i2 + 1;
        final VideoPreloadTask videoPreloadTask = new VideoPreloadTask(appId, i2, j, str, str2, str3, str4, str5, str6, str7);
        getPreloadTasks().add(videoPreloadTask);
        videoPreloadTask.LJIIIZ = new ALambdaS181S0400000_35((Function1) function1, (Function1<? super Integer, Unit>) videoPreloadTask, (VideoPreloadTask) this, (VideoServiceImpl) function2, (Function2<? super Integer, ? super Exception, Unit>) 4);
        String str8 = videoPreloadTask.LJIIIIZZ;
        Resolution resolution2 = Resolution.SuperHigh;
        if (str8 != null && str8.length() != 0) {
            Resolution[] allResolutions = Resolution.getAllResolutions();
            Intrinsics.checkNotNullExpressionValue(allResolutions, "getAllResolutions()");
            int length = allResolutions.length;
            for (int i3 = 0; i3 < length; i3++) {
                resolution = allResolutions[i3];
                if (StringsKt__StringsJVMKt.equals(resolution.toString(VideoRef.TYPE_VIDEO), str8, true)) {
                    break;
                }
            }
            resolution = resolution2;
        } else {
            resolution = resolution2;
        }
        String str9 = videoPreloadTask.LJII;
        if (str9 != null && str9.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String str10 = videoPreloadTask.LJII;
            VideoRef videoRef = new VideoRef();
            try {
                videoRef.extractFields(new JSONObject(str10));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.vid127", "stfvimod", "org/json/JSONException", ProfileManager.VERSION);
            }
            VideoModel videoModel = new VideoModel();
            videoModel.setVideoRef(videoRef);
            PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, videoPreloadTask.LIZIZ, false);
            preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0wnq
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    if (preLoaderItemCallBackInfo == null) {
                        return;
                    }
                    int key = preLoaderItemCallBackInfo.getKey();
                    if (key != 1) {
                        if (key != 2) {
                            if (key != 3 && key != 5) {
                                return;
                            }
                            videoPreloadTask.LIZ();
                            return;
                        }
                        Function2<? super VideoServiceImpl.VideoPreloadTask.State, ? super Exception, Unit> function22 = videoPreloadTask.LJIIIZ;
                        if (function22 == null) {
                            return;
                        }
                        function22.invoke(VideoServiceImpl.VideoPreloadTask.State.SUCCEED, null);
                        return;
                    }
                    List<VideoInfo> list = preLoaderItemCallBackInfo.usingUrlInfos;
                    if (list == null || list.size() <= 0) {
                        return;
                    }
                    VideoInfo videoInfo = list.get(0);
                    videoPreloadTask.LJIIJ = videoInfo.getValueStr(15);
                }
            });
            TTVideoEngine.addTask(preloaderVideoModelItem);
        } else {
            String str11 = videoPreloadTask.LIZLLL;
            if (str11 != null && str11.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str12 = videoPreloadTask.LIZLLL;
                String str13 = videoPreloadTask.LJ;
                final String str14 = videoPreloadTask.LJFF;
                final String str15 = videoPreloadTask.LJI;
                PreloaderVidItem preloaderVidItem = new PreloaderVidItem(str12, resolution, videoPreloadTask.LIZIZ, false);
                if (str13 != null && str13.length() != 0 && str15 != null && str15.length() != 0) {
                    try {
                        i = Integer.parseInt(str13);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.med.vid127", "stfvid2", "java/lang/Throwable", ProfileManager.VERSION);
                        i = 2;
                    }
                    preloaderVidItem.mApiVersion = i;
                    preloaderVidItem.mListener = new PreloaderVidItemListener() { // from class: X.0wnr
                        @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                        public final void onUsingUrlInfos(List<VideoInfo> list) {
                            if (list != null && list.size() != 0) {
                                VideoInfo videoInfo = list.get(0);
                                videoPreloadTask.LJIIJ = videoInfo.getValueStr(15);
                            }
                        }

                        @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                        public final String authString(String str16, int i4) {
                            String str17 = str14;
                            if (str17 == null) {
                                return "";
                            }
                            return str17;
                        }

                        @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                        public final String apiString(Map<String, String> map, String str16, int i4) {
                            String strLIZ = C02G9.LIZ(str15, map);
                            Intrinsics.checkNotNullExpressionValue(strLIZ, "urlWithVideoId(vidDataSourceUrl, param)");
                            return strLIZ;
                        }
                    };
                    preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0wns
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            if (preLoaderItemCallBackInfo != null) {
                                int key = preLoaderItemCallBackInfo.getKey();
                                if (key != 2) {
                                    if (key != 3 && key != 5) {
                                        return;
                                    }
                                    videoPreloadTask.LIZ();
                                    return;
                                }
                                Function2<? super VideoServiceImpl.VideoPreloadTask.State, ? super Exception, Unit> function22 = videoPreloadTask.LJIIIZ;
                                if (function22 == null) {
                                    return;
                                }
                                function22.invoke(VideoServiceImpl.VideoPreloadTask.State.SUCCEED, null);
                            }
                        }
                    });
                    TTVideoEngine.addTask(preloaderVidItem);
                } else {
                    Function2<? super VideoPreloadTask.State, ? super Exception, Unit> function22 = videoPreloadTask.LJIIIZ;
                    if (function22 != null) {
                        function22.invoke(VideoPreloadTask.State.ERROR, new IllegalArgumentException("failed to parse resource params."));
                    }
                }
            } else {
                String str16 = videoPreloadTask.LIZJ;
                if (str16 != null && str16.length() != 0) {
                    String str17 = videoPreloadTask.LIZJ;
                    String strComputeMD5 = TTVideoEngine.computeMD5(str17);
                    videoPreloadTask.LJIIJ = strComputeMD5;
                    PreloaderURLItem preloaderURLItem = new PreloaderURLItem(strComputeMD5, (String) null, videoPreloadTask.LIZIZ, new String[]{str17});
                    preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0wnp
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            if (preLoaderItemCallBackInfo != null) {
                                int key = preLoaderItemCallBackInfo.getKey();
                                if (key != 2) {
                                    if (key != 3 && key != 5) {
                                        return;
                                    }
                                    videoPreloadTask.LIZ();
                                    return;
                                }
                                Function2<? super VideoServiceImpl.VideoPreloadTask.State, ? super Exception, Unit> function23 = videoPreloadTask.LJIIIZ;
                                if (function23 == null) {
                                    return;
                                }
                                function23.invoke(VideoServiceImpl.VideoPreloadTask.State.SUCCEED, null);
                            }
                        }
                    });
                    TTVideoEngine.addTask(preloaderURLItem);
                } else {
                    Function2<? super VideoPreloadTask.State, ? super Exception, Unit> function23 = videoPreloadTask.LJIIIZ;
                    if (function23 != null) {
                        function23.invoke(VideoPreloadTask.State.ERROR, new IllegalArgumentException("failed to parse resource params."));
                    }
                }
            }
        }
        return DataFetchResult.Companion.createOK(Integer.valueOf(videoPreloadTask.LIZ));
    }
}
