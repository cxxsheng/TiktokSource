package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info;

import Y.ACallableS434S0100000_48;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info.ECHostDeviceInfoService;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ECHostDeviceInfoService implements IECHostDeviceInfoService {
    public static final Lazy cacheTTLMillis$delegate;
    public static volatile Integer cachedFoldStatus;
    public static volatile Integer cachedFoldType;
    public static boolean cronJobStarted;
    public static final Handler handler;
    public static final Runnable updateFoldStatusCronJob;
    public static final ECHostDeviceInfoService INSTANCE = new ECHostDeviceInfoService();
    public static final Lazy enabled$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(234));

    private final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public final boolean enableCacheFoldStatus() {
        if (getCacheTTLMillis() > 0) {
            return true;
        }
        return false;
    }

    public final long getCacheTTLMillis() {
        return ((Number) cacheTTLMillis$delegate.getValue()).longValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) enabled$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
    public Boolean isFoldDevice() {
        IFoldCommonService iFoldCommonServiceLJFF;
        if (!getEnabled() || (iFoldCommonServiceLJFF = FoldCommonServiceImpl.LJFF()) == null) {
            return null;
        }
        return Boolean.valueOf(iFoldCommonServiceLJFF.isFoldDevice());
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECHostDeviceInfoService_<clinit>_handler");
        handler = transmitHandler;
        updateFoldStatusCronJob = new Runnable() { // from class: X.1Cvj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!ECHostDeviceInfoService.INSTANCE.getEnabled()) {
                    return;
                }
                Single.fromCallable(new ACallableS434S0100000_48(this, 0)).subscribeOn(Schedulers.io()).subscribe();
            }
        };
        cacheTTLMillis$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(233));
    }

    private final Integer getFoldStatusUsingCache() {
        if (cachedFoldStatus != null) {
            return cachedFoldStatus;
        }
        if (!cronJobStarted && enableCacheFoldStatus()) {
            handler.postDelayed(updateFoldStatusCronJob, getCacheTTLMillis());
            cronJobStarted = true;
        }
        IFoldCommonService iFoldCommonServiceLJFF = FoldCommonServiceImpl.LJFF();
        if (iFoldCommonServiceLJFF != null) {
            Integer numValueOf = Integer.valueOf(iFoldCommonServiceLJFF.getFoldStatus());
            cachedFoldStatus = Integer.valueOf(numValueOf.intValue());
            return numValueOf;
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
    public Integer getFoldStatus() {
        if (!getEnabled()) {
            return null;
        }
        if (isMainThread() && enableCacheFoldStatus()) {
            return getFoldStatusUsingCache();
        }
        IFoldCommonService iFoldCommonServiceLJFF = FoldCommonServiceImpl.LJFF();
        if (iFoldCommonServiceLJFF != null) {
            return Integer.valueOf(iFoldCommonServiceLJFF.getFoldStatus());
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService
    public Integer getFoldType() {
        if (!getEnabled()) {
            return null;
        }
        if (cachedFoldType != null) {
            return cachedFoldType;
        }
        IFoldCommonService iFoldCommonServiceLJFF = FoldCommonServiceImpl.LJFF();
        if (iFoldCommonServiceLJFF != null) {
            Integer numValueOf = Integer.valueOf(iFoldCommonServiceLJFF.getFoldType());
            cachedFoldType = Integer.valueOf(numValueOf.intValue());
            return numValueOf;
        }
        return 0;
    }
}
