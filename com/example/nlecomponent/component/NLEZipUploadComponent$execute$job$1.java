package com.example.nlecomponent.component;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.nlecomponent.component.NLEZipUploadComponent$execute$job$1", f = "NLEZipUploadComponent.kt", i = {0, 1}, l = {69, 79, 93}, m = "invokeSuspend", n = {"getTokenStartTime", "uploadStartTime"}, s = {"J$0", "J$0"})
/* loaded from: classes40.dex */
public final class NLEZipUploadComponent$execute$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bitmapZipPath;
    public final /* synthetic */ HashMap<String, Object> $input;
    public final /* synthetic */ Ref.ObjectRef<HashMap<String, Object>> $result;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ NLEZipUploadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEZipUploadComponent$execute$job$1(NLEZipUploadComponent nLEZipUploadComponent, String str, HashMap<String, Object> map, Ref.ObjectRef<HashMap<String, Object>> objectRef, Continuation<? super NLEZipUploadComponent$execute$job$1> continuation) {
        super(2, continuation);
        this.this$0 = nLEZipUploadComponent;
        this.$bitmapZipPath = str;
        this.$input = map;
        this.$result = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NLEZipUploadComponent$execute$job$1(this.this$0, this.$bitmapZipPath, this.$input, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.nlecomponent.component.NLEZipUploadComponent$execute$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
