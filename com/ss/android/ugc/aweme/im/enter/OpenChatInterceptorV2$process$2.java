package com.ss.android.ugc.aweme.im.enter;

import X.C1727620uwv;
import X.C1740710vI2;
import X.C1835810xlQ;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.enter.OpenChatInterceptorV2$process$2", f = "EnterChatInterceptors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class OpenChatInterceptorV2$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1835810xlQ>, Object> {
    public final /* synthetic */ C1727620uwv $engine;
    public int label;
    public final /* synthetic */ OpenChatInterceptorV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenChatInterceptorV2$process$2(OpenChatInterceptorV2 openChatInterceptorV2, C1727620uwv c1727620uwv, Continuation<? super OpenChatInterceptorV2$process$2> continuation) {
        super(2, continuation);
        this.this$0 = openChatInterceptorV2;
        this.$engine = c1727620uwv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenChatInterceptorV2$process$2(this.this$0, this.$engine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1835810xlQ> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OpenChatInterceptorV2 openChatInterceptorV2 = this.this$0;
            Context contextLIZJ = openChatInterceptorV2.LIZ;
            Intent intentA4 = ChatRoomActivity.a4(contextLIZJ, openChatInterceptorV2.LIZIZ, this.$engine.LJ);
            if (intentA4 == null) {
                IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "innerStart intent is null", null);
                return null;
            }
            if (contextLIZJ == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLIZJ, intentA4);
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
