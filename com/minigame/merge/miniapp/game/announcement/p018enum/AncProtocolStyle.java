package com.minigame.merge.miniapp.game.announcement.p018enum;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public enum AncProtocolStyle {
    CERT_PROTOCOL("https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/auth-service-protocol.html"),
    USER_PROTOCOL("https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-user-service-protocol.html"),
    PRIVACY_PROTOCOL("https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-privacy-policy.html"),
    SERVICE_PROTOCOL("");

    public String protocolUri;

    public final String getProtocolUri() {
        return this.protocolUri;
    }

    public final void setProtocolUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.protocolUri = str;
    }

    public final void setProtocol(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.protocolUri = url;
    }

    AncProtocolStyle(String str) {
        this.protocolUri = str;
    }
}
