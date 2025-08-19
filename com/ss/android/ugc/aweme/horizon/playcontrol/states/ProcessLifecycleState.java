package com.ss.android.ugc.aweme.horizon.playcontrol.states;

import X.C04T2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProcessLifecycleState implements C04T2 {
    public final Type LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ON_CREATE;
        public static final Type ON_DESTROY;
        public static final Type ON_PAUSE;
        public static final Type ON_RESUME;
        public static final Type ON_START;
        public static final Type ON_STOP;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("ON_CREATE", 0);
            ON_CREATE = type;
            Type type2 = new Type("ON_START", 1);
            ON_START = type2;
            Type type3 = new Type("ON_RESUME", 2);
            ON_RESUME = type3;
            Type type4 = new Type("ON_PAUSE", 3);
            ON_PAUSE = type4;
            Type type5 = new Type("ON_STOP", 4);
            ON_STOP = type5;
            Type type6 = new Type("ON_DESTROY", 5);
            ON_DESTROY = type6;
            Type[] typeArr = {type, type2, type3, type4, type5, type6};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProcessLifecycleState:%s", this.LIZ);
    }

    public ProcessLifecycleState(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessLifecycleState)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ProcessLifecycleState) obj).LIZ}, new Object[]{this.LIZ});
    }
}
