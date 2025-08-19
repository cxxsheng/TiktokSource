package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover;

import X.AbstractC2204171B8i;
import X.C0LRO;
import X.C1B0L;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheCardPlayExperiment;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class LazyMoveCoverToQuickPresenter extends AbstractC2204171B8i {
    public View a;
    public boolean b;
    public Job c;

    public final void LIZ() {
        if (this.b) {
            return;
        }
        this.b = true;
        View rootView = getRootView();
        if (rootView != null) {
            ViewParent parent = rootView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, rootView);
            View view = this.a;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view = null;
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sm_);
            if (viewGroup != null) {
                viewGroup.addView(rootView);
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover.LazyMoveCoverToQuickPresenter$onCardViewCreated$1", f = "LazyMoveCoverToQuickPresenter.kt", i = {}, l = {MotionEventCompat.AXIS_BRAKE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover.LazyMoveCoverToQuickPresenter$onCardViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyMoveCoverToQuickPresenter.this.new AnonymousClass1(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long jLIZIZ = ((C0LRO) CacheCardPlayExperiment.LIZIZ.getValue()).LIZIZ() + 1;
                this.label = 1;
                if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LazyMoveCoverToQuickPresenter.this.LIZ();
            return Unit.INSTANCE;
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Set<String> set = C1B0L.LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (C1B0L.LIZ(aid)) {
            return;
        }
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.c = null;
        LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.a = itemView;
        this.c = BuildersKt__Builders_commonKt.launch$default(getPageContext().LLJIJIL(), null, null, new AnonymousClass1(null), 3, null);
    }
}
