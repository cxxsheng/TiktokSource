package com.ss.android.ugc.aweme.shortvideo.mapping;

import X.C637020Orx;
import com.bytedance.creativex.model.mapping.OnlySerializableModelExtraAdapter;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AVChallengeExtrasAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!HashMap.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        return new OnlySerializableModelExtraAdapter(gson, (C637020Orx) AVChallengeMappingKt.LIZ.getValue());
    }
}
