package com.ttnet.org.chromium.base.supplier;

import com.ttnet.org.chromium.base.Callback;
import com.ttnet.org.chromium.base.Promise;
import com.ttnet.org.chromium.base.ThreadUtils;
import com.ttnet.org.chromium.base.supplier.Supplier;

/* loaded from: classes3.dex */
public class OneshotSupplierImpl<T> implements OneshotSupplier<T> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Promise<T> mPromise = new Promise<>();
    public final ThreadUtils.ThreadChecker mThreadChecker = new ThreadUtils.ThreadChecker();

    @Override // com.ttnet.org.chromium.base.supplier.Supplier
    public final /* synthetic */ boolean hasValue() {
        return Supplier.CC.$default$hasValue(this);
    }

    @Override // com.ttnet.org.chromium.base.supplier.Supplier
    public T get() {
        this.mThreadChecker.assertOnValidThread();
        if (this.mPromise.isFulfilled()) {
            return this.mPromise.getResult();
        }
        return null;
    }

    @Override // com.ttnet.org.chromium.base.supplier.OneshotSupplier
    public T onAvailable(Callback<T> callback) {
        this.mThreadChecker.assertOnValidThread();
        this.mPromise.then(callback);
        return get();
    }

    public void set(T t2) {
        this.mThreadChecker.assertOnValidThread();
        this.mPromise.fulfill(t2);
    }
}
