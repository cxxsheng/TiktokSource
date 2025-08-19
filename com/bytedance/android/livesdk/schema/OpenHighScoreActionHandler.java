package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C308250Bvw;
import X.C308260Bvx;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OpenHighScoreActionHandler implements IBaseSchemaHandler<C308250Bvw> {
    public static final C308260Bvx Companion = new Object() { // from class: X.0Bvx
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual("webcast_open_hight_score", host);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C308250Bvw c308250Bvw) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Long lValueOf;
        String strLIZIZ;
        String string;
        if (context == null) {
            ALogger.e("OpenHighScoreActionHandler", "error, context is null");
            return true;
        }
        String requestPage = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (lValueOf = Long.valueOf(value.getRoomId())) != null && lValueOf.longValue() > 0) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                if (c308250Bvw != null) {
                    strLIZIZ = c308250Bvw.LIZIZ();
                    string = Long.valueOf(c308250Bvw.LIZ()).toString();
                    requestPage = c308250Bvw.getRequestPage();
                } else {
                    strLIZIZ = null;
                    string = null;
                }
                iKtvService.showHighScoreSongListDialog(context, strLIZIZ, string, requestPage);
            }
            return true;
        }
        ALogger.e("OpenHighScoreActionHandler", "error, room id is null");
        return true;
    }
}
