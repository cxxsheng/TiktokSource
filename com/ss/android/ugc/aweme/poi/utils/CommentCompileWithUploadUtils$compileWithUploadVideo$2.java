package com.ss.android.ugc.aweme.poi.utils;

import X.C406000FpD;
import X.C415120G9j;
import X.C520480KMp;
import X.C520870KOc;
import X.C528980Ki5;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.bduploader.BDVideoUploader;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.utils.CommentCompileWithUploadUtils$compileWithUploadVideo$2", f = "CommentCompileWithUploadUtils.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes5.dex */
public final class CommentCompileWithUploadUtils$compileWithUploadVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, LifeVideoResponse, Unit> $callback;
    public final /* synthetic */ String $containerId;
    public final /* synthetic */ List<C520480KMp> $videoList;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentCompileWithUploadUtils$compileWithUploadVideo$2(Function2<? super Boolean, ? super LifeVideoResponse, Unit> function2, List<C520480KMp> list, String str, Continuation<? super CommentCompileWithUploadUtils$compileWithUploadVideo$2> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$videoList = list;
        this.$containerId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentCompileWithUploadUtils$compileWithUploadVideo$2(this.$callback, this.$videoList, this.$containerId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        final String str;
        Object objCreateFailure;
        BDVideoUploader bDVideoUploader;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ((UploadVideoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UploadVideoApi.class)).getUploadVideoToken(ProfileManager.VERSION).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(597), 30)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Continuation) safeContinuation, (Continuation<? super C528980Ki5>) 714), 82), new AConsumerS99S0100000_12((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 275), 82));
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        VideoToken videoToken = (VideoToken) orThrow;
        LifeVideoResponse lifeVideoResponse = null;
        if (videoToken == null) {
            this.$callback.invoke(Boxing.boxBoolean(false), null);
            return Unit.INSTANCE;
        }
        List<C520480KMp> list = this.$videoList;
        Function2<Boolean, LifeVideoResponse, Unit> function2 = this.$callback;
        final String str2 = this.$containerId;
        for (final C520480KMp c520480KMp : list) {
            String str3 = c520480KMp.LIZIZ;
            if (str3 != null && (str = c520480KMp.LIZ) != null) {
                C520870KOc.LIZIZ.put(str, new C406000FpD(jCurrentTimeMillis, 2));
                try {
                    objCreateFailure = new BDVideoUploader();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.com338", "gbdupl", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = lifeVideoResponse;
                }
                BDVideoUploader bDVideoUploader2 = (BDVideoUploader) objCreateFailure;
                if (bDVideoUploader2 == null) {
                    bDVideoUploader = lifeVideoResponse;
                } else {
                    bDVideoUploader2.setUploadDomain("vod.bytedanceapi.com");
                    bDVideoUploader2.setTopAccessKey(videoToken.getAccessKeyID());
                    bDVideoUploader2.setTopSecretKey(videoToken.getSecretKeyID());
                    bDVideoUploader2.setTopSessionToken(videoToken.getSessionToken());
                    bDVideoUploader2.setSpaceName(videoToken.getSpaceName());
                    CommentUploadUtils.LJIJJLI(bDVideoUploader2);
                    bDVideoUploader = bDVideoUploader2;
                }
                if (bDVideoUploader == 0) {
                    function2.invoke(Boxing.boxBoolean(false), lifeVideoResponse);
                    return Unit.INSTANCE;
                }
                bDVideoUploader.setListener(CommentUploadUtils.LJFF(jCurrentTimeMillis, c520480KMp, bDVideoUploader, str, str3, str2, MapsKt__MapsKt.emptyMap(), function2));
                CommentCompileUtils.LIZ(str, str3, str2, bDVideoUploader, new IAVProcessService.ICommentCompileListener() { // from class: X.0KNb
                    public int LIZ = -1;

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onGetFileInfo(IAVProcessService.VideoInfo videoInfo) {
                        IAVProcessService.ICommentCompileListener.DefaultImpls.onGetFileInfo(this, videoInfo);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onCompileProgress(float f) {
                        int i2 = (int) (f * 100);
                        if (i2 == this.LIZ) {
                            return;
                        }
                        this.LIZ = i2;
                        CommentUploadUtils.LJIILIIL(i2, "poiFileCompressProgress", str, str2, MapsKt__MapsKt.emptyMap());
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onCompileResult(boolean z, int i2, String str4, String str5, int i3, float f) {
                        if (z && str5 != null && str5.length() != 0) {
                            c520480KMp.LIZIZ = str5;
                        }
                    }
                });
                bDVideoUploader.start();
                CommentUploadUtils.LIZ(str, bDVideoUploader);
            }
            lifeVideoResponse = null;
        }
        return Unit.INSTANCE;
    }
}
