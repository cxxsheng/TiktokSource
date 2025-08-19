package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* loaded from: classes25.dex */
public interface IBaseSchemaHandler<T extends BaseSchemaModel> {
    boolean canHandle(Uri uri);

    boolean handle(Context context, T t2);
}
