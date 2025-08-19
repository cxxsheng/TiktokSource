package com.bytedance.android.livesdk.schema;

import X.C12ZP;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.AudienceGamePromoteDetailSchemaModel;

/* loaded from: classes35.dex */
public final class AudienceGamePromoteDetailActionHandler implements IBaseSchemaHandler<AudienceGamePromoteDetailSchemaModel> {
    public static final C12ZP Companion = new Object() { // from class: X.12ZP
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_gamecp_audience_detail");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r9, com.bytedance.android.livesdk.schema.model.AudienceGamePromoteDetailSchemaModel r10) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.AudienceGamePromoteDetailActionHandler.handle(android.content.Context, com.bytedance.android.livesdk.schema.model.AudienceGamePromoteDetailSchemaModel):boolean");
    }
}
