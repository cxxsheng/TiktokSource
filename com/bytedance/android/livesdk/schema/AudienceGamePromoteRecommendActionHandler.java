package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1427830n9O;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.AudienceGamePromoteRecommendSchemaModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes25.dex */
public final class AudienceGamePromoteRecommendActionHandler implements IBaseSchemaHandler<AudienceGamePromoteRecommendSchemaModel> {
    public static final C1427830n9O Companion = new Object() { // from class: X.0n9O
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_gamecp_audience_recommend");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, AudienceGamePromoteRecommendSchemaModel audienceGamePromoteRecommendSchemaModel) {
        String string;
        Uri uri;
        String enterFrom;
        InterfaceC1162204Zt<Room> room;
        Uri uri2;
        if (audienceGamePromoteRecommendSchemaModel == null || (uri2 = audienceGamePromoteRecommendSchemaModel.getUri()) == null || (string = uri2.toString()) == null) {
            string = "null";
        }
        ALogger.i("AudienceGamePromoteRecommendActionHandler", string);
        Room value = null;
        if (audienceGamePromoteRecommendSchemaModel != null) {
            uri = audienceGamePromoteRecommendSchemaModel.getUri();
        } else {
            uri = null;
        }
        if (uri == null || (enterFrom = audienceGamePromoteRecommendSchemaModel.getEnterFrom()) == null || enterFrom.length() == 0) {
            return false;
        }
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            }
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("enter_from", enterFrom);
            pairArr[1] = TuplesKt.to("start_page", enterFrom);
            String reportParams = audienceGamePromoteRecommendSchemaModel.getReportParams();
            if (reportParams == null) {
                reportParams = "";
            }
            pairArr[2] = TuplesKt.to("report_params", reportParams);
            iHostGameCP.LLJLIL(context, value, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        return true;
    }
}
