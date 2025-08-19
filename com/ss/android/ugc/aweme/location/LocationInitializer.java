package com.ss.android.ugc.aweme.location;

import X.C0W7R;
import X.C1006140cBF;
import X.C1251660iZF;
import X.C16KL;
import X.C1A07;
import X.C1A0A;
import X.C21761819zR;
import X.C440290H8e;
import X.InterfaceC21688419nb;
import X.InterfaceC21765219zz;
import Y.ACallableS122S0200000_27;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.bytedance.bdlocation.client.BDLocationClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.model.exception.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import com.ss.android.ugc.aweme.location.LocationLocateAPI;
import com.ss.android.ugc.aweme.location.service.ILocationInitializer;
import com.ss.android.ugc.aweme.location.service.ILocationInitializerService;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes41.dex */
public final class LocationInitializer implements ILocationInitializer, ILocationInitializerService {
    public static final ThreadLocal<Boolean> LIZJ = new ThreadLocal<>();
    public static volatile LocationInitializer LIZLLL;
    public static volatile LocationInitializer LJ;
    public SimpleLocationHelper LIZ;
    public C21761819zR LIZIZ;

    public static LocationInitializer LIZJ() {
        if (LJ == null) {
            synchronized (LocationInitializer.class) {
                if (LJ == null) {
                    LJ = new LocationInitializer();
                }
            }
        }
        return LJ;
    }

