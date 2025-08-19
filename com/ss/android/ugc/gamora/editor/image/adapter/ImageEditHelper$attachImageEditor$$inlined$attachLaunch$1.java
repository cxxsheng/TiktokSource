package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C548980LYf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1", f = "ImageEditHelper.kt", i = {0}, l = {901}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ImageEditBean $imageBean$inlined;
    public final /* synthetic */ Function1 $onAttach$inlined;
    public final /* synthetic */ Object $owner$inlined;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;
    public final /* synthetic */ ImageEditHelper this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1(ImageEditHelper imageEditHelper, Continuation continuation, ImageEditHelper imageEditHelper2, Object obj, ImageEditBean imageEditBean, Function1 function1) {
        super(2, continuation);
        this.this$0$inline_fun = imageEditHelper;
        this.this$0 = imageEditHelper2;
        this.$owner$inlined = obj;
        this.$imageBean$inlined = imageEditBean;
        this.$onAttach$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$attachImageEditor$$inlined$attachLaunch$1(this.this$0$inline_fun, continuation, this.this$0, this.$owner$inlined, this.$imageBean$inlined, this.$onAttach$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            mutex = this.this$0$inline_fun.i;
            this.L$0 = mutex;
            this.label = 1;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            ImageEditHelper imageEditHelper = this.this$0;
            if (imageEditHelper.h != null) {
                z = false;
            }
            if (z) {
                Object obj2 = this.$owner$inlined;
                ImageEditBean imageEditBean = this.$imageBean$inlined;
                imageEditHelper.h = new C548980LYf(obj2, imageEditBean, imageEditBean.dCopy());
                this.$onAttach$inlined.invoke(this.this$0.LJFF());
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageEditor already attached to ");
            sb.append(this.$owner$inlined);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
