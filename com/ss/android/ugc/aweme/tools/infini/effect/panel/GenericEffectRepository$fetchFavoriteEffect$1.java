package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C0G9Z;
import X.C2268221DjV;
import X.C414790G8c;
import com.ss.android.ugc.aweme.inspire.model.CollectScene;
import com.ss.android.ugc.aweme.sticker.repository.api.Error;
import com.ss.android.ugc.aweme.sticker.repository.api.Success;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.panel.GenericEffectRepository$fetchFavoriteEffect$1", f = "GenericEffectRepository.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class GenericEffectRepository$fetchFavoriteEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ long $cursor;
    public int label;
    public final /* synthetic */ C414790G8c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectRepository$fetchFavoriteEffect$1(long j, int i, String str, C414790G8c c414790G8c, Continuation<? super GenericEffectRepository$fetchFavoriteEffect$1> continuation) {
        super(2, continuation);
        this.$cursor = j;
        this.$count = i;
        this.$creationId = str;
        this.this$0 = c414790G8c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericEffectRepository$fetchFavoriteEffect$1(this.$cursor, this.$count, this.$creationId, this.this$0, continuation);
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
            C0G9Z c0g9zLJJIJIIJIL = C2268221DjV.LIZ().LJJIJIIJIL();
            long j = this.$cursor;
            int i2 = this.$count;
            CollectScene collectScene = CollectScene.EDIT_TEMPLATE_COLLECT_TAB;
            String str = this.$creationId;
            String strInvoke = this.this$0.LJ.invoke();
            this.label = 1;
            obj = c0g9zLJJIJIIJIL.getCollectedList(j, i2, collectScene, str, strInvoke, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            this.this$0.LJIIIZ.onNext(new Success(0, 0, obj, null));
        } else {
            this.this$0.LJIIIZ.onNext(new Error(0, null, new Exception("favorite response error")));
        }
        return Unit.INSTANCE;
    }
}
