package com.bytedance.locallife.dito.utils;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DitoPageAdapter implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        return new TypeAdapter<T>() { // from class: com.bytedance.locallife.dito.utils.DitoPageAdapter.create.1
            /* JADX WARN: Removed duplicated region for block: B:120:0x058a  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0598  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x05a1  */
            /* JADX WARN: Removed duplicated region for block: B:155:0x061a  */
            /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(com.google.gson.stream.JsonReader r55) {
                /*
                    Method dump skipped, instructions count: 1564
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.utils.DitoPageAdapter.AnonymousClass1.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(com.google.gson.stream.JsonReader):java.lang.Object");
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                delegateAdapter.write(jsonWriter, t2);
            }
        };
    }
}
