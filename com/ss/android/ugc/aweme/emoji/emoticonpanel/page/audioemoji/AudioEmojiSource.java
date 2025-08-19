package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji;

import X.AbstractC1740950vIQ;
import X.AbstractC1741360vJ5;
import X.C0LTS;
import X.C1742270vKY;
import X.C1742290vKa;
import X.C374270Ef8;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class AudioEmojiSource extends AbstractC1740950vIQ {
    public static final MutableStateFlow<C374270Ef8> LJFF = StateFlowKt.MutableStateFlow(new C374270Ef8(false));
    public static final String LJI = "AUDIO_EMOJI_CACHE_";
    public final CopyOnWriteArrayList<AudioEmoji> LIZJ;
    public final Job LIZLLL;
    public boolean LJ;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "AUDIO_EMOJI";
    }

    @Override // X.AbstractC1740950vIQ
    public final List<Emoji> LIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1740950vIQ
    public final void LIZLLL() {
        this.LIZIZ = null;
        this.LIZJ.clear();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource$1", f = "AudioEmojiSource.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioEmojiSource.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource$1$1", f = "AudioEmojiSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02361 extends SuspendLambda implements Function2<C374270Ef8, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ AudioEmojiSource this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02361(AudioEmojiSource audioEmojiSource, Continuation<? super C02361> continuation) {
                super(2, continuation);
                this.this$0 = audioEmojiSource;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02361 c02361 = new C02361(this.this$0, continuation);
                c02361.L$0 = obj;
                return c02361;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C374270Ef8 c374270Ef8, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c374270Ef8, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (((C374270Ef8) this.L$0).LIZ) {
                        AudioEmojiSource audioEmojiSource = this.this$0;
                        if (!audioEmojiSource.LJ) {
                            audioEmojiSource.LJI(C0LTS.LIZ);
                        }
                    }
                    this.this$0.LJ = false;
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
                MutableStateFlow<C374270Ef8> mutableStateFlow = AudioEmojiSource.LJFF;
                Flow flowOnEach = FlowKt.onEach(AudioEmojiSource.LJFF, new C02361(AudioEmojiSource.this, null));
                this.label = 1;
                if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioEmojiSource(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LJ = true;
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJFF(C1742290vKa reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
            IMLog.i("EmoticonSourceManager", "语音表情面板destroy");
            this.LIZJ.clear();
            Job job = this.LIZLLL;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        Intrinsics.areEqual(reason, C1742270vKY.LIZ);
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJI(AbstractC1741360vJ5 fetchReason) {
        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
        if (this.LIZJ.isEmpty()) {
            IMLog.i("EmoticonSourceManager", "尝试读取语音表情数据");
            Task taskCallInBackground = Task.callInBackground(new ACallableS421S0100000_34(this, 5));
            Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
            Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new AContinuationS679S0100000_34(this, 7), Task.UI_THREAD_EXECUTOR), "continueWith(...)");
        }
    }
}
