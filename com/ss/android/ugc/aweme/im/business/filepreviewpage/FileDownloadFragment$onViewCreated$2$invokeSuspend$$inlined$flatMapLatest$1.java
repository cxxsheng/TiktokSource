package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.AbstractC525240Kc3;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1", f = "FileDownloadFragment.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super AbstractC525240Kc3>, FileDownloader.Downloader, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super AbstractC525240Kc3> flowCollector, FileDownloader.Downloader downloader, Continuation<? super Unit> continuation) {
        FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1 fileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1 = new FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1(continuation);
        fileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1.L$0 = flowCollector;
        fileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1.L$1 = downloader;
        return fileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            MutableStateFlow<AbstractC525240Kc3> mutableStateFlow = ((FileDownloader.Downloader) this.L$1).LIZIZ;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, mutableStateFlow, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
