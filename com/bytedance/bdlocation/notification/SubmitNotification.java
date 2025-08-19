package com.bytedance.bdlocation.notification;

import com.bytedance.bdlocation.callback.LightLocationSubmitNotification;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public class SubmitNotification {
    public static volatile SubmitNotification mInstance;
    public List<LightLocationSubmitNotification> mLightSubmitNotifications = new CopyOnWriteArrayList();

    public List<LightLocationSubmitNotification> getLightLocationSubmitNotification() {
        return this.mLightSubmitNotifications;
    }

    public static SubmitNotification getInstance() {
        if (mInstance == null) {
            synchronized (SubmitNotification.class) {
                if (mInstance == null) {
                    mInstance = new SubmitNotification();
                }
            }
        }
        return mInstance;
    }

    public void executeLightLocationSubmitNotification() {
        if (this.mLightSubmitNotifications.size() == 0) {
            return;
        }
        for (LightLocationSubmitNotification lightLocationSubmitNotification : this.mLightSubmitNotifications) {
            Logger.i("LightLocationSubmitNotification#onSubmitListener");
            lightLocationSubmitNotification.onSubmitListener();
        }
    }

    public void addLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        try {
            this.mLightSubmitNotifications.add(lightLocationSubmitNotification);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.no.SubmitNotification", "addLightLocationSubmitNotification", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            Logger.i("add IndexOutOfBoundsException");
        }
    }

    public void removeLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        try {
            this.mLightSubmitNotifications.remove(lightLocationSubmitNotification);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.no.SubmitNotification", "removeLightLocationSubmitNotification", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            Logger.i(" remove IndexOutOfBoundsException");
        }
    }
}
