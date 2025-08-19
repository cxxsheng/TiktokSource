package com.ss.android.ugc.aweme.pad_impl.feed.right_menu;

import X.C2265731DfU;
import X.C2265741DfV;
import X.C807250Veq;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.feed.right_menu.PadRightMenuAdjustViewModel$Companion$addRightSafeAreaChangeListener$observer$1$onChange$1", f = "PadRightMenuAdjustViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes44.dex */
public final class PadRightMenuAdjustViewModel$Companion$addRightSafeAreaChangeListener$observer$1$onChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $context;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ BreakPointUpdate $windowSizeWithPageSize;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRightMenuAdjustViewModel$Companion$addRightSafeAreaChangeListener$observer$1$onChange$1(FragmentActivity fragmentActivity, BreakPointUpdate breakPointUpdate, LifecycleOwner lifecycleOwner, Continuation<? super PadRightMenuAdjustViewModel$Companion$addRightSafeAreaChangeListener$observer$1$onChange$1> continuation) {
        super(2, continuation);
        this.$context = fragmentActivity;
        this.$windowSizeWithPageSize = breakPointUpdate;
        this.$lifecycleOwner = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadRightMenuAdjustViewModel$Companion$addRightSafeAreaChangeListener$observer$1$onChange$1(this.$context, this.$windowSizeWithPageSize, this.$lifecycleOwner, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C807250Veq c807250Veq;
        NextLiveData nextLiveDataLIZ;
        NextLiveData nextLiveDataLIZ2;
        NextLiveData nextLiveDataLIZ3;
        NextLiveData nextLiveDataLIZ4;
        NextLiveData nextLiveDataLIZ5;
        NextLiveData nextLiveDataLIZ6;
        NextLiveData nextLiveDataLIZ7;
        NextLiveData nextLiveDataLIZ8;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C807250Veq c807250VeqLIZIZ = C2265731DfU.LIZIZ(this.$context, this.$windowSizeWithPageSize);
            NextLiveData nextLiveDataLIZ9 = C2265731DfU.LIZ(this.$lifecycleOwner);
            PadRightSafeAreaClazz padRightSafeAreaClazz = null;
            if (nextLiveDataLIZ9 != null) {
                c807250Veq = (C807250Veq) nextLiveDataLIZ9.getValue();
            } else {
                c807250Veq = null;
            }
            switch (C2265741DfV.LIZ[c807250VeqLIZIZ.LIZ.ordinal()]) {
                case 1:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz2 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE_527;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz2 && (nextLiveDataLIZ = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ.postValue(new C807250Veq(padRightSafeAreaClazz2, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 2:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz3 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE_499;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz3 && (nextLiveDataLIZ2 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ2.postValue(new C807250Veq(padRightSafeAreaClazz3, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 3:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz4 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz4 && (nextLiveDataLIZ3 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ3.postValue(new C807250Veq(padRightSafeAreaClazz4, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 4:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz5 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_MEDIUM;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz5 && (nextLiveDataLIZ4 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ4.postValue(new C807250Veq(padRightSafeAreaClazz5, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 5:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz6 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz6 && (nextLiveDataLIZ5 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ5.postValue(new C807250Veq(padRightSafeAreaClazz6, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 6:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz7 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_394;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz7 && (nextLiveDataLIZ6 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ6.postValue(new C807250Veq(padRightSafeAreaClazz7, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                case 7:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz8 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_334;
                    if (padRightSafeAreaClazz != padRightSafeAreaClazz8 && (nextLiveDataLIZ7 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ7.postValue(new C807250Veq(padRightSafeAreaClazz8, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
                default:
                    if (c807250Veq != null) {
                        padRightSafeAreaClazz = c807250Veq.LIZ;
                    }
                    PadRightSafeAreaClazz padRightSafeAreaClazz9 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_333;
                    if ((padRightSafeAreaClazz != padRightSafeAreaClazz9 || c807250Veq.LIZIZ != c807250VeqLIZIZ.LIZIZ) && (nextLiveDataLIZ8 = C2265731DfU.LIZ(this.$lifecycleOwner)) != null) {
                        nextLiveDataLIZ8.postValue(new C807250Veq(padRightSafeAreaClazz9, c807250VeqLIZIZ.LIZIZ));
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
