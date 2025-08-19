package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.C10W6;
import X.C817760Vvn;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivateTab implements IProfileTab {
    public static volatile PrivateTab LIZ;

    public static PrivateTab LIZ() {
        if (LIZ == null) {
            synchronized (PrivateTab.class) {
                if (LIZ == null) {
                    LIZ = new PrivateTab();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String stringValue = SettingsManager.getInstance().getStringValue("profile_private_tab_title", "私密");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f116ca6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (TextUtils.isEmpty(stringValue)) {
            return string;
        }
        return stringValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC19287710Rc createFragment(com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager r5) {
        /*
            r4 = this;
            java.lang.String r0 = "profileTabManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.10M6> r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
            if (r0 == 0) goto L5a
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L5a
            java.util.Iterator r3 = r0.iterator()
        L21:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r1 = r0.getId()
            r0 = 10
            if (r1 != r0) goto L21
        L36:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.profile.model.TabMergedGuidance r0 = r2.getTabMergedGuidance()
            if (r0 == 0) goto L5a
            java.lang.Boolean r1 = r0.getTabGuidance()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L4a:
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LIZJ()
            if (r0 == 0) goto L5c
            if (r1 == 0) goto L5c
            com.ss.android.ugc.aweme.social.PrivateMergeGuideFragment r0 = new com.ss.android.ugc.aweme.social.PrivateMergeGuideFragment
            r0.<init>()
            return r0
        L58:
            r2 = 0
            goto L36
        L5a:
            r1 = 0
            goto L4a
        L5c:
            X.1DZu r0 = new X.1DZu
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.tabimpl.PrivateTab.createFragment(com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager):X.10Rc");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        int privateTabStyle;
        com.ss.android.ugc.aweme.profile.model.PrivateTab privateTab;
        int privateTabStyle2;
        com.ss.android.ugc.aweme.profile.model.PrivateTab privateTab2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (C10W6.LJJI(user)) {
            return false;
        }
        if (C10W6.LJIL(user)) {
            if (PrivateTabManager.LIZJ()) {
                return ProfileTabDismissManager.LIZ(10);
            }
            return true;
        }
        TabSetting tabSetting = user.getTabSetting();
        if (tabSetting != null && (privateTab2 = tabSetting.getPrivateTab()) != null) {
            privateTabStyle = privateTab2.getPrivateTabStyle();
        } else {
            privateTabStyle = 1;
        }
        if (privateTabStyle < 1 || privateTabStyle > 3 || privateTabStyle != 2) {
            TabSetting tabSetting2 = user.getTabSetting();
            if (tabSetting2 == null || (privateTab = tabSetting2.getPrivateTab()) == null || (privateTabStyle2 = privateTab.getPrivateTabStyle()) < 1 || privateTabStyle2 > 3 || privateTabStyle2 != 3) {
                return false;
            }
            return true;
        }
        return true;
    }
}
