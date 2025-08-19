package com.ss.android.ugc.aweme.tools.policysecurity;

import X.C0TVV;
import X.C0TVX;
import X.C1382910lyw;
import X.C21442218oz;
import X.C2268221DjV;
import X.C545560LLb;
import Y.AConsumerS105S0100000_18;
import Y.AContinuationS667S0100000_18;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.SafeJobIntentService;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.vesdk.VEUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public final class OriginalSoundUploadService extends SafeJobIntentService {

    public interface AudioUploadApi {
        @FormUrlEncoded
        @POST("/aweme/v2/aweme/audiotrack/update/")
        Task<BaseResponse> uploadAudio(@Field("aweme_id") String str, @Field("audiotrack_uri") String str2, @Field("aweme_draft_id") String str3, @Field("edit_type") int i);
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Object] */
    @Override // androidx.core.app.JobIntentService
    public final void LJ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!IExternalService.Companion.isInjected()) {
            return;
        }
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final C0TVV c0tvvLIZ = C0TVX.LIZ(applicationContext);
        if (c0tvvLIZ.LIZJ().isEmpty()) {
            return;
        }
        String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            sdkV4AuthKey = C1382910lyw.LIZ();
        }
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            C545560LLb.LIZJ.LJIIJ("OriginalSoundUploadService sdkV4AuthKey=null");
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = CreativeNetworkFactory.LIZLLL().fromJson(sdkV4AuthKey, UploadAuthKeyConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.pol1.ori2", "ohwor", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed on OriginalSoundUploadService, get auth key error:");
            sb.append(sdkV4AuthKey);
            sb.append(", trace:");
            sb.append(Log.getStackTraceString(e));
            UploadFrameMonitorHelper.LJII(null, 18, StringBuilderCache.release(sb));
        }
        if (objectRef.element == 0) {
            C545560LLb.LIZJ.LJIIJ("OriginalSoundUploadService config=null, " + sdkV4AuthKey);
            return;
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        c545560LLb.LJIIJ("config: " + objectRef.element);
        final String stringExtra = intent.getStringExtra("aweme_id_key");
        if (stringExtra == null) {
            stringExtra = "";
        }
        final int intExtra = intent.getIntExtra("aweme_edit_type_key", 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentAwemeId: ");
        sb2.append(stringExtra);
        sb2.append("， editType： ");
        sb2.append(intExtra);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Observable<Long> observableObserveOn = Observable.interval(0L, 60L, TimeUnit.SECONDS).take(5L).observeOn(Schedulers.io());
        final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService$onHandleWork$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(booleanRef.element);
            }
        };
        observableObserveOn.takeUntil(new Predicate(function1) { // from class: X.0TbN
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadService$onHandleWork$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) throws Throwable {
                Task task;
                Ref.BooleanRef booleanRef2 = booleanRef;
                final OriginalSoundUploadService originalSoundUploadService = this;
                final C0TVV helper = c0tvvLIZ;
                final String currentAwemeId = stringExtra;
                final UploadAuthKeyConfig config = objectRef.element;
                final int i = intExtra;
                originalSoundUploadService.getClass();
                Intrinsics.checkNotNullParameter(helper, "helper");
                Intrinsics.checkNotNullParameter(currentAwemeId, "currentAwemeId");
                Intrinsics.checkNotNullParameter(config, "config");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                Intrinsics.checkNotNull(strLIZIZ);
                final OriginalSoundUploadService.AudioUploadApi audioUploadApi = (OriginalSoundUploadService.AudioUploadApi) CreativeNetworkFactory.LIZ(strLIZIZ, OriginalSoundUploadService.AudioUploadApi.class, 1305, null);
                ArrayList<OriginalSoundUploadTask> arrayListLIZJ = helper.LIZJ();
                ArrayList arrayList = new ArrayList();
                Iterator<OriginalSoundUploadTask> it = arrayListLIZJ.iterator();
                while (it.hasNext()) {
                    OriginalSoundUploadTask next = it.next();
                    OriginalSoundUploadTask originalSoundUploadTask = next;
                    if (System.currentTimeMillis() - originalSoundUploadTask.e > TimeUnit.DAYS.toMillis(1L) && !Intrinsics.areEqual(originalSoundUploadTask.a, currentAwemeId)) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    OriginalSoundUploadTask originalSoundUploadTask2 = (OriginalSoundUploadTask) it2.next();
                    helper.LIZLLL(originalSoundUploadTask2.a);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(originalSoundUploadTask2.d));
                    C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OriginalSoundUploadService files delete path=");
                    sb3.append(originalSoundUploadTask2.d);
                    c545560LLb2.LJIIJ(StringBuilderCache.release(sb3));
                }
                ArrayList<OriginalSoundUploadTask> arrayListLIZJ2 = helper.LIZJ();
                final Ref.IntRef intRef = new Ref.IntRef();
                Iterator<OriginalSoundUploadTask> it3 = arrayListLIZJ2.iterator();
                while (it3.hasNext()) {
                    OriginalSoundUploadTask next2 = it3.next();
                    if (!TextUtils.isEmpty(currentAwemeId) && !Intrinsics.areEqual(currentAwemeId, next2.a)) {
                        intRef.element++;
                    }
                }
                C545560LLb.LIZJ.LJIIJ("failedTaskCount: " + intRef.element);
                Iterator<OriginalSoundUploadTask> it4 = arrayListLIZJ2.iterator();
                while (it4.hasNext()) {
                    final OriginalSoundUploadTask task2 = it4.next();
                    Intrinsics.checkNotNullParameter(task2, "task");
                    if (task2.f != null) {
                        task = Task.forResult(task2);
                        Intrinsics.checkNotNullExpressionValue(task, "forResult(...)");
                    } else {
                        C545560LLb c545560LLb3 = C545560LLb.LIZJ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OriginalSoundUploadService createUploadBoltsTask path=");
                        sb4.append(task2.d);
                        sb4.append(" size=");
                        sb4.append(new File(task2.d).length());
                        c545560LLb3.LJIIJ(StringBuilderCache.release(sb4));
                        int iCheckAudioFile = VEUtils.checkAudioFile(task2.d);
                        if (iCheckAudioFile != 0) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("failed on OriginalSoundUploadService, file error, ");
                            sb5.append(task2.d);
                            sb5.append(" checkResult = ");
                            sb5.append(iCheckAudioFile);
                            sb5.append("videoid=");
                            sb5.append(task2.f);
                            UploadFrameMonitorHelper.LJII(null, 18, StringBuilderCache.release(sb5));
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("OriginalSoundUploadService file error path=");
                            sb6.append(task2.d);
                            c545560LLb3.LJIIJ(StringBuilderCache.release(sb6));
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("file error, ");
                            sb7.append(task2.d);
                            sb7.append(" checkResult = ");
                            sb7.append(iCheckAudioFile);
                            task = Task.forError(new IllegalStateException(StringBuilderCache.release(sb7)));
                            Intrinsics.checkNotNullExpressionValue(task, "forError(...)");
                        } else {
                            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            final BDVideoUploader bDVideoUploaderLJFF = C21442218oz.LJFF(config);
                            try {
                                try {
                                } catch (Exception e2) {
                                    e = e2;
                                }
                                try {
                                    bDVideoUploaderLJFF.setListener(new BDVideoUploaderListener() { // from class: X.0TVb
                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final String getStringFromExtern(int i2) {
                                            return null;
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onUploadVideoStage(int i2, long j) {
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final int videoUploadCheckNetState(int i2, int i3) {
                                            return C532740Ko9.LIZ(config.a, "OriginalSoundUpload");
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onLog(int i2, int i3, String str) {
                                            if (i2 == 100 && !TextUtils.isEmpty(str)) {
                                                C1G59.LIZLLL(C530450KkS.LIZIZ, "ttmn", str);
                                            }
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onNotify(int i2, long j, BDVideoInfo info) {
                                            Intrinsics.checkNotNullParameter(info, "info");
                                            if (i2 != 0) {
                                                if (i2 == 2) {
                                                    OriginalSoundUploadService originalSoundUploadService2 = originalSoundUploadService;
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("failed on OriginalSoundUploadService, upload failed ");
                                                    sb8.append(j);
                                                    sb8.append(". videoid=");
                                                    sb8.append(task2.f);
                                                    String strRelease = StringBuilderCache.release(sb8);
                                                    originalSoundUploadService2.getClass();
                                                    UploadFrameMonitorHelper.LJII(null, 18, strRelease);
                                                    bDVideoUploaderLJFF.close();
                                                    TaskCompletionSource<OriginalSoundUploadTask> taskCompletionSource2 = taskCompletionSource;
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("upload failed ");
                                                    sb9.append(j);
                                                    sb9.append('.');
                                                    C754180TbR.LIZ(taskCompletionSource2, new IllegalArgumentException(StringBuilderCache.release(sb9)));
                                                    return;
                                                }
                                                return;
                                            }
                                            C1374160lkp.LIZJ();
                                            task2.f = info.mVideoId;
                                            C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("OriginalSoundUploadService upload success task.audioVid ");
                                            sb10.append(task2.f);
                                            sb10.append(' ');
                                            sb10.append(info.mTosKey);
                                            c545560LLb4.LJIIJ(StringBuilderCache.release(sb10));
                                            bDVideoUploaderLJFF.close();
                                            C754180TbR.LIZIZ(taskCompletionSource, task2);
                                        }
                                    });
                                    bDVideoUploaderLJFF.setPathName(task2.d);
                                    bDVideoUploaderLJFF.start();
                                } catch (Exception e3) {
                                    e = e3;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.pol1.ori2", "createUploadBoltsTask$tools_creative_publish_release", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("failed on OriginalSoundUploadService, exception, videoid=");
                                    sb8.append(task2.f);
                                    UploadFrameMonitorHelper.LJII(null, 18, StringBuilderCache.release(sb8));
                                    bDVideoUploaderLJFF.close();
                                    task = taskCompletionSource.getTask();
                                    Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                                    task.continueWithTask(new Continuation() { // from class: X.0TVW
                                        @Override // bolts.Continuation
                                        public final Object then(Task task3) throws Exception {
                                            int i2;
                                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                                C0TVV c0tvv = helper;
                                                Object result = task3.getResult();
                                                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                                                OriginalSoundUploadTask task4 = (OriginalSoundUploadTask) result;
                                                c0tvv.getClass();
                                                Intrinsics.checkNotNullParameter(task4, "task");
                                                c0tvv.LIZIZ(task4);
                                                C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("OriginalSoundUploadService createAudioUploadApi audioVid");
                                                sb9.append(((OriginalSoundUploadTask) task3.getResult()).f);
                                                c545560LLb4.LJIIJ(StringBuilderCache.release(sb9));
                                                OriginalSoundUploadService originalSoundUploadService2 = originalSoundUploadService;
                                                OriginalSoundUploadService.AudioUploadApi api = audioUploadApi;
                                                Object result2 = task3.getResult();
                                                Intrinsics.checkNotNullExpressionValue(result2, "getResult(...)");
                                                OriginalSoundUploadTask task5 = (OriginalSoundUploadTask) result2;
                                                if (!Intrinsics.areEqual(currentAwemeId, task2.a) || (i2 = i) <= 0) {
                                                    i2 = 0;
                                                }
                                                originalSoundUploadService2.getClass();
                                                Intrinsics.checkNotNullParameter(api, "api");
                                                Intrinsics.checkNotNullParameter(task5, "task");
                                                String str = task5.a;
                                                String str2 = task5.f;
                                                Intrinsics.checkNotNull(str2);
                                                return api.uploadAudio(str, str2, task5.c, i2);
                                            }
                                            throw task3.getError();
                                        }
                                    }).continueWith(new Continuation() { // from class: X.0TVT
                                        @Override // bolts.Continuation
                                        public final Object then(Task task3) throws Exception {
                                            boolean z;
                                            boolean z2;
                                            OriginalSoundUploadTask originalSoundUploadTask3 = task2;
                                            String str = originalSoundUploadTask3.a;
                                            String str2 = originalSoundUploadTask3.b;
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            long length = new File(task2.d).length();
                                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!TextUtils.isEmpty(currentAwemeId) && !Intrinsics.areEqual(currentAwemeId, task2.a)) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            UploadFrameMonitorHelper.LJIIIZ(str, str2, jCurrentTimeMillis2, length, z, z2, intRef.element, System.currentTimeMillis() - task2.e);
                                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                                helper.LIZLLL(task2.a);
                                                C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("OriginalSoundUploadService success files delete path=");
                                                sb9.append(task2.d);
                                                c545560LLb4.LJIIJ(StringBuilderCache.release(sb9));
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(task2.d));
                                            } else if (task3.isFaulted()) {
                                                if ((task3.getError() instanceof IllegalStateException) && task3.getError().getMessage() != null) {
                                                    String message = task3.getError().getMessage();
                                                    Intrinsics.checkNotNull(message);
                                                    if (StringsKt__StringsJVMKt.startsWith$default(message, "file error", false, 2, null)) {
                                                        helper.LIZLLL(task2.a);
                                                        C545560LLb c545560LLb5 = C545560LLb.LIZJ;
                                                        StringBuilder sb10 = StringBuilderCache.get();
                                                        sb10.append("OriginalSoundUploadService failed files delete path=");
                                                        sb10.append(task2.d);
                                                        sb10.append(" awemeid=");
                                                        sb10.append(task2.a);
                                                        c545560LLb5.LJIIJ(StringBuilderCache.release(sb10));
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(task2.d));
                                                    }
                                                }
                                                throw task3.getError();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }).continueWith(new AContinuationS667S0100000_18(task2, 6)).waitForCompletion();
                                }
                            } catch (Exception e4) {
                                e = e4;
                            }
                            task = taskCompletionSource.getTask();
                            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                        }
                    }
                    task.continueWithTask(new Continuation() { // from class: X.0TVW
                        @Override // bolts.Continuation
                        public final Object then(Task task3) throws Exception {
                            int i2;
                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                C0TVV c0tvv = helper;
                                Object result = task3.getResult();
                                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                                OriginalSoundUploadTask task4 = (OriginalSoundUploadTask) result;
                                c0tvv.getClass();
                                Intrinsics.checkNotNullParameter(task4, "task");
                                c0tvv.LIZIZ(task4);
                                C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("OriginalSoundUploadService createAudioUploadApi audioVid");
                                sb9.append(((OriginalSoundUploadTask) task3.getResult()).f);
                                c545560LLb4.LJIIJ(StringBuilderCache.release(sb9));
                                OriginalSoundUploadService originalSoundUploadService2 = originalSoundUploadService;
                                OriginalSoundUploadService.AudioUploadApi api = audioUploadApi;
                                Object result2 = task3.getResult();
                                Intrinsics.checkNotNullExpressionValue(result2, "getResult(...)");
                                OriginalSoundUploadTask task5 = (OriginalSoundUploadTask) result2;
                                if (!Intrinsics.areEqual(currentAwemeId, task2.a) || (i2 = i) <= 0) {
                                    i2 = 0;
                                }
                                originalSoundUploadService2.getClass();
                                Intrinsics.checkNotNullParameter(api, "api");
                                Intrinsics.checkNotNullParameter(task5, "task");
                                String str = task5.a;
                                String str2 = task5.f;
                                Intrinsics.checkNotNull(str2);
                                return api.uploadAudio(str, str2, task5.c, i2);
                            }
                            throw task3.getError();
                        }
                    }).continueWith(new Continuation() { // from class: X.0TVT
                        @Override // bolts.Continuation
                        public final Object then(Task task3) throws Exception {
                            boolean z;
                            boolean z2;
                            OriginalSoundUploadTask originalSoundUploadTask3 = task2;
                            String str = originalSoundUploadTask3.a;
                            String str2 = originalSoundUploadTask3.b;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            long length = new File(task2.d).length();
                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!TextUtils.isEmpty(currentAwemeId) && !Intrinsics.areEqual(currentAwemeId, task2.a)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            UploadFrameMonitorHelper.LJIIIZ(str, str2, jCurrentTimeMillis2, length, z, z2, intRef.element, System.currentTimeMillis() - task2.e);
                            if (!task3.isFaulted() && !task3.isCancelled()) {
                                helper.LIZLLL(task2.a);
                                C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("OriginalSoundUploadService success files delete path=");
                                sb9.append(task2.d);
                                c545560LLb4.LJIIJ(StringBuilderCache.release(sb9));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(task2.d));
                            } else if (task3.isFaulted()) {
                                if ((task3.getError() instanceof IllegalStateException) && task3.getError().getMessage() != null) {
                                    String message = task3.getError().getMessage();
                                    Intrinsics.checkNotNull(message);
                                    if (StringsKt__StringsJVMKt.startsWith$default(message, "file error", false, 2, null)) {
                                        helper.LIZLLL(task2.a);
                                        C545560LLb c545560LLb5 = C545560LLb.LIZJ;
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("OriginalSoundUploadService failed files delete path=");
                                        sb10.append(task2.d);
                                        sb10.append(" awemeid=");
                                        sb10.append(task2.a);
                                        c545560LLb5.LJIIJ(StringBuilderCache.release(sb10));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(task2.d));
                                    }
                                }
                                throw task3.getError();
                            }
                            return Unit.INSTANCE;
                        }
                    }).continueWith(new AContinuationS667S0100000_18(task2, 6)).waitForCompletion();
                }
                booleanRef2.element = helper.LIZJ().isEmpty();
                C545560LLb c545560LLb4 = C545560LLb.LIZJ;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("noTasks: ");
                sb9.append(booleanRef.element);
                c545560LLb4.LJIIJ(StringBuilderCache.release(sb9));
                return Unit.INSTANCE;
            }
        }, 74), new AConsumerS105S0100000_18((Function1) AFLambdaS362S0000000_9.get$arr$(568), 74));
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(OriginalSoundUploadService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(OriginalSoundUploadService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(OriginalSoundUploadService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
