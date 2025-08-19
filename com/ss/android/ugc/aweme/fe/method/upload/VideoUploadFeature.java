package com.ss.android.ugc.aweme.fe.method.upload;

import X.C530580Kkf;
import X.InterfaceC523420KXx;
import X.InterfaceC530590Kkg;
import android.app.Activity;
import android.content.Intent;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fe.method.upload.GetUploadConfigService;
import com.ss.android.ugc.aweme.fe.method.upload.VideoUploadFeature;
import com.ss.android.ugc.aweme.fe.method.upload.response.UploadPlayUrlResponse;
import com.ss.android.ugc.aweme.fe.method.upload.response.UploadResponse;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.binary.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class VideoUploadFeature implements InterfaceC530590Kkg {
    public final WeakReference<Activity> a;
    public final C530580Kkf b;
    public final InterfaceC523420KXx c;
    public final GetUploadConfigService.UploadConfigService d;
    public BDVideoUploader e;
    public JSONObject f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public int l;

    public final BDVideoUploader LIZ() {
        BDVideoUploader bDVideoUploader = this.e;
        if (bDVideoUploader != null) {
            return bDVideoUploader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uploader");
        return null;
    }

    @Override // X.InterfaceC530590Kkg
    public final void cancelUpload() {
        try {
            LIZ().stop();
            LIZ().close();
            LIZIZ(0, "uploadCancel");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.vid106", "can1up", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LIZIZ(0, "uploadCancel");
        }
    }

    public final void LIZIZ(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.c.onFailed(i, errMsg);
    }

    public final void LIZJ(final int i, final BDVideoInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        GetUploadConfigService.UploadConfigService uploadConfigService = this.d;
        String mVideoId = info.mVideoId;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        uploadConfigService.getUploadPlayUrlResponse(mVideoId).continueWith(new Continuation() { // from class: X.0Kkm
            @Override // bolts.Continuation
            public final Object then(Task task) throws JSONException, InterruptedException {
                byte[] bytes;
                byte[] bytes2;
                if (task != null && !task.isFaulted() && ((UploadPlayUrlResponse) task.getResult()).getCode() == 0) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    UploadResponse uploadResponseLJJLIIIJLJLI = ((UploadPlayUrlResponse) task.getResult()).LJJLIIIJLJLI();
                    if (uploadResponseLJJLIIIJLJLI != null) {
                        BDVideoInfo bDVideoInfo = info;
                        VideoUploadFeature videoUploadFeature = this;
                        String strLJJLIIJ = uploadResponseLJJLIIIJLJLI.LJJLIIJ();
                        if (strLJJLIIJ != null) {
                            bytes = strLJJLIIJ.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        } else {
                            bytes = null;
                        }
                        byte[] bArrDecodeBase64 = Base64.decodeBase64(bytes);
                        Intrinsics.checkNotNullExpressionValue(bArrDecodeBase64, "decodeBase64(...)");
                        Charset charset = Charsets.UTF_8;
                        jSONObject.put("mainUrl", new String(bArrDecodeBase64, charset));
                        jSONObject.put("posterUrl", uploadResponseLJJLIIIJLJLI.LJJLIIIJLJLI());
                        String strLJJLIIIJLLLLLLLZ = uploadResponseLJJLIIIJLJLI.LJJLIIIJLLLLLLLZ();
                        if (strLJJLIIIJLLLLLLLZ != null) {
                            bytes2 = strLJJLIIIJLLLLLLLZ.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        } else {
                            bytes2 = null;
                        }
                        byte[] bArrDecodeBase642 = Base64.decodeBase64(bytes2);
                        Intrinsics.checkNotNullExpressionValue(bArrDecodeBase642, "decodeBase64(...)");
                        jSONObject.put("backupUrl", new String(bArrDecodeBase642, charset));
                        jSONObject.put("mediaType", uploadResponseLJJLIIIJLJLI.getMediaType());
                        jSONObject.put("videoId", bDVideoInfo.mVideoId);
                        jSONObject.put("coverUrl", bDVideoInfo.mCoverUri);
                        jSONObject.put("videoMediaInfo", new JSONObject(bDVideoInfo.mVideoMediaInfo));
                        jSONArray.put(jSONObject);
                        videoUploadFeature.c.onSuccess(jSONArray);
                    }
                } else if (i <= 0) {
                    if (task != null && !task.isFaulted()) {
                        if (((UploadPlayUrlResponse) task.getResult()).getCode() != 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vid", info.mVideoId);
                            VideoUploadFeature videoUploadFeature2 = this;
                            int code = ((UploadPlayUrlResponse) task.getResult()).getCode();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("uploadFailedAll[");
                            sb.append(((UploadPlayUrlResponse) task.getResult()).getMessage());
                            sb.append(']');
                            String errMsg = StringBuilderCache.release(sb);
                            videoUploadFeature2.getClass();
                            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                            videoUploadFeature2.c.LIZ(code, errMsg, jSONObject2);
                            return null;
                        }
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("vid", info.mVideoId);
                        VideoUploadFeature videoUploadFeature3 = this;
                        videoUploadFeature3.getClass();
                        videoUploadFeature3.c.LIZ(0, "uploadFailedAll", jSONObject3);
                        return null;
                    }
                } else {
                    Thread.sleep(1000L);
                    this.LIZJ(i - 1, info);
                    return null;
                }
                return null;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.InterfaceC530590Kkg
    public final void handleJsInvoke(JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("auth_info");
        this.f = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Intrinsics.checkNotNull(jSONObjectOptJSONObject);
            String strOptString = jSONObjectOptJSONObject.optString("space_name");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.g = strOptString;
            JSONObject jSONObject = this.f;
            Intrinsics.checkNotNull(jSONObject);
            String strOptString2 = jSONObject.optString("session_token");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            this.h = strOptString2;
            JSONObject jSONObject2 = this.f;
            Intrinsics.checkNotNull(jSONObject2);
            String strOptString3 = jSONObject2.optString("secret_access_key");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            this.i = strOptString3;
            JSONObject jSONObject3 = this.f;
            Intrinsics.checkNotNull(jSONObject3);
            String strOptString4 = jSONObject3.optString("access_key_id");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            this.j = strOptString4;
        }
        String strOptString5 = params.optString("maxFileSize");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        this.k = strOptString5;
        this.l = params.optInt("bitrate");
        int iOptInt = params.optInt("type");
        if (iOptInt != 700) {
            if (iOptInt == 800) {
                final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this, 90);
                final Activity activity = this.a.get();
                if (activity != null) {
                    if (EzPermission.isAllGranted(activity, "android.permission.CAMERA")) {
                        aLambdaS843S0100000_12.invoke();
                        return;
                    }
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-crossplatform_upload_video_request_storage_and_camera"));
                    ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KY6
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z2, List<String> list, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            if (z2) {
                                aLambdaS843S0100000_12.invoke();
                                return;
                            }
                            if (deniedList.contains("android.permission.CAMERA")) {
                                Activity activity2 = activity;
                                DmtToast.makeNeutralToast(activity2, activity2.getString(R.string.__res_0x7f1166c2), 0).show();
                            }
                            this.c.onFailed(-6, "uploadFailed");
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        Activity activity2 = this.a.get();
        if (activity2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, 700);
        } else {
            LIZIZ(0, "uploadFailed");
        }
    }

    public VideoUploadFeature(WeakReference<Activity> contextRef, C530580Kkf dialog, InterfaceC523420KXx onFileSelected) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.a = contextRef;
        this.b = dialog;
        this.c = onFileSelected;
        this.d = new GetUploadConfigService().LIZ;
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // X.InterfaceC530590Kkg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r12, int r13, android.content.Intent r14) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.upload.VideoUploadFeature.onActivityResult(int, int, android.content.Intent):boolean");
    }
}
