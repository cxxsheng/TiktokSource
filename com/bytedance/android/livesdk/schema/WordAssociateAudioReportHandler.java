package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C07FU;
import X.C07R6;
import X.C1449390niA;
import X.C281090AtE;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.WordAssociateAudioReportSchemaModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes52.dex */
public final class WordAssociateAudioReportHandler implements IBaseSchemaHandler<WordAssociateAudioReportSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_audio_report");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, WordAssociateAudioReportSchemaModel wordAssociateAudioReportSchemaModel) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (wordAssociateAudioReportSchemaModel == null) {
            return false;
        }
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJIIIIZZ("webcast_audio_report");
        }
        if (!C07FU.LIZ.getValue().LIZIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a553);
            return false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && context != null) {
            C07R6.LIZIZ(context, value);
        }
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJII();
            c1449390niALIZ.LJI();
        }
        return true;
    }
}
