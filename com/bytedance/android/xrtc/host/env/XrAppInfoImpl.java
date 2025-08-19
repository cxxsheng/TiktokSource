package com.bytedance.android.xrtc.host.env;

import X.InterfaceC1813140xAr;
import android.content.Context;
import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrAppInfoImpl implements IXQAppInfoApi {
    public static volatile XrAppInfoImpl LIZIZ;
    public InterfaceC1813140xAr LIZ;

    public static XrAppInfoImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (XrAppInfoImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XrAppInfoImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final InterfaceC1813140xAr LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final Context LIZIZ() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final long getVersionCode() {
        return AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final String x3() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final String LIZLLL() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final String getDeviceID() {
        String deviceId = DeviceRegisterManager.getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
        return deviceId;
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final String getUpdateVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public static IXQAppInfoApi LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQAppInfoApi.class, false);
        if (serviceFromMap != null) {
            return (IXQAppInfoApi) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi
    public final void LIZJ(InterfaceC1813140xAr proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
    }
}
