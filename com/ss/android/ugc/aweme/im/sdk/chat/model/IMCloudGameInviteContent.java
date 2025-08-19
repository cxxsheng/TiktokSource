package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.content.res.Resources;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMCloudGameInviteContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("room_status")
    public int roomStatus = 1;

    @SerializedName("cover_img")
    public String coverImg = "";

    @SerializedName("room_id")
    public String roomId = "";

    @SerializedName("game_id")
    public String gameId = "";

    @SerializedName("scheme")
    public String scheme = "";

    @SerializedName("game_name")
    public String gameName = "";

    @JvmStatic
    public static final IMCloudGameInviteContent fromSharePackage(SharePackage sharePackage) {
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

    public final String getRoomId() {
        String str = this.roomId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final int getUIStatus() {
        if (this.roomStatus == 1) {
            return -1;
        }
        return -2;
    }

    public final boolean needUpdateStatus() {
        if (this.roomStatus != 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LJFF().getString(R.string.__res_0x7f114025, this.gameName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        String str;
        String str2;
        String str3 = this.roomId;
        if (str3 == null || str3.length() == 0 || (str = this.scheme) == null || str.length() == 0 || (str2 = this.gameName) == null || str2.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setStatus(int i) {
        if (i < 1 || i > 4) {
            i = 3;
        }
        this.roomStatus = i;
    }

    public final String getTitle(boolean z) {
        if (z) {
            return C1740710vI2.LJFF().getString(R.string.__res_0x7f11402e, this.gameName);
        }
        if (!z) {
            return C1740710vI2.LJFF().getString(R.string.__res_0x7f114025, this.gameName);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final class Companion {
        public final boolean isNotEnd(int i) {
            return 1 == i;
        }

        @JvmStatic
        public final IMCloudGameInviteContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            if (!Intrinsics.areEqual(sharePackage.getItemType(), "cloud_game_invite")) {
                return null;
            }
            IMCloudGameInviteContent iMCloudGameInviteContent = new IMCloudGameInviteContent();
            sharePackage.getExtras().getString("enter_from", "0");
            iMCloudGameInviteContent.type = 0;
            iMCloudGameInviteContent.gameName = sharePackage.getExtras().getString("game_name", "");
            iMCloudGameInviteContent.coverImg = sharePackage.getUrl();
            iMCloudGameInviteContent.scheme = sharePackage.getExtras().getString("scheme", "");
            iMCloudGameInviteContent.gameId = sharePackage.getExtras().getString("game_id", "");
            iMCloudGameInviteContent.roomId = sharePackage.getExtras().getString("room_id", "");
            iMCloudGameInviteContent.roomStatus = 1;
            return iMCloudGameInviteContent;
        }
    }
}
