package com.ss.android.ugc.aweme.ai.lynx;

import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ai.lynx.AiInputLynxCard$initEnv$2", f = "AiInputLynxCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiInputLynxCard$initEnv$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ AiInputLynxCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputLynxCard$initEnv$2(AiInputLynxCard aiInputLynxCard, Continuation<? super AiInputLynxCard$initEnv$2> continuation) {
        super(2, continuation);
        this.this$0 = aiInputLynxCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiInputLynxCard$initEnv$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Log.i("InputLynxCard", "initEnv start");
            try {
                if (BulletSdk.INSTANCE.isDefaultBidReady()) {
                    return Boxing.boxBoolean(true);
                }
                AnnieX.INSTANCE.ensureLynxInitialized(this.this$0.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initEnv end, time=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Log.i("InputLynxCard", StringBuilderCache.release(sb));
                return Boxing.boxBoolean(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.ly.AiInputLynxCard$initEnv$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("InputLynxCard", "initEnv failed", th);
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
