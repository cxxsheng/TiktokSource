package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.content.res.Resources;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMGameInviteContent extends BaseContent {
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
    public static final IMGameInviteContent fromSharePackage(SharePackage sharePackage) {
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
        String string = C1740710vI2.LJFF().getString(R.string.__res_0x7f114025, this.gameName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getTitle() {
        return C1740710vI2.LJFF().getString(R.string.__res_0x7f114025, this.gameName);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        String str;
        String str2;
        String str3;
        String str4 = this.gameId;
        if (str4 == null || str4.length() == 0 || (str = this.roomInfo) == null || str.length() == 0 || (str2 = this.scheme) == null || str2.length() == 0 || (str3 = this.gameName) == null || str3.length() == 0) {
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
        if (baseContent instanceof IMGameInviteContent) {
            IMGameInviteContent iMGameInviteContent = (IMGameInviteContent) baseContent;
            this.type = iMGameInviteContent.type;
            this.roomInfo = iMGameInviteContent.roomInfo;
            this.gameId = iMGameInviteContent.gameId;
            this.scheme = iMGameInviteContent.scheme;
            this.coverImg = iMGameInviteContent.coverImg;
            this.gameName = iMGameInviteContent.gameName;
            this.roomStatus = iMGameInviteContent.roomStatus;
        }
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage r9) {
            /*
                r8 = this;
                java.lang.String r0 = "sharePackage"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent r4 = new com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent
                r4.<init>()
                android.os.Bundle r2 = r9.getExtras()
                java.lang.String r1 = "enter_from"
                java.lang.String r0 = "0"
                java.lang.String r0 = r2.getString(r1, r0)
                r3 = 1
                r7 = 7901(0x1edd, float:1.1072E-41)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L2c
                java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Throwable -> L2c
                if (r0 == 0) goto L29
                int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L2c
                if (r3 != r0) goto L29
                goto L38
            L29:
                r7 = 7900(0x1edc, float:1.107E-41)
                goto L38
            L2c:
                r6 = move-exception
                java.lang.String r5 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.i.sd.cha.mo.img11"
                java.lang.String r0 = "fshpac"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
            L38:
                r4.type = r7
                android.os.Bundle r1 = r9.getExtras()
                java.lang.String r0 = "game_name"
                java.lang.String r2 = ""
                java.lang.String r0 = r1.getString(r0, r2)
                r4.gameName = r0
                java.lang.String r0 = r9.getUrl()
                r4.coverImg = r0
                android.os.Bundle r1 = r9.getExtras()
                java.lang.String r0 = "scheme"
                java.lang.String r0 = r1.getString(r0, r2)
                r4.scheme = r0
                android.os.Bundle r1 = r9.getExtras()
                java.lang.String r0 = "game_id"
                java.lang.String r0 = r1.getString(r0, r2)
                r4.gameId = r0
                android.os.Bundle r1 = r9.getExtras()
                java.lang.String r0 = "room_id"
                java.lang.String r0 = r1.getString(r0, r2)
                r4.roomInfo = r0
                r4.roomStatus = r3
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent.Companion.fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent");
        }

        public final IMGameInviteContent obtain(int i, String str, String str2, String str3, String str4, String str5) {
            if (str3 != null && str3.length() != 0) {
                IMGameInviteContent iMGameInviteContent = new IMGameInviteContent();
                iMGameInviteContent.type = i;
                iMGameInviteContent.roomInfo = str;
                iMGameInviteContent.gameId = str2;
                iMGameInviteContent.scheme = str3;
                iMGameInviteContent.coverImg = str5;
                iMGameInviteContent.gameName = str4;
                iMGameInviteContent.roomStatus = 1;
                return iMGameInviteContent;
            }
            return null;
        }
    }
}
