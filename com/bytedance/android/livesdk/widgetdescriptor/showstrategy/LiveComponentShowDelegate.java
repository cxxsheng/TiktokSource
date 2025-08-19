package com.bytedance.android.livesdk.widgetdescriptor.showstrategy;

import X.C06EX;
import X.C1618406Ff;
import X.C1618606Fh;
import X.C1632106Km;
import X.RunnableC1618506Fg;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.config.ShowStrategyConfig;
import com.bytedance.android.livesdk.widgetdescriptor.showstrategy.LiveComponentShowDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveComponentShowDelegate extends C1632106Km implements Observer<KVData> {
    public final DataCenter a;
    public final CompositeDisposable b;
    public final String c;
    public final List<List<String>> d;
    public final List<String> e;
    public final Map<String, List<String>> f;
    public final Map<String, C1618606Fh> g;
    public boolean h;
    public RunnableC1618506Fg i;

    @Override // X.C1632106Km, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1632106Km
    public final void onDestroy() {
        super.onDestroy();
        this.h = false;
        try {
            DataCenter dataCenter = this.a;
            if (dataCenter != null) {
                dataCenter.removeObserver(this);
            }
            this.b.dispose();
            RunnableC1618506Fg runnableC1618506Fg = this.i;
            if (runnableC1618506Fg != null) {
                GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.a), runnableC1618506Fg);
            }
            this.i = null;
            ((LinkedHashMap) this.g).clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LIZ(String str) {
        if (this.h && Intrinsics.areEqual(this.c, ShowStrategyConfig.Companion.getSHOW_STRATEGY_TOGETHER()) && this.g.containsKey(str)) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(ViewProxy viewProxy) {
        if (viewProxy != null) {
            try {
                if (viewProxy.getVisibility() != 0) {
                    viewProxy.setVisibility(0);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "safsv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.06Fg, java.lang.Runnable] */
    public final void LJ(final String str) {
        try {
            if (!LIZ(str)) {
                return;
            }
            C1618606Fh c1618606Fh = (C1618606Fh) ((LinkedHashMap) this.g).get(str);
            if (c1618606Fh != null) {
                c1618606Fh.LIZ = true;
            }
            List list = (List) ((LinkedHashMap) this.f).get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C1618606Fh c1618606Fh2 = (C1618606Fh) ((LinkedHashMap) this.g).get((String) it.next());
                    if (c1618606Fh2 != null && !c1618606Fh2.LIZ) {
                        break;
                    }
                }
                ?? r1 = new Runnable(this, str) { // from class: X.06Fg
                    public CallbackRunnable _d_p;
                    public final String a;
                    public final /* synthetic */ LiveComponentShowDelegate b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewProxy viewProxy;
                        List list2 = (List) ((LinkedHashMap) this.b.f).get(this.a);
                        if (list2 != null) {
                            LiveComponentShowDelegate liveComponentShowDelegate = this.b;
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                C1618606Fh c1618606Fh3 = (C1618606Fh) ((LinkedHashMap) liveComponentShowDelegate.g).get(it2.next());
                                if (c1618606Fh3 != null) {
                                    viewProxy = c1618606Fh3.LIZIZ;
                                } else {
                                    viewProxy = null;
                                }
                                LiveComponentShowDelegate.LIZLLL(viewProxy);
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "tag");
                        this.b = this;
                        this.a = str;
                    }
                };
                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.a), r1);
                this.i = r1;
            } else {
                ?? r12 = new Runnable(this, str) { // from class: X.06Fg
                    public CallbackRunnable _d_p;
                    public final String a;
                    public final /* synthetic */ LiveComponentShowDelegate b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewProxy viewProxy;
                        List list2 = (List) ((LinkedHashMap) this.b.f).get(this.a);
                        if (list2 != null) {
                            LiveComponentShowDelegate liveComponentShowDelegate = this.b;
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                C1618606Fh c1618606Fh3 = (C1618606Fh) ((LinkedHashMap) liveComponentShowDelegate.g).get(it2.next());
                                if (c1618606Fh3 != null) {
                                    viewProxy = c1618606Fh3.LIZIZ;
                                } else {
                                    viewProxy = null;
                                }
                                LiveComponentShowDelegate.LIZLLL(viewProxy);
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "tag");
                        this.b = this;
                        this.a = str;
                    }
                };
                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.a), r12);
                this.i = r12;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "trsel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        Unit unit = null;
        if (kVData != null) {
            try {
                if (kVData.getKey() != null && kVData != null && kVData.getData() != null) {
                    if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 604877510 && key.equals("data_component_show_state")) {
                        C1618406Ff c1618406Ff = (C1618406Ff) kVData.getData();
                        if (c1618406Ff != null) {
                            String str = c1618406Ff.LIZ;
                            int iHashCode = str.hashCode();
                            if (iHashCode != -227933136) {
                                if (iHashCode != -227898370) {
                                    if (iHashCode == -227606037 && str.equals("state_show")) {
                                        LJ(c1618406Ff.LIZIZ);
                                    }
                                } else if (str.equals("state_init")) {
                                    LIZJ(c1618406Ff.LIZIZ, c1618406Ff.LIZLLL);
                                }
                            } else if (str.equals("state_hide")) {
                                LIZIZ(c1618406Ff.LIZIZ, c1618406Ff.LIZJ);
                            }
                            unit = Unit.INSTANCE;
                        }
                    } else {
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LIZIZ(String str, Element<?> element) {
        Disposable disposableSubscribe;
        C06EX c06exLJII;
        try {
            if (!LIZ(str)) {
                return;
            }
            if (element != null && (c06exLJII = element.LJII()) != null) {
                try {
                    c06exLJII.setVisibility(4);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "safhiv", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C1618606Fh c1618606Fh = (C1618606Fh) ((LinkedHashMap) this.g).get(str);
                if (c1618606Fh != null) {
                    c1618606Fh.LIZIZ = c06exLJII;
                }
                disposableSubscribe = Single.timer(800L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06exLJII, 149), 638));
                this.b.add(disposableSubscribe);
            } else {
                disposableSubscribe = null;
            }
            Result.m1866constructorimpl(disposableSubscribe);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.wid1.sho16.liv57", "hielifnee", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void LIZJ(String str, boolean z) {
        C1618606Fh c1618606Fh;
        try {
            if (!LIZ(str)) {
                return;
            }
            C1618606Fh c1618606Fh2 = (C1618606Fh) ((LinkedHashMap) this.g).get(str);
            if (c1618606Fh2 != null && !c1618606Fh2.LIZ && !z && (c1618606Fh = (C1618606Fh) ((LinkedHashMap) this.g).get(str)) != null) {
                c1618606Fh.LIZ = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.sho16.liv57", "inelsta1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveComponentShowDelegate(ShowStrategyConfig showStrategyConfig, MiddlewareBaseLayerContext layerContext, DataCenter dataCenter) {
        String showStrategy;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.a = dataCenter;
        this.b = new CompositeDisposable();
        if (showStrategyConfig != null) {
            showStrategy = showStrategyConfig.getShowStrategy();
        } else {
            showStrategy = null;
        }
        this.c = showStrategy;
        List<List<String>> relativeGroup = showStrategyConfig != null ? showStrategyConfig.getRelativeGroup() : null;
        this.d = relativeGroup;
        this.e = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{layerContext.getElementList().getPortraitRoomTopNavigator().getTag(), layerContext.getElementList().getPortraitRow2ndDiscovery().getTag(), layerContext.getElementList().getDrawerEntrance().getTag()});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(layerContext.getElementList().getPortraitRoomTopNavigator().getTag(), CollectionsKt__CollectionsJVMKt.listOf(layerContext.getElementList().getPortraitRoomTopNavigator().getTag()));
        linkedHashMap.put(layerContext.getElementList().getPortraitRow2ndDiscovery().getTag(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{layerContext.getElementList().getPortraitRow2ndDiscovery().getTag(), layerContext.getElementList().getDrawerEntrance().getTag()}));
        linkedHashMap.put(layerContext.getElementList().getDrawerEntrance().getTag(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{layerContext.getElementList().getPortraitRow2ndDiscovery().getTag(), layerContext.getElementList().getDrawerEntrance().getTag()}));
        this.f = linkedHashMap;
        this.g = new LinkedHashMap();
        this.h = true;
        if (relativeGroup != null) {
            Iterator<T> it = relativeGroup.iterator();
            while (it.hasNext()) {
                for (Object obj : (List) it.next()) {
                    if (this.e.contains(obj)) {
                        this.g.put(obj, new C1618606Fh());
                    }
                }
            }
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_component_show_state", this);
        }
    }
}
