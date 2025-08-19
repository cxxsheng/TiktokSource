package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PlayModeLynxPanelConfig {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("guest_battle_schema")
    public String LIZIZ;

    @SerializedName("guest_battle_url")
    public String LIZJ;

    @SerializedName("room_battle_schema")
    public String LIZLLL;

    @SerializedName("room_battle_url")
    public String LJ;

    @SerializedName("room_history_schema")
    public String LJFF;

    @SerializedName("room_history_url")
    public String LJI;

    @SerializedName("guest_battle_open_panel_url")
    public String guestBattleOpenPanelUrl;

    public PlayModeLynxPanelConfig(boolean z, String guestBattleSchema, String guestBattleUrl, String guestBattleOpenPanelUrl, String crossRoomSchema, String crossRoomUrl, String roomHistorySchema, String roomHistoryUrl) {
        Intrinsics.checkNotNullParameter(guestBattleSchema, "guestBattleSchema");
        Intrinsics.checkNotNullParameter(guestBattleUrl, "guestBattleUrl");
        Intrinsics.checkNotNullParameter(guestBattleOpenPanelUrl, "guestBattleOpenPanelUrl");
        Intrinsics.checkNotNullParameter(crossRoomSchema, "crossRoomSchema");
        Intrinsics.checkNotNullParameter(crossRoomUrl, "crossRoomUrl");
        Intrinsics.checkNotNullParameter(roomHistorySchema, "roomHistorySchema");
        Intrinsics.checkNotNullParameter(roomHistoryUrl, "roomHistoryUrl");
        this.LIZ = z;
        this.LIZIZ = guestBattleSchema;
        this.LIZJ = guestBattleUrl;
        this.guestBattleOpenPanelUrl = guestBattleOpenPanelUrl;
        this.LIZLLL = crossRoomSchema;
        this.LJ = crossRoomUrl;
        this.LJFF = roomHistorySchema;
        this.LJI = roomHistoryUrl;
    }
}
