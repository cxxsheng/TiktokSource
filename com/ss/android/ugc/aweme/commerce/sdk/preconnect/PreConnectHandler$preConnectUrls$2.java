package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrls$2", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$preConnectUrls$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<String> $urls;
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$preConnectUrls$2(Set<String> set, PreConnectHandler preConnectHandler, Continuation<? super PreConnectHandler$preConnectUrls$2> continuation) {
        super(2, continuation);
        this.$urls = set;
        this.this$0 = preConnectHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$preConnectUrls$2(this.$urls, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preConnectUrls size:");
            sb.append(this.$urls.size());
            PreConnectServiceKt.LIZ(StringBuilderCache.release(sb));
            Set<String> set = this.$urls;
            PreConnectHandler preConnectHandler = this.this$0;
            for (String str : set) {
                preConnectHandler.getClass();
                try {
                    TTNetInit.preconnectUrl(str);
                    PreConnectServiceKt.LIZ("preconnectUrl success url:" + str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pre15.pre57", "pre1con9ur", "java/lang/Throwable", ProfileManager.VERSION);
                    PreConnectServiceKt.LIZ("preconnectUrl fail url:" + str + " e:" + th.getMessage());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
