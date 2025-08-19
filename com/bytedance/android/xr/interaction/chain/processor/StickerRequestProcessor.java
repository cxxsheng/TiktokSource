package com.bytedance.android.xr.interaction.chain.processor;

import X.C0G77;
import X.C1822350xPi;
import X.C1822560xQ3;
import X.C1822970xQi;
import X.C1822990xQk;
import X.C1823060xQr;
import X.C1823160xR1;
import X.C1823170xR2;
import X.InterfaceC1822790xQQ;
import X.InterfaceC1823070xQs;
import X.InterfaceC700130RRo;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickerRequestProcessor implements InterfaceC1823070xQs {
    public boolean LIZ;

    @Override // X.InterfaceC1823070xQs
    public final void LJ() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1823070xQs
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZIZ(InterfaceC1822790xQQ operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }

    @Override // X.InterfaceC1823070xQs
    public final void LJFF(InterfaceC1822790xQQ operator) throws NumberFormatException {
        long j;
        C0G77 configure;
        String str;
        ServerRoom serverRoom;
        String roomId;
        Intrinsics.checkNotNullParameter(operator, "operator");
        C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
        C1822350xPi c1822350xPiLJ = operator.LJ();
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        C1822970xQi c1822970xQi = (C1822970xQi) operation;
        ArrayList arrayList = new ArrayList();
        Long l = c1822990xQkLIZLLL.LJII;
        if (l != null) {
            arrayList.add(Long.valueOf(l.longValue()));
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deal sticker: ");
        sb.append(c1822970xQi.LJIILL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerRequestProcessor", StringBuilderCache.release(sb), 1);
        if (c1822990xQkLIZLLL.LIZ != null && XRStickerOpServiceWrapper.LIZ != null) {
            long j2 = c1822970xQi.LIZIZ;
            XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
                j = Long.parseLong(roomId);
            } else {
                j = -1;
            }
            String str2 = c1822970xQi.LJIILL;
            String str3 = c1822970xQi.LJIILJJIL;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            InterfaceC700130RRo interfaceC700130RRo = c1822990xQkLIZLLL.LIZLLL;
            if (interfaceC700130RRo != null && (configure = interfaceC700130RRo.getConfigure()) != null && (str = configure.LIZ) != null) {
                str4 = str;
            }
            XRStickerOpServiceWrapper.LIZJ(j2, j, str2, str3, str4, arrayList, c1822970xQi.LJIIJJI, new ALambdaS351S0300000_36(c1822990xQkLIZLLL, c1822970xQi, c1822350xPiLJ, 1));
        }
        operator.proceed();
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ, Reply reply) {
        C1823160xR1.LIZ(interfaceC1822790xQQ, reply);
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }
}
