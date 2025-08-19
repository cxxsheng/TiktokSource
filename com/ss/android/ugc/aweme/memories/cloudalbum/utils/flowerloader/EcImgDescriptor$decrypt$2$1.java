package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C501180JeL;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.EcImgDescriptor$decrypt$2$1", f = "EcImgDescriptor.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcImgDescriptor$decrypt$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $encryptFile;
    public final /* synthetic */ Job $imageLoadJob;
    public final /* synthetic */ CancellableContinuation<File> $it;
    public int label;
    public final /* synthetic */ EcImgDescriptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcImgDescriptor$decrypt$2$1(String str, CancellableContinuation<? super File> cancellableContinuation, EcImgDescriptor ecImgDescriptor, Job job, Continuation<? super EcImgDescriptor$decrypt$2$1> continuation) {
        super(2, continuation);
        this.$encryptFile = str;
        this.$it = cancellableContinuation;
        this.this$0 = ecImgDescriptor;
        this.$imageLoadJob = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcImgDescriptor$decrypt$2$1(this.$encryptFile, this.$it, this.this$0, this.$imageLoadJob, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.clo2.ut.flowerloader.EcImgDescriptor$decrypt$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            FlowerLoader.LIZ.getClass();
            sb.append(FlowerLoader.LIZIZ);
            sb.append(" decrypt file fail: ");
            sb.append(th.getMessage());
            C501180JeL.LIZIZ(StringBuilderCache.release(sb));
            Job job = this.$imageLoadJob;
            if (job == null || job.isActive()) {
                CancellableContinuation<File> cancellableContinuation = this.$it;
                Result.m1866constructorimpl(null);
                cancellableContinuation.resumeWith(null);
            }
        }
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!new File(this.$encryptFile).exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                FlowerLoader.LIZ.getClass();
                sb2.append(FlowerLoader.LIZIZ);
                sb2.append(" decrypt fail: file ");
                sb2.append(this.$encryptFile);
                sb2.append(" not exists");
                C501180JeL.LIZIZ(StringBuilderCache.release(sb2));
                CancellableContinuation<File> cancellableContinuation2 = this.$it;
                Result.m1866constructorimpl(null);
                cancellableContinuation2.resumeWith(null);
                return Unit.INSTANCE;
            }
            CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
            EcImgDescriptor ecImgDescriptor = this.this$0;
            String str = ecImgDescriptor.LIZIZ;
            String str2 = ecImgDescriptor.LIZJ;
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(new File(this.$encryptFile));
            final CancellableContinuation<File> cancellableContinuation3 = this.$it;
            Function1<File, Unit> function1 = new Function1<File, Unit>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.EcImgDescriptor$decrypt$2$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(File file) {
                    File file2 = file;
                    Intrinsics.checkNotNullParameter(file2, "file");
                    CancellableContinuation<File> cancellableContinuation4 = cancellableContinuation3;
                    Result.m1866constructorimpl(file2);
                    cancellableContinuation4.resumeWith(file2);
                    return Unit.INSTANCE;
                }
            };
            ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12((CancellableContinuation) this.$it, (CancellableContinuation<Object>) 538);
            this.label = 1;
            if (cloudAlbumInnerService.LJIILJJIL(str, str2, bytes, function1, aLambdaS896S0100000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
