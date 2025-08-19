package com.ss.android.ugc.aweme.fe.method.upload;

import X.C0KY1;
import X.C0KY2;
import X.C1440650nU4;
import X.C530580Kkf;
import X.C531060KlR;
import X.C531730KmW;
import X.C531750KmY;
import X.InterfaceC523420KXx;
import X.InterfaceC530590Kkg;
import X.InterfaceC539370Kyq;
import Y.ACallableS50S0300000_12;
import Y.AContinuationS300S0200000_12;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class PickPhotoUploadFeature implements WeakHandler.IHandler, InterfaceC539370Kyq, InterfaceC530590Kkg {
    public static final C0KY2 Companion = new Object() { // from class: X.0KY2
    };
    public final WeakReference<Activity> contextRef;
    public boolean isCancelUpload;
    public boolean isMultiSelect;
    public HashMap<Integer, AvatarUri> mAvatarUriList;
    public List<String> mFileNameList;
    public String mFrom;
    public List<WeakHandler.IHandler> mIHandlerList;
    public String mImageFilePath;
    public String mImageSource;
    public int mImageWidth;
    public AtomicInteger mMultiUploadFailNum;
    public AtomicInteger mMultiUploadSuccessNum;
    public boolean mNeedResize;
    public Function0<Unit> mOnUploadFinishedListener;
    public long maxFileSize;
    public int maxSelectNum;
    public final InterfaceC523420KXx onFileSelected;
    public final C530580Kkf upLoadDialog;
    public String uploadImagePath;

    @Override // X.InterfaceC530590Kkg
    public void cancelUpload() {
    }

    @Override // X.InterfaceC539370Kyq
    public void releaseListener() {
        this.mOnUploadFinishedListener = null;
    }

    @Override // X.InterfaceC539370Kyq
    public void cancelMultiUpload() {
        this.onFileSelected.onFailed(0, "uploadCancel");
        this.isCancelUpload = true;
    }

    private final List<String> getPermission() {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return CollectionsKt__CollectionsKt.arrayListOf("android.permission.READ_MEDIA_IMAGES");
        }
        return CollectionsKt__CollectionsKt.arrayListOf("android.permission.READ_EXTERNAL_STORAGE");
    }

    private final boolean isAdaptTIRAMISUGranted(Activity activity) {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return EzPermission.isAllGranted(activity, "android.permission.READ_MEDIA_IMAGES");
        }
        return EzPermission.isGranted(activity, "android.permission.READ_EXTERNAL_STORAGE");
    }

    private final void prepareIHandler(int i) {
        this.mIHandlerList = new ArrayList();
        for (final int i2 = 0; i2 < i; i2++) {
            WeakHandler.IHandler iHandler = new WeakHandler.IHandler() { // from class: X.0KXz
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) {
                    boolean z;
                    PickPhotoUploadFeature pickPhotoUploadFeature = this.a;
                    if (pickPhotoUploadFeature.isCancelUpload) {
                        return;
                    }
                    Object obj = message.obj;
                    if (obj instanceof ApiServerException) {
                        Activity activity = pickPhotoUploadFeature.contextRef.get();
                        if (activity != null) {
                            Object obj2 = message.obj;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                            DmtToast.makeNegativeToast(activity, ((ApiServerException) obj2).getErrorMsg()).show();
                        }
                        AtomicInteger atomicInteger = this.a.mMultiUploadFailNum;
                        if (atomicInteger == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                            atomicInteger = null;
                        }
                        atomicInteger.incrementAndGet();
                    } else if (obj instanceof AvatarUri) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
                        AvatarUri avatarUri = (AvatarUri) obj;
                        if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                            HashMap<Integer, AvatarUri> map = this.a.mAvatarUriList;
                            if (map == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAvatarUriList");
                                map = null;
                            }
                            map.put(Integer.valueOf(i2), avatarUri);
                            AtomicInteger atomicInteger2 = this.a.mMultiUploadSuccessNum;
                            if (atomicInteger2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadSuccessNum");
                                atomicInteger2 = null;
                            }
                            atomicInteger2.incrementAndGet();
                        } else {
                            AtomicInteger atomicInteger3 = this.a.mMultiUploadFailNum;
                            if (atomicInteger3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                                atomicInteger3 = null;
                            }
                            atomicInteger3.incrementAndGet();
                        }
                    } else {
                        AtomicInteger atomicInteger4 = pickPhotoUploadFeature.mMultiUploadFailNum;
                        if (atomicInteger4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                            atomicInteger4 = null;
                        }
                        atomicInteger4.incrementAndGet();
                    }
                    AtomicInteger atomicInteger5 = this.a.mMultiUploadFailNum;
                    if (atomicInteger5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                        atomicInteger5 = null;
                    }
                    int i3 = atomicInteger5.get();
                    AtomicInteger atomicInteger6 = this.a.mMultiUploadSuccessNum;
                    if (atomicInteger6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadSuccessNum");
                        atomicInteger6 = null;
                    }
                    int i4 = i3 + atomicInteger6.get();
                    List<String> list = this.a.mFileNameList;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
                        list = null;
                    }
                    if (i4 == list.size()) {
                        List<String> list2 = this.a.mFileNameList;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
                            list2 = null;
                        }
                        int size = list2.size();
                        AtomicInteger atomicInteger7 = this.a.mMultiUploadSuccessNum;
                        if (atomicInteger7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadSuccessNum");
                            atomicInteger7 = null;
                        }
                        int i5 = atomicInteger7.get();
                        if (i5 == 0) {
                            this.a.onFileSelected.onFailed(0, "uploadFailedAll");
                            Function0<Unit> function0 = this.a.mOnUploadFinishedListener;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            C531060KlR.LIZLLL(this.a.mImageWidth);
                            return;
                        }
                        if (i5 >= 0 && i5 < size) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            this.a.onFileSelected.onFailed(0, "uploadFailed");
                            Function0<Unit> function02 = this.a.mOnUploadFinishedListener;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            C531060KlR.LIZLLL(this.a.mImageWidth);
                            return;
                        }
                        if (i5 != size) {
                            return;
                        }
                        ArrayList<C0KY1> arrayList = new ArrayList<>();
                        List<String> list3 = this.a.mFileNameList;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
                            list3 = null;
                        }
                        int size2 = list3.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            HashMap<Integer, AvatarUri> map2 = this.a.mAvatarUriList;
                            if (map2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAvatarUriList");
                                map2 = null;
                            }
                            AvatarUri avatarUri2 = map2.get(Integer.valueOf(i6));
                            if (avatarUri2 != null && avatarUri2.getUrlList() != null) {
                                Intrinsics.checkNotNull(avatarUri2.getUrlList());
                                if (!r0.isEmpty()) {
                                    List<String> urlList = avatarUri2.getUrlList();
                                    Intrinsics.checkNotNull(urlList);
                                    String str = urlList.get(0);
                                    Intrinsics.checkNotNull(str);
                                    String uri = avatarUri2.getUri();
                                    if (uri == null) {
                                        uri = "";
                                    }
                                    List<String> list4 = this.a.mFileNameList;
                                    if (list4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
                                        list4 = null;
                                    }
                                    arrayList.add(new C0KY1(str, uri, list4.get(i6)));
                                }
                            }
                        }
                        int size3 = arrayList.size();
                        HashMap<Integer, AvatarUri> map3 = this.a.mAvatarUriList;
                        if (map3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAvatarUriList");
                            map3 = null;
                        }
                        if (size3 == map3.size()) {
                            this.a.uploadData(null, arrayList);
                            return;
                        }
                        this.a.onFileSelected.onFailed(0, "uploadFailed");
                        Function0<Unit> function03 = this.a.mOnUploadFinishedListener;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        C531060KlR.LIZLLL(this.a.mImageWidth);
                    }
                }
            };
            List<WeakHandler.IHandler> list = this.mIHandlerList;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIHandlerList");
                list = null;
            }
            list.add(iHandler);
        }
    }

    private final void startGalleryActivity(Activity activity) {
        if (!C531730KmW.LIZ(activity, null, 10003)) {
            this.onFileSelected.onFailed(0, "uploadFailed");
        }
    }

    private final Task<String> compressUploadImageTask(String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(str, (String) taskCompletionSource, (TaskCompletionSource<String>) 20));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.pic3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            taskCompletionSource.trySetResult(null);
        }
        Task<String> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void startMultiUploadActivity(final android.app.Activity r4) {
        /*
            r3 = this;
            int r2 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r2 < r1) goto L24
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L12
            r3.openImageChooseUpload(r4)
            return
        L12:
            r0 = 34
            if (r2 < r0) goto L22
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L30
            r3.openImageChooseUpload(r4)
            return
        L22:
            if (r2 >= r1) goto L30
        L24:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r0 = com.bytedance.ies.ezpermission.EzPermission.isGranted(r4, r0)
            if (r0 == 0) goto L30
            r3.openImageChooseUpload(r4)
            return
        L30:
            X.0KY0 r0 = new X.0KY0
            r0.<init>()
            r3.requestReadImagesPermission(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature.startMultiUploadActivity(android.app.Activity):void");
    }

    public final void openImageChooseUpload(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseUploadActivity.class);
        intent.putExtra("maxSelectNum", this.maxSelectNum);
        intent.putExtra("enter_from", this.mFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.mFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature", "com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature", "openImageChooseUpload", "(Landroid/app/Activity;)V", "0");
        ImageChooseUploadActivity.f9766t = this;
    }

    public final JSONArray buildObject(List<C0KY1> list) throws JSONException {
        String strLIZLLL;
        try {
            JSONArray jSONArray = new JSONArray();
            for (C0KY1 c0ky1 : list) {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(c0ky1.LIZ)) {
                    jSONObject.put("url", c0ky1.LIZ);
                }
                if (!TextUtils.isEmpty(c0ky1.LIZIZ)) {
                    jSONObject.put("uri", c0ky1.LIZIZ);
                }
                if (!TextUtils.isEmpty(c0ky1.LIZJ)) {
                    jSONObject.put("tempFilePath", c0ky1.LIZJ);
                }
                Task<String> taskCompressUploadImageTask = compressUploadImageTask(c0ky1.LIZJ);
                try {
                    taskCompressUploadImageTask.waitForCompletion();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.pic3", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                try {
                    String result = taskCompressUploadImageTask.getResult();
                    if (result == null) {
                        result = "";
                    }
                    strLIZLLL = FileUtils.LIZLLL(result);
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.up.pic3", "buob", "java/io/IOException", ProfileManager.VERSION);
                    strLIZLLL = "";
                }
                jSONObject.put("base64", strLIZLLL);
                jSONArray.put(jSONObject);
            }
            return jSONArray;
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.up.pic3", "buob", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        this.upLoadDialog.LIZ();
        Activity activity = this.contextRef.get();
        if (activity != null && message != null) {
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                DmtToast.makeNegativeToast(activity, ((ApiServerException) obj).getErrorMsg()).show();
                this.onFileSelected.onFailed(0, "uploadFailed");
                return;
            }
            if (obj instanceof AvatarUri) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
                AvatarUri avatarUri = (AvatarUri) obj;
                if (avatarUri.getUrlList() != null) {
                    Intrinsics.checkNotNull(avatarUri.getUrlList());
                    if (!r0.isEmpty()) {
                        List<String> urlList = avatarUri.getUrlList();
                        Intrinsics.checkNotNull(urlList);
                        String str = urlList.get(0);
                        Intrinsics.checkNotNull(str);
                        String uri = avatarUri.getUri();
                        if (uri == null) {
                            uri = "";
                        }
                        uploadData(new C0KY1(str, uri, this.mImageFilePath), new ArrayList<>());
                        return;
                    }
                }
                this.onFileSelected.onFailed(0, "uploadFailed");
                return;
            }
            this.onFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        this.onFileSelected.onFailed(0, "uploadFailed");
    }

    private final void requestPermission(Activity activity, PermissionResultListener permissionResultListener) {
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-crossplatform_upload_image_request_storage"));
        ezPermissionRequestBuilderWith.permissions(getPermission());
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    public final void uploadData(C0KY1 c0ky1, ArrayList<C0KY1> arrayList) {
        Task.callInBackground(new ACallableS50S0300000_12(this, c0ky1, arrayList, 3)).continueWith(new AContinuationS300S0200000_12(this, c0ky1, 1), Task.UI_THREAD_EXECUTOR);
    }

    private final void requestReadImagesPermission(Activity activity, PermissionResultListener permissionResultListener) {
        List<String> listListOf;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        } else if (i >= 33) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_MEDIA_IMAGES");
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-crossplatform_html_upload_request_storage"));
        ezPermissionRequestBuilderWith.permissions(listListOf);
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    @Override // X.InterfaceC530590Kkg
    public void handleJsInvoke(JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.maxSelectNum = params.optInt("maxSelectNum", 1);
        String strOptString = params.optString("source", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.mImageSource = strOptString;
        this.isMultiSelect = params.optBoolean("isMultiSelect", false);
        String strOptString2 = params.optString("from", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.mFrom = strOptString2;
        this.mImageWidth = params.optInt("image_width", 216);
        this.mNeedResize = params.optBoolean("need_resize", true);
        this.uploadImagePath = params.optString("upload_image_path");
        this.maxFileSize = params.optLong("maxFileSize", -1L);
        if (this.contextRef.get() == null) {
            this.onFileSelected.onFailed(0, "uploadFailed");
            return;
        }
        if (this.isMultiSelect) {
            Activity activity = this.contextRef.get();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            startMultiUploadActivity(activity);
        } else {
            Activity activity2 = this.contextRef.get();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
            startGalleryActivity(activity2);
        }
    }

    @Override // X.InterfaceC539370Kyq
    public void multiUploadImages(List<String> list, Function0<Unit> function0) {
        Object objCreateFailure;
        if (list == null) {
            return;
        }
        this.mOnUploadFinishedListener = function0;
        this.mMultiUploadSuccessNum = new AtomicInteger(0);
        this.mMultiUploadFailNum = new AtomicInteger(0);
        this.mFileNameList = list;
        this.mAvatarUriList = new HashMap<>();
        List<String> list2 = this.mFileNameList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
            list2 = null;
        }
        prepareIHandler(list2.size());
        List<String> list3 = this.mFileNameList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
            list3 = null;
        }
        int size = list3.size();
        for (int i = 0; i < size; i++) {
            List<String> list4 = this.mFileNameList;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFileNameList");
                list4 = null;
            }
            String strLIZIZ = list4.get(i);
            if (StringUtils.isEmpty(strLIZIZ)) {
                AtomicInteger atomicInteger = this.mMultiUploadFailNum;
                if (atomicInteger == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                    atomicInteger = null;
                }
                atomicInteger.incrementAndGet();
            } else {
                try {
                    objCreateFailure = BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(strLIZIZ));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.met.up.pic3", "mulupima", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    C1440650nU4 c1440650nU4 = new C1440650nU4(C531060KlR.LIZJ(this.uploadImagePath));
                    c1440650nU4.LIZLLL("uid", AccountProxyService.get().userService().getCurUserId());
                    c1440650nU4.LIZLLL("source", this.mImageSource);
                    String strLJ = c1440650nU4.LJ();
                    C531750KmY.LIZ.getClass();
                    String strLIZJ = C531750KmY.LIZJ(strLIZIZ);
                    List<WeakHandler.IHandler> list5 = this.mIHandlerList;
                    if (list5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIHandlerList");
                        list5 = null;
                    }
                    WeakHandler weakHandler = new WeakHandler(list5.get(i));
                    QmiHandler.setName2(weakHandler, "PickPhotoUploadFeature_multiUploadImages");
                    WeakHandler weakHandler2 = weakHandler;
                    Intrinsics.checkNotNull(strLJ);
                    if (this.mNeedResize) {
                        strLIZIZ = C531060KlR.LIZIZ(new File(strLIZJ), strLIZJ, this.mImageWidth);
                    }
                    C531060KlR.LJ(8388608, weakHandler2, strLJ, strLIZIZ);
                } else {
                    AtomicInteger atomicInteger2 = this.mMultiUploadFailNum;
                    if (atomicInteger2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMultiUploadFailNum");
                        atomicInteger2 = null;
                    }
                    atomicInteger2.incrementAndGet();
                }
            }
        }
    }

    public PickPhotoUploadFeature(WeakReference<Activity> contextRef, C530580Kkf upLoadDialog, InterfaceC523420KXx onFileSelected) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(upLoadDialog, "upLoadDialog");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.contextRef = contextRef;
        this.upLoadDialog = upLoadDialog;
        this.onFileSelected = onFileSelected;
        this.maxSelectNum = 1;
        this.mImageSource = "";
        this.mFrom = "";
        this.mNeedResize = true;
        this.maxFileSize = -1L;
        this.mImageFilePath = "";
    }

    @Override // X.InterfaceC530590Kkg
    public boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        long jLongValue;
        if (i2 != 0 && intent != null) {
            Activity activity = this.contextRef.get();
            if (activity == null) {
                this.onFileSelected.onFailed(0, "uploadFailed");
                return true;
            }
            Uri data = intent.getData();
            if (data != null && !StringUtils.isEmpty(data.toString())) {
                C531750KmY c531750KmY = C531750KmY.LIZ;
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c531750KmY.getClass();
                String strLIZ = C531750KmY.LIZ(activity, string);
                if (strLIZ == null) {
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                    this.onFileSelected.onFailed(0, "uploadFailed");
                    return true;
                }
                this.mImageFilePath = strLIZ;
                Long lLIZIZ = C531750KmY.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), data);
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = jLongValue / 1024;
                long j2 = this.maxFileSize;
                if (j2 != -1 && j > j2) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("maxFileSize", this.maxFileSize);
                    jSONObject.put("fileSize", j);
                    jSONArray.put(jSONObject);
                    this.onFileSelected.LIZIZ(jSONArray);
                    return true;
                }
                C1440650nU4 c1440650nU4 = new C1440650nU4(C531060KlR.LIZJ(this.uploadImagePath));
                c1440650nU4.LIZLLL("uid", AccountProxyService.get().userService().getCurUserId());
                c1440650nU4.LIZLLL("source", this.mImageSource);
                String strLJ = c1440650nU4.LJ();
                this.upLoadDialog.LIZIZ(activity);
                WeakHandler weakHandler = new WeakHandler(this);
                QmiHandler.setName2(weakHandler, "PickPhotoUploadFeature_onActivityResult");
                Intrinsics.checkNotNull(strLJ);
                C531060KlR.LJ(8388608, weakHandler, strLJ, this.mImageFilePath);
                return true;
            }
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
            this.onFileSelected.onFailed(0, "uploadFailed");
            return true;
        }
        this.onFileSelected.onFailed(0, "uploadCancel");
        return true;
    }
}
