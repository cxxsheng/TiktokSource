package com.bytedance.android.xrsdk.api.host.context;

import X.InterfaceC1827230xXa;
import android.app.Activity;
import android.app.Application;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import java.util.List;

/* loaded from: classes31.dex */
public interface IXQContextApi {
    void LIZ(INetworkStateChangeCallback iNetworkStateChangeCallback);

    void LIZIZ(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void LIZJ(InterfaceC1827230xXa interfaceC1827230xXa);

    void LIZLLL(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    Activity LJ();

    boolean LJFF();

    void LJI(INetworkStateChangeCallback iNetworkStateChangeCallback);

    void LJII(InterfaceC1827230xXa interfaceC1827230xXa);

    List<Activity> getActivityStack();

    Activity getCurrentActivity();

    boolean isAppForeground();

    void isDebugMode();

    boolean isNetworkAvailable();
}
