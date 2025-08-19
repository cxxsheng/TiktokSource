package com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states;

import X.C04T2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCardState implements C04T2 {
    public final Type LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedCardState) {
            return CheckNpe.checkEqual(((FeedCardState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCardState:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Pause;
        public static final Type Refresh;
        public static final Type Resume;
        public static final Type Select;
        public static final Type UnSelect;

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
            Type type3 = new Type("Select", 2);
            Select = type3;
            Type type4 = new Type("UnSelect", 3);
            UnSelect = type4;
            Type type5 = new Type("Refresh", 4);
            Refresh = type5;
            Type[] typeArr = {type, type2, type3, type4, type5};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public FeedCardState(Type type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
    }
}
