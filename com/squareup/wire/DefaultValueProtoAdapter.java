package com.squareup.wire;

/* loaded from: classes21.dex */
public abstract class DefaultValueProtoAdapter<E> extends ProtoAdapter<E> {
    public abstract E decode(ProtoReader protoReader, E e);

    public DefaultValueProtoAdapter(FieldEncoding fieldEncoding, Class<?> cls) {
        super(fieldEncoding, cls);
    }
}
