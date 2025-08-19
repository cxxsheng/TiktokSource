package com.bytedance.kmp.live.room.message;

import X.C0GAZ;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.protobuf.ProtoBuf;

@DebugMetadata(c = "com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate$kmpMessageListener$1$1", f = "KmpMessageCenter.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class KmpMessageListenerDelegate$kmpMessageListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $method;
    public final /* synthetic */ byte[] $rawData;
    public int label;
    public final /* synthetic */ KmpMessageListenerDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmpMessageListenerDelegate$kmpMessageListener$1$1(KmpMessageListenerDelegate kmpMessageListenerDelegate, byte[] bArr, String str, Continuation<? super KmpMessageListenerDelegate$kmpMessageListener$1$1> continuation) {
        super(2, continuation);
        this.this$0 = kmpMessageListenerDelegate;
        this.$rawData = bArr;
        this.$method = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KmpMessageListenerDelegate$kmpMessageListener$1$1(this.this$0, this.$rawData, this.$method, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate$kmpMessageListener$1$1$1", f = "KmpMessageCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate$kmpMessageListener$1$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Object $decoded;
        public final /* synthetic */ String $method;
        public int label;
        public final /* synthetic */ KmpMessageListenerDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KmpMessageListenerDelegate kmpMessageListenerDelegate, String str, Object obj, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = kmpMessageListenerDelegate;
            this.$method = str;
            this.$decoded = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$method, this.$decoded, continuation);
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
                LinkedHashSet<C0GAZ> linkedHashSet = this.this$0.LIZLLL;
                String str = this.$method;
                Object obj2 = this.$decoded;
                Iterator<C0GAZ> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().c71(obj2, str);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            ProtoBuf.Default r2 = ProtoBuf.Default;
            Object objDecodeFromByteArray = r2.decodeFromByteArray(SerializersKt.serializer(r2.getSerializersModule(), this.this$0.LIZIZ), this.$rawData);
            if (objDecodeFromByteArray != null) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$method, objDecodeFromByteArray, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
