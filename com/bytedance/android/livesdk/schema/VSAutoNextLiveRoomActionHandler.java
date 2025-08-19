package com.bytedance.android.livesdk.schema;

import X.AnonymousClass0772;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.VsAutoNextSchemaModel;

/* loaded from: classes34.dex */
public final class VSAutoNextLiveRoomActionHandler implements IBaseSchemaHandler<VsAutoNextSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return TextUtils.equals("webcast_vs_auto_next_live_room", host);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, VsAutoNextSchemaModel vsAutoNextSchemaModel) {
        Uri uri;
        if (vsAutoNextSchemaModel != null && (uri = vsAutoNextSchemaModel.getUri()) != null) {
            RxBus.LIZJ().LIZ(new AnonymousClass0772(uri));
            return true;
        }
        return false;
    }
}
