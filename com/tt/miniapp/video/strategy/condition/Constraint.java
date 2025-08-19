package com.tt.miniapp.video.strategy.condition;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Constraint {

    @SerializedName("constraint")
    public final String constraint;

    @SerializedName("value")
    public final List<String> value;

    private Object[] getObjects() {
        return new Object[]{this.constraint, this.value};
    }

    public final Constraint copy(String constraint, List<String> value) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Constraint(constraint, value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Constraint) {
            return CheckNpe.checkEqual(((Constraint) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Constraint:%s,%s", getObjects());
    }

    public final String getConstraint() {
        return this.constraint;
    }

    public final List<String> getValue() {
        return this.value;
    }

    public final boolean match(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return match(CollectionsKt__CollectionsJVMKt.listOf(param));
    }

    public final boolean match(List<String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Matcher matcherOf = Matcher.Companion.of(this.constraint);
        if (matcherOf != null) {
            return matcherOf.match(param, this.value);
        }
        return false;
    }

    public Constraint(String constraint, List<String> value) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Intrinsics.checkNotNullParameter(value, "value");
        this.constraint = constraint;
        this.value = value;
    }
}
