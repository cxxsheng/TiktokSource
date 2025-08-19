package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1", f = "AIGCLoraSyncJumper.kt", i = {1, 1, 1, 1}, l = {138, 164, 181, 196}, m = "invokeSuspend", n = {"savePath", "fileName", "dialog", "dialogJob"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class AIGCLoraSyncJumper$jump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $startTime;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ AIGCLoraSyncJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraSyncJumper$jump$1(AIGCLoraSyncJumper aIGCLoraSyncJumper, long j, Continuation<? super AIGCLoraSyncJumper$jump$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraSyncJumper;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraSyncJumper$jump$1 aIGCLoraSyncJumper$jump$1 = new AIGCLoraSyncJumper$jump$1(this.this$0, this.$startTime, continuation);
        aIGCLoraSyncJumper$jump$1.L$0 = obj;
        return aIGCLoraSyncJumper$jump$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$3", f = "AIGCLoraSyncJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
        public final /* synthetic */ Job $dialogJob;
        public int label;
        public final /* synthetic */ AIGCLoraSyncJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraSyncJumper aIGCLoraSyncJumper, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$dialogJob = job;
            this.$dialog = objectRef;
            this.this$0 = aIGCLoraSyncJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$dialogJob, this.$dialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Job.DefaultImpls.cancel$default(this.$dialogJob, (CancellationException) null, 1, (Object) null);
                InterfaceC679930Qey interfaceC679930Qey = this.$dialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.LIZJ);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$1", f = "AIGCLoraSyncJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $fileName;
        public final /* synthetic */ String $savePath;
        public int label;
        public final /* synthetic */ AIGCLoraSyncJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCLoraSyncJumper aIGCLoraSyncJumper, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCLoraSyncJumper;
            this.$savePath = str;
            this.$fileName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$savePath, this.$fileName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AIGCLoraSyncJumper aIGCLoraSyncJumper = this.this$0;
                Context context = aIGCLoraSyncJumper.LIZJ;
                String str2 = aIGCLoraSyncJumper.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.$savePath);
                sb.append(this.$fileName);
                String strRelease = StringBuilderCache.release(sb);
                AIGCLoraSyncJumper aIGCLoraSyncJumper2 = this.this$0;
                String str3 = aIGCLoraSyncJumper2.LJ;
                Effect effect = aIGCLoraSyncJumper2.LJFF;
                ShortVideoContext shortVideoContext = aIGCLoraSyncJumper2.LIZLLL;
                if (shortVideoContext == null || (str = shortVideoContext.m5) == null) {
                    str = "";
                }
                aIGCLoraSyncJumper.LIZ(context, effect, str2, strRelease, str3, str);
                this.this$0.LIZIZ.LIZLLL.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$2", f = "AIGCLoraSyncJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
        public final /* synthetic */ Job $dialogJob;
        public final /* synthetic */ String $fileName;
        public final /* synthetic */ String $savePath;
        public int label;
        public final /* synthetic */ AIGCLoraSyncJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraSyncJumper aIGCLoraSyncJumper, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dialogJob = job;
            this.$dialog = objectRef;
            this.this$0 = aIGCLoraSyncJumper;
            this.$savePath = str;
            this.$fileName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$dialogJob, this.$dialog, this.this$0, this.$savePath, this.$fileName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Job.DefaultImpls.cancel$default(this.$dialogJob, (CancellationException) null, 1, (Object) null);
                InterfaceC679930Qey interfaceC679930Qey = this.$dialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                AIGCLoraSyncJumper aIGCLoraSyncJumper = this.this$0;
                Context context = aIGCLoraSyncJumper.LIZJ;
                String str2 = aIGCLoraSyncJumper.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.$savePath);
                sb.append(this.$fileName);
                String strRelease = StringBuilderCache.release(sb);
                AIGCLoraSyncJumper aIGCLoraSyncJumper2 = this.this$0;
                String str3 = aIGCLoraSyncJumper2.LJ;
                Effect effect = aIGCLoraSyncJumper2.LJFF;
                ShortVideoContext shortVideoContext = aIGCLoraSyncJumper2.LIZLLL;
                if (shortVideoContext == null || (str = shortVideoContext.m5) == null) {
                    str = "";
                }
                aIGCLoraSyncJumper.LIZ(context, effect, str2, strRelease, str3, str);
                this.this$0.LIZIZ.LIZLLL.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0169  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper$jump$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
