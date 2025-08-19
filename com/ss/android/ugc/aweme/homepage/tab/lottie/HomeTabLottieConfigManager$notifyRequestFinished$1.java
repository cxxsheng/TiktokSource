package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C807102yo;
import X.InterfaceC415110G9i;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager$notifyRequestFinished$1", f = "HomeTabLottieConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class HomeTabLottieConfigManager$notifyRequestFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $event;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTabLottieConfigManager$notifyRequestFinished$1(int i, Continuation<? super HomeTabLottieConfigManager$notifyRequestFinished$1> continuation) {
        super(2, continuation);
        this.$event = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeTabLottieConfigManager$notifyRequestFinished$1(this.$event, continuation);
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
            if (HomeTabLottieConfigManager.LJI) {
                return Unit.INSTANCE;
            }
            int i = this.$event;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        HomeTabLottieConfigManager.LJI = true;
                    }
                } else {
                    HomeTabLottieConfigManager.LJ = true;
                }
            } else {
                HomeTabLottieConfigManager.LJFF = true;
            }
            if ((HomeTabLottieConfigManager.LJFF && HomeTabLottieConfigManager.LJ) || HomeTabLottieConfigManager.LJI) {
                Job job = HomeTabLottieConfigManager.LJII;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                Iterator<WeakReference<InterfaceC415110G9i>> it = HomeTabLottieConfigManager.LIZJ.iterator();
                while (it.hasNext()) {
                    InterfaceC415110G9i interfaceC415110G9i = it.next().get();
                    if (interfaceC415110G9i != null) {
                        C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
                        interfaceC415110G9i.LIZ();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
