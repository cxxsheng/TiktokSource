package com.ss.android.ugc.aweme.openplatform.commonability;

import X.C544600LHj;
import X.C544620LHl;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.commonability.CommonAbilityManager$start$1", f = "CommonAbilityManager.kt", i = {0, 1}, l = {69, 79, 84}, m = "invokeSuspend", n = {"handler", "handler"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class CommonAbilityManager$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C544620LHl $abilityParam;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C544600LHj $request;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAbilityManager$start$1(C544620LHl c544620LHl, Context context, C544600LHj c544600LHj, Continuation<? super CommonAbilityManager$start$1> continuation) {
        super(2, continuation);
        this.$abilityParam = c544620LHl;
        this.$context = context;
        this.$request = c544600LHj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonAbilityManager$start$1(this.$abilityParam, this.$context, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.commonability.CommonAbilityManager$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
