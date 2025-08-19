package com.ttnet.org.chromium.base.supplier;

/* loaded from: classes3.dex */
public interface Supplier<T> {

    /* renamed from: com.ttnet.org.chromium.base.supplier.Supplier$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
    }

    T get();

    boolean hasValue();

    /* renamed from: com.ttnet.org.chromium.base.supplier.Supplier$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T> {
        public static boolean $default$hasValue(Supplier supplier) {
            Object obj = supplier.get();
            if (!AnonymousClass1.$assertionsDisabled && obj != supplier.get()) {
                throw new AssertionError("Value provided by #get() must not change.");
            }
            if (obj != null) {
                return true;
            }
            return false;
        }
    }
}
