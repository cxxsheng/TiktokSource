package com.bytedance.minigame.merge.appbase.service.protocol.storage.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetStorageResult extends BaseStorageResult {
    public final String data;
    public final String dataType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetStorageResult(boolean z, String data, String dataType) {
        super(z);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        this.data = data;
        this.dataType = dataType;
    }
}
