package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import X.C1275550jBm;
import X.C855930XbA;
import X.InterfaceC856280Xbj;
import Y.ACallableS23S1200000_20;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class SystemDialogMobHelper implements InterfaceC856280Xbj {
    public boolean LIZ = ABManager.getInstance().getBooleanValue(true, "system_authority_track_enable", 31744, false);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(429));

    public SystemDialogMobHelper() {
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onABRequestReturnEvent(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = ABManager.getInstance().getBooleanValue(true, "system_authority_track_enable", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onABRequestReturnEvent: enableMob ");
        sb.append(this.LIZ);
        ALog.d("SystemDialogMobHelper", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC856280Xbj
    public final void LIZIZ(int i, String eventId, Map<String, Integer> permissionResult) {
        C855930XbA c855930XbA;
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismiss: requestCode ");
        sb.append(i);
        sb.append("; eventId ");
        sb.append(eventId);
        sb.append("; permissionResult ");
        sb.append(permissionResult);
        ALog.d("SystemDialogMobHelper", StringBuilderCache.release(sb));
        if (!this.LIZ || (c855930XbA = (C855930XbA) ((ConcurrentHashMap) this.LIZIZ.getValue()).remove(eventId)) == null) {
            return;
        }
        String str = c855930XbA.LIZIZ;
        if (str == null) {
            str = "";
        }
        C855930XbA c855930XbALIZJ = LIZJ(str, c855930XbA.LJII, c855930XbA.LJIIJJI, c855930XbA.LJIIIZ, c855930XbA.LJFF, c855930XbA.LJIILLIIL);
        c855930XbALIZJ.LJIIJ = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(permissionResult);
        Task.callInBackground(new ACallableS23S1200000_20(linkedHashMap, c855930XbALIZJ, eventId, 0));
    }

    @Override // X.InterfaceC856280Xbj
    public final void LIZ(int i, String eventId, Map<String, Integer> permissionStatus) {
        long j;
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(permissionStatus, "permissionStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow: requestCode ");
        sb.append(i);
        sb.append("; eventId ");
        sb.append(eventId);
        sb.append("; permissionStatus ");
        sb.append(permissionStatus);
        sb.append(' ');
        sb.append(this.LIZ);
        ALog.d("SystemDialogMobHelper", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            return;
        }
        Set setKeySet = ((LinkedHashMap) permissionStatus).keySet();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DialogMonitorOccasionManager.LIZ.getClass();
        DialogMonitorOccasionManager.DialogMonitorOccasion dialogMonitorOccasionLIZ = DialogMonitorOccasionManager.LIZ();
        DialogMonitorOccasionManager.DialogMonitorOccasion.Type type = dialogMonitorOccasionLIZ.LIZ;
        if (type == DialogMonitorOccasionManager.DialogMonitorOccasion.Type.OTHER) {
            j = -1;
        } else {
            j = jElapsedRealtime - dialogMonitorOccasionLIZ.LIZIZ;
        }
        String value = type.getValue();
        Long lValueOf = Long.valueOf(j);
        DialogMonitorSDK.INSTANCE.getClass();
        C855930XbA c855930XbALIZJ = LIZJ("system_authority", jElapsedRealtime, value, lValueOf, DialogMonitorSDK.LIZLLL(), DialogMonitorDataManager.LJFF("-10086"));
        ((ConcurrentHashMap) this.LIZIZ.getValue()).put(eventId, c855930XbALIZJ);
        Task.callInBackground(new ACallableS23S1200000_20(setKeySet, c855930XbALIZJ, eventId, 1));
    }

    public static C855930XbA LIZJ(String str, long j, String str2, Long l, String str3, List list) {
        C855930XbA c855930XbA = new C855930XbA(0);
        c855930XbA.LIZIZ = str;
        c855930XbA.LJII = j;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c855930XbA.LJIIJJI = str2;
        c855930XbA.LJIIIZ = l;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c855930XbA.LJFF = str3;
        ((ArrayList) c855930XbA.LJIILLIIL).addAll(list);
        return c855930XbA;
    }
}
