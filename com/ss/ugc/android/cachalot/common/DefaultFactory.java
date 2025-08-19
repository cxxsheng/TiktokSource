package com.ss.ugc.android.cachalot.common;

import com.google.gson.JsonObject;

/* loaded from: classes12.dex */
public class DefaultFactory implements CachalotCardDataType {
    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return JsonObject.class;
    }
}
