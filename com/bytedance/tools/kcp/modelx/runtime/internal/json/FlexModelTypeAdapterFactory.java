package com.bytedance.tools.kcp.modelx.runtime.internal.json;

import X.InterfaceC21248317yo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class FlexModelTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Class<? super T> rawType = typeToken.getRawType();
        if (FlexDataNode.class.isAssignableFrom(rawType)) {
            Intrinsics.checkNotNull(rawType);
            return new FlexDataNodeTypeAdapterImpl(rawType);
        }
        if (InterfaceC21248317yo.class.isAssignableFrom(rawType)) {
            Intrinsics.checkNotNull(rawType);
            return new FlexModelTypeAdapterImpl(gson, rawType, this);
        }
        return null;
    }
}
