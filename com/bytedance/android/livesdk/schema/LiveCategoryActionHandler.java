package com.bytedance.android.livesdk.schema;

import X.C1566205xx;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.CategorySchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveCategoryActionHandler implements IBaseSchemaHandler<CategorySchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return TextUtils.equals("webcast_category", host);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, CategorySchemaModel categorySchemaModel) {
        String category;
        String type = null;
        if (categorySchemaModel != null) {
            type = categorySchemaModel.getType();
        }
        if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "video_or_audio")) {
            if (categorySchemaModel == null || (category = categorySchemaModel.getCategory()) == null || Intrinsics.areEqual(category, "")) {
                category = "0";
            }
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).openVideoCategoryDialog(context, category);
            return true;
        }
        return false;
    }
}
