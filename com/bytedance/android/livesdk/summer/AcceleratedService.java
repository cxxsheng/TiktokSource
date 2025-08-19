package com.bytedance.android.livesdk.summer;

import O.O;
import X.AbstractC2272821Dqv;
import X.AbstractRunnableC2272891Dr2;
import X.C04MQ;
import X.C04OL;
import X.C1120604Jt;
import X.C1126204Lx;
import X.C1408490meC;
import X.C1525805rR;
import X.C1646610sqG;
import X.C21694619ob;
import X.C2272831Dqw;
import X.C2272841Dqx;
import X.C2272851Dqy;
import X.C2272861Dqz;
import X.C2272871Dr0;
import X.C2272881Dr1;
import X.C2272901Dr3;
import X.C2272921Dr5;
import X.C2272981DrB;
import X.C2273011DrE;
import X.C2273021DrF;
import X.C2273031DrG;
import X.C2359291HGy;
import X.InterfaceRunnableC2272951Dr8;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.effect.gift.GiftEffectResourceServiceHolder;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.config.LIVE_OPT_LOAD_LIVECORE_SO;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AcceleratedService implements IAcceleratedService {
    public volatile boolean inLiveMark;
    public volatile boolean launchMark;
    public volatile boolean preloadMark;
    public final C2273031DrG globalHost = new C2273031DrG(1);
    public final C2273031DrG globalRoom = new C2273031DrG(2);
    public SparseArray<AbstractRunnableC2272891Dr2<?>> tasks = new SparseArray<>();
    public final C2272921Dr5 summer = new C2272921Dr5();

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public int getLiveTheme() {
        return this.summer.LJI;
    }

    public AcceleratedService() {
        ServiceManager.registerService(IAcceleratedService.class, this);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void setLiveTheme(int i) {
        this.summer.LJI = i;
    }

    private final AbstractRunnableC2272891Dr2<?> lookup(int i) {
        if (i > 0) {
            return this.tasks.get(i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public C2273031DrG getGlobalLiveLifecycle(int i) {
        if (i == 1) {
            return this.globalHost;
        }
        return this.globalRoom;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onEnter(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        triggerByScope(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void release(int i) {
        AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2Lookup = lookup(i);
        if (abstractRunnableC2272891Dr2Lookup != null) {
            abstractRunnableC2272891Dr2Lookup.d = -1;
            abstractRunnableC2272891Dr2Lookup.LJI();
            abstractRunnableC2272891Dr2Lookup.b = null;
            abstractRunnableC2272891Dr2Lookup.c = null;
        }
    }

    private final void triggerByScope(C04MQ c04mq) {
        C04MQ c04mq2;
        int size = this.tasks.size();
        for (int i = 0; i < size; i++) {
            AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2ValueAt = this.tasks.valueAt(i);
            if (abstractRunnableC2272891Dr2ValueAt != null && (c04mq2 = abstractRunnableC2272891Dr2ValueAt.c) != null && Intrinsics.areEqual(c04mq2, c04mq) && abstractRunnableC2272891Dr2ValueAt.d == 1) {
                C21694619ob.LIZ(abstractRunnableC2272891Dr2ValueAt);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onExit(C04MQ registry) {
        C04MQ c04mq;
        Intrinsics.checkNotNullParameter(registry, "registry");
        int size = this.tasks.size();
        for (int i = 0; i < size; i++) {
            AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2ValueAt = this.tasks.valueAt(i);
            if (abstractRunnableC2272891Dr2ValueAt != null && (c04mq = abstractRunnableC2272891Dr2ValueAt.c) != null && Intrinsics.areEqual(c04mq, registry)) {
                abstractRunnableC2272891Dr2ValueAt.d = -1;
                abstractRunnableC2272891Dr2ValueAt.LJI();
                abstractRunnableC2272891Dr2ValueAt.b = null;
                abstractRunnableC2272891Dr2ValueAt.c = null;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onInLive(C04MQ registry) {
        C04MQ c04mq;
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.inLiveMark = true;
        int size = this.tasks.size();
        for (int i = 0; i < size; i++) {
            AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2ValueAt = this.tasks.valueAt(i);
            if (abstractRunnableC2272891Dr2ValueAt != null && (c04mq = abstractRunnableC2272891Dr2ValueAt.c) != null && (c04mq instanceof C2273031DrG) && 1 == ((C2273031DrG) c04mq).LIZ && (abstractRunnableC2272891Dr2ValueAt instanceof AbstractC2272821Dqv)) {
                C2272921Dr5 c2272921Dr5 = this.summer;
                int iLJII = ((AbstractC2272821Dqv) abstractRunnableC2272891Dr2ValueAt).LJII();
                InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8 = c2272921Dr5.LIZ.get(Integer.valueOf(iLJII));
                if (interfaceRunnableC2272951Dr8 != null) {
                    interfaceRunnableC2272951Dr8.cancelTask();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancel summer task : ");
                    sb.append(interfaceRunnableC2272951Dr8.toString());
                    ALogger.i("BDLog", StringBuilderCache.release(sb));
                } else {
                    c2272921Dr5.LIZIZ.add(Integer.valueOf(iLJII));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add pending cancel summer task id=");
                    sb2.append(iLJII);
                    ALogger.i("BDLog", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onLaunch(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        if (!C1525805rR.LIZIZ) {
            Boolean value = C1126204Lx.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C1525805rR.LIZ = value.booleanValue();
            C2272981DrB value2 = C2273011DrE.LIZ.getValue();
            if (value2 != null) {
                C1525805rR.LIZJ = value2.LIZJ();
                C1525805rR.LIZIZ = true;
            }
        }
        if (C1525805rR.LIZ && C1525805rR.LIZJ) {
            C1525805rR.LIZLLL = C2273021DrF.b.attachToRoom(3, null, AFLambdaS299S0000000_3.get$arr$(345));
        }
        triggerByScope(registry);
        this.launchMark = true;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onShutdown(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        int size = this.tasks.size();
        for (int i = 0; i < size; i++) {
            AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2ValueAt = this.tasks.valueAt(i);
            int iKeyAt = this.tasks.keyAt(i);
            if (abstractRunnableC2272891Dr2ValueAt != null) {
                try {
                    HashMap map = new HashMap();
                    map.put("desc", abstractRunnableC2272891Dr2ValueAt.g);
                    map.put("visited", abstractRunnableC2272891Dr2ValueAt.f.toString());
                    map.put("matched", abstractRunnableC2272891Dr2ValueAt.e.toString());
                    if (abstractRunnableC2272891Dr2ValueAt.f.get() != 0) {
                        map.put("rate", String.valueOf(((abstractRunnableC2272891Dr2ValueAt.e.get() * 100) / abstractRunnableC2272891Dr2ValueAt.f.get()) / 100.0f));
                    } else {
                        map.put("rate", "1.0");
                    }
                    ALogger.i("livesdk_leaps_matched_rate", map.toString());
                    C2359291HGy.LIZLLL().sendLog("livesdk_leaps_matched_rate", map, new Object[0]);
                    abstractRunnableC2272891Dr2ValueAt.f.set(0);
                    abstractRunnableC2272891Dr2ValueAt.e.set(0);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.su.acc16", "r", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (iKeyAt >= 9) {
                    abstractRunnableC2272891Dr2ValueAt.d = -1;
                    abstractRunnableC2272891Dr2ValueAt.LJI();
                    abstractRunnableC2272891Dr2ValueAt.b = null;
                    abstractRunnableC2272891Dr2ValueAt.c = null;
                    this.tasks.put(abstractRunnableC2272891Dr2ValueAt.LIZJ(), null);
                }
            }
        }
        C2272901Dr3.LIZ.set(9);
        this.launchMark = false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <T> T lookup(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        int size = this.tasks.size();
        for (int i = 9; i < size; i++) {
            AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2ValueAt = this.tasks.valueAt(i);
            if (abstractRunnableC2272891Dr2ValueAt.LIZIZ(clazz)) {
                return (T) abstractRunnableC2272891Dr2ValueAt.LJ();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public void onPreload(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        if (this.inLiveMark) {
            return;
        }
        if (!C04OL.LIZIZ) {
            Boolean value = C1126204Lx.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C04OL.LIZ = value.booleanValue();
            C2272981DrB value2 = C2273011DrE.LIZ.getValue();
            if (value2 != null) {
                C04OL.LIZJ = value2.LIZLLL();
                C04OL.LIZLLL = value2.LJ();
                C04OL.LJ = value2.LIZ();
                C04OL.LJFF = value2.LIZIZ();
                C04OL.LIZIZ = true;
            }
        }
        if (C1126204Lx.LIZ.getValue().booleanValue()) {
            C2273021DrF c2273021DrF = C2273021DrF.b;
            AbstractC2272821Dqv<Boolean> abstractC2272821Dqv = new AbstractC2272821Dqv<Boolean>() { // from class: X.1Dqt
                public CallbackRunnable _d_p;
                public C187O k = C187O.LIZJ();
                public LayoutInflater l;

                /* renamed from: m, reason: collision with root package name */
                public FrameLayout f4749m;

                @Override // X.AbstractC2272821Dqv
                public final int LJII() {
                    return 1;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 1;
                }

                @Override // X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                    ALogger.i("BDLog", "WidgetAsyncPreloadTask onRelease");
                    C2272811Dqu.LIZ.clear();
                    ((HashSet) C2272811Dqu.LIZJ).clear();
                    this.k = null;
                    this.l = null;
                    this.f4749m = null;
                }

                @Override // X.AbstractRunnableC2272891Dr2
                public final Object LJFF() throws Throwable {
                    boolean z;
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    if (((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap() != null) {
                        Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap();
                        if (strategyMap.get("widget_preload") != null) {
                            Boolean bool = Boolean.FALSE;
                            if (bool.equals(strategyMap.get("widget_preload"))) {
                                ALogger.i("BDLog", "widget_preload is false");
                                return bool;
                            }
                        }
                    }
                    if (!C274420AiT.LIZ.getValue().booleanValue()) {
                        return Boolean.FALSE;
                    }
                    IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
                    int i = 1;
                    if (iAcceleratedService == null) {
                        ALogger.i("BDLog", "WidgetAsyncPreloadTask summerService is null");
                        z = false;
                    } else {
                        Context context = C1606010rmm.LIZIZ.appContext().context();
                        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iAcceleratedService.getLiveTheme());
                        this.f4749m = new FrameLayout(context);
                        this.l = LayoutInflater.from(contextThemeWrapper);
                        z = true;
                    }
                    if (!z) {
                        ALogger.e("BDLog", "WidgetAsyncPreloadTask init failed");
                        return Boolean.FALSE;
                    }
                    ALogger.i("BDLog", "asyncPreloadWidgetBeforeEnterRoom");
                    Iterator<String> it = C2272811Dqu.LIZ().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (this.h == 3 || LJIIIIZZ()) {
                            break;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
                        try {
                            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(next);
                        } catch (ClassNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.su.tas.wid9", "gpro3cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                            ALogger.e("BDLog", "ClassNotFoundException: " + e.getMessage());
                            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
                        }
                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                            Object objLIZ = this.k.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                            if ((objLIZ instanceof LiveRecyclableWidget) && !((HashSet) C2272811Dqu.LIZIZ()).contains(next)) {
                                int layoutId = ((Widget) objLIZ).getLayoutId();
                                ALogger.i("BDLog", objLIZ.getClass().getSimpleName() + " layoutId: " + layoutId);
                                if (layoutId > 0) {
                                    try {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.l, layoutId, this.f4749m, false);
                                        ((LiveRecyclableWidget) objLIZ).contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.li.su.tas.wid9", "pu", "java/lang/Exception", ProfileManager.VERSION);
                                        ALogger.e("BDLog", objLIZ.getClass().getSimpleName().concat(" PRE inflate failed"));
                                    }
                                }
                                ALogger.i("BDLog", i + " : " + objLIZ.getClass().getSimpleName() + " | PRE inflate: " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            }
                        }
                        i++;
                    }
                    return Boolean.TRUE;
                }
            };
            c2273021DrF.getClass();
            C2273021DrF.LIZIZ(abstractC2272821Dqv);
            C2273021DrF.LIZIZ(new AbstractC2272821Dqv<Boolean>() { // from class: X.1Dqr
                public CallbackRunnable _d_p;
                public C187O k = C187O.LIZJ();
                public AsyncLayoutInflater l;

                /* renamed from: m, reason: collision with root package name */
                public FrameLayout f4748m;

                @Override // X.AbstractC2272821Dqv
                public final int LJII() {
                    return 2;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 0;
                }

                @Override // X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                    ALogger.i("BDLog", "WidgetSyncPreloadTask onRelease");
                    C2272811Dqu.LIZIZ.clear();
                    this.k = null;
                    this.l = null;
                    this.f4748m = null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractRunnableC2272891Dr2
                public final Object LJFF() throws IllegalAccessException, InstantiationException {
                    boolean z;
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    int layoutId;
                    if (!C274430AiU.LIZ.getValue().booleanValue()) {
                        return Boolean.FALSE;
                    }
                    IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
                    if (iAcceleratedService == null) {
                        ALogger.e("BDLog", "WidgetSyncPreloadTask summerService is null");
                        z = false;
                    } else {
                        Context context = C1606010rmm.LIZIZ.appContext().context();
                        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iAcceleratedService.getLiveTheme());
                        this.f4748m = new FrameLayout(context);
                        this.l = new AsyncLayoutInflater(contextThemeWrapper);
                        z = true;
                    }
                    if (!z) {
                        ALogger.e("BDLog", "WidgetSyncPreloadTask init failed");
                        return Boolean.FALSE;
                    }
                    ALogger.i("BDLog", "syncPreloadWidgetBeforeEnterRoom");
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = C2272811Dqu.LIZIZ;
                    copyOnWriteArrayList.add("com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerWidget");
                    copyOnWriteArrayList.add("com.bytedance.android.live.media.impl.portrait.MediaIntroductionWidget");
                    Iterator<String> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (this.h == 3 || LJIIIIZZ()) {
                            break;
                        }
                        try {
                            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(next);
                        } catch (ClassNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.su.tas.wid6", "gpro3cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                            ALogger.e("BDLog", O.C("ClassNotFoundException: ", e.getMessage()));
                            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
                        }
                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                            final C187Q c187qLIZ = this.k.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                            if ((c187qLIZ instanceof LiveRecyclableWidget) && (layoutId = ((Widget) c187qLIZ).getLayoutId()) > 0) {
                                try {
                                    this.l.inflate(layoutId, this.f4748m, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.187S
                                        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                        public final /* synthetic */ void onCancel(int i) {
                                            AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                                        }

                                        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                        public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                                            Object obj = c187qLIZ;
                                            ((Widget) obj).contentView = view;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(obj.getClass().getSimpleName());
                                            sb.append(" | PRE inflate: ");
                                            sb.append(view);
                                            ALogger.i("BDLog", StringBuilderCache.release(sb));
                                        }
                                    });
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.su.tas.wid6", "pu", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("BDLog", c187qLIZ.getClass().getSimpleName().concat(" PRE inflate failed"));
                                }
                            }
                        }
                    }
                    return Boolean.TRUE;
                }
            });
            if (C1408490meC.LIZ.getValue().booleanValue()) {
                C2273021DrF.LIZIZ(new AbstractC2272821Dqv<Boolean>() { // from class: X.0oVl
                    public static final String[] k = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "audioeffect", "byteaudio", "gaia_lib", "effect"};
                    public static final String[] l = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "IESSaliency", "audioeffect", "byteaudio", "gaia_lib", "effect"};
                    public CallbackRunnable _d_p;

                    @Override // X.AbstractC2272821Dqv
                    public final int LJII() {
                        return 3;
                    }

                    @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                    public final int getPriority() {
                        return 0;
                    }

                    @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                    public final int getTaskType() {
                        return 1;
                    }

                    @Override // X.InterfaceRunnableC2272951Dr8
                    public final void onRelease() {
                        ALogger.i("BDLog", "AssetsManagerAsyncPreloadTask onRelease");
                    }

                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007c -> B:42:0x007f). Please report as a decompilation issue!!! */
                    @Override // X.AbstractRunnableC2272891Dr2
                    public final Object LJFF() {
                        boolean z;
                        boolean z2;
                        if (((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap() != null) {
                            Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.getService(ISummerService.class)).getStrategyMap();
                            if (strategyMap.get("assets_manager_preload") != null) {
                                Boolean bool = Boolean.FALSE;
                                if (bool.equals(strategyMap.get("assets_manager_preload"))) {
                                    ALogger.i("BDLog", "assets_manager_preload is false");
                                    return bool;
                                }
                            }
                        }
                        boolean z3 = false;
                        if (ServiceManager.getService(IAcceleratedService.class) == null) {
                            ALogger.i("BDLog", "AssetsManagerAsyncPreloadTask summerService is null");
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            ALogger.e("BDLog", "AssetsManagerAsyncPreloadTask init failed");
                            return Boolean.FALSE;
                        }
                        try {
                            EffectSDKUtils.getSdkVersion();
                            z2 = true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass14", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            z2 = false;
                        }
                        if (!z2) {
                            try {
                                if (LiveFlavorUtils.isDouyinOnly) {
                                    LJIIIZ(1, l);
                                } else if (!LiveFlavorUtils.isDylite) {
                                    LJIIIZ(2, k);
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.li.su.tas.ass14", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            try {
                                EffectSDKUtils.getSdkVersion();
                                z3 = true;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.a.li.su.tas.ass14", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (z3) {
                                ALogger.d("BEFViewLogger", "try load effect so success");
                            } else {
                                ALogger.d("BEFViewLogger", "try load effect so fail");
                            }
                        }
                        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
                        if (C1455320nrj.LIZ() != null) {
                            C1455320nrj.LIZ().LIZIZ();
                        }
                        return Boolean.TRUE;
                    }

                    public final void LJIIIZ(int i, String[] strArr) {
                        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                        for (String str : strArr) {
                            try {
                                String hostPackageName = iHostPlugin.getHostPackageName();
                                if (LIVE_OPT_LOAD_LIVECORE_SO.INSTANCE.getValue().booleanValue()) {
                                    iHostPlugin.loadLibraryV2(i, C1621630sBy.LJI(), hostPackageName, str, C1480140oVl.class.getClassLoader());
                                } else {
                                    iHostPlugin.loadLibrary(i, C1621630sBy.LJI(), hostPackageName, str, C1480140oVl.class.getClassLoader());
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass14", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                });
            }
            C2273021DrF.LIZIZ(new AbstractC2272821Dqv<Boolean>() { // from class: X.0Azp
                public CallbackRunnable _d_p;
                public final String k = "AssetsAsyncPreloadTask";
                public final C273030AgE l = LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue();

                /* renamed from: m, reason: collision with root package name */
                public final Integer[] f1368m;
                public final Integer[] n;

                @Override // X.AbstractC2272821Dqv
                public final int LJII() {
                    return 4;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getPriority() {
                    return 0;
                }

                @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
                public final int getTaskType() {
                    return 1;
                }

                @Override // X.InterfaceRunnableC2272951Dr8
                public final void onRelease() {
                }

                @Override // X.AbstractRunnableC2272891Dr2
                public final Object LJFF() {
                    Boolean bool;
                    Map<String, Boolean> strategyMap = ((ISummerService) ServiceManager.LJIIJ(ISummerService.class)).getStrategyMap();
                    Object objCreateFailure = null;
                    if (strategyMap != null) {
                        bool = strategyMap.get("assets_preload");
                    } else {
                        bool = null;
                    }
                    if (bool != null && !bool.booleanValue()) {
                        ALogger.i("BDLog", "assets_preload is false");
                        return Boolean.FALSE;
                    }
                    if (!C273460Agv.LIZ.getValue().booleanValue()) {
                        ALogger.i(this.k, "assets no preload");
                        return Boolean.FALSE;
                    }
                    if (ServiceManager.getService(IAcceleratedService.class) == null) {
                        ALogger.i(this.k, "AssetsManagerAsyncPreloadTask summerService is null");
                        return Boolean.FALSE;
                    }
                    ALogger.i(this.k, "assets start preload");
                    Resources resources = C1606010rmm.LIZIZ.appContext().context().getResources();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (resources != null) {
                        try {
                            Integer[] numArr = this.f1368m;
                            int length = numArr.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    int iIntValue = numArr[i].intValue();
                                    if (this.h == 3 || LJIIIIZZ()) {
                                        break;
                                    }
                                    if (iIntValue > 0) {
                                        resources.getLayout(iIntValue);
                                    }
                                    i++;
                                } else {
                                    for (Integer num : this.n) {
                                        int iIntValue2 = num.intValue();
                                        if (this.h == 3 || LJIIIIZZ()) {
                                            break;
                                        }
                                        if (iIntValue2 > 0) {
                                            Drawable drawable = resources.getDrawable(iIntValue2);
                                            if (this.l.LIZ()) {
                                                JatoOptDrawableCache.addDrawableCache(iIntValue2, drawable);
                                            }
                                        }
                                    }
                                }
                            }
                            objCreateFailure = resources;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.su.tas.ass27", "oact", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        String str = this.k;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("assets preload error:");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogger.i(str, StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                    ALogger.e(this.k, "assets preload time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return Boolean.TRUE;
                }

                {
                    Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3e2a);
                    this.f1368m = new Integer[]{numValueOf, Integer.valueOf(R.layout.__res_0x7f0d37b0), Integer.valueOf(R.layout.__res_0x7f0d3e0b), Integer.valueOf(R.layout.__res_0x7f0d4198), Integer.valueOf(R.layout.__res_0x7f0d4164), Integer.valueOf(R.layout.__res_0x7f0d4290), Integer.valueOf(R.layout.__res_0x7f0d42f9), Integer.valueOf(R.layout.__res_0x7f0d42f7), Integer.valueOf(R.layout.__res_0x7f0d42f5), Integer.valueOf(R.layout.__res_0x7f0d3ed9), Integer.valueOf(R.layout.__res_0x7f0d3ea0), Integer.valueOf(R.layout.__res_0x7f0d4163), Integer.valueOf(R.layout.__res_0x7f0d3ea1), Integer.valueOf(R.layout.__res_0x7f0d3ed8), Integer.valueOf(R.layout.__res_0x7f0d3e23), Integer.valueOf(R.layout.__res_0x7f0d420f), Integer.valueOf(R.layout.__res_0x7f0d37f6), Integer.valueOf(R.layout.__res_0x7f0d3bd4), Integer.valueOf(R.layout.__res_0x7f0d37f5), Integer.valueOf(R.layout.__res_0x7f0d3bd0), Integer.valueOf(R.layout.__res_0x7f0d4296), numValueOf, Integer.valueOf(R.layout.__res_0x7f0d41b2), Integer.valueOf(R.layout.__res_0x7f0d42fe), Integer.valueOf(R.layout.__res_0x7f0d42ef), Integer.valueOf(R.layout.__res_0x7f0d41b7), Integer.valueOf(R.layout.__res_0x7f0d3c18), Integer.valueOf(R.layout.__res_0x7f0d41b4), Integer.valueOf(R.layout.__res_0x7f0d41b5), Integer.valueOf(R.layout.__res_0x7f0d42ec), Integer.valueOf(R.layout.__res_0x7f0d42ed), Integer.valueOf(R.layout.__res_0x7f0d3ed1), Integer.valueOf(R.layout.__res_0x7f0d42f6), Integer.valueOf(R.layout.__res_0x7f0d3ed3), Integer.valueOf(R.layout.__res_0x7f0d4306)};
                    this.n = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f086a0f), Integer.valueOf(R.drawable.__res_0x7f086bd4), Integer.valueOf(R.drawable.__res_0x7f086a72), Integer.valueOf(R.drawable.__res_0x7f08717e), Integer.valueOf(R.drawable.__res_0x7f08694f), Integer.valueOf(R.drawable.__res_0x7f0864f3), Integer.valueOf(R.drawable.__res_0x7f086308), Integer.valueOf(R.drawable.__res_0x7f086941), Integer.valueOf(R.drawable.__res_0x7f086a7e), Integer.valueOf(R.drawable.__res_0x7f0868d6), Integer.valueOf(R.drawable.__res_0x7f0868d7), Integer.valueOf(R.drawable.__res_0x7f086d28), Integer.valueOf(R.drawable.__res_0x7f086a1f), Integer.valueOf(R.drawable.__res_0x7f0867c8), Integer.valueOf(R.drawable.__res_0x7f086a0f), Integer.valueOf(R.drawable.__res_0x7f086a77), Integer.valueOf(R.drawable.__res_0x7f087242), Integer.valueOf(R.drawable.__res_0x7f086b38), Integer.valueOf(R.drawable.__res_0x7f0864f3), Integer.valueOf(R.drawable.__res_0x7f08637b), Integer.valueOf(R.drawable.__res_0x7f08696c), Integer.valueOf(R.drawable.__res_0x7f086c48)};
                }
            });
            if (C04OL.LIZ && C04OL.LIZJ) {
                C04OL.LJI = C2273021DrF.LIZIZ(new C2272861Dqz(5, AFLambdaS328S0000000_30.get$arr$(466)));
            }
            if (C04OL.LIZ && C04OL.LIZLLL) {
                C04OL.LJII = C2273021DrF.LIZIZ(new C2272861Dqz(6, AFLambdaS299S0000000_3.get$arr$(339)));
            }
            if (C04OL.LIZ && C04OL.LJ) {
                C04OL.LJIIIIZZ = C2273021DrF.LIZIZ(new C2272861Dqz(7, AFLambdaS299S0000000_3.get$arr$(341)));
            }
            if (C04OL.LIZ && C04OL.LJFF) {
                C04OL.LJIIIZ = C2273021DrF.LIZIZ(new C2272861Dqz(8, AFLambdaS299S0000000_3.get$arr$(343)));
            }
        }
        final C2272921Dr5 c2272921Dr5 = this.summer;
        c2272921Dr5.getClass();
        C1646610sqG c1646610sqG = C1646610sqG.LIZ;
        if (c1646610sqG.getValue().LIZ && TTLiveService.getLiveService() != null) {
            ALogger.i("BDLog", "summer trigger");
            long j = c1646610sqG.getValue().LIZIZ;
            if (j > 0 && j > 0) {
                TransmitHandler transmitHandler = c2272921Dr5.LJ;
                Runnable runnable = new Runnable() { // from class: X.1DrC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2272921Dr5.LIZIZ();
                    }
                };
                long j2 = c1646610sqG.getValue().LIZIZ;
                if (j2 <= 0) {
                    j2 = 0;
                }
                transmitHandler.postDelayed(runnable, j2);
            } else {
                c2272921Dr5.LIZIZ();
            }
            TransmitHandler transmitHandler2 = c2272921Dr5.LJ;
            Runnable runnable2 = new Runnable() { // from class: X.1Dr4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2272921Dr5 c2272921Dr52 = c2272921Dr5;
                    c2272921Dr52.getClass();
                    ALogger.i("BDLog", "summer triggerNormalPriorityTasks");
                    Iterator<Integer> it = c2272921Dr52.LIZLLL.iterator();
                    while (it.hasNext()) {
                        c2272921Dr52.LIZ(it.next().intValue());
                    }
                }
            };
            long j3 = c1646610sqG.getValue().LIZJ;
            if (j3 <= 0) {
                j3 = 60000;
            }
            transmitHandler2.postDelayed(runnable2, j3);
        }
        this.preloadMark = true;
    }

    public final <R> int attachToHost(C04MQ registry, AbstractRunnableC2272891Dr2<R> provider) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return attachTaskInternal(registry, provider);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachToRoom(String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C2273031DrG globalLiveLifecycle = getGlobalLiveLifecycle(2);
        C2272841Dqx c2272841Dqx = new C2272841Dqx(action);
        if (str != null) {
            c2272841Dqx.g = str;
        }
        return attachTaskInternal(globalLiveLifecycle, c2272841Dqx);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <T> T lookup(Class<T> clazz, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = (T) lookup(clazz);
        if (t2 == null) {
            return action.invoke();
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> int attachTaskInternal(X.C04MQ r7, X.AbstractRunnableC2272891Dr2<R> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "registry"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r8.LIZ(r7)
            int r2 = r8.LIZJ()
            android.util.SparseArray<X.1Dr2<?>> r0 = r6.tasks
            r0.put(r2, r8)
            boolean r0 = r7 instanceof X.C2273031DrG
            if (r0 == 0) goto La2
            r0 = r7
            X.1DrG r0 = (X.C2273031DrG) r0
            int r0 = r0.LIZ
            r4 = 1
            if (r0 != r4) goto L92
            boolean r0 = r6.preloadMark
            if (r0 == 0) goto L2e
            boolean r0 = r8 instanceof X.C2272861Dqz
            if (r0 == 0) goto L2d
            X.C21694619ob.LIZ(r8)
        L2d:
            return r2
        L2e:
            boolean r0 = r8 instanceof X.AbstractC2272821Dqv
            if (r0 == 0) goto L2d
            X.1Dr5 r3 = r6.summer
            r0 = r8
            X.1Dqv r0 = (X.AbstractC2272821Dqv) r0
            int r5 = r0.LJII()
            X.1Dr8 r8 = (X.InterfaceRunnableC2272951Dr8) r8
            com.ss.android.ugc.effectmanager.common.ConcurrentHashSet<java.lang.Integer> r1 = r3.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L55
            r8.cancelTask()
            com.ss.android.ugc.effectmanager.common.ConcurrentHashSet<java.lang.Integer> r1 = r3.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.remove(r0)
        L55:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "summer register task : "
            r1.append(r0)
            java.lang.String r0 = r8.toString()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BDLog"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            int r0 = r8.getPriority()
            if (r0 != 0) goto L89
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Integer> r1 = r3.LIZJ
        L76:
            if (r1 == 0) goto L2d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.addIfAbsent(r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, X.1Dr8> r1 = r3.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.put(r0, r8)
            return r2
        L89:
            int r0 = r8.getPriority()
            if (r0 != r4) goto L2d
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Integer> r1 = r3.LIZLLL
            goto L76
        L92:
            r0 = r7
            X.1DrG r0 = (X.C2273031DrG) r0
            int r1 = r0.LIZ
            r0 = 2
            if (r1 != r0) goto La2
            boolean r0 = r6.launchMark
            if (r0 == 0) goto L2d
            X.C21694619ob.LIZ(r8)
            return r2
        La2:
            boolean r0 = r7.LIZ()
            if (r0 == 0) goto L2d
            X.C21694619ob.LIZ(r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.summer.AcceleratedService.attachTaskInternal(X.04MQ, X.1Dr2):int");
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <T> T lookup(int i, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        AbstractRunnableC2272891Dr2<?> abstractRunnableC2272891Dr2Lookup = lookup(i);
        if (abstractRunnableC2272891Dr2Lookup == null || !abstractRunnableC2272891Dr2Lookup.LIZIZ(clazz)) {
            return null;
        }
        return (T) abstractRunnableC2272891Dr2Lookup.LIZLLL();
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachToRoom(int i, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C2273031DrG globalLiveLifecycle = getGlobalLiveLifecycle(2);
        C2272851Dqy c2272851Dqy = new C2272851Dqy(i, action);
        if (str != null) {
            c2272851Dqy.g = str;
        }
        return attachTaskInternal(globalLiveLifecycle, c2272851Dqy);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <T> T lookup(int i, Class<T> clazz, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = (T) lookup(i, clazz);
        if (t2 == null) {
            return action.invoke();
        }
        return t2;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachTask(C1120604Jt registry, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        C2272841Dqx c2272841Dqx = new C2272841Dqx(action);
        if (str != null) {
            c2272841Dqx.g = str;
        }
        return attachTaskInternal(registry, c2272841Dqx);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachTask(int i, C1120604Jt registry, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        C2272851Dqy c2272851Dqy = new C2272851Dqy(i, action);
        if (str != null) {
            c2272851Dqy.g = str;
        }
        return attachTaskInternal(registry, c2272851Dqy);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachToHost(int i, int i2, int i3, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return attachTaskInternal(getGlobalLiveLifecycle(1), new C2272831Dqw(i, i2, i3, action));
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachToRoom(int i, String str, Function0<? extends R> action, Function1<? super R, Unit> recovery) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        C2273031DrG globalLiveLifecycle = getGlobalLiveLifecycle(2);
        C2272871Dr0 c2272871Dr0 = new C2272871Dr0(i, action, recovery);
        if (str != null) {
            c2272871Dr0.g = str;
        }
        return attachTaskInternal(globalLiveLifecycle, c2272871Dr0);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public int attachToRoom(int i, Context context, int i2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2273031DrG globalLiveLifecycle = getGlobalLiveLifecycle(2);
        C2272881Dr1 c2272881Dr1 = new C2272881Dr1(i, context, i2);
        if (str != null) {
            c2272881Dr1.g = str;
        }
        return attachTaskInternal(globalLiveLifecycle, c2272881Dr1);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachToHost(int i, int i2, int i3, int i4, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return attachTaskInternal(getGlobalLiveLifecycle(1), new C2272861Dqz(i, i2, i3, i4, action));
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <R> int attachTask(int i, C1120604Jt registry, String str, Function0<? extends R> action, Function1<? super R, Unit> recovery) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        C2272871Dr0 c2272871Dr0 = new C2272871Dr0(i, action, recovery);
        if (str != null) {
            c2272871Dr0.g = str;
        }
        return attachTaskInternal(registry, c2272871Dr0);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public <T extends View> View lookup(int i, Class<T> clazz, Context context, ViewGroup viewGroup, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(context, "context");
        View view = (View) lookup(i, clazz);
        if (view == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i2, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return view;
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public int attachTask(int i, C1120604Jt registry, Context context, int i2, String str) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(context, "context");
        C2272881Dr1 c2272881Dr1 = new C2272881Dr1(i, context, i2);
        if (str != null) {
            c2272881Dr1.g = str;
        }
        return attachTaskInternal(registry, c2272881Dr1);
    }
}
