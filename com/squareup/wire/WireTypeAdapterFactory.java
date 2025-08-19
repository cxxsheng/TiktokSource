package com.squareup.wire;

import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class WireTypeAdapterFactory implements TypeAdapterFactory {
    public final Map<Class, Pair<Message, WireDeserializeErrorListener>> defaultValue = new HashMap();

    public void registerDefaultValue(Message message, WireDeserializeErrorListener wireDeserializeErrorListener) {
        this.defaultValue.put(message.getClass(), new Pair<>(message, wireDeserializeErrorListener));
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (rawType.equals(ByteString.class)) {
            return new ByteStringTypeAdapter();
        }
        Pair<Message, WireDeserializeErrorListener> pair = this.defaultValue.get(rawType);
        if (pair != null) {
            return new DefaultValueMessageTypeAdapter(gson, typeToken, "", (Message) pair.first, (WireDeserializeErrorListener) pair.second);
        }
        if (Message.class.isAssignableFrom(rawType)) {
            return new MessageTypeAdapter(gson, typeToken);
        }
        return null;
    }
}
