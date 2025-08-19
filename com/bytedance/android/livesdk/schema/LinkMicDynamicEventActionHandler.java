package com.bytedance.android.livesdk.schema;

import X.C1449500niL;
import X.C1449510niM;
import X.InterfaceC314510CEk;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* loaded from: classes25.dex */
public final class LinkMicDynamicEventActionHandler implements IBaseSchemaHandler<C1449500niL> {
    public static final C1449510niM Companion = new Object() { // from class: X.0niM
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_linkmic_dynamic_event");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1449500niL c1449500niL) {
        String bizId;
        if (c1449500niL != null) {
            bizId = c1449500niL.getBizId();
        } else {
            bizId = null;
        }
        ALogger.i("LinkMicDynamicEventAction", bizId);
        if (c1449500niL == null || c1449500niL.getBizId() == null) {
            return false;
        }
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3(c1449500niL.getBizId(), GsonProtectorUtils.toJsonTree(new Gson(), c1449500niL).getAsJsonObject(), "schema_event", false);
        }
        return true;
    }
}
