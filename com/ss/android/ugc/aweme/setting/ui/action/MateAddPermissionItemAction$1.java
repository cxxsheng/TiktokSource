package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W0K;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction$1", f = "MateAddPermissionItemAction.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateAddPermissionItemAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0W0K this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateAddPermissionItemAction$1(C0W0K c0w0k, Continuation<? super MateAddPermissionItemAction$1> continuation) {
        super(2, continuation);
        this.this$0 = c0w0k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateAddPermissionItemAction$1(this.this$0, continuation);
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
            this.this$0.d.getClass();
            MutableStateFlow mutableStateFlowLIZJ = MateAddPermissionSettingManager.LIZJ();
            final C0W0K c0w0k = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Edd
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    T next;
                    String str;
                    int iIntValue = ((Number) obj2).intValue();
                    c0w0k.d.getClass();
                    Iterator<T> it = ((List) MateAddPermissionSettingManager.LIZLLL.getValue()).iterator();
                    do {
                        next = (T) null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                    } while (((C373360Edf) next).LIZ != iIntValue);
                    C373360Edf c373360Edf = next;
                    C0W0K c0w0k2 = c0w0k;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("collect: item=");
                    sb.append(c373360Edf);
                    String strRelease = StringBuilderCache.release(sb);
                    c0w0k2.getClass();
                    RelationLog.i("MateAddPermissionItemAction", strRelease);
                    CommonItemView commonItemView = c0w0k.c;
                    if (commonItemView != null) {
                        if (c373360Edf == null || (str = c373360Edf.LIZJ) == null) {
                            str = "";
                        }
                        commonItemView.setRightText(str);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlowLIZJ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
