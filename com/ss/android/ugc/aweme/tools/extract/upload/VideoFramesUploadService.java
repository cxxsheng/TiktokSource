package com.ss.android.ugc.aweme.tools.extract.upload;

import X.C0GHI;
import X.C0TVZ;
import X.C1301720jrz;
import X.C1G59;
import X.C2268221DjV;
import Y.AObjectS112S0000000_18;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.SafeJobIntentService;
import bolts.Task;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public class VideoFramesUploadService extends SafeJobIntentService {
    public static final /* synthetic */ int h = 0;

    public interface FramesUploadApi {
        @FormUrlEncoded
        @POST("/aweme/v2/aweme/vframe/update/")
        Task<BaseResponse> uploadFrame(@Field("aweme_id") String str, @Field("video_id") String str2, @Field("vframe_uri") String str3, @Field("edit_type") int i);

        @FormUrlEncoded
        @POST("/aweme/v2/aweme/vframe/update/")
        Task<BaseResponse> uploadFrame(@Field("aweme_id") String str, @Field("video_id") String str2, @Field("vframe_uri") String str3, @Field("stickers") String str4, @Field("edit_type") int i);

        @FormUrlEncoded
        @POST("/aweme/v2/aweme/vframe/update/")
        Task<BaseResponse> uploadImageGroupFrames(@Field("aweme_id") String str, @Field("aweme_type") String str2, @Field("original_images") String str3, @Field("edit_type") int i);

        @FormUrlEncoded
        @POST("/aweme/v2/aweme/vframe/update/")
        Task<BaseResponse> uploadImageGroupFrames(@Field("aweme_id") String str, @Field("aweme_type") String str2, @Field("original_images") String str3, @Field("stickers") String str4, @Field("edit_type") int i);
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        AwemePaasTargetUtilsKt.call(new AObjectS112S0000000_18(6));
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d0  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v69, types: [android.content.Intent] */
    @Override // androidx.core.app.JobIntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Intent r42) {
        /*
            Method dump skipped, instructions count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.upload.VideoFramesUploadService.LJ(android.content.Intent):void");
    }

    public static void LJII(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishOpt  monitorVideoFrame  msg=");
        sb.append(str);
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        UploadFrameMonitorHelper.LJIJ(-1, str, null, i);
    }

    public static void LJIIIIZZ(final C0TVZ c0tvz, final String str) {
        final String str2 = c0tvz.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFramesUploadService removeRelatedFiles = ");
        sb.append(str2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2)) {
            if (AsyncCompileController.LIZJ(str2, str2)) {
                return;
            } else {
                C1301720jrz.LIZJ(new Runnable() { // from class: X.0GkE
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str2;
                        C0TVZ c0tvz2 = c0tvz;
                        String str4 = str;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PublishOpt  VideoFramesUploadService deleteDraft=");
                        sb2.append(str3);
                        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb2), false);
                        PublishDraftManager.LIZJ(c0tvz2, str3, str4);
                    }
                });
            }
        } else {
            RuntimeException runtimeException = new RuntimeException("VideoFramesUploadServiceRemoveRelatedFilesEmptyDraftKey");
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(runtimeException, "VideoFramesUploadServiceRemoveRelatedFilesEmptyDraftKey");
            C1G59.LJIILIIL(C0GHI.LIZIZ, "VideoFramesUploadServiceRemoveRelatedFilesEmptyDraftKey");
        }
        if (!PublishScheduler.nextPublishTaskExist()) {
            UploadFrameMonitorHelper.LIZJ("PublishOpt  VideoFramesUploadService removeRelatedFiles CleanRecordIntermediateFile", false);
            C2268221DjV.LIZ().LJIILLIIL().cleanInvalidIntermediateFile("publish_page");
        }
    }

    public static int LJI(int i, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.equals(str2) && i > 0) {
            return i;
        }
        return 0;
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
