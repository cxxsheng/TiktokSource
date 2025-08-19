package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.VsShowTopicDetailSchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VSShowTopicDetailActionHandler implements IBaseSchemaHandler<VsShowTopicDetailSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return TextUtils.equals("webcast_vs_show_topic_detail", host);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, VsShowTopicDetailSchemaModel vsShowTopicDetailSchemaModel) {
        final Uri uri;
        if (vsShowTopicDetailSchemaModel != null && (uri = vsShowTopicDetailSchemaModel.getUri()) != null) {
            RxBus.LIZJ().LIZ(new Object(uri) { // from class: X.0mut
                {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }
            });
            return true;
        }
        return false;
    }
}