    /* loaded from: classes21.dex */
    public class AsyncInitLocation implements LegoTask {
        public final BaseLandingPageCondition a;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            if (LandingPageClientExperimentValue.INSTANCE.getLocationOpt()) {
                return this.a;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            if (LandingPageClientExperimentValue.INSTANCE.getLocationOpt()) {
                return this.a.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValue.INSTANCE.getLocationOpt() && (getState() & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            LocationInitializer.this.LIZLLL(context);
        }

        public AsyncInitLocation() {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            LandingBaseCondition landingBaseCondition = landingPageConditions.get(1);
            Objects.requireNonNull(landingBaseCondition);
            LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(2);
            Objects.requireNonNull(landingBaseCondition2);
            LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(3);
            Objects.requireNonNull(landingBaseCondition3);
            LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(4);
            Objects.requireNonNull(landingBaseCondition4);
            LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(100);
            Objects.requireNonNull(landingBaseCondition5);
            LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(7);
            Objects.requireNonNull(landingBaseCondition6);
            LandingBaseCondition landingBaseCondition7 = landingPageConditions.get(8);
            Objects.requireNonNull(landingBaseCondition7);
            LandingBaseCondition landingBaseCondition8 = landingPageConditions.get(9);
            Objects.requireNonNull(landingBaseCondition8);
            LandingBaseCondition landingBaseCondition9 = landingPageConditions.get(10);
            Objects.requireNonNull(landingBaseCondition9);
            LandingBaseCondition landingBaseCondition10 = landingPageConditions.get(15);
            Objects.requireNonNull(landingBaseCondition10);
            this.a = new BaseLandingPageCondition(landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4, landingBaseCondition5, landingBaseCondition6, landingBaseCondition7, landingBaseCondition8, landingBaseCondition9, landingBaseCondition10);
        }
    }

    public LocationInitializer() {
    }

    public static ILocationInitializerService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationInitializerService.class, false);
        if (serviceFromMap != null) {
            return (ILocationInitializerService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.location.service.ILocationInitializer
    public final void appBackGroundSwitch(boolean z) {
        C21761819zR c21761819zR = this.LIZIZ;
        if (c21761819zR != null) {
            c21761819zR.LJIIZILJ(z);
        }
    }

    public LocationInitializer(Context context) {
        this.LIZ = SimpleLocationHelper.Companion.getINSTANCE();
        Task.callInBackground(new ACallableS122S0200000_27(context, this, 9));
    }

    public static LocationInitializer LJ(Context context) {
        ThreadLocal<Boolean> threadLocal = LIZJ;
        threadLocal.set(Boolean.TRUE);
        try {
            if (LIZLLL == null) {
                synchronized (LocationInitializer.class) {
                    if (LIZLLL == null) {
                        LIZLLL = new LocationInitializer(context.getApplicationContext());
                    }
                }
            }
            LocationInitializer locationInitializer = LIZLLL;
            threadLocal.set(Boolean.FALSE);
            return locationInitializer;
        } catch (Throwable th) {
            LIZJ.set(Boolean.FALSE);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.1A06] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.1A05] */
    public final void LIZLLL(Context context) {
        Locale currentLocale;
        if (this.LIZ == null) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay utils:");
        boolean z = false;
        sb.append(false);
        sb.append('-');
        sb.append(false);
        log.d("LocationInit", StringBuilderCache.release(sb));
        this.LIZ.initMockedGpsProvider(null);
        SimpleLocationHelper simpleLocationHelper = this.LIZ;
        if (ToolUtils.isMainProcess(context)) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoRequest) new UploadMccAndSysRegionInfoTask());
            transaction.commit();
        }
        if (this.LIZIZ == null) {
            Application application = (Application) AppContextManager.INSTANCE.getApplicationContext();
            C1A0A c1a0a = new C1A0A();
            new LocationMonitor();
            c1a0a.LIZLLL = new InterfaceC21765219zz() { // from class: X.0I7t
                @Override // X.InterfaceC21765219zz
                public final String LIZ(String str, String str2, Map map, TypedOutput typedOutput, List list) {
                    try {
                        return ((LocationLocateAPI) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str).create(LocationLocateAPI.class)).doPostJson(-1, str2, map, typedOutput, list, null, true).execute().body();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.LocationInitializer$3", "doPostJson", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                        return null;
                    }
                }

                @Override // X.InterfaceC21765219zz
                public final SsResponse LIZIZ(String str, String str2, Map map, Map map2, List list) {
                    try {
                        return ((LocationLocateAPI) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str).create(LocationLocateAPI.class)).doPost(-1, str2, map, map2, list, null, true).execute();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.LocationInitializer$3", "dopo", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                        return null;
                    }
                }
            };
            c1a0a.LJ = PoiCreateInstanceImpl.LJJJJIZL().LJJJ();
            c1a0a.LJFF = PoiCreateInstanceImpl.LJJJJIZL().LJ();
            String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith("https://")) {
                    c1a0a.LIZ = str;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("https://");
                    sb2.append(str);
                    c1a0a.LIZ = StringBuilderCache.release(sb2);
                }
            }
            new Object() { // from class: X.1A0Z
            }.getClass();
            if (SettingsManager.getInstance().getBooleanValue("location_result_follow_system_locale", false)) {
                currentLocale = LocaleBusinessUtils.getCurrentLocale();
            } else {
                currentLocale = Locale.CHINA;
            }
            c1a0a.LIZIZ = currentLocale;
            c1a0a.LIZJ = false;
            if (C0W7R.LIZIZ == null) {
                synchronized (C0W7R.class) {
                    if (C0W7R.LIZIZ == null) {
                        C0W7R.LIZIZ = new C0W7R();
                    }
                }
            }
            C0W7R.LIZIZ.getClass();
            this.LIZIZ = new C21761819zR(application, c1a0a, new C1A07() { // from class: X.1A06
            }, simpleLocationHelper, new InterfaceC21688419nb() { // from class: X.1A05
            });
            DCardServiceImpl.LJIJ().LJIIL();
        }
        if (this.LIZIZ != null) {
            try {
                boolean zLIZIZ = C440290H8e.LIZIZ(context);
                C21761819zR c21761819zR = this.LIZIZ;
                if (!zLIZIZ) {
                    z = true;
                }
                c21761819zR.LJIIZILJ(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.loc23", "geimp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ProcessLifecycleOwner.get().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1A0Y
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    switchToForeground();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    switchToBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public void switchToForeground() {
                C21761819zR c21761819zR2 = this.a.LIZIZ;
                if (c21761819zR2 != null) {
                    c21761819zR2.LJIIZILJ(false);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public void switchToBackground() {
                C21761819zR c21761819zR2 = this.a.LIZIZ;
                if (c21761819zR2 != null) {
                    BDLocationClient bDLocationClient = c21761819zR2.LJFF;
                    if (bDLocationClient != null) {
                        bDLocationClient.stopLocation();
                    }
                    this.a.LIZIZ.LJIIZILJ(true);
                }
            }
        });
        C21761819zR c21761819zR2 = this.LIZIZ;
        try {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ != null) {
                poiSettingLIZ.LJJII().intValue();
                NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
                if (cityBeanLIZ != null) {
                    "CN".equalsIgnoreCase(cityBeanLIZ.countryCode);
                }
            }
        } catch (NullValueException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.loc2.loc23", "inrevgeo1", "com/bytedance/locallife/model/exception/NullValueException", ProfileManager.VERSION);
        }
        c21761819zR2.getClass();
        simpleLocationHelper.initSettings(context, this.LIZIZ);
        EventBusWrapper.postSticky(new Object() { // from class: X.1A0R
        });
        C1251660iZF.LIZ = BootStatusMonitor.LIZIZ;
    }

    public LocationInitializer(Context context, boolean z) {
        this.LIZ = SimpleLocationHelper.Companion.getINSTANCE();
        if (z) {
            LIZLLL(context);
        } else {
            Task.callInBackground(new ACallableS122S0200000_27(context, this, 9));
        }
    }

    public static LocationInitializer LJFF(Context context, boolean z) {
        ThreadLocal<Boolean> threadLocal = LIZJ;
        threadLocal.set(Boolean.TRUE);
        try {
            if (LIZLLL == null) {
                synchronized (LocationInitializer.class) {
                    if (LIZLLL == null) {
                        LIZLLL = new LocationInitializer(context.getApplicationContext(), z);
                    }
                }
            }
            LocationInitializer locationInitializer = LIZLLL;
            threadLocal.set(Boolean.FALSE);
            return locationInitializer;
        } catch (Throwable th) {
            LIZJ.set(Boolean.FALSE);
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.location.service.ILocationInitializerService
    public final LocationInitializer LIZ(Context context, boolean z) {
        ThreadLocal<Boolean> threadLocal = LIZJ;
        threadLocal.set(Boolean.TRUE);
        try {
            if (LIZLLL == null) {
                synchronized (LocationInitializer.class) {
                    if (LIZLLL == null) {
                        LIZLLL = new LocationInitializer(context.getApplicationContext(), z);
                    }
                }
            }
            LocationInitializer locationInitializer = LIZLLL;
            threadLocal.set(Boolean.FALSE);
            return locationInitializer;
        } catch (Throwable th) {
            LIZJ.set(Boolean.FALSE);
            throw th;
        }
    }
}
