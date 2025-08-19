package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1449390niA;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C281090AtE;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.WordAssociateReportModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* loaded from: classes52.dex */
public final class WordAssociateReportHandler implements IBaseSchemaHandler<WordAssociateReportModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_report_room");
        }
        return false;
    }

    private final void logReport(Room room, String str) {
        String ownerUserIdString;
        HashMap map = new HashMap();
        map.put("report_type", "report_anchor");
        map.put("request_page", str);
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("to_user_id", ownerUserIdString);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", map, C274780Aj3.class, Room.class);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, WordAssociateReportModel wordAssociateReportModel) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        User owner;
        if (wordAssociateReportModel != null) {
            C1449390niA c1449390niALIZ = C281090AtE.LIZ();
            if (c1449390niALIZ != null) {
                c1449390niALIZ.LJIIIIZZ("webcast_report_room");
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null && (owner = value2.getOwner()) != null) {
                String requestPage = wordAssociateReportModel.getRequestPage();
                if (requestPage == null) {
                    requestPage = "";
                }
                IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
                if (iReportService != null) {
                    iReportService.report(ReportConstant$BusinessSource.InputPanel, owner, value, requestPage, "reportSource", requestPage, null);
                }
                logReport(value, requestPage);
                if (c1449390niALIZ != null) {
                    c1449390niALIZ.LJII();
                    c1449390niALIZ.LJI();
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
