package com.ss.android.ugc.aweme.nearby;

import X.C995190bta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImpressionData {
    public final Type LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionData)) {
            return false;
        }
        ImpressionData impressionData = (ImpressionData) obj;
        return this.LIZ == impressionData.LIZ && Intrinsics.areEqual(this.LIZIZ, impressionData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, impressionData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, impressionData.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionData(impressionType=");
        sb.append(this.LIZ);
        sb.append(", objectType=");
        sb.append(this.LIZIZ);
        sb.append(", objectIndex=");
        sb.append(this.LIZJ);
        sb.append(", objectSvrData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final C995190bta Companion;
        public static final Type CLICK = new Type("CLICK", 0);
        public static final Type EXPOSE = new Type("EXPOSE", 1);
        public static final Type CLOSE = new Type("CLOSE", 2);
        public static final Type AUTO_DISAPPEAR = new Type("AUTO_DISAPPEAR", 3);

        public static final /* synthetic */ Type[] $values() {
            return new Type[]{CLICK, EXPOSE, CLOSE, AUTO_DISAPPEAR};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.0bta] */
        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
            Companion = new Object() { // from class: X.0bta
            };
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public ImpressionData(Type impressionType, String objectType, String objectIndex, String str) {
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        Intrinsics.checkNotNullParameter(objectType, "objectType");
        Intrinsics.checkNotNullParameter(objectIndex, "objectIndex");
        this.LIZ = impressionType;
        this.LIZIZ = objectType;
        this.LIZJ = objectIndex;
        this.LIZLLL = str;
    }
}
