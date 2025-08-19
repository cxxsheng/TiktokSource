package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.C10W6;
import X.C19274310Ly;
import X.C817760Vvn;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectionTab implements IProfileTab {
    public static volatile CollectionTab LIZ;

    public static CollectionTab LIZ() {
        if (LIZ == null) {
            synchronized (CollectionTab.class) {
                if (LIZ == null) {
                    LIZ = new CollectionTab();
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
        return 16;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f116e24);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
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
            boolean r0 = r5.isMyProfile()
            if (r0 == 0) goto L62
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.ss.android.ugc.aweme.profile.experiment.ProfileCollectEntranceExpManager.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
            if (r0 == 0) goto L60
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L60
            java.util.Iterator r3 = r0.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r1 = r0.getId()
            r0 = 16
            if (r1 != r0) goto L27
        L3c:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
            if (r2 == 0) goto L60
            com.ss.android.ugc.aweme.profile.model.TabMergedGuidance r0 = r2.getTabMergedGuidance()
            if (r0 == 0) goto L60
            java.lang.Boolean r1 = r0.getTabGuidance()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L50:
            boolean r0 = X.C19274310Ly.LIZ()
            if (r0 == 0) goto L62
            if (r1 == 0) goto L62
            com.ss.android.ugc.aweme.profile.tab.ui.CollectMergeGuideFragment r0 = new com.ss.android.ugc.aweme.profile.tab.ui.CollectMergeGuideFragment
            r0.<init>()
            return r0
        L5e:
            r2 = 0
            goto L3c
        L60:
            r1 = 0
            goto L50
        L62:
            com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment r0 = new com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.tabimpl.CollectionTab.createFragment(com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager):X.10Rc");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (C10W6.LJIL(user) && C19274310Ly.LIZ()) {
            return ProfileTabDismissManager.LIZ(16);
        }
        return true;
    }
}
