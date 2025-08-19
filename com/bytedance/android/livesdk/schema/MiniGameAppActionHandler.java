package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1606010rmm;
import X.C277080Aml;
import X.C283510Ax8;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.HashMap;

/* loaded from: classes52.dex */
public final class MiniGameAppActionHandler implements IBaseSchemaHandler<C283510Ax8> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_mini_game_app");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C283510Ax8 c283510Ax8) {
        String strLIZ;
        String schema;
        IHostLiveAd iHostLiveAdLJIILIIL;
        Boolean boolOpenMiniApp;
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        HashMap mapLJ = C277080Aml.LJ(value);
        if (c283510Ax8 == null || (strLIZ = c283510Ax8.LIZ()) == null) {
            strLIZ = "";
        }
        mapLJ.put(Scene.SCENE_SERVICE, strLIZ);
        mapLJ.put("enterFrom", "ad");
        if (c283510Ax8 != null && (schema = c283510Ax8.getSchema()) != null && (iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL()) != null && (boolOpenMiniApp = iHostLiveAdLJIILIIL.openMiniApp(context, schema, true, mapLJ)) != null) {
            return boolOpenMiniApp.booleanValue();
        }
        return false;
    }
}
