package com.ss.android.ugc.aweme.ml.video.channel.utils;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.threads.ThreadCore;
import com.bytedance.common.jato.threads.ThreadInfo;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.YieldKt;

/* loaded from: classes45.dex */
public final class ScrollStateTracker extends RecyclerView.OnScrollListener {
    public static int b;
    public static Job d;
    public static final ScrollStateTracker a = new ScrollStateTracker();
    public static Function1<? super Continuation<? super Unit>, ? extends Object> c = new ScrollStateTracker$onIdleCallback$1(null);
    public static final CoroutineDispatcher e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().limitedParallelism(1);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$1", f = "ScrollStateTracker.kt", i = {}, l = {29, 30}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (YieldKt.yield(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ScrollStateTracker.a.getClass();
            Function1<? super Continuation<? super Unit>, ? extends Object> function1 = ScrollStateTracker.c;
            this.label = 2;
            if (function1.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$2", f = "ScrollStateTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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
                ScrollStateTracker scrollStateTracker = ScrollStateTracker.a;
                AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(443);
                scrollStateTracker.getClass();
                ScrollStateTracker.LLJJIJIL(aFLambdaS356S0000000_4);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$3", f = "ScrollStateTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.utils.ScrollStateTracker$onScrollStateChanged$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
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
                ScrollStateTracker scrollStateTracker = ScrollStateTracker.a;
                AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(444);
                scrollStateTracker.getClass();
                ScrollStateTracker.LLJJIJIL(aFLambdaS356S0000000_4);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static void LLJJIJIL(Function1 function1) {
        ThreadInfo[] allThreadInfo = ThreadCore.getAllThreadInfo(false);
        if (allThreadInfo != null) {
            ArrayList arrayList = new ArrayList();
            for (ThreadInfo threadInfo : allThreadInfo) {
                String threadName = threadInfo.getThreadName();
                if (threadName != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = threadName.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = "FrescoDecodeExecutor".toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null)) {
                        arrayList.add(threadInfo);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                function1.invoke(Integer.valueOf(((ThreadInfo) it.next()).getTid()));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        Job jobLaunch$default;
        LifecycleOwner lifecycleOwner2;
        LifecycleCoroutineScope lifecycleScope2;
        LifecycleCoroutineScope lifecycleScope3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            Job job = d;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LifecycleOwner lifecycleOwner3 = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner3 == null || (lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3)) == null) {
                jobLaunch$default = null;
            } else {
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope3, null, null, new AnonymousClass1(null), 3, null);
            }
            d = jobLaunch$default;
            if (IPadUIService.LIZ.getInstance().LJI().LIZIZ() && (lifecycleOwner2 = ViewTreeLifecycleOwner.get(recyclerView)) != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, e, null, new AnonymousClass2(null), 2, null);
            }
        } else if (b == 0) {
            System.currentTimeMillis();
            Job job2 = d;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            if (IPadUIService.LIZ.getInstance().LJI().LIZIZ() && (lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView)) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, e, null, new AnonymousClass3(null), 2, null);
            }
        }
        b = i;
    }
}
