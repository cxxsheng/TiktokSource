package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* loaded from: classes34.dex */
public interface ISchemaHandler<T extends BaseSchemaModel> extends IBaseSchemaHandler<T> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    boolean canHandle(Uri uri);

    boolean handle(Context context, Uri uri, T t2);
}
