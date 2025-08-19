package com.bytedance.ies.android.rifle;

import X.C0KZV;
import X.C1256240igd;
import X.C1256270igg;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1540970q5s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.OnUpdateListener;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class Rifle {
    public static final Companion Companion = new Companion();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(NitaOptAB.OPEN_ALL));
    public static Function0<Unit> rifleLazyInitCallback = AFLambdaS329S0000000_31.get$arr$(128);
    public IRifleService rifleService = createRileService();

    @JvmStatic
    public static final RifleBuilder getInitializer() {
        return Companion.getInitializer();
    }

    public static final Rifle getInstance() {
        return Companion.getInstance();
    }

    @JvmStatic
    public static final Function0<Unit> getLazyInitCallback() {
        return Companion.getLazyInitCallback();
    }

    public static final Function0<Unit> getRifleLazyInitCallback() {
        return rifleLazyInitCallback;
    }

    @JvmStatic
    public static final void setLazyInitCallback(Function0<Unit> function0) {
        Companion.setLazyInitCallback(function0);
    }

    public static final void setRifleLazyInitCallback(Function0<Unit> function0) {
        rifleLazyInitCallback = function0;
    }

    @JvmStatic
    public static final RifleLoaderBuilder with(String str, ILoadContainerStrategy iLoadContainerStrategy) {
        return Companion.with(str, iLoadContainerStrategy);
    }

    public static final class Companion {
        public static final /* synthetic */ KProperty[] $$delegatedProperties;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "instance", "getInstance()Lcom/bytedance/ies/android/rifle/Rifle;");
            Reflection.property1(propertyReference1Impl);
            $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        }

        @JvmStatic
        public static /* synthetic */ void instance$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void rifleLazyInitCallback$annotations() {
        }

        public final Rifle getInstance() {
            Lazy lazy = Rifle.instance$delegate;
            KProperty[] kPropertyArr = $$delegatedProperties;
            return (Rifle) lazy.getValue();
        }

        public final Function0<Unit> getRifleLazyInitCallback() {
            return Rifle.rifleLazyInitCallback;
        }

        @JvmStatic
        public final RifleBuilder getInitializer() {
            return new RifleBuilder();
        }

        @JvmStatic
        public final Function0<Unit> getLazyInitCallback() {
            return getRifleLazyInitCallback();
        }

        @JvmStatic
        public final void setLazyInitCallback(Function0<Unit> function0) {
            setRifleLazyInitCallback(function0);
        }

        public final void setRifleLazyInitCallback(Function0<Unit> function0) {
            Rifle.rifleLazyInitCallback = function0;
        }

        @JvmStatic
        public final RifleLoaderBuilder with(String str, ILoadContainerStrategy iLoadContainerStrategy) {
            return new RifleLoaderBuilder(str, iLoadContainerStrategy);
        }
    }

    public final IRifleService getRifleService() {
        return this.rifleService;
    }

    public final void initAsync() {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.initAsync();
        }
    }

    private final IRifleService createRileService() {
        C0KZV.LIZ("Rifle");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.rifle.RifleService");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                C0KZV.LIZ("Rifle");
                try {
                    Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                    Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                    constructor.setAccessible(true);
                    Object objNewInstance = constructor.newInstance(new Object[0]);
                    if (objNewInstance != null) {
                        return (IRifleService) objNewInstance;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.IRifleService");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.Rifle", "createRileService", "java/lang/Throwable", ProfileManager.VERSION);
                    C0KZV.LIZIZ("Rifle");
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.Rifle", "createRileService", "java/lang/Throwable", ProfileManager.VERSION);
            C0KZV.LIZIZ("Rifle");
            return null;
        }
    }

    public final IRifleContainerHandler load$rifle_api_release(RifleLoaderBuilder rifleLoaderBuilder) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            return iRifleService.load(rifleLoaderBuilder);
        }
        return null;
    }

    public final void init$rifle_api_release(RifleBuilder rifleBuilder) {
        C1256270igg.LIZJ.getClass();
        C1256240igd c1256240igd = C1256270igg.LIZIZ;
        KProperty[] kPropertyArr = C1256270igg.LIZ;
        synchronized (c1256240igd) {
            c1256240igd.a = rifleBuilder;
            c1256240igd.b = true;
        }
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.init(rifleBuilder);
        }
    }

    public final void dispatchEvent(EventType eventType, InterfaceC1513470pNW interfaceC1513470pNW) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.dispatchEvent(eventType, interfaceC1513470pNW);
        }
    }

    public final void registerBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.registerBridgeEventObserver(eventType, interfaceC1515020pQ1);
        }
    }

    public final void unRegisterBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.unRegisterBridgeEventObserver(eventType, interfaceC1515020pQ1);
        }
    }

    public final void preload(List<String> list, IResourceLoadDepend iResourceLoadDepend, OnUpdateListener onUpdateListener) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            iRifleService.preload(list, iResourceLoadDepend, onUpdateListener);
        }
    }

    public final IRiflePreRenderHandler preRender$rifle_api_release(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
        IRifleService iRifleService = this.rifleService;
        if (iRifleService != null) {
            return iRifleService.preRender(rifleLoaderBuilder, iPreRenderCallback, interfaceC1540970q5s);
        }
        return null;
    }
}
