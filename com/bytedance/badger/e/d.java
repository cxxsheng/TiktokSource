package com.bytedance.badger.e;

import X.C01IP;
import X.C034N;
import X.C0IIP;
import X.C0UR2;
import X.C0VTD;
import X.C20305014Qj;
import X.C20305114Qk;
import X.C2353401Gxb;
import X.C2353411Gxc;
import X.C403920Flr;
import X.C465230I6c;
import X.C465240I6d;
import X.InterfaceC2353421Gxd;
import X.InterfaceC465250I6e;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.badger.Badger;
import com.bytedance.badger.BadgerCore;
import com.bytedance.badger.monitor.CollectStage;
import com.bytedance.badger.monitor.TriggerStage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class d implements InterfaceC2353421Gxd {
    public static volatile long a;
    public static volatile SharedPreferences b;
    public static final d c = new d();

    @Override // X.InterfaceC2353421Gxd
    public final boolean invalidateRecord() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        C2353411Gxc.LJIIL.getClass();
        if (!C2353411Gxc.LIZ() || !Badger.INSTANCE.isInitialized()) {
            return false;
        }
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ == null || (editorEdit = sharedPreferencesLIZ.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return true;
        }
        editorClear.apply();
        return true;
    }

    @Override // X.InterfaceC2353421Gxd
    public final void sendFollowUpRequest(C20305114Qk c20305114Qk, long j) {
        LIZIZ(j, TriggerStage.manual, c20305114Qk);
    }

    public static SharedPreferences LIZ() {
        if (b != null) {
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                Intrinsics.throwNpe();
            }
            return sharedPreferences;
        }
        SharedPreferences sp = KevaSpAopHook.getSharedPreferences(Badger.INSTANCE.getContext().getApplicationContext(), "bd_badger", 0);
        b = sp;
        Intrinsics.checkExpressionValueIsNotNull(sp, "sp");
        return sp;
    }

    @Override // X.InterfaceC2353421Gxd
    public final boolean checkUnfinishedTasks() {
        int iHashCode;
        C2353411Gxc.LJIIL.getClass();
        if (!C2353411Gxc.LIZ()) {
            return false;
        }
        if (!Badger.INSTANCE.isInitialized()) {
            C465240I6d.LIZ("BadgerNetworkHandler", "Badger not initialized");
            return false;
        }
        SharedPreferences sharedPreferencesLIZ = LIZ();
        String string = sharedPreferencesLIZ.getString("badger_status", null);
        if (string != null && ((iHashCode = string.hashCode()) == -995409728 ? string.equals("partly") : !(iHashCode != -682587753 || !string.equals("pending")))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Need badger but not done <");
            sb.append(string);
            sb.append(">, start follow-up request");
            C465240I6d.LIZIZ("BadgerNetworkHandler", StringBuilderCache.release(sb));
            try {
                C20305114Qk c20305114QkLIZ = C20305014Qj.LIZ(sharedPreferencesLIZ.getString("pending_badger_request", null));
                if (c20305114QkLIZ == null) {
                    C465240I6d.LIZ("BadgerNetworkHandler", "Failed to parse pending request: loadedRequest is null");
                    return false;
                }
                if (StringsKt__StringsKt.isBlank(c20305114QkLIZ.LIZ)) {
                    C465240I6d.LIZ("BadgerNetworkHandler", "Failed to parse pending request: challengeKey is empty");
                    return false;
                }
                C0IIP c0iip = C2353411Gxc.LJI;
                KProperty[] kPropertyArr = C2353411Gxc.LIZ;
                long jLongValue = ((Number) c0iip.LIZ()).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = c20305114QkLIZ.LIZLLL + (1000 * jLongValue);
                if (jLongValue >= 0 && jCurrentTimeMillis <= j) {
                    LIZIZ(((Number) C2353411Gxc.LJFF.LIZ()).longValue(), TriggerStage.recollect, c20305114QkLIZ);
                    return true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Pending request expired, curTime: ");
                sb2.append(jCurrentTimeMillis);
                sb2.append(", expireTime: ");
                sb2.append(j);
                C465240I6d.LIZJ("BadgerNetworkHandler", StringBuilderCache.release(sb2));
                C465240I6d.LIZ("BadgerNetworkHandler", "Failed to parse pending request: expired");
                return false;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.badger.e.d", "checkUnfinishedTasks", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Failed to parse pending request: ");
                sb3.append(e.getMessage());
                C465240I6d.LIZ("BadgerNetworkHandler", StringBuilderCache.release(sb3));
            }
        }
        return false;
    }

    public static void LIZIZ(long j, TriggerStage triggerStage, C20305114Qk c20305114Qk) {
        C2353411Gxc.LJIIL.getClass();
        if (C2353411Gxc.LIZ() && Badger.INSTANCE.isInitialized()) {
            if (triggerStage != TriggerStage.manual) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - a;
                C0IIP c0iip = C2353411Gxc.LJII;
                KProperty[] kPropertyArr = C2353411Gxc.LIZ;
                if (jElapsedRealtime < ((Number) c0iip.LIZ()).longValue() * 1000) {
                    C465240I6d.LIZJ("BadgerNetworkHandler", "sendFollowUpRequest - report interval not satisfied, return");
                    return;
                }
            }
            a = SystemClock.elapsedRealtime();
            ThreadMethodProxy.start(new TransmitThread(new a(new b(j, triggerStage, c20305114Qk), new c(triggerStage, c20305114Qk))));
            return;
        }
        C465240I6d.LIZJ("BadgerNetworkHandler", "sendFollowUpRequest - Badger not initialized or not enabled");
    }

    public static final void LIZJ(C20305114Qk c20305114Qk, int i, TriggerStage triggerStage) {
        int i2;
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        CollectStage collectStage = CollectStage.collect_pre;
        C2353401Gxb.LIZIZ(triggerStage, collectStage, c20305114Qk, null, i, 0L, 96);
        BadgerCore.Companion.getClass();
        if (C465230I6c.LIZ().initCore()) {
            if (!StringsKt__StringsKt.isBlank(c20305114Qk.LIZJ)) {
                C0UR2 badgerReport = C465230I6c.LIZ().getBadgerReport(c20305114Qk, i);
                if (badgerReport != null && badgerReport.LIZIZ == 0) {
                    C2353401Gxb.LIZIZ(triggerStage, CollectStage.collect_finished, c20305114Qk, badgerReport, i, SystemClock.elapsedRealtime() - jElapsedRealtime, 64);
                    C465240I6d.LIZIZ("BadgerNetworkHandler", "sendFollowUpRequest doRequest start");
                    C0VTD netRequestInterface = C465230I6c.LIZ().getNetRequestInterface();
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    Pair[] pairArr = new Pair[2];
                    String str2 = badgerReport.LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    pairArr[0] = TuplesKt.to("badger_payload_data", str2);
                    pairArr[1] = TuplesKt.to("badger_signal", String.valueOf(c20305114Qk.LIZLLL));
                    try {
                        C034N c034nLIZ = netRequestInterface.LIZ(new C403920Flr(listEmptyList, MapsKt__MapsKt.mapOf(pairArr)));
                        if (c034nLIZ.LIZ && c034nLIZ.LIZIZ == 200) {
                            SharedPreferences.Editor editorEdit = LIZ().edit();
                            if (editorEdit != null) {
                                if (badgerReport.LIZJ) {
                                    str = "done";
                                } else {
                                    str = "partly";
                                }
                                SharedPreferences.Editor editorPutString = editorEdit.putString("badger_status", str);
                                if (editorPutString != null) {
                                    editorPutString.apply();
                                }
                            }
                            String strLIZ = C01IP.LIZ("x-tt-logid", c034nLIZ.LIZJ, false);
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            C2353401Gxb.LIZJ(triggerStage, CollectStage.report_finished, c20305114Qk, badgerReport, i, SystemClock.elapsedRealtime() - jElapsedRealtime, strLIZ);
                            C465240I6d.LIZIZ("BadgerNetworkHandler", "sendFollowUpRequest end");
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doPostRequest failed, status: ");
                        sb.append(c034nLIZ.LIZIZ);
                        throw new com.bytedance.badger.g.a(StringBuilderCache.release(sb), -1201, CollectStage.report_finished);
                    } catch (Throwable th) {
                        InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
                        if (interfaceC465250I6e != null) {
                            interfaceC465250I6e.e("BadgerNetworkHandler", "sendFollowUpRequest - doPostRequest failed", th);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doPostRequest failed with exception: ");
                        sb2.append(th.getClass().getName());
                        sb2.append(": ");
                        sb2.append(th.getMessage());
                        throw new com.bytedance.badger.g.a(StringBuilderCache.release(sb2), -1201, CollectStage.report_finished);
                    }
                }
                if (badgerReport != null) {
                    i2 = badgerReport.LIZIZ;
                } else {
                    i2 = -1;
                }
                throw new com.bytedance.badger.g.a("getBadgerReport failed", i2, CollectStage.collect_finished);
            }
            throw new com.bytedance.badger.g.a("deviceId is blank", -1101, collectStage);
        }
        C465240I6d.LIZ("BadgerNetworkHandler", "sendFollowUpRequest - BadgerCore init failed");
        throw new com.bytedance.badger.g.a("BadgerCore init failed", -1001, collectStage);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    @Override // X.InterfaceC2353421Gxd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResponse(java.lang.String r27, java.util.List r28, java.util.List r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.badger.e.d.handleResponse(java.lang.String, java.util.List, java.util.List):void");
    }
}
