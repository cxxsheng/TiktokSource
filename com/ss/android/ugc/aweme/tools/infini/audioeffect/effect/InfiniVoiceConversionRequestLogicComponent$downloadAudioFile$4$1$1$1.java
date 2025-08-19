package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SF0;
import X.C0SF5;
import X.C0SJK;
import X.C2274291DtI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1$1$1", f = "InfiniVoiceConversionRequestLogicComponent.kt", i = {}, l = {592}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public final /* synthetic */ Pair<String, String> $it;
    public final /* synthetic */ List<String> $speakIds;
    public int label;
    public final /* synthetic */ InfiniVoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1$1$1(InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent, Pair<String, String> pair, List<String> list, Continuation<? super InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniVoiceConversionRequestLogicComponent;
        this.$it = pair;
        this.$speakIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1$1$1(this.this$0, this.$it, this.$speakIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = this.this$0;
            final String first = this.$it.getFirst();
            final String second = this.$it.getSecond();
            this.label = 1;
            infiniVoiceConversionRequestLogicComponent.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            String strLIZJ = C0SF5.LIZJ(first);
            if (FileUtils.LIZJ(strLIZJ)) {
                C0SF0.LIZJ.LIZ("downloadAudioFile from cache");
                Pair pair = new Pair(strLIZJ, second);
                Result.m1866constructorimpl(pair);
                safeContinuation.resumeWith(pair);
            } else {
                DownloadTask downloadTaskWith = BaseDownloader.with(C2274291DtI.LJ(infiniVoiceConversionRequestLogicComponent));
                downloadTaskWith.url(first);
                downloadTaskWith.ignoreDataVerify(true);
                C0SJK c0sjk = InfiniVoiceConversionRequestLogicComponent.f;
                String creationId = ((BaseShortVideoContext) infiniVoiceConversionRequestLogicComponent.e.getValue(infiniVoiceConversionRequestLogicComponent, InfiniVoiceConversionRequestLogicComponent.g[0])).getEditContextModel().getCreationId();
                c0sjk.getClass();
                downloadTaskWith.savePath(C0SJK.LIZ(creationId));
                downloadTaskWith.monitorScene("sami_voice_conversion");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin_vc_");
                sb.append(System.currentTimeMillis());
                downloadTaskWith.name(StringBuilderCache.release(sb));
                downloadTaskWith.retryCount(3);
                downloadTaskWith.needRetryDelay(true);
                downloadTaskWith.retryDelayTimeCalculator(new IRetryDelayTimeCalculator() { // from class: X.0zRe
                    @Override // com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator
                    public final long calculateRetryDelayTime(int i2, int i3) {
                        return 1000L;
                    }
                });
                downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0zSW
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        super.onProgress(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        String savePath;
                        super.onSuccessed(downloadInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        String name = null;
                        if (downloadInfo != null) {
                            savePath = downloadInfo.getSavePath();
                        } else {
                            savePath = null;
                        }
                        sb2.append(savePath);
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        }
                        sb2.append(name);
                        String strRelease = StringBuilderCache.release(sb2);
                        C0SF5.LIZLLL(first, second);
                        C0SF0 c0sf0 = C0SF0.LIZJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("downloadAudioFile onSuccessed:");
                        sb3.append(strRelease);
                        c0sf0.LIZ(StringBuilderCache.release(sb3));
                        C1901000zSZ.LIZJ(FileAdapterUtils.LJFF(strRelease), "download_file_length");
                        Continuation<Pair<String, String>> continuation = safeContinuation;
                        Pair pair2 = new Pair(strRelease, second);
                        Result.m1866constructorimpl(pair2);
                        continuation.resumeWith(pair2);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        int errorCode;
                        String errorMessage;
                        Integer numValueOf;
                        String errorMessage2;
                        super.onFailed(downloadInfo, baseException);
                        if (baseException != null) {
                            errorCode = baseException.getErrorCode();
                        } else {
                            errorCode = -11;
                        }
                        C1901000zSZ.LIZIZ(errorCode, "error_code");
                        if (baseException == null || (errorMessage = baseException.getErrorMessage()) == null) {
                            errorMessage = "download audio file failed";
                        }
                        C1901000zSZ.LIZLLL("error_msg", errorMessage);
                        C1901000zSZ.LIZIZ(8, "error_phase");
                        C0SF0 c0sf0 = C0SF0.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadAudioFile onFailed:");
                        if (baseException != null) {
                            numValueOf = Integer.valueOf(baseException.getErrorCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(' ');
                        if (baseException != null) {
                            errorMessage2 = baseException.getErrorMessage();
                        } else {
                            errorMessage2 = null;
                        }
                        sb2.append(errorMessage2);
                        c0sf0.LIZ(StringBuilderCache.release(sb2));
                        Continuation<Pair<String, String>> continuation = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                    }
                });
                downloadTaskWith.download();
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
