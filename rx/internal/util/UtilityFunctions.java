package rx.internal.util;

import X.InterfaceC2214731BfQ;

/* loaded from: classes43.dex */
public final class UtilityFunctions {
    public static <T> InterfaceC2214731BfQ<T, T> LIZ() {
        return Identity.INSTANCE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AlwaysTrue implements InterfaceC2214731BfQ<Object, Boolean> {
        public static final /* synthetic */ AlwaysTrue[] $VALUES;
        public static final AlwaysTrue INSTANCE;

        static {
            AlwaysTrue alwaysTrue = new AlwaysTrue();
            INSTANCE = alwaysTrue;
            $VALUES = new AlwaysTrue[]{alwaysTrue};
        }

        public static AlwaysTrue[] values() {
            return (AlwaysTrue[]) $VALUES.clone();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // X.InterfaceC2214731BfQ
        public Boolean call(Object obj) {
            return Boolean.TRUE;
        }

        public static AlwaysTrue valueOf(String str) {
            return (AlwaysTrue) Enum.valueOf(AlwaysTrue.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Identity implements InterfaceC2214731BfQ<Object, Object> {
        public static final /* synthetic */ Identity[] $VALUES;
        public static final Identity INSTANCE;

        @Override // X.InterfaceC2214731BfQ
        public Object call(Object obj) {
            return obj;
        }

        static {
            Identity identity = new Identity();
            INSTANCE = identity;
            $VALUES = new Identity[]{identity};
        }

        public static Identity[] values() {
            return (Identity[]) $VALUES.clone();
        }

        public static Identity valueOf(String str) {
            return (Identity) Enum.valueOf(Identity.class, str);
        }
    }
}
