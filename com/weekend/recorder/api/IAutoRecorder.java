package com.weekend.recorder.api;

import X.InterfaceC2388501IVh;
import X.InterfaceC2388511IVi;
import android.app.Application;
import android.content.Context;

/* loaded from: classes50.dex */
public interface IAutoRecorder {
    boolean getWeekEndRecorderSwitch(Context context);

    void init(String str, String str2, Application application, InterfaceC2388511IVi interfaceC2388511IVi, InterfaceC2388501IVh interfaceC2388501IVh);

    void setUserEmailPrefix(String str);

    void switchEnable(Context context, boolean z);
}
