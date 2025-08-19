package com.bytedance.qss.common.deviceinfos;

import O.O;
import X.C1259990img;
import X.C1260000imh;
import Y.ARunnableS160S0200000_27;
import android.os.Debug;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public final class DeviceInfoUtils {
    public static final Long LIZIZ = Long.valueOf(System.currentTimeMillis());
    public static final String LIZJ = "jkdzx_process_info_keva";
    public final ScheduledExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);

    public enum CpuState {
        USER,
        NICE,
        SYSTEM,
        IDLE
    }

    /* loaded from: classes13.dex */
    public enum Moment {
        BOOT,
        NORMAL,
        MOMENT1,
        MOMENT2
    }

    /* loaded from: classes13.dex */
    public enum tempMoment {
        BOOT,
        NORMAL
    }

    public static Map LIZIZ() throws IOException {
        BufferedReader bufferedReader;
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(Process.myPid());
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(strValueOf);
            sb.append("/stat");
            bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
        } catch (IOException | NumberFormatException unused) {
        }
        try {
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split(" ");
                if (strArrSplit.length >= 17) {
                    long j = Long.parseLong(strArrSplit[13]) * 10;
                    long j2 = Long.parseLong(strArrSplit[14]) * 10;
                    map.put(CpuState.USER, Long.valueOf(j));
                    map.put(CpuState.SYSTEM, Long.valueOf(j2));
                }
            }
            bufferedReader.close();
            try {
                map.put(CpuState.IDLE, 0L);
            } catch (Exception unused2) {
            }
            return map;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void LIZ(Moment moment) {
        try {
            Map mapLIZIZ = LIZIZ();
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ.longValue();
            long j = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-count"));
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            String str = memoryInfo.getMemoryStats().get("summary.native-heap");
            Objects.requireNonNull(str);
            long j2 = Long.parseLong(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append(moment.toString());
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            HashMap map = (HashMap) mapLIZIZ;
            Long l = (Long) map.get(CpuState.USER);
            Long l2 = (Long) map.get(CpuState.SYSTEM);
            if (l != null) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("user_time", l.longValue());
            }
            if (l2 != null) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("system_time", l2.longValue());
            }
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("alive_duration", jCurrentTimeMillis);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("gc_count", j);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("native_heap", j2);
        } catch (Exception unused) {
        }
    }

    public final void LIZJ(Moment moment) {
        C1260000imh c1260000imh = (C1260000imh) SettingsManager.getInstance().getValueSafely("deviceinfo_settings_config", C1260000imh.class, C1259990img.LIZ);
        if (c1260000imh != null && c1260000imh.LIZ) {
            if (moment == Moment.BOOT) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                tempMoment[] tempmomentArrValues = tempMoment.values();
                int length = tempmomentArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        tempMoment tempmoment = tempmomentArrValues[i];
                        new StringBuilder();
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(O.C(LIZJ, tempmoment.toString()), 1);
                        long j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("user_time", -1L);
                        long j2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("system_time", -1L);
                        long j3 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("alive_duration", -1L);
                        long j4 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("gc_count", -1L);
                        long j5 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("native_heap", -1L);
                        if (j == -1 || j2 == -1 || j3 == -1 || j4 == -1 || j5 == -1) {
                            break;
                        }
                        eventMapBuilder.appendParam(O.C("user_time_", tempmoment.toString().toLowerCase()), j);
                        eventMapBuilder.appendParam(O.C("system_time_", tempmoment.toString().toLowerCase()), j2);
                        eventMapBuilder.appendParam(O.C("alive_duration_", tempmoment.toString().toLowerCase()), j3);
                        eventMapBuilder.appendParam(O.C("gc_count_", tempmoment.toString().toLowerCase()), j4);
                        eventMapBuilder.appendParam(O.C("native_heap_", tempmoment.toString().toLowerCase()), j5);
                        i++;
                    } else {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("qss_deviceInfo", eventMapBuilder.builder(), "com.bytedance.qss.common.deviceinfos.DeviceInfoUtils", "com.bytedance.qss.common.deviceinfos.DeviceInfoUtils", "doReportProcessInfo", "()V", "0");
                        break;
                    }
                }
                LIZ(moment);
                return;
            }
            if (moment == Moment.NORMAL) {
                this.LIZ.scheduleWithFixedDelay(new ARunnableS160S0200000_27(this, moment, 34), 0L, 2L, TimeUnit.MINUTES);
            } else if (moment == Moment.MOMENT1) {
                LIZ(moment);
            } else if (moment == Moment.MOMENT2) {
                LIZ(moment);
            }
        }
    }
}
