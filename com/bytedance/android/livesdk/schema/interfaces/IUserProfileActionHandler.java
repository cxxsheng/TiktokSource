package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IUserProfileActionHandler<T extends BaseSchemaModel> extends IBaseSchemaHandler<T> {
    boolean handleUserProfile(Context context, String str, String str2, Map<String, String> map);
}
