package com.tt.miniapp.jsbridge;

import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.Serializer;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class JsObjectSerializer implements Serializer {
    public final JsScopedContext ctx;

    public final JsScopedContext getCtx() {
        return this.ctx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Function1<? super ObjectSerializer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final JsObject jsObjectCreateObject = this.ctx.createObject();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        block.invoke(new ObjectSerializer() { // from class: com.tt.miniapp.jsbridge.JsObjectSerializer.value.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.unisus.unicorn.ObjectSerializer
            public Serializer key(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                String str = objectRef.element;
                if (str != null) {
                    jsObjectCreateObject.set(str);
                }
                objectRef.element = key;
                return this;
            }
        });
        String str = (String) objectRef.element;
        if (str != null) {
            jsObjectCreateObject.set(str);
        }
        this.ctx.push(jsObjectCreateObject);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void valueNull() {
        this.ctx.pushNull();
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Object obj) {
        Serializer.DefaultImpls.value(this, obj);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(boolean z) {
        this.ctx.push(z);
    }

    public JsObjectSerializer(JsScopedContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.ctx.push(s);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(boolean[] arr) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        this.ctx.pushNull();
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(double[] arr) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        this.ctx.pushNull();
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Object[] arr) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        this.ctx.pushNull();
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.ctx.pushNull();
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(int i) {
        this.ctx.push(i);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(double d) {
        this.ctx.push(d);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JsObject jsObjectCreateObject = this.ctx.createObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            value(entry.getValue());
            jsObjectCreateObject.set(String.valueOf(entry.getKey()));
        }
        this.ctx.push(jsObjectCreateObject);
    }
}
