package com.ss.android.ugc.aweme.teen.protection;

import X.C1256010igG;
import X.C1314870kDC;
import X.C1314890kDE;
import X.InterfaceC1314900kDF;
import android.app.Activity;
import android.telephony.TelephonyManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ScreenTimeData;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance_protection_business.parental_platform.service.ParentalPlatformBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService;
import com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.ParentalPlatformBusinessServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.protection.api.TimeLockApi;
import com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS964S0100000_27;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TeenTimeManager {
    public static Boolean LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static int LJFF;
    public static final List<InterfaceC1314900kDF> LJI = new ArrayList();
    public static ScreenTimeData LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;

    public static long LJI() {
        return Keva.getRepo("teen_only_time_lock_repo").getLong("need_upload_time", 0L);
    }

    public static Keva LJIIJ() {
        Keva repo = Keva.getRepo("teen_only_time_lock_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static long LIZLLL() {
        int iLIZLLL = C1314890kDE.LIZ().LIZLLL();
        int iLJ = C1314890kDE.LIZ().LJ();
        if (iLIZLLL > iLJ) {
            iLIZLLL = iLJ;
        }
        return iLIZLLL * 1000;
    }

    public static long LJ() {
        if (LIZIZ == 0) {
            LIZIZ = Keva.getRepo("teen_only_time_lock_repo").getLong("last_sync_time", 0L);
        }
        return LIZIZ;
    }

    public static TeenTimeLockActivity LJIIIIZZ() {
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity instanceof TeenTimeLockActivity) {
                return (TeenTimeLockActivity) activity;
            }
        }
        return null;
    }

    public static TimeZone LJIIJJI() {
        if (LJIJI()) {
            TimeZone timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNull(timeZone);
            return timeZone;
        }
        TimeZone timeZone2 = TimeZone.getTimeZone("GMT+8");
        Intrinsics.checkNotNull(timeZone2);
        return timeZone2;
    }

    public static boolean LJIILJJIL() {
        Calendar calendar = Calendar.getInstance(LJIIJJI());
        calendar.setTimeInMillis(LIZJ());
        int i = calendar.get(11);
        if (i < 22 && i >= 6) {
            return false;
        }
        return true;
    }

    public static long LIZJ() {
        if (C1314890kDE.LIZ().LJIIJ()) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long currentTime = timeManager.getCurrentTime();
            if (currentTime > 0) {
                return currentTime;
            }
        }
        return System.currentTimeMillis();
    }

    public static long LJFF() {
        long j = Keva.getRepo("teen_only_time_lock_repo").getLong("server_record_time", 0L);
        long jLJIIIZ = (LJIIIZ() - j) - Keva.getRepo("teen_only_time_lock_repo").getLong("need_upload_time", 0L);
        if (jLJIIIZ < 0) {
            return 0L;
        }
        return jLJIIIZ;
    }

    public static boolean LJIIL() {
        if (ComplianceServiceProvider.teenModeService().isU14()) {
            return false;
        }
        long j = Keva.getRepo("teen_only_time_lock_repo").getLong("last_release_curfew", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last show curfew time: ");
        sb.append(j);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        if (LIZJ() - j >= 86400000) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL() {
        long j = Keva.getRepo("teen_only_time_lock_repo").getLong("server_record_time", 0L);
        long j2 = Keva.getRepo("teen_only_time_lock_repo").getLong("need_upload_time", 0L);
        long jLJIIIZ = LJIIIZ();
        long j3 = j + j2;
        if ((LJIILJJIL() && !LJIIL()) || j3 >= jLJIIIZ) {
            return true;
        }
        return false;
    }

    public static int LJII() throws NumberFormatException {
        String simOperator;
        TelephonyManager telephonyManager;
        int i = 0;
        try {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("phone");
            if (!(systemService instanceof TelephonyManager) || (telephonyManager = (TelephonyManager) systemService) == null || (simOperator = TelephonyManagerEntry.Companion.getSimOperator(telephonyManager, TokenCert.Companion.with("bpea-teen_protection_get_sim_operator"))) == null) {
                simOperator = "";
            }
            if (simOperator.length() > 3) {
                String strSubstring = simOperator.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                i = Integer.parseInt(strSubstring);
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.tee23", "gsim1mc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenTimeLock", "get sim operator fail");
        }
        return i;
    }

    public static long LJIIIZ() {
        Integer numValueOf;
        long jLIZJ = LIZJ();
        Calendar calendar = Calendar.getInstance(LJIIJJI());
        calendar.setTimeInMillis(jLIZJ);
        int i = calendar.get(7);
        boolean z = true;
        if (i != 1 && i != 7) {
            z = false;
            ScreenTimeData screenTimeData = LJII;
            if (screenTimeData != null) {
                numValueOf = Integer.valueOf(screenTimeData.getTimeForWeekday());
                if (numValueOf == null) {
                }
            }
            numValueOf = Integer.valueOf(ComplianceServiceProvider.teenModeService().getTeenTimeLimit(z));
        } else {
            ScreenTimeData screenTimeData2 = LJII;
            if (screenTimeData2 != null) {
                numValueOf = Integer.valueOf(screenTimeData2.getTimeForWeekend());
                if (numValueOf == null) {
                }
            }
            numValueOf = Integer.valueOf(ComplianceServiceProvider.teenModeService().getTeenTimeLimit(z));
        }
        long jIntValue = numValueOf.intValue() * 60000;
        if (C1314890kDE.LIZ().LIZIZ()) {
            return jIntValue / 10;
        }
        return jIntValue;
    }

    public static void LJIILLIIL() {
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            return;
        }
        long jLIZJ = LIZJ();
        if (jLIZJ - LIZJ < 2000) {
            return;
        }
        if (jLIZJ - LJ() > 60000 || LIZJ == 0) {
            ALog.i("TeenTimeLock", "launch sync server use time");
            TimeLockApi timeLockApi = C1314870kDC.LIZ;
            C1314870kDC.LIZ(3, 0L, null, AFLambdaS441S0000000_28.get$arr$(7), 8);
        }
        LIZJ = jLIZJ;
    }

    public static boolean LJIJI() {
        Boolean boolValueOf;
        if (C1314890kDE.LIZ().LIZJ()) {
            return false;
        }
        if (LIZ == null) {
            try {
                int iLJII = LJII();
                ALog.i("TeenTimeLock", "check time zone, sim mcc: " + iLJII);
                boolValueOf = Boolean.valueOf(ArraysKt___ArraysKt.contains(new Integer[]{460, 461, 454, 466, 455}, Integer.valueOf(iLJII)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.tee23", "useloctizon", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("TeenTimeLock", "get sim mcc fail, error: " + e.getMessage());
                boolValueOf = Boolean.TRUE;
            }
            LIZ = boolValueOf;
        }
        if (!Intrinsics.areEqual(LIZ, Boolean.FALSE) || !ComplianceServiceProvider.teenModeService().useLocalTimeZone()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(int i) {
        Iterator it = ((ArrayList) LJI).iterator();
        while (it.hasNext()) {
            ((InterfaceC1314900kDF) it.next()).onTimeLockStop(i);
        }
    }

    public static void LIZ(long j) {
        long jLJ = Keva.getRepo("teen_only_time_lock_repo").getLong("need_upload_time", 0L) + j;
        long j2 = LIZLLL;
        if (j2 == 0) {
            LIZLLL = jLJ;
        } else {
            LIZLLL = j2 + j;
        }
        if (j > 0) {
            if (jLJ > C1314890kDE.LIZ().LJ() * 1000) {
                jLJ = C1314890kDE.LIZ().LJ() * 1000;
            } else {
                LIZLLL = jLJ;
            }
            Keva.getRepo("teen_only_time_lock_repo").storeLong("need_upload_time", jLJ);
        }
        LJIIZILJ(jLJ);
    }

    public static void LJIIZILJ(long j) {
        String name;
        int i;
        int i2;
        long j2 = Keva.getRepo("teen_only_time_lock_repo").getLong("server_record_time", 0L);
        LJ = j2 + j;
        long jLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check time lock, time limit: ");
        sb.append(jLJIIIZ);
        sb.append(", total use: ");
        sb.append(LJ);
        sb.append(", local cache: ");
        sb.append(j);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isBlockTimeLockPageShow=");
        sb2.append(LJIIIIZZ);
        sb2.append(", activity=");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            name = topActivity.getClass().getName();
        } else {
            name = null;
        }
        sb2.append(name);
        sb2.append('}');
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb2));
        Ref.IntRef intRef = new Ref.IntRef();
        boolean z = true;
        if (LJIILJJIL() && !LJIIL()) {
            intRef.element = 2;
        } else if (LJ >= jLJIIIZ) {
            intRef.element = 1;
        }
        if (intRef.element != 0) {
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                ComplianceProtectionBusinessServiceProvider.LIZ.getClass();
                IParentalPlatformBusinessService parentalPlatformBusinessServiceEmptyImpl = ComplianceProtectionBusinessServiceProvider.LIZJ;
                if (parentalPlatformBusinessServiceEmptyImpl == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IParentalPlatformBusinessService.class, false);
                    if (serviceFromMap != null) {
                        parentalPlatformBusinessServiceEmptyImpl = (IParentalPlatformBusinessService) serviceFromMap;
                    } else {
                        parentalPlatformBusinessServiceEmptyImpl = ParentalPlatformBusinessServiceImpl.LIZIZ();
                    }
                }
                ComplianceProtectionBusinessServiceProvider.LIZJ = parentalPlatformBusinessServiceEmptyImpl;
                if (parentalPlatformBusinessServiceEmptyImpl == null) {
                    parentalPlatformBusinessServiceEmptyImpl = new ParentalPlatformBusinessServiceEmptyImpl();
                }
                Intrinsics.checkNotNull(activity);
                parentalPlatformBusinessServiceEmptyImpl.LIZ(activity);
            }
            int i3 = 5;
            if (ComplianceServiceProvider.teenModeService().isU14()) {
                if (intRef.element == 2) {
                    i2 = 4;
                } else {
                    i2 = 3;
                }
                intRef.element = i2;
            } else if (ComplianceServiceProvider.teenModeService().isForceMinor()) {
                if (intRef.element == 2) {
                    i = 6;
                } else {
                    i = 5;
                }
                intRef.element = i;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("show time lock, lock type: ");
            sb3.append(intRef.element);
            sb3.append(", lastShowTimeLockType=");
            sb3.append(LJFF);
            ALog.i("TeenTimeLock", StringBuilderCache.release(sb3));
            if (intRef.element != LJFF) {
                if (LJIIIIZZ) {
                    LJIIIZ = true;
                } else {
                    LJIIIZ = false;
                    TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(intRef, 856), AFLambdaS326S0000000_28.get$arr$(607));
                    Iterator it2 = ((ArrayList) LJI).iterator();
                    while (it2.hasNext()) {
                        InterfaceC1314900kDF interfaceC1314900kDF = (InterfaceC1314900kDF) it2.next();
                        int i4 = intRef.element;
                        if (i4 == 1 || i4 == i3 || i4 == 3) {
                            interfaceC1314900kDF.onTimeLockStart(0);
                        }
                        int i5 = intRef.element;
                        if (i5 == 2 || i5 == 6 || i5 == 4) {
                            interfaceC1314900kDF.onTimeLockStart(1);
                        }
                        i3 = 5;
                    }
                    LJFF = intRef.element;
                }
            }
        }
        if (j2 < jLJIIIZ && j > 0) {
            if (LJ >= jLJIIIZ) {
                C1256010igG.LIZIZ(6);
            } else {
                z = false;
            }
            LJIJ(j, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    public static void LJIJ(long j, boolean z) {
        boolean z2;
        ?? EmptyList;
        List listSplit$default;
        long jLongValue = 0;
        if (j <= 0) {
            return;
        }
        long jLIZLLL = LIZLLL();
        if (j >= jLIZLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (LIZLLL % jLIZLLL == 0 && z2) {
                C1256010igG.LIZIZ(0);
            } else {
                return;
            }
        }
        Ref.LongRef longRef = new Ref.LongRef();
        String string = LJIIJ().getString("time_scene_record", null);
        if (string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            EmptyList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listLIZJ = C1256010igG.LIZJ(EmptyList, false);
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull(listLIZJ);
        if (pair != null) {
            jLongValue = ((Number) pair.getSecond()).longValue();
        }
        longRef.element = jLongValue;
        TimeLockApi timeLockApi = C1314870kDC.LIZ;
        C1314870kDC.LIZ(1, j, listLIZJ, new ALambdaS964S0100000_27(longRef, 2), 4);
    }

    public static void LJIILL(long j, boolean z, boolean z2, Integer num, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset use time: ");
        sb.append(j);
        sb.append(" ms, from server: ");
        sb.append(z);
        sb.append(", clean local cache: ");
        sb.append(z2);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        long jLJFF = LJFF();
        Keva.getRepo("teen_only_time_lock_repo").storeLong("server_record_time", j);
        if (z2) {
            Keva.getRepo("teen_only_time_lock_repo").storeLong("need_upload_time", 0L);
        }
        if (z) {
            LIZIZ = LIZJ();
            Keva.getRepo("teen_only_time_lock_repo").storeLong("last_sync_time", LIZIZ);
        }
        if (j >= 0) {
            long jAbs = Math.abs(LJFF() - jLJFF);
            if (jAbs > 2000) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("diff time: ");
                sb2.append(jAbs);
                sb2.append(" ms, need restart");
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb2));
                TeenTimeLockTimer teenTimeLockTimer = TeenTimeLockTimer.a;
                ALog.i("TeenTimeLock", "restart count down timer");
                teenTimeLockTimer.LIZ();
                teenTimeLockTimer.LIZJ(num);
            }
        }
    }
}
