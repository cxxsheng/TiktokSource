package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C20969083g;
import Y.AConsumerS105S0100000_18;
import Y.AContinuationS304S0200000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS367S0200000_18;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public final class InfiniOriginFramesUploader {

    public interface InfiniFramesUploadApi {
        @FormUrlEncoded
        @POST("/aweme/v2/aweme/vframe/update/")
        Task<BaseResponse> uploadSlidesFrames(@Field("aweme_id") String str, @Field("aweme_type") String str2, @Field("slides_vframe") String str3);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    public final void LIZ(final Context context, final CreationData creationData, final AwemeDraft awemeDraft, final String str, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag OriginFramesUploader uploadFrames", false);
        if (!CreationReviewerExtKt.n0(creationData)) {
            if (!AsyncCompileController.LIZIZ(awemeDraft, creationData)) {
                ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(awemeDraft, creationData, 8));
            }
            UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag OriginFramesUploader uploadFrames no need upload", false);
        } else {
            final ArrayList arrayList = new ArrayList();
            Observable observableCreate = Observable.create(new AOSubscribeS367S0200000_18(this, creationData, 1));
            final AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(55);
            observableCreate.filter(new Predicate(aFLambdaS375S0000000_18) { // from class: X.0TUn
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS375S0000000_18, "function");
                    this.a = aFLambdaS375S0000000_18;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).flatMap(new AFunctionS451S0100000_18(new ALambdaS50S1300000_18(creationData, awemeDraft, str, context, 3), 4)).map(new AFunctionS451S0100000_18(AFLambdaS375S0000000_18.get$arr$(56), 4)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(arrayList, (ArrayList<C20969083g>) 132), 19), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(57), 19), new Action(arrayList, creationData, str, i, context, this, awemeDraft) { // from class: X.0TUm
                public final /* synthetic */ ArrayList<C20969083g> a;
                public final /* synthetic */ CreationData b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ InfiniOriginFramesUploader e;
                public final /* synthetic */ AwemeDraft f;

                {
                    this.e = this;
                    this.f = awemeDraft;
                }

                @Override // io.reactivex.functions.Action
                public final void run() {
                    Task<TContinuationResult> taskContinueWith;
                    int size = this.a.size();
                    List<InfiniPackData> packData = this.b.getEditorData().getPackData();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : packData) {
                        if (((InfiniPackData) obj).getSecurityData().getExtractFramesModel() != null) {
                            arrayList2.add(obj);
                        }
                    }
                    int size2 = arrayList2.size();
                    if (size != size2) {
                        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag size is different, post " + size + " expect " + size2 + ' ', true);
                    }
                    UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag post result", true);
                    String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ);
                    Task<BaseResponse> taskUploadSlidesFrames = ((InfiniOriginFramesUploader.InfiniFramesUploadApi) CreativeNetworkFactory.LIZ(strLIZIZ, InfiniOriginFramesUploader.InfiniFramesUploadApi.class, 1305, null)).uploadSlidesFrames(this.c, String.valueOf(this.d), GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, this.a));
                    if (taskUploadSlidesFrames != null && (taskContinueWith = taskUploadSlidesFrames.continueWith(new AContinuationS304S0200000_18(this.e, this.f, 1))) != 0) {
                        try {
                            taskContinueWith.waitForCompletion();
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.InfiniOriginFramesUploader$uploadSlidesFrames$disposable$7", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("slides_upload_task_tag failed interrupt:");
                            sb.append(e.getMessage());
                            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), true);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("failed on InfiniOriginFrameUploader with failed interrupt:");
                            sb2.append(e.getMessage());
                            UploadFrameMonitorHelper.LJIJ(17, StringBuilderCache.release(sb2), null, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
        }
    }
}
