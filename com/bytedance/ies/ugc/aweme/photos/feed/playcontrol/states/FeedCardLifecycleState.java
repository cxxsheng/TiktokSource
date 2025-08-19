package com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states;

import X.C04T2;
import X.C1657420t7h;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCardLifecycleState implements C04T2 {
    public final Type LIZ;
    public final C1657420t7h LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedCardLifecycleState)) {
            return false;
        }
        FeedCardLifecycleState feedCardLifecycleState = (FeedCardLifecycleState) obj;
        return this.LIZ == feedCardLifecycleState.LIZ && Intrinsics.areEqual(this.LIZIZ, feedCardLifecycleState.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Pause;
        public static final Type Resume;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Resume", 0);
            Resume = type;
            Type type2 = new Type("Pause", 1);
            Pause = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardLifecycleState(type=");
        sb.append(this.LIZ);
        sb.append(", params=(fromType=");
        sb.append(this.LIZIZ.LIZ);
        sb.append(", subType=");
        sb.append(this.LIZIZ.LIZIZ);
        sb.append("))");
        return StringBuilderCache.release(sb);
    }

    public FeedCardLifecycleState(Type type, C1657420t7h params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = type;
        this.LIZIZ = params;
    }
}
