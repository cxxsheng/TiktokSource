package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import X.C0LV4;
import X.C552440Lep;
import X.C556880Llz;
import com.bytedance.im.core.model.Message;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$removeMediaByMessage$1", f = "SharedAlbumDataController.kt", i = {0}, l = {99}, m = "invokeSuspend", n = {"request"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SharedAlbumDataController$removeMediaByMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDataController$removeMediaByMessage$1(Message message, Continuation<? super SharedAlbumDataController$removeMediaByMessage$1> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumDataController$removeMediaByMessage$1(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C556880Llz c556880Llz;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$1;
                c556880Llz = (C556880Llz) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c556880Llz = new C556880Llz(null, this.$message.getConversationShortId(), C552440Lep.LIZJ(this.$message), null);
            obj2 = SharedAlbumDataController.LIZ;
            this.L$0 = c556880Llz;
            this.L$1 = obj2;
            this.label = 1;
            obj2.getClass();
            obj = SharedAlbumDataController.LJIIIIZZ(c556880Llz, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        obj2.getClass();
        SharedAlbumDataController.LIZJ((C0LV4) obj, c556880Llz);
        return Unit.INSTANCE;
    }
}
