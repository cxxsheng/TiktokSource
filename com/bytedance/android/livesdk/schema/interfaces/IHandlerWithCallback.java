package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* loaded from: classes52.dex */
public interface IHandlerWithCallback<T extends BaseSchemaModel> extends IBaseSchemaHandler<T> {
    boolean handleAction(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);
}
