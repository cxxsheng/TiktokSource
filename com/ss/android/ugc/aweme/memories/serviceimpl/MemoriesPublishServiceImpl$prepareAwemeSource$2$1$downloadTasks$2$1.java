package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Memento> $existedSource;
    public final /* synthetic */ Memento $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1(Memento memento, List<Memento> list, Continuation<? super MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1> continuation) {
        super(2, continuation);
        this.$it = memento;
        this.$existedSource = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1(this.$it, this.$existedSource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            MemoriesDownloader memoriesDownloader = new MemoriesDownloader();
            Memento memento = this.$it;
            this.label = 1;
            obj = memoriesDownloader.LIZIZ(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str == null || StringsKt__StringsKt.isBlank(str) || !new File(str).exists()) {
            this.$existedSource.remove(this.$it);
        }
        this.$it.setDownloadedCacheFile(str);
        return Unit.INSTANCE;
    }
}
