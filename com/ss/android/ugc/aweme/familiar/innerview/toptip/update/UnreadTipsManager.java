package com.ss.android.ugc.aweme.familiar.innerview.toptip.update;

import X.C1024420cej;
import X.C1024430cek;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class UnreadTipsManager {
    public static boolean LIZ;
    public static String LIZIZ = "已看完朋友的最新动态";
    public static String LIZJ = "朋友的更新都看完了";
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LastViewToastType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LastViewToastType[] $VALUES;
        public static final LastViewToastType HISTORY;
        public static final LastViewToastType MORE;
        public final int value;

        public static EnumEntries<LastViewToastType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LastViewToastType[] values() {
            return (LastViewToastType[]) $VALUES.clone();
        }

        static {
            LastViewToastType lastViewToastType = new LastViewToastType("HISTORY", 0, 0);
            HISTORY = lastViewToastType;
            LastViewToastType lastViewToastType2 = new LastViewToastType("MORE", 1, 1);
            MORE = lastViewToastType2;
            LastViewToastType[] lastViewToastTypeArr = {lastViewToastType, lastViewToastType2};
            $VALUES = lastViewToastTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lastViewToastTypeArr);
        }

        public static LastViewToastType valueOf(String str) {
            return (LastViewToastType) Enum.valueOf(LastViewToastType.class, str);
        }

        public LastViewToastType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0ccu
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "UnreadTipsManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 3 || i == 2) {
                        UnreadTipsManager.LIZJ();
                    }
                }
            }
        });
    }

    public static String LIZ() {
        String str = LIZLLL;
        if (str != null && StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
            return "回推荐页";
        }
        return "回首页";
    }

    public static void LIZJ() {
        LIZ = false;
        LIZIZ = "已看完朋友的最新动态";
        LIZJ = "朋友的更新都看完了";
        LIZLLL = null;
        LJ = null;
        LJFF = null;
    }

    public static void LIZIZ(FamiliarFeedList list) {
        int iLIZ;
        String aid;
        String strLIZLLL;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        String aid2;
        String strLIZLLL2;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme2;
        String strLIZLLL3;
        BaseFlowFeed baseFlowFeed3;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(list, "list");
        C1024430cek lastViewData = list.getLastViewData();
        if (lastViewData == null || (iLIZ = lastViewData.LIZ()) < 0) {
            return;
        }
        String strLIZJ = null;
        if (lastViewData.LJI() == LastViewToastType.MORE.getValue()) {
            List<FamiliarFeed> items = list.getItems();
            if (items != null && (baseFlowFeed3 = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, iLIZ)) != null && (aweme3 = baseFlowFeed3.getAweme()) != null) {
                strLIZJ = aweme3.getAid();
            }
            LJ = strLIZJ;
            C1024430cek lastViewData2 = list.getLastViewData();
            if (lastViewData2 == null || (strLIZLLL3 = lastViewData2.LIZLLL()) == null) {
                strLIZLLL3 = "已看完朋友的最新动态";
            }
            LIZIZ = strLIZLLL3;
            return;
        }
        String str = "朋友的更新都看完了";
        if (lastViewData.LJI() == LastViewToastType.HISTORY.getValue()) {
            List<FamiliarFeed> items2 = list.getItems();
            if (items2 != null && (baseFlowFeed2 = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items2, iLIZ)) != null && (aweme2 = baseFlowFeed2.getAweme()) != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            LJFF = aid2;
            C1024430cek lastViewData3 = list.getLastViewData();
            if (lastViewData3 != null && (strLIZLLL2 = lastViewData3.LIZLLL()) != null) {
                str = strLIZLLL2;
            }
            LIZJ = str;
            C1024430cek lastViewData4 = list.getLastViewData();
            if (lastViewData4 != null) {
                strLIZJ = lastViewData4.LIZJ();
            }
            LIZLLL = strLIZJ;
            return;
        }
        if (!C1024420cej.LIZ()) {
            return;
        }
        List<FamiliarFeed> items3 = list.getItems();
        if (items3 != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items3, iLIZ)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        LJFF = aid;
        C1024430cek lastViewData5 = list.getLastViewData();
        if (lastViewData5 != null && (strLIZLLL = lastViewData5.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        LIZJ = str;
        C1024430cek lastViewData6 = list.getLastViewData();
        if (lastViewData6 != null) {
            strLIZJ = lastViewData6.LIZJ();
        }
        LIZLLL = strLIZJ;
    }
}
