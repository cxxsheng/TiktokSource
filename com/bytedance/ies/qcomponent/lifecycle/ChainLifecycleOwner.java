package com.bytedance.ies.qcomponent.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes18.dex */
public interface ChainLifecycleOwner extends LifecycleOwner {
    ChainLifecycleOwner SR();

    Scope kL();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scope {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scope[] $VALUES;
        public static final Scope ACTIVITY;
        public static final Scope FRAGMENT;
        public static final Scope V_HOLDER;

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }

        public static Scope[] values() {
            return (Scope[]) $VALUES.clone();
        }

        static {
            Scope scope = new Scope("ACTIVITY", 0);
            ACTIVITY = scope;
            Scope scope2 = new Scope("FRAGMENT", 1);
            FRAGMENT = scope2;
            Scope scope3 = new Scope("V_HOLDER", 2);
            V_HOLDER = scope3;
            Scope[] scopeArr = {scope, scope2, scope3};
            $VALUES = scopeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
        }

        public static Scope valueOf(String str) {
            return (Scope) Enum.valueOf(Scope.class, str);
        }

        public Scope(String str, int i) {
        }
    }
}
