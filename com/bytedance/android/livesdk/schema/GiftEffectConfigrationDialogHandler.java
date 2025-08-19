package com.bytedance.android.livesdk.schema;

import X.C1417490msi;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;

/* loaded from: classes25.dex */
public final class GiftEffectConfigrationDialogHandler implements IBaseSchemaHandler<C1417490msi> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_gift_face_effect_setting");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1417490msi c1417490msi) {
        IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
        if (iGiftServiceExternal != null) {
            Boolean bool = Boolean.TRUE;
            iGiftServiceExternal.openGiftEffectConfigurationDialog(context, bool, bool);
            return true;
        }
        return true;
    }
}
