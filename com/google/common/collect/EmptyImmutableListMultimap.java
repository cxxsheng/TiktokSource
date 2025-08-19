package com.google.common.collect;

/* loaded from: classes39.dex */
public class EmptyImmutableListMultimap extends ImmutableListMultimap<Object, Object> {
    public static final EmptyImmutableListMultimap INSTANCE = new EmptyImmutableListMultimap();
    public static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    public EmptyImmutableListMultimap() {
        super(ImmutableMap.of(), 0);
    }
}
