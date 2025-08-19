package com.tananaev.jsonpatch.gson;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.tananaev.jsonpatch.operation.AbsOperation;
import com.tananaev.jsonpatch.operation.AddOperation;
import com.tananaev.jsonpatch.operation.MoveOperation;
import com.tananaev.jsonpatch.operation.RemoveOperation;
import com.tananaev.jsonpatch.operation.ReplaceOperation;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public class AbsOperationDeserializer implements JsonDeserializer<AbsOperation> {
    private Type getType(String str) {
        if ("add".equals(str)) {
            return AddOperation.class;
        }
        if ("move".equals(str)) {
            return MoveOperation.class;
        }
        if ("remove".equals(str)) {
            return RemoveOperation.class;
        }
        if ("replace".equals(str)) {
            return ReplaceOperation.class;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operation ");
        sb.append(str);
        sb.append(" not supported");
        throw new JsonSyntaxException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public AbsOperation deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return (AbsOperation) jsonDeserializationContext.deserialize(jsonElement, getType(jsonElement.getAsJsonObject().getAsJsonPrimitive("op").getAsString()));
    }
}
