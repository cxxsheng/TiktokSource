package com.bytedance.android.livesdk.schema;

import X.C1429640nCJ;
import X.C1429650nCK;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.InRoomSchemaModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class InRoomActionHandler implements IBaseSchemaHandler<InRoomSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(host, "webcast_inroom", false, 2, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, InRoomSchemaModel inRoomSchemaModel) {
        Uri uri;
        Uri uri2;
        if (inRoomSchemaModel == null || (uri = inRoomSchemaModel.getUri()) == null) {
            return false;
        }
        C1429650nCK c1429650nCKLIZIZ = C1429650nCK.LIZIZ();
        String string = uri.toString();
        C1429640nCJ c1429640nCJ = c1429650nCKLIZIZ.LIZ;
        c1429640nCJ.getClass();
        if (string == null || TextUtils.isEmpty(string) || (uri2 = Uri.parse(string)) == null) {
            return false;
        }
        if (((ConcurrentHashMap) c1429640nCJ.LIZ).get(uri2.getHost()) == null) {
            return false;
        }
        c1429650nCKLIZIZ.LIZ(uri.toString(), null);
        return true;
    }
}
