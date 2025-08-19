package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex;

import X.C1740300vHN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageVM$dataObserver$1$1", f = "CloneXPageVM.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CloneXPageVM$dataObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Emoji> $allEmojis;
    public int label;
    public final /* synthetic */ C1740300vHN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloneXPageVM$dataObserver$1$1(C1740300vHN c1740300vHN, List<? extends Emoji> list, Continuation<? super CloneXPageVM$dataObserver$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c1740300vHN;
        this.$allEmojis = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloneXPageVM$dataObserver$1$1(this.this$0, this.$allEmojis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                IMLog.LIZIZ("CloneXPageVM", "delayUpdateJob  execute");
                this.this$0.LJIIZILJ(this.$allEmojis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.clo4.CloneXPageVM$dataObserver$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("CloneXPageVM", "delayUpdateJob be canceled", e);
            }
            this.this$0.LJIILIIL = null;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.LJIILIIL = null;
            throw th;
        }
    }
}
