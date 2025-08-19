package com.bytedance.tools.kcp.modelx.runtime;

import X.C21249917z4;
import X.InterfaceC21248017yl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class EmptyDataNode extends FlexDataNode {
    public static final EmptyDataNode INSTANCE = new EmptyDataNode();
    public static transient C21249917z4<Object> e = new C21249917z4<V>() { // from class: X.17yq
        @Override // X.C21249917z4
        public final void LIZLLL(int i, V v) {
            throw new UnsupportedOperationException();
        }
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public boolean contains(InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return false;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public <V> V get(InterfaceC21252217zR fieldMeta) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return null;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public <V> V get(InterfaceC21252217zR fieldMeta, V v) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return v;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public <V> void set(InterfaceC21252217zR fieldMeta, V v) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
    }

    public String toString() {
        return "EmptyDataNode";
    }

    private final Object readResolve() {
        return INSTANCE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public C21249917z4<Object> getFieldValues$lib_modelx() {
        return e;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void setFieldValues$lib_modelx(C21249917z4<Object> c21249917z4) {
        Intrinsics.checkNotNullParameter(c21249917z4, "<set-?>");
        e = c21249917z4;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void initWith(FlexDataNode other, Object instance) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(instance, "instance");
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void initWith$lib_modelx(ProtoReader reader, InterfaceC21248017yl combinedMeta) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(combinedMeta, "combinedMeta");
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public JsonObject toJsonObject(Gson gson, Object instance) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(instance, "instance");
        return new JsonObject();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
    public void initWith(ProtoReader reader, InterfaceC21248117ym<?> modelMeta) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(modelMeta, "modelMeta");
        throw new UnsupportedOperationException();
    }
}
