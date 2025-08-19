package com.ss.android.ugc.aweme.homepage.tab.bottom;

import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkPublishViewAlpha$1", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomTabAntiBurnCheck$checkPublishViewAlpha$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ WeakReference<ViewGroup> $viewRef;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomTabAntiBurnCheck$checkPublishViewAlpha$1(WeakReference<ViewGroup> weakReference, Continuation<? super BottomTabAntiBurnCheck$checkPublishViewAlpha$1> continuation) {
        super(2, continuation);
        this.$viewRef = weakReference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomTabAntiBurnCheck$checkPublishViewAlpha$1(this.$viewRef, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkPublishViewAlpha$1$1", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkPublishViewAlpha$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ WeakReference<ViewGroup> $viewRef;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WeakReference<ViewGroup> weakReference, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewRef = weakReference;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$viewRef, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Float fBoxFloat;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroup = this.$viewRef.get();
                if (viewGroup != null) {
                    fBoxFloat = Boxing.boxFloat(viewGroup.getAlpha());
                } else {
                    fBoxFloat = null;
                }
                boolean zLIZ = ScreenInBurnStrategyV6Experiment.LIZ();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("ui_type", "PublishIcon");
                eventMapBuilderNewBuilder.appendParam("alpha", fBoxFloat);
                eventMapBuilderNewBuilder.appendParam("is_enable_anti_burn", Boolean.valueOf(zLIZ));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_burn_real_alpha", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "mobAntiBurnRealAlpha", "(Ljava/lang/String;Ljava/lang/Float;Z)V", ProfileManager.VERSION);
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
            if (DelayKt.delay(15000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewRef, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
