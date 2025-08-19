package com.ss.android.ugc.aweme.fe.method.feature;

import X.AsyncTaskC523300KXl;
import X.C523400KXv;
import X.C530580Kkf;
import X.C531060KlR;
import X.InterfaceC523420KXx;
import X.InterfaceC530590Kkg;
import Y.AObjectS58S1100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.fe.method.feature.TakePhotoFeature;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class TakePhotoFeature implements WeakHandler.IHandler, InterfaceC530590Kkg {
    public WeakReference<Activity> mActivityRef;
    public InterfaceC523420KXx mOnFileSelected;
    public Executor mTakePhotoSingleThreadPool;
    public AsyncTaskC523300KXl mTakePhotoTask;
    public Executor mUploadPhotoSingleThreadPool;
    public C530580Kkf mUploadingDialog;
    public String uploadImagePath;
    public String mImageSource = "";
    public String mImageFilePath = "";
    public Long maxFileSize = -1L;
    public final String MAX_FILE_SIZE = "maxFileSize";
    public final String FILE_SIZE = "fileSize";

    /* renamed from: com_ss_android_ugc_aweme_fe_method_feature_TakePhotoFeature_-234642549_android_media_MediaScannerConnection_scanFile, reason: not valid java name */
    public static void m837xe39c40d8(Context context, String[] strArr, String[] strArr2, MediaScannerConnection.OnScanCompletedListener onScanCompletedListener) {
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        Object[] objArr = {context, strArr, strArr2, onScanCompletedListener};
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class, objArr)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V");
        extraInfo.setHashTokenValue(-234642549);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", MediaScannerConnection.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
    }

    @Override // X.InterfaceC530590Kkg
    public void cancelUpload() {
    }

    public void setFilePath(String str) {
        this.mImageFilePath = str;
    }

    public static boolean hasCameraFeature(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    private void tryToTakePhoto(Activity activity) {
        if (ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") == 0) {
            executeTakePhotoTask(activity);
        } else {
            requestPermissionAndTakePhoto(activity);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0KXl, android.os.AsyncTask] */
    private void executeTakePhotoTask(final Activity activity) {
        AsyncTaskC523300KXl asyncTaskC523300KXl = this.mTakePhotoTask;
        if (asyncTaskC523300KXl != null) {
            asyncTaskC523300KXl.cancel(false);
        }
        ?? r2 = new PthreadAsyncTask<Void, Void, File>(activity, this) { // from class: X.0KXl
            public final WeakReference<Activity> h;
            public final WeakReference<TakePhotoFeature> i;

            @Override // android.os.AsyncTask
            public final void onCancelled() {
                TakePhotoFeature takePhotoFeature = this.i.get();
                if (takePhotoFeature == null) {
                    return;
                }
                takePhotoFeature.mOnFileSelected.onFailed(0, "uploadCancel");
            }

            @Override // android.os.AsyncTask
            public final Object doInBackground(Object[] objArr) {
                Activity activity2 = this.h.get();
                if (activity2 != null) {
                    try {
                        return LIZ(activity2);
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.fea.tak5", "doinba", "java/io/IOException", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }

            public final File LIZ(Context context) {
                String str = new SimpleDateFormat("yyyy-MMdd_HHmmss").format(new Date());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dou_fsm_");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context));
                sb2.append("/xbridge");
                File file = new File(StringBuilderCache.release(sb2));
                if (!file.exists()) {
                    file.mkdirs();
                }
                return File.createTempFile(strRelease, ".jpg", file);
            }

            @Override // android.os.AsyncTask
            public final void onPostExecute(Object obj) {
                File file = (File) obj;
                TakePhotoFeature takePhotoFeature = this.i.get();
                Activity activity2 = this.h.get();
                if (takePhotoFeature != null && activity2 != null) {
                    if (file == null) {
                        takePhotoFeature.mOnFileSelected.onFailed(0, "uploadFailed");
                        return;
                    }
                    takePhotoFeature.setFilePath(file.getAbsolutePath());
                    Uri uriLIZ = C0I88.LIZ(activity2, file);
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    intent.putExtra("output", uriLIZ);
                    intent.addFlags(3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, 1);
                }
            }

            {
                this.h = new WeakReference<>(activity);
                this.i = new WeakReference<>(this);
            }
        };
        this.mTakePhotoTask = r2;
        AsyncTaskHook.executeOnExecutor(r2, this.mTakePhotoSingleThreadPool, new Void[0]);
    }

    private void requestPermissionAndTakePhoto(final Activity activity) {
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.with("bpea-crossplatform_upload_image_request_camera"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KXy
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List list, List list2) {
                this.lambda$requestPermissionAndTakePhoto$0(activity, z, list, list2);
            }
        });
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Activity activity = this.mActivityRef.get();
        if (activity == null) {
            this.mOnFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        Object obj = message.obj;
        if (obj instanceof ApiServerException) {
            DmtToast.makeNegativeToast(activity, ((ApiServerException) obj).getErrorMsg()).show();
            this.mOnFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        if (obj instanceof AvatarUri) {
            AvatarUri avatarUri = (AvatarUri) obj;
            if (avatarUri != null && avatarUri.getUrlList() != null && !avatarUri.getUrlList().isEmpty()) {
                String str = avatarUri.getUrlList().get(0);
                Executor executor = this.mUploadPhotoSingleThreadPool;
                final C523400KXv c523400KXv = new C523400KXv(str, avatarUri.getUri(), this.mImageFilePath);
                final InterfaceC523420KXx interfaceC523420KXx = this.mOnFileSelected;
                executor.execute(new Runnable(c523400KXv, interfaceC523420KXx) { // from class: X.0KXu
                    public CallbackRunnable _d_p;
                    public final WeakReference<C523400KXv> a;
                    public final WeakReference<InterfaceC523420KXx> b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C523400KXv c523400KXv2 = this.a.get();
                        InterfaceC523420KXx interfaceC523420KXx2 = this.b.get();
                        if (c523400KXv2 != null && interfaceC523420KXx2 != null) {
                            try {
                                interfaceC523420KXx2.onSuccess(LIZ(c523400KXv2));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.fea.tak1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                interfaceC523420KXx2.onFailed(0, "uploadFailed");
                            }
                        }
                    }

                    public static JSONArray LIZ(C523400KXv c523400KXv2) throws JSONException {
                        String str2 = c523400KXv2.LIZJ;
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        try {
                            AsyncService.from(IExternalService.class).execute(new AObjectS58S1100000_12(str2, taskCompletionSource, 1));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.fea.tak1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        Task task = taskCompletionSource.getTask();
                        try {
                            task.waitForCompletion();
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.fea.tak1", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        String strLIZLLL = (String) task.getResult();
                        if (strLIZLLL != null) {
                            try {
                                strLIZLLL = FileUtils.LIZLLL(strLIZLLL);
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.fea.tak1", "buob", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        if (!TextUtils.isEmpty(c523400KXv2.LIZ)) {
                            jSONObject.put("url", c523400KXv2.LIZ);
                        }
                        if (!TextUtils.isEmpty(c523400KXv2.LIZIZ)) {
                            jSONObject.put("uri", c523400KXv2.LIZIZ);
                        }
                        jSONObject.put("base64", strLIZLLL);
                        jSONArray.put(jSONObject);
                        return jSONArray;
                    }

                    {
                        this.a = new WeakReference<>(c523400KXv);
                        this.b = new WeakReference<>(interfaceC523420KXx);
                    }
                });
                return;
            }
            this.mOnFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        this.mOnFileSelected.onFailed(0, "uploadFailed");
    }

    private void tryToAddPicToGallery(Context context, File file) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        context.sendBroadcast(intent);
        m837xe39c40d8(context, new String[]{file.toString()}, null, null);
    }

    @Override // X.InterfaceC530590Kkg
    public void handleJsInvoke(JSONObject jSONObject, boolean z) {
        Activity activity = this.mActivityRef.get();
        this.maxFileSize = Long.valueOf(jSONObject.optLong("maxFileSize", -1L));
        if (activity == null) {
            this.mOnFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        if (!hasCameraFeature(activity)) {
            this.mOnFileSelected.onFailed(0, "uploadFailed");
        } else {
            if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(activity.getPackageManager()) == null) {
                this.mOnFileSelected.onFailed(0, "uploadFailed");
                return;
            }
            this.mImageSource = jSONObject.optString("source");
            this.uploadImagePath = jSONObject.optString("upload_image_path");
            tryToTakePhoto(activity);
        }
    }

    public TakePhotoFeature(WeakReference<Activity> weakReference, C530580Kkf c530580Kkf, InterfaceC523420KXx interfaceC523420KXx) {
        ThreadPoolType threadPoolType = ThreadPoolType.SERIAL;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(threadPoolType);
        builderNewBuilder.LIZIZ = "takephoto";
        this.mTakePhotoSingleThreadPool = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        ThreadPoolOptions.Builder builderNewBuilder2 = ThreadPoolOptions.newBuilder(threadPoolType);
        builderNewBuilder2.LIZIZ = "uploadphoto";
        this.mUploadPhotoSingleThreadPool = ThreadPoolHelper.createExecutor(builderNewBuilder2.build());
        this.mUploadingDialog = c530580Kkf;
        this.mOnFileSelected = interfaceC523420KXx;
        this.mActivityRef = weakReference;
    }

    @Override // X.InterfaceC530590Kkg
    public boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        if (i2 == 0) {
            this.mOnFileSelected.onFailed(0, "uploadCancel");
            return true;
        }
        long length = BdMediaFileSystem.getLength(AppContextManager.INSTANCE.getApplicationContext(), Uri.fromFile(new File(this.mImageFilePath))) / 1024;
        if (this.maxFileSize.longValue() != -1 && length > this.maxFileSize.longValue()) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("maxFileSize", this.maxFileSize);
                jSONObject.put("fileSize", length);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.fea.tak4", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mOnFileSelected.LIZIZ(jSONArray);
            return true;
        }
        if (i2 == -1) {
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
            this.mUploadingDialog.LIZ();
            tryToAddPicToGallery(this.mActivityRef.get(), new File(this.mImageFilePath));
            this.mUploadingDialog.LIZIZ(this.mActivityRef.get());
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "TakePhotoFeature_onActivityResult");
            C531060KlR.LJ(8388608, weakHandler, strRelease, this.mImageFilePath);
            return true;
        }
        this.mOnFileSelected.onFailed(0, "uploadFailed");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestPermissionAndTakePhoto$0(Activity activity, boolean z, List list, List list2) {
        if (z) {
            executeTakePhotoTask(activity);
        } else {
            DmtToast.makeNegativeToast(activity, R.string.__res_0x7f1166c2, 0).show();
            this.mOnFileSelected.onFailed(-6, "uploadFailed");
        }
    }
}
