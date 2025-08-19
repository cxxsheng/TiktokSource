package com.bytedance.tools.kcp.modelx.runtime.internal.json;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FlexDataNodeTypeAdapterImpl extends TypeAdapter<FlexDataNode> {
    public final Class<?> LIZ;

    public FlexDataNodeTypeAdapterImpl(Class<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.tools.kcp.modelx.runtime.FlexDataNode, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final FlexDataNode com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        JsonElement jsonElement = Streams.parse(in);
        if (jsonElement.isJsonNull()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexDataNode cannot be deserialized: ");
        sb.append(jsonElement);
        sb.append(", ");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, FlexDataNode flexDataNode) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (flexDataNode == null) {
            out.nullValue();
        } else {
            out.beginObject();
            out.endObject();
        }
    }
}
