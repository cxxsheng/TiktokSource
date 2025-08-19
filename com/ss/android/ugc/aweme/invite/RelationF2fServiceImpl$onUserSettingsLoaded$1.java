package com.ss.android.ugc.aweme.invite;

import X.C1381380lwT;
import X.C1465205hf;
import X.C1465305hg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.invite.RelationF2fServiceImpl$onUserSettingsLoaded$1", f = "RelationF2fServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class RelationF2fServiceImpl$onUserSettingsLoaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PushSettings $settings;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationF2fServiceImpl$onUserSettingsLoaded$1(PushSettings pushSettings, Continuation<? super RelationF2fServiceImpl$onUserSettingsLoaded$1> continuation) {
        super(2, continuation);
        this.$settings = pushSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RelationF2fServiceImpl$onUserSettingsLoaded$1(this.$settings, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PushSettings settings = this.$settings;
            Intrinsics.checkNotNullParameter(settings, "settings");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shake_settings, onUserSettingsLoaded, shakeStatus=");
            sb.append(settings.LLZLLIL());
            sb.append(", shake24hStatus=");
            sb.append(settings.LLZLL());
            ALog.i("f2f_shake", StringBuilderCache.release(sb));
            Integer numLLZLLIL = settings.LLZLLIL();
            Integer numLLZLLIL2 = settings.LLZLLIL();
            boolean z2 = false;
            if (numLLZLLIL2 != null && numLLZLLIL2.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            C1465205hf c1465205hf = C1465205hf.LIZLLL;
            Integer numLIZIZ = c1465205hf.LIZIZ(AccountProxyService.userService().getCurUserId());
            c1465205hf.LIZLLL(settings.LLZLLIL(), AccountProxyService.userService().getCurUserId());
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (settings.LLZLL() == 1) {
                z2 = true;
            }
            c1465205hf.LIZJ(curUserId, z2);
            if (!Intrinsics.areEqual(numLLZLLIL, numLIZIZ) && (!z || C1381380lwT.LIZ())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shake_settings, onUserSettingsLoaded, notify shake toggle change, ");
                sb2.append(z);
                ALog.i("f2f_shake", StringBuilderCache.release(sb2));
                EventBusWrapper.post(new C1465305hg(z));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
