package com.bytedance.android.livesdk.utils.condition.base;

import X.C1683206bj;
import X.InterfaceC1682806bf;
import X.InterfaceC1683406bl;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Condition {
    public final ConditionConstant$ConditionType LIZ;
    public final InterfaceC1683406bl LIZIZ;
    public final InterfaceC1682806bf LIZJ;
    public Disposable LIZLLL;
    public long LJ;
    public final Lazy LJFF;

    public final void LIZIZ() {
        for (Object obj : ((HashMap) this.LJFF.getValue()).values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ((Condition) obj).LIZIZ();
        }
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = 0L;
    }

    public final void LIZJ() {
        for (Object obj : ((HashMap) this.LJFF.getValue()).values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ((Condition) obj).LIZJ();
        }
        this.LJ = 0L;
        this.LIZJ.reset();
    }

    /* renamed from: com.bytedance.android.livesdk.utils.condition.base.Condition$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C1683206bj, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, Condition.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/utils/condition/base/ConditionEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1683206bj c1683206bj) {
            invoke2(c1683206bj);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1683206bj c1683206bj) {
            ((Condition) this.receiver).onEvent(c1683206bj);
        }
    }

    public final void onEvent(C1683206bj c1683206bj) {
        ConditionConstant$ConditionType conditionConstant$ConditionType;
        long jLIZJ;
        if (this.LIZIZ.LIZIZ()) {
            if (c1683206bj != null) {
                conditionConstant$ConditionType = c1683206bj.LIZ;
            } else {
                conditionConstant$ConditionType = null;
            }
            if (conditionConstant$ConditionType == this.LIZ) {
                if (c1683206bj.LIZ.id > 1000) {
                    jLIZJ = this.LIZJ.LIZ(c1683206bj, this.LJ, (HashMap) this.LJFF.getValue());
                } else {
                    jLIZJ = this.LIZJ.LIZJ(c1683206bj, this.LJ);
                }
                this.LJ = jLIZJ;
                this.LIZJ.LIZIZ();
            }
        }
    }

    public final void LIZ(ConditionConstant$ConditionType type, Condition child) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(child, "child");
        ((HashMap) this.LJFF.getValue()).put(type, child);
    }

    public Condition(ConditionConstant$ConditionType type, InterfaceC1683406bl conditionInterceptor, InterfaceC1682806bf conditionHandler) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(conditionInterceptor, "conditionInterceptor");
        Intrinsics.checkNotNullParameter(conditionHandler, "conditionHandler");
        this.LIZ = type;
        this.LIZIZ = conditionInterceptor;
        this.LIZJ = conditionHandler;
        if (conditionInterceptor.LIZ()) {
            this.LIZLLL = RxBus.LIZJ().LIZIZ(C1683206bj.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new AnonymousClass1(this), 552));
        }
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(368));
    }
}
