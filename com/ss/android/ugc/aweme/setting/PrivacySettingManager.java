package com.ss.android.ugc.aweme.setting;

import X.C0W1L;
import X.C430301f8;
import X.InterfaceC820590W0w;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.privacy.findmyway.phonenumber.CanBeSearchedByPhoneNumberLegoTask;
import com.ss.android.ugc.aweme.setting.privacy.findmyway.phonenumber.CanBeSearchedByPhoneNumberUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacySettingManager implements InterfaceC820590W0w {
    public static int followDisableIronFansStatus;
    public static final PrivacySettingManager INSTANCE = new PrivacySettingManager();
    public static final Lazy isRecUserNewSettingLazy$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(878));

    @Override // X.InterfaceC820590W0w
    public int getCurrentUserFollowDisableIronFansStatus() {
        return followDisableIronFansStatus;
    }

    public final int getFollowDisableIronFansStatus() {
        return followDisableIronFansStatus;
    }

    @Override // X.InterfaceC820590W0w
    public boolean canBeSearchedByPhoneNumberEnable() {
        return CanBeSearchedByPhoneNumberUtils.LIZLLL();
    }

    @Override // X.InterfaceC820590W0w
    public LegoTask canBeSearchedByPhoneNumberTask() {
        return new CanBeSearchedByPhoneNumberLegoTask();
    }

    public boolean isHideDecreaseForSetting() {
        return isRecUserNewSetting();
    }

    @Override // X.InterfaceC820590W0w
    public boolean isRecUserNewSetting() {
        return isRecUserNewSettingLazy();
    }

    private final boolean isRecUserNewSettingLazy() {
        return ((Boolean) isRecUserNewSettingLazy$delegate.getValue()).booleanValue();
    }

    @Override // X.InterfaceC820590W0w
    public void setCloseRecommendEverOpen() {
        C430301f8.LIZ().storeBoolean("key_boolean_ever_set", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC820590W0w
    public int getDecreaseRecFriend() {
        new PrivacySettingViewModel();
        Integer num = (Integer) PrivacySettingViewModel.hl1().getValue();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC820590W0w
    public String searchFindFriendsHint() {
        if (!canBeSearchedByPhoneNumberEnable() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return "";
        }
        boolean z = C0W1L.LIZ;
        return C0W1L.LIZLLL;
    }

    @Override // X.InterfaceC820590W0w
    public String searchPhoneNumberSugHint() {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return "";
        }
        boolean z = C0W1L.LIZ;
        return C0W1L.LJ;
    }

    public final void setFollowDisableIronFansStatus(int i) {
        followDisableIronFansStatus = i;
    }

    public void enterRemovedFriendListActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RelationService.INSTANCE.getRecentlyRemovedService().LIZ(context);
    }

    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("PrivacySettingManager", msg);
    }

    public final int getDecreaseRecommendUser(PushSettings setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (isRecUserNewSetting()) {
            return setting.LJLZ();
        }
        return setting.LJLLJ();
    }

    @Override // X.InterfaceC820590W0w
    public boolean checkPhoneNumber(String str) {
        boolean z = false;
        if (str == null || str.length() != 11 || str.charAt(0) != '1') {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                break;
            }
            if (!Character.isDigit(str.charAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        return !z;
    }

    @Override // X.InterfaceC820590W0w
    public void goToPrivacyManager(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://privacy/setting?previous_page=");
        sb.append(str);
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
    }
}
