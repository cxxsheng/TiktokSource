package com.bytedance.unisus.unicorn;

/* loaded from: classes4.dex */
public final class V8ObjectSerializer implements ObjectSerializer {
    public int keys;
    public final V8Serializer serializer;

    public V8ObjectSerializer(V8Serializer v8Serializer) {
        this.serializer = v8Serializer;
    }

    @Override // com.bytedance.unisus.unicorn.ObjectSerializer
    public V8Serializer key(String str) {
        this.keys++;
        this.serializer.value(str);
        return this.serializer;
    }
}
