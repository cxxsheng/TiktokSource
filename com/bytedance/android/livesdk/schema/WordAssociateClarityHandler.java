package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1449390niA;
import X.C281090AtE;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.WordAssociateClarityModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes52.dex */
public final class WordAssociateClarityHandler implements IBaseSchemaHandler<WordAssociateClarityModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_audience_clarity");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, WordAssociateClarityModel wordAssociateClarityModel) {
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        DataCenter value;
        if (wordAssociateClarityModel == null) {
            return false;
        }
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJIIIIZZ("webcast_audience_clarity");
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a072);
            return false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epZl1 = roomContextLIZLLL.zl1()) != null && (value = interfaceC1702406epZl1.getValue()) != null && context != null) {
            AudienceVideoResolutionManager.LJJII(context, value);
        }
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJII();
            c1449390niALIZ.LJI();
        }
        return true;
    }
}
