package com.bytedance.platform.aio.channel.js.model;

import X.AbstractC21137117gs;
import X.C21136117gi;
import X.C21136217gj;
import X.C21136417gl;
import X.C21136517gm;
import X.C21136617gn;
import Y.AObjectS204S0200000_43;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public final class MessageAdapter implements JsonDeserializer<C21136417gl>, JsonSerializer<C21136417gl> {
    public static final /* synthetic */ int LIZJ = 0;
    public final HashMap<String, Type> LIZ;
    public final HashMap<Type, String> LIZIZ;

    public MessageAdapter() {
        HashMap<String, Type> map = new HashMap<>();
        this.LIZ = map;
        HashMap<Type, String> map2 = new HashMap<>();
        this.LIZIZ = map2;
        map.put("create_channel", C21136117gi.class);
        map2.put(C21136117gi.class, "create_channel");
        map.put("write_channel", C21136217gj.class);
        map2.put(C21136217gj.class, "write_channel");
        map.put("close_channel", C21136517gm.class);
        map2.put(C21136517gm.class, "close_channel");
        map.put("register_service", C21136617gn.class);
        map2.put(C21136617gn.class, "register_service");
    }

    @Override // com.google.gson.JsonDeserializer
    public final C21136417gl deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonArray asJsonArray = json.getAsJsonObject().getAsJsonArray("operations");
        Intrinsics.checkNotNull(asJsonArray);
        List<? extends AbstractC21137117gs> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(asJsonArray), new AObjectS204S0200000_43(this, context, 15)));
        C21136417gl c21136417gl = new C21136417gl();
        c21136417gl.LJFF(list);
        return c21136417gl;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(C21136417gl c21136417gl, Type typeOfSrc, JsonSerializationContext context) {
        C21136417gl src = c21136417gl;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonArray jsonArray = new JsonArray();
        for (Object obj : src.LJ()) {
            String str = this.LIZIZ.get(obj.getClass());
            if (str != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add(str, context.serialize(obj));
                jsonArray.add(jsonObject);
            } else {
                throw new IllegalArgumentException("object type does not match any field names");
            }
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("operations", jsonArray);
        return jsonObject2;
    }
}
