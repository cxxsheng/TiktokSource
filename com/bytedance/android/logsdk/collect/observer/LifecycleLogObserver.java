package com.bytedance.android.logsdk.collect.observer;

import X.C1614140rzt;
import X.C928320a9j;
import com.bytedance.android.logsdk.collect.data.IEnvData;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LifecycleLogObserver {
    public static final WeakHashMap<ITrackData, Byte> LIZ = new WeakHashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LIFECYCLESTATE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LIFECYCLESTATE[] $VALUES;
        public static final LIFECYCLESTATE APPEAR;
        public static final LIFECYCLESTATE CREATE;
        public static final LIFECYCLESTATE DESTROY;
        public static final LIFECYCLESTATE DISAPPEAR;
        public final int value;

        public static EnumEntries<LIFECYCLESTATE> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LIFECYCLESTATE[] values() {
            return (LIFECYCLESTATE[]) $VALUES.clone();
        }

        static {
            LIFECYCLESTATE lifecyclestate = new LIFECYCLESTATE("CREATE", 0, 1);
            CREATE = lifecyclestate;
            LIFECYCLESTATE lifecyclestate2 = new LIFECYCLESTATE("APPEAR", 1, 10);
            APPEAR = lifecyclestate2;
            LIFECYCLESTATE lifecyclestate3 = new LIFECYCLESTATE("DISAPPEAR", 2, 20);
            DISAPPEAR = lifecyclestate3;
            LIFECYCLESTATE lifecyclestate4 = new LIFECYCLESTATE("DESTROY", 3, 30);
            DESTROY = lifecyclestate4;
            LIFECYCLESTATE[] lifecyclestateArr = {lifecyclestate, lifecyclestate2, lifecyclestate3, lifecyclestate4};
            $VALUES = lifecyclestateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lifecyclestateArr);
        }

        public static LIFECYCLESTATE valueOf(String str) {
            return (LIFECYCLESTATE) Enum.valueOf(LIFECYCLESTATE.class, str);
        }

        public LIFECYCLESTATE(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZ(Object obj) {
        if (obj instanceof IEnvData) {
            LIZ.put(obj, (byte) 1);
        }
        if (obj instanceof ITrackData) {
            LIZJ((ITrackData) obj, LIFECYCLESTATE.CREATE);
        }
    }

    public static void LIZIZ(Object obj) {
        try {
            if (obj instanceof ITrackData) {
                LIZ.remove(obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.log5.col.ob.lif58", "remenvd", "java/lang/Exception", ProfileManager.VERSION);
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.b1000");
            spmLIZ.result(101);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            spmLIZ.reason(message);
            spmLIZ.addArg("tag", "LifecycleLogObserver_removeEnvData");
            C928320a9j.LIZ(spmLIZ, "crash");
        }
        if (obj instanceof ITrackData) {
            LIZJ((ITrackData) obj, LIFECYCLESTATE.DESTROY);
        }
    }

    public static void LIZJ(ITrackData iTrackData, LIFECYCLESTATE lifecyclestate) {
        String spm;
        if (iTrackData == null || iTrackData.isIgnored() || (spm = iTrackData.getSpm()) == null || Intrinsics.areEqual(spm, "")) {
            return;
        }
        HashMap map = new HashMap();
        Map<String, Object> propertyParams = iTrackData.getPropertyParams();
        if (propertyParams != null) {
            map.putAll(propertyParams);
        }
        map.put("lifecycle", Integer.valueOf(lifecyclestate.getValue()));
        Spm.Companion.getClass();
        Spm spmLIZIZ = C1614140rzt.LIZIZ(spm, 1000);
        spmLIZIZ.args(map);
        C928320a9j.LIZ(spmLIZIZ, "lifecycle");
    }
}
