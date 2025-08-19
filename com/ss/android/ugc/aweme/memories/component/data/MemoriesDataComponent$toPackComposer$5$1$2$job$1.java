package com.ss.android.ugc.aweme.memories.component.data;

import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent$toPackComposer$5$1$2$job$1", f = "MemoriesDataComponent.kt", i = {}, l = {584}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesDataComponent$toPackComposer$5$1$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends ImageUrlStruct>>, Object> {
    public final /* synthetic */ Memento $memento;
    public final /* synthetic */ ImageUrlStruct $struct;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDataComponent$toPackComposer$5$1$2$job$1(Memento memento, ImageUrlStruct imageUrlStruct, Continuation<? super MemoriesDataComponent$toPackComposer$5$1$2$job$1> continuation) {
        super(2, continuation);
        this.$memento = memento;
        this.$struct = imageUrlStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesDataComponent$toPackComposer$5$1$2$job$1(this.$memento, this.$struct, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends ImageUrlStruct>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, ImageUrlStruct>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, ImageUrlStruct>> continuation) {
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
            Memento memento = this.$memento;
            this.label = 1;
            obj = memoriesDownloader.LIZIZ(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return TuplesKt.to(obj, this.$struct);
    }
}
