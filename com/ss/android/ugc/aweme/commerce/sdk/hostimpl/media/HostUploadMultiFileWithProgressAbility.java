package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import X.C500180Jcj;
import X.C530820Kl3;
import X.C530890KlA;
import X.C530910KlC;
import X.C530930KlE;
import X.C530950KlG;
import X.C530990KlK;
import X.C531000KlL;
import X.C531060KlR;
import X.C531750KmY;
import X.C619602Nb;
import X.RunnableC530860Kl7;
import Y.AConsumerS179S0000000_12;
import Y.AOSubscribeS763S0100000_12;
import Y.AObjectS58S1100000_12;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParams;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParamsSetting;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ImageUploadFailType;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.MediaTypeEnum;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentMotivateStruct;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS6S1500000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class HostUploadMultiFileWithProgressAbility implements IUploadMultiFileWithProgressAbility {
    public static final String LJJIJIIJIL;
    public Context LIZ;
    public int LIZJ;
    public SparseArray<AvatarUri> LIZLLL;
    public List<String> LJ;
    public AtomicInteger LJFF;
    public AtomicInteger LJI;
    public List<WeakHandler.IHandler> LJII;
    public boolean LJIIIIZZ;
    public JSONObject LJIIIZ;
    public JSONObject LJIIJ;
    public int LJIILL;
    public Fragment LJIJ;
    public IECSendJsEventCallBack LJIJI;
    public ECBaseBridgeMethod.IReturn LJIJJ;
    public Disposable LJJI;
    public String LIZIZ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public ArrayList<String> LJIILLIIL = new ArrayList<>();
    public ArrayList<String> LJIIZILJ = new ArrayList<>();
    public long LJIJJLI = 0;
    public long LJIL = 0;
    public final HashMap<String, Long> LJJ = new HashMap<>();
    public final C500180Jcj LJJIFFI = new Object() { // from class: X.0Jcj
    };
    public String LJJII = "";
    public String LJJIII = "";
    public String LJJIIJ = "";
    public String LJJIIJZLJL = "";
    public boolean LJJIIZ = false;
    public C530950KlG LJJIIZI = null;
    public String LJJIJ = "";
    public RunnableC530860Kl7 LJJIJIIJI = null;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJI());
        sb.append(File.separator);
        sb.append("ec_upload_multi_file");
        LJJIJIIJIL = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility
    public final void release() {
        this.LJIJ = null;
        Disposable disposable = this.LJJI;
        if (disposable != null && !disposable.isDisposed()) {
            this.LJJI.dispose();
        }
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJJIJIIJIL;
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        if (!str.startsWith(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILJJIL);
        sb.append(", ");
        sb.append(this.LJIILIIL);
        sb.append(", ");
        sb.append(this.LJIIL);
        sb.append(", ");
        sb.append(this.LJIIJJI);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility
    public final void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.LJIJI = iECSendJsEventCallBack;
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility
    public final void setFragment(Fragment fragment) {
        this.LJIJ = fragment;
        this.LIZ = fragment.getContext();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Jcj] */
    public HostUploadMultiFileWithProgressAbility(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.LJIJI = iECSendJsEventCallBack;
    }

    public static Task LIZIZ(String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str)) != null) {
                AsyncService.from(IExternalService.class).execute(new AObjectS58S1100000_12(str, taskCompletionSource, 0));
            } else {
                taskCompletionSource.trySetResult(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
            taskCompletionSource.trySetResult(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return taskCompletionSource.getTask();
    }

    public static void LJII(String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    if (System.currentTimeMillis() - file2.lastModified() > 86400000) {
                        if (file2.isDirectory()) {
                            LJII(file2.getPath());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        } else if (file2.isFile()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "trdel4exp1fidir", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HostUploadMultiFileWithProgressAbilitytryDelExpiredFileDir", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3 A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9 A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4 A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a A[Catch: JSONException -> 0x0110, TryCatch #6 {JSONException -> 0x0110, blocks: (B:34:0x00cd, B:36:0x00d3, B:37:0x00d8, B:39:0x00de, B:40:0x00e3, B:42:0x00e9, B:43:0x00ee, B:45:0x00f4, B:46:0x00f9, B:48:0x00ff, B:49:0x0104, B:51:0x010a), top: B:68:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZ(java.lang.String r14) throws org.json.JSONException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility.LIZ(java.lang.String):org.json.JSONObject");
    }

    public final void LJFF(List<String> list, List<String> list2) throws JSONException {
        String strLIZLLL;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                JSONObject jSONObject2 = new JSONObject();
                Task taskLIZIZ = LIZIZ(str);
                try {
                    taskLIZIZ.waitForCompletion();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "buildImageObjectV1", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (taskLIZIZ.getResult() != null) {
                    try {
                        strLIZLLL = FileUtils.LIZLLL((String) taskLIZIZ.getResult());
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "buildImageObjectV1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } else {
                    strLIZLLL = "";
                }
                try {
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject2.put("url", str);
                    }
                    if (!TextUtils.isEmpty(strLIZLLL)) {
                        jSONObject2.put("img_base64", strLIZLLL);
                    }
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "buildImageObjectV1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                jSONArray.put(jSONObject2);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        if (list2 != null) {
            for (int i2 = 0; i2 < list2.size(); i2++) {
                jSONArray2.put(LIZ(list2.get(i2)));
            }
        }
        try {
            jSONObject.put("image", jSONArray);
            jSONObject.put("videoInfo", jSONArray2);
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "sendUploadFileStartV1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        this.LJIJJ.onRawSuccess(jSONObject);
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility
    public final void invoke(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn) {
        this.LJIJJ = iReturn;
        try {
            ArrayList<ECCommentMotivateStruct> arrayList = null;
            if (jSONObject.optBoolean("from_rebuild_page", false)) {
                RunnableC530860Kl7 runnableC530860Kl7 = this.LJJIJIIJI;
                if (runnableC530860Kl7 != null) {
                    this.LJJIIZI.LIZIZ = this.LJIJI;
                    runnableC530860Kl7.run();
                    this.LJJIJIIJI = null;
                    return;
                }
                return;
            }
            JSONObjectProtectorUtils.getString(jSONObject, "type");
            String strOptString = jSONObject.optString("camera_tip");
            jSONObject.optInt("ability", 0);
            boolean z = true;
            jSONObject.optBoolean("cameraOptimize", true);
            this.LIZJ = jSONObject.optInt("maxSelectNum", 1);
            this.LJIILL = jSONObject.optInt("maxSelectVideoCount");
            this.LJIIIIZZ = jSONObject.optBoolean("support_video");
            this.LIZIZ = jSONObject.optString("source");
            jSONObject.optBoolean("isMultiSelect", false);
            jSONObject.optString("preferCameraType");
            jSONObject.optString("auth_token");
            jSONObject.optString("access_key");
            this.LJIIIZ = jSONObject.optJSONObject("auth_info");
            this.LJIIJ = jSONObject.optJSONObject("track_params");
            jSONObject.optBoolean("is_from_comment_scene", false);
            JSONObject jSONObject2 = this.LJIIIZ;
            if (jSONObject2 != null) {
                this.LJIIJJI = jSONObject2.optString("space_name");
                this.LJIIL = this.LJIIIZ.optString("session_token");
                this.LJIILIIL = this.LJIIIZ.optString("secret_access_key");
                this.LJIILJJIL = this.LJIIIZ.optString("access_key_id");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image_auth_info");
            if (jSONObjectOptJSONObject != null) {
                this.LJJII = jSONObjectOptJSONObject.optString("image_access_key");
                this.LJJIII = jSONObjectOptJSONObject.optString("image_secret_key");
                this.LJJIIJ = jSONObjectOptJSONObject.optString("image_session_token");
                this.LJJIIJZLJL = jSONObjectOptJSONObject.optString("iamge_service_id");
            }
            if (jSONObject.optInt("upload_sdk_upgrade", 0) <= 0) {
                z = false;
            }
            this.LJJIIZ = z;
            this.LJJIJ = jSONObject.optString("biz_scene", "");
            if (this.LJIJ == null) {
                this.LJIJJ.onFailed(-1, "fragment is null");
            }
            if (strOptString != null) {
                arrayList = (ArrayList) GsonUtil.fromJson(strOptString, new TypeToken<ArrayList<ECCommentMotivateStruct>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility.1
                }.getType());
            }
            String strOptString2 = jSONObject.optString("preferCameraType", "image");
            int iOptInt = jSONObject.optInt("new_camera_exp_value", 0);
            LJI(jSONObject.optBoolean("use_camera_effect", false), this.LIZJ, this.LJIILL, this.LJIIJ, jSONObject.optBoolean("is_publish_page", false), arrayList, strOptString2, iOptInt, jSONObject.optString("hint_info"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke");
            sb.append(e.getMessage());
            ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
            this.LJIJJ.onFailed(-1, e.getMessage());
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility
    public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        if (i == 10002 && i2 == -1 && intent != null) {
            this.LJIILLIIL = intent.getStringArrayListExtra("key.shooting.image.result");
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key.shooting.video.result");
            this.LJIIZILJ = stringArrayListExtra;
            if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                try {
                    final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                    bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
                    bDVideoUploader.setTopAccessKey(this.LJIILJJIL);
                    bDVideoUploader.setTopSecretKey(this.LJIILIIL);
                    bDVideoUploader.setTopSessionToken(this.LJIIL);
                    bDVideoUploader.setSpaceName(this.LJIIJJI);
                    C531750KmY c531750KmY = C531750KmY.LIZ;
                    String str = this.LJIIZILJ.get(0);
                    c531750KmY.getClass();
                    bDVideoUploader.setPathName(C531750KmY.LIZJ(str));
                    bDVideoUploader.setServerParameter("&region=CN&appid=1128");
                    bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Kkz
                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final String getStringFromExtern(int i3) {
                            return null;
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onUploadVideoStage(int i3, long j) {
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final int videoUploadCheckNetState(int i3, int i4) {
                            return 0;
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onLog(int i3, int i4, String str2) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = this.LIZIZ;
                            if (jCurrentTimeMillis - hostUploadMultiFileWithProgressAbility.LJIJJLI > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                hostUploadMultiFileWithProgressAbility.LJIJJLI = jCurrentTimeMillis;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("upload video,onLog,what:");
                                sb.append(i3);
                                sb.append(",code:");
                                sb.append(i4);
                                sb.append(",info:");
                                sb.append(str2);
                                ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
                            }
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onNotify(int i3, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            if (i3 == 1) {
                                ALog.d("HostUploadMultiFileWithProgressAbility", "upload video,onNotify,MsgIsUpdateProgress");
                                try {
                                    jSONObject.put("type", MediaTypeEnum.TYPE_VIDEO.getType());
                                    jSONObject.put("progress", bDVideoInfo.mProgress);
                                    jSONObject.put("statusCode", 0);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMultiFileWithProgressAbility$2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                this.LIZIZ.LJIJI.sendJsEvent("H5_uploadFile", jSONObject);
                            }
                            if (i3 == 0) {
                                ALog.i("HostUploadMultiFileWithProgressAbility", "upload video,onNotify,MsgIsComplete");
                                HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = this.LIZIZ;
                                bDVideoInfo.toString();
                                hostUploadMultiFileWithProgressAbility.getClass();
                                try {
                                    JSONObject jSONObject2 = new JSONObject(bDVideoInfo.mVideoMediaInfo);
                                    jSONObject.put("type", MediaTypeEnum.TYPE_VIDEO.getType());
                                    jSONObject.put("statusCode", 1);
                                    try {
                                        jSONObject.put("vid", bDVideoInfo.mVideoId);
                                        jSONObject.put("video_info", jSONObject2);
                                        try {
                                            jSONObject.put("duration", System.currentTimeMillis() - this.LIZIZ.LJIL);
                                            jSONObject.put("error", "");
                                            ArrayList<String> arrayList = this.LIZIZ.LJIIZILJ;
                                            if (arrayList != null && !arrayList.isEmpty()) {
                                                C531750KmY c531750KmY2 = C531750KmY.LIZ;
                                                String str2 = this.LIZIZ.LJIIZILJ.get(0);
                                                c531750KmY2.getClass();
                                                jSONObject.put("local_path", C531750KmY.LIZJ(str2));
                                            }
                                        } catch (JSONException e2) {
                                            e = e2;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMultiFileWithProgressAbility$2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            this.LIZIZ.LJIJI.sendJsEvent("H5_uploadFile", jSONObject);
                                            bDVideoUploader.close();
                                            return;
                                        }
                                    } catch (JSONException e3) {
                                        e = e3;
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                }
                                this.LIZIZ.LJIJI.sendJsEvent("H5_uploadFile", jSONObject);
                                bDVideoUploader.close();
                                return;
                            }
                            if (i3 == 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("upload video,onNotify,MsgIsFail");
                                sb.append(bDVideoInfo.mErrorMsg);
                                ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
                                try {
                                    jSONObject.put("type", MediaTypeEnum.TYPE_VIDEO.getType());
                                    jSONObject.put("statusCode", 2);
                                    jSONObject.put("error", bDVideoInfo.mErrorMsg);
                                    jSONObject.put("duration", System.currentTimeMillis() - this.LIZIZ.LJIL);
                                } catch (JSONException e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMultiFileWithProgressAbility$2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                }
                                this.LIZIZ.LJIJI.sendJsEvent("H5_uploadFile", jSONObject);
                                bDVideoUploader.close();
                            }
                        }
                    });
                    bDVideoUploader.start();
                    this.LJIL = System.currentTimeMillis();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LJ("", this.LJIILLIIL, null);
            LJFF(this.LJIILLIIL, this.LJIIZILJ);
            return true;
        }
        return true;
    }

    public final void LJ(final String str, List list, List list2) {
        if (C619602Nb.LIZ(list)) {
            return;
        }
        this.LJFF = new AtomicInteger(0);
        this.LJI = new AtomicInteger(0);
        this.LJ = list;
        this.LIZLLL = new SparseArray<>();
        Iterator<String> it = this.LJ.iterator();
        while (it.hasNext()) {
            this.LJJ.put(it.next(), Long.valueOf(System.currentTimeMillis()));
        }
        int size = this.LJ.size();
        final List<String> list3 = this.LJ;
        this.LJII = new ArrayList();
        final int i = 0;
        while (true) {
            final C530930KlE c530930KlE = null;
            if (i >= size) {
                break;
            }
            if (list2 != null && !list2.isEmpty() && i < list2.size()) {
                c530930KlE = (C530930KlE) list2.get(i);
            }
            ((ArrayList) this.LJII).add(new WeakHandler.IHandler() { // from class: X.0Kl1
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) throws JSONException {
                    String str2;
                    long jCurrentTimeMillis;
                    boolean z;
                    long jLongValue;
                    HashMap<String, Long> map;
                    HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = this.a;
                    List list4 = list3;
                    int i2 = i;
                    String str3 = str;
                    C530930KlE c530930KlE2 = c530930KlE;
                    if (hostUploadMultiFileWithProgressAbility.LIZLLL != null && hostUploadMultiFileWithProgressAbility.LJI != null && hostUploadMultiFileWithProgressAbility.LJFF != null && list4 != null && hostUploadMultiFileWithProgressAbility.LIZ != null) {
                        if (list4.size() > i2) {
                            str2 = (String) list4.get(i2);
                        } else {
                            str2 = "";
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            map = hostUploadMultiFileWithProgressAbility.LJJ;
                        } catch (NullPointerException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "lam12ihan2", "java/lang/NullPointerException", ProfileManager.VERSION);
                            ALog.i("HostUploadMultiFileWithProgressAbility", "prepareIHandler,imageUploadStartTime.get(localPath) null");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (map != null && map.containsKey(str2) && hostUploadMultiFileWithProgressAbility.LJJ.get(str2) != null) {
                            jCurrentTimeMillis = System.currentTimeMillis() - hostUploadMultiFileWithProgressAbility.LJJ.get(str2).longValue();
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        if (message.obj instanceof AvatarUri) {
                            try {
                                jSONObject.put("type", MediaTypeEnum.TYPE_IMAGE.getType());
                                jSONObject.put("uri", ((AvatarUri) message.obj).getUri());
                                List<String> urlList = ((AvatarUri) message.obj).getUrlList();
                                if (urlList != null && urlList.size() > 0) {
                                    jSONObject.put("url", urlList.get(0));
                                }
                                jSONObject.put("local_path", str2);
                                jSONObject.put("statusCode", 1);
                                jSONObject.put("duration", jCurrentTimeMillis);
                                jSONObject.put("source", str3);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "lam12ihan2", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                C530990KlK.LIZ(list4, e2, ImageUploadFailType.UPLOAD_RESULT_JSON_ERROR);
                            }
                            ALog.i("HostUploadMultiFileWithProgressAbility", "uploadImage success");
                            z = true;
                        } else {
                            try {
                                jSONObject.put("type", MediaTypeEnum.TYPE_IMAGE.getType());
                                jSONObject.put("uri", (Object) null);
                                jSONObject.put("url", (Object) null);
                                jSONObject.put("local_path", str2);
                                jSONObject.put("statusCode", 2);
                                jSONObject.put("duration", jCurrentTimeMillis);
                                jSONObject.put("source", str3);
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "lam12ihan2", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                            ALog.i("HostUploadMultiFileWithProgressAbility", "uploadImage fail," + message.obj.toString());
                            if (message.obj instanceof ApiServerException) {
                                ALog.i("HostUploadMultiFileWithProgressAbility", "uploadImage fail, errorCode:" + ((ApiException) message.obj).getErrorCode() + ",errorMes" + ((ApiServerException) message.obj).getErrorMsg());
                            }
                            if (message.obj instanceof IOException) {
                                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                    ALog.i("HostUploadMultiFileWithProgressAbility", "uploadImage fail,network is unavailable");
                                }
                                C530990KlK.LIZ(list4, message.obj, ImageUploadFailType.UPLOAD_SDK_INNER_ERROR);
                            }
                            z = false;
                        }
                        Long l = hostUploadMultiFileWithProgressAbility.LJJ.get(str2);
                        String strLIZJ = C530810Kl2.LIZJ(str2);
                        int size2 = list4.size();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        C530990KlK.LIZJ(z, strLIZJ, size2, false, 0, jCurrentTimeMillis2 - jLongValue, hostUploadMultiFileWithProgressAbility.LJJIJ, c530930KlE2);
                        hostUploadMultiFileWithProgressAbility.LJIJI.sendJsEvent("H5_uploadFile", jSONObject);
                    }
                }
            });
            i++;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str2 = (String) list.get(i2);
            if (StringUtils.isEmpty(str2)) {
                this.LIZLLL.put(i2, new AvatarUri());
                this.LJI.incrementAndGet();
                C530990KlK.LIZ(list, null, ImageUploadFailType.FILE_PATH_EMPTY);
            } else {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "mulupimaol", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C530990KlK.LIZ(list, e, ImageUploadFailType.INPUT_STREAM_EXCEPTION);
                }
                if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str2)) == null) {
                    this.LIZLLL.put(i2, new AvatarUri());
                    this.LJI.incrementAndGet();
                    C530990KlK.LIZ(list, null, ImageUploadFailType.INPUT_STREAM_EMPTY);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C531060KlR.LIZJ(null));
                    sb.append("?uid=");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    String strRelease = StringBuilderCache.release(sb);
                    if (!TextUtils.isEmpty(this.LIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("&source=");
                        sb2.append(this.LIZIZ);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    C531750KmY.LIZ.getClass();
                    String strLIZJ = C531750KmY.LIZJ(str2);
                    try {
                        WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.LJII).get(i2));
                        QmiHandler.setName2(weakHandler, "HostUploadMultiFileWithProgressAbility_multiUploadImagesOld");
                        try {
                            C531060KlR.LJ(4194304, weakHandler, strRelease, C531060KlR.LIZIZ(new BdFile(strLIZJ), str2, 0));
                        } catch (IOException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "mulupimaol", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            C530990KlK.LIZ(list, e, ImageUploadFailType.UPLOAD_EXCEPTION);
                        }
                    } catch (IOException e3) {
                        e = e3;
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(ArrayList<C530930KlE> arrayList, ArrayList<String> arrayList2, final String str, final String source, Boolean bool) throws JSONException {
        String str2;
        String strLIZLLL;
        ArrayList<String> arrayList3 = new ArrayList<>();
        Iterator<C530930KlE> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(it.next().LIZIZ);
        }
        this.LJIILLIIL = arrayList3;
        this.LJIIZILJ = arrayList2;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            try {
                final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
                bDVideoUploader.setTopAccessKey(this.LJIILJJIL);
                bDVideoUploader.setTopSecretKey(this.LJIILIIL);
                bDVideoUploader.setTopSessionToken(this.LJIIL);
                bDVideoUploader.setSpaceName(this.LJIIJJI);
                C531750KmY c531750KmY = C531750KmY.LIZ;
                String str3 = this.LJIIZILJ.get(0);
                c531750KmY.getClass();
                bDVideoUploader.setPathName(C531750KmY.LIZJ(str3));
                bDVideoUploader.setServerParameter("&region=CN&appid=1128");
                bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Kl0
                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final String getStringFromExtern(int i) {
                        return null;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onUploadVideoStage(int i, long j) {
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final int videoUploadCheckNetState(int i, int i2) {
                        return 0;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onLog(int i, int i2, String str4) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = this.LIZLLL;
                        if (jCurrentTimeMillis - hostUploadMultiFileWithProgressAbility.LJIJJLI > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            hostUploadMultiFileWithProgressAbility.LJIJJLI = jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("upload video,onLog,what:");
                            sb.append(i);
                            sb.append(",code:");
                            sb.append(i2);
                            sb.append(",info:");
                            sb.append(str4);
                            ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onNotify(int r18, long r19, com.ss.bduploader.BDVideoInfo r21) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 377
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C530790Kl0.onNotify(int, long, com.ss.bduploader.BDVideoInfo):void");
                    }
                });
                bDVideoUploader.start();
                this.LJIL = System.currentTimeMillis();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "upfi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ECommerceLogUtil.INSTANCE.getClass();
                ECommerceLogUtil.LIZ("HostUploadMultiFileWithProgressAbility", "upload video Exception", e);
                C530990KlK.LIZLLL(this.LJIIZILJ, LIZLLL(), null, e, VideoUploadFailType.UPLOAD_EXCEPTION);
            }
        }
        if (this.LJJIIZ) {
            if (!C619602Nb.LIZ(arrayList)) {
                final C530950KlG c530950KlG = this.LJJIIZI;
                c530950KlG.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload, filePaths.size: ");
                sb.append(arrayList.size());
                ALog.i("ImageXUploadTask", StringBuilderCache.release(sb));
                c530950KlG.LJII = source;
                if (!arrayList.isEmpty()) {
                    c530950KlG.LIZ = arrayList;
                    c530950KlG.LJIIIIZZ = System.currentTimeMillis();
                    for (final C530930KlE c530930KlE : c530950KlG.LIZ) {
                        try {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            BDImageXUploader bDImageXUploaderLIZ = c530950KlG.LIZ(false, new Function4<Integer, Long, BDImageXInfo, BDImageXUploader, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ImageXUploadTask$upload$1$handleNotify$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l, BDImageXInfo bDImageXInfo, BDImageXUploader bDImageXUploader) throws JSONException {
                                    String strLIZ;
                                    long jCurrentTimeMillis;
                                    int code;
                                    String str4;
                                    long j;
                                    boolean z;
                                    long jCurrentTimeMillis2;
                                    int iIntValue = num.intValue();
                                    long jLongValue = l.longValue();
                                    BDImageXInfo bDImageXInfo2 = bDImageXInfo;
                                    BDImageXUploader uploader = bDImageXUploader;
                                    Intrinsics.checkNotNullParameter(uploader, "uploader");
                                    C530950KlG c530950KlG2 = c530950KlG;
                                    String str5 = c530930KlE.LIZIZ;
                                    c530950KlG2.getClass();
                                    StringBuilder sb2 = new StringBuilder("handleUploadResult, what: ");
                                    sb2.append(iIntValue);
                                    sb2.append(", parameter: ");
                                    sb2.append(jLongValue);
                                    sb2.append(", info: ");
                                    if (bDImageXInfo2 != null) {
                                        strLIZ = C531000KlL.LIZ(bDImageXInfo2);
                                    } else {
                                        strLIZ = null;
                                    }
                                    sb2.append(strLIZ);
                                    ALog.i("ImageXUploadTask", sb2.toString());
                                    if (iIntValue == 0 || iIntValue == 2) {
                                        uploader.close();
                                    }
                                    if ((iIntValue == 6 || iIntValue == 7 || iIntValue == 1) && 1 != 0) {
                                        if (c530950KlG2.LJIIIIZZ > 0) {
                                            jCurrentTimeMillis = System.currentTimeMillis() - c530950KlG2.LJIIIIZZ;
                                        } else {
                                            jCurrentTimeMillis = 0;
                                        }
                                        if (iIntValue != 1) {
                                            if (iIntValue != 6) {
                                                if (iIntValue != 7) {
                                                    code = StatusCodeEnum.CODE_DEFAULT.getCode();
                                                } else {
                                                    code = StatusCodeEnum.CODE_FAIL.getCode();
                                                }
                                            } else {
                                                code = StatusCodeEnum.CODE_SUCCESS.getCode();
                                            }
                                        } else {
                                            code = StatusCodeEnum.CODE_CALLBACK_PROGRESS.getCode();
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("type", MediaTypeEnum.TYPE_IMAGE.getType());
                                            if (bDImageXInfo2 != null) {
                                                str4 = bDImageXInfo2.mImageTosKey;
                                            } else {
                                                str4 = null;
                                            }
                                            jSONObject.put("uri", str4);
                                            jSONObject.put("url", (Object) null);
                                            jSONObject.put("local_path", str5);
                                            jSONObject.put("statusCode", code);
                                            jSONObject.put("duration", jCurrentTimeMillis);
                                            if (bDImageXInfo2 != null) {
                                                j = bDImageXInfo2.mProgress;
                                            } else {
                                                j = 0;
                                            }
                                            jSONObject.put("progress", j);
                                            jSONObject.put("source", c530950KlG2.LJII);
                                            IECSendJsEventCallBack iECSendJsEventCallBack = c530950KlG2.LIZIZ;
                                            if (iECSendJsEventCallBack != null) {
                                                iECSendJsEventCallBack.sendJsEvent("H5_uploadFile", jSONObject);
                                            }
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.ima11", "hupres", "org/json/JSONException", ProfileManager.VERSION);
                                            ALog.e("ImageXUploadTask", e2);
                                        }
                                    }
                                    if (iIntValue == 124 && jLongValue == 1) {
                                        booleanRef.element = true;
                                    }
                                    C530950KlG c530950KlG3 = c530950KlG;
                                    boolean z2 = booleanRef.element;
                                    C530930KlE c530930KlE2 = c530930KlE;
                                    c530950KlG3.getClass();
                                    if (iIntValue != 6) {
                                        if (iIntValue == 7) {
                                            z = false;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    z = true;
                                    String str6 = c530930KlE2.LIZ;
                                    int preHeatNum = ((ECCommentNewUploadParams) ECCommentNewUploadParamsSetting.LIZIZ.getValue()).getPreHeatNum();
                                    int size = c530950KlG3.LIZ.size();
                                    if (c530950KlG3.LJIIIIZZ > 0) {
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - c530950KlG3.LJIIIIZZ;
                                    } else {
                                        jCurrentTimeMillis2 = 0;
                                    }
                                    C530990KlK.LIZJ(z, str6, size, z2, preHeatNum, jCurrentTimeMillis2, c530950KlG3.LJI, c530930KlE2);
                                    if (iIntValue == 7) {
                                        List<C530930KlE> list = c530950KlG3.LIZ;
                                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                        Iterator<T> it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            arrayList4.add(((C530930KlE) it2.next()).LIZIZ);
                                        }
                                        C530990KlK.LIZ(arrayList4, bDImageXInfo2, ImageUploadFailType.UPLOAD_IMAGEX_FAIL);
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            if (bDImageXUploaderLIZ != null) {
                                bDImageXUploaderLIZ.setFilePath(1, new String[]{c530930KlE.LIZIZ});
                            }
                            if (c530950KlG.LJIIIZ) {
                                if (bDImageXUploaderLIZ != null) {
                                    bDImageXUploaderLIZ.setPreheatUploader(3);
                                    bDImageXUploaderLIZ.start();
                                }
                            } else if (bDImageXUploaderLIZ != null) {
                                bDImageXUploaderLIZ.start();
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.ima11", "up", "java/lang/Exception", ProfileManager.VERSION);
                            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e2);
                            ALog.e("ImageXUploadTask", e2);
                        }
                    }
                }
            }
        } else {
            LJ(source, arrayList3, arrayList);
        }
        if (bool.booleanValue()) {
            ArrayList<String> arrayList4 = this.LJIIZILJ;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < arrayList.size(); i++) {
                C530930KlE c530930KlE2 = arrayList.get(i);
                JSONObject jSONObject2 = new JSONObject();
                if (c530930KlE2 != null && (str2 = c530930KlE2.LIZIZ) != null && !str2.isEmpty()) {
                    try {
                        strLIZLLL = FileUtils.LIZLLL(c530930KlE2.LIZIZ);
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "buildImageObjectV2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        strLIZLLL = "";
                    }
                    try {
                        jSONObject2.put("url", c530930KlE2.LIZIZ);
                        if (!TextUtils.isEmpty(strLIZLLL)) {
                            jSONObject2.put("img_base64", strLIZLLL);
                        }
                    } catch (JSONException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "buildImageObjectV2", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                }
                jSONArray.put(jSONObject2);
            }
            JSONArray jSONArray2 = new JSONArray();
            if (arrayList4 != null) {
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    jSONArray2.put(LIZ(arrayList4.get(i2)));
                }
            }
            try {
                jSONObject.put("image", jSONArray);
                jSONObject.put("videoInfo", jSONArray2);
            } catch (JSONException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.hos1.med.hos5", "sendUploadFileStartV2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            this.LJIJJ.onRawSuccess(jSONObject);
            return;
        }
        LJFF(this.LJIILLIIL, this.LJIIZILJ);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public final void LJI(boolean z, int i, int i2, JSONObject jSONObject, boolean z2, ArrayList<ECCommentMotivateStruct> arrayList, String str, int i3, String str2) {
        boolean z3;
        EnableMode enableMode;
        String str3;
        boolean z4;
        boolean z5;
        int i4 = i2;
        if (i4 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!this.LJIIIIZZ) {
            z3 = false;
            i4 = 0;
        }
        C530890KlA c530890KlA = new C530890KlA(z3, i, i4, z, z2, jSONObject, arrayList, str, i3, str2);
        C500180Jcj c500180Jcj = this.LJJIFFI;
        Context context = this.LJIJ.getContext();
        C530820Kl3 c530820Kl3 = new C530820Kl3(this);
        c500180Jcj.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        JSONObject json = c530890KlA.LJI;
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (objOpt instanceof Integer) {
                int iOptInt = json.optInt(next, -1);
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(iOptInt));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                String strOptString = json.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(next, strOptString);
            }
        }
        map.put("custom_click_upload_entrance", linkedHashMap);
        map.put("custom_record_video", linkedHashMap);
        map.put("custom_finish", linkedHashMap);
        if (c530890KlA.LJ) {
            enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        } else {
            enableMode = EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        if (c530890KlA.LJFF) {
            str3 = "comment_video_page";
        } else {
            str3 = "add_comment_video_page";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<ECCommentMotivateStruct> list = c530890KlA.LJII;
        if (list != null && !list.isEmpty()) {
            ?? linkedHashMap2 = new LinkedHashMap();
            PassDataType passDataType = PassDataType.EC_COMMENT_DATA;
            int i5 = c530890KlA.LJIIIZ;
            if (i5 != 3 && i5 != 5) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (i5 != 4 && i5 != 5) {
                z5 = false;
            } else {
                z5 = true;
            }
            linkedHashMap2.put(passDataType, new ECCommentModel(list, z4, z5, c530890KlA.LJIIJ));
            objectRef.element = linkedHashMap2;
        }
        Creation creation = CreationDslKt.creation(new ALambdaS6S1500000_12(str3, (String) map, (HashMap<String, Map<String, String>>) objectRef, (Ref.ObjectRef<Map<PassDataType, ComposerPassData>>) c530890KlA, (C530890KlA) enableMode, (EnableMode) c500180Jcj, (C500180Jcj) 0));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new ALambdaS17S1400000_12(context, str3, creation, c500180Jcj, c530820Kl3, 0));
        if (this.LJJIIZ) {
            C530910KlC c530910KlC = new C530910KlC();
            String key = this.LJJII;
            Intrinsics.checkNotNullParameter(key, "key");
            c530910KlC.LIZ.LIZJ = key;
            String key2 = this.LJJIII;
            Intrinsics.checkNotNullParameter(key2, "key");
            c530910KlC.LIZ.LIZLLL = key2;
            String token = this.LJJIIJ;
            Intrinsics.checkNotNullParameter(token, "token");
            c530910KlC.LIZ.LJ = token;
            String id = this.LJJIIJZLJL;
            Intrinsics.checkNotNullParameter(id, "id");
            C530950KlG c530950KlG = c530910KlC.LIZ;
            c530950KlG.LJFF = id;
            c530950KlG.LIZIZ = this.LJIJI;
            String bizScene = this.LJJIJ;
            Intrinsics.checkNotNullParameter(bizScene, "bizScene");
            C530950KlG c530950KlG2 = c530910KlC.LIZ;
            c530950KlG2.LJI = bizScene;
            this.LJJIIZI = c530950KlG2;
        }
        Observable.create(new AOSubscribeS763S0100000_12(this, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS179S0000000_12(5), new AConsumerS179S0000000_12(6));
    }
}
