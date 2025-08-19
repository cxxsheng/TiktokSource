package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import O.O;
import X.AnonymousClass0701;
import X.C02OF;
import X.C06FB;
import X.C07JV;
import X.C07KL;
import X.C07KU;
import X.C07KY;
import X.C07OO;
import X.C1128404Mt;
import X.C1483580obJ;
import X.C1621630sBy;
import X.C1704406f9;
import X.C1704906fE;
import X.C18567078w;
import X.C1883907Ji;
import X.C1886007Kd;
import X.C1886107Ke;
import X.C1886207Kf;
import X.C1886307Kg;
import X.C1886407Kh;
import X.C1886607Kj;
import X.C1886707Kk;
import X.C1886807Kl;
import X.C1887007Kn;
import X.C1887107Ko;
import X.C1887807Kv;
import X.C442650HHg;
import X.ComponentCallbacks2C1887407Kr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1886907Km;
import X.InterfaceC1888107Ky;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.config.MultiTabConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabLogHelper;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class LiveTabsWidget extends LiveRecyclableWidget implements Observer<KVData>, C06FB {
    public MultiTabRoomViewPager a;
    public RelativeLayout b;
    public LivePagerTabsStrip c;
    public C1886407Kh e;
    public List<C1886207Kf> f;
    public int g;
    public Long h;
    public final Set<Long> j;
    public final String k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f6925m;
    public final C07KU n;
    public final long o;
    public final String p;
    public String q;
    public Function0<Unit> r;
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean i = true;

    public abstract InterfaceC1886907Km Ah();

    public C1886107Ke Ig(MultiTab.TabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        return null;
    }

    public abstract void Ih(int i);

    public abstract List<MultiTab.TabItem> Kg();

    public abstract Uri.Builder Lh(String str);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d418c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public Long th() {
        return null;
    }

    public boolean vh() {
        return this instanceof C07KL;
    }

    public void xh(long j) {
    }

    public abstract Fragment zh();

    public String Jg() {
        return this.p;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.07KU] */
    public LiveTabsWidget() {
        new Pair(0L, new ArrayList());
        this.j = new LinkedHashSet();
        this.k = "REFRESH_PAGE";
        this.l = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d98);
        this.n = new C18567078w() { // from class: X.07KU
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) throws JSONException {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
                if (!z) {
                    C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.a.dataCenter, null);
                    if (c07jvLJIJI != null && (interfaceC1162204ZtLJI = c07jvLJIJI.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
                        return;
                    }
                    LiveTabsWidget liveTabsWidget = this.a;
                    liveTabsWidget.Fh(liveTabsWidget.g, 2);
                }
            }
        };
        this.o = 300L;
        this.p = "#00000000";
        this.q = "#00000000";
    }

    @Override // X.C06FB
    public final void Dd() {
        Set setKeySet;
        C06FB c06fb;
        C1886407Kh c1886407Kh = this.e;
        if (c1886407Kh != null && (setKeySet = ((LinkedHashMap) c1886407Kh.h).keySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (obj instanceof C06FB) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ActivityResultCaller activityResultCaller = (Fragment) it.next();
                if ((activityResultCaller instanceof C06FB) && (c06fb = (C06FB) activityResultCaller) != null) {
                    c06fb.Dd();
                }
            }
        }
    }

    @Override // X.C06FB
    public final void pq() {
        Set setKeySet;
        C06FB c06fb;
        C1886407Kh c1886407Kh = this.e;
        if (c1886407Kh != null && (setKeySet = ((LinkedHashMap) c1886407Kh.h).keySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (obj instanceof C06FB) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ActivityResultCaller activityResultCaller = (Fragment) it.next();
                if ((activityResultCaller instanceof C06FB) && (c06fb = (C06FB) activityResultCaller) != null) {
                    c06fb.pq();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh() {
        /*
            r10 = this;
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = r10.h
            r6 = 0
            if (r0 == 0) goto L83
            long r0 = r0.longValue()
        Le:
            long r8 = r8 - r0
            java.util.List<X.07Kf> r2 = r10.f
            int r1 = r10.g
            X.07Km r4 = r10.Ah()
            java.lang.String r0 = "tabLogger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r2 == 0) goto L81
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r1)
            X.07Kf r2 = (X.C1886207Kf) r2
        L24:
            r0 = 4
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            if (r2 == 0) goto L2d
            java.lang.String r1 = r2.LIZJ
            if (r1 != 0) goto L2f
        L2d:
            java.lang.String r1 = ""
        L2f:
            java.lang.String r0 = "tab_title"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r5[r0] = r1
            X.07Kz r0 = com.bytedance.android.livesdk.vscore_api.tab.MultiTabType.Companion
            if (r2 == 0) goto L3e
            long r6 = r2.LIZIZ
        L3e:
            r0.getClass()
            com.bytedance.android.livesdk.vscore_api.tab.MultiTabType r0 = X.C1888207Kz.LIZ(r6)
            java.lang.String r1 = r0.getLogParam()
            java.lang.String r0 = "tab_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3 = 1
            r5[r3] = r0
            java.lang.String r1 = "duration"
            java.lang.String r0 = java.lang.String.valueOf(r8)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r5[r0] = r1
            if (r2 == 0) goto L7e
            long r1 = r2.LIZIZ
            java.util.LinkedList<com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab$Bubble> r0 = com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager.LIZ
            boolean r0 = com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager.LIZ(r1)
            if (r0 != r3) goto L7e
            java.lang.String r1 = "1"
        L6d:
            java.lang.String r0 = "is_bubble"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r5[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r5)
            r4.LIZ(r0)
            return
        L7e:
            java.lang.String r1 = "0"
            goto L6d
        L81:
            r2 = 0
            goto L24
        L83:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget.Bh():void");
    }

    public final void Eh() throws Resources.NotFoundException {
        long jLongValue;
        long roomId;
        C1886207Kf c1886207Kf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyLJIILLIIL;
        IRoom iRoomLJ;
        if (this.f == null) {
            return;
        }
        Long lTh = th();
        if (lTh != null) {
            jLongValue = lTh.longValue();
        } else {
            List<C1886207Kf> list = this.f;
            Intrinsics.checkNotNull(list);
            jLongValue = ((C1886207Kf) CollectionsKt___CollectionsKt.first((List) list)).LIZIZ;
        }
        final int iLIZ = C1886007Kd.LIZ(jLongValue, this.f);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.07Kp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Ch(iLIZ);
                }
            });
        }
        LivePagerTabsStrip livePagerTabsStrip = this.c;
        if (livePagerTabsStrip != null) {
            List<C1886207Kf> list2 = this.f;
            if (livePagerTabsStrip.i != null && list2 != null && ((ArrayList) list2).size() > iLIZ) {
                livePagerTabsStrip.i.setCurrentItem(iLIZ, false);
            }
        }
        LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null) {
            roomId = iRoomLJ.getRoomId();
        } else {
            roomId = 0;
        }
        C1886807Kl.LIZ(roomId, TabTraceMonitor.MultitabLinkEvent.MultitabLoadNeedSelectTabId, null);
        List<C1886207Kf> list3 = this.f;
        if (list3 != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list3, iLIZ)) != null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1162704ZyLJIILLIIL = c07jvLJIJI.LJIILLIIL()) != null) {
                interfaceC1162704ZyLJIILLIIL.setValue(Long.valueOf(c1886207Kf.LIZIZ));
            }
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter2 = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
            if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.f6398O.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[43])) != null) {
                interfaceC1162304Zu.setValue(Long.valueOf(c1886207Kf.LIZIZ));
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("multi_selected_tab_id", Long.valueOf(C1886007Kd.LIZIZ(Integer.valueOf(iLIZ), this.f)));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        long roomId;
        IRoom iRoomLJ;
        Bh();
        C442650HHg.LIZ().unregisterComponentCallbacks(ComponentCallbacks2C1887407Kr.a);
        ComponentCallbacks2C1887407Kr.b = null;
        LivePagerTabsStrip livePagerTabsStrip = this.c;
        if (livePagerTabsStrip != null) {
            livePagerTabsStrip.k.clear();
        }
        this.d.clear();
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.n);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("cmd_widget_loaded", this);
        }
        ALogger.i("LiveMultiTab", "onUnload relese");
        C1886407Kh c1886407Kh = this.e;
        if (c1886407Kh != null) {
            CompositeDisposable compositeDisposable = c1886407Kh.k;
            if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
                CompositeDisposable compositeDisposable2 = c1886407Kh.k;
                if (compositeDisposable2 != null) {
                    compositeDisposable2.dispose();
                }
                c1886407Kh.k = null;
            }
            for (Map.Entry<Long, Fragment> entry : c1886407Kh.j.entrySet()) {
                Fragment value = entry.getValue();
                if (value instanceof C1886607Kj) {
                    String str = c1886407Kh.g;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeAllFragment tagId#");
                    sb.append(entry.getKey().longValue());
                    ALogger.i(str, StringBuilderCache.release(sb));
                    ((C1886607Kj) value).removeFragment();
                    c1886407Kh.i.remove(entry.getKey());
                }
            }
            c1886407Kh.o = true;
            try {
                try {
                    try {
                        for (Map.Entry<Long, Fragment> entry2 : c1886407Kh.j.entrySet()) {
                            FragmentTransaction fragmentTransaction = c1886407Kh.b;
                            if (fragmentTransaction != null) {
                                fragmentTransaction.remove(entry2.getValue());
                            }
                            FragmentTransaction fragmentTransaction2 = c1886407Kh.b;
                            if (fragmentTransaction2 != null) {
                                fragmentTransaction2.commitAllowingStateLoss();
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv109", "rel", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        ALogger.e(c1886407Kh.g, e);
                    } catch (NullPointerException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.tab3.liv109", "rel", "java/lang/NullPointerException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        ALogger.e(c1886407Kh.g, e2);
                    }
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.com3.tab3.liv109", "rel", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    ALogger.e(c1886407Kh.g, e3);
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.li.vsc.com3.tab3.liv109", "rel", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(c1886407Kh.g, e4);
                }
                c1886407Kh.b = null;
                for (Map.Entry entry3 : ((LinkedHashMap) c1886407Kh.n).entrySet()) {
                    if (!((Boolean) entry3.getValue()).booleanValue()) {
                        ALogger.d("livesdk_live_tab_load_status cancel id", String.valueOf(((Number) entry3.getKey()).longValue()));
                        TabLogHelper.LoadStatus loadStatus = TabLogHelper.LoadStatus.CANCEL;
                        DataCenter dataCenter2 = c1886407Kh.f;
                        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                        TabLogHelper.LIZ(loadStatus, dataCenter2, null);
                    }
                }
                c1886407Kh.i.clear();
                c1886407Kh.j.clear();
                c1886407Kh.f1249m.clear();
                ((LinkedHashMap) c1886407Kh.n).clear();
            } catch (Throwable th) {
                c1886407Kh.b = null;
                throw th;
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter3)) != null) {
            roomId = iRoomLJ.getRoomId();
        } else {
            roomId = 0;
        }
        LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        ArrayList<C1887007Kn> arrayList = C1886807Kl.LIZ.get(roomId);
        if (arrayList != null) {
            Iterator<C1887007Kn> it = arrayList.iterator();
            while (it.hasNext()) {
                C1887007Kn next = it.next();
                sb2.append("[");
                String eventType = next.LIZ.getEventType();
                String str2 = "";
                if (eventType == null) {
                    eventType = "";
                }
                sb2.append(eventType);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("___");
                sb3.append(next.LIZIZ);
                String strRelease = StringBuilderCache.release(sb3);
                if (strRelease != null) {
                    str2 = strRelease;
                }
                sb2.append(str2);
                sb2.append("]");
            }
        }
        map.put(MiPushMessage.KEY_EXTRA, sb2.toString());
        if (!TextUtils.isEmpty(sb2.toString())) {
            new C07KY(map).LIZLLL(TabTraceMonitor.Event.MultitabLoad);
        }
        C1886807Kl.LIZ.clear();
    }

    /* renamed from: com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget$onLoad$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C1128404Mt, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, LiveTabsWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/vscore_api/event/TabDisappearEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1128404Mt c1128404Mt) {
            invoke2(c1128404Mt);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1128404Mt p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((LiveTabsWidget) this.receiver).onEvent(p0);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget$onLoad$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C1483580obJ, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, LiveTabsWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/LiveInputEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1483580obJ c1483580obJ) {
            invoke2(c1483580obJ);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1483580obJ p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((LiveTabsWidget) this.receiver).onEvent(p0);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
            uh(null);
        }
    }

    public final void onEvent(C1128404Mt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            Bh();
        } else {
            Ch(this.g);
        }
    }

    public final void Hh(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._0u4_res_0x7f0aaec7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, i, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
    }

    public final void Lg(boolean z) {
        ViewParent parent;
        ViewGroup viewGroup = this.a;
        int i = 0;
        do {
            if (viewGroup instanceof ViewGroup) {
                viewGroup.setClipChildren(z);
            }
            if (viewGroup != null) {
                parent = viewGroup.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                ViewParent parent2 = viewGroup.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) parent2;
            }
            i++;
        } while (i < 3);
    }

    public final void onEvent(C1483580obJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            RelativeLayout relativeLayout = this.b;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            Lg(false);
            return;
        }
        RelativeLayout relativeLayout2 = this.b;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        Lg(true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        this.a = (MultiTabRoomViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._1ge_res_0x7f0ab2c2);
        this.b = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.u3y);
        this.c = (LivePagerTabsStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.szr);
        Lg(true);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("match_is_public_interact_tab", Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ch(int r8) {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r7.h = r0
            java.util.List<X.07Kf> r1 = r7.f
            X.07Km r4 = r7.Ah()
            java.lang.String r0 = "tabLogger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r1 == 0) goto L70
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r1, r8)
            X.07Kf r6 = (X.C1886207Kf) r6
        L1d:
            r0 = 3
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            if (r6 == 0) goto L26
            java.lang.String r1 = r6.LIZJ
            if (r1 != 0) goto L28
        L26:
            java.lang.String r1 = ""
        L28:
            java.lang.String r0 = "tab_title"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r5[r0] = r1
            X.07Kz r2 = com.bytedance.android.livesdk.vscore_api.tab.MultiTabType.Companion
            if (r6 == 0) goto L6d
            long r0 = r6.LIZIZ
        L37:
            r2.getClass()
            com.bytedance.android.livesdk.vscore_api.tab.MultiTabType r0 = X.C1888207Kz.LIZ(r0)
            java.lang.String r1 = r0.getLogParam()
            java.lang.String r0 = "tab_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3 = 1
            r5[r3] = r0
            if (r6 == 0) goto L6a
            long r1 = r6.LIZIZ
            java.util.LinkedList<com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab$Bubble> r0 = com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager.LIZ
            boolean r0 = com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager.LIZ(r1)
            if (r0 != r3) goto L6a
            java.lang.String r1 = "1"
        L59:
            java.lang.String r0 = "is_bubble"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r5[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r5)
            r4.LIZJ(r0)
            return
        L6a:
            java.lang.String r1 = "0"
            goto L59
        L6d:
            r0 = 0
            goto L37
        L70:
            r6 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget.Ch(int):void");
    }

    public final void Kh(boolean z) {
        if (!isScreenPortrait()) {
            return;
        }
        String strJg = Jg();
        if (strJg == null) {
            strJg = "";
        }
        if (this.q.equals(strJg)) {
            return;
        }
        if (TextUtils.isEmpty(strJg)) {
            strJg = this.p;
        }
        try {
            if (!z) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strJg);
                RelativeLayout relativeLayout = this.b;
                if (relativeLayout != null) {
                    relativeLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            } else {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.q)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strJg)));
                valueAnimatorOfObject.setDuration(this.o);
                valueAnimatorOfObject.addUpdateListener(new AUListenerS191S0100000_3(this, 35));
                valueAnimatorOfObject.start();
            }
            this.q = strJg;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv152", "utitba", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALogger.e("LiveMultiTab", O.C("color is error: ", strJg));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onConfigurationChanged(Configuration newConfig) {
        LivePagerTabsStrip livePagerTabsStrip;
        C1887807Kv c1887807Kv;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            int i = newConfig.smallestScreenWidthDp;
            C1886407Kh c1886407Kh = this.e;
            if (c1886407Kh != null) {
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(i);
                int iLJIL = C1621630sBy.LJIL();
                for (Map.Entry<Long, Fragment> entry : c1886407Kh.i.entrySet()) {
                    if (entry.getValue() instanceof HybridFragment) {
                        Fragment value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.android.annie.api.container.HybridFragment");
                        IHybridComponent hybridComponent = ((HybridFragment) value).getHybridComponent();
                        if (hybridComponent instanceof AnnieCard) {
                            ((HybridCard) hybridComponent).updateScreenMetrics(iLJIIJ, iLJIL);
                        }
                    }
                }
            }
            Ih(UtilityKotlinExtentionsKt.LJIIJ(i));
        }
        if (PadConfigUtils.LIZJ() && newConfig.orientation == 2 && (livePagerTabsStrip = this.c) != null && (c1887807Kv = livePagerTabsStrip.d.get(String.valueOf(MultiTabType.CHANNEL_CHAT_TAB.getTabId()))) != null && (imageView = c1887807Kv.LIZJ) != null) {
            imageView.clearAnimation();
        }
        super.onConfigurationChanged(newConfig);
    }

    public final void uh(Integer num) {
        String str;
        C1886407Kh c1886407Kh;
        boolean z;
        int iLIZIZ;
        Lazy<MultiTabConfig> lazy = MultiTabConfig.LJI;
        if (C07OO.LIZJ()) {
            str = "preLoad";
        } else {
            str = "lazyLoad";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load strategy: ");
        sb.append(str);
        ALogger.i("LiveMultiTab", StringBuilderCache.release(sb));
        if ((C07OO.LIZJ() || (num != null && num.intValue() == 0)) && (c1886407Kh = this.e) != null) {
            if (C07OO.LIZJ() && (num == null || num.intValue() != 0)) {
                z = true;
            } else {
                z = false;
            }
            if (num != null) {
                iLIZIZ = num.intValue();
            } else {
                iLIZIZ = VSSettingKeys.LIVE_MULTITAB_LOAD_SCATTER.getValue().LIZIZ();
            }
            Disposable disposableSubscribe = Observable.interval(iLIZIZ, VSSettingKeys.LIVE_MULTITAB_LOAD_SCATTER.getValue().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS74S0110000_3(c1886407Kh, z, 18), 582));
            CompositeDisposable compositeDisposable = c1886407Kh.k;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        long roomId;
        Fragment fragmentZh;
        FragmentManager childFragmentManager;
        long roomId2;
        IRoom iRoomLJ;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtLJJJJL;
        Observable<Long> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        Observable<Long> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        DataCenter dataCenter;
        C1886207Kf c1886207KfIg;
        boolean z;
        String str;
        Long lValueOf;
        String host;
        String path;
        IRoom iRoomLJ2;
        MainCameraMatchInfo mainCameraMatchInfo;
        MatchData matchData;
        Long l;
        IRoom iRoomLJ3;
        LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iRoomLJ3 = DataCenterExtensionsKt.LJ(dataCenter2)) != null) {
            roomId = iRoomLJ3.getRoomId();
        } else {
            roomId = 0;
        }
        Widget widget = null;
        C1886807Kl.LIZ(roomId, TabTraceMonitor.MultitabLinkEvent.MultiTabLoadStart, null);
        DataCenter dataCenter3 = this.dataCenter;
        boolean z2 = false;
        boolean z3 = true;
        if (dataCenter3 != null && (l = (Long) dataCenter3.get("multitab_select_tabid", (String) 0L)) != null && l.longValue() == 0) {
            LivePagerTabsStrip livePagerTabsStrip = this.c;
            if (livePagerTabsStrip != null) {
                livePagerTabsStrip.f6923m = 0;
            }
            this.g = 0;
        }
        this.f6925m = new ALambdaS834S0100000_3(this, 391);
        ComponentCallbacks2C1887407Kr componentCallbacks2C1887407Kr = ComponentCallbacks2C1887407Kr.a;
        Object objLIZ = C02OF.LIZ(this.f6925m);
        Intrinsics.checkNotNull(objLIZ);
        Function0<Unit> block = (Function0) objLIZ;
        Intrinsics.checkNotNullParameter(block, "block");
        C442650HHg.LIZ().registerComponentCallbacks(componentCallbacks2C1887407Kr);
        ComponentCallbacks2C1887407Kr.b = block;
        Dh(C1128404Mt.class, new AnonymousClass2(this));
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(this.n);
        LivePagerTabsStrip livePagerTabsStrip2 = this.c;
        if (livePagerTabsStrip2 != null) {
            livePagerTabsStrip2.setUnderlineColor(0);
        }
        if (!(this instanceof C07KL)) {
            Dh(C1483580obJ.class, new AnonymousClass3(this));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("cmd_widget_loaded", this);
        }
        ArrayList arrayList = new ArrayList();
        List<MultiTab.TabItem> listKg = Kg();
        if (!listKg.isEmpty()) {
            int i = 2;
            if (listKg != null) {
                for (MultiTab.TabItem tabItem : listKg) {
                    DataCenter dataCenter5 = this.dataCenter;
                    if ((dataCenter5 == null || DataCenterExtensionsKt.LIZLLL(dataCenter5, z3) != z3 || tabItem.getShowType() != i) && ((dataCenter = this.dataCenter) == null || DataCenterExtensionsKt.LIZLLL(dataCenter, z3) || tabItem.getShowType() != z3)) {
                        if (tabItem.getTabType() == 3) {
                            long tabId = tabItem.getTabId();
                            String tabName = tabItem.getTabName();
                            String str2 = "";
                            if (tabName == null) {
                                tabName = "";
                            }
                            String schema = tabItem.getSchema();
                            if (schema == null) {
                                schema = "";
                            }
                            Uri.Builder builderLh = Lh(StringsKt__StringsJVMKt.replace$default(schema, "hide_status_bar%3D1%26", "", z2, 4, widget));
                            DataCenter dataCenter6 = this.dataCenter;
                            if (dataCenter6 != null) {
                                long tabId2 = tabItem.getTabId();
                                if (PadConfigUtils.LIZJ()) {
                                    builderLh.appendQueryParameter("pad_tab_width", String.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d96)));
                                }
                                EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(DataCenterExtensionsKt.LJ(dataCenter6));
                                if (episodeExtraInfoLIZ != null && (mainCameraMatchInfo = episodeExtraInfoLIZ.mainCameraMatchInfo) != null && (matchData = mainCameraMatchInfo.getMatchData()) != null) {
                                    builderLh.appendQueryParameter("match_id", String.valueOf(matchData.getMatchId()));
                                }
                                builderLh.appendQueryParameter("tab_id", String.valueOf(tabId2));
                                String str3 = (String) dataCenter6.get("collection_id", "");
                                if (str3 == null) {
                                    str3 = "";
                                }
                                builderLh.appendQueryParameter("collection_id", str3);
                                builderLh.appendQueryParameter("hide_nav_bar", ProfileManager.VERSION);
                                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter6, widget);
                                if (c07jvLJIJI != null && Intrinsics.areEqual(c07jvLJIJI.LLJJIJIIJIL(), Boolean.TRUE)) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                builderLh.appendQueryParameter("vs_is_portraid_content", str);
                                builderLh.appendQueryParameter("vs_episode_sub_type", LiveAudienceAvatarConfig.DEFAULT);
                                if (MultiTabConfig.LJIIJJI.getValue().booleanValue()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("enable annie card cache for tab[");
                                    sb.append(tabItem.getTabName());
                                    sb.append(']');
                                    ALogger.i("LiveMultiTab", StringBuilderCache.release(sb));
                                    builderLh.appendQueryParameter("enable_card_cache", ProfileManager.VERSION);
                                    String string = builderLh.build().toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    long tabId3 = tabItem.getTabId();
                                    String queryParameter = Uri.parse(string).getQueryParameter("url");
                                    if (queryParameter != null) {
                                        str2 = queryParameter;
                                    }
                                    Uri uri = Uri.parse(str2);
                                    DataCenter dataCenter7 = this.dataCenter;
                                    if (dataCenter7 != null && (iRoomLJ2 = DataCenterExtensionsKt.LJ(dataCenter7)) != null) {
                                        lValueOf = Long.valueOf(iRoomLJ2.getId());
                                    } else {
                                        lValueOf = null;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    if (uri != null) {
                                        host = uri.getHost();
                                    } else {
                                        host = null;
                                    }
                                    sb2.append(host);
                                    if (uri != null) {
                                        path = uri.getPath();
                                    } else {
                                        path = null;
                                    }
                                    sb2.append(path);
                                    sb2.append("?&room_id=");
                                    sb2.append(lValueOf);
                                    sb2.append("&tab_id=");
                                    sb2.append(tabId3);
                                    builderLh.appendQueryParameter("card_cache_key", StringBuilderCache.release(sb2));
                                    LongSparseArray<ArrayList<C1887007Kn>> longSparseArray2 = C1886807Kl.LIZ;
                                    long roomId3 = DataCenterExtensionsKt.LJ(dataCenter6).getRoomId();
                                    TabTraceMonitor.MultitabLinkEvent multitabLinkEvent = TabTraceMonitor.MultitabLinkEvent.MultitabPerformance;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("enable_card_cache=true + tabId=");
                                    sb3.append(tabItem.getTabId());
                                    C1886807Kl.LIZ(roomId3, multitabLinkEvent, StringBuilderCache.release(sb3));
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("disable annie card cache for tab[");
                                    sb4.append(tabItem.getTabName());
                                    sb4.append(']');
                                    ALogger.i("LiveMultiTab", StringBuilderCache.release(sb4));
                                    LongSparseArray<ArrayList<C1887007Kn>> longSparseArray3 = C1886807Kl.LIZ;
                                    long roomId4 = DataCenterExtensionsKt.LJ(dataCenter6).getRoomId();
                                    TabTraceMonitor.MultitabLinkEvent multitabLinkEvent2 = TabTraceMonitor.MultitabLinkEvent.MultitabPerformance;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("enable_card_cache=false + tabId=");
                                    sb5.append(tabItem.getTabId());
                                    C1886807Kl.LIZ(roomId4, multitabLinkEvent2, StringBuilderCache.release(sb5));
                                }
                                long roomId5 = DataCenterExtensionsKt.LJ(dataCenter6).getRoomId();
                                TabTraceMonitor.MultitabLinkEvent multitabLinkEvent3 = TabTraceMonitor.MultitabLinkEvent.MultitabPerformance;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("lazy_load=false+tabId=");
                                sb6.append(tabItem);
                                sb6.append(".tabId");
                                C1886807Kl.LIZ(roomId5, multitabLinkEvent3, StringBuilderCache.release(sb6));
                            }
                            Uri uriBuild = builderLh.build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            if (tabItem.getDisablePreload() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1886207KfIg = new C1886307Kg(tabId, tabName, uriBuild, z);
                        } else {
                            c1886207KfIg = Ig(tabItem);
                        }
                        if (c1886207KfIg != null) {
                            arrayList.add(c1886207KfIg);
                        }
                    }
                    z2 = false;
                    z3 = true;
                    widget = null;
                    i = 2;
                }
            }
        }
        this.f = new ArrayList(arrayList);
        int size = 0;
        Kh(false);
        List<C1886207Kf> list = this.f;
        if ((list == null || ((ArrayList) list).isEmpty() != z3) && (fragmentZh = zh()) != null && (childFragmentManager = fragmentZh.getChildFragmentManager()) != null) {
            MultiTabRoomViewPager multiTabRoomViewPager = this.a;
            if (multiTabRoomViewPager != null) {
                List<C1886207Kf> list2 = this.f;
                if (list2 != null) {
                    size = ((ArrayList) list2).size();
                }
                multiTabRoomViewPager.setOffscreenPageLimit(size);
            }
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            List<C1886207Kf> list3 = this.f;
            Intrinsics.checkNotNull(list3);
            DataCenter dataCenter8 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter8, "dataCenter");
            C1886407Kh c1886407Kh = new C1886407Kh(childFragmentManager, context, list3, dataCenter8);
            this.e = c1886407Kh;
            MultiTabRoomViewPager multiTabRoomViewPager2 = this.a;
            if (multiTabRoomViewPager2 != null) {
                multiTabRoomViewPager2.setAdapter(c1886407Kh);
            }
            MultiTabRoomViewPager multiTabRoomViewPager3 = this.a;
            if (multiTabRoomViewPager3 != null && multiTabRoomViewPager3.getAdapter() != null) {
                LivePagerTabsStrip livePagerTabsStrip3 = this.c;
                if (livePagerTabsStrip3 != null) {
                    livePagerTabsStrip3.setViewPager(this.a);
                }
                LivePagerTabsStrip livePagerTabsStrip4 = this.c;
                if (livePagerTabsStrip4 != null) {
                    livePagerTabsStrip4.setOnTabClickListener(new InterfaceC1888107Ky() { // from class: X.07Kb
                        @Override // X.InterfaceC1888107Ky
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC1888107Ky
                        public final void LJ(int i2) throws JSONException {
                            TabType tabType;
                            C1886207Kf c1886207Kf;
                            List<C1886207Kf> list4 = this.LIZ.f;
                            if (list4 != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list4, i2)) != null) {
                                tabType = c1886207Kf.LIZ;
                            } else {
                                tabType = null;
                            }
                            if (tabType == TabType.IS_WEB_TAB) {
                                this.LIZ.Fh(i2, 1);
                            }
                        }

                        @Override // X.InterfaceC1888107Ky
                        public final void LIZIZ(int i2) {
                            C1886207Kf c1886207Kf;
                            InterfaceC1162304Zu interfaceC1162304Zu;
                            InterfaceC1162704Zy<Long> interfaceC1162704ZyLJIILLIIL;
                            List<C1886207Kf> list4 = this.LIZ.f;
                            if (list4 != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list4, i2)) != null) {
                                LiveTabsWidget liveTabsWidget = this.LIZ;
                                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(liveTabsWidget.dataCenter, null);
                                if (c07jvLJIJI2 != null && (interfaceC1162704ZyLJIILLIIL = c07jvLJIJI2.LJIILLIIL()) != null) {
                                    interfaceC1162704ZyLJIILLIIL.setValue(Long.valueOf(c1886207Kf.LIZIZ));
                                }
                                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                                DataCenter dataCenter9 = liveTabsWidget.dataCenter;
                                c1704406f9.getClass();
                                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter9);
                                if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.f6398O.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[43])) != null) {
                                    interfaceC1162304Zu.setValue(Long.valueOf(c1886207Kf.LIZIZ));
                                }
                            }
                        }

                        @Override // X.InterfaceC1888107Ky
                        public final void LIZLLL(int i2) {
                            MultiTabType multiTabTypeLIZ;
                            LivePagerTabsStrip livePagerTabsStrip5;
                            View view;
                            C1886207Kf c1886207Kf;
                            List<C1886207Kf> list4 = this.LIZ.f;
                            if (list4 != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list4, i2)) != null) {
                                C1888207Kz c1888207Kz = MultiTabType.Companion;
                                long j = c1886207Kf.LIZIZ;
                                c1888207Kz.getClass();
                                multiTabTypeLIZ = C1888207Kz.LIZ(j);
                            } else {
                                multiTabTypeLIZ = null;
                            }
                            MultiTabType multiTabType = MultiTabType.CHANNEL_CHAT_TAB;
                            if (multiTabTypeLIZ == multiTabType && (livePagerTabsStrip5 = this.LIZ.c) != null) {
                                C1887807Kv c1887807Kv = livePagerTabsStrip5.d.get(String.valueOf(multiTabType.getTabId()));
                                if (c1887807Kv != null && (view = c1887807Kv.LIZIZ) != null && view.getVisibility() == 0) {
                                    AnonymousClass0701.LIZJ().LIZJ();
                                }
                            }
                        }
                    });
                }
                LivePagerTabsStrip livePagerTabsStrip5 = this.c;
                if (livePagerTabsStrip5 != null) {
                    livePagerTabsStrip5.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.07Ka
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i2) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i2, float f, int i3) {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onPageSelected(final int r12) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 627
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1885707Ka.onPageSelected(int):void");
                        }
                    });
                }
                TabLogHelper.LIZJ(this.f, Ah());
            }
            Eh();
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.dataCenter, widget);
            if (c07jvLJIJI2 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI2.cameraId()) != null && (observableOnValueChanged2 = interfaceC1162204ZtCameraId.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
                interfaceC918970Zue2.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 895), 578));
            }
            C1886707Kk c1886707KkLJII = C1704906fE.LJI().LJII(this.dataCenter);
            if (c1886707KkLJII != null) {
                wh(Long.valueOf(c1886707KkLJII.LIZ), c1886707KkLJII.LIZIZ, c1886707KkLJII.LIZLLL, Long.valueOf(c1886707KkLJII.LIZJ), c1886707KkLJII.LJ);
            }
            C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(this.dataCenter, widget);
            if (c07jvLJIJI3 != null && (interfaceC1162204ZtLJJJJL = c07jvLJIJI3.LJJJJL()) != null && (observableOnValueChanged = interfaceC1162204ZtLJJJJL.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 896), 578));
            }
            Lazy<MultiTabConfig> lazy2 = MultiTabConfig.LJI;
            boolean zLIZLLL = C07OO.LIZLLL();
            LongSparseArray<ArrayList<C1887007Kn>> longSparseArray4 = C1886807Kl.LIZ;
            DataCenter dataCenter9 = this.dataCenter;
            if (dataCenter9 != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter9)) != null) {
                roomId2 = iRoomLJ.getRoomId();
            } else {
                roomId2 = 0;
            }
            TabTraceMonitor.MultitabLinkEvent multitabLinkEvent4 = TabTraceMonitor.MultitabLinkEvent.MultitabPerformance;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("low_memory_performance=");
            sb7.append(zLIZLLL);
            C1886807Kl.LIZ(roomId2, multitabLinkEvent4, StringBuilderCache.release(sb7));
            if (vh()) {
                LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
                MultiTabBubbleManager.LIZJ(Kg(), this.c);
            }
        }
    }

    public final <T> void Dh(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) function1, 578)), this.d);
    }

    public final void Fh(int i, int i2) throws JSONException {
        C1886207Kf c1886207Kf;
        Long lValueOf;
        String str;
        List<C1886207Kf> list = this.f;
        Long lValueOf2 = null;
        if (list != null) {
            c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            c1886207Kf = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (c1886207Kf != null) {
            lValueOf = Long.valueOf(c1886207Kf.LIZIZ);
        } else {
            lValueOf = null;
        }
        jSONObject.put("tab_id", lValueOf);
        if (c1886207Kf != null) {
            str = c1886207Kf.LIZJ;
        } else {
            str = null;
        }
        jSONObject.put("tab_title", str);
        jSONObject.put("event_type", i2);
        C1886407Kh c1886407Kh = this.e;
        if (c1886407Kh != null) {
            if (c1886207Kf != null) {
                lValueOf2 = Long.valueOf(c1886207Kf.LIZIZ);
            }
            c1886407Kh.LJJIIJ(lValueOf2, this.k, jSONObject);
        }
    }

    public final void Jh(int i, int i2, int i3) {
        int size;
        int i4;
        double d;
        double d2;
        int i5;
        double d3;
        List<C1886207Kf> list = this.f;
        boolean z = false;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        if (i2 != 0) {
            if (size == 1) {
                i5 = this.l;
                d3 = i5;
            } else if (size <= 4) {
                i4 = (i - (i3 * 2)) - i2;
                d = i4;
                d2 = size;
                d3 = d / d2;
                z = true;
            } else {
                d = (i - i3) - i2;
                d2 = 4.5d;
                d3 = d / d2;
                z = true;
            }
        } else if (size == 1) {
            i5 = this.l;
            d3 = i5;
        } else if (size > 5) {
            d = i - i3;
            d2 = 5.5d;
            d3 = d / d2;
            z = true;
        } else {
            i4 = i - (i3 * 2);
            d = i4;
            d2 = size;
            d3 = d / d2;
            z = true;
        }
        LivePagerTabsStrip livePagerTabsStrip = this.c;
        if (livePagerTabsStrip != null) {
            int iMax = Math.max(livePagerTabsStrip.N, (int) d3);
            livePagerTabsStrip.a.width = iMax;
            livePagerTabsStrip.b.width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d9d) + iMax;
            livePagerTabsStrip.g = z;
            livePagerTabsStrip.p = iMax;
            livePagerTabsStrip.c.width = iMax;
        }
    }

    public final void wh(Long l, List<Long> list, Long l2, Long l3, int i) {
        ArrayList arrayList;
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyLJJJJI;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyLJIILJJIL;
        try {
            JsonObject jsonObject = new JsonObject();
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                }
            } else {
                arrayList = null;
            }
            jsonObject.addProperty("match_id", String.valueOf(l));
            jsonObject.add("event_ids", new JsonParser().parse(new Gson().toJson(arrayList)).getAsJsonArray());
            jsonObject.addProperty("camera_id", String.valueOf(l2));
            jsonObject.addProperty("content_id", String.valueOf(l3));
            jsonObject.addProperty("camera_type", Integer.valueOf(i));
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI2 != null && (interfaceC1162704ZyLJIILJJIL = c07jvLJIJI2.LJIILJJIL()) != null) {
                interfaceC1162704ZyLJIILJJIL.setValue(jsonObject);
            }
            if (list != null && !list.isEmpty() && list.get(0).longValue() > 0 && ((l == null || l.longValue() != 0) && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162704ZyLJJJJI = c07jvLJIJI.LJJJJI()) != null)) {
                interfaceC1162704ZyLJJJJI.setValue(jsonObject);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyMatchInfo2Web ");
            sb.append(jsonObject);
            sb.append(' ');
            ALogger.e("LiveMultiTab", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv152", "nomatinf7we", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyMatchInfo2Web{");
            sb2.append(e);
            sb2.append('}');
            ALogger.e("LiveMultiTab", StringBuilderCache.release(sb2));
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
                long roomId = DataCenterExtensionsKt.LJ(dataCenter).getRoomId();
                TabTraceMonitor.MultitabLinkEvent multitabLinkEvent = TabTraceMonitor.MultitabLinkEvent.MultitabWebtabNotify;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("notifyMatchInfo2Web exception : ");
                sb3.append(e);
                C1886807Kl.LIZ(roomId, multitabLinkEvent, StringBuilderCache.release(sb3));
            }
        }
    }
}
