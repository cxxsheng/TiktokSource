package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model;

import X.C2185531AYq;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoRedPacketSendParams extends RedPacketSendParams {
    public static final C2185531AYq Companion = new Object() { // from class: X.1AYq
    };
    public final String authorUid;
    public int channel;
    public final String videoCoverUrl;
    public final String videoItemId;

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final int getChannel() {
        return this.channel;
    }

    public final String getVideoCoverUrl() {
        return this.videoCoverUrl;
    }

    public final String getVideoItemId() {
        return this.videoItemId;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams
    public boolean isValid() {
        return StringUtilsKt.isNonNullOrEmpty(this.videoItemId);
    }

    public final void setChannel(int i) {
        this.channel = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRedPacketSendParams(String str, String authorUid, String videoCoverUrl) {
        super("", "", false);
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        Intrinsics.checkNotNullParameter(videoCoverUrl, "videoCoverUrl");
        this.videoItemId = str;
        this.authorUid = authorUid;
        this.videoCoverUrl = videoCoverUrl;
        this.channel = 1;
    }
}
