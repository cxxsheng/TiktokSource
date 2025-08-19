package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQH;
import X.C529510Kiw;
import X.C529760KjL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.MemoryStorageModelsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SignArchiveResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2", f = "MemoryManagerImpl.kt", i = {0, 0, 1}, l = {389, 396, 415}, m = "invokeSuspend", n = {"convShortIdStr", "startTime", "response"}, s = {"L$0", "J$0", "L$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$updateCustomArchive$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ String $convId;
    public final /* synthetic */ long $convShortId;
    public final /* synthetic */ boolean $enable;
    public final /* synthetic */ long $userId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$updateCustomArchive$2(long j, boolean z, String str, MemoryManagerImpl memoryManagerImpl, String str2, long j2, Continuation<? super MemoryManagerImpl$updateCustomArchive$2> continuation) {
        super(2, continuation);
        this.$convShortId = j;
        this.$enable = z;
        this.$content = str;
        this.this$0 = memoryManagerImpl;
        this.$convId = str2;
        this.$userId = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$updateCustomArchive$2(this.$convShortId, this.$enable, this.$content, this.this$0, this.$convId, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Integer, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2$2", f = "MemoryManagerImpl.kt", i = {}, l = {416, 418}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $content;
        public final /* synthetic */ long $convShortId;
        public final /* synthetic */ String $convShortIdStr;
        public final /* synthetic */ boolean $enable;
        public final /* synthetic */ long $userId;
        public int label;
        public final /* synthetic */ MemoryManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MemoryManagerImpl memoryManagerImpl, String str, long j, boolean z, String str2, long j2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = memoryManagerImpl;
            this.$convShortIdStr = str;
            this.$userId = j;
            this.$enable = z;
            this.$content = str2;
            this.$convShortId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$convShortIdStr, this.$userId, this.$enable, this.$content, this.$convShortId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLJ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objLJ);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLJ);
            } else {
                ResultKt.throwOnFailure(objLJ);
                MemoryStorageHelper memoryStorageHelper = this.this$0.LIZ;
                String str = this.$convShortIdStr;
                this.label = 1;
                objLJ = memoryStorageHelper.LJ(str, true, true, this);
                if (objLJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C529510Kiw c529510Kiw = (C529510Kiw) objLJ;
            if (c529510Kiw != null) {
                long j = this.$userId;
                boolean z = this.$enable;
                String str2 = this.$content;
                MemoryManagerImpl memoryManagerImpl = this.this$0;
                String str3 = this.$convShortIdStr;
                long j2 = this.$convShortId;
                MemoryStorageModelsKt.LJ(c529510Kiw, String.valueOf(j), z, C529760KjL.LIZIZ(), str2, null);
                C0KQH c0kqh = new C0KQH(j2);
                this.label = 2;
                if (memoryManagerImpl.LJFF(str3, c529510Kiw, c0kqh, true, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2$1", f = "MemoryManagerImpl.kt", i = {}, l = {398, 400}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $content;
        public final /* synthetic */ String $convId;
        public final /* synthetic */ long $convShortId;
        public final /* synthetic */ String $convShortIdStr;
        public final /* synthetic */ boolean $enable;
        public final /* synthetic */ SignArchiveResponse $response;
        public final /* synthetic */ long $userId;
        public int label;
        public final /* synthetic */ MemoryManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, MemoryManagerImpl memoryManagerImpl, String str2, long j, boolean z, String str3, SignArchiveResponse signArchiveResponse, long j2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$convId = str;
            this.this$0 = memoryManagerImpl;
            this.$convShortIdStr = str2;
            this.$userId = j;
            this.$enable = z;
            this.$content = str3;
            this.$response = signArchiveResponse;
            this.$convShortId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$convId, this.this$0, this.$convShortIdStr, this.$userId, this.$enable, this.$content, this.$response, this.$convShortId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLJ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objLJ);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLJ);
            } else {
                ResultKt.throwOnFailure(objLJ);
                IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCustomArchive success, convId=");
                sb.append(this.$convId);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                MemoryStorageHelper memoryStorageHelper = this.this$0.LIZ;
                String str = this.$convShortIdStr;
                this.label = 1;
                objLJ = memoryStorageHelper.LJ(str, true, true, this);
                if (objLJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C529510Kiw c529510Kiw = (C529510Kiw) objLJ;
            if (c529510Kiw != null) {
                long j = this.$userId;
                boolean z = this.$enable;
                String str2 = this.$content;
                SignArchiveResponse signArchiveResponse = this.$response;
                MemoryManagerImpl memoryManagerImpl = this.this$0;
                String str3 = this.$convShortIdStr;
                long j2 = this.$convShortId;
                MemoryStorageModelsKt.LJ(c529510Kiw, String.valueOf(j), z, C529760KjL.LIZIZ(), str2, signArchiveResponse.LJJLIIIJLJLI());
                C0KQH c0kqh = new C0KQH(j2);
                this.label = 2;
                if (memoryManagerImpl.LJFF(str3, c529510Kiw, c0kqh, true, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00be A[Catch: Exception -> 0x0103, CancellationException -> 0x0117, TryCatch #2 {CancellationException -> 0x0117, Exception -> 0x0103, blocks: (B:34:0x00e7, B:35:0x00ea, B:27:0x009e, B:28:0x00a1, B:30:0x00be, B:37:0x00f7, B:24:0x0077), top: B:45:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7 A[Catch: Exception -> 0x0103, CancellationException -> 0x0117, TryCatch #2 {CancellationException -> 0x0117, Exception -> 0x0103, blocks: (B:34:0x00e7, B:35:0x00ea, B:27:0x009e, B:28:0x00a1, B:30:0x00be, B:37:0x00f7, B:24:0x0077), top: B:45:0x0014 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$updateCustomArchive$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
