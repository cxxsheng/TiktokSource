package com.ss.android.ugc.aweme.paas_adapter;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class RoomControllerConfigDefault implements IRoomControllerConfig {
    public static volatile RoomControllerConfigDefault LIZ;

    public static RoomControllerConfigDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (RoomControllerConfigDefault.class) {
                if (LIZ == null) {
                    LIZ = new RoomControllerConfigDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.paas_adapter.IRoomControllerConfig
    public final List<String> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
