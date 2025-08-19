package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model;

import X.C1740710vI2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FeedVoipShareContent extends BaseContent {

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("hint")
    public String hint;
    public boolean remoteRoomAlive = true;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("room_id_v2")
    public String roomIdV2;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getHint() {
        return this.hint;
    }

    public final boolean getRemoteRoomAlive() {
        return this.remoteRoomAlive;
    }

    public final String getRoomIdV2() {
        return this.roomIdV2;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113fa3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setRemoteRoomAlive(boolean z) {
        this.remoteRoomAlive = z;
    }

    public final void setRoomIdV2(String str) {
        this.roomIdV2 = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
