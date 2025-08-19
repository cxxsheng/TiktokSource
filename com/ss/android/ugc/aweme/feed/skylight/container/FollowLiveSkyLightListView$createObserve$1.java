package com.ss.android.ugc.aweme.feed.skylight.container;

import X.AnonymousClass1431;
import X.C2255108lm;
import android.content.Context;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightListView$createObserve$1", f = "FollowLiveSkyLightListView.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FollowLiveSkyLightListView$createObserve$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AnonymousClass1431 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowLiveSkyLightListView$createObserve$1(AnonymousClass1431 anonymousClass1431, Continuation<? super FollowLiveSkyLightListView$createObserve$1> continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass1431;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowLiveSkyLightListView$createObserve$1(this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.getContext();
            if (context instanceof FragmentActivity) {
                MutableStateFlow mutableStateFlow = C2255108lm.LIZ((FragmentActivity) context).f4129m;
                final AnonymousClass1431 anonymousClass1431 = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.11EG
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (((Number) obj2).intValue() == 1) {
                            AnonymousClass1435.LIZ.getClass();
                            Keva keva = AnonymousClass1435.LIZIZ;
                            if (keva == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mKeva");
                                keva = null;
                            }
                            keva.storeBoolean("edit_guide_has_shown", true);
                            final AnonymousClass1431 anonymousClass14312 = anonymousClass1431;
                            ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.11EH
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PopupWindow popupWindow;
                                    WeakReference<PopupWindow> weakReference = anonymousClass14312.getTopUserGuideHelper().LIZ;
                                    if (weakReference != null && (popupWindow = weakReference.get()) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                                    }
                                }
                            });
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
