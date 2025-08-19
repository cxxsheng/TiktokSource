package com.bytedance.minigame.merge.appbase.service.protocol.storage.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetStorageInfoResult extends BaseStorageResult {
    public final long currentSize;
    public final List<String> keys;
    public final long limitSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetStorageInfoResult(boolean z, long j, long j2, List<String> keys) {
        super(z);
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.currentSize = j;
        this.limitSize = j2;
        this.keys = keys;
    }
}
