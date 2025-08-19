package com.bytedance.ies.ugc.statisticlogger;

import X.AbstractC1633080sUR;
import X.C21685019n3;
import Y.AObjectS136S0000000_45;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.Irrelevant;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.legoImp.task.main_miniapp.ConfigLaunchRegister;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class DeviceidManager {
    public static final DeviceidManager INSTANCE = new DeviceidManager();
    public static final C21685019n3 deviceInfoUpdateListener;
    public static final AbstractC1633080sUR<Boolean> loadLocalResultSubject;
    public static final AbstractC1633080sUR<Boolean> remoteConfigUpdateResultSubject;
    public static final AbstractC1633080sUR<Irrelevant> remoteRegisterInfoChanged;
    public static final AbstractC1633080sUR<String> sourceDeviceIdSubject;
    public static final AbstractC1633080sUR<String> sourceInstallIdSubject;

    public final void tryAwaitDeviceInfoInit() {
        AppLog.tryWaitDeviceInit();
    }

    public final JSONObject getDeviceInfoJson() {
        return AppLog.getHeaderCopy();
    }

    public final int getHttpMonitorPort() {
        return AppLog.getHttpMonitorPort();
    }

    public final String tryGetClientId() {
        return AppLog.getClientId();
    }

    public final String tryGetInstallId() {
        return AppLog.getInstallId();
    }

    public final void config$statisticlogger_release() {
        publishDid$statisticlogger_release();
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(deviceInfoUpdateListener);
    }

    public final Observable<Boolean> getLoadLocalResultOb() {
        Observable<Boolean> observableShare = loadLocalResultSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Boolean> getRemoteConfigUpdateResultOb() {
        Observable<Boolean> observableShare = remoteConfigUpdateResultSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Irrelevant> getRemoteRegisterInfoChangedOb() {
        Observable<Irrelevant> observableShare = remoteRegisterInfoChanged.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final String tryGetDeviceId() {
        String serverDeviceId = AppLog.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    public final Map<String, String> tryGetSSIDs() {
        HashMap map = new HashMap();
        AppLog.getSSIDs(map);
        return map;
    }

    public final void uploadDeviceActive() {
        TeaAgent.activeUser(AppContextManager.INSTANCE.getApplicationContext());
    }

    public final Observable<String> getDiviceIdChangedOb() {
        Observable<String> observableDistinctUntilChanged = sourceDeviceIdSubject.share().distinctUntilChanged();
        final AObjectS136S0000000_45 aObjectS136S0000000_45 = new AObjectS136S0000000_45(0);
        Observable<String> observableFilter = observableDistinctUntilChanged.filter(new Predicate() { // from class: X.19n4
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return DeviceidManager.getDiviceIdChangedOb$lambda$7(aObjectS136S0000000_45, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    public final Observable<String> getInstallIdChangedOb() {
        Observable<String> observableDistinctUntilChanged = sourceInstallIdSubject.share().distinctUntilChanged();
        final AObjectS136S0000000_45 aObjectS136S0000000_45 = new AObjectS136S0000000_45(3);
        Observable<String> observableFilter = observableDistinctUntilChanged.filter(new Predicate() { // from class: X.19n7
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return DeviceidManager.getInstallIdChangedOb$lambda$5(aObjectS136S0000000_45, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    public final void publishDid$statisticlogger_release() {
        String strTryGetDeviceId = tryGetDeviceId();
        if (strTryGetDeviceId != null) {
            ConfigLaunchRegister.ObserverProvider.LIZLLL().LIZ();
            sourceDeviceIdSubject.onNext(strTryGetDeviceId);
        }
        String strTryGetInstallId = tryGetInstallId();
        if (strTryGetInstallId != null) {
            sourceInstallIdSubject.onNext(strTryGetInstallId);
        }
    }

    public final Single<String> getValidDeviceIdAsync() {
        Observable<String> observableShare = sourceDeviceIdSubject.share();
        final AObjectS136S0000000_45 aObjectS136S0000000_45 = new AObjectS136S0000000_45(1);
        Single<String> singleFirst = observableShare.filter(new Predicate() { // from class: X.19n5
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return DeviceidManager.getValidDeviceIdAsync$lambda$1(aObjectS136S0000000_45, obj);
            }
        }).first("");
        Intrinsics.checkNotNullExpressionValue(singleFirst, "first(...)");
        return singleFirst;
    }

    public final Single<String> getValidInstallIdAsync() {
        Observable<String> observableShare = sourceInstallIdSubject.share();
        final AObjectS136S0000000_45 aObjectS136S0000000_45 = new AObjectS136S0000000_45(2);
        Single<String> singleFirst = observableShare.filter(new Predicate() { // from class: X.19n6
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return DeviceidManager.getValidInstallIdAsync$lambda$3(aObjectS136S0000000_45, obj);
            }
        }).first("");
        Intrinsics.checkNotNullExpressionValue(singleFirst, "first(...)");
        return singleFirst;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.19n3] */
    static {
        AbstractC1633080sUR serialized = BehaviorSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        sourceDeviceIdSubject = serialized;
        AbstractC1633080sUR serialized2 = BehaviorSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized2, "toSerialized(...)");
        sourceInstallIdSubject = serialized2;
        AbstractC1633080sUR serialized3 = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized3, "toSerialized(...)");
        loadLocalResultSubject = serialized3;
        AbstractC1633080sUR serialized4 = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized4, "toSerialized(...)");
        remoteConfigUpdateResultSubject = serialized4;
        AbstractC1633080sUR serialized5 = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized5, "toSerialized(...)");
        remoteRegisterInfoChanged = serialized5;
        deviceInfoUpdateListener = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.19n3
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDidLoadLocally(boolean z) {
                DeviceidManager.loadLocalResultSubject.onNext(Boolean.valueOf(z));
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                DeviceidManager.INSTANCE.publishDid$statisticlogger_release();
                DeviceidManager.remoteRegisterInfoChanged.onNext(Irrelevant.INSTANCE);
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onRemoteConfigUpdate(boolean z, boolean z2) {
                DeviceidManager.remoteConfigUpdateResultSubject.onNext(Boolean.valueOf(z));
            }
        };
    }

    public static final boolean getDiviceIdChangedOb$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !TextUtils.isEmpty(it);
    }

    public static final boolean getInstallIdChangedOb$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !TextUtils.isEmpty(it);
    }

    public static final boolean getValidDeviceIdAsync$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !TextUtils.isEmpty(it);
    }

    public static final boolean getValidInstallIdAsync$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !TextUtils.isEmpty(it);
    }

    public static final boolean getDiviceIdChangedOb$lambda$7(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((Boolean) function1.invoke(p0)).booleanValue();
    }

    public static final boolean getInstallIdChangedOb$lambda$5(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((Boolean) function1.invoke(p0)).booleanValue();
    }

    public static final boolean getValidDeviceIdAsync$lambda$1(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((Boolean) function1.invoke(p0)).booleanValue();
    }

    public static final boolean getValidInstallIdAsync$lambda$3(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((Boolean) function1.invoke(p0)).booleanValue();
    }
}
