package com.ss.android.ugc.aweme.fe.method;

import O.O;
import X.C0I8P;
import X.C14RO;
import X.C531060KlR;
import X.C531730KmW;
import X.C531750KmY;
import X.C536810Kui;
import X.C536950Kuw;
import X.C5770026r;
import X.C619602Nb;
import X.C681840Qi3;
import X.InterfaceC539370Kyq;
import Y.ACallableS109S0200000_12;
import Y.AObjectS14S1201000_12;
import Y.AObjectS187S0200000_12;
import Y.AObjectS303S0100000_12;
import Y.AObjectS43S0201000_12;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class H5UploadFileMethod implements IJavaMethod, InterfaceC539370Kyq, ActivityResultListener {
    public static String DOMAIN = "vas-lf-x.snssdk.com";
    public static String SERVER_PARAMS = "&region=CN&appid=1128";
    public JSONObject authInfo;
    public boolean bigFileCompress;
    public String creationId;
    public boolean isCancelUpload;
    public boolean isMultiSelect;
    public boolean isSupportedVideo;
    public SparseArray<AvatarUri> mAvatarUriList;
    public WeakReference<Context> mContextRef;
    public List<String> mFileNameList;
    public String mFrom;
    public List<WeakHandler.IHandler> mIHandlerList;
    public int mImageWidth;
    public IESJsBridge mJsBridge;
    public AtomicInteger mMultiUploadFailNum;
    public AtomicInteger mMultiUploadSuccessNum;
    public Function0<Unit> mOnUploadFinishedListener;
    public boolean mSkipImgBase64;
    public List<UploadCompressImageHelper> mUploadCompressImageHelperList;
    public String mUploadFileName;
    public int maxSelectNum;
    public int maxSelectVideoCount;
    public int minImageHeight;
    public int minImageWidth;
    public boolean needCrop;
    public long originalImageMaxSize;
    public boolean shouldUseSensitiveServer;
    public boolean shouldWithCamera;
    public String uploadImagePath;
    public String mImageSource = "";
    public float rectRatio = 1.0f;
    public boolean mNeedResize = true;
    public String authToken = "";
    public String accessKey = "";
    public String spaceName = "";
    public String sessionToken = "";
    public String secretAccessKey = "";
    public String accessKeyId = "";
    public String videoInfo = "";
    public JSONObject imgAndVideoJsonObject = new JSONObject();
    public boolean imgUploaded = false;
    public boolean videoUploaded = true;
    public ArrayList<String> imageFiles = new ArrayList<>();
    public int imageLocalFileUploadIndex = 0;
    public ArrayList<String> videoFiles = new ArrayList<>();
    public String preferCameraType = "";

    @Override // X.InterfaceC539370Kyq
    public void releaseListener() {
        this.mOnUploadFinishedListener = null;
    }

    @Override // X.InterfaceC539370Kyq
    public void cancelMultiUpload() throws JSONException {
        sendCancelEventToJsBridge("image", ProfileManager.VERSION);
        this.isCancelUpload = true;
    }

    private Task<String> compressUploadImageTask() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            try {
                if (!this.mSkipImgBase64 && BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(this.mUploadFileName)) != null) {
                    AsyncService.from(IExternalService.class).execute(new AObjectS187S0200000_12(this, taskCompletionSource, 2));
                } else {
                    taskCompletionSource.trySetResult(null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                taskCompletionSource.trySetResult(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mSkipImgBase64 = false;
            this.mUploadFileName = "";
            return taskCompletionSource.getTask();
        } catch (Throwable th) {
            this.mSkipImgBase64 = false;
            this.mUploadFileName = "";
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$postSensitiveData$8(File file) {
        C0I8P.LIZ(file, new C536810Kui(this));
        return null;
    }

    private void postSensitiveData(File file) {
        Task.callInBackground(new ACallableS109S0200000_12(file, this, 12));
    }

    private void prepareIHandler(int i) {
        this.mIHandlerList = new ArrayList();
        for (final int i2 = 0; i2 < i; i2++) {
            this.mIHandlerList.add(new WeakHandler.IHandler() { // from class: X.0Kuk
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) throws JSONException {
                    this.a.lambda$prepareIHandler$7(i2, message);
                }
            });
        }
    }

    public Context getContext(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return context;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startGalleryActivity(final android.app.Activity r5) {
        /*
            r4 = this;
            int r3 = android.os.Build.VERSION.SDK_INT
            r2 = 10003(0x2713, float:1.4017E-41)
            r1 = 33
            if (r3 < r1) goto L26
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r5, r0)
            if (r0 == 0) goto L14
            r4.startGalleryActivityReal(r5, r2)
            return
        L14:
            r0 = 34
            if (r3 < r0) goto L24
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r5, r0)
            if (r0 == 0) goto L32
            r4.startGalleryActivityReal(r5, r2)
            return
        L24:
            if (r3 >= r1) goto L32
        L26:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r5, r0)
            if (r0 == 0) goto L32
            r4.startGalleryActivityReal(r5, r2)
            return
        L32:
            X.0Kuj r0 = new X.0Kuj
            r0.<init>()
            r4.requestReadImagesPermission(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod.startGalleryActivity(android.app.Activity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startMultiUploadActivity(final android.app.Activity r4) {
        /*
            r3 = this;
            int r2 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r2 < r1) goto L24
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L12
            r3.startMultiUploadActivityReal(r4)
            return
        L12:
            r0 = 34
            if (r2 < r0) goto L22
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L30
            r3.startMultiUploadActivityReal(r4)
            return
        L22:
            if (r2 >= r1) goto L30
        L24:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L30
            r3.startMultiUploadActivityReal(r4)
            return
        L30:
            X.0Kul r0 = new X.0Kul
            r0.<init>()
            r3.requestReadImagesPermission(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod.startMultiUploadActivity(android.app.Activity):void");
    }

    public void startMultiUploadActivityReal(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseUploadActivity.class);
        intent.putExtra("shouldWithCamera", this.shouldWithCamera);
        intent.putExtra("maxSelectNum", this.maxSelectNum);
        intent.putExtra("enter_from", this.mFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.mFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "startMultiUploadActivityReal", "(Landroid/app/Activity;)V", "0");
        ImageChooseUploadActivity.f9766t = this;
    }

    private JSONArray buildMultiObject(SparseArray<AvatarUri> sparseArray) throws JSONException {
        String uri;
        String str;
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            JSONObject jSONObject = new JSONObject();
            String str2 = "";
            if (sparseArray.get(i) == null || !C619602Nb.LIZIZ(sparseArray.get(i).getUrlList())) {
                uri = "";
                str = "";
            } else {
                uri = sparseArray.get(i).getUri();
                str = sparseArray.get(i).getUrlList().get(0);
            }
            ArrayList<String> arrayList = this.imageFiles;
            if (arrayList != null && this.imageLocalFileUploadIndex < arrayList.size() && !this.imageFiles.isEmpty()) {
                str2 = this.imageFiles.get(this.imageLocalFileUploadIndex);
                this.imageLocalFileUploadIndex++;
            }
            try {
                jSONObject.put("url", str);
                jSONObject.put("uri", uri);
                jSONObject.put("local_path", str2);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "bumulob", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONArray;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) throws JSONException {
        JSONObject jSONObjectBuildObject;
        Context context = getContext(this.mContextRef.get());
        if (context != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                DmtToast.makeNegativeToast(context, ((ApiServerException) obj).getErrorMsg()).show();
                jSONObjectBuildObject = buildObject(0, "", "");
            } else if (obj instanceof AvatarUri) {
                AvatarUri avatarUri = (AvatarUri) obj;
                if (avatarUri.getUrlList() != null && !avatarUri.getUrlList().isEmpty()) {
                    jSONObjectBuildObject = buildObject(1, avatarUri.getUrlList().get(0), avatarUri.getUri());
                } else {
                    jSONObjectBuildObject = buildObject(0, "", "");
                }
            } else {
                jSONObjectBuildObject = buildObject(0, "", "");
            }
            try {
                jSONObject2.put(UGCMonitor.TYPE_VIDEO, this.videoInfo);
                jSONObject2.put("code", 1);
                jSONObject.put("code", 1);
                jSONObject.put("url", jSONObjectBuildObject.optString("url"));
                jSONObject.put("uri", jSONObjectBuildObject.optString("uri"));
                jSONObject.put("img_base64", jSONObjectBuildObject.optString("img_base64", ""));
                jSONObject.put("image", jSONObjectBuildObject);
                jSONObject.put(UGCMonitor.TYPE_VIDEO, jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "hms", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            sendEventToJsBridge("image", jSONObject);
        }
    }

    public static /* synthetic */ Unit lambda$startGalleryActivityReal$3(EventMapBuilder eventMapBuilder, Object obj) {
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "lambda$startGalleryActivityReal$3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public H5UploadFileMethod(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.mContextRef = weakReference;
        this.mJsBridge = iESJsBridge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$compressUploadImageTask$6(final TaskCompletionSource taskCompletionSource, IExternalService iExternalService) {
        IAVProcessService iAVProcessServiceProcessService = iExternalService.abilityService().processService();
        String str = this.mUploadFileName;
        Objects.requireNonNull(taskCompletionSource);
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0Kum
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(Object obj) {
                taskCompletionSource.trySetResult(obj);
            }
        });
        return null;
    }

    public static /* synthetic */ Unit lambda$startGalleryActivityReal$4(EventMapBuilder eventMapBuilder, Throwable th) {
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, th.getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "lambda$startGalleryActivityReal$4", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    private void requestReadImagesPermission(Activity activity, PermissionResultListener permissionResultListener) {
        List listSingletonList;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (i >= 33) {
            listSingletonList = Collections.singletonList("android.permission.READ_MEDIA_IMAGES");
        } else {
            listSingletonList = Collections.singletonList("android.permission.READ_EXTERNAL_STORAGE");
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.with("bpea-crossplatform_html_upload_request_storage"));
        ezPermissionRequestBuilderWith.permissions((String[]) listSingletonList.toArray(new String[0]));
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    private void sendCancelEventToJsBridge(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
            jSONObject.put("code", 1);
            jSONObject2.put("type", str);
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "H5_uploadFileCancel");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "sencan1etjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent("H5_uploadFileCancel", jSONObject2);
        }
    }

    public void sendEventToJsBridge(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            this.imgAndVideoJsonObject.put(str, jSONObject);
            jSONObject2.put("type", str);
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "uploadFile");
            jSONObject2.put("ec_args", this.imgAndVideoJsonObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.imgUploaded = true;
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null && this.videoUploaded) {
            iESJsBridge.sendJsEvent("H5_uploadFile", jSONObject2);
        }
    }

    public void sendVideoUploadEventToJsBridge(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            this.imgAndVideoJsonObject.put(str, jSONObject);
            jSONObject2.put("type", str);
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "uploadFile");
            jSONObject2.put("ec_args", this.imgAndVideoJsonObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "senviupetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.videoUploaded = true;
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null && this.imgUploaded) {
            iESJsBridge.sendJsEvent("H5_uploadFile", jSONObject2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareIHandler$7(int i, Message message) throws JSONException {
        WeakReference<Context> weakReference;
        SparseArray<AvatarUri> sparseArray = this.mAvatarUriList;
        if (sparseArray != null && this.mMultiUploadFailNum != null && this.mMultiUploadSuccessNum != null && this.mFileNameList != null && (weakReference = this.mContextRef) != null && !this.isCancelUpload) {
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                Context context = getContext(weakReference.get());
                if (context != null) {
                    DmtToast.makeNegativeToast(context, ((ApiServerException) message.obj).getErrorMsg()).show();
                }
                this.mAvatarUriList.put(i, new AvatarUri());
                this.mMultiUploadFailNum.incrementAndGet();
            } else if (obj instanceof AvatarUri) {
                AvatarUri avatarUri = (AvatarUri) obj;
                if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                    this.mAvatarUriList.put(i, avatarUri);
                    this.mMultiUploadSuccessNum.incrementAndGet();
                } else {
                    this.mAvatarUriList.put(i, new AvatarUri());
                    this.mMultiUploadFailNum.incrementAndGet();
                }
            } else {
                sparseArray.put(i, new AvatarUri());
                this.mMultiUploadFailNum.incrementAndGet();
            }
            if (this.bigFileCompress) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.mUploadCompressImageHelperList.get(i).LIZJ));
            }
            if (this.mMultiUploadFailNum.get() + this.mMultiUploadSuccessNum.get() == this.mFileNameList.size()) {
                if (this.mMultiUploadFailNum.get() == this.mFileNameList.size()) {
                    sendEventToJsBridge("image", buildObject(0, "", ""));
                } else {
                    sendEventToJsBridge("image", buildMultiObject(this.mAvatarUriList));
                }
                Function0<Unit> function0 = this.mOnUploadFinishedListener;
                if (function0 != null) {
                    function0.invoke();
                }
                C531060KlR.LIZLLL(this.mImageWidth);
                List<UploadCompressImageHelper> list = this.mUploadCompressImageHelperList;
                if (list != null) {
                    list.clear();
                }
            }
        }
    }

    private void sendEventToJsBridge(String str, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            this.imgAndVideoJsonObject.put(str, jSONArray);
            jSONObject.put("type", str);
            jSONObject.put("args", jSONArray);
            jSONObject.put("msg", "uploadFile");
            jSONObject.put("ec_args", this.imgAndVideoJsonObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.imgUploaded = true;
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null && this.videoUploaded) {
            iESJsBridge.sendJsEvent("H5_uploadFile", jSONObject);
        }
    }

    private void startGalleryActivityReal(Activity activity, int i) {
        long j;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
            AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
            this.creationId = UUID.randomUUID().toString();
            String string = "";
            long j2 = this.originalImageMaxSize;
            if (j2 != 0) {
                j = j2 / 1024;
                string = activity.getString(R.string.__res_0x7f116704, C5770026r.LIZ(j2));
            } else {
                j = -1;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = this.creationId;
            c681840Qi3.LIZLLL = "h5_upload";
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, 1);
            c681840Qi3.LJIIL(activity.getString(R.string.__res_0x7f112264, 1));
            c681840Qi3.LJIJI(j, string);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.creationId);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", 1);
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(activity);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS43S0201000_12(i, bundleLIZLLL, activity, 2));
            asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 7));
            asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            C531730KmW.LIZ(activity, null, 10003);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        Object baseContext;
        String string = JSONObjectProtectorUtils.getString(jsMsg.params, "type");
        boolean zOptBoolean = jsMsg.params.optBoolean("big_file_compress", false);
        this.bigFileCompress = zOptBoolean;
        if (zOptBoolean) {
            this.mUploadCompressImageHelperList = new ArrayList();
        }
        this.mImageSource = jsMsg.params.optString("source");
        this.mSkipImgBase64 = jsMsg.params.optBoolean("skip_img_base64", false);
        this.maxSelectNum = jsMsg.params.optInt("maxSelectNum", 1);
        this.isMultiSelect = jsMsg.params.optBoolean("isMultiSelect", false);
        this.shouldWithCamera = jsMsg.params.optBoolean("shouldWithCamera", false);
        this.shouldUseSensitiveServer = jsMsg.params.optBoolean("use_sensitive_server", false);
        this.mImageWidth = jsMsg.params.optInt("image_width", -1);
        this.mFrom = jsMsg.params.optString("from", "");
        this.originalImageMaxSize = jsMsg.params.optLong("maxFileSize", 0L);
        this.needCrop = jsMsg.params.optBoolean("isNeedCut", false);
        this.minImageWidth = jsMsg.params.optInt("minImageWidth");
        this.minImageHeight = jsMsg.params.optInt("minImageHeight");
        this.mNeedResize = jsMsg.params.optBoolean("need_resize", true);
        this.uploadImagePath = jsMsg.params.optString("upload_image_path");
        int iOptInt = jsMsg.params.optInt("cropRatioWidth", 0);
        int iOptInt2 = jsMsg.params.optInt("cropRatioHeight", 0);
        if (iOptInt * iOptInt2 != 0) {
            this.rectRatio = (iOptInt2 * 1.0f) / iOptInt;
        }
        int iOptInt3 = jsMsg.params.optInt("ability", 0);
        String strOptString = jsMsg.params.optString("camera_tips");
        this.isSupportedVideo = jsMsg.params.optBoolean("support_video");
        this.authToken = jsMsg.params.optString("auth_token");
        this.accessKey = jsMsg.params.optString("access_key");
        JSONObject jSONObjectOptJSONObject = jsMsg.params.optJSONObject("auth_info");
        this.authInfo = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            this.spaceName = jSONObjectOptJSONObject.optString("space_name");
            this.sessionToken = this.authInfo.optString("session_token");
            this.secretAccessKey = this.authInfo.optString("secret_access_key");
            this.accessKeyId = this.authInfo.optString("access_key_id");
        }
        C536950Kuw.LIZ(this.mJsBridge.getWebView().getUrl(), "uploadFile", this.authToken, this.accessKey);
        this.maxSelectVideoCount = jsMsg.params.optInt("maxSelectVideoCount");
        this.preferCameraType = jsMsg.params.optString("preferCameraType");
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            baseContext = getContext(weakReference.get());
        } else {
            baseContext = null;
        }
        if (baseContext instanceof IActivityResult) {
            ((IActivityResult) baseContext).setActivityResultListener(this);
        } else {
            if (!(baseContext instanceof C14RO)) {
                return;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (!(baseContext instanceof IActivityResult)) {
                return;
            } else {
                ((IActivityResult) baseContext).setActivityResultListener(this);
            }
        }
        this.isCancelUpload = false;
        if (TextUtils.equals("image", string)) {
            jSONObject.put("code", 1);
            if (this.isMultiSelect) {
                startMultiUploadActivity((Activity) baseContext);
                return;
            } else {
                startGalleryActivity((Activity) baseContext);
                return;
            }
        }
        if (!"camera".equals(string)) {
            return;
        }
        AsyncService.from(IExternalService.class).execute(new AObjectS14S1201000_12(this, baseContext, iOptInt3, strOptString, 0));
    }

    @Override // X.InterfaceC539370Kyq
    public void multiUploadImages(List<String> list, Function0<Unit> function0) {
        if (C619602Nb.LIZ(list)) {
            return;
        }
        this.mOnUploadFinishedListener = function0;
        this.mMultiUploadSuccessNum = new AtomicInteger(0);
        this.mMultiUploadFailNum = new AtomicInteger(0);
        this.mFileNameList = list;
        this.mAvatarUriList = new SparseArray<>();
        prepareIHandler(this.mFileNameList.size());
        for (int i = 0; i < list.size(); i++) {
            String strLIZIZ = list.get(i);
            if (StringUtils.isEmpty(strLIZIZ)) {
                this.mAvatarUriList.put(i, new AvatarUri());
                this.mMultiUploadFailNum.incrementAndGet();
            } else {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "mulupima", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(strLIZIZ)) == null) {
                    this.mAvatarUriList.put(i, new AvatarUri());
                    this.mMultiUploadFailNum.incrementAndGet();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C531060KlR.LIZJ(this.uploadImagePath));
                    sb.append("?uid=");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    String strRelease = StringBuilderCache.release(sb);
                    if (!TextUtils.isEmpty(this.mImageSource)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("&source=");
                        sb2.append(this.mImageSource);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    if (this.bigFileCompress) {
                        this.mUploadCompressImageHelperList.add(new UploadCompressImageHelper());
                        UploadCompressImageHelper uploadCompressImageHelper = this.mUploadCompressImageHelperList.get(r6.size() - 1);
                        long length = BdMediaFileSystem.getLength(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(strLIZIZ));
                        WeakHandler weakHandler = new WeakHandler(this.mIHandlerList.get(i));
                        QmiHandler.setName2(weakHandler, "H5UploadFileMethod_multiUploadImages");
                        uploadCompressImageHelper.LIZ(length, strLIZIZ, weakHandler, strRelease);
                    } else {
                        C531750KmY.LIZ.getClass();
                        String strLIZJ = C531750KmY.LIZJ(strLIZIZ);
                        try {
                            WeakHandler weakHandler2 = new WeakHandler(this.mIHandlerList.get(i));
                            QmiHandler.setName2(weakHandler2, "H5UploadFileMethod_multiUploadImages");
                            WeakHandler weakHandler3 = weakHandler2;
                            if (this.mNeedResize) {
                                strLIZIZ = C531060KlR.LIZIZ(new BdFile(strLIZJ), strLIZIZ, this.mImageWidth);
                            }
                            C531060KlR.LJ(4194304, weakHandler3, strRelease, strLIZIZ);
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u", "mulupima", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
            }
        }
    }

    public JSONObject buildObject(int i, String str, String str2) throws JSONException {
        String strLIZLLL;
        JSONObject jSONObject = new JSONObject();
        Task<String> taskCompressUploadImageTask = compressUploadImageTask();
        try {
            taskCompressUploadImageTask.waitForCompletion();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (taskCompressUploadImageTask.getResult() != null) {
            try {
                strLIZLLL = FileUtils.LIZLLL(taskCompressUploadImageTask.getResult());
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u", "buob", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            strLIZLLL = "";
        }
        try {
            jSONObject.put("code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("url", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("uri", str2);
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                jSONObject.put("img_base64", strLIZLLL);
                return jSONObject;
            }
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.h5u", "buob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Uri uri;
        boolean z;
        boolean z2;
        if (i == 10002) {
            if (i2 == -1 && intent != null) {
                this.imageFiles = intent.getStringArrayListExtra("key.shooting.image.result");
                this.videoFiles = intent.getStringArrayListExtra("key.shooting.video.result");
                ArrayList<String> arrayList = this.imageFiles;
                if (arrayList != null && !arrayList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                this.imgUploaded = z;
                ArrayList<String> arrayList2 = this.videoFiles;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.videoUploaded = z2;
                ArrayList<String> arrayList3 = this.videoFiles;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    try {
                        final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                        bDVideoUploader.setUploadDomain(DOMAIN);
                        bDVideoUploader.setTopAccessKey(this.accessKeyId);
                        bDVideoUploader.setTopSecretKey(this.secretAccessKey);
                        bDVideoUploader.setTopSessionToken(this.sessionToken);
                        bDVideoUploader.setSpaceName(this.spaceName);
                        bDVideoUploader.setPathName(C531750KmY.LIZJ(this.videoFiles.get(0)));
                        bDVideoUploader.setServerParameter(SERVER_PARAMS);
                        bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Kuq
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final String getStringFromExtern(int i3) {
                                return null;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onLog(int i3, int i4, String str) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onUploadVideoStage(int i3, long j) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final int videoUploadCheckNetState(int i3, int i4) {
                                return 0;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onNotify(int i3, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                                JSONObject jSONObject = new JSONObject();
                                if (i3 == 0) {
                                    this.LIZIZ.videoInfo = bDVideoInfo.toString();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject(bDVideoInfo.mVideoMediaInfo);
                                        jSONObject.put("Bitrate", jSONObject2.optString("bitrate"));
                                        jSONObject.put("Duration", jSONObject2.optString("duration"));
                                        jSONObject.put("FileType", UGCMonitor.TYPE_VIDEO);
                                        jSONObject.put("Format", jSONObject2.optString("format"));
                                        jSONObject.put("Height", jSONObject2.optString("height"));
                                        jSONObject.put("Width", jSONObject2.optString("width"));
                                        jSONObject.put("Md5", jSONObject2.optString("md5"));
                                        jSONObject.put("Size", jSONObject2.optString("size"));
                                        jSONObject.put("Uri", bDVideoInfo.mCoverUri);
                                        jSONObject.put("vid", bDVideoInfo.mVideoId);
                                        ArrayList<String> arrayList4 = this.LIZIZ.videoFiles;
                                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                                            jSONObject.put("local_path", this.LIZIZ.videoFiles.get(0));
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.H5UploadFileMethod$2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                } else if (i3 != 2) {
                                    return;
                                }
                                this.LIZIZ.sendVideoUploadEventToJsBridge(UGCMonitor.TYPE_VIDEO, jSONObject);
                                bDVideoUploader.close();
                            }
                        });
                        bDVideoUploader.start();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                multiUploadImages(this.imageFiles, null);
                return true;
            }
            cancelMultiUpload();
        } else {
            if (i == 10003) {
                if (i2 != 0 && intent != null) {
                    Context context = getContext(this.mContextRef.get());
                    if (context == null) {
                        return true;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
                    eventMapBuilderNewBuilder.appendParam("type", "tools");
                    eventMapBuilderNewBuilder.appendParam("creation_id", this.creationId);
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
                    if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                        MediaModel mediaModel = (MediaModel) parcelableArrayListExtra.get(0);
                        if (mediaModel != null) {
                            if (!TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                                uri = Uri.parse(mediaModel.getFileLocalUriPath());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "onActivityResult", "(IILandroid/content/Intent;)Z", "0");
                                if (uri == null && !StringUtils.isEmpty(uri.toString())) {
                                    try {
                                        if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), uri) == null) {
                                            UIUtils.displayToastWithIcon(context, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                                            return true;
                                        }
                                    } catch (FileNotFoundException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u", "oacres", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                    if (this.needCrop) {
                                        if (context instanceof Activity) {
                                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//profile/crop");
                                            smartRouteBuildRoute.withParam("original_url", BdFileUtils.convertUriToPath(context, uri));
                                            smartRouteBuildRoute.withParam("is_oval", false);
                                            smartRouteBuildRoute.withParam("rect_ratio", this.rectRatio);
                                            smartRouteBuildRoute.withParam("rect_margin", (int) UIUtils.dip2Px(context, 16.0f));
                                            smartRouteBuildRoute.withParam("extra_min_width", this.minImageWidth);
                                            smartRouteBuildRoute.withParam("extra_min_height", this.minImageHeight);
                                            smartRouteBuildRoute.open(10004);
                                        }
                                        return true;
                                    }
                                    String string = uri.toString();
                                    this.mUploadFileName = string;
                                    if (this.shouldUseSensitiveServer) {
                                        try {
                                            postSensitiveData(new BdFile(C531750KmY.LIZJ(string)));
                                            return true;
                                        } catch (IOException e3) {
                                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.h5u", "oacres", "java/io/IOException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                            return true;
                                        }
                                    }
                                    new StringBuilder();
                                    String strC = O.C(C531060KlR.LIZJ(this.uploadImagePath), "?uid=", AccountProxyService.userService().getCurSecUserId());
                                    if (!TextUtils.isEmpty(this.mImageSource)) {
                                        new StringBuilder();
                                        strC = O.C(strC, "&source=", this.mImageSource);
                                    }
                                    WeakHandler weakHandler = new WeakHandler(this);
                                    QmiHandler.setName2(weakHandler, "H5UploadFileMethod_onActivityResult");
                                    C531060KlR.LJ(4194304, weakHandler, strC, this.mUploadFileName);
                                    return true;
                                }
                                UIUtils.displayToastWithIcon(context, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                                return true;
                            }
                            if (TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                                eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "local uri path is empty");
                            }
                        } else {
                            eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModel is null");
                        }
                    } else {
                        eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModels are empty");
                    }
                    uri = null;
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod", "onActivityResult", "(IILandroid/content/Intent;)Z", "0");
                    if (uri == null) {
                    }
                    UIUtils.displayToastWithIcon(context, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                    return true;
                }
                sendCancelEventToJsBridge("image", ProfileManager.VERSION);
                return true;
            }
            if (i == 10004) {
                if (i2 != 0 && intent != null) {
                    Context context2 = getContext(this.mContextRef.get());
                    if (context2 == null) {
                        return true;
                    }
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(context2, intent.getData());
                    if (StringUtils.isEmpty(strConvertUriToPath)) {
                        UIUtils.displayToastWithIcon(context2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    File file = new File(strConvertUriToPath);
                    if (!file.exists()) {
                        UIUtils.displayToastWithIcon(context2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    this.mUploadFileName = strConvertUriToPath;
                    if (this.shouldUseSensitiveServer) {
                        postSensitiveData(file);
                        return true;
                    }
                    new StringBuilder();
                    String strC2 = O.C(C531060KlR.LIZJ(this.uploadImagePath), "?uid=", AccountProxyService.userService().getCurUserId());
                    if (!TextUtils.isEmpty(this.mImageSource)) {
                        new StringBuilder();
                        strC2 = O.C(strC2, "&source=", this.mImageSource);
                    }
                    WeakHandler weakHandler2 = new WeakHandler(this);
                    QmiHandler.setName2(weakHandler2, "H5UploadFileMethod_onActivityResult");
                    C531060KlR.LJ(4194304, weakHandler2, strC2, strConvertUriToPath);
                    return true;
                }
                sendCancelEventToJsBridge("image", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$call$0(final Context context, final int i, final String str, IExternalService iExternalService) {
        iExternalService.asyncService("take_photo_or_pick_images", new IExternalService.ServiceLoadCallback() { // from class: X.0Kuh
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                this.LIZLLL.imgAndVideoJsonObject = new JSONObject();
                this.LIZLLL.imageFiles = new ArrayList<>();
                this.LIZLLL.videoFiles = new ArrayList<>();
                H5UploadFileMethod h5UploadFileMethod = this.LIZLLL;
                int i2 = 0;
                h5UploadFileMethod.imageLocalFileUploadIndex = 0;
                boolean z = h5UploadFileMethod.isSupportedVideo;
                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                Activity activity = (Activity) context;
                H5UploadFileMethod h5UploadFileMethod2 = this.LIZLLL;
                int i3 = h5UploadFileMethod2.maxSelectNum;
                int i4 = h5UploadFileMethod2.maxSelectVideoCount;
                if (i != 0) {
                    i2 = 3;
                }
                iRecordServiceRecordService.startRecordAndChooseMediaFromGallery(activity, BuildConfig.VERSION_CODE, i3, i4, z ? 1 : 0, i2, str, UGCMonitor.TYPE_VIDEO.equals(h5UploadFileMethod2.preferCameraType));
            }
        });
        return null;
    }

    public static /* synthetic */ Object lambda$startGalleryActivityReal$2(Activity activity, Bundle bundle, int i, IExternalService iExternalService) {
        iExternalService.albumService().startChooseMediaActivityForResult(activity, bundle, i);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGalleryActivity$1(Activity activity, boolean z, List list, List list2) throws JSONException {
        if (EzPermission.isGranted(activity, "android.permission.READ_EXTERNAL_STORAGE") || EzPermission.isGranted(activity, "android.permission.READ_MEDIA_IMAGES") || (Build.VERSION.SDK_INT >= 34 && EzPermission.isGranted(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
            startGalleryActivityReal(activity, 10003);
        } else {
            DmtToast.makeNeutralToast(activity, activity.getString(R.string.__res_0x7f1166c4)).show();
            cancelMultiUpload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMultiUploadActivity$5(Activity activity, boolean z, List list, List list2) throws JSONException {
        if (EzPermission.isGranted(activity, "android.permission.READ_EXTERNAL_STORAGE") || EzPermission.isGranted(activity, "android.permission.READ_MEDIA_IMAGES") || (Build.VERSION.SDK_INT >= 34 && EzPermission.isGranted(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
            startMultiUploadActivityReal(activity);
        } else {
            DmtToast.makeNeutralToast(activity, activity.getString(R.string.__res_0x7f1166c4)).show();
            sendCancelEventToJsBridge("image", "0");
        }
    }
}
