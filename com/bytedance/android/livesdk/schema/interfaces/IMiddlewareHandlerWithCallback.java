package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* loaded from: classes25.dex */
public interface IMiddlewareHandlerWithCallback<T extends BaseSchemaModel> extends IHandlerWithCallback<T>, ISchemaHandler<T> {

    /* renamed from: com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T extends BaseSchemaModel> {
        public static Fragment $default$getLiveLynxFragment(IMiddlewareHandlerWithCallback iMiddlewareHandlerWithCallback, Context context, String str) {
            return null;
        }
    }

    Fragment getLiveLynxFragment(Context context, String str);
}
