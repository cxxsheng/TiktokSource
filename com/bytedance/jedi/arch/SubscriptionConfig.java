package com.bytedance.jedi.arch;

import X.C0DWL;
import com.bytedance.jedi.arch.SubscriptionConfig;
import io.reactivex.Scheduler;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.functions.ObjectHelper;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SubscriptionConfig<R> {
    public BiPredicate<R, R> compareByInternal;
    public boolean forceInternal;
    public Scheduler observeOnInternal;
    public boolean skipInitialInternal;
    public boolean uniqueOnlyAssigned;
    public boolean uniqueOnlyInternal;

    public final BiPredicate<R, R> getCompareByInternal$arch_release() {
        return this.compareByInternal;
    }

    public final boolean getForceInternal$arch_release() {
        return this.forceInternal;
    }

    public final Scheduler getObserveOnInternal$arch_release() {
        return this.observeOnInternal;
    }

    public final boolean getSkipInitialInternal$arch_release() {
        return this.skipInitialInternal;
    }

    public final boolean getUniqueOnlyAssigned$arch_release() {
        return this.uniqueOnlyAssigned;
    }

    public final boolean getUniqueOnlyInternal$arch_release() {
        return this.uniqueOnlyInternal;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final Function2<R, R, Boolean> getCompareBy() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final boolean getForce() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final Scheduler getObserveOn() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final boolean getSkipInitial() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final boolean getUniqueOnly() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    public SubscriptionConfig() {
        BiPredicate<R, R> biPredicateEqualsPredicate = ObjectHelper.equalsPredicate();
        Intrinsics.checkNotNullExpressionValue(biPredicateEqualsPredicate, "equalsPredicate()");
        this.compareByInternal = biPredicateEqualsPredicate;
        this.uniqueOnlyInternal = true;
        this.observeOnInternal = C0DWL.LIZIZ;
    }

    public final void setForce(boolean z) {
        this.forceInternal = z;
    }

    public final void setForceInternal$arch_release(boolean z) {
        this.forceInternal = z;
    }

    public final void setObserveOn(Scheduler scheduler) {
        this.observeOnInternal = scheduler;
    }

    public final void setObserveOnInternal$arch_release(Scheduler scheduler) {
        this.observeOnInternal = scheduler;
    }

    public final void setSkipInitial(boolean z) {
        this.skipInitialInternal = z;
    }

    public final void setSkipInitialInternal$arch_release(boolean z) {
        this.skipInitialInternal = z;
    }

    public final void setUniqueOnlyAssigned$arch_release(boolean z) {
        this.uniqueOnlyAssigned = z;
    }

    public final void setUniqueOnlyInternal$arch_release(boolean z) {
        this.uniqueOnlyInternal = z;
    }

    public final void setCompareByInternal$arch_release(BiPredicate<R, R> biPredicate) {
        Intrinsics.checkNotNullParameter(biPredicate, "<set-?>");
        this.compareByInternal = biPredicate;
    }

    public final void setUniqueOnly(boolean z) {
        this.uniqueOnlyInternal = z;
        this.uniqueOnlyAssigned = true;
    }

    public final void setCompareBy(final Function2<? super R, ? super R, Boolean> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.compareByInternal = new BiPredicate() { // from class: X.0DWM
            @Override // io.reactivex.functions.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return SubscriptionConfig._set_compareBy_$lambda$0(value, obj, obj2);
            }
        };
    }

    public static final boolean _set_compareBy_$lambda$0(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj, obj2)).booleanValue();
    }
}
