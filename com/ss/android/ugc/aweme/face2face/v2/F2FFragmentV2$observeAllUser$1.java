package com.ss.android.ugc.aweme.face2face.v2;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$observeAllUser$1", f = "F2FFragmentV2.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FFragmentV2$observeAllUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFragmentV2$observeAllUser$1(F2FFragmentV2 f2FFragmentV2, Continuation<? super F2FFragmentV2$observeAllUser$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FFragmentV2$observeAllUser$1(this.this$0, continuation);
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
            SharedFlow<List<Face2FaceUser>> sharedFlow = this.this$0.getVm().d;
            final F2FFragmentV2 f2FFragmentV2 = this.this$0;
            FlowCollector<? super List<Face2FaceUser>> flowCollector = new FlowCollector() { // from class: X.0LWX
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    List<? extends Face2FaceUser> list = (List) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("allUser collect + ");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, AFLambdaS353S0000000_1.get$arr$(153), 24, null));
                    RelationLog.i("F2FFragmentV2", StringBuilderCache.release(sb));
                    TextView textViewVV = f2FFragmentV2.vV();
                    if (textViewVV != null) {
                        final F2FFragmentV2 f2FFragmentV22 = f2FFragmentV2;
                        Boxing.boxBoolean(TimonTransmit.android_view_View_post(textViewVV, new Runnable() { // from class: X.03n2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                int height;
                                TextView textViewVV2 = f2FFragmentV22.vV();
                                ViewGroup.LayoutParams layoutParams = null;
                                if (textViewVV2 != null) {
                                    layoutParams = textViewVV2.getLayoutParams();
                                }
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    F2FFragmentV2 f2FFragmentV23 = f2FFragmentV22;
                                    View view = (View) f2FFragmentV23.u.getValue();
                                    if (view != null) {
                                        height = view.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    int iRoundToInt = (height / 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    if (iRoundToInt != marginLayoutParams.topMargin) {
                                        marginLayoutParams.topMargin = iRoundToInt;
                                        TextView textViewVV3 = f2FFragmentV23.vV();
                                        if (textViewVV3 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewVV3, marginLayoutParams);
                                        }
                                    }
                                }
                            }
                        }));
                    }
                    F2FFragmentV2 f2FFragmentV23 = f2FFragmentV2;
                    if (f2FFragmentV23.n != 1) {
                        f2FFragmentV23.AV(list);
                    } else {
                        f2FFragmentV23.f9723m = true;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
