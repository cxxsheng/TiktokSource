package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C306200Bsd;
import X.C306220Bsf;
import X.InterfaceC1162204Zt;
import X.InterfaceC306210Bse;
import X.InterfaceC308780Bwn;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OpenPlayModePanelActionHandler implements IBaseSchemaHandler<C306200Bsd> {
    public static final C306220Bsf Companion = new Object() { // from class: X.0Bsf
    };
    public static final String GUEST_BATTLE_PANEL = "interact_guest_battle";
    public static final String INTERACT_GUEST_BATTLE_SETTING = "interact_guest_battle_setting";
    public static final int IS_LINK_ROOM_FIGHT_MATCH = 1;
    public static final String LINK_ROOM_FIGHT_PANEL = "interact_room_battle";
    public static final String TEAM_FIGHT_PANEL = "interact_team_fight";

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual("webcast_open_play_mode_panel", host);
    }

    private final void tryOpenGuestBattlePanel(C306200Bsd c306200Bsd) {
        String source = c306200Bsd.getSource();
        if (source == null) {
            source = "activity";
        }
        InterfaceC306210Bse interfaceC306210BseGuestBattleService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleService();
        if (interfaceC306210BseGuestBattleService != null) {
            interfaceC306210BseGuestBattleService.LIZJ(source);
        }
    }

    private final void tryOpenGuestBattleSettingPanel(C306200Bsd c306200Bsd) {
        String source = c306200Bsd.getSource();
        if (source == null) {
            source = "activity";
        }
        InterfaceC306210Bse interfaceC306210BseGuestBattleService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleService();
        if (interfaceC306210BseGuestBattleService != null) {
            interfaceC306210BseGuestBattleService.LIZLLL(source);
        }
    }

    private final void tryOpenTeamFightPanel(C306200Bsd c306200Bsd) {
        String source = c306200Bsd.getSource();
        if (source == null) {
            source = "activity";
        }
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null) {
            interfaceC308780BwnTeamFightService.J(source);
        }
    }

    private final void tryOpenLinkRoomFightPanel(C306200Bsd c306200Bsd) {
        int iIntValue;
        String source = c306200Bsd.getSource();
        if (source == null) {
            source = "activity";
        }
        Integer numLIZ = c306200Bsd.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        String strLIZIZ = c306200Bsd.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = LiveAudienceAvatarConfig.DEFAULT;
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsKt.mapOf(TuplesKt.to("request_page", source), TuplesKt.to("match_type", String.valueOf(iIntValue)), TuplesKt.to("request_source", strLIZIZ)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C306200Bsd c306200Bsd) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Long lValueOf;
        String type;
        if (context == null) {
            ALogger.e("OpenPlayModePanelActionHandler", "error, context is null");
            return true;
        }
        String type2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (lValueOf = Long.valueOf(value.getRoomId())) != null && lValueOf.longValue() > 0) {
            if (c306200Bsd != null && (type = c306200Bsd.getType()) != null) {
                switch (type.hashCode()) {
                    case -1435945641:
                        if (type.equals(TEAM_FIGHT_PANEL)) {
                            tryOpenTeamFightPanel(c306200Bsd);
                            return true;
                        }
                        break;
                    case -1331214983:
                        if (type.equals(INTERACT_GUEST_BATTLE_SETTING)) {
                            tryOpenGuestBattleSettingPanel(c306200Bsd);
                            return true;
                        }
                        break;
                    case -253527960:
                        if (type.equals(GUEST_BATTLE_PANEL)) {
                            tryOpenGuestBattlePanel(c306200Bsd);
                            return true;
                        }
                        break;
                    case 408060947:
                        if (type.equals(LINK_ROOM_FIGHT_PANEL)) {
                            tryOpenLinkRoomFightPanel(c306200Bsd);
                            return true;
                        }
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported type ");
            if (c306200Bsd != null) {
                type2 = c306200Bsd.getType();
            }
            sb.append(type2);
            ALogger.e("OpenPlayModePanelActionHandler", StringBuilderCache.release(sb));
            return true;
        }
        ALogger.e("OpenPlayModePanelActionHandler", "error, room id is null");
        return true;
    }
}
