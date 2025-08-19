package com.ss.android.ugc.aweme.feed.visual_speech.quick.action;

import X.C0LAX;
import X.C19VI;
import X.C21592119Vk;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$startSentenceForward$1", f = "VisualSpeechSentenceForwardAction.kt", i = {}, l = {217, 218}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VisualSpeechSentenceForwardAction$startSentenceForward$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C19VI $params;
    public final /* synthetic */ C21592119Vk $segment;
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ C0LAX this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechSentenceForwardAction$startSentenceForward$1(C0LAX c0lax, FragmentActivity fragmentActivity, Bitmap bitmap, View view, Context context, C19VI c19vi, C21592119Vk c21592119Vk, Continuation<? super VisualSpeechSentenceForwardAction$startSentenceForward$1> continuation) {
        super(2, continuation);
        this.this$0 = c0lax;
        this.$activity = fragmentActivity;
        this.$bitmap = bitmap;
        this.$view = view;
        this.$context = context;
        this.$params = c19vi;
        this.$segment = c21592119Vk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisualSpeechSentenceForwardAction$startSentenceForward$1(this.this$0, this.$activity, this.$bitmap, this.$view, this.$context, this.$params, this.$segment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objWithContext);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        } else {
            ResultKt.throwOnFailure(objWithContext);
            C0LAX c0lax = this.this$0;
            FragmentActivity fragmentActivity = this.$activity;
            Bitmap bitmap = this.$bitmap;
            this.label = 1;
            c0lax.getClass();
            objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new VisualSpeechSentenceForwardAction$saveBitmap$2(fragmentActivity, bitmap, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) objWithContext;
        if (str == null) {
            return Unit.INSTANCE;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$view, this.$context, this.$activity, str, this.$params, this.$segment, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$startSentenceForward$1$1", f = "VisualSpeechSentenceForwardAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$startSentenceForward$1$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $filePath;
        public final /* synthetic */ C19VI $params;
        public final /* synthetic */ C21592119Vk $segment;
        public final /* synthetic */ View $view;
        public int label;
        public final /* synthetic */ C0LAX this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0LAX c0lax, View view, Context context, FragmentActivity fragmentActivity, String str, C19VI c19vi, C21592119Vk c21592119Vk, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c0lax;
            this.$view = view;
            this.$context = context;
            this.$activity = fragmentActivity;
            this.$filePath = str;
            this.$params = c19vi;
            this.$segment = c21592119Vk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$view, this.$context, this.$activity, this.$filePath, this.$params, this.$segment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00de A[PHI: r18
          0x00de: PHI (r18v1 boolean) = (r18v4 boolean), (r18v0 boolean), (r18v7 boolean) binds: [B:23:0x00c6, B:25:0x00cc, B:27:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r18v5 */
        /* JADX WARN: Type inference failed for: r18v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r93) {
            /*
                Method dump skipped, instructions count: 703
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$startSentenceForward$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
