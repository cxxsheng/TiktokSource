package com.bytedance.android.livesdkapi.util;

import android.content.res.Configuration;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public interface IScreenRotateMonitor {
    void bindInteractionCallback(Function0<Boolean> function0);

    void markClickToRotate(int i);

    void markHandledRotateEvent(int i, String str);

    void markSensorToRotate(int i);

    void onActivityReqOrientationChanged(int i);

    void onConfigurationChanged(Configuration configuration);

    void release();
}
