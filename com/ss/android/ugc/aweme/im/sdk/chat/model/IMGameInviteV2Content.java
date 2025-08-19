package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.content.res.Resources;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMGameInviteV2Content extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("room_status")
    public int roomStatus = 1;

    @SerializedName("cover_img")
    public String coverImg = "";

    @SerializedName("room_info")
    public String roomInfo = "";

    @SerializedName("game_id")
    public String gameId = "";

    @SerializedName("scheme")
    public String scheme = "";

    @SerializedName("game_name")
    public String gameName = "";

    @JvmStatic
    public static final IMGameInviteV2Content fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final int getStatus() {
        return this.roomStatus;
    }

    public final String getGameId() {
        String str = this.gameId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getRoomInfo() {
        String str = this.roomInfo;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean needUpdateStatus() {
        if (this.roomStatus < 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LJFF().getString(R.string.__res_0x7f11402b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getTitle() {
        return C1740710vI2.LJFF().getString(R.string.__res_0x7f114025, this.gameName);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        String str;
        String str2 = this.roomInfo;
        if (str2 == null || str2.length() == 0 || (str = this.scheme) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setStatus(int i) {
        this.roomStatus = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void copyFrom(BaseContent baseContent) {
        super.copyFrom(baseContent);
        if (baseContent instanceof IMGameInviteV2Content) {
            IMGameInviteV2Content iMGameInviteV2Content = (IMGameInviteV2Content) baseContent;
            this.roomInfo = iMGameInviteV2Content.roomInfo;
            this.gameId = iMGameInviteV2Content.gameId;
            this.scheme = iMGameInviteV2Content.scheme;
            this.coverImg = iMGameInviteV2Content.coverImg;
            this.gameName = iMGameInviteV2Content.gameName;
            this.roomStatus = iMGameInviteV2Content.roomStatus;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final IMGameInviteV2Content fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            IMGameInviteV2Content iMGameInviteV2Content = new IMGameInviteV2Content();
            sharePackage.getExtras().getString("enter_from", "0");
            iMGameInviteV2Content.type = 8200;
            iMGameInviteV2Content.gameName = sharePackage.getExtras().getString("game_name", "");
            iMGameInviteV2Content.coverImg = sharePackage.getUrl();
            iMGameInviteV2Content.scheme = sharePackage.getExtras().getString("scheme", "");
            iMGameInviteV2Content.gameId = sharePackage.getExtras().getString("game_id", "");
            iMGameInviteV2Content.roomInfo = sharePackage.getExtras().getString("room_id", "");
            iMGameInviteV2Content.roomStatus = 1;
            return iMGameInviteV2Content;
        }

        public final IMGameInviteV2Content obtain(int i, String str, String str2, String str3, String str4, String str5) {
            if (str3 != null && str3.length() != 0) {
                IMGameInviteV2Content iMGameInviteV2Content = new IMGameInviteV2Content();
                iMGameInviteV2Content.type = i;
                iMGameInviteV2Content.roomInfo = str;
                iMGameInviteV2Content.gameId = str2;
                iMGameInviteV2Content.scheme = str3;
                iMGameInviteV2Content.coverImg = str5;
                iMGameInviteV2Content.gameName = str4;
                iMGameInviteV2Content.roomStatus = 1;
                return iMGameInviteV2Content;
            }
            return null;
        }
    }
}
