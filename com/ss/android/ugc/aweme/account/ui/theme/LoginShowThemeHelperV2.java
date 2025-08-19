package com.ss.android.ugc.aweme.account.ui.theme;

import X.C0VDA;
import X.C0VJ5;
import X.C411590FyE;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.ILoginShowThemeService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.DateUtils;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginShowThemeHelperV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(334));
    public static final HashMap<String, Boolean> LIZIZ = new HashMap<>();
    public static C411590FyE LIZJ;
    public static C0VJ5 LIZLLL;
    public static Disposable LJ;

    public static boolean LIZ() {
        String strLJIIIIZZ;
        C0VJ5 c0vj5 = LIZLLL;
        if (c0vj5 != null) {
            strLJIIIIZZ = c0vj5.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (strLJIIIIZZ == null || strLJIIIIZZ.length() <= 0 || zIsTeenModeOn || zIsGuestMode) {
            return false;
        }
        return true;
    }

    public static long LIZIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("test_get_cur_time_sec", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ui.the.tes11", "isena", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (booleanValue) {
            return System.currentTimeMillis() / 1000;
        }
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        return timeManager.getCurrentTime() / 1000;
    }

    public static void LJFF() {
        if (LIZ()) {
            Disposable disposable = LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LJ = null;
            LJ = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(266), 108));
        }
    }

    public static void LIZJ(Bundle bundle) {
        String strLJIIIIZZ;
        C0VJ5 c0vj5 = LIZLLL;
        String strLJIIIIZZ2 = null;
        if (c0vj5 != null && (strLJIIIIZZ = c0vj5.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0) {
            C0VJ5 c0vj52 = LIZLLL;
            if (c0vj52 != null) {
                strLJIIIIZZ2 = c0vj52.LJIIIIZZ();
            }
            bundle.putString("redirect_url_after_login", strLJIIIIZZ2);
        }
    }

    public static void LIZLLL(Bundle bundle) {
        List<C0VJ5> listLIZ;
        int iLJI;
        int iLIZIZ;
        C0VDA c0vdaLJFF;
        List<String> listLIZIZ;
        C0VJ5 c0vj5;
        List<C0VJ5> listLIZ2;
        Object next;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (AccountProxyService.userService().isLogin()) {
            return;
        }
        C411590FyE c411590FyE = LIZJ;
        if (c411590FyE != null) {
            listLIZ = c411590FyE.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ == null) {
            AccountLog.LIZJ("LoginShowThemeHelperV2", "theme list is empty");
            return;
        }
        String string = bundle.getString("themeId", "");
        Intrinsics.checkNotNull(string);
        int i = 0;
        if (string.length() > 0) {
            C411590FyE c411590FyE2 = LIZJ;
            if (c411590FyE2 != null && (listLIZ2 = c411590FyE2.LIZ()) != null) {
                Iterator<T> it = listLIZ2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C0VJ5 c0vj52 = (C0VJ5) next;
                        if (TextUtils.equals(c0vj52.LJIIJ(), string) && LJ(c0vj52.LJIIIZ(), c0vj52.LIZIZ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c0vj5 = (C0VJ5) next;
            } else {
                c0vj5 = null;
            }
            LIZLLL = c0vj5;
            LIZJ(bundle);
            return;
        }
        String string2 = bundle.getString("enter_from", "");
        String string3 = bundle.getString("enter_method", "");
        boolean z = bundle.getBoolean("is_cold_start_guide", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string2);
        sb.append('_');
        sb.append(string3);
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ();
        Iterator<C0VJ5> it2 = listLIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C0VJ5 next2 = it2.next();
            int iLJII = next2.LJII();
            String strLJIIJ = next2.LJIIJ();
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
            long jLJIIIZ = next2.LJIIIZ();
            long jLIZIZ = next2.LIZIZ();
            boolean zLIZ = next2.LIZ();
            Lazy lazy = LoginThemeKevaV2.LIZ;
            int iLIZIZ2 = DateUtils.LIZIZ(System.currentTimeMillis()) - LoginThemeKevaV2.LIZIZ().getInt("key_start_show_theme_day", i);
            C411590FyE c411590FyE3 = LIZJ;
            if (c411590FyE3 == null || (iLIZIZ = c411590FyE3.LIZIZ()) <= 0) {
                iLIZIZ = UserPublishActiveness.INVALID_VALUE;
            }
            if (iLIZIZ2 < iLIZIZ) {
                Keva kevaLIZIZ = LoginThemeKevaV2.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_theme_show_counts_");
                sb2.append(strLJIIJ);
                if (kevaLIZIZ.getInt(StringBuilderCache.release(sb2), 0) >= iLJII) {
                    continue;
                }
                i = 0;
            }
            if (z) {
                c0vdaLJFF = next2.LIZLLL();
            } else {
                c0vdaLJFF = next2.LJFF();
            }
            if (c0vdaLJFF != null && ((c0vdaLJFF.LIZ() || ((listLIZIZ = c0vdaLJFF.LIZIZ()) != null && listLIZIZ.contains(strRelease))) && LJ(jLJIIIZ, jLIZIZ))) {
                boolean zAreEqual = !zLIZ;
                Iterator it3 = ServiceManager.get().getServices(ILoginShowThemeService.class, true).iterator();
                while (it3.hasNext()) {
                    HashMap<String, Boolean> mapLIZ = ((ILoginShowThemeService) it3.next()).LIZ();
                    if (mapLIZ != null) {
                        LIZIZ.putAll(mapLIZ);
                    }
                }
                HashMap<String, Boolean> map = LIZIZ;
                if (map.containsKey(strLJIIJ)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("themeId is ");
                    sb3.append(strLJIIJ);
                    sb3.append(", double check result is ");
                    Boolean bool = map.get(strLJIIJ);
                    Boolean bool2 = Boolean.TRUE;
                    sb3.append(Intrinsics.areEqual(bool, bool2));
                    AccountLog.LIZJ("LoginShowThemeHelperV2", StringBuilderCache.release(sb3));
                    zAreEqual = Intrinsics.areEqual(map.get(strLJIIJ), bool2);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("themeId is ");
                    sb4.append(strLJIIJ);
                    sb4.append(", enableWithoutCheck is ");
                    sb4.append(zAreEqual);
                    AccountLog.LIZJ("LoginShowThemeHelperV2", StringBuilderCache.release(sb4));
                }
                if (zAreEqual) {
                    LIZLLL = next2;
                    break;
                }
            }
            i = 0;
        }
        if (!z) {
            Lazy lazy2 = LoginThemeKevaV2.LIZ;
            C0VJ5 c0vj53 = LIZLLL;
            if (c0vj53 != null) {
                iLJI = c0vj53.LJI();
            } else {
                iLJI = UserPublishActiveness.INVALID_VALUE;
            }
            if (DateUtils.LIZIZ(System.currentTimeMillis()) - LoginThemeKevaV2.LIZIZ().getInt("key_last_show_theme_day", 0) < iLJI) {
                LIZLLL = null;
            }
            C0VJ5 c0vj54 = LIZLLL;
            if (c0vj54 != null) {
                LoginThemeKevaV2.LIZJ(bundle, c0vj54.LJIIJ(), z);
            }
        }
        C0VJ5 c0vj55 = LIZLLL;
        if (c0vj55 != null) {
            bundle.putString("themeId", c0vj55.LJIIJ());
            LIZJ(bundle);
        }
    }

    public static boolean LJ(long j, long j2) {
        long jLIZIZ = LIZIZ();
        if (j <= 0 || j2 <= 0 || (j <= jLIZIZ && jLIZIZ < j2)) {
            return true;
        }
        return false;
    }
}
