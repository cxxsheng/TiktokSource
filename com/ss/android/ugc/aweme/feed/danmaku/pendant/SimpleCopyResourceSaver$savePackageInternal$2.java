package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527470Kfe;
import com.bytedance.common.utility.io.IOUtils;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.SimpleCopyResourceSaver$savePackageInternal$2", f = "SimpleCopyResourceSaver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SimpleCopyResourceSaver$savePackageInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RemoteResource $resource;
    public final /* synthetic */ File $tempFile;
    public int label;
    public final /* synthetic */ C527470Kfe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCopyResourceSaver$savePackageInternal$2(File file, C527470Kfe c527470Kfe, RemoteResource remoteResource, Continuation<? super SimpleCopyResourceSaver$savePackageInternal$2> continuation) {
        super(2, continuation);
        this.$tempFile = file;
        this.this$0 = c527470Kfe;
        this.$resource = remoteResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleCopyResourceSaver$savePackageInternal$2(this.$tempFile, this.this$0, this.$resource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String name = this.$tempFile.getName();
            File fileLIZ = this.this$0.LIZIZ.LIZ(this.$resource);
            if (!fileLIZ.exists()) {
                fileLIZ.mkdirs();
            }
            IOUtils.copyFile(this.$tempFile, new File(fileLIZ, name));
            getClass();
            AbstractResourceSaver.LIZJ(fileLIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
