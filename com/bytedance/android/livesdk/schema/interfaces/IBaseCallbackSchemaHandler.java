package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* loaded from: classes34.dex */
public interface IBaseCallbackSchemaHandler<T extends BaseSchemaModel, R> extends IBaseSchemaHandler<T> {

    public interface SchemaCallback<R> {
        void onComplete();

        void onFailure(Throwable th);

        void onSuccess(Integer num, R r);
    }

    Boolean handle(Context context, T t2, SchemaCallback<R> schemaCallback);

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    boolean handle(Context context, T t2);

    public static final class DefaultImpls {
        public static <T extends BaseSchemaModel, R> boolean handle(IBaseCallbackSchemaHandler<T, R> iBaseCallbackSchemaHandler, Context context, T t2) {
            Boolean boolHandle = iBaseCallbackSchemaHandler.handle(context, t2, null);
            if (boolHandle != null) {
                return boolHandle.booleanValue();
            }
            return false;
        }
    }
}
