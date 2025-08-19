package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C0HQ1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.UnzipResourceSaver$savePackageInternal$2", f = "UnzipResourceSaver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class UnzipResourceSaver$savePackageInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RemoteResource $resource;
    public final /* synthetic */ File $tempFile;
    public int label;
    public final /* synthetic */ UnzipResourceSaver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnzipResourceSaver$savePackageInternal$2(UnzipResourceSaver unzipResourceSaver, RemoteResource remoteResource, File file, Continuation<? super UnzipResourceSaver$savePackageInternal$2> continuation) {
        super(2, continuation);
        this.this$0 = unzipResourceSaver;
        this.$resource = remoteResource;
        this.$tempFile = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnzipResourceSaver$savePackageInternal$2(this.this$0, this.$resource, this.$tempFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            File fileLIZ = this.this$0.LIZIZ.LIZ(this.$resource);
            if (!fileLIZ.exists()) {
                fileLIZ.mkdirs();
            }
            try {
                AhaUtil.Companion.getClass();
                C0HQ1.LIZIZ(this.$tempFile, fileLIZ);
                this.this$0.getClass();
                AbstractResourceSaver.LIZJ(fileLIZ);
                return Unit.INSTANCE;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.pen1.UnzipResourceSaver$savePackageInternal$2", "invokeSuspend", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
