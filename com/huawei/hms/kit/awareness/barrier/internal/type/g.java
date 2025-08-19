package com.huawei.hms.kit.awareness.barrier.internal.type;

/* loaded from: classes43.dex */
public enum g {
    ENTERING,
    EXITING,
    IN;

    /* renamed from: com.huawei.hms.kit.awareness.barrier.internal.type.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.ENTERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.EXITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static int a(g gVar) {
        int i = AnonymousClass1.a[gVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 4;
            }
        }
        return i2;
    }

    public static g a(int i) {
        return i != 1 ? i != 2 ? IN : EXITING : ENTERING;
    }
}
