package com.ss.android.ugc.aweme.profile;

import X.C08RA;
import X.InterfaceC19331810dN;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.api.UserProfileTaskApiManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

/* loaded from: classes33.dex */
public final class UserProfileTaskManager implements InterfaceC19331810dN {
    public static int LIZJ;
    public static int LIZLLL;
    public static boolean LJFF;
    public static final UserProfileTaskManager LIZ = new UserProfileTaskManager();
    public static final Keva LIZIZ = Keva.getRepo("keva_repo_profile_component");
    public static int LJ = -1;
    public static final NextLiveData<Boolean> LJI = new NextLiveData<>();

    @Override // X.InterfaceC19331810dN
    public final void LIZIZ() {
        UserProfileTaskApiManager.LIZIZ();
    }

    public static boolean LJIIJJI() {
        return EzPermission.isGranted(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.READ_CONTACTS");
    }

    @Override // X.InterfaceC19331810dN
    public final int LIZLLL() {
        return LIZIZ.getInt(C08RA.LIZ("auth_address_book_reward_amount"), 0);
    }

    @Override // X.InterfaceC19331810dN
    public final boolean LJ() {
        if (LJIIJJI()) {
            LJIILL(2, 3);
            return false;
        }
        if (LJIIIIZZ() != 2 || LIZLLL >= LIZJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19331810dN
    public final void LJFF() {
        if (LIZ() && LJIIIIZZ() == 2) {
            UserProfileTaskApiManager.LIZ(2);
        }
    }

    @JvmStatic
    public static final void LJI() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (LIZ.LIZ() && LJIIIIZZ() == 1 && !curUser.nicknameUpdateReminder()) {
            UserProfileTaskApiManager.LIZ(1);
        }
    }

    @JvmStatic
    public static final void LJII() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (LIZ.LIZ() && LJIIIIZZ() == 1 && !curUser.avatarUpdateReminder()) {
            UserProfileTaskApiManager.LIZ(1);
        }
    }

    public static int LJIIIIZZ() {
        int i = LJ;
        if (i == -1) {
            Keva keva = LIZIZ;
            int i2 = keva.getInt(C08RA.LIZ("user_info_completion_reward_task_status"), 0);
            int i3 = keva.getInt(C08RA.LIZ("auth_address_book_reward_task_status"), 0);
            if (i2 == 1) {
                return 1;
            }
            if (i3 != 1) {
                return -1;
            }
            return 2;
        }
        return i;
    }

    @JvmStatic
    public static final String LJIIJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        int iLJIIIZ = LJIIIZ(1);
        String string = LIZIZ.getString(C08RA.LIZ("user_info_completion_reward_tag"), "");
        if (LJ == 1 && LIZLLL < LIZJ && iLJIIIZ != 0 && curUser != null) {
            if (curUser.nicknameUpdateReminder() || curUser.avatarUpdateReminder()) {
                return string;
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJIIL() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && !curUser.avatarUpdateReminder() && !curUser.nicknameUpdateReminder()) {
            LJIILL(1, 3);
            return false;
        }
        if (LJIIIIZZ() != 1 || LIZLLL >= LIZJ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC19331810dN
    public final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC19331810dN
    public final String LIZJ() {
        int iLJIIIZ = LJIIIZ(2);
        String string = LIZIZ.getString(C08RA.LIZ("auth_address_book_reward_tag"), "");
        if (!LJIIJJI() && LJ == 2 && LIZLLL < LIZJ && iLJIIIZ != 0) {
            return string;
        }
        return null;
    }

    @JvmStatic
    public static final int LJIIIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            return LIZIZ.getInt(C08RA.LIZ("auth_address_book_reward_amount"), 0);
        }
        return LIZIZ.getInt(C08RA.LIZ("user_info_completion_reward_amount"), 0);
    }

    @JvmStatic
    public static final void LJIILIIL(int i) {
        LJ = i;
        Keva keva = LIZIZ;
        long j = keva.getLong(C08RA.LIZ("task_last_show_time"), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j > 86400000) {
            keva.storeInt(C08RA.LIZ("cur_task_show_times"), keva.getInt(C08RA.LIZ("cur_task_show_times"), 0) + 1);
            keva.storeLong(C08RA.LIZ("task_last_show_time"), jCurrentTimeMillis);
            if (keva.getInt(C08RA.LIZ("cur_task_show_times"), 0) >= LIZJ) {
                LJIILL(i, 2);
                LIZLLL = 0;
            }
        }
    }

    @JvmStatic
    public static final void LJIILL(int i, int i2) {
        if (i != 1) {
            if (i == 2) {
                LIZIZ.storeInt(C08RA.LIZ("auth_address_book_reward_task_status"), i2);
            }
        } else {
            if (i2 == 3 && LIZIZ.getInt(C08RA.LIZ("user_info_completion_reward_task_status"), 0) != 3) {
                LJI.postValue(Boolean.TRUE);
            }
            LIZIZ.storeInt(C08RA.LIZ("user_info_completion_reward_task_status"), i2);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(int i, Integer num, String str) {
        if (i != 1) {
            if (i == 2) {
                if (str != null) {
                    LIZIZ.storeString(C08RA.LIZ("auth_address_book_reward_tag"), str);
                }
                if (num != null) {
                    num.intValue();
                    LIZIZ.storeInt(C08RA.LIZ("auth_address_book_reward_amount"), num.intValue());
                    LJIILL(2, 1);
                    return;
                }
                return;
            }
            return;
        }
        if (str != null) {
            LIZIZ.storeString(C08RA.LIZ("user_info_completion_reward_tag"), str);
        }
        if (num != null) {
            num.intValue();
            LIZIZ.storeInt(C08RA.LIZ("user_info_completion_reward_amount"), num.intValue());
        }
        LJIILL(1, 1);
    }
}
