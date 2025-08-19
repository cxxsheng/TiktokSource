package com.ss.android.ugc.aweme.feedliveshare.api.model;

import X.C19273510Lq;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AwemeListPanelParams {
    public User LIZ;
    public TargetUserType LIZIZ;
    public final Long LIZJ;
    public ShareFeedStatus LIZLLL;
    public C19273510Lq LJ;
    public int LJFF;
    public final boolean LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShareFeedStreamType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareFeedStreamType[] $VALUES;
        public static final ShareFeedStreamType CHALLENGE_LIST;
        public static final ShareFeedStreamType FAVORITE;
        public static final ShareFeedStreamType LIVE;
        public static final ShareFeedStreamType LONG_VIDEO;
        public static final ShareFeedStreamType MEDIA_LIST;
        public static final ShareFeedStreamType PUBLISH;
        public static final ShareFeedStreamType RECOMMEND;
        public static final ShareFeedStreamType SEARCH_LIST;
        public static final ShareFeedStreamType UNKNOWN;
        public final int value;

        public static EnumEntries<ShareFeedStreamType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ShareFeedStreamType[] values() {
            return (ShareFeedStreamType[]) $VALUES.clone();
        }

        static {
            ShareFeedStreamType shareFeedStreamType = new ShareFeedStreamType("UNKNOWN", 0, 0);
            UNKNOWN = shareFeedStreamType;
            ShareFeedStreamType shareFeedStreamType2 = new ShareFeedStreamType("RECOMMEND", 1, 1);
            RECOMMEND = shareFeedStreamType2;
            ShareFeedStreamType shareFeedStreamType3 = new ShareFeedStreamType("PUBLISH", 2, 2);
            PUBLISH = shareFeedStreamType3;
            ShareFeedStreamType shareFeedStreamType4 = new ShareFeedStreamType("FAVORITE", 3, 3);
            FAVORITE = shareFeedStreamType4;
            ShareFeedStreamType shareFeedStreamType5 = new ShareFeedStreamType("CHALLENGE_LIST", 4, 4);
            CHALLENGE_LIST = shareFeedStreamType5;
            ShareFeedStreamType shareFeedStreamType6 = new ShareFeedStreamType("MEDIA_LIST", 5, 5);
            MEDIA_LIST = shareFeedStreamType6;
            ShareFeedStreamType shareFeedStreamType7 = new ShareFeedStreamType("SEARCH_LIST", 6, 6);
            SEARCH_LIST = shareFeedStreamType7;
            ShareFeedStreamType shareFeedStreamType8 = new ShareFeedStreamType("LIVE", 7, 7);
            LIVE = shareFeedStreamType8;
            ShareFeedStreamType shareFeedStreamType9 = new ShareFeedStreamType("LONG_VIDEO", 8, 8);
            LONG_VIDEO = shareFeedStreamType9;
            ShareFeedStreamType[] shareFeedStreamTypeArr = {shareFeedStreamType, shareFeedStreamType2, shareFeedStreamType3, shareFeedStreamType4, shareFeedStreamType5, shareFeedStreamType6, shareFeedStreamType7, shareFeedStreamType8, shareFeedStreamType9};
            $VALUES = shareFeedStreamTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareFeedStreamTypeArr);
        }

        public static ShareFeedStreamType valueOf(String str) {
            return (ShareFeedStreamType) Enum.valueOf(ShareFeedStreamType.class, str);
        }

        public ShareFeedStreamType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class TabIndex {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabIndex[] $VALUES;
        public static final TabIndex FAVORITE;
        public static final TabIndex LIVE;
        public static final TabIndex NOT_USED;
        public static final TabIndex PUBLISH;
        public static final TabIndex RECOMMEND;
        public final int value;

        public static EnumEntries<TabIndex> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TabIndex[] values() {
            return (TabIndex[]) $VALUES.clone();
        }

        static {
            TabIndex tabIndex = new TabIndex("NOT_USED", 0, -1);
            NOT_USED = tabIndex;
            TabIndex tabIndex2 = new TabIndex("RECOMMEND", 1, 0);
            RECOMMEND = tabIndex2;
            TabIndex tabIndex3 = new TabIndex("LIVE", 2, 1);
            LIVE = tabIndex3;
            TabIndex tabIndex4 = new TabIndex("PUBLISH", 3, 2);
            PUBLISH = tabIndex4;
            TabIndex tabIndex5 = new TabIndex("FAVORITE", 4, 3);
            FAVORITE = tabIndex5;
            TabIndex[] tabIndexArr = {tabIndex, tabIndex2, tabIndex3, tabIndex4, tabIndex5};
            $VALUES = tabIndexArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabIndexArr);
        }

        public static TabIndex valueOf(String str) {
            return (TabIndex) Enum.valueOf(TabIndex.class, str);
        }

        public TabIndex(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class ShareFeedStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareFeedStatus[] $VALUES;
        public static final ShareFeedStatus GAMING;
        public static final ShareFeedStatus SHARING_CHALLENGE_LIST;
        public static final ShareFeedStatus SHARING_FAVORITE;
        public static final ShareFeedStatus SHARING_LIVE_LIST;
        public static final ShareFeedStatus SHARING_LONG_VIDEO;
        public static final ShareFeedStatus SHARING_MEDIA_LIST;
        public static final ShareFeedStatus SHARING_PUBLISH;
        public static final ShareFeedStatus SHARING_RECOMMEND;
        public static final ShareFeedStatus SHARING_SEARCH_LIST;
        public static final ShareFeedStatus WATCHING;

        public static EnumEntries<ShareFeedStatus> getEntries() {
            return $ENTRIES;
        }

        public static ShareFeedStatus[] values() {
            return (ShareFeedStatus[]) $VALUES.clone();
        }

        static {
            ShareFeedStatus shareFeedStatus = new ShareFeedStatus("WATCHING", 0);
            WATCHING = shareFeedStatus;
            ShareFeedStatus shareFeedStatus2 = new ShareFeedStatus("SHARING_RECOMMEND", 1);
            SHARING_RECOMMEND = shareFeedStatus2;
            ShareFeedStatus shareFeedStatus3 = new ShareFeedStatus("SHARING_PUBLISH", 2);
            SHARING_PUBLISH = shareFeedStatus3;
            ShareFeedStatus shareFeedStatus4 = new ShareFeedStatus("SHARING_FAVORITE", 3);
            SHARING_FAVORITE = shareFeedStatus4;
            ShareFeedStatus shareFeedStatus5 = new ShareFeedStatus("SHARING_CHALLENGE_LIST", 4);
            SHARING_CHALLENGE_LIST = shareFeedStatus5;
            ShareFeedStatus shareFeedStatus6 = new ShareFeedStatus("SHARING_MEDIA_LIST", 5);
            SHARING_MEDIA_LIST = shareFeedStatus6;
            ShareFeedStatus shareFeedStatus7 = new ShareFeedStatus("SHARING_SEARCH_LIST", 6);
            SHARING_SEARCH_LIST = shareFeedStatus7;
            ShareFeedStatus shareFeedStatus8 = new ShareFeedStatus("SHARING_LIVE_LIST", 7);
            SHARING_LIVE_LIST = shareFeedStatus8;
            ShareFeedStatus shareFeedStatus9 = new ShareFeedStatus("SHARING_LONG_VIDEO", 8);
            SHARING_LONG_VIDEO = shareFeedStatus9;
            ShareFeedStatus shareFeedStatus10 = new ShareFeedStatus("GAMING", 9);
            GAMING = shareFeedStatus10;
            ShareFeedStatus[] shareFeedStatusArr = {shareFeedStatus, shareFeedStatus2, shareFeedStatus3, shareFeedStatus4, shareFeedStatus5, shareFeedStatus6, shareFeedStatus7, shareFeedStatus8, shareFeedStatus9, shareFeedStatus10};
            $VALUES = shareFeedStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareFeedStatusArr);
        }

        public static ShareFeedStatus valueOf(String str) {
            return (ShareFeedStatus) Enum.valueOf(ShareFeedStatus.class, str);
        }

        public ShareFeedStatus(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class TargetUserType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TargetUserType[] $VALUES;
        public static final TargetUserType Anchor;
        public static final TargetUserType Audience;
        public static final TargetUserType Author;

        public static EnumEntries<TargetUserType> getEntries() {
            return $ENTRIES;
        }

        public static TargetUserType[] values() {
            return (TargetUserType[]) $VALUES.clone();
        }

        static {
            TargetUserType targetUserType = new TargetUserType("Anchor", 0);
            Anchor = targetUserType;
            TargetUserType targetUserType2 = new TargetUserType("Audience", 1);
            Audience = targetUserType2;
            TargetUserType targetUserType3 = new TargetUserType("Author", 2);
            Author = targetUserType3;
            TargetUserType[] targetUserTypeArr = {targetUserType, targetUserType2, targetUserType3};
            $VALUES = targetUserTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(targetUserTypeArr);
        }

        public static TargetUserType valueOf(String str) {
            return (TargetUserType) Enum.valueOf(TargetUserType.class, str);
        }

        public TargetUserType(String str, int i) {
        }
    }

    public AwemeListPanelParams(User targetUser, TargetUserType targetUserType, Long l, ShareFeedStatus shareFeedStatus, C19273510Lq c19273510Lq, int i, boolean z, int i2) {
        shareFeedStatus = (i2 & 8) != 0 ? ShareFeedStatus.WATCHING : shareFeedStatus;
        c19273510Lq = (i2 & 16) != 0 ? null : c19273510Lq;
        i = (i2 & 32) != 0 ? -1 : i;
        z = (i2 & 64) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(targetUserType, "targetUserType");
        Intrinsics.checkNotNullParameter(shareFeedStatus, "shareFeedStatus");
        this.LIZ = targetUser;
        this.LIZIZ = targetUserType;
        this.LIZJ = l;
        this.LIZLLL = shareFeedStatus;
        this.LJ = c19273510Lq;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
    }
}
