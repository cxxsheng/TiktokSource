package org.greenrobot.eventbus;

/* loaded from: classes.dex */
public abstract class Lazy<T> {
    public T instance;

    public abstract T create();

    public T get() {
        if (this.instance == null) {
            this.instance = create();
        }
        return this.instance;
    }
}
