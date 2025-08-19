package com.bytedance.tools.kcp.modelx.runtime.internal.json;

import X.C07WH;
import X.C21247217yd;
import X.C21247317ye;
import X.C21247417yf;
import X.C21247717yi;
import X.C21247817yj;
import X.InterfaceC21248017yl;
import X.InterfaceC21248117ym;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FlexModelTypeAdapterImpl<T> extends TypeAdapter<T> {
    public final Gson LIZ;
    public final Class<?> LIZIZ;
    public final FlexModelTypeAdapterFactory LIZJ;
    public TypeAdapter<Object> LIZLLL;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
        ReflectiveFlexDataNode reflectiveFlexDataNode;
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        JsonElement jsonElement = Streams.parse(in);
        Intrinsics.checkNotNull(jsonElement);
        if (jsonElement.isJsonNull()) {
            return null;
        }
        C21247317ye c21247317ye = C21247417yf.LIZ;
        InterfaceC21248117ym<T> interfaceC21248117ymLIZ = c21247317ye.LIZ(this.LIZIZ);
        if (interfaceC21248117ymLIZ instanceof C21247717yi) {
            C21247717yi c21247717yi = (C21247717yi) interfaceC21248117ymLIZ;
            if (c21247717yi.d) {
                return GsonProtectorUtils.fromJson(this.LIZ, jsonElement, (Class) c21247717yi.a);
            }
            Gson gson = this.LIZ;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
            return c21247717yi.LIZLLL(new FlexDataNode(gson, asJsonObject, (InterfaceC21248017yl) interfaceC21248117ymLIZ));
        }
        if (interfaceC21248117ymLIZ instanceof C21247817yj) {
            C21247817yj c21247817yj = (C21247817yj) interfaceC21248117ymLIZ;
            if (!C07WH.class.isAssignableFrom(c21247817yj.a) && !c21247817yj.a.isInterface()) {
                Class<T> cls = c21247817yj.a;
                TypeAdapter<Object> delegateAdapter = this.LIZLLL;
                if (delegateAdapter == null) {
                    delegateAdapter = this.LIZ.getDelegateAdapter(this.LIZJ, TypeToken.get((Class) cls));
                    Intrinsics.checkNotNull(delegateAdapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<kotlin.Any>");
                    this.LIZLLL = delegateAdapter;
                }
                Object objFromJsonTree = delegateAdapter.fromJsonTree(jsonElement);
                if (!(objFromJsonTree instanceof FlexModel)) {
                    return objFromJsonTree;
                }
                Gson gson2 = this.LIZ;
                JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                FlexDataNode flexDataNode = new FlexDataNode(gson2, asJsonObject2, c21247317ye.LIZJ((InterfaceC21248017yl) interfaceC21248117ymLIZ));
                FlexDataNode flexDataNodeLIZ = C21247217yd.LIZ(objFromJsonTree);
                if (!(flexDataNodeLIZ instanceof ReflectiveFlexDataNode) || (reflectiveFlexDataNode = (ReflectiveFlexDataNode) flexDataNodeLIZ) == null) {
                    return objFromJsonTree;
                }
                reflectiveFlexDataNode.setupFieldValueMapFrom(flexDataNode);
                return objFromJsonTree;
            }
            Gson gson3 = this.LIZ;
            JsonObject asJsonObject3 = jsonElement.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject3, "getAsJsonObject(...)");
            return c21247817yj.LIZLLL(new FlexDataNode(gson3, asJsonObject3, c21247317ye.LIZJ((InterfaceC21248017yl) interfaceC21248117ymLIZ)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Meta not found for type: ");
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, T t2) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(out, "out");
        if (t2 == null) {
            out.nullValue();
            return;
        }
        FlexDataNode flexDataNodeLIZ = C21247217yd.LIZ(t2);
        if (flexDataNodeLIZ instanceof ReflectiveFlexDataNode) {
            ReflectiveFlexDataNode reflectiveFlexDataNode = (ReflectiveFlexDataNode) flexDataNodeLIZ;
            Class<?> cls = reflectiveFlexDataNode.flexInstance.getClass();
            TypeAdapter<Object> delegateAdapter = this.LIZLLL;
            if (delegateAdapter == null) {
                delegateAdapter = this.LIZ.getDelegateAdapter(this.LIZJ, TypeToken.get((Class) cls));
                Intrinsics.checkNotNull(delegateAdapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<kotlin.Any>");
                this.LIZLLL = delegateAdapter;
            }
            jsonObject = delegateAdapter.toJsonTree(reflectiveFlexDataNode.flexInstance).getAsJsonObject();
            Gson gson = this.LIZ;
            Intrinsics.checkNotNull(jsonObject);
            reflectiveFlexDataNode.toJsonObject(gson, t2, jsonObject);
        } else {
            jsonObject = flexDataNodeLIZ.toJsonObject(this.LIZ, t2);
        }
        Streams.write(jsonObject, out);
    }

    public FlexModelTypeAdapterImpl(Gson gson, Class<?> rawType, FlexModelTypeAdapterFactory factory) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = gson;
        this.LIZIZ = rawType;
        this.LIZJ = factory;
    }
}
