package com.bytedance.android.livesdk.schema;

import X.C1424060n3J;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveMusicEffectHandler implements IBaseSchemaHandler<C1424060n3J> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "webcast_music_effect");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1424060n3J c1424060n3J) {
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0n3I
        });
        return true;
    }
}
