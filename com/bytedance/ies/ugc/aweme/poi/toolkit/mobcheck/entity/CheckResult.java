package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity;

import X.C1002330c56;
import X.C20299414Of;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CheckResult {
    public final String LIZ;
    public final Params LIZIZ;
    public boolean LIZJ;
    public C20299414Of LIZLLL;
    public String LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CONFIG;
        public static final Type MOB;
        public static final Type REPEAT;
        public static final Type ROUTER;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("MOB", 0);
            MOB = type;
            Type type2 = new Type("ROUTER", 1);
            ROUTER = type2;
            Type type3 = new Type("REPEAT", 2);
            REPEAT = type3;
            Type type4 = new Type("CONFIG", 3);
            CONFIG = type4;
            Type[] typeArr = {type, type2, type3, type4};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public CheckResult(String event, C1002330c56 params, StackTraceElement[] exception, Type type) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = event;
        this.LIZIZ = params;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
