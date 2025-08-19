package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePerformanceMonitorComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class C2PreviewEntrancePerformanceMonitorComponent extends AbsFeedComponent {
    public final String j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2PreviewEntrancePerformanceMonitorComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PreviewEntrancePerformanceMonitorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "c2_preview_fps_monitor";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 113));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 124));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePerformanceMonitorComponent$onViewCreated$1", f = "C2PreviewEntrancePerformanceMonitorComponent.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePerformanceMonitorComponent$onViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2PreviewEntrancePerformanceMonitorComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow<PreviewState> mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) C2PreviewEntrancePerformanceMonitorComponent.this.k.getValue();
                if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                    final C2PreviewEntrancePerformanceMonitorComponent c2PreviewEntrancePerformanceMonitorComponent = C2PreviewEntrancePerformanceMonitorComponent.this;
                    FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BIf
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            String simpleName;
                            MutableLiveData<PreviewModeGesture> mutableLiveData;
                            PreviewModeGesture value;
                            if (!Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE) && !Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE)) {
                                if (Intrinsics.areEqual(obj2, PreviewState.NORMAL.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW.INSTANCE)) {
                                    C2PreviewEntrancePerformanceMonitorComponent c2PreviewEntrancePerformanceMonitorComponent2 = c2PreviewEntrancePerformanceMonitorComponent;
                                    c2PreviewEntrancePerformanceMonitorComponent2.getClass();
                                    String simpleName2 = obj2.getClass().getSimpleName();
                                    Locale ROOT = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                    String lowerCase = simpleName2.toLowerCase(ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    C2PreviewViewModel c2PreviewViewModel2 = (C2PreviewViewModel) c2PreviewEntrancePerformanceMonitorComponent2.k.getValue();
                                    if (c2PreviewViewModel2 != null && (mutableLiveData = c2PreviewViewModel2.n) != null && (value = mutableLiveData.getValue()) != null) {
                                        simpleName = value.getClass().getSimpleName();
                                    } else {
                                        simpleName = "unknown";
                                    }
                                    String lowerCase2 = simpleName.toLowerCase(ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    ((FpsMonitor) c2PreviewEntrancePerformanceMonitorComponent2.l.getValue()).LIZ(lowerCase, "preview_state_end");
                                    ((FpsMonitor) c2PreviewEntrancePerformanceMonitorComponent2.l.getValue()).LIZ(lowerCase2, "gesture");
                                    ((FpsMonitor) c2PreviewEntrancePerformanceMonitorComponent2.l.getValue()).stop();
                                }
                            } else {
                                C2PreviewEntrancePerformanceMonitorComponent c2PreviewEntrancePerformanceMonitorComponent3 = c2PreviewEntrancePerformanceMonitorComponent;
                                c2PreviewEntrancePerformanceMonitorComponent3.getClass();
                                String simpleName3 = obj2.getClass().getSimpleName();
                                Locale ROOT2 = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                                String lowerCase3 = simpleName3.toLowerCase(ROOT2);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                ((FpsMonitor) c2PreviewEntrancePerformanceMonitorComponent3.l.getValue()).LIZ(lowerCase3, "preview_state_start");
                                ((FpsMonitor) c2PreviewEntrancePerformanceMonitorComponent3.l.getValue()).start();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleCoroutineScope lifecycleScope;
        Fragment fragment = getFragment();
        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenCreated(new AnonymousClass1(null));
        }
    }
}
