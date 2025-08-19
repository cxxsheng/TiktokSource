package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415600GBf;
import X.InterfaceC415770GBw;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$preConnectUrl$2", f = "PreConnectService.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$preConnectUrl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC415770GBw $controller;
    public final /* synthetic */ IPreConnectModel.LaunchType $launchType;
    public final /* synthetic */ LifecycleOwner $owner;
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$preConnectUrl$2(IPreConnectModel.LaunchType launchType, PreConnectHandler preConnectHandler, LifecycleOwner lifecycleOwner, InterfaceC415770GBw interfaceC415770GBw, Continuation<? super PreConnectHandler$preConnectUrl$2> continuation) {
        super(2, continuation);
        this.$launchType = launchType;
        this.this$0 = preConnectHandler;
        this.$owner = lifecycleOwner;
        this.$controller = interfaceC415770GBw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$preConnectUrl$2(this.$launchType, this.this$0, this.$owner, this.$controller, continuation);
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
            LifecycleOwner lifecycleOwner = this.$owner;
            IPreConnectModel.LaunchType launchType2 = this.$launchType;
            InterfaceC415770GBw interfaceC415770GBw = this.$controller;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                PreConnectAbility preConnectAbility2 = PreConnectAbility.LIZ;
                Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                preConnectAbility2.getClass();
                arrayList.add(PreConnectAbility.LIZJ(lifecycle, str, launchType2, 0L, interfaceC415770GBw));
            }
            preConnectHandler.LIZLLL(new C415600GBf(arrayList));
        }
        return Unit.INSTANCE;
    }
}
