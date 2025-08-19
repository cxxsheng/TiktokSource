package com.ss.android.ugc.aweme.net;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonKt;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class ModelCheckerTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, TypeToken<T> typeToken) {
        if (!ModelChecker.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        ModelChecker.initRequiredFieldMap(typeToken.getRawType());
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new PatchTypeAdapter<T>() { // from class: com.ss.android.ugc.aweme.net.ModelCheckerTypeAdapterFactory.1
            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.base.api.ModelChecker] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                ?? r0 = (T) ((ModelChecker) delegateAdapter.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader));
                try {
                    r0.checkValid();
                    return r0;
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.ModelCheckerTypeAdapterFactory$1", "rea", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.ModelCheckerTypeAdapterFactory$1", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new JsonSyntaxException(th);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                if (t2 == null) {
                    jsonWriter.nullValue();
                } else {
                    delegateAdapter.write(jsonWriter, t2);
                }
            }

            @Override // com.google.gson.patch.PatchTypeAdapter
            public final T apply(PatchTree patchTree, T t2, Map<Object, Set<String>> map) {
                return (T) GsonKt.applyPatch(delegateAdapter, gson, patchTree, t2, map);
            }
        };
    }
}
