package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPageClientInGroupValue.REPO_LAUNCH_LANDING_PAGE_CLIENT_IN_GROUP_VALUE)
/* loaded from: classes21.dex */
public final class LandingPageClientInGroupValue {
    public static final int ACCOUNT_IN_GROUP = 32768;
    public static final int AUTHORIZED_IN_GROUP = 64;
    public static final int CHATROOM_IN_GROUP = 1;

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int DETAIL_IN_GROUP = 16;
    public static final int LIVE_PLAY_IN_GROUP = 2;
    public static final int MAIN_TAB_FAMILIAR_IN_GROUP = 4;
    public static final int MAIN_TAB_NOTIFICATION_IN_GROUP = 8;
    public static final int MICRO_GAME_IN_GROUP = 65536;
    public static final int NOTIFICATION_DETAIL_IN_GROUP = 4096;
    public static final int OPEN_PLATFORM_SHARE_IN_GROUP = 32;
    public static final int PAY_IN_GROUP = 1024;
    public static final int RECORD_IN_GROUP = 2048;
    public static final String REPO_LAUNCH_LANDING_PAGE_CLIENT_IN_GROUP_VALUE = "launch_landing_page_client_in_group_value";
    public static final int SEARCH_RESULT2_IN_GROUP = 16384;
    public static final int SEARCH_RESULT_IN_GROUP = 128;
    public static final int SHARE_TO_CONTACTS_IN_GROUP = 256;
    public static final int SYSTEM_SHARE_IN_GROUP = 512;
    public static final int USER_PROFILE_IN_GROUP = 8192;
    public static final LandingPageClientInGroupValue INSTANCE = new LandingPageClientInGroupValue();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1099));
    public static final Lazy chatroomInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1084));
    public static final Lazy livePlayInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1086));
    public static final Lazy mainTabFamiliarInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1087));
    public static final Lazy mainTabNotificationInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1088));
    public static final Lazy detailInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1085));
    public static final Lazy openPlatformShareInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1091));
    public static final Lazy authorizedInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1083));
    public static final Lazy searchResultInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1095));
    public static final Lazy shareToContactsInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1096));
    public static final Lazy systemShareInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1097));
    public static final Lazy payInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1092));
    public static final Lazy recordInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1093));
    public static final Lazy notificationDetailInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1090));
    public static final Lazy userProfileInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1098));
    public static final Lazy searchResult2InGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1094));
    public static final Lazy accountInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1082));
    public static final Lazy microGameInGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1089));

    public final boolean getAccountInGroup() {
        return ((Boolean) accountInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getAuthorizedInGroup() {
        return ((Boolean) authorizedInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getChatroomInGroup() {
        return ((Boolean) chatroomInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getDetailInGroup() {
        return ((Boolean) detailInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getLivePlayInGroup() {
        return ((Boolean) livePlayInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getMainTabFamiliarInGroup() {
        return ((Boolean) mainTabFamiliarInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getMainTabNotificationInGroup() {
        return ((Boolean) mainTabNotificationInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getMicroGameInGroup() {
        return ((Boolean) microGameInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getNotificationDetailInGroup() {
        return ((Boolean) notificationDetailInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getOpenPlatformShareInGroup() {
        return ((Boolean) openPlatformShareInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getPayInGroup() {
        return ((Boolean) payInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getRecordInGroup() {
        return ((Boolean) recordInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getSearchResult2InGroup() {
        return ((Boolean) searchResult2InGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getSearchResultInGroup() {
        return ((Boolean) searchResultInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getShareToContactsInGroup() {
        return ((Boolean) shareToContactsInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getSystemShareInGroup() {
        return ((Boolean) systemShareInGroup$delegate.getValue()).booleanValue();
    }

    public final boolean getUserProfileInGroup() {
        return ((Boolean) userProfileInGroup$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
