package com.bytedance.router.util;

/* loaded from: classes44.dex */
public class Lazy<T> {
    public volatile boolean hasInitialized;
    public volatile boolean hasSetConfig;
    public volatile boolean hasSetInitialValue;
    public final ThreadLocal<Boolean> inSetConfig;
    public T value;

    public void config(T t2) {
    }

    public T initialValue() {
        return null;
    }

    public boolean hasInitialized() {
        return this.hasInitialized;
    }

    public Lazy() {
        this(false);
    }

    public T get() {
        if (this.value != null || setInitialValue() != null) {
            setConfig();
        }
        return this.value;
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
            this.hasSetInitialValue = true;
            return this.value;
        }
    }

    private void setConfig() {
        if (this.hasSetConfig) {
            return;
        }
        synchronized (this) {
            if (this.hasSetConfig) {
                return;
            }
            Boolean bool = this.inSetConfig.get();
            Boolean bool2 = Boolean.TRUE;
            if (bool == bool2) {
                return;
            }
            this.inSetConfig.set(bool2);
            config(this.value);
            this.hasSetConfig = true;
            this.inSetConfig.set(Boolean.FALSE);
        }
    }

    public void set(T t2) {
        this.value = t2;
        this.hasInitialized = true;
    }

    public Lazy(boolean z) {
        this.inSetConfig = new ThreadLocal<Boolean>() { // from class: com.bytedance.router.util.Lazy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Boolean initialValue() {
                return Boolean.FALSE;
            }
        };
        this.hasSetConfig = !z;
    }
}
