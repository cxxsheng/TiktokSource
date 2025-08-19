package com.ss.android.ugc.aweme.commerce.sdk.anchor.api;

import X.C1028350cl4;
import X.C346540DbV;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class ApplyAnchorRedPacketResponse extends CommerceBaseResponse {

    @SerializedName("red_packet_banner")
    public final C346540DbV banner;

    @SerializedName("red_packet_toast")
    public final C1028350cl4 feedItemAnchors;

    public final C346540DbV getBanner() {
        return this.banner;
    }

    public final C1028350cl4 getFeedItemAnchors() {
        return this.feedItemAnchors;
    }
}
