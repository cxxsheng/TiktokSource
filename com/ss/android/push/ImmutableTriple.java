package com.ss.android.push;

/* loaded from: classes3.dex */
public final class ImmutableTriple<L, M, R> extends Triple<L, M, R> {
    public static final long serialVersionUID = 1;
    public final L left;
    public final M middle;
    public final R right;

    @Override // com.ss.android.push.Triple
    public L getLeft() {
        return this.left;
    }

    @Override // com.ss.android.push.Triple
    public M getMiddle() {
        return this.middle;
    }

    @Override // com.ss.android.push.Triple
    public R getRight() {
        return this.right;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> of(L l, M m2, R r) {
        return new ImmutableTriple<>(l, m2, r);
    }

    public ImmutableTriple(L l, M m2, R r) {
        this.left = l;
        this.middle = m2;
        this.right = r;
    }
}
