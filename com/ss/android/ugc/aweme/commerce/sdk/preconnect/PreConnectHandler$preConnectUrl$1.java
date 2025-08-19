package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415600GBf;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrl$1", f = "PreConnectService.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$preConnectUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ IPreConnectModel.LaunchType $launchType;
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$preConnectUrl$1(IPreConnectModel.LaunchType launchType, PreConnectHandler preConnectHandler, long j, Continuation<? super PreConnectHandler$preConnectUrl$1> continuation) {
        super(2, continuation);
        this.$launchType = launchType;
        this.this$0 = preConnectHandler;
        this.$duration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$preConnectUrl$1(this.$launchType, this.this$0, this.$duration, continuation);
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
            PreConnectAbility preConnectAbility = PreConnectAbility.LIZ;
            IPreConnectModel.LaunchType launchType = this.$launchType;
            this.label = 1;
            obj = preConnectAbility.LIZLLL(launchType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String[] strArr = (String[]) obj;
        if (strArr.length != 0) {
            PreConnectHandler preConnectHandler = this.this$0;
            IPreConnectModel.LaunchType launchType2 = this.$launchType;
            long j = this.$duration;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                PreConnectAbility.LIZ.getClass();
                arrayList.add(PreConnectAbility.LIZJ(null, str, launchType2, j, null));
            }
            preConnectHandler.LIZLLL(new C415600GBf(arrayList));
        }
        return Unit.INSTANCE;
    }
}
