package com.ss.android.ugc.aweme.memories.utils;

import X.C1387320m63;
import X.C23659098s;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.MemoriesDownloaderExtKt$downloadMemories$deferred$1", f = "MemoriesDownloaderExt.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesDownloaderExtKt$downloadMemories$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1387320m63>, Object> {
    public final /* synthetic */ Memento $memento;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDownloaderExtKt$downloadMemories$deferred$1(Memento memento, Continuation<? super MemoriesDownloaderExtKt$downloadMemories$deferred$1> continuation) {
        super(2, continuation);
        this.$memento = memento;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesDownloaderExtKt$downloadMemories$deferred$1(this.$memento, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1387320m63> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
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
            Memento memento = this.$memento;
            this.label = 1;
            obj = memoriesDownloader.LIZIZ(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        Memento memento2 = this.$memento;
        if (memento2.getItemType() == 2) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZ = C23659098s.LIZ(Boxing.boxBoolean(z), Boxing.boxInt(1));
        Integer numBoxInt = Boxing.boxInt(2);
        if (objLIZ == null) {
            objLIZ = numBoxInt;
        }
        return new C1387320m63(memento2, str, ((Number) objLIZ).intValue());
    }
}
