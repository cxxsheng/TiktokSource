package com.bytedance.classroom.hostapi.foundation.base;

import X.InterfaceC21285718Bo;
import X.InterfaceC21285818Bp;
import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes14.dex */
public interface IBaseHostApp {
    int appId();

    Application application();

    String channel();

    String deviceId();

    Class<? extends FragmentActivity> getActivity(int i);

    Activity getCurrentActivity();

    Activity getTopActivity();

    boolean isAppBackground();

    boolean isBoe();

    boolean isDebug();

    void registerActivityLifecycle(InterfaceC21285818Bp interfaceC21285818Bp);

    void registerAppEnterBackgroundOb(InterfaceC21285718Bo interfaceC21285718Bo);

    void unregisterActivityLifecycle(InterfaceC21285818Bp interfaceC21285818Bp);

    void unregisterAppEnterBackgroundOb(InterfaceC21285718Bo interfaceC21285718Bo);

    long updateVersionCode();

    long versionCode();

    String versionName();
}
