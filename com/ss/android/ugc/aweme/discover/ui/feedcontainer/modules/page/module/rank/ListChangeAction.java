package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.C890550Ypu;
import X.C890590Ypy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ListChangeAction {
    public final Type LIZ;
    public final C890550Ypu LIZIZ;
    public final C890590Ypy LIZJ;
    public final int LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ADD;
        public static final Type DELETE;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("ADD", 0);
            ADD = type;
            Type type2 = new Type("DELETE", 1);
            DELETE = type2;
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

    public /* synthetic */ ListChangeAction(Type type, C890550Ypu c890550Ypu) {
        this(type, c890550Ypu, null, -1);
    }

    public ListChangeAction(Type action, C890550Ypu item, C890590Ypy c890590Ypy, int i) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = action;
        this.LIZIZ = item;
        this.LIZJ = c890590Ypy;
        this.LIZLLL = i;
    }
}
