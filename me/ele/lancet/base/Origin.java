package me.ele.lancet.base;

/* loaded from: classes3.dex */
public final class Origin {
    public static final /* synthetic */ int LIZ = 0;

    public static void callVoid() {
    }

    public static Object call() {
        return new Object();
    }

    public static <V extends Throwable> Object callThrowOne() {
        return new Object();
    }

    static {
        Origin.class.getName().replace('.', '/');
    }

    public Origin() {
        throw new AssertionError();
    }
}
