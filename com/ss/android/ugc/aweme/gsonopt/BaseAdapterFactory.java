package com.ss.android.ugc.aweme.gsonopt;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

/* loaded from: classes53.dex */
public abstract class BaseAdapterFactory implements TypeAdapterFactory {

    public static class TestTypeAdapter extends BaseAdapter {
        @Override // com.ss.android.ugc.aweme.gsonopt.BaseAdapter
        public final void LIZ() {
        }

        @Override // com.ss.android.ugc.aweme.gsonopt.BaseAdapter
        public final void LIZIZ() {
        }
    }

    public abstract BaseAdapter LIZ();

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (typeToken != null && (typeToken.getType() instanceof Class)) {
            ((Class) typeToken.getType()).getName().replace(".", "/");
            BaseAdapter baseAdapterLIZ = LIZ();
            if (baseAdapterLIZ != null) {
                return baseAdapterLIZ;
            }
            return null;
        }
        return null;
    }
}
