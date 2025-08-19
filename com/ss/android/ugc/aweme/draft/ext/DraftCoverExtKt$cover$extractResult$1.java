package com.ss.android.ugc.aweme.draft.ext;

import X.AbstractC425740Gfx;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$extractResult$1", f = "DraftCoverExt.kt", i = {0, 1}, l = {220, 80}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class DraftCoverExtKt$cover$extractResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ AbstractC425740Gfx $cover;
    public final /* synthetic */ String $defaultCover;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftCoverExtKt$cover$extractResult$1(AbstractC425740Gfx abstractC425740Gfx, String str, Continuation<? super DraftCoverExtKt$cover$extractResult$1> continuation) {
        super(2, continuation);
        this.$cover = abstractC425740Gfx;
        this.$defaultCover = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftCoverExtKt$cover$extractResult$1(this.$cover, this.$defaultCover, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Semaphore semaphore;
        AbstractC425740Gfx abstractC425740Gfx;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        semaphore = (Semaphore) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Boolean boolBoxBoolean = Boxing.boxBoolean(((Boolean) obj).booleanValue());
                            semaphore.release();
                            return boolBoxBoolean;
                        } catch (Throwable th) {
                            th = th;
                            semaphore.release();
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$2;
                abstractC425740Gfx = (AbstractC425740Gfx) this.L$1;
                semaphore = (Semaphore) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                semaphore = DraftCoverExtKt.LIZ;
                abstractC425740Gfx = this.$cover;
                str = this.$defaultCover;
                this.L$0 = semaphore;
                this.L$1 = abstractC425740Gfx;
                this.L$2 = str;
                this.label = 1;
                if (semaphore.acquire(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str2 = abstractC425740Gfx.LIZ;
            Intrinsics.checkNotNull(str);
            this.L$0 = semaphore;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            obj = DraftCoverExtKt.LIZJ(str2, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(((Boolean) obj).booleanValue());
            semaphore.release();
            return boolBoxBoolean2;
        } catch (Throwable th2) {
            th = th2;
            semaphore.release();
            throw th;
        }
    }
}
