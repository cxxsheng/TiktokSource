package com.bytedance.android.monitorV2.listener;

import X.C1GWT;
import X.C1GWX;
import X.C1GWZ;
import X.InterfaceC2322471Foo;
import X.InterfaceC2337751GWc;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.listener.EventWatchTools;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class EventWatchTools implements IHybridEventListener {
    public static boolean LJIIJ;
    public TransmitHandler LIZJ;
    public TransmitHandler LIZLLL;
    public boolean LJFF;
    public final Map<String, Map<String, Long>> LIZ = new ConcurrentHashMap();
    public final long LIZIZ = System.currentTimeMillis();
    public final PthreadHandlerThreadV2 LJ = new PthreadHandlerThreadV2("MonitorEventWatch");
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(54));
    public final Set<String> LJII = new LinkedHashSet();
    public final String LJIIIIZZ = "total";
    public final Map<String, String> LJIIIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("EVENT_CREATE", "total"), TuplesKt.to("EVENT_UPLOAD", "upload"), TuplesKt.to("SAMPLE_THROW", "unsample"), TuplesKt.to("SWITCH_OFF", "switch_off"), TuplesKt.to("PARAM_EXCEPTION", "type_invalid"), TuplesKt.to("CATCH_EXCEPTION", BgAudioManagerClient.API_CALLBACK_EXCEPTION), TuplesKt.to("EVENT_REPEATED", "repeat"), TuplesKt.to("INVALID_CASE", "invalid_case"), TuplesKt.to("BLOCK_LIST", "block_list"));

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventUpdated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final CheckFilter LIZLLL() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-settingsFilter>(...)");
        return (CheckFilter) value;
    }

    public final void LJFF() {
        MonitorLog.d("EventWatchTools", "realFlush");
        Map<String, Map<String, Long>> map = this.LIZ;
        if ((map instanceof Map) && map != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(it).toString()");
            MonitorGlobalSp.LJFF("monitor_event_details", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        MonitorGlobalSp.LJ("monitor_event_flush_time", System.currentTimeMillis());
        MonitorGlobalSp.LJFF("monitor_event_filter_id", LIZLLL().c);
    }

    public EventWatchTools() {
        C1GWX c1gwx = C1GWZ.b;
        InterfaceC2337751GWc interfaceC2337751GWc = new InterfaceC2337751GWc() { // from class: X.1GWU
            @Override // X.InterfaceC2337751GWc
            public final void LIZ() {
                final EventWatchTools eventWatchTools = this.LIZ;
                TransmitHandler transmitHandler = eventWatchTools.LIZJ;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.1GWW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            eventWatchTools.LJFF();
                        }
                    });
                }
            }
        };
        c1gwx.getClass();
        ((ArrayList) c1gwx.LIZIZ).add(interfaceC2337751GWc);
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventCreated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Set<String> set = this.LJII;
        String string = event.getEventId().toString();
        Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
        set.add(string);
    }

    public final Map<String, Long> LIZ(String str) {
        if (((ConcurrentHashMap) this.LIZ).get(str) == null) {
            ((ConcurrentHashMap) this.LIZ).put(str, new ConcurrentHashMap());
        }
        Object obj = ((ConcurrentHashMap) this.LIZ).get(str);
        Intrinsics.checkNotNull(obj);
        return (Map) obj;
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventSampled(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZJ = LIZJ(event);
        String str = this.LJIIIZ.get(String.valueOf(event.getState().getEventPhase()));
        if (str == null) {
            str = "unknown_phase";
        }
        LJI(event, strLIZJ, str);
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventTerminated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZJ = LIZJ(event);
        String str = this.LJIIIZ.get(String.valueOf(event.getState().getTerminateType()));
        if (str == null) {
            str = "unknown_phase";
        }
        LJI(event, strLIZJ, str);
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventUploaded(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZJ = LIZJ(event);
        String str = this.LJIIIZ.get(String.valueOf(event.getState().getEventPhase()));
        if (str == null) {
            str = "unknown_phase";
        }
        LJI(event, strLIZJ, str);
    }

    public final Map<String, String> LIZIZ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"@@"}, false, 0, 6, (Object) null);
        List<String> list = LIZLLL().b;
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(listSplit$default.get(i), "==")) {
                List<String> list2 = InterfaceC2322471Foo.LIZ;
                if (list.contains(list2.get(i))) {
                    String str2 = list2.get(i);
                    Intrinsics.checkNotNullExpressionValue(str2, "ReportCheck.FILTER_LIST[i]");
                    linkedHashMap.put(str2, listSplit$default.get(i));
                }
            }
        }
        linkedHashMap.put("id", MonitorGlobalSp.LIZLLL("monitor_event_filter_id", ""));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(com.bytedance.android.monitorV2.event.HybridEvent r16) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.listener.EventWatchTools.LIZJ(com.bytedance.android.monitorV2.event.HybridEvent):java.lang.String");
    }

    public final void LJ(String str, String str2) {
        if (LIZ(str).containsKey(str2)) {
            Map<String, Long> mapLIZ = LIZ(str);
            Long l = LIZ(str).get(str2);
            Intrinsics.checkNotNull(l);
            mapLIZ.put(str2, Long.valueOf(l.longValue() + 1));
        } else {
            LIZ(str).put(str2, 1L);
        }
        if (this.LIZJ == null) {
            ThreadMethodProxy.start(this.LJ);
            TransmitHandler transmitHandler = new TransmitHandler(this.LJ.getLooper());
            QmiHandler.setName2(transmitHandler, "EventWatchTools_flushToLocal_foregroundHandler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.LIZJ = transmitHandler2;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(new C1GWT(this), 600000L);
            }
        }
        if (C1GWZ.b.LIZJ) {
            if (this.LIZLLL == null) {
                TransmitHandler transmitHandler3 = new TransmitHandler(this.LJ.getLooper());
                QmiHandler.setName2(transmitHandler3, "EventWatchTools_backgroundFlushTask_backgroundHandler");
                this.LIZLLL = transmitHandler3;
            }
            TransmitHandler transmitHandler4 = this.LIZLLL;
            if (transmitHandler4 != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler4, null);
            }
            TransmitHandler transmitHandler5 = this.LIZLLL;
            if (transmitHandler5 != null) {
                transmitHandler5.postDelayed(new Runnable() { // from class: X.1GWV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJFF();
                    }
                }, 2000L);
            }
        }
    }

    public final void LJI(HybridEvent hybridEvent, String str, String str2) {
        try {
            String string = hybridEvent.getEventId().toString();
            Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
            if (str.length() == 0) {
                this.LJII.remove(string);
                return;
            }
            LJ(str, str2);
            if (this.LJII.contains(string)) {
                LJ(str, this.LJIIIIZZ);
                this.LJII.remove(string);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.lis2.eve11", "uecou", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }
}
