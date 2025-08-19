package com.ss.android.ugc.aweme.feed.autoenter;

import X.C169800eD;
import X.C170000eF;
import X.C170100eG;
import X.C206700kA;
import X.C234600of;
import X.C919260Zv7;
import X.C919270Zv8;
import X.C919280Zv9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.LimitedSizeHashMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AutoEnterFrequencyControlManager {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
    public static final LimitedSizeHashMap<String, Object> LIZIZ = new LimitedSizeHashMap<>(20);
    public static final ArrayList<Long> LIZJ = new ArrayList<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(765));

    public static Keva LIZLLL() {
        return (Keva) LIZLLL.getValue();
    }

    public static void LJI(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALog.i("AutoEnterLive", info);
    }

    public static boolean LIZIZ(C919260Zv7 autoEnterLiveParams) {
        Intrinsics.checkNotNullParameter(autoEnterLiveParams, "autoEnterLiveParams");
        long j = autoEnterLiveParams.LIZ;
        boolean zContainsKey = LIZIZ.containsKey(String.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current room has triggered auto enter: ");
        sb.append(zContainsKey);
        LJI(StringBuilderCache.release(sb));
        boolean z = !zContainsKey;
        if (LIZJ.contains(Long.valueOf(j))) {
            return false;
        }
        return z;
    }

    public static void LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear bad feedback count due to ");
        sb.append(reason);
        LJI(StringBuilderCache.release(sb));
        LIZLLL().storeInt("auto_enter_live_bad_feedback_count", 0);
    }

    public static boolean LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (((!C170100eG.LIZ && !C169800eD.LIZ) || (!LIZ.contains(enterFrom) && !C919270Zv8.LIZ(enterFrom))) && !LJ(enterFrom)) {
            return false;
        }
        return true;
    }

    public static void LJII(C919260Zv7 autoEnterLiveParams) {
        Intrinsics.checkNotNullParameter(autoEnterLiveParams, "autoEnterLiveParams");
        long j = autoEnterLiveParams.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger auto enter live guide, room id: ");
        sb.append(j);
        LJI(StringBuilderCache.release(sb));
        LimitedSizeHashMap<String, Object> limitedSizeHashMap = LIZIZ;
        limitedSizeHashMap.put(String.valueOf(j), null);
        LIZLLL().storeStringSet("auto_enter_live_record_room_ids", limitedSizeHashMap.keySet());
    }

    public static boolean LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!C170000eF.LIZ) {
            return false;
        }
        List<Integer> list = C206700kA.LIZIZ;
        if (list != null && list.size() >= 2) {
            Calendar calendar = Calendar.getInstance();
            int i = (calendar.get(11) * 60) + calendar.get(12);
            if (i >= list.get(0).intValue() && i <= list.get(1).intValue()) {
                return false;
            }
        }
        List<String> list2 = C234600of.LIZIZ;
        if (list2 == null || !(!list2.isEmpty()) || !list2.contains(enterFrom)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(C919260Zv7 autoEnterLiveParams) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(autoEnterLiveParams, "autoEnterLiveParams");
        long j = autoEnterLiveParams.LIZ;
        String enterFrom = autoEnterLiveParams.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check room can auto enter live, room id: ");
        sb.append(j);
        sb.append(", enter from: ");
        sb.append(enterFrom);
        LJI(StringBuilderCache.release(sb));
        boolean z3 = true;
        if (C919270Zv8.LIZ(enterFrom) && C169800eD.LIZ) {
            return true;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!C170100eG.LIZ && !C169800eD.LIZ && !C170000eF.LIZ) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("total enable: ");
        sb2.append(z);
        LJI(StringBuilderCache.release(sb2));
        if (z) {
            if (!LIZ.contains(enterFrom) && !C919270Zv8.LIZ(enterFrom)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("current tab enterFrom: ");
                sb3.append(enterFrom);
                sb3.append(", not support");
                LJI(StringBuilderCache.release(sb3));
            } else {
                C919280Zv9 c919280Zv9 = (C919280Zv9) AutoEnterConfigSetting.LIZIZ.getValue();
                if (c919280Zv9 != null) {
                    long j2 = LIZLLL().getLong("auto_enter_live_trigger_weak_frequency_time", 0L);
                    int iLIZIZ = c919280Zv9.LIZIZ();
                    if (System.currentTimeMillis() <= (iLIZIZ * 60 * 60 * 1000) + j2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("previous trigger weak frequency control time is ");
                    sb4.append(j2);
                    sb4.append(", disable hours is ");
                    sb4.append(iLIZIZ);
                    sb4.append(", current is in frequency control time: ");
                    sb4.append(z2);
                    LJI(StringBuilderCache.release(sb4));
                    if (!z2) {
                        LJI("can auto enter");
                        if (!LIZIZ(autoEnterLiveParams)) {
                        }
                    }
                }
            }
            z3 = false;
        } else {
            z3 = false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("this room can auto enter: ");
        sb5.append(z3);
        LJI(StringBuilderCache.release(sb5));
        return z3;
    }

    public static void LJIIIIZZ(C919260Zv7 autoEnterLiveParams) {
        Intrinsics.checkNotNullParameter(autoEnterLiveParams, "autoEnterLiveParams");
        int i = LIZLLL().getInt("auto_enter_live_bad_feedback_count", 0) + 1;
        LIZLLL().storeInt("auto_enter_live_bad_feedback_count", i);
        C919280Zv9 c919280Zv9 = (C919280Zv9) AutoEnterConfigSetting.LIZIZ.getValue();
        if (c919280Zv9 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger bad feedback ");
        sb.append(i);
        sb.append(" times, bad feedback threshold count is ");
        sb.append(c919280Zv9.LIZ());
        LJI(StringBuilderCache.release(sb));
        String enterFrom = autoEnterLiveParams.LIZIZ;
        String anchorId = autoEnterLiveParams.LIZ("anchor_id");
        String roomId = autoEnterLiveParams.LIZ("room_id");
        String triggerType = autoEnterLiveParams.LIZ("trigger_type");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("anchor_id", anchorId);
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        eventMapBuilderNewBuilder.appendParam("trigger_type", triggerType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_negative_trigger", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.AutoEnterLiveAppLogger", "com.ss.android.ugc.aweme.feed.AutoEnterLiveAppLogger", "sendLiveNegativeTriggerEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        if (i >= c919280Zv9.LIZ()) {
            LIZJ("trigger weak frequency");
            int i2 = LIZLLL().getInt("auto_enter_live_weak_frequency_count", 0) + 1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZLLL().storeInt("auto_enter_live_weak_frequency_count", i2);
            LIZLLL().storeLong("auto_enter_live_trigger_weak_frequency_time", jCurrentTimeMillis);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trigger weak frequency control ");
            sb2.append(i2);
            sb2.append(" times, current time is ");
            sb2.append(jCurrentTimeMillis);
            LJI(StringBuilderCache.release(sb2));
            TrackerAttributionWrapper.LIZLLL("livesdk_control_trigger", "com.ss.android.ugc.aweme.feed.AutoEnterLiveAppLogger", "com.ss.android.ugc.aweme.feed.AutoEnterLiveAppLogger", "sendLiveControlTriggerEvent", "()V", ProfileManager.VERSION);
        }
    }
}
