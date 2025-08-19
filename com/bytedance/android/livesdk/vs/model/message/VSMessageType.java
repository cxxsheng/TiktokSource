package com.bytedance.android.livesdk.vs.model.message;

/* loaded from: classes34.dex */
public final class VSMessageType {
    public static final VSMessageType INSTANCE = new VSMessageType();
    public static final VSMessageDescriptor LIZ = new VSMessageDescriptor("WebcastVsPanelMessage");
    public static final VSMessageDescriptor LIZIZ = new VSMessageDescriptor("WebcastRoomVerifyMessage");
    public static final VSMessageDescriptor LIZJ = new VSMessageDescriptor("WebcastShowChatMessage");
    public static final VSMessageDescriptor LIZLLL = new VSMessageDescriptor("WebcastChatMessage");
    public static final VSMessageDescriptor LJ = new VSMessageDescriptor("WebcastScreenChatMessage");
    public static final VSMessageDescriptor LJFF = new VSMessageDescriptor("WebcastAudioChatMessage");
    public static final VSMessageDescriptor LJI = new VSMessageDescriptor("WebcastVsInteractiveMessage");
    public static final VSMessageDescriptor LJII = new VSMessageDescriptor("WebcastInRoomBannerMessage");
    public static final VSMessageDescriptor LJIIIIZZ = new VSMessageDescriptor("WebcastActivityInteractiveMessage");
    public static final VSMessageDescriptor LJIIIZ = new VSMessageDescriptor("WebcastShowMultiCameraChangeMessage");
    public static final VSMessageDescriptor LJIIJ = new VSMessageDescriptor("WebcastVsLinkRoomMessage");
    public static final VSMessageDescriptor LJIIJJI = new VSMessageDescriptor("WebcastMatchHighLightPointMessage");
    public static final VSMessageDescriptor LJIIL = new VSMessageDescriptor("WebcastVsSwitchControlMessage");
    public static final VSMessageDescriptor LJIILIIL = new VSMessageDescriptor("WebcastPaidLiveDataMessage");

    public final VSMessageDescriptor getACTIVITY_INTERACTIVE_MESSAGE() {
        return LJIIIIZZ;
    }

    public final VSMessageDescriptor getAUDIO_CHAT() {
        return LJFF;
    }

    public final VSMessageDescriptor getCHAT() {
        return LIZLLL;
    }

    public final VSMessageDescriptor getIN_ROOM_BANNER_MESSAGE() {
        return LJII;
    }

    public final VSMessageDescriptor getMATCHLIVE_HIGHLIGHT_POINT_MESSAGE() {
        return LJIIJJI;
    }

    public final VSMessageDescriptor getPAID_LIVE_DATA_MESSAGE() {
        return LJIILIIL;
    }

    public final VSMessageDescriptor getROOM_VERIFY() {
        return LIZIZ;
    }

    public final VSMessageDescriptor getSCREEN() {
        return LJ;
    }

    public final VSMessageDescriptor getSHOW_VS_CAMERA_MESSAGE() {
        return LJIIIZ;
    }

    public final VSMessageDescriptor getVS_CHAT() {
        return LIZJ;
    }

    public final VSMessageDescriptor getVS_INTERACTIVE_MESSAGE() {
        return LJI;
    }

    public final VSMessageDescriptor getVS_LINK_ROOM_MESSAGE() {
        return LJIIJ;
    }

    public final VSMessageDescriptor getVS_PANEL_MESSAGE() {
        return LIZ;
    }

    public final VSMessageDescriptor getVS_SWITCH_CONTROL_MESSAGE() {
        return LJIIL;
    }
}
