package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$jump$1", f = "AIGCUgcFusionToEditPageJumper.kt", i = {0, 1, 1, 1}, l = {175, 193, 203}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "prepareMusic", "creationId"}, s = {"L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToEditPageJumper$jump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompositeDisposable $disposable;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToEditPageJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToEditPageJumper$jump$1(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, CompositeDisposable compositeDisposable, Continuation<? super AIGCUgcFusionToEditPageJumper$jump$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToEditPageJumper;
        this.$disposable = compositeDisposable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToEditPageJumper$jump$1 aIGCUgcFusionToEditPageJumper$jump$1 = new AIGCUgcFusionToEditPageJumper$jump$1(this.this$0, this.$disposable, continuation);
        aIGCUgcFusionToEditPageJumper$jump$1.L$0 = obj;
        return aIGCUgcFusionToEditPageJumper$jump$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0182  */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$jump$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$jump$1$1", f = "AIGCUgcFusionToEditPageJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$jump$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<String> $creationId;
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ TEImageFactory.ImageInfo $imageInfo;
        public final /* synthetic */ String $localImageAbsolutePath;
        public final /* synthetic */ AVMusic $prepareMusic;
        public int label;
        public final /* synthetic */ AIGCUgcFusionToEditPageJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, String str, TEImageFactory.ImageInfo imageInfo, AVMusic aVMusic, Ref.ObjectRef<String> objectRef, Effect effect, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCUgcFusionToEditPageJumper;
            this.$localImageAbsolutePath = str;
            this.$imageInfo = imageInfo;
            this.$prepareMusic = aVMusic;
            this.$creationId = objectRef;
            this.$effect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$localImageAbsolutePath, this.$imageInfo, this.$prepareMusic, this.$creationId, this.$effect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x029c  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x02ae  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x02f3  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0332  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01e8  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0221  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 917
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper$jump$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
