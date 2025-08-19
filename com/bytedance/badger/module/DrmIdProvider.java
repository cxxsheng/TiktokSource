package com.bytedance.badger.module;

import android.content.Context;
import android.media.MediaDrm;
import com.bytedance.badger.data.BadgerResult;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class DrmIdProvider extends BadgerModuleBase {
    @Override // com.bytedance.badger.module.BadgerModuleBase
    public String getName() {
        return "drm_id";
    }

    @Override // com.bytedance.badger.module.BadgerModuleBase
    public final BadgerResult LIZ(Context context) {
        byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
        Intrinsics.checkExpressionValueIsNotNull(propertyByteArray, "mediaDrm.getPropertyByte…ROPERTY_DEVICE_UNIQUE_ID)");
        StringBuilder sb = new StringBuilder(propertyByteArray.length * 2);
        for (byte b : propertyByteArray) {
            int i = b & 255;
            sb.append("0123456789abcdef".charAt(i >> 4));
            sb.append("0123456789abcdef".charAt(i & 15));
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
        return new BadgerResult.Success(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("drm_id", string)));
    }
}
