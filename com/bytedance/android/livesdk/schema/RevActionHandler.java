package com.bytedance.android.livesdk.schema;

import X.C1486650ogG;
import X.C281710AuE;
import X.InterfaceC1449450niG;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;

/* loaded from: classes25.dex */
public final class RevActionHandler implements IBaseSchemaHandler<C281710AuE> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        InterfaceC1449450niG interfaceC1449450niG;
        if (uri == null || (interfaceC1449450niG = (InterfaceC1449450niG) C1486650ogG.LIZLLL(InterfaceC1449450niG.class)) == null) {
            return false;
        }
        return interfaceC1449450niG.LLJILJIL(uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C281710AuE c281710AuE) {
        InterfaceC1449450niG interfaceC1449450niG;
        Uri uri;
        if (context != null && (interfaceC1449450niG = (InterfaceC1449450niG) C1486650ogG.LIZLLL(InterfaceC1449450niG.class)) != null && c281710AuE != null && (uri = c281710AuE.getUri()) != null) {
            interfaceC1449450niG.C0(context, uri);
        }
        return false;
    }
}
