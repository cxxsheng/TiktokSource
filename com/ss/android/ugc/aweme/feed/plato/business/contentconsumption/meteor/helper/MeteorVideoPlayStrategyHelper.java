package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes45.dex */
public final class MeteorVideoPlayStrategyHelper {
    public static final MeteorVideoPlayStrategyHelper LIZ = new MeteorVideoPlayStrategyHelper();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final List<String> LIZLLL = new ArrayList();
    public static String LJ = "";

    public static void LIZJ(Aweme aweme) {
        if (aweme != null && aweme.getAid() != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            LJ = aid;
        }
    }

    public static String LIZ(String str) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(int i, Aweme aweme) {
        if (i == 4 || aweme == null || !aweme.isMeteor() || TextUtils.isEmpty(aweme.getAid())) {
            return true;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        String strLIZ = LIZ(aid);
        ArrayList arrayList = (ArrayList) LIZLLL;
        if (arrayList.contains(strLIZ)) {
            arrayList.remove(strLIZ);
            LIZJ.remove(strLIZ);
            return true;
        }
        if (i == 1 && !LIZJ.contains(strLIZ) && TextUtils.equals(aweme.getAid(), LJ)) {
            return true;
        }
        Set<String> set = LIZIZ;
        if (!set.contains(strLIZ) && !aweme.hasViewed()) {
            return true;
        }
        if (set.contains(strLIZ)) {
            CrashlyticsWrapper.log(3, "BaseListFragmentPanel", "meteor video can not play 1");
        }
        if (aweme.hasViewed()) {
            CrashlyticsWrapper.log(3, "BaseListFragmentPanel", "meteor video can not play 2");
        }
        LIZJ.add(strLIZ);
        return false;
    }
}
