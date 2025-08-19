package com.ss.android.ugc.aweme.im.compatible;

import X.C0FQE;
import X.C16GM;
import X.C1717280ugF;
import X.C1730050v0q;
import X.C1738150vDu;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1753790vd8;
import X.C1754210vdo;
import X.C1754220vdp;
import X.C1754270vdu;
import X.C1859830yOA;
import X.C1866520yYx;
import X.C1866710yZG;
import X.C19527011Ld;
import X.InterfaceC1737870vDS;
import X.InterfaceC1737920vDX;
import X.InterfaceC1866480yYt;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment5;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.experiment.ABColdLaunchOptForDuoShanExp;
import com.ss.android.ugc.aweme.im.service.experiment.ColdLaunchOptForDuoShanConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.ISessionListService;
import com.ss.android.ugc.aweme.im.utils.SessionListServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.im.performer.ImReportUseJarvisExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class MessageListPerfMonitor {
    public static final MessageListPerfMonitor LIZ = new MessageListPerfMonitor();
    public static final Map<String, C1754210vdo> LIZIZ;
    public static String LIZJ;
    public static InterfaceC1737920vDX LIZLLL;
    public static int LJ;
    public static WeakReference<Fragment> LJFF;
    public static WeakReference<Fragment> LJI;
    public static boolean LJII;
    public static final String LJIIIIZZ;
    public static Long LJIIIZ;

    public static String LJIIL(int i) {
        return i == 12 ? "message_fragment_from_familiar_tab" : "message_fragment";
    }

    static {
        new C1754210vdo();
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("message_fragment", new C1754210vdo()), TuplesKt.to("message_fragment_from_familiar_tab", new C1754210vdo()));
        LIZJ = "";
        LJII = true;
        LJIIIIZZ = "ws_connect";
    }

    public static void LIZIZ() {
        C1754210vdo c1754210vdo;
        MessageListPerfMonitor messageListPerfMonitor = LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo2 = map.get(LJIILJJIL(messageListPerfMonitor));
        if (c1754210vdo2 != null && c1754210vdo2.LJIILL == 0 && (c1754210vdo = map.get(LJIILJJIL(messageListPerfMonitor))) != null) {
            c1754210vdo.LJIILL = jCurrentTimeMillis;
        }
    }

    public static String LJIILJJIL(MessageListPerfMonitor messageListPerfMonitor) {
        messageListPerfMonitor.getClass();
        return LJIILIIL("message_fragment3_real");
    }

    public static String LJIILIIL(String str) {
        if (!Intrinsics.areEqual(str, "message_fragment3_real") && Intrinsics.areEqual(str, "message_fragment5_real")) {
            return "message_fragment_from_familiar_tab";
        }
        return "message_fragment";
    }

    public static void LIZ(String tag) {
        C1754210vdo c1754210vdo;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo2 = map.get(LJIILIIL(tag));
        if (c1754210vdo2 != null && c1754210vdo2.LIZIZ > 0 && (c1754210vdo = map.get(LJIILIIL(tag))) != null) {
            c1754210vdo.LJFF = System.currentTimeMillis();
        }
    }

    public static boolean LJFF(Integer num) {
        int iIntValue;
        C1754210vdo c1754210vdo;
        C1754210vdo c1754210vdo2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJIIL = LJIIL(iIntValue);
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo3 = map.get(strLJIIL);
        if (c1754210vdo3 == null || c1754210vdo3.LIZIZ <= 0 || (c1754210vdo = map.get(strLJIIL)) == null || c1754210vdo.LIZJ <= 0 || (c1754210vdo2 = map.get(strLJIIL)) == null || c1754210vdo2.LIZLLL <= 0) {
            return false;
        }
        return true;
    }

    public static void LJIIJ(long j) {
        C1754210vdo c1754210vdo;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        WeakReference<Fragment> weakReference = LJI;
        if ((weakReference == null || weakReference.get() == null) && (c1754210vdo = LIZIZ.get("message_fragment_from_familiar_tab")) != null) {
            c1754210vdo.LIZIZ = j;
        }
    }

    public static void LJIIZILJ(Integer num) {
        int iIntValue;
        C1754210vdo c1754210vdo;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJIIL = LJIIL(iIntValue);
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo2 = map.get(strLJIIL);
        if (c1754210vdo2 != null && c1754210vdo2.LIZIZ > 0 && (c1754210vdo = map.get(strLJIIL)) != null) {
            c1754210vdo.LJIIL = true;
        }
    }

    public final void LJIILLIIL(int i) {
        String strLJIILJJIL = LJIILJJIL(this);
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo = map.get(strLJIILJJIL);
        if (c1754210vdo != null && c1754210vdo.LJIIIIZZ == 0) {
            C1754210vdo c1754210vdo2 = map.get(strLJIILJJIL);
            if (c1754210vdo2 != null) {
                c1754210vdo2.LJIIIZ = i;
            }
            C1754210vdo c1754210vdo3 = map.get(strLJIILJJIL);
            if (c1754210vdo3 != null) {
                c1754210vdo3.LJIIIIZZ = System.currentTimeMillis();
            }
        }
    }

    public static void LIZJ(Integer num) {
        int iIntValue;
        C1754210vdo c1754210vdo;
        C1754210vdo c1754210vdo2;
        C1754210vdo c1754210vdo3;
        if (num == null) {
            iIntValue = 0;
        } else {
            if (num.intValue() == 100) {
                Map<String, C1754210vdo> map = LIZIZ;
                C1754210vdo c1754210vdo4 = map.get("message_fragment");
                if ((c1754210vdo4 == null || c1754210vdo4.LIZJ <= 0) && (c1754210vdo = map.get("message_fragment")) != null) {
                    c1754210vdo.LIZJ = System.currentTimeMillis();
                }
                C1754210vdo c1754210vdo5 = map.get("message_fragment_from_familiar_tab");
                if ((c1754210vdo5 != null && c1754210vdo5.LIZJ > 0) || (c1754210vdo2 = map.get("message_fragment_from_familiar_tab")) == null) {
                    return;
                }
                c1754210vdo2.LIZJ = System.currentTimeMillis();
                return;
            }
            iIntValue = num.intValue();
        }
        String strLJIIL = LJIIL(iIntValue);
        Map<String, C1754210vdo> map2 = LIZIZ;
        C1754210vdo c1754210vdo6 = map2.get(strLJIIL);
        if ((c1754210vdo6 == null || c1754210vdo6.LIZJ <= 0) && (c1754210vdo3 = map2.get(strLJIIL)) != null) {
            c1754210vdo3.LIZJ = System.currentTimeMillis();
        }
    }

    public final void LJIIIZ(long j) {
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        WeakReference<Fragment> weakReference = LJFF;
        if (weakReference == null || weakReference.get() == null) {
            C1754210vdo c1754210vdo = LIZIZ.get(LJIILJJIL(this));
            if (c1754210vdo != null) {
                c1754210vdo.LIZIZ = j;
            }
            C1866520yYx.LIZ(AFLambdaS392S0000000_34.get$arr$(203));
        }
        if (ImReportUseJarvisExperiment.LIZ()) {
            InterfaceC1737920vDX interfaceC1737920vDX = LIZLLL;
            if (interfaceC1737920vDX != null) {
                interfaceC1737920vDX.stop();
            }
            if (ImReportUseJarvisExperiment.LIZIZ().LIZ() && new SecureRandom().nextInt(1000) < ImReportUseJarvisExperiment.LIZIZ().LJ()) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
                platformAbility.getPerfOpt().LJIILL();
                C16GM c16gmLJJIJLIJ = perfOpt.LJJIJLIJ(10501);
                LIZLLL = c16gmLJJIJLIJ;
                if (c16gmLJJIJLIJ != null) {
                    c16gmLJJIJLIJ.start();
                }
            }
        }
    }

    public final void LJIIJJI(String from) {
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo = map.get(LJIILJJIL(this));
        if (c1754210vdo == null || c1754210vdo.LJIILLIIL <= 0) {
            C1754210vdo c1754210vdo2 = map.get(LJIILJJIL(this));
            if (c1754210vdo2 != null && (str = c1754210vdo2.LJIJ) != null && str.length() > 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1754210vdo c1754210vdo3 = map.get(LJIILJJIL(this));
            if (c1754210vdo3 != null) {
                c1754210vdo3.LJIILLIIL = jCurrentTimeMillis;
            }
            C1754210vdo c1754210vdo4 = map.get(LJIILJJIL(this));
            if (c1754210vdo4 == null) {
                return;
            }
            c1754210vdo4.LJIJ = from;
        }
    }

    public static void LJIIIIZZ(C1754220vdp holder, Integer num) {
        int iIntValue;
        LinkedHashMap<Integer, C1754220vdp> linkedHashMap;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1754210vdo c1754210vdo = LIZIZ.get(LJIIL(iIntValue));
        if (c1754210vdo != null && (linkedHashMap = c1754210vdo.LJIIJJI) != null) {
            linkedHashMap.put(Integer.valueOf(holder.LIZ), holder);
        }
    }

    @JvmStatic
    public static final void LJIILL(Fragment fragment, boolean z) {
        Fragment fragment2;
        Fragment fragment3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof MessagesFragment5)) {
            if (z) {
                LJFF = new WeakReference<>(fragment);
                LIZ("message_fragment3_real");
                return;
            }
            WeakReference<Fragment> weakReference = LJFF;
            if (weakReference == null || (fragment3 = weakReference.get()) == null || fragment3 != fragment) {
                return;
            }
            LJFF = null;
            return;
        }
        if (z) {
            LJI = new WeakReference<>(fragment);
            LIZ("message_fragment5_real");
            return;
        }
        WeakReference<Fragment> weakReference2 = LJI;
        if (weakReference2 == null || (fragment2 = weakReference2.get()) == null || fragment2 != fragment) {
            return;
        }
        LJI = null;
    }

    public static void LIZLLL(Integer num, boolean z) {
        int iIntValue;
        C1754210vdo c1754210vdo;
        C1754210vdo c1754210vdo2;
        if (num == null) {
            iIntValue = 0;
        } else {
            if (num.intValue() == 100) {
                for (Map.Entry<String, C1754210vdo> entry : LIZIZ.entrySet()) {
                    if (entry.getValue().LIZIZ > 0 && entry.getValue().LIZLLL == 0) {
                        entry.getValue().LIZLLL = System.currentTimeMillis();
                        C1754210vdo value = entry.getValue();
                        value.getClass();
                        value.LJ = "init";
                        entry.getValue().LJIIJ = z;
                    } else if (entry.getValue().LIZIZ > 0 && entry.getValue().LIZLLL > 0) {
                        C1754210vdo value2 = entry.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(value2.LJ);
                        sb.append('_');
                        sb.append("init");
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        value2.LJ = strRelease;
                        entry.getValue().LJIIJ = z;
                    }
                }
                return;
            }
            iIntValue = num.intValue();
        }
        String strLJIIL = LJIIL(iIntValue);
        Map<String, C1754210vdo> map = LIZIZ;
        C1754210vdo c1754210vdo3 = map.get(strLJIIL);
        if (c1754210vdo3 != null && c1754210vdo3.LIZIZ > 0 && ((c1754210vdo2 = map.get(strLJIIL)) == null || c1754210vdo2.LIZLLL == 0)) {
            C1754210vdo c1754210vdo4 = map.get(strLJIIL);
            if (c1754210vdo4 != null) {
                c1754210vdo4.LIZLLL = System.currentTimeMillis();
            }
            C1754210vdo c1754210vdo5 = map.get(strLJIIL);
            if (c1754210vdo5 != null) {
                c1754210vdo5.LJ = "init";
            }
            C1754210vdo c1754210vdo6 = map.get(strLJIIL);
            if (c1754210vdo6 != null) {
                c1754210vdo6.LJIIJ = z;
                return;
            }
            return;
        }
        C1754210vdo c1754210vdo7 = map.get(strLJIIL);
        if (c1754210vdo7 == null || c1754210vdo7.LIZIZ <= 0 || (c1754210vdo = map.get(strLJIIL)) == null || c1754210vdo.LIZLLL <= 0) {
            return;
        }
        C1754210vdo c1754210vdo8 = map.get(strLJIIL);
        if (c1754210vdo8 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1754210vdo8.LJ);
            sb2.append('_');
            sb2.append("init");
            String strRelease2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
            c1754210vdo8.LJ = strRelease2;
        }
        C1754210vdo c1754210vdo9 = map.get(strLJIIL);
        if (c1754210vdo9 == null) {
            return;
        }
        c1754210vdo9.LJIIJ = z;
    }

    public static void LJII(int i, int i2, int i3, int i4) {
        LinkedHashMap<Integer, C1754220vdp> linkedHashMap;
        C1754220vdp c1754220vdp;
        int iIntValue = 0;
        Integer num = 0;
        if (num != null) {
            iIntValue = num.intValue();
        }
        C1754210vdo c1754210vdo = LIZIZ.get(LJIIL(iIntValue));
        if (c1754210vdo != null && (linkedHashMap = c1754210vdo.LJIIJJI) != null && (c1754220vdp = linkedHashMap.get(Integer.valueOf(i))) != null) {
            c1754220vdp.LIZIZ = i2;
            c1754220vdp.LIZLLL = i3;
            c1754220vdp.LJ = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(int i, long j, int i2, Integer num, C19527011Ld c19527011Ld) throws JSONException {
        Object[] objArr;
        boolean z;
        int iIntValue;
        ISessionListService iSessionListServiceLIZIZ;
        Object[] objArr2;
        Object[] objArr3;
        String str;
        IMLog.i("Session enterPageEnd");
        if (c19527011Ld != null) {
            InterfaceC1737870vDS.LIZ.LIZ(c19527011Ld.LIZ, c19527011Ld.LIZIZ());
        }
        InterfaceC1737920vDX interfaceC1737920vDX = LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (interfaceC1737920vDX == null) {
            objArr = "0";
        } else {
            objArr = ProfileManager.VERSION;
        }
        if (ImReportUseJarvisExperiment.LIZ()) {
            InterfaceC1737920vDX interfaceC1737920vDX2 = LIZLLL;
            if (interfaceC1737920vDX2 != null) {
                interfaceC1737920vDX2.stop();
            }
            LIZLLL = null;
        }
        if (C1753790vd8.LIZIZ && (num == null || num.intValue() != 12)) {
            z = true;
        } else {
            z = false;
        }
        Map<String, C1754210vdo> map = LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1754210vdo c1754210vdo = map.get(LJIIL(iIntValue));
        if (c1754210vdo != null && c1754210vdo.LIZIZ > 0) {
            if (j <= 0) {
                j = System.currentTimeMillis();
            }
            C1738150vDu.LIZ = j;
            LJIIIZ = Long.valueOf(j);
            long j2 = j - c1754210vdo.LIZIZ;
            if (j2 > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_first_login", C1753790vd8.LIZ ? 1 : 0);
                jSONObject.put("im_data_ready_new", c1754210vdo.LJIIL ? 1 : 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                jSONObject.put("cold_boot_time", String.valueOf(jCurrentTimeMillis - platformAbility.getBootLog().LIZIZ()));
                jSONObject.put("cold_boot_to_tab_duration", System.currentTimeMillis() - platformAbility.getBootLog().LIZIZ());
                jSONObject.put("messageFragmentCreateTimes", LJ);
                ColdLaunchOptForDuoShanConfig coldLaunchOptForDuoShanConfig = ABColdLaunchOptForDuoShanExp.LIZ;
                jSONObject.put("isFromMayaLoginPage", false);
                jSONObject.put("isLaunchFromDesktop", false);
                IMKevaConfig.Companion.getClass();
                if (C1750190vXK.LIZ().getPreColdLaunchTs() > 0) {
                    jSONObject.put("im_tab_app_launch_interval", platformAbility.getBootLog().LIZIZ() - C1750190vXK.LIZ().getPreColdLaunchTs());
                }
                C1750190vXK.LIZ().setPreColdLaunchTs(platformAbility.getBootLog().LIZIZ());
                jSONObject.put("preload_view_start", 0);
                jSONObject.put("launch_from", c1754210vdo.LJII);
                jSONObject.put("error_code", c1754210vdo.LJIIIZ);
                jSONObject.put("count", i);
                JSONObject jSONObject2 = new JSONObject();
                long j3 = c1754210vdo.LJIIIIZZ;
                long j4 = c1754210vdo.LJI;
                if (j3 > j4 && j4 > 0) {
                    jSONObject2.put("api_duration", j3 - j4);
                }
                jSONObject2.put("duration", j2);
                long j5 = c1754210vdo.LIZLLL;
                long j6 = c1754210vdo.LIZIZ;
                if (j5 > j6) {
                    jSONObject2.put("dispatch_duration", j5 - j6);
                    jSONObject2.put("dispatch_from", c1754210vdo.LJ);
                }
                long j7 = c1754210vdo.LJFF;
                long j8 = c1754210vdo.LIZIZ;
                if (j7 > j8) {
                    jSONObject2.put("click_duration", j7 - j8);
                    jSONObject2.put("view_step_1_duration", c1754210vdo.LIZLLL - c1754210vdo.LJFF);
                }
                long j9 = c1754210vdo.LIZIZ;
                long j10 = c1754210vdo.LIZ;
                if (j9 > j10) {
                    jSONObject2.put("touch_duration", j9 - j10);
                }
                long j11 = c1754210vdo.LIZ;
                if (j11 > 0) {
                    jSONObject2.put("all_duration", j - j11);
                }
                long j12 = c1754210vdo.LJIILJJIL;
                long j13 = c1754210vdo.LIZIZ;
                if (j12 > j13 && j13 > 0) {
                    jSONObject2.put("data_get_duration", j12 - j13);
                }
                long j14 = c1754210vdo.LJIILL;
                long j15 = c1754210vdo.LJIILJJIL;
                if (j14 > j15) {
                    if (c1754210vdo.LJIIJ) {
                        long j16 = c1754210vdo.LIZLLL;
                        if (j14 > j16) {
                            jSONObject2.put("data_transform_duration", j14 - j16);
                            jSONObject2.put("data_return_2_oncreate_duration", c1754210vdo.LJIILL - c1754210vdo.LJIILJJIL);
                        }
                    } else {
                        jSONObject2.put("data_transform_duration", j14 - j15);
                    }
                }
                long j17 = c1754210vdo.LJIILLIIL;
                long j18 = c1754210vdo.LJIILL;
                if (j17 > j18) {
                    jSONObject2.put("main_thread_wait_duration_1", j17 - j18);
                }
                long j19 = c1754210vdo.LJIILIIL;
                if (j19 > 0) {
                    long j20 = c1754210vdo.LJIILJJIL;
                    if (j20 > j19) {
                        jSONObject2.put("get_snap_cache_duration", j20 - j19);
                    }
                }
                if (c1754210vdo.LJIILIIL > 0) {
                    jSONObject2.put("snap_cache_effect", c1754210vdo.LJIIJ);
                }
                long j21 = c1754210vdo.LJIIZILJ;
                long j22 = c1754210vdo.LJIILLIIL;
                if (j21 > j22) {
                    jSONObject2.put("main_thread_wait_duration_2", j21 - j22);
                }
                long j23 = c1754210vdo.LJIIZILJ;
                if (j > j23) {
                    jSONObject2.put("first_do_frame_duration", j - j23);
                }
                if (c1754210vdo.LJIJ.length() > 0) {
                    jSONObject2.put("refresh_ui_from", c1754210vdo.LJIJ);
                }
                jSONObject2.put("ws_get_connect_runned", c1754210vdo.LJIJI);
                long j24 = c1754210vdo.LJJI;
                long j25 = c1754210vdo.LJJ;
                if (j24 > j25) {
                    jSONObject2.put("bind_pull_down_duration", j24 - j25);
                }
                long j26 = c1754210vdo.LJIJJ;
                long j27 = c1754210vdo.LIZLLL;
                if (j26 > j27) {
                    jSONObject2.put("frag_distpatch_2_frag_start_duration", j26 - j27);
                }
                long j28 = c1754210vdo.LJIJJLI;
                long j29 = c1754210vdo.LJIJJ;
                if (j28 > j29) {
                    jSONObject2.put("frag_start_2_resume_duration", j28 - j29);
                }
                long j30 = c1754210vdo.LJIL;
                long j31 = c1754210vdo.LJIJJLI;
                if (j30 > j31) {
                    jSONObject2.put("frag_resume_switch_node_duration", j30 - j31);
                }
                long j32 = c1754210vdo.LJIIZILJ;
                long j33 = c1754210vdo.LJIL;
                if (j32 > j33) {
                    jSONObject2.put("frag_switch_node_to_first_frame_duration", j32 - j33);
                }
                jSONObject2.put("from_sp", c1754210vdo.LJIIJ);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("startTs", TimeUtils.stampToDate(c1754210vdo.LIZIZ));
                jSONObject4.put("conversationOkTs", TimeUtils.stampToDate(c1754210vdo.LIZJ));
                jSONObject4.put("dispatchOkTs", TimeUtils.stampToDate(c1754210vdo.LIZLLL));
                jSONObject4.put("endTs", TimeUtils.stampToDate(j));
                jSONObject4.put("startPullTs", TimeUtils.stampToDate(c1754210vdo.LJI));
                jSONObject4.put("endPullTs", TimeUtils.stampToDate(c1754210vdo.LJIIIIZZ));
                jSONObject4.put("position", i2);
                if (c19527011Ld != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(c19527011Ld.LIZ);
                    linkedHashMap.putAll(c19527011Ld.LIZIZ());
                    CommonExtKt.LJJL(jSONObject2, FormatExtensionKtKt.toJSONObject(linkedHashMap));
                }
                JSONArray jSONArray = new JSONArray();
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                for (Map.Entry<Integer, C1754220vdp> entry : c1754210vdo.LJIIJJI.entrySet()) {
                    entry.getKey().intValue();
                    C1754220vdp value = entry.getValue();
                    value.getClass();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("msgType", value.LIZIZ);
                    jSONObject5.put("createDuration", value.LIZJ);
                    jSONObject5.put("bindDuration", value.LIZLLL);
                    jSONObject5.put("position", value.LJ);
                    jSONArray.put(i5, jSONObject5);
                    i3 += value.LIZJ;
                    i4 += value.LIZLLL;
                    i5++;
                }
                jSONObject4.put("holders", jSONArray);
                jSONObject3.put("stackTrace", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enter list duration=");
                sb.append(j2);
                sb.append(" cold_boot_to_tab_duration=");
                sb.append(jSONObject.get("cold_boot_to_tab_duration"));
                sb.append(" category=");
                sb.append(jSONObject);
                sb.append(" metric=");
                sb.append(jSONObject2);
                sb.append(" holder={create:");
                sb.append(i3);
                sb.append(",bind:");
                sb.append(i4);
                sb.append("} extra=");
                sb.append(jSONObject3);
                IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
                HashMap map2 = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
                Iterator<String> itKeys2 = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map2.put(next2, JSONObjectProtectorUtils.getString(jSONObject2, next2));
                }
                if (map2.get("launch_from") != null) {
                    Object obj = map2.get("launch_from");
                    if (obj != null) {
                        map2.put("t_launch_from", obj);
                    }
                    map2.remove("launch_from");
                }
                if (map2.get("error_code") != null) {
                    Object obj2 = map2.get("error_code");
                    if (obj2 != null) {
                        map2.put("t_error_code", obj2);
                    }
                    map2.remove("error_code");
                }
                map2.put("opt_tab_perf", ProfileManager.VERSION);
                map2.put("create_duration", String.valueOf(i3));
                map2.put("bind_duration", String.valueOf(i4));
                map2.put("is_rips", ProfileManager.VERSION);
                if (!C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
                    objArr2 = "0";
                } else {
                    objArr2 = ProfileManager.VERSION;
                }
                map2.put("is_in_service_mode", objArr2);
                if (!C1754270vdu.LJI().LJIIIIZZ()) {
                    objArr3 = "0";
                } else {
                    objArr3 = ProfileManager.VERSION;
                }
                map2.put("can_show_enterprise_mode", objArr3);
                map2.put("im_init_status", PlatformAbility.LIZIZ.getPreload().getPreloadStatus());
                int i6 = 0;
                for (Map.Entry<Integer, C1754220vdp> entry2 : c1754210vdo.LJIIJJI.entrySet()) {
                    entry2.getKey().intValue();
                    if (entry2.getValue().LJFF == 1) {
                        i6++;
                    }
                }
                map2.put("vhHitNitaCacheNum", String.valueOf(i6));
                map2.put("vhTotalCreateNum", String.valueOf(c1754210vdo.LJIIJJI.size()));
                if (num != null && num.intValue() == 12) {
                    str = "from_homepage_familiar";
                } else {
                    str = "from_homepage_notification";
                }
                map2.put("type", str);
                Boolean bool = c1754210vdo.LJJII;
                if (bool != null) {
                    if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        str2 = "0";
                    }
                    map2.put("is_pitaya_ok", str2);
                }
                map2.put("b2c_mode", C1717280ugF.LIZ());
                map2.put("scene_tag", String.valueOf(num));
                map2.put("use_jarvis", objArr);
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                for (Map.Entry entry3 : ImExceptionMonitor.LJIIL().entrySet()) {
                    map2.put(entry3.getKey(), entry3.getValue());
                }
                C1866520yYx.LIZIZ(map2, c1754210vdo.LJJIFFI);
                c1754210vdo.LJJIFFI = null;
                C1866710yZG.LJFF("im_enter_list_event", map2);
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "MessageListPerfMonitor_enterListEndTrace firstFrame", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", Long.valueOf(j2)), TuplesKt.to("category", jSONObject), TuplesKt.to("metric", jSONObject2), TuplesKt.to("createDuration", Integer.valueOf(i3)), TuplesKt.to("bindDuration", Integer.valueOf(i4)), TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONObject3), TuplesKt.to("map", map2.toString())));
            }
            c1754210vdo.LIZ();
            C1859830yOA.LJIIIIZZ().b = true;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISessionListService.class, false);
            if (serviceFromMap != null) {
                iSessionListServiceLIZIZ = (ISessionListService) serviceFromMap;
            } else {
                iSessionListServiceLIZIZ = SessionListServiceImpl.LIZIZ();
            }
            iSessionListServiceLIZIZ.LIZ();
        }
        if (z) {
            C1730050v0q.LIZ().getClass();
            SDKManager.o.getIIMUtilService().getIMetricUtil().LJJZ(SDKManager.h);
        }
    }
}
