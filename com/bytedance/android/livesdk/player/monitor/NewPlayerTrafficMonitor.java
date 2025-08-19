package com.bytedance.android.livesdk.player.monitor;

import X.C905720ZYh;
import X.C905790ZYo;
import X.C906780Zaz;
import X.C906860Zb7;
import X.C906870Zb8;
import X.C906880Zb9;
import X.C906890ZbA;
import X.InterfaceC907220Zbh;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.monitor.NewPlayerTrafficMonitor;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class NewPlayerTrafficMonitor implements InterfaceC907220Zbh {
    public final AObjectS160S0100000_22 A;
    public final AObjectS160S0100000_22 B;
    public final AObjectS160S0100000_22 C;
    public final C906860Zb7 D;
    public final C906870Zb8 E;
    public final WeakReference<LivePlayerClient> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public String h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6899m;
    public String n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f6900t;
    public long u;
    public long v;
    public long w;
    public final Calendar x;
    public final Lazy y;
    public final AObjectS160S0100000_22 z;

    public final C906890ZbA LJ() {
        return (C906890ZbA) this.y.getValue();
    }

    public final C906880Zb9 LJI() {
        return (C906880Zb9) this.e.getValue();
    }

    public final void LJIIIIZZ() {
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.isLocalTest();
        }
    }

    public final String LIZJ() {
        String strLIZIZ;
        Context context;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService == null || (context = iLivePlayerHostServiceHostService.context()) == null) {
            strLIZIZ = "error_application";
        } else {
            strLIZIZ = PlayerNetworkUtils.LIZIZ(context);
            if (!(!Intrinsics.areEqual(strLIZIZ, "")) || strLIZIZ == null) {
                strLIZIZ = "unknown";
            }
        }
        if (!Intrinsics.areEqual(strLIZIZ, "wifi") && !Intrinsics.areEqual(strLIZIZ, "error_application")) {
            return "mobile";
        }
        return strLIZIZ;
    }

    public final void LJII() {
        IRoomEventHub eventHub;
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null) {
            eventHub.getStartPullStream().observeForever(this.z);
            eventHub.getPlaying().observeForever(this.A);
            eventHub.getStopped().observeForever(this.B);
            eventHub.getReleased().observeForever(this.C);
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.E);
        if (!this.o) {
            ((CopyOnWriteArraySet) PlayerNetworkUtils.LIZJ).add(this.D);
            this.o = true;
        }
        this.b = false;
        this.l = false;
        this.f6899m = false;
    }

    public final Pair<Long, String> LIZ() throws NumberFormatException {
        long j;
        String str;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> clientMobileTrafficUsedExceed;
        Boolean boolValueOf;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> clientMobileTrafficUsedExceed2;
        Boolean boolValueOf2;
        String sharedPreferences;
        List listSplit$default;
        Map<String, String> liveStreamBaseInfo;
        String str2;
        LivePlayerClient livePlayerClient = this.a.get();
        long j2 = 0;
        if (livePlayerClient != null && (liveStreamBaseInfo = livePlayerClient.getLiveStreamBaseInfo()) != null && (str2 = liveStreamBaseInfo.get("download_size")) != null) {
            j = Long.parseLong(str2);
        } else {
            j = 0;
        }
        this.f6900t = j;
        long j3 = j - LJ().LIZLLL;
        if (j3 == 0) {
            return new Pair<>(0L, "");
        }
        String strValueOf = String.valueOf(this.x.get(5));
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null && (sharedPreferences = iLivePlayerHostServiceHostService.readSharedPreferences("live_day_mobile_traffic", "")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) sharedPreferences, new String[]{"|"}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && Intrinsics.areEqual(listSplit$default.get(0), strValueOf)) {
            j2 = Long.parseLong((String) listSplit$default.get(1));
        }
        this.v += j3;
        if (LJ().LIZIZ) {
            if (Intrinsics.areEqual(LJ().LIZ, "wifi")) {
                this.r += j3;
                str = "app_bg_wifi";
            } else {
                this.p += j3;
                this.u += j3;
                long j4 = 1024;
                j2 += (j3 / j4) / j4;
                str = "app_bg_mobile";
            }
        } else if (Intrinsics.areEqual(LJ().LIZ, "wifi")) {
            this.s += j3;
            str = "fg_wifi";
        } else {
            this.q += j3;
            this.u += j3;
            long j5 = 1024;
            j2 += (j3 / j5) / j5;
            str = "fg_mobile";
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append('|');
            sb.append(j2);
            iLivePlayerHostServiceHostService2.writeSharedPreferences("live_day_mobile_traffic", StringBuilderCache.release(sb));
        }
        long j6 = 1024;
        long j7 = (this.u / j6) / j6;
        if (j2 >= LJI().LIZJ() && LJI().LIZLLL() && !this.l) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("foreground_mobile_traffic", String.valueOf((this.q / j6) / j6));
            linkedHashMap.put("background_mobile_traffic", String.valueOf((this.p / j6) / j6));
            linkedHashMap.put("mobile_traffic_used", String.valueOf(j7));
            linkedHashMap.put("day_traffic_used", String.valueOf(j2));
            ILivePlayerHostService iLivePlayerHostServiceHostService3 = livePlayerService.hostService();
            if (iLivePlayerHostServiceHostService3 != null) {
                boolValueOf2 = Boolean.valueOf(iLivePlayerHostServiceHostService3.isFreeFlow());
            } else {
                boolValueOf2 = null;
            }
            linkedHashMap.put("free_flow", String.valueOf(boolValueOf2));
            linkedHashMap.put("alert_scene", "day_alert");
            LJIIJ("ttliveplayer_livesdk_live_traffic_alert_log", linkedHashMap);
            this.l = true;
        }
        if (j7 >= ((Number) this.g.getValue()).longValue() && j7 != this.w) {
            this.w = j7;
            Iterator<ILivePlayerEventObserver> it = livePlayerService.getEventObserver().iterator();
            while (it.hasNext()) {
                it.next().onStreamTrafficOverUsed(this.a.get());
            }
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                LivePlayerClient livePlayerClient2 = this.a.get();
                if (livePlayerClient2 != null && (eventHub2 = livePlayerClient2.getEventHub()) != null && (clientMobileTrafficUsedExceed2 = eventHub2.getClientMobileTrafficUsedExceed()) != null) {
                    clientMobileTrafficUsedExceed2.setValue(Boolean.TRUE);
                }
            } else {
                LivePlayerClient livePlayerClient3 = this.a.get();
                if (livePlayerClient3 != null && (eventHub = livePlayerClient3.getEventHub()) != null && (clientMobileTrafficUsedExceed = eventHub.getClientMobileTrafficUsedExceed()) != null) {
                    clientMobileTrafficUsedExceed.postValue(Boolean.TRUE);
                }
            }
            if (LJI().LIZLLL() && !this.f6899m) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("foreground_mobile_traffic", String.valueOf((this.q / j6) / j6));
                linkedHashMap2.put("background_mobile_traffic", String.valueOf((this.p / j6) / j6));
                linkedHashMap2.put("mobile_traffic_used", String.valueOf(j7));
                linkedHashMap2.put("day_traffic_used", String.valueOf(j2));
                linkedHashMap2.put("client_alert_threshold", String.valueOf(((Number) this.g.getValue()).longValue()));
                ILivePlayerHostService iLivePlayerHostServiceHostService4 = LivePlayerService.INSTANCE.hostService();
                if (iLivePlayerHostServiceHostService4 != null) {
                    boolValueOf = Boolean.valueOf(iLivePlayerHostServiceHostService4.isFreeFlow());
                } else {
                    boolValueOf = null;
                }
                linkedHashMap2.put("free_flow", String.valueOf(boolValueOf));
                linkedHashMap2.put("alert_scene", "stream_alert");
                LJIIJ("ttliveplayer_livesdk_live_traffic_alert_log", linkedHashMap2);
                this.f6899m = true;
            }
        }
        return new Pair<>(Long.valueOf(j3), str);
    }

    @Override // X.InterfaceC907220Zbh
    public final void LIZLLL(long j) {
        if (j % LJI().LIZ() == 0) {
            LIZIZ(this, "play_second");
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Zb7] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0Zb8] */
    public NewPlayerTrafficMonitor(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.b = true;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(553));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(552));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 433));
        this.h = "";
        this.i = -1;
        this.n = "";
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        this.x = calendar;
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(551));
        this.z = new AObjectS160S0100000_22(this, 140);
        this.A = new AObjectS160S0100000_22(this, 138);
        this.B = new AObjectS160S0100000_22(this, 141);
        this.C = new AObjectS160S0100000_22(this, 139);
        this.D = new C906780Zaz() { // from class: X.0Zb7
            @Override // X.InterfaceC906790Zb0
            public final void LIZ(Intent intent) {
                String action;
                LivePlayerClient livePlayerClient;
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                String identifier = null;
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, "android.net.conn.CONNECTIVITY_CHANGE") && (livePlayerClient = this.LIZ.a.get()) != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    NewPlayerTrafficMonitor newPlayerTrafficMonitor = this.LIZ;
                    String strLIZJ = newPlayerTrafficMonitor.LIZJ();
                    if (!Intrinsics.areEqual(strLIZJ, newPlayerTrafficMonitor.LJ().LIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("id:");
                        LivePlayerClient livePlayerClient2 = newPlayerTrafficMonitor.a.get();
                        if (livePlayerClient2 != null) {
                            identifier = livePlayerClient2.getIdentifier();
                        }
                        sb.append(identifier);
                        sb.append(",updateNetworkState,netBefore:");
                        sb.append(newPlayerTrafficMonitor.n);
                        sb.append(",curNet:");
                        sb.append(strLIZJ);
                        sb.append(' ');
                        StringBuilderCache.release(sb);
                        newPlayerTrafficMonitor.LJIIIIZZ();
                        newPlayerTrafficMonitor.n = strLIZJ;
                        NewPlayerTrafficMonitor.LIZIZ(newPlayerTrafficMonitor, "network_change");
                    }
                }
            }
        };
        this.E = new ByteXGenericLifecycleObserver() { // from class: X.0Zb8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onAppForeground();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                IRenderView renderView;
                LivePlayerClient livePlayerClient = this.a.a.get();
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    NewPlayerTrafficMonitor newPlayerTrafficMonitor = this.a;
                    LivePlayerClient livePlayerClient2 = newPlayerTrafficMonitor.a.get();
                    if (livePlayerClient2 != null) {
                        renderView = livePlayerClient2.getRenderView();
                    } else {
                        renderView = null;
                    }
                    newPlayerTrafficMonitor.LJIIJJI("app_background", true, newPlayerTrafficMonitor.LJIIIZ(renderView));
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onAppForeground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                IRenderView renderView;
                LivePlayerClient livePlayerClient = this.a.a.get();
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    NewPlayerTrafficMonitor newPlayerTrafficMonitor = this.a;
                    LivePlayerClient livePlayerClient2 = newPlayerTrafficMonitor.a.get();
                    if (livePlayerClient2 != null) {
                        renderView = livePlayerClient2.getRenderView();
                    } else {
                        renderView = null;
                    }
                    newPlayerTrafficMonitor.LJIIJJI("app_foreground", false, newPlayerTrafficMonitor.LJIIIZ(renderView));
                }
            }
        };
    }

    public final JSONObject LJFF(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        String str;
        Map<String, String> liveStreamBaseInfo;
        String str2;
        Map<String, String> liveStreamBaseInfo2;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null && (jSONObject2 = c905790ZYo.LJIIIIZZ()) != null) {
            jSONObject2.put("traffic_session_id", this.h);
            jSONObject2.put("traffic_state_nt", LJ().LIZ);
            jSONObject2.put("traffic_state_bg", LJ().LIZIZ);
            jSONObject2.put("traffic_state_type", String.valueOf(LJ().LIZJ));
            jSONObject2.put("traffic_state_total_traffic", String.valueOf(this.v));
        } else {
            jSONObject2 = new JSONObject();
        }
        LivePlayerClient livePlayerClient2 = this.a.get();
        String str3 = "";
        if (livePlayerClient2 == null || (liveStreamBaseInfo2 = livePlayerClient2.getLiveStreamBaseInfo()) == null || (str = liveStreamBaseInfo2.get("play_url")) == null) {
            str = "";
        }
        jSONObject2.put("cdn_play_url", str);
        LivePlayerClient livePlayerClient3 = this.a.get();
        if (livePlayerClient3 != null && (liveStreamBaseInfo = livePlayerClient3.getLiveStreamBaseInfo()) != null && (str2 = liveStreamBaseInfo.get("live_vv_session_id")) != null) {
            str3 = str2;
        }
        jSONObject2.put("live_vv_session_id", str3);
        return jSONObject2;
    }

    public final boolean LJIIIZ(IRenderView iRenderView) {
        int i;
        Context context;
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context2;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            return false;
        }
        if (iRenderView == null || iRenderView.getVisibility() != 0) {
            return true;
        }
        int[] iArr = {0, 0};
        try {
            View selfView = iRenderView.getSelfView();
            if (selfView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(selfView, iArr);
            }
            int i2 = iArr[0];
            int i3 = iArr[1];
            int width = iRenderView.getWidth();
            int height = iRenderView.getHeight();
            View selfView2 = iRenderView.getSelfView();
            int i4 = -1;
            if (selfView2 != null && (context2 = selfView2.getContext()) != null && (resources2 = context2.getResources()) != null && (displayMetrics2 = resources2.getDisplayMetrics()) != null) {
                i = displayMetrics2.widthPixels;
            } else {
                i = -1;
            }
            View selfView3 = iRenderView.getSelfView();
            if (selfView3 != null && (context = selfView3.getContext()) != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                i4 = displayMetrics.heightPixels;
            }
            if (width <= 0 || height <= 0 || Math.abs(i2) > i || Math.abs(i3) > i4) {
                return true;
            }
            if (new Rect(0, 0, i, i4).intersect(new Rect(i2, i3, width + i2, height + i3))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.mon.new95", "planot1inscr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJIIJ(String str, Map<String, String> map) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            linkedHashMap.putAll(c905790ZYo.LJII());
            linkedHashMap.putAll(c905790ZYo.LIZ());
        }
        linkedHashMap.putAll(map);
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.teaLog(str, linkedHashMap);
        }
    }

    public static void LIZIZ(NewPlayerTrafficMonitor newPlayerTrafficMonitor, String str) {
        int i;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerVqosLogger livePlayerVqosLogger;
        Pair<Long, String> pairLIZ = newPlayerTrafficMonitor.LIZ();
        long jLongValue = pairLIZ.getFirst().longValue();
        String second = pairLIZ.getSecond();
        IRenderView renderView = null;
        if (jLongValue != 0) {
            if (!newPlayerTrafficMonitor.LJI().LJII() || (newPlayerTrafficMonitor.LJI().LJII() && newPlayerTrafficMonitor.u > 0)) {
                JSONObject jSONObjectLJFF = newPlayerTrafficMonitor.LJFF(null);
                jSONObjectLJFF.put("traffic_from_last", String.valueOf(jLongValue));
                jSONObjectLJFF.put("traffic_cause_from_last", second);
                jSONObjectLJFF.put("event_type", str);
                LivePlayerClient livePlayerClient = newPlayerTrafficMonitor.a.get();
                if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerVqosLogger = livePlayerLogger$live_player_impl_release.LIZIZ) != null) {
                    livePlayerVqosLogger.LIZLLL("live_player_traffic_event", jSONObjectLJFF, null);
                }
                if (newPlayerTrafficMonitor.LJI().LJ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("report_reason", str);
                    linkedHashMap.put("traffic_scene", second);
                    linkedHashMap.put("player_scene", String.valueOf(newPlayerTrafficMonitor.LJ().LIZJ));
                    linkedHashMap.put("bg_wifi", String.valueOf(newPlayerTrafficMonitor.r));
                    linkedHashMap.put("last_traffic", String.valueOf(jLongValue));
                    linkedHashMap.put("fg_wifi", String.valueOf(newPlayerTrafficMonitor.s));
                    linkedHashMap.put("bg_mobile", String.valueOf(newPlayerTrafficMonitor.p));
                    linkedHashMap.put("fg_mobile", String.valueOf(newPlayerTrafficMonitor.q));
                    linkedHashMap.put("mobile_traffic_total", String.valueOf(newPlayerTrafficMonitor.u));
                    linkedHashMap.put("traffic_total", String.valueOf(newPlayerTrafficMonitor.v));
                    newPlayerTrafficMonitor.LJIIJ("ttliveplayer_livesdk_live_traffic_tea_log", linkedHashMap);
                }
            }
            LivePlayerClient livePlayerClient2 = newPlayerTrafficMonitor.a.get();
            if (livePlayerClient2 != null) {
                livePlayerClient2.getIdentifier();
            }
            newPlayerTrafficMonitor.LJIIIIZZ();
        }
        LivePlayerClient livePlayerClient3 = newPlayerTrafficMonitor.a.get();
        if (livePlayerClient3 != null) {
            renderView = livePlayerClient3.getRenderView();
        }
        newPlayerTrafficMonitor.j = newPlayerTrafficMonitor.LJIIIZ(renderView);
        C906890ZbA c906890ZbALJ = newPlayerTrafficMonitor.LJ();
        String str2 = newPlayerTrafficMonitor.n;
        c906890ZbALJ.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c906890ZbALJ.LIZ = str2;
        boolean z = newPlayerTrafficMonitor.k;
        c906890ZbALJ.LIZIZ = z;
        if (z) {
            if (newPlayerTrafficMonitor.j) {
                i = 0;
            } else {
                i = 1;
            }
        } else if (newPlayerTrafficMonitor.j) {
            i = 2;
        } else {
            i = 3;
        }
        c906890ZbALJ.LIZJ = i;
        c906890ZbALJ.LIZLLL = newPlayerTrafficMonitor.f6900t;
    }

    public final void LJIIJJI(String str, boolean z, boolean z2) {
        String identifier;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null) {
            identifier = livePlayerClient.getIdentifier();
        } else {
            identifier = null;
        }
        sb.append(identifier);
        sb.append(",updateBackgroundState,isBackground:");
        sb.append(z);
        sb.append(",playerBg:");
        sb.append(z2);
        sb.append(",reason:");
        sb.append(str);
        StringBuilderCache.release(sb);
        LJIIIIZZ();
        this.k = z;
        this.j = z2;
        LIZIZ(this, str);
    }
}
