package com.ss.android.ugc.aweme.mute.mutebusiness.utils;

import X.C855730Xaq;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes44.dex */
public final class MuteStoreUtils {
    public static final Keva LIZ = Keva.getRepo("reputation_status_save");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(329));

    public static long LIZJ() {
        User curUser;
        IAccountUserService iAccountUserService = (IAccountUserService) LIZIZ.getValue();
        if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null) {
            return curUser.getRegisterTime() * 1000;
        }
        return 0L;
    }

    public static boolean LIZ() {
        String curUserId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("have_set_mute");
        IAccountUserService iAccountUserService = (IAccountUserService) LIZIZ.getValue();
        if (iAccountUserService != null) {
            curUserId = iAccountUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        sb.append(curUserId);
        return LIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static int LIZIZ(String str) {
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute_open_douyin");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        return c855730Xaq.LIZ(0, StringBuilderCache.release(sb));
    }

    public static void LIZLLL(Integer num, String str) {
        if (num != null) {
            num.intValue();
            C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mute_open_douyin");
            sb.append(str);
            c855730Xaq.LIZLLL(num.intValue(), StringBuilderCache.release(sb));
        }
    }
}
