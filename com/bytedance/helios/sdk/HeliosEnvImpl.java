package com.bytedance.helios.sdk;

import X.AbstractC1247490iSW;
import X.C1245740iPh;
import X.C1247080iRr;
import X.C1247150iRy;
import X.C1247190iS2;
import X.C1247590iSg;
import X.C1247770iSy;
import X.C1247800iT1;
import X.C1247810iT2;
import X.C1247860iT7;
import X.C1247950iTG;
import X.C1248010iTM;
import X.C1248150iTa;
import X.C1248390iTy;
import X.C1248400iTz;
import X.C1248410iU0;
import X.C548201y9;
import X.HandlerThreadC1247410iSO;
import X.HandlerThreadC435700Gw1;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1245790iPm;
import X.InterfaceC1246480iQt;
import X.InterfaceC1246620iR7;
import X.InterfaceC1247830iT4;
import X.InterfaceC1247880iT9;
import X.InterfaceC1248060iTR;
import X.InterfaceC1248070iTS;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248100iTV;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import X.InterfaceC2034907rM;
import X.InterfaceC447901hy;
import Y.ARunnableS160S0200000_27;
import Y.ARunnableS363S0100000_27;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedArraySet;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.config.RuleInfo;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.anchor.CustomAnchorMonitor;
import com.bytedance.helios.sdk.anchor.FloatingViewMonitor;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class HeliosEnvImpl extends C1245740iPh implements InterfaceC1248070iTS {
    public static final String[] LJJIIJZLJL = {"com.bytedance.helios.sdk.ApiMonitorService", "com.bytedance.helios.sdk.appops.AppOpsService", "com.bytedance.helios.binder.impl.BinderService", "com.bytedance.helios.nativeaudio.NativeAudioService"};
    public static final String[] LJJIIZ = {"com.bytedance.helios.consumer.DefaultConsumerComponent", "com.bytedance.helios.tools.skyeye.SkyEyeComponent", "com.bytedance.helios.cache.CacheComponent", "com.bytedance.helios.network.NetworkComponent"};
    public static final HeliosEnvImpl LJJIIZI = new HeliosEnvImpl();
    public InterfaceC1247880iT9 LIZIZ;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public volatile boolean LJIIIIZZ;
    public long LJIIIZ;
    public Application LJIIJ;
    public AbstractC1247490iSW LJIIJJI;
    public RenamedArrayMap LJIILJJIL;
    public RenamedArrayMap LJIILL;
    public InterfaceC1247830iT4 LJJIIJ;
    public String LIZJ = "";
    public int LIZLLL = -1;
    public C1248410iU0 LJIIL = new C1248410iU0();
    public final List<CheckPoint> LJIILIIL = new LinkedList();
    public final RenamedArraySet LJIILLIIL = new RenamedArraySet();
    public InterfaceC1237510iCQ LJIIZILJ = null;
    public InterfaceC1248130iTY LJIJ = null;
    public InterfaceC1248080iTT LJIJI = null;
    public InterfaceC1248140iTZ LJIJJ = null;
    public InterfaceC1246620iR7 LJIJJLI = null;
    public InterfaceC1248590iUI LJIL = null;
    public InterfaceC1246480iQt LJJ = null;
    public final C1248150iTa LJJI = new Object() { // from class: X.0iTa
    };
    public InterfaceC1245790iPm LJJIFFI = null;
    public final RenamedArraySet LJJII = new RenamedArraySet();
    public final RenamedArraySet LJJIII = new RenamedArraySet();

    public static HeliosEnvImpl get() {
        return LJJIIZI;
    }

    @Override // X.C1245740iPh
    public final void LJIIIIZZ() {
        Set<InterfaceC2034907rM> set = C1247080iRr.LIZ;
        HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.07rN
            public CallbackRunnable _d_p;
            public final /* synthetic */ InterfaceC2034907rM a = new InterfaceC2034907rM() { // from class: X.07rL
                @Override // X.InterfaceC2034907rM
                public final void LIZ(Map<String, Object> map) {
                    System.currentTimeMillis();
                    IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
                    Intrinsics.checkNotNull(map);
                    iComplianceBusinessServiceBusinessService.reportApiEvent(map);
                    System.currentTimeMillis();
                }
            };

            @Override // java.lang.Runnable
            public final void run() {
                Set<InterfaceC2034907rM> set2 = C1247080iRr.LIZ;
                C1247080iRr.LIZ.add(this.a);
            }
        });
    }

    public final String LJIILLIIL() {
        InterfaceC1247880iT9 interfaceC1247880iT9 = this.LIZIZ;
        if (interfaceC1247880iT9 == null) {
            return "";
        }
        interfaceC1247880iT9.LIZJ();
        return "";
    }

    @Override // X.C1245740iPh
    public final boolean LJFF() {
        if (!this.LJ) {
            if (this.LJII && this.LJIIL.LJIILJJIL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.C1245740iPh
    public final boolean LJI() {
        if (!this.LJFF && !this.LJIIL.LJJII().contains(this.LIZJ)) {
            return false;
        }
        return true;
    }

    @Override // X.C1245740iPh
    public final void LJIILJJIL() {
        if (this.LJIIJJI != null) {
            HandlerThreadC1247410iSO.LJ().post(new ARunnableS363S0100000_27(this, 3));
        }
    }

    public static class CheckPoint {
        public final String message;
        public final String name;
        public final long timestamp;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CheckPoint(name=");
            sb.append(this.name);
            sb.append(", message=");
            sb.append(this.message);
            sb.append(", timestamp=");
            sb.append(this.timestamp);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public CheckPoint(String str, String str2) {
            this(str, str2, System.currentTimeMillis());
        }

        public CheckPoint(String str, String str2, long j) {
            this.name = str;
            this.message = str2;
            this.timestamp = j;
        }
    }

    public final synchronized void LJIILL() {
        if (!this.LJI && this.LJII) {
            this.LJI = true;
            C1247190iS2.LIZ = true;
            C1247190iS2.LIZIZ = LJI();
            C1247770iSy.LJ("Helios-Common-Env", "checkAllCommonEnvReady");
            HandlerThreadC1247410iSO.LJ().post(new ARunnableS363S0100000_27(this, 4));
            HandlerThreadC435700Gw1.LJ().postDelayed(new ARunnableS363S0100000_27(this, 5), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    @Override // X.C1245740iPh
    public final void LJIIL(InterfaceC1245790iPm interfaceC1245790iPm) {
        this.LJJIFFI = interfaceC1245790iPm;
    }

    @Override // X.C1245740iPh
    public final void LJIIJ(ApiStatisticsEventHandler apiStatisticsEventHandler) {
        C1248390iTy.LIZIZ.LIZIZ(apiStatisticsEventHandler, false);
    }

    @Override // X.C1245740iPh
    public final void LJIILIIL(InterfaceC447901hy interfaceC447901hy) {
        List<InterfaceC447901hy> list = C1247800iT1.LIZIZ;
        if (!list.contains(interfaceC447901hy)) {
            list.add(interfaceC447901hy);
        } else {
            list.remove(interfaceC447901hy);
        }
    }

    public final boolean LJIIZILJ(int i) {
        return this.LJIILLIIL.contains(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        HandlerThreadC1247410iSO.LJ().post(new ARunnableS160S0200000_27(this, c1248410iU0, 2));
    }

    @Override // X.C1245740iPh
    public final void setAppLog(InterfaceC1248590iUI interfaceC1248590iUI) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAppLog ");
        sb.append(interfaceC1248590iUI);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIL = interfaceC1248590iUI;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setAppLog(interfaceC1248590iUI);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setAppLog(interfaceC1248590iUI);
        }
    }

    @Override // X.C1245740iPh
    public final void setEventMonitor(InterfaceC1248130iTY interfaceC1248130iTY) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEventMonitor ");
        sb.append(interfaceC1248130iTY);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIJ = interfaceC1248130iTY;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setEventMonitor(interfaceC1248130iTY);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setEventMonitor(interfaceC1248130iTY);
        }
    }

    @Override // X.C1245740iPh
    public final void setExceptionMonitor(InterfaceC1248080iTT interfaceC1248080iTT) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExceptionMonitor ");
        sb.append(interfaceC1248080iTT);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIJI = interfaceC1248080iTT;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setExceptionMonitor(interfaceC1248080iTT);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setExceptionMonitor(interfaceC1248080iTT);
        }
    }

    @Override // X.C1245740iPh
    public final void setLogger(InterfaceC1237510iCQ interfaceC1237510iCQ) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLogger ");
        sb.append(interfaceC1237510iCQ);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIIZILJ = interfaceC1237510iCQ;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setLogger(interfaceC1237510iCQ);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setLogger(interfaceC1237510iCQ);
        }
    }

    @Override // X.C1245740iPh
    public final void setRuleEngine(InterfaceC1246620iR7 interfaceC1246620iR7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRuleEngine ");
        sb.append(interfaceC1246620iR7);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIJJLI = interfaceC1246620iR7;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setRuleEngine(interfaceC1246620iR7);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setRuleEngine(interfaceC1246620iR7);
        }
    }

    @Override // X.C1245740iPh
    public final void setStore(InterfaceC1248140iTZ interfaceC1248140iTZ) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStore: ");
        sb.append(interfaceC1248140iTZ);
        C1247770iSy.LJ("HeliosEnv", StringBuilderCache.release(sb));
        this.LJIJJ = interfaceC1248140iTZ;
        Iterator it = this.LJJIII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1247830iT4) it.next()).setStore(interfaceC1248140iTZ);
        }
        Iterator it2 = this.LJJII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1247830iT4) it2.next()).setStore(interfaceC1248140iTZ);
        }
    }

    @Override // X.C1245740iPh
    public final void LJIIIZ(String str, InterfaceC1248060iTR... interfaceC1248060iTRArr) {
        boolean z = C1247800iT1.LIZ;
        C1247800iT1.LIZJ.put("rule_engine", ArraysKt___ArraysJvmKt.asList(interfaceC1248060iTRArr));
    }

    @Override // X.C1245740iPh
    public final void LJIIJJI(String str, boolean z) {
        Iterator<T> it = C1248010iTM.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1248100iTV) it.next()).LIZJ(str, z);
        }
    }

    @Override // X.C1245740iPh
    public final void LJ(InterfaceC1247880iT9 interfaceC1247880iT9, InterfaceC1246480iQt interfaceC1246480iQt) throws Throwable {
        HandlerThreadC1247410iSO handlerThreadC1247410iSO;
        String str;
        long longVersionCode;
        if (this.LJIIIIZZ) {
            return;
        }
        boolean z = true;
        this.LJIIIIZZ = true;
        this.LJJ = interfaceC1246480iQt;
        Application context = interfaceC1247880iT9.getContext();
        this.LJIIJ = context;
        if ((context.getApplicationInfo().flags & 2) == 0) {
            z = false;
        }
        this.LJFF = z;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
            } else {
                longVersionCode = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
            this.LJIIIZ = longVersionCode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.sd.hel4", "inappi", "java/lang/Exception", ProfileManager.VERSION);
            C1248400iTz.LIZ(e);
        }
        this.LIZJ = interfaceC1247880iT9.getChannel();
        this.LIZLLL = interfaceC1247880iT9.getAppId();
        this.LJ = interfaceC1247880iT9.LIZ();
        this.LIZIZ = interfaceC1247880iT9;
        HandlerThreadC1247410iSO.LJ().post(new ARunnableS160S0200000_27(this, interfaceC1247880iT9.getSettings(), 1));
        interfaceC1247880iT9.LIZIZ();
        List<C1247860iT7> list = C1247810iT2.LJI;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        RenamedArrayMap renamedArrayMap2 = new RenamedArrayMap();
        for (C1247860iT7 c1247860iT7 : list) {
            renamedArrayMap.put(c1247860iT7.LIZ, c1247860iT7);
            ArrayList arrayList = new ArrayList(c1247860iT7.LIZLLL);
            arrayList.addAll(c1247860iT7.LIZIZ);
            String str2 = c1247860iT7.LIZ;
            if (c1247860iT7.LIZJ) {
                str = "auto";
            } else {
                str = "manual";
            }
            renamedArrayMap2.put(c1247860iT7.LIZ, new RuleInfo(str2, str, arrayList, new ArrayList()));
        }
        this.LJIILJJIL = renamedArrayMap;
        this.LJIILL = renamedArrayMap2;
        C1247590iSg c1247590iSg = C1247590iSg.LIZ;
        HandlerThreadC1247410iSO handlerThreadC1247410iSO2 = HandlerThreadC1247410iSO.b;
        synchronized (HandlerThreadC1247410iSO.class) {
            HandlerThreadC1247410iSO.ensureThreadLocked();
            handlerThreadC1247410iSO = HandlerThreadC1247410iSO.b;
        }
        handlerThreadC1247410iSO.setUncaughtExceptionHandler(c1247590iSg);
        HandlerThreadC435700Gw1.LIZLLL().setUncaughtExceptionHandler(c1247590iSg);
        C548201y9.LIZ().post(new ARunnableS363S0100000_27(this, 2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFirstStart:");
        sb.append(this.LJ);
        sb.append(",version:");
        sb.append(this.LJIIL.LJJIIJ());
        HandlerThreadC1247410iSO.LJ().post(new ARunnableS160S0200000_27(this, new CheckPoint("helios init", StringBuilderCache.release(sb)), 0));
    }

    @Override // X.C1245740iPh
    public final void LJII(String str, String str2, boolean z) {
        Map<String, C1247150iRy> map;
        if (z) {
            CustomAnchorMonitor.LJII(str, str2);
            return;
        }
        CustomAnchorMonitor customAnchorMonitor = CustomAnchorMonitor.LJ;
        if (!CustomAnchorMonitor.LJFF() || ArraysKt___ArraysKt.contains(CustomAnchorMonitor.LIZJ(), str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopUsing: ");
        sb.append(2);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
        if (!customAnchorMonitor.LJ() || (map = CustomAnchorMonitor.LIZIZ.get(2)) == null) {
            return;
        }
        final C1247150iRy c1247150iRy = map.get(str);
        if (c1247150iRy == null) {
            c1247150iRy = new C1247150iRy(str);
        }
        synchronized (c1247150iRy) {
            c1247150iRy.LJ = str2;
            c1247150iRy.LJI = System.currentTimeMillis();
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            c1247150iRy.LIZJ = c1247950iTG.LIZLLL;
        }
        CustomAnchorMonitor.LIZ();
        if (CustomAnchorMonitor.LIZIZ(2) > 0) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("detectDelay: ");
        sb2.append(2);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb2));
        TransmitHandler transmitHandler = CustomAnchorMonitor.LIZ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        TransmitHandler transmitHandler2 = CustomAnchorMonitor.LIZ;
        if (transmitHandler2 == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0iS4
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 2;

            @Override // java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler3 = CustomAnchorMonitor.LIZ;
                C1247150iRy c1247150iRy2 = c1247150iRy;
                int i = this.b;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("detecting: ");
                sb3.append(i);
                sb3.append(", ");
                sb3.append(c1247150iRy2);
                C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb3));
                synchronized (c1247150iRy2) {
                    Map<String, C1247150iRy> map2 = CustomAnchorMonitor.LIZIZ.get(Integer.valueOf(i));
                    if (map2 != null) {
                        map2.remove(c1247150iRy2.LIZ);
                    }
                    C1247950iTG c1247950iTG2 = C1247950iTG.LJIILIIL;
                    Intrinsics.checkExpressionValueIsNotNull(c1247950iTG2, "LifecycleMonitor.get()");
                    String str3 = c1247950iTG2.LIZLLL;
                    if (CustomAnchorMonitor.LIZIZ(i) == 0 && Intrinsics.areEqual(str3, c1247150iRy2.LIZJ)) {
                        List<PrivacyEventLegacy> list = CustomAnchorMonitor.LIZJ.get(Integer.valueOf(i));
                        if (list != null) {
                            synchronized (list) {
                                boolean z2 = !list.isEmpty();
                                if (i == 2 && (!FloatingViewMonitor.INSTANCE.getAllEvents().isEmpty())) {
                                    C1247770iSy.LJ("CustomAnchor", "detecting skip: floating view");
                                    return;
                                }
                                if (z2) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("detected: ");
                                    sb4.append(i);
                                    sb4.append(", ");
                                    sb4.append((PrivacyEventLegacy) CollectionsKt___CollectionsKt.last((List) list));
                                    C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb4));
                                    CustomAnchorMonitor.LJI(c1247150iRy2, i, (PrivacyEventLegacy) CollectionsKt___CollectionsKt.last((List) list));
                                    list.clear();
                                } else {
                                    C1247770iSy.LJ("CustomAnchor", "detecting success: no resource found");
                                }
                            }
                        }
                    } else {
                        C1247770iSy.LJ("CustomAnchor", "detecting skip: top page or reference count");
                    }
                }
            }
        };
        HeliosEnvImpl heliosEnvImpl = get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        transmitHandler2.postDelayed(runnable, heliosEnvImpl.LJIIL.LJIIL().LIZ());
    }
}
