package com.ss.android.ugc.aweme.account.experiment;

import X.C3127013a;
import X.C3128013b;
import X.C3129013c;
import X.C417301d2;
import com.ss.android.ugc.aweme.account.model.AccountListenerWorkType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AccountListenerTypeManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AFTER_LOGIN;
        public static final Type LOGIN;
        public static final Type USER;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("USER", 0);
            USER = type;
            Type type2 = new Type("LOGIN", 1);
            LOGIN = type2;
            Type type3 = new Type("AFTER_LOGIN", 2);
            AFTER_LOGIN = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public static boolean LIZ(String tag, Type type, AccountListenerWorkType workType) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(workType, "workType");
        int i = C417301d2.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    mapLIZ = C3127013a.LIZ();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                mapLIZ = C3128013b.LIZ();
            }
        } else {
            mapLIZ = C3129013c.LIZ();
        }
        ArrayList arrayList = (ArrayList) mapLIZ.get(workType.name());
        if (arrayList != null && arrayList.contains(tag)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String tag, Type type, AccountListenerWorkType workType) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(workType, "workType");
        int i = C417301d2.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    mapLIZ = C3127013a.LIZ();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                mapLIZ = C3128013b.LIZ();
            }
        } else {
            mapLIZ = C3129013c.LIZ();
        }
        for (AccountListenerWorkType accountListenerWorkType : AccountListenerWorkType.values()) {
            ArrayList arrayList = (ArrayList) mapLIZ.get(accountListenerWorkType.name());
            if (arrayList != null && arrayList.contains(tag)) {
                if (accountListenerWorkType == workType) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
