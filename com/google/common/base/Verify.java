package com.google.common.base;

/* loaded from: classes.dex */
public final class Verify {
    public static void verify(boolean z, String str, char c) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Character.valueOf(c)));
        }
    }

    public static void verify(boolean z, String str, int i) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Integer.valueOf(i)));
        }
    }

    public static void verify(boolean z, String str, long j) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Long.valueOf(j)));
        }
    }

    public static void verify(boolean z, String str, Object obj) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, obj));
        }
    }

    public static void verify(boolean z, String str, char c, char c2) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Character.valueOf(c), Character.valueOf(c2)));
        }
    }

    public static void verify(boolean z, String str, int i, char c) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Integer.valueOf(i), Character.valueOf(c)));
        }
    }

    public static void verify(boolean z, String str, long j, char c) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Long.valueOf(j), Character.valueOf(c)));
        }
    }

    public static void verify(boolean z, String str, char c, int i) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Character.valueOf(c), Integer.valueOf(i)));
        }
    }

    public static void verify(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static void verify(boolean z, String str, char c, long j) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Character.valueOf(c), Long.valueOf(j)));
        }
    }

    public static void verify(boolean z, String str, int i, long j) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Integer.valueOf(i), Long.valueOf(j)));
        }
    }

    public static void verify(boolean z, String str, char c, Object obj) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Character.valueOf(c), obj));
        }
    }

    public static void verify(boolean z, String str, int i, Object obj) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, Integer.valueOf(i), obj));
        }
    }

    public static void verify(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, obj, obj2));
        }
    }

    public static void verify(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, obj, obj2, obj3));
        }
    }

    public static void verify(boolean z, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z) {
            throw new VerifyException(Preconditions.format(str, obj, obj2, obj3, obj4));
        }
    }

    public static void verify(boolean z) {
        if (z) {
        } else {
            throw new VerifyException();
        }
    }

    public static <T> T verifyNotNull(T t2) {
        verifyNotNull(t2, "expected a non-null reference", new Object[0]);
        return t2;
    }

    public static void verify(boolean z, String str, Object... objArr) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, objArr));
        }
    }

    public static <T> T verifyNotNull(T t2, String str, Object... objArr) {
        boolean z;
        if (t2 != null) {
            z = true;
        } else {
            z = false;
        }
        verify(z, str, objArr);
        return t2;
    }

    public static void verify(boolean z, String str, long j, Object obj) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, Long.valueOf(j), obj));
        }
    }

    public static void verify(boolean z, String str, Object obj, long j) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, obj, Long.valueOf(j)));
        }
    }

    public static void verify(boolean z, String str, Object obj, int i) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, obj, Integer.valueOf(i)));
        }
    }

    public static void verify(boolean z, String str, Object obj, char c) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, obj, Character.valueOf(c)));
        }
    }

    public static void verify(boolean z, String str, long j, long j2) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    public static void verify(boolean z, String str, long j, int i) {
        if (z) {
        } else {
            throw new VerifyException(Preconditions.format(str, Long.valueOf(j), Integer.valueOf(i)));
        }
    }
}
