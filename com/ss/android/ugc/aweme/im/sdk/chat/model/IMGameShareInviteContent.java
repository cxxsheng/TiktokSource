package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IMiniAppService;
import com.ss.android.ugc.aweme.im.sdk.MiniAppServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMGameShareInviteContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("detail")
    public String detailString;

    @SerializedName("dynamic_status")
    public boolean dynamicRefreshStatus;

    @SerializedName("game_id")
    public Integer gameId;

    @SerializedName("time_interval_type")
    public int refreshTimeIntervalType;

    @SerializedName("room_status")
    public int roomStatus;

    @SerializedName("scheme_domain")
    public int schemeDomain;

    @SerializedName("scheme_type")
    public int schemeType;

    @SerializedName("share_from")
    public int shareFrom;

    @SerializedName("check_app_exists")
    public boolean shouldCheckAppExists;

    @SerializedName("open_game_station")
    public boolean shouldOpenGameStation;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String titleString;

    @SerializedName("version_code")
    public int versionCode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra = new LinkedHashMap();

    @SerializedName("icon_img")
    public String coverUrl = "";

    @SerializedName("game_name")
    public String gameName = "";

    @SerializedName("room_id")
    public String roomId = "";

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName = "";

    @SerializedName("scheme")
    public String scheme = "";

    @SerializedName("game_station_scheme")
    public String gameStationScheme = "";

    @JvmStatic
    public static final IMGameShareInviteContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class JumpGameResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ JumpGameResult[] $VALUES;
        public final int value;
        public static final JumpGameResult SUCCESS = new JumpGameResult("SUCCESS", 0, 0);
        public static final JumpGameResult FAIL = new JumpGameResult("FAIL", 1, 1);
        public static final JumpGameResult PULLSTATION = new JumpGameResult("PULLSTATION", 2, 2);
        public static final JumpGameResult INNER = new JumpGameResult("INNER", 3, 3);
        public static final JumpGameResult INTERCEPT = new JumpGameResult("INTERCEPT", 4, 4);

        public static final /* synthetic */ JumpGameResult[] $values() {
            return new JumpGameResult[]{SUCCESS, FAIL, PULLSTATION, INNER, INTERCEPT};
        }

        public static EnumEntries<JumpGameResult> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static JumpGameResult[] values() {
            return (JumpGameResult[]) $VALUES.clone();
        }

        static {
            JumpGameResult[] jumpGameResultArr$values = $values();
            $VALUES = jumpGameResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(jumpGameResultArr$values);
        }

        public static JumpGameResult valueOf(String str) {
            return (JumpGameResult) Enum.valueOf(JumpGameResult.class, str);
        }

        public JumpGameResult(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes29.dex */
    public static final class RoomStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomStatus[] $VALUES;
        public final int value;
        public static final RoomStatus ACCESSIBLE = new RoomStatus("ACCESSIBLE", 0, 0);
        public static final RoomStatus INACCESSIBLE = new RoomStatus("INACCESSIBLE", 1, 1);
        public static final RoomStatus CLOSE = new RoomStatus("CLOSE", 2, 2);
        public static final RoomStatus INVALID = new RoomStatus("INVALID", 3, 3);

        public static final /* synthetic */ RoomStatus[] $values() {
            return new RoomStatus[]{ACCESSIBLE, INACCESSIBLE, CLOSE, INVALID};
        }

        public static EnumEntries<RoomStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static RoomStatus[] values() {
            return (RoomStatus[]) $VALUES.clone();
        }

        static {
            RoomStatus[] roomStatusArr$values = $values();
            $VALUES = roomStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(roomStatusArr$values);
        }

        public static RoomStatus valueOf(String str) {
            return (RoomStatus) Enum.valueOf(RoomStatus.class, str);
        }

        public RoomStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class SchemeDomain {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SchemeDomain[] $VALUES;
        public final int value;
        public static final SchemeDomain UNKNOW = new SchemeDomain("UNKNOW", 0, 0);
        public static final SchemeDomain INSTATION = new SchemeDomain("INSTATION", 1, 1);
        public static final SchemeDomain OUTSTATION = new SchemeDomain("OUTSTATION", 2, 2);

        public static final /* synthetic */ SchemeDomain[] $values() {
            return new SchemeDomain[]{UNKNOW, INSTATION, OUTSTATION};
        }

        public static EnumEntries<SchemeDomain> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SchemeDomain[] values() {
            return (SchemeDomain[]) $VALUES.clone();
        }

        static {
            SchemeDomain[] schemeDomainArr$values = $values();
            $VALUES = schemeDomainArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(schemeDomainArr$values);
        }

        public static SchemeDomain valueOf(String str) {
            return (SchemeDomain) Enum.valueOf(SchemeDomain.class, str);
        }

        public SchemeDomain(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDetailString() {
        return this.detailString;
    }

    public final boolean getDynamicRefreshStatus() {
        return this.dynamicRefreshStatus;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Integer getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getGameStationScheme() {
        return this.gameStationScheme;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getRefreshTimeIntervalType() {
        return this.refreshTimeIntervalType;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getRoomStatus() {
        return this.roomStatus;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final int getSchemeDomain() {
        return this.schemeDomain;
    }

    public final int getSchemeType() {
        return this.schemeType;
    }

    public final int getShareFrom() {
        return this.shareFrom;
    }

    public final boolean getShouldCheckAppExists() {
        return this.shouldCheckAppExists;
    }

    public final boolean getShouldOpenGameStation() {
        return this.shouldOpenGameStation;
    }

    public final String getTitleString() {
        return this.titleString;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getDescription() {
        String str = this.detailString;
        if (str == null || str.length() == 0) {
            String strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL();
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        String str;
        if (this.gameId == null || (str = this.gameName) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final boolean needUpdateDescription() {
        if (this.dynamicRefreshStatus && this.roomStatus < RoomStatus.CLOSE.getValue()) {
            return true;
        }
        return false;
    }

    public final int getRequestNetworkInternalTime() {
        int iIntValue;
        Integer num;
        Map<Integer, Integer> mapLIZ = ImGameInviteShareConfig.LIZ().LIZ();
        if (mapLIZ != null && (num = mapLIZ.get(Integer.valueOf(this.refreshTimeIntervalType))) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        return iIntValue * 60 * 1000;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDetailString(String str) {
        this.detailString = str;
    }

    public final void setDynamicRefreshStatus(boolean z) {
        this.dynamicRefreshStatus = z;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setGameId(Integer num) {
        this.gameId = num;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setGameStationScheme(String str) {
        this.gameStationScheme = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setRefreshTimeIntervalType(int i) {
        this.refreshTimeIntervalType = i;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRoomStatus(int i) {
        this.roomStatus = i;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setSchemeDomain(int i) {
        this.schemeDomain = i;
    }

    public final void setSchemeType(int i) {
        this.schemeType = i;
    }

    public final void setShareFrom(int i) {
        this.shareFrom = i;
    }

    public final void setShouldCheckAppExists(boolean z) {
        this.shouldCheckAppExists = z;
    }

    public final void setShouldOpenGameStation(boolean z) {
        this.shouldOpenGameStation = z;
    }

    public final void setTitleString(String str) {
        this.titleString = str;
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    /* loaded from: classes29.dex */
    public static final class Companion {
        @JvmStatic
        public final IMGameShareInviteContent fromSharePackage(SharePackage sharePackage) {
            IMiniAppService iMiniAppServiceLIZLLL;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            IMGameShareInviteContent iMGameShareInviteContent = new IMGameShareInviteContent();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppService.class, false);
            if (serviceFromMap != null) {
                iMiniAppServiceLIZLLL = (IMiniAppService) serviceFromMap;
            } else {
                iMiniAppServiceLIZLLL = MiniAppServiceImpl.LIZLLL();
            }
            iMiniAppServiceLIZLLL.LIZ(iMGameShareInviteContent, sharePackage);
            return iMGameShareInviteContent;
        }
    }

    public final String getTitle(boolean z) {
        String str = this.titleString;
        if (str != null && str.length() != 0) {
            return str;
        }
        if (z) {
            return C0FEA.LIZIZ(R.string.__res_0x7f11402a, this.gameName);
        }
        return C0FEA.LIZIZ(R.string.__res_0x7f11402c, this.gameName);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void copyFrom(BaseContent baseContent) {
        super.copyFrom(baseContent);
        if (baseContent instanceof IMGameShareInviteContent) {
            IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) baseContent;
            this.roomStatus = iMGameShareInviteContent.roomStatus;
            this.gameName = iMGameShareInviteContent.gameName;
            this.detailString = iMGameShareInviteContent.detailString;
            this.extra = iMGameShareInviteContent.extra;
            this.titleString = iMGameShareInviteContent.titleString;
            this.gameStationScheme = iMGameShareInviteContent.gameStationScheme;
            this.coverUrl = iMGameShareInviteContent.coverUrl;
            this.dynamicRefreshStatus = iMGameShareInviteContent.dynamicRefreshStatus;
            this.gameId = iMGameShareInviteContent.gameId;
            this.packageName = iMGameShareInviteContent.packageName;
            this.refreshTimeIntervalType = iMGameShareInviteContent.refreshTimeIntervalType;
            this.roomId = iMGameShareInviteContent.roomId;
            this.packageName = iMGameShareInviteContent.packageName;
            this.scheme = iMGameShareInviteContent.scheme;
            this.schemeDomain = iMGameShareInviteContent.schemeDomain;
            this.schemeType = iMGameShareInviteContent.schemeType;
            this.shareFrom = iMGameShareInviteContent.shareFrom;
            this.shouldCheckAppExists = iMGameShareInviteContent.shouldCheckAppExists;
            this.shouldOpenGameStation = iMGameShareInviteContent.shouldOpenGameStation;
            this.versionCode = iMGameShareInviteContent.versionCode;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2;
        if (IMGameShareInviteContentKt.checkDownloadStatus(this) && !ToolUtils.isInstalledApp(C1740710vI2.LIZJ(), this.packageName)) {
            Map<String, String> map = this.extra;
            if (map == null || (str2 = map.get("download_title_hint")) == null) {
                return "";
            }
            return str2;
        }
        return getTitle(!z);
    }
}
