package com.bytedance.android.shopping.anchorv4.dto.adapter;

import X.C333820Cw5;
import X.C337140D3l;
import X.C337150D3m;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PackResponseDTOAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType;
        C337150D3m c337150D3m = C337140D3l.LIZ;
        C333820Cw5 c333820Cw5 = C337140D3l.LIZIZ;
        boolean z = true;
        if (c333820Cw5.LJIILJJIL() != 1 && c333820Cw5.LJIILJJIL() != 3) {
            z = false;
        }
        if (!z || gson == null) {
            return null;
        }
        if (typeToken != null) {
            rawType = typeToken.getRawType();
        } else {
            rawType = null;
        }
        if (!Intrinsics.areEqual(rawType, PackResponseDTO.class)) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, TypeToken.get(PackResponseDTO.class));
        Intrinsics.checkNotNullExpressionValue(delegateAdapter, "getDelegateAdapter(...)");
        return new PackResponseDTOAdapter(gson, delegateAdapter);
    }
}
