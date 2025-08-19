package com.huawei.hms.kit.awareness.barrier.internal.type;

/* loaded from: classes.dex */
public interface State {

    /* renamed from: com.huawei.hms.kit.awareness.barrier.internal.type.State$-CC, reason: invalid class name */
    /* loaded from: classes43.dex */
    public final /* synthetic */ class CC {
        public static int and(int i, int i2) {
            if (i == 0 || i2 == 0) {
                return 0;
            }
            return (i == 2 || i2 == 2) ? 2 : 1;
        }

        public static int not(int i) {
            if (i == 2) {
                return 2;
            }
            return i == 1 ? 0 : 1;
        }

        public static int or(int i, int i2) {
            int i3 = 1;
            if (i != 1 && i2 != 1) {
                i3 = 2;
                if (i != 2 && i2 != 2) {
                    return 0;
                }
            }
            return i3;
        }
    }
}
