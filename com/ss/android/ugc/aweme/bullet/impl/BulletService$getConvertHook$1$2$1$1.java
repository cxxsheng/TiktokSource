package com.ss.android.ugc.aweme.bullet.impl;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BulletService$getConvertHook$1$2$1$1 extends SchemaInterceptor {
    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        String string = schemaData.getOriginUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Uri uri = Uri.parse(iGoldBoosterServiceLIZ.appendBulletParams(string));
        Intrinsics.checkNotNull(uri);
        schemaData.LIZIZ(uri);
        return true;
    }
}
