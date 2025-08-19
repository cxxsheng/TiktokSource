package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import io.reactivex.disposables.CompositeDisposable;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1", f = "AIGCLoraUnifyToEditPageJumper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {210, 238, 250, 261, 271, 287}, m = "invokeSuspend", n = {"$this$launch", "savePath", "fileName", "dstPath", "localLoraImagePath", "dstPath", "prepareMusic", "dialog", "dialogJob", "dstPath", "prepareMusic"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCLoraUnifyToEditPageJumper$jump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompositeDisposable $disposable;
    public final /* synthetic */ long $startTime;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ AIGCLoraUnifyToEditPageJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraUnifyToEditPageJumper$jump$1(AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, long j, CompositeDisposable compositeDisposable, Continuation<? super AIGCLoraUnifyToEditPageJumper$jump$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraUnifyToEditPageJumper;
        this.$startTime = j;
        this.$disposable = compositeDisposable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraUnifyToEditPageJumper$jump$1 aIGCLoraUnifyToEditPageJumper$jump$1 = new AIGCLoraUnifyToEditPageJumper$jump$1(this.this$0, this.$startTime, this.$disposable, continuation);
        aIGCLoraUnifyToEditPageJumper$jump$1.L$0 = obj;
        return aIGCLoraUnifyToEditPageJumper$jump$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$1", f = "AIGCLoraUnifyToEditPageJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
        public final /* synthetic */ Job $dialogJob;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dialogJob = job;
            this.$dialog = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dialogJob, this.$dialog, continuation);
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
                Job.DefaultImpls.cancel$default(this.$dialogJob, (CancellationException) null, 1, (Object) null);
                InterfaceC679930Qey interfaceC679930Qey = this.$dialog.element;
                if (interfaceC679930Qey == null) {
                    return null;
                }
                interfaceC679930Qey.dismiss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$2", f = "AIGCLoraUnifyToEditPageJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
        public final /* synthetic */ Job $dialogJob;
        public int label;
        public final /* synthetic */ AIGCLoraUnifyToEditPageJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dialogJob = job;
            this.$dialog = objectRef;
            this.this$0 = aIGCLoraUnifyToEditPageJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$dialogJob, this.$dialog, this.this$0, continuation);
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
                return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.LIZLLL);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$3", f = "AIGCLoraUnifyToEditPageJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $dstPath;
        public final /* synthetic */ AVMusic $prepareMusic;
        public int label;
        public final /* synthetic */ AIGCLoraUnifyToEditPageJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, String str, AVMusic aVMusic, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = aIGCLoraUnifyToEditPageJumper;
            this.$dstPath = str;
            this.$prepareMusic = aVMusic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$dstPath, this.$prepareMusic, continuation);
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
                AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper = this.this$0;
                AIGCLoraUnifyToEditPageJumper.LIZ(aIGCLoraUnifyToEditPageJumper, aIGCLoraUnifyToEditPageJumper.LIZLLL, aIGCLoraUnifyToEditPageJumper.LJI, null, aIGCLoraUnifyToEditPageJumper.LJIILJJIL, this.$dstPath, aIGCLoraUnifyToEditPageJumper.LJII, aIGCLoraUnifyToEditPageJumper.LJIIIIZZ, aIGCLoraUnifyToEditPageJumper.LJIILLIIL, aIGCLoraUnifyToEditPageJumper.LJIIL, this.$prepareMusic);
                this.this$0.LIZIZ.LIZLLL.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$4", f = "AIGCLoraUnifyToEditPageJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AVMusic $prepareMusic;
        public int label;
        public final /* synthetic */ AIGCLoraUnifyToEditPageJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, AVMusic aVMusic, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = aIGCLoraUnifyToEditPageJumper;
            this.$prepareMusic = aVMusic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$prepareMusic, continuation);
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
                AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper = this.this$0;
                Context context = aIGCLoraUnifyToEditPageJumper.LIZLLL;
                String str = aIGCLoraUnifyToEditPageJumper.LJI;
                String str2 = aIGCLoraUnifyToEditPageJumper.LIZIZ.LIZJ;
                AIGCLoraUnifyToEditPageJumper.LIZ(aIGCLoraUnifyToEditPageJumper, context, str, str2, aIGCLoraUnifyToEditPageJumper.LJIILJJIL, str2, aIGCLoraUnifyToEditPageJumper.LJII, aIGCLoraUnifyToEditPageJumper.LJIIIIZZ, aIGCLoraUnifyToEditPageJumper.LJIILLIIL, aIGCLoraUnifyToEditPageJumper.LJIIL, this.$prepareMusic);
                this.this$0.LIZIZ.LIZLLL.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0263 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper$jump$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
