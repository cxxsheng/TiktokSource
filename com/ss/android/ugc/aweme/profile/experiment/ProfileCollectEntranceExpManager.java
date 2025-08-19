package com.ss.android.ugc.aweme.profile.experiment;

import X.C1275550jBm;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class ProfileCollectEntranceExpManager {
    public static final Map<String, Integer> LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final Lazy LIZJ;

    static {
        ProfileCollectEntranceExpManager profileCollectEntranceExpManager = new ProfileCollectEntranceExpManager();
        LIZ = new LinkedHashMap();
        LIZIZ = new LinkedHashMap();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(536));
        EventBusWrapper.register(profileCollectEntranceExpManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            r4 = 1
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
            if (r0 == 0) goto L4f
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L4f
            java.util.Iterator r3 = r0.iterator()
        L1b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r1 = r0.getId()
            r0 = 16
            if (r1 != r0) goto L1b
        L30:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
            if (r2 == 0) goto L4f
            com.ss.android.ugc.aweme.profile.model.TabMergedGuidance r0 = r2.getTabMergedGuidance()
            if (r0 == 0) goto L4f
            java.lang.Boolean r1 = r0.getBubbleGuidance()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L44:
            boolean r0 = X.C19274310Ly.LIZ()
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
            return r4
        L4d:
            r2 = 0
            goto L30
        L4f:
            r1 = 0
            goto L44
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.experiment.ProfileCollectEntranceExpManager.LIZIZ():boolean");
    }

    public static String LIZ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    @Subscribe
    public final void onABRequestReturnEvent(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = LIZJ;
        ((Keva) lazy.getValue()).storeInt(LIZ("profile_collect_entrance_exp"), ABManager.getInstance().getIntValue(true, "profile_favorite_migrate_strategy", 31744, 0));
        ((Keva) lazy.getValue()).storeInt(LIZ("profile_collect_entrance_landing_exp"), ABManager.getInstance().getIntValue(true, "profile_favorite_migrate_landing_strategy", 31744, 0));
    }
}
