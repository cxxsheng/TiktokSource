package com.facebook.common.util;

/* loaded from: classes32.dex */
public class Lazy<T> {
    public volatile boolean hasInitialized;
    public volatile boolean hasSetInitialValue;
    public volatile T value;

    public T initialValue() {
        return null;
    }

    public boolean hasInitialized() {
        return this.hasInitialized;
    }

    public T get() {
        if (this.value != null) {
            return this.value;
        }
        return setInitialValue();
    }

    private T setInitialValue() {
        if (this.hasSetInitialValue) {
            return this.value;
        }
        synchronized (this) {
            if (this.hasSetInitialValue) {
                return this.value;
            }
            this.value = initialValue();
            if (this.value != null) {
                this.hasSetInitialValue = true;
            }
            return this.value;
        }
    }

    public void set(T t2) {
        this.value = t2;
        this.hasInitialized = true;
    }
}
