package com.bytedance.android.monitorV2.hybridSetting;

import X.C2337881GWp;
import X.C2337891GWq;
import X.C2338481GYx;
import X.InterfaceC2337901GWr;
import android.content.Context;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.hybridSetting.HybridSettingManagerImplV2;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class HybridSettingManagerImplV2 implements IHybridSettingManager {
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public final HybridSettingInitConfig LIZ;
    public volatile InterfaceC2337901GWr LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void parseSettings() {
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final HybridSettingInitConfig getInitConfig() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Map<String, Integer> getAllEventSample() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final BidInfo getBidInfo() {
        return this.LIZIZ.getBidInfo();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final CheckFilter getCheckFilter() {
        return this.LIZIZ.getCheckFilter();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final int getDuration() {
        return this.LIZIZ.getDuration();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Set<String> getHostWhiteSet() {
        return this.LIZIZ.getHostWhiteSet();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getSettingId() {
        return this.LIZIZ.getSettingId();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final SwitchConfig getSwitch() {
        return this.LIZIZ.LIZ();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getUpdateTime() {
        return this.LIZIZ.getUpdateTime();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final List<C2338481GYx> getRexList() {
        List<C2338481GYx> list = this.LIZIZ.getBidInfo().regexList;
        Intrinsics.checkNotNullExpressionValue(list, "hybridSettingDelegator.getBidInfo().regexList");
        return list;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void loopUpdate() {
        try {
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-settingsThreadExecutor>(...)");
            ((ScheduledExecutorService) value).submit(new Runnable() { // from class: X.1GWn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2337881GWp c2337881GWpLIZ = ((InterfaceC2337931GWu) this.a.LIZJ.getValue()).LIZ();
                    if (c2337881GWpLIZ != null) {
                        this.a.LIZIZ = new C2337891GWq(c2337881GWpLIZ);
                        C2337811GWi.LIZ.getClass();
                        C2337801GWh.LIZ();
                        C2337801GWh.LIZIZ();
                        MonitorLog.i("HybridSettingRequestServiceV2_update", "monitor setting update succeeded");
                        HybridSettingManagerImplV2 hybridSettingManagerImplV2 = this.a;
                        hybridSettingManagerImplV2.updateForDuration(hybridSettingManagerImplV2.LIZIZ.getDuration());
                    } else {
                        MonitorLog.e("HybridSettingRequestServiceV2_update", "monitor setting update failed");
                        this.a.updateForDuration(600);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_loopUpdate JsonOptConfig.isJsonOptEnable(): ");
                    sb.append(C1563820qgj.LIZ);
                    MonitorLog.d("HybridSettingRequestServiceV2", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("_loopUpdate cost: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    MonitorLog.d("HybridSettingRequestServiceV2", StringBuilderCache.release(sb2));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb12", "loou", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public HybridSettingManagerImplV2(HybridSettingInitConfig initConfig) {
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LIZ = initConfig;
        this.LIZIZ = new C2337891GWq(new C2337881GWp());
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 151));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(1));
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void updateForDuration(int i) {
        if (i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor setting update after ");
            sb.append(i);
            sb.append(" secs");
            MonitorLog.i("HybridSettingRequestServiceV2_update", StringBuilderCache.release(sb));
            Runnable runnable = new Runnable() { // from class: X.1GWt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.loopUpdate();
                }
            };
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-settingsThreadExecutor>(...)");
            ((ScheduledExecutorService) value).schedule(runnable, i, TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void init(Context context, boolean z) {
        if (!LJ.compareAndSet(false, true)) {
            return;
        }
        try {
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-settingsThreadExecutor>(...)");
            ((ScheduledExecutorService) value).submit(new Runnable() { // from class: X.1GWm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int duration;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.a.LIZIZ = new InterfaceC2337901GWr() { // from class: X.1GXn
                        public BidInfo LIZ;
                        public SwitchConfig LIZIZ;
                        public long LIZJ;
                        public int LIZLLL;
                        public long LJ;
                        public Map<String, Integer> LJFF;
                        public Set<String> LJI;
                        public CheckFilter LJII;

                        @Override // X.InterfaceC2337901GWr
                        public final int getDuration() {
                            return this.LIZLLL;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final long getSettingId() {
                            return this.LJ;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final long getUpdateTime() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final Map<String, Integer> LIZIZ() {
                            if (this.LJFF == null) {
                                synchronized (this) {
                                    if (this.LJFF == null) {
                                        this.LJFF = C2338111GXm.LIZLLL();
                                    }
                                }
                            }
                            Map<String, Integer> map = this.LJFF;
                            if (map == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("eventSample");
                                return null;
                            }
                            return map;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final CheckFilter getCheckFilter() {
                            if (this.LJII == null) {
                                synchronized (this) {
                                    if (this.LJII == null) {
                                        this.LJII = C2338111GXm.LIZJ();
                                    }
                                }
                            }
                            CheckFilter checkFilter = this.LJII;
                            if (checkFilter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("checkFilter");
                                return null;
                            }
                            return checkFilter;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final Set<String> getHostWhiteSet() {
                            if (this.LJI == null) {
                                synchronized (this) {
                                    if (this.LJI == null) {
                                        this.LJI = C2338111GXm.LJ();
                                    }
                                }
                            }
                            Set<String> set = this.LJI;
                            if (set == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("hostWhiteSet");
                                return null;
                            }
                            return set;
                        }

                        {
                            long j;
                            int iLIZ;
                            C1GYP c1gyp = C2338111GXm.LIZ;
                            if (c1gyp != null) {
                                j = c1gyp.getLong("update_time");
                            } else {
                                j = 0;
                            }
                            this.LIZJ = j;
                            C1GYP c1gyp2 = C2338111GXm.LIZ;
                            if (c1gyp2 != null) {
                                iLIZ = c1gyp2.LIZ();
                            } else {
                                iLIZ = 0;
                            }
                            this.LIZLLL = iLIZ;
                            C1GYP c1gyp3 = C2338111GXm.LIZ;
                            this.LJ = c1gyp3 != null ? c1gyp3.getLong("setting_id") : 0L;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final SwitchConfig LIZ() {
                            long j;
                            if (this.LIZIZ == null) {
                                synchronized (this) {
                                    if (this.LIZIZ == null) {
                                        C1GYP c1gyp = C2338111GXm.LIZ;
                                        if (c1gyp != null) {
                                            j = c1gyp.getLong("enable_switch");
                                        } else {
                                            j = 0;
                                        }
                                        SwitchConfig switchConfig = ConvertUtil.toSwitchConfig(j);
                                        Intrinsics.checkNotNullExpressionValue(switchConfig, "toSwitchConfig(config)");
                                        this.LIZIZ = switchConfig;
                                    }
                                }
                            }
                            SwitchConfig switchConfig2 = this.LIZIZ;
                            if (switchConfig2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
                                return null;
                            }
                            return switchConfig2;
                        }

                        @Override // X.InterfaceC2337901GWr
                        public final BidInfo getBidInfo() {
                            if (this.LIZ == null) {
                                synchronized (this) {
                                    if (this.LIZ == null) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        this.LIZ = C2338111GXm.LIZIZ();
                                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                        HashMap map = new HashMap();
                                        BidInfo bidInfo = this.LIZ;
                                        if (bidInfo == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bidInfo");
                                            bidInfo = null;
                                        }
                                        map.put("bid_count", Long.valueOf(bidInfo.bidInfoMap.size()));
                                        BidInfo bidInfo2 = this.LIZ;
                                        if (bidInfo2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bidInfo");
                                            bidInfo2 = null;
                                        }
                                        map.put("regex_count", Long.valueOf(bidInfo2.regexList.size()));
                                        map.put("setting_parse_time", Long.valueOf(jCurrentTimeMillis3));
                                        HashMap map2 = new HashMap();
                                        map2.put("setting_parse_type", "parcel");
                                        InternalWatcher.LIZ(null, "setting_parse_perf", map2, map);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("getBidInfo cost: ");
                                        sb.append(jCurrentTimeMillis3);
                                        MonitorLog.d("CacheHybridSettingDelegator", StringBuilderCache.release(sb));
                                    }
                                }
                            }
                            BidInfo bidInfo3 = this.LIZ;
                            if (bidInfo3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bidInfo");
                                return null;
                            }
                            return bidInfo3;
                        }
                    };
                    MonitorLog.i("HybridSettingRequestServiceV2", "_init from local");
                    long j = 0;
                    if (this.a.LIZIZ.getSettingId() != 0) {
                        C1GYP c1gyp = C2338111GXm.LIZ;
                        if (c1gyp != null) {
                            j = c1gyp.getLong("last_fetch_time");
                        }
                        duration = (int) ((j + this.a.LIZIZ.getDuration()) - (System.currentTimeMillis() / 1000));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("_init local is not null, and durationUntilUpdate is ");
                        sb.append(duration);
                        sb.append(" secs");
                        MonitorLog.i("HybridSettingRequestServiceV2", StringBuilderCache.release(sb));
                        C2337811GWi.LIZ.getClass();
                        C2337801GWh.LIZ();
                        C2337801GWh.LIZIZ();
                    } else {
                        duration = 0;
                    }
                    if (duration <= 0) {
                        MonitorLog.i("HybridSettingRequestServiceV2_init", "monitor setting init right now");
                        this.a.loopUpdate();
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("monitor setting init after ");
                        sb2.append(duration);
                        sb2.append(" secs");
                        MonitorLog.i("HybridSettingRequestServiceV2_init", StringBuilderCache.release(sb2));
                        HashMap map = new HashMap();
                        map.put("setting_id", String.valueOf(this.a.LIZIZ.getSettingId()));
                        InternalWatcher.LIZ(null, "startup_init", map, null);
                        this.a.updateForDuration(duration);
                    }
                    InternalWatcher.LIZ(null, "setting_init_perf", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("setting_init_type", "HybridSettingRequestServiceV2")), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("setting_init_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                    MonitorLog.d("HybridSettingRequestServiceV2", "_init JsonOptConfig.isJsonOptEnable(): " + C1563820qgj.LIZ);
                    MonitorLog.d("HybridSettingRequestServiceV2", "_init cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb12", "in", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }
}
