package com.bytedance.ies.bullet.service.sdk.param;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UrlParam extends Param<Uri> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Uri value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    public UrlParam(Uri uri) {
        super(uri);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Uri stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        Uri uri = Uri.parse(string);
        if (uri.isAbsolute() && uri.isHierarchical()) {
            return uri;
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UrlParam(ISchemaData data, String key) {
        this(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, null);
    }
}
