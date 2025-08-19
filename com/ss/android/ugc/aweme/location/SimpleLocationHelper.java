package com.ss.android.ugc.aweme.location;

import O.O;
import X.C0L2B;
import X.C1014360cOV;
import X.C15MX;
import X.C1A08;
import X.C1A09;
import X.C1A0C;
import X.C1A0F;
import X.C1A0G;
import X.C1A0H;
import X.C1A0I;
import X.C21761819zR;
import X.InterfaceC20234313ze;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.LocationNotification;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.init.BDLocationAgent;
import com.bytedance.bdlocation.init.BDLocationHelper;
import com.bytedance.bdlocation.network.model.PlaceInfo;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.permission.PermissionCheckResultKeeper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.ALambdaS929S0100000_45;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class SimpleLocationHelper implements C1A0G {
    public static final Companion Companion = new Companion();
    public static final Lazy<SimpleLocationHelper> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS343S0000000_45.get$arr$(11));
    public Context context;
    public volatile boolean isSettingsInit;
    public C1A0C locationImplCache;
    public C1A09 mLocationCompat;
    public C1A0I mockedGpsProvider;
    public final List<Pair<Cert, SubmitListener>> sumbitListenerCache = new ArrayList();

    @JvmStatic
    public static final String getLightLocationInfoBeforeInit(long j, String str, boolean z, int i, int i2) {
        return Companion.getLightLocationInfoBeforeInit(j, str, z, i, i2);
    }

    @JvmStatic
    public static final String[] getPermissions() {
        return Companion.getPermissions();
    }

    @JvmStatic
    public static final boolean isLocationEnabled() {
        return Companion.isLocationEnabled();
    }

    @JvmStatic
    public static final boolean isLocationEnabled(Context context) {
        return Companion.isLocationEnabled(context);
    }

    @JvmStatic
    public static final boolean isLocationEnabledAllowCache() {
        return Companion.isLocationEnabledAllowCache();
    }

    @JvmStatic
    public static final boolean isLocationPermissionsGranted() {
        return Companion.isLocationPermissionsGranted();
    }

    @JvmStatic
    public static final boolean isLocationPermissionsGranted(Context context) {
        return Companion.isLocationPermissionsGranted(context);
    }

    @JvmStatic
    public static final boolean isLocationPermissionsGrantedAllowCache() {
        return Companion.isLocationPermissionsGrantedAllowCache();
    }

    @JvmStatic
    public static final boolean isLocationServiceEnabled() {
        return Companion.isLocationServiceEnabled();
    }

    @JvmStatic
    public static final boolean isLocationServiceEnabledWithException() {
        return Companion.isLocationServiceEnabledWithException();
    }

    @JvmStatic
    public static final void requestLightLocationUpdateBeforeInit(Context context, long j, boolean z, boolean z2, long j2) {
        Companion.requestLightLocationUpdateBeforeInit(context, j, z, z2, j2);
    }

    @Deprecated(message = "请使用requestLocationPermissionWithCertification")
    @JvmStatic
    public static final void requestLocationPermissions(Activity activity, C0L2B c0l2b) {
        Companion.requestLocationPermissions(activity, c0l2b);
    }

    @Deprecated(message = "请使用requestLocationPermissionWithCertification")
    @JvmStatic
    public static final void requestLocationPermissionsLimited(Activity activity, C0L2B c0l2b) {
        Companion.requestLocationPermissionsLimited(activity, c0l2b);
    }

    public final boolean isSettingsInit() {
        return this.isSettingsInit;
    }

    public static final class Companion {
        @JvmStatic
        public final String[] getPermissions() {
            return C1A08.LIZ();
        }

        public final SimpleLocationHelper getINSTANCE() {
            return SimpleLocationHelper.INSTANCE$delegate.getValue();
        }

        @JvmStatic
        public final boolean isLocationEnabled() {
            return isLocationEnabled(getINSTANCE().context);
        }

        @JvmStatic
        public final boolean isLocationPermissionsGranted() {
            return C1A08.LIZLLL(getINSTANCE().context);
        }

        @JvmStatic
        public final boolean isLocationServiceEnabled() {
            return C1A08.LJ(getINSTANCE().context, Boolean.FALSE);
        }

        @JvmStatic
        public final boolean isLocationServiceEnabledWithException() {
            return C1A08.LJ(getINSTANCE().context, null);
        }

        @JvmStatic
        public final boolean isLocationEnabledAllowCache() {
            Context context = getINSTANCE().context;
            if (!C1A08.LJ(context, Boolean.FALSE) || context == null) {
                return false;
            }
            AtomicBoolean atomicBoolean = PermissionCheckResultKeeper.LIZ;
            if (!PermissionCheckResultKeeper.LIZ(context, C1A08.LIZ())) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final boolean isLocationPermissionsGrantedAllowCache() {
            Context context = getINSTANCE().context;
            if (context != null) {
                AtomicBoolean atomicBoolean = PermissionCheckResultKeeper.LIZ;
                return PermissionCheckResultKeeper.LIZ(context, C1A08.LIZ());
            }
            return false;
        }

        public final String weakEnsureLocationInitialized() {
            boolean z;
            Lazy lazy = LocationSupportPassiveInit.LIZ;
            if (!((Boolean) LocationSupportPassiveInit.LIZ.getValue()).booleanValue()) {
                return "aweme_not_enable";
            }
            if (BDLocationAgent.isInit()) {
                return "aweme_already_inited";
            }
            try {
                boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNull(serviceManager);
                Object service = serviceManager.getService(ILocationInitService.class);
                Intrinsics.checkNotNull(service);
                ILocationInitService iLocationInitService = (ILocationInitService) service;
                if (!zAreEqual) {
                    z = true;
                } else {
                    z = false;
                }
                String strLIZ = iLocationInitService.LIZ(z);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "passiveInitLocation(...)");
                return strLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.sim29", "weakEnsureLocationInitialized", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return O.C("aweme_error: ", th.getMessage());
            }
        }

        @JvmStatic
        public final boolean isLocationEnabled(Context context) {
            return C1A08.LIZIZ(context);
        }

        @JvmStatic
        public final boolean isLocationPermissionsGranted(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C1A08.LIZLLL(context);
        }

        @Deprecated(message = "请使用requestLocationPermissionWithCertification")
        @JvmStatic
        public final void requestLocationPermissionsLimited(Activity activity, final C0L2B c0l2b) {
            if (activity != null) {
                AwemePermissionUtils.LIZLLL(activity, C1A08.LIZ(), new C0L2B() { // from class: X.14QU
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        C0L2B c0l2b2 = c0l2b;
                        if (c0l2b2 != null) {
                            c0l2b2.onPermissionDenied();
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        C0L2B c0l2b2 = c0l2b;
                        if (c0l2b2 != null) {
                            c0l2b2.onPermissionGranted();
                        }
                    }
                });
            }
        }

        @Deprecated(message = "请使用requestLocationPermissionWithCertification")
        @JvmStatic
        public final void requestLocationPermissions(Activity activity, final C0L2B c0l2b) {
            if (activity != null) {
                AwemePermissionUtils.LIZJ(activity, 65282, C1A08.LIZ(), new C0L2B() { // from class: X.14QT
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        C0L2B c0l2b2 = c0l2b;
                        if (c0l2b2 != null) {
                            c0l2b2.onPermissionDenied();
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        C0L2B c0l2b2 = c0l2b;
                        if (c0l2b2 != null) {
                            c0l2b2.onPermissionGranted();
                        }
                    }
                });
            }
        }

        @JvmStatic
        public final String getLightLocationInfoBeforeInit(long j, String lightLocationType, boolean z, int i, int i2) {
            Intrinsics.checkNotNullParameter(lightLocationType, "lightLocationType");
            try {
                return BDLocationAgent.getLightLocationInfoBeforeInit(Lego.INSTANCE.isColdBoot(), j, lightLocationType, z, i, i2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.sim29", "gligloc1ibein", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }

        @JvmStatic
        public final void requestLightLocationUpdateBeforeInit(Context context, long j, boolean z, boolean z2, long j2) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                BDLocationAgent.requestLightLocationUpdateBeforeInit(context, Lego.INSTANCE.isColdBoot(), j, z, z2, j2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.sim29", "religloc1ubein", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final boolean shouldRequestLocation() {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 == null || (c1a0c = c1a09.LIZIZ) == null || !c1a0c.LJI()) {
            return false;
        }
        return true;
    }

    public final void stopContiLocation() {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
            c1a0c.LJII();
        }
    }

    public final void stopScanTask() {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
            c1a0c.stopScanTask();
        }
    }

    @Override // X.C1A0G
    public void onInitFinished() {
        for (Pair<Cert, SubmitListener> pair : this.sumbitListenerCache) {
            addSubmitNotification(pair.getFirst(), pair.getSecond());
        }
        this.sumbitListenerCache.clear();
    }

    public final void initMockedGpsProvider(C1A0I c1a0i) {
        this.mockedGpsProvider = c1a0i;
    }

    public final void addLightLocationSubmitNotification(SubmitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationAgent.addLightLocationSubmitNotification(listener.LIZIZ);
    }

    public final void removeLightLocationSubmitNotification(SubmitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationAgent.removeLightLocationSubmitNotification(listener.LIZIZ);
    }

    public final void removeSubmitNotification(SubmitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationHelper.removeSubmitNotification(listener.LIZ);
    }

    public final void startScanTask(Cert cert) {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
            c1a0c.LJIIIZ(cert);
        }
    }

    public final LocationResult getLocationFromCache(Cert cert) {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && C1A08.LIZIZ(c1a09.LIZ) && (c1a0c = c1a09.LIZIZ) != null) {
            return c1a0c.LJIIJJI(cert);
        }
        return null;
    }

    public final LocationResult getLocationFromCacheAllowCheckPermissionFromCache(Cert cert) {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null) {
            Context context = c1a09.LIZ;
            if (C1A08.LJ(context, Boolean.FALSE) && context != null) {
                AtomicBoolean atomicBoolean = PermissionCheckResultKeeper.LIZ;
                if (PermissionCheckResultKeeper.LIZ(context, C1A08.LIZ()) && (c1a0c = c1a09.LIZIZ) != null) {
                    return c1a0c.LJIIJJI(cert);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void switchLocationMode(final boolean z) {
        C1A0C c1a0c;
        if (((Boolean) PoiLocationSynchronizedOpt2.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Task.callInBackground(new Callable() { // from class: X.1A0E
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Unit unit;
                    SimpleLocationHelper.Companion.weakEnsureLocationInitialized();
                    SimpleLocationHelper simpleLocationHelper = this.a;
                    boolean z2 = z;
                    synchronized (simpleLocationHelper) {
                        C1A09 c1a09 = simpleLocationHelper.mLocationCompat;
                        if (c1a09 != null) {
                            C1A0C c1a0c2 = c1a09.LIZIZ;
                            if (c1a0c2 != null) {
                                c1a0c2.LJFF(z2);
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                    }
                    return unit;
                }
            });
            return;
        }
        Companion.weakEnsureLocationInitialized();
        synchronized (this) {
            C1A09 c1a09 = this.mLocationCompat;
            if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
                c1a0c.LJFF(z);
            }
        }
    }

    public final void addSubmitNotification(Cert cert, SubmitListener listener) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationHelper.addSubmitNotification(cert, listener.LIZ);
    }

    public final void contiLocation(LocationCallback locationCallback, Cert cert) {
        Intrinsics.checkNotNullParameter(locationCallback, "locationCallback");
        contiLocation(cert, Boolean.FALSE, locationCallback);
    }

    public final void tryToLocate(Cert cert, LocationCallback locationCallback) {
        tryToLocate(cert, Boolean.FALSE, locationCallback, null);
    }

    public final void getLightLocation(Cert cert, boolean z) {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
            c1a0c.LJIIIIZZ(cert, z);
        }
    }

    public final LocationResult getLocationFromCache(Cert cert, boolean z) {
        C1A0C c1a0c;
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && C1A08.LIZIZ(c1a09.LIZ) && (c1a0c = c1a09.LIZIZ) != null) {
            return c1a0c.LJ(cert, z);
        }
        return null;
    }

    public final void initSettings(Context context, C1A0C c1a0c) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.locationImplCache = c1a0c;
        C1A09 c1a09 = new C1A09(context);
        this.mLocationCompat = c1a09;
        c1a09.LIZIZ = c1a0c;
        this.isSettingsInit = true;
    }

    public final void registeNotificationListener(Cert cert, final InterfaceC20234313ze interfaceC20234313ze) {
        Companion.weakEnsureLocationInitialized();
        if (interfaceC20234313ze != null) {
            LocationNotification locationNotification = new LocationNotification() { // from class: X.1A03
                @Override // com.bytedance.bdlocation.callback.LocationNotification
                public final void onLocationChanged(BDLocation bDLocation) {
                    if (bDLocation != null) {
                        interfaceC20234313ze.LIZ(C16E8.LIZ(bDLocation));
                    }
                }
            };
            BDLocationAgent.addNotification(locationNotification, cert);
            C21761819zR.LJIIIZ.put(interfaceC20234313ze, locationNotification);
        }
    }

    public final void removeNotificationListerner(InterfaceC20234313ze listener, int i) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Companion.weakEnsureLocationInitialized();
        Map<InterfaceC20234313ze, LocationNotification> map = C21761819zR.LJIIIZ;
        LocationNotification locationNotification = (LocationNotification) ((LinkedHashMap) map).get(listener);
        if (locationNotification != null) {
            BDLocationAgent.removeNotification(locationNotification, i);
            map.remove(listener);
        }
    }

    public final void addSubmitNotificationBeforeInit(Cert cert, SubmitListener listener) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1A0C c1a0c = this.locationImplCache;
        if (c1a0c == null) {
            this.sumbitListenerCache.add(new Pair<>(cert, listener));
            return;
        }
        synchronized (c1a0c) {
            if (!c1a0c.LIZJ()) {
                this.sumbitListenerCache.add(new Pair<>(cert, listener));
            } else {
                addSubmitNotification(cert, listener);
            }
        }
    }

    public final void getLocationFromCache(Cert cert, LocationCallback callback) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 == null) {
            callback.onLocationError(C15MX.LIZ(AwemeLocationError.UNKNOWN, "SimpleLocationHelper.mLocationCompat is null"));
            return;
        }
        if (!C1A08.LIZIZ(c1a09.LIZ)) {
            if (!C1A08.LIZLLL(c1a09.LIZ)) {
                callback.onLocationError(C15MX.LIZ(AwemeLocationError.LOCATION_PERMISSION_DISABLED, null));
                return;
            } else if (!C1A08.LJ(c1a09.LIZ, Boolean.FALSE)) {
                callback.onLocationError(C15MX.LIZ(AwemeLocationError.LOCATION_SERVICE_DISABLED, null));
                return;
            } else {
                callback.onLocationError(C15MX.LIZ(AwemeLocationError.UNKNOWN, null));
                return;
            }
        }
        C1A0C c1a0c = c1a09.LIZIZ;
        if (c1a0c == null) {
            callback.onLocationError(C15MX.LIZ(AwemeLocationError.UNKNOWN, "LocationCompat.impl is null"));
        } else {
            c1a0c.LIZLLL(cert, callback);
        }
    }

    public final void tryToLocate(Cert cert, LocationCallback locationCallback, C1014360cOV c1014360cOV) {
        tryToLocate(cert, Boolean.FALSE, locationCallback, c1014360cOV);
    }

    public final void requestLocationPermissionWithCertification(Activity activity, Cert cert, final C0L2B c0l2b) {
        if (activity != null && cert != null) {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
            ezPermissionRequestBuilderWith.permissions(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.14QS
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    PermissionCheckResultKeeper.LIZIZ.set(new C14P5(0));
                    if (z) {
                        C0L2B c0l2b2 = c0l2b;
                        if (c0l2b2 != null) {
                            c0l2b2.onPermissionGranted();
                            return;
                        }
                        return;
                    }
                    C0L2B c0l2b3 = c0l2b;
                    if (c0l2b3 == null) {
                        return;
                    }
                    c0l2b3.onPermissionDenied();
                }
            });
        }
    }

    public final void contiLocation(final Cert cert, final Boolean bool, final LocationCallback locationCallback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(locationCallback, "locationCallback");
        if (((Boolean) PoiLocationSynchronizedOpt2.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (!C1A08.LIZIZ(ApplicationHolder.getApplication())) {
                locationCallback.onLocationError(new LocationException("101", null, "无定位权限", null));
                return;
            } else {
                Task.callInBackground(new Callable() { // from class: X.1A0D
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Unit unit;
                        boolean zBooleanValue2;
                        SimpleLocationHelper.Companion.weakEnsureLocationInitialized();
                        SimpleLocationHelper simpleLocationHelper = this.a;
                        LocationCallback locationCallback2 = locationCallback;
                        Cert cert2 = cert;
                        Boolean bool2 = bool;
                        synchronized (simpleLocationHelper) {
                            C1A09 c1a09 = simpleLocationHelper.mLocationCompat;
                            if (c1a09 != null) {
                                if (bool2 == null) {
                                    zBooleanValue2 = false;
                                } else {
                                    zBooleanValue2 = bool2.booleanValue();
                                }
                                c1a09.LIZ(cert2, locationCallback2, zBooleanValue2);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                        }
                        return unit;
                    }
                });
                return;
            }
        }
        Companion.weakEnsureLocationInitialized();
        synchronized (this) {
            C1A09 c1a09 = this.mLocationCompat;
            if (c1a09 != null) {
                if (bool == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                c1a09.LIZ(cert, locationCallback, zBooleanValue);
            }
        }
    }

    public final void startShakeUpload(Cert cert, String busiName, JSONObject jSONObject, C1A0H callback) {
        C1A0C c1a0c;
        Intrinsics.checkNotNullParameter(busiName, "busiName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Companion.weakEnsureLocationInitialized();
        C1A09 c1a09 = this.mLocationCompat;
        if (c1a09 != null && (c1a0c = c1a09.LIZIZ) != null) {
            c1a0c.LIZ(cert, busiName, jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doLocation(com.bytedance.bpea.basics.Cert r5, java.lang.Boolean r6, com.ss.android.ugc.aweme.location.LocationCallback r7, X.C1014360cOV r8) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            r0.weakEnsureLocationInitialized()
            monitor-enter(r4)
            if (r5 == 0) goto Le
            java.lang.String r3 = r5.certToken()     // Catch: java.lang.Throwable -> L38
            if (r3 != 0) goto L10
        Le:
            java.lang.String r3 = "undefined"
        L10:
            if (r8 != 0) goto L17
            X.0cOV r8 = new X.0cOV     // Catch: java.lang.Throwable -> L38
            r8.<init>()     // Catch: java.lang.Throwable -> L38
        L17:
            X.0iZE r0 = X.C1251650iZE.LIZ     // Catch: java.lang.Throwable -> L38
            r0.LIZJ(r3)     // Catch: java.lang.Throwable -> L38
            X.1A09 r2 = r4.mLocationCompat     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L31
            if (r6 == 0) goto L23
            goto L25
        L23:
            r1 = 0
            goto L29
        L25:
            boolean r1 = r6.booleanValue()     // Catch: java.lang.Throwable -> L38
        L29:
            X.0iZK r0 = new X.0iZK     // Catch: java.lang.Throwable -> L38
            r0.<init>(r3, r7)     // Catch: java.lang.Throwable -> L38
            r2.LIZIZ(r5, r1, r0, r8)     // Catch: java.lang.Throwable -> L38
        L31:
            com.ss.android.ugc.aweme.location.locate.ColdBootLocateManager r0 = com.ss.android.ugc.aweme.location.locate.ColdBootLocateManager.LIZ     // Catch: java.lang.Throwable -> L38
            r0.LIZIZ(r3)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)
            return
        L38:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.location.SimpleLocationHelper.doLocation(com.bytedance.bpea.basics.Cert, java.lang.Boolean, com.ss.android.ugc.aweme.location.LocationCallback, X.0cOV):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryToLocate(final com.bytedance.bpea.basics.Cert r7, final java.lang.Boolean r8, final com.ss.android.ugc.aweme.location.LocationCallback r9, final X.C1014360cOV r10) {
        /*
            r6 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.location.PoiLocationSynchronizedOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = r10
            if (r0 == 0) goto L51
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            android.app.Application r2 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            if (r3 == 0) goto L3e
            boolean r1 = r3.LIZLLL
            r0 = 1
            if (r1 != r0) goto L3e
        L28:
            boolean r0 = X.C1A08.LIZJ(r2, r0)
            if (r0 != 0) goto L40
            if (r9 == 0) goto L3d
            com.ss.android.ugc.aweme.location.LocationException r3 = new com.ss.android.ugc.aweme.location.LocationException
            java.lang.String r2 = "101"
            r1 = 0
            java.lang.String r0 = "无定位权限"
            r3.<init>(r2, r1, r0, r1)
            r9.onLocationError(r3)
        L3d:
            return
        L3e:
            r0 = 0
            goto L28
        L40:
            long r4 = android.os.SystemClock.uptimeMillis()
            X.0cOU r2 = new X.0cOU
            r2.<init>()
            bolts.Task.callInBackground(r2)
            return
        L4d:
            r6.doLocation(r7, r8, r9, r3)
            return
        L51:
            r6.doLocation(r7, r8, r9, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.location.SimpleLocationHelper.tryToLocate(com.bytedance.bpea.basics.Cert, java.lang.Boolean, com.ss.android.ugc.aweme.location.LocationCallback, X.0cOV):void");
    }

    public final Disposable getGeoLatLng(final double d, final double d2, final int i, C1A0F c1a0f, final Cert cert) {
        return Observable.create(new ObservableOnSubscribe() { // from class: X.16E9
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<LocationResult> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String strCertToken = null;
                try {
                    double d3 = d;
                    double d4 = d2;
                    int i2 = i;
                    Cert cert2 = cert;
                    if (cert2 != null) {
                        strCertToken = cert2.certToken();
                    }
                    BdGisResult bdGisResult = BDLocationAgent.getBdGisResult(d3, d4, i2, strCertToken);
                    if (bdGisResult != null && bdGisResult.location != null) {
                        LocationResult locationResult = new LocationResult();
                        PlaceInfo placeInfo = bdGisResult.location.country;
                        if (placeInfo != null) {
                            locationResult.setCountry(placeInfo.name);
                        }
                        PlaceInfo[] placeInfoArr = bdGisResult.location.subdivisions;
                        if (placeInfoArr != null && placeInfoArr.length != 0) {
                            locationResult.setProvince(placeInfoArr[0].name);
                        }
                        PlaceInfo placeInfo2 = bdGisResult.location.city;
                        if (placeInfo2 != null) {
                            locationResult.setCity(placeInfo2.name);
                            locationResult.setCityCode(bdGisResult.location.city.localID);
                        }
                        PlaceInfo placeInfo3 = bdGisResult.location.district;
                        if (placeInfo3 != null) {
                            locationResult.setDistrict(placeInfo3.name);
                            locationResult.setAdCode(bdGisResult.location.district.localID);
                        }
                        emitter.onNext(locationResult);
                        return;
                    }
                } catch (BDLocationException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.SimpleLocationHelper$getGeoLatLng$1", "sub1", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                }
                emitter.onError(new IllegalStateException("geocode return null."));
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS929S0100000_45(c1a0f, 2), 95), new AConsumerS116S0100000_29((Function1) new ALambdaS929S0100000_45(c1a0f, 3), 95));
    }
}
