package com.bytedance.android.shopping.store.tabkit.monitor;

import X.C604510Ngc;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitAppMonitor {
    public static final Observable<Boolean> LIZ;
    public static final ConcurrentHashMap<String, C604510Ngc> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AppState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AppState[] $VALUES;
        public static final AppState BACKGROUND;
        public static final AppState FOREGROUND;
        public static final AppState UNKNOWN;

        public static EnumEntries<AppState> getEntries() {
            return $ENTRIES;
        }

        public static AppState[] values() {
            return (AppState[]) $VALUES.clone();
        }

        static {
            AppState appState = new AppState("UNKNOWN", 0);
            UNKNOWN = appState;
            AppState appState2 = new AppState("FOREGROUND", 1);
            FOREGROUND = appState2;
            AppState appState3 = new AppState("BACKGROUND", 2);
            BACKGROUND = appState3;
            AppState[] appStateArr = {appState, appState2, appState3};
            $VALUES = appStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(appStateArr);
        }

        public static AppState valueOf(String str) {
            return (AppState) Enum.valueOf(AppState.class, str);
        }

        public AppState(String str, int i) {
        }
    }

    static {
        Observable<Boolean> appBackgroundStateObservable;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            appBackgroundStateObservable = iHybridHostServiceObtainECHostService.getAppBackgroundStateObservable();
        } else {
            appBackgroundStateObservable = null;
        }
        LIZ = appBackgroundStateObservable;
        if (appBackgroundStateObservable != null) {
            appBackgroundStateObservable.subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(181), 79));
        }
        LIZIZ = new ConcurrentHashMap<>();
    }

    public static void LIZJ(Integer num, Long l) {
        String strLIZ;
        if (LIZ != null && (strLIZ = LIZ(num, l)) != null) {
            LIZIZ.putIfAbsent(strLIZ, new C604510Ngc());
        }
    }

    public static String LIZ(Integer num, Long l) {
        int iIntValue;
        if (l != null) {
            l.longValue();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -101;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(l);
            sb.append('_');
            sb.append(iIntValue);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static Boolean LIZIZ(Integer num, Integer num2, Long l) {
        String strLIZ;
        C604510Ngc c604510Ngc;
        if (l == null) {
            return null;
        }
        l.longValue();
        if (num == null) {
            return null;
        }
        num.intValue();
        if (num2 != null && Intrinsics.areEqual(num, num2)) {
            strLIZ = LIZ(null, l);
        } else {
            strLIZ = LIZ(num, l);
        }
        if (strLIZ == null || (c604510Ngc = LIZIZ.get(strLIZ)) == null) {
            return null;
        }
        return Boolean.valueOf(c604510Ngc.LIZ);
    }
}
