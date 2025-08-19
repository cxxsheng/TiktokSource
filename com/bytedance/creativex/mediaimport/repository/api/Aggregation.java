package com.bytedance.creativex.mediaimport.repository.api;

import X.AbstractC567930M9c;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Aggregation extends AbstractC567930M9c {
    public final AbstractC567930M9c LIZIZ;
    public final Operator LIZJ;
    public final AbstractC567930M9c LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Aggregation)) {
            return false;
        }
        Aggregation aggregation = (Aggregation) obj;
        return Intrinsics.areEqual(this.LIZIZ, aggregation.LIZIZ) && this.LIZJ == aggregation.LIZJ && Intrinsics.areEqual(this.LIZLLL, aggregation.LIZLLL);
    }

    public final int hashCode() {
        return (((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Operator {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Operator[] $VALUES;
        public static final Operator AND;
        public static final Operator OR;
        public final String option;

        public static EnumEntries<Operator> getEntries() {
            return $ENTRIES;
        }

        public final String getOption() {
            return this.option;
        }

        public static Operator[] values() {
            return (Operator[]) $VALUES.clone();
        }

        static {
            Operator operator = new Operator("AND", 0, "AND");
            AND = operator;
            Operator operator2 = new Operator("OR", 1, "OR");
            OR = operator2;
            Operator[] operatorArr = {operator, operator2};
            $VALUES = operatorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(operatorArr);
        }

        public static Operator valueOf(String str) {
            return (Operator) Enum.valueOf(Operator.class, str);
        }

        public Operator(String str, int i, String str2) {
            this.option = str2;
        }
    }

    @Override // X.AbstractC567930M9c
    public final AbstractC567930M9c LIZLLL() {
        AbstractC567930M9c first = this.LIZIZ;
        Operator aggregationOperator = this.LIZJ;
        AbstractC567930M9c second = this.LIZLLL;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(aggregationOperator, "aggregationOperator");
        Intrinsics.checkNotNullParameter(second, "second");
        return new Aggregation(first, aggregationOperator, second);
    }

    @Override // X.AbstractC567930M9c
    public final String[] LIZIZ() {
        String[] strArrLIZIZ = this.LIZIZ.LIZIZ();
        String[] strArrLIZIZ2 = this.LIZLLL.LIZIZ();
        int length = strArrLIZIZ.length + strArrLIZIZ2.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = "";
        }
        System.arraycopy(strArrLIZIZ, 0, strArr, 0, strArrLIZIZ.length);
        System.arraycopy(strArrLIZIZ2, 0, strArr, strArrLIZIZ.length, strArrLIZIZ2.length);
        return strArr;
    }

    @Override // X.AbstractC567930M9c
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(this.LIZJ.getOption());
        sb.append(' ');
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Aggregation(AbstractC567930M9c first, Operator aggregationOperator, AbstractC567930M9c second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(aggregationOperator, "aggregationOperator");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZIZ = first;
        this.LIZJ = aggregationOperator;
        this.LIZLLL = second;
    }
}
