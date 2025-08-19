package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C114G;
import X.C19512111Fk;
import X.C805902yc;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes12.dex */
public final class ViewerAndVisitorsRegistry extends AbstractC760202rF {
    public static volatile ViewerAndVisitorsRegistry LJ;
    public final String LIZJ = "viewer_and_visitors";
    public final String LIZLLL = "aweme://privacy/setting?sub_page=viewer_and_visitors";

    public static ViewerAndVisitorsRegistry LJI() {
        if (LJ == null) {
            synchronized (ViewerAndVisitorsRegistry.class) {
                if (LJ == null) {
                    LJ = new ViewerAndVisitorsRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean zLIZ = C805902yc.LIZ();
        boolean zLJII = C114G.LIZIZ.LJII();
        boolean zShowProfileVisitorSwitch = C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false);
        if (!zLIZ) {
            if (zLJII || zShowProfileVisitorSwitch) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getTitle() {
        /*
            r4 = this;
            X.114G r0 = X.C114G.LIZIZ
            boolean r3 = r0.LJII()
            X.11Fk r2 = X.C19512111Fk.LIZIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
            r0 = 0
            boolean r0 = r2.showProfileVisitorSwitch(r1, r0)
            if (r3 == 0) goto L21
            if (r0 != 0) goto L27
            r0 = 2131852801(0x7f117e01, float:1.933923E38)
        L1c:
            java.lang.String r0 = X.C03BS.LIZ(r0)
            return r0
        L21:
            if (r0 == 0) goto L27
            r0 = 2131849851(0x7f11727b, float:1.9333248E38)
            goto L1c
        L27:
            r0 = 2131852802(0x7f117e02, float:1.9339233E38)
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.search.privacy.ViewerAndVisitorsRegistry.getTitle():java.lang.String");
    }
}
