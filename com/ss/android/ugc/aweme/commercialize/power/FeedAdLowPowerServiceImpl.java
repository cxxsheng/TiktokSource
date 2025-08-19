package com.ss.android.ugc.aweme.commercialize.power;

import X.C1263970it6;
import X.C1894850zIe;
import X.C899603Wt;
import X.InterfaceC1268560j0V;
import android.os.Looper;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.block.service.IBlockCheckService;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedAdLowPowerServiceImpl implements IFeedAdLowPowerService {
    public static volatile FeedAdLowPowerServiceImpl LJII;
    public volatile int LIZLLL;
    public volatile C1263970it6 LJFF;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final ConcurrentHashMap<String, IFeedAdPowerDowngradeTask> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1894850zIe> LIZJ = new ConcurrentHashMap<>();
    public volatile int LJ = -1;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy((FeedAdLowPowerServiceImpl$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean asBoolean;
            JsonElement jsonElement;
            JsonObject jsonObject = FeedAdPowerDowngradeOpt.LIZ;
            try {
                JsonObject jsonObject2 = (JsonObject) FeedAdPowerDowngradeOpt.LIZJ.getValue();
                if (jsonObject2 != null && (jsonElement = jsonObject2.get("enable")) != null) {
                    asBoolean = jsonElement.getAsBoolean();
                } else {
                    asBoolean = false;
                }
                objCreateFailure = Boolean.valueOf(asBoolean);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pow.FeedAdPowerDowngradeOpt", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return Boolean.valueOf(((Boolean) objCreateFailure).booleanValue());
        }
    });

    public static FeedAdLowPowerServiceImpl LIZLLL() {
        if (LJII == null) {
            synchronized (FeedAdLowPowerServiceImpl.class) {
                if (LJII == null) {
                    LJII = new FeedAdLowPowerServiceImpl();
                }
            }
        }
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService
    public final void LIZIZ() {
    }

    public final void LJ() {
        if (!this.LIZ.get()) {
            init();
        }
    }

    public static IFeedAdLowPowerService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdLowPowerService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdLowPowerService) serviceFromMap;
        }
        return LIZLLL();
    }

    public final void LJI() {
        if (!((Boolean) this.LJI.getValue()).booleanValue()) {
            return;
        }
        LJ();
        final ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 131);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.callInBackground(new Callable() { // from class: X.01mx
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS883S0100000_52.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            aLambdaS883S0100000_52.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService
    public final void init() {
        if (((Boolean) this.LJI.getValue()).booleanValue() && this.LIZ.compareAndSet(false, true)) {
            IBlockCheckService iBlockCheckServiceLJI = BlockCheckServiceImpl.LJI();
            if (iBlockCheckServiceLJI != null) {
                iBlockCheckServiceLJI.LJ(new InterfaceC1268560j0V() { // from class: X.1I1O
                    @Override // X.InterfaceC1268560j0V
                    public final void LJJIL(C1263970it6 profile) {
                        Intrinsics.checkNotNullParameter(profile, "profile");
                        if (profile.LIZ == 1) {
                            this.a.LJFF = profile;
                            this.a.LJI();
                        }
                    }
                });
            }
            ServiceManager.get();
            Set<IFeedAdPowerDowngradeTask> setCom_ss_android_ugc_aweme_commercialize_power_IFeedAdPowerDowngradeTask = MonsterSingleTon.com_ss_android_ugc_aweme_commercialize_power_IFeedAdPowerDowngradeTask(false);
            if (setCom_ss_android_ugc_aweme_commercialize_power_IFeedAdPowerDowngradeTask != null) {
                for (IFeedAdPowerDowngradeTask iFeedAdPowerDowngradeTask : setCom_ss_android_ugc_aweme_commercialize_power_IFeedAdPowerDowngradeTask) {
                    String scene = iFeedAdPowerDowngradeTask.scene();
                    Intrinsics.checkNotNull(iFeedAdPowerDowngradeTask);
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    LJ();
                    this.LIZIZ.put(scene, iFeedAdPowerDowngradeTask);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService
    public final void LIZ(int i) {
        if (i < 0 || i >= 3) {
            i = 0;
        }
        this.LIZLLL = i;
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService
    public final void onThermalStatusChanged(int i) {
        if (i == -1 || i < 0 || i >= 7) {
            i = 0;
        }
        this.LJ = i;
        LJI();
    }

    public final int LJFF(String str) {
        float f;
        C899603Wt c899603WtLIZ = FeedAdPowerDowngradeOpt.LIZ(str);
        if (c899603WtLIZ == null) {
            return 0;
        }
        IFeedAdPowerDowngradeTask iFeedAdPowerDowngradeTask = this.LIZIZ.get(str);
        float fLIZ = 0.0f;
        if (iFeedAdPowerDowngradeTask != null) {
            int i = this.LIZLLL;
            int i2 = this.LJ;
            C1263970it6 c1263970it6 = this.LJFF;
            if (c1263970it6 != null) {
                f = c1263970it6.LJI;
            } else {
                f = 0.0f;
            }
            C1263970it6 c1263970it62 = this.LJFF;
            if (c1263970it62 != null) {
                fLIZ = c1263970it62.LJII;
            }
            fLIZ = iFeedAdPowerDowngradeTask.LIZ(i, i2, f, fLIZ, c899603WtLIZ);
        }
        if (fLIZ < c899603WtLIZ.LIZJ()) {
            return 0;
        }
        if (fLIZ < c899603WtLIZ.LJI()) {
            return 1;
        }
        return 2;
    }

    public final void LJII(final int i, final long j, final String str) {
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.LIZJ.put(str, c1894850zIe);
        Task.delay(j).continueWith(new Continuation() { // from class: X.1I1N
            @Override // bolts.Continuation
            public final Object then(Task task) {
                float f;
                int i2;
                if (this.a.LJFF(str) > 0 && (i2 = i) > 0) {
                    this.a.LJII(i2 - 1, j, str);
                    return Unit.INSTANCE;
                }
                IFeedAdPowerDowngradeTask iFeedAdPowerDowngradeTask = this.a.LIZIZ.get(str);
                if (iFeedAdPowerDowngradeTask != null) {
                    int i3 = this.a.LIZLLL;
                    int i4 = this.a.LJ;
                    C1263970it6 c1263970it6 = this.a.LJFF;
                    float f2 = 0.0f;
                    if (c1263970it6 != null) {
                        f = c1263970it6.LJI;
                    } else {
                        f = 0.0f;
                    }
                    C1263970it6 c1263970it62 = this.a.LJFF;
                    if (c1263970it62 != null) {
                        f2 = c1263970it62.LJII;
                    }
                    iFeedAdPowerDowngradeTask.LIZJ(0, new C960540azh(i3, i4, f, f2));
                    return Unit.INSTANCE;
                }
                return null;
            }
        }, c1894850zIe.LIZ());
    }
}
