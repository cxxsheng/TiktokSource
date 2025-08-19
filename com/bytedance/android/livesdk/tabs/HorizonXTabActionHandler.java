package com.bytedance.android.livesdk.tabs;

import X.C1449390niA;
import X.C1809806w9;
import X.C281090AtE;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.schema.HorizonXTabSchemaModel;
import com.bytedance.android.livesdk.vscore_api.schema.IHorizonXTabActionHandler;

/* loaded from: classes52.dex */
public final class HorizonXTabActionHandler implements IHorizonXTabActionHandler<HorizonXTabSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_horizon_xtab", uri.getHost());
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, HorizonXTabSchemaModel horizonXTabSchemaModel) {
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJIIIIZZ("webcast_horizon_xtab");
        }
        boolean zHandleXTab = handleXTab(context, horizonXTabSchemaModel);
        if (zHandleXTab && c1449390niALIZ != null) {
            c1449390niALIZ.LJII();
            c1449390niALIZ.LJI();
        }
        return zHandleXTab;
    }

    @Override // com.bytedance.android.livesdk.vscore_api.schema.IHorizonXTabActionHandler
    public boolean handleXTab(Context context, HorizonXTabSchemaModel horizonXTabSchemaModel) {
        Long lValueOf;
        Integer tabId;
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (horizonXTabSchemaModel != null && (tabId = horizonXTabSchemaModel.getTabId()) != null) {
            lValueOf = Long.valueOf(tabId.intValue());
        } else {
            lValueOf = null;
        }
        rxBusLIZJ.LIZ(new C1809806w9(lValueOf));
        return true;
    }
}
