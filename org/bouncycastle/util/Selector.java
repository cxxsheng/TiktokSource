package org.bouncycastle.util;

/* loaded from: classes41.dex */
public interface Selector<T> extends Cloneable {
    Object clone();

    boolean match(T t2);
}
