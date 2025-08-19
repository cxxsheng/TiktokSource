package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C544310LGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$downloadTemplate$2$1", f = "ImageTemplateUtils.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ImageTemplateUtils$downloadTemplate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<String> $continuation;
    public final /* synthetic */ ResourceManager $mResourceManager;
    public final /* synthetic */ String $mediaId;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageTemplateUtils$downloadTemplate$2$1(ResourceManager resourceManager, String str, long j, CancellableContinuation<? super String> cancellableContinuation, Continuation<? super ImageTemplateUtils$downloadTemplate$2$1> continuation) {
        super(2, continuation);
        this.$mResourceManager = resourceManager;
        this.$mediaId = str;
        this.$startTime = j;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageTemplateUtils$downloadTemplate$2$1(this.$mResourceManager, this.$mediaId, this.$startTime, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String resourceFile;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ResourceManager resourceManager = this.$mResourceManager;
                String str = this.$mediaId;
                this.label = 1;
                resourceManager.getClass();
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                DavinciAPI.LIZ.LJ(str, new DAVResourceFetchCallback() { // from class: X.0UBA
                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onProgress(int i2) {
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onError(int i2) {
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<DAVResource> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(null);
                            cancellableContinuation.resumeWith(null);
                        }
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onSuccess(DAVResource dAVResource) {
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<DAVResource> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(dAVResource);
                            cancellableContinuation.resumeWith(dAVResource);
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            DAVResource dAVResource = (DAVResource) obj;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ImageTemplateUtils.LIZ.getClass();
            ImageTemplateUtils.LIZIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loadTemplateResource:downloadTemplate] end ======> mediaId = ");
            sb.append(this.$mediaId);
            sb.append(", cost:");
            sb.append(jCurrentTimeMillis - this.$startTime);
            ImageTemplateUtils.LJI(StringBuilderCache.release(sb));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.$startTime;
            String str2 = this.$mediaId;
            if (dAVResource == null) {
                z = false;
            }
            MobHelper.LJIILLIIL(jCurrentTimeMillis2, str2, this.$mResourceManager.LIZ, z);
            if (this.$continuation.isActive()) {
                CancellableContinuation<String> cancellableContinuation = this.$continuation;
                if (dAVResource != null) {
                    resourceFile = dAVResource.getResourceFile();
                } else {
                    resourceFile = null;
                }
                Result.m1866constructorimpl(resourceFile);
                cancellableContinuation.resumeWith(resourceFile);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.ImageTemplateUtils$downloadTemplate$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C544310LGg c544310LGg = C544310LGg.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[loadTemplateResource:downloadTemplate] failed ======> ");
            sb2.append(e.getMessage());
            c544310LGg.LJIILJJIL(StringBuilderCache.release(sb2));
            if (this.$continuation.isActive()) {
                CancellableContinuation<String> cancellableContinuation2 = this.$continuation;
                Result.m1866constructorimpl(null);
                cancellableContinuation2.resumeWith(null);
            }
        }
        return Unit.INSTANCE;
    }
}
