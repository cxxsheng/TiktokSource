package com.ss.android.ugc.gamora.editor.cutvideo;

import X.C11HA;
import X.C2268221DjV;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$uploadExtractFrame$1$1", f = "AdvancedEditApiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AdvancedEditComponent$uploadExtractFrame$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ int $endTime;
    public final /* synthetic */ String $microAppId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedEditComponent$uploadExtractFrame$1$1(String str, String str2, int i, Continuation<? super AdvancedEditComponent$uploadExtractFrame$1$1> continuation) {
        super(2, continuation);
        this.$creationId = str;
        this.$microAppId = str2;
        this.$endTime = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedEditComponent$uploadExtractFrame$1$1(this.$creationId, this.$microAppId, this.$endTime, continuation);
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
            String str = this.$creationId;
            String str2 = this.$microAppId;
            int i = this.$endTime;
            KProperty<Object>[] kPropertyArr = AdvancedEditComponent.B;
            C2268221DjV.LIZ().LJLJLLL().LJJJJJL().LJFF(str, new C11HA(str2, false, false, 0L, i - 500, false, 78), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
