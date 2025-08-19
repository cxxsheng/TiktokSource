package com.bytedance.squirtle.security.inlet.entry;

import X.C1236140iAD;
import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class ExportedComposeEntry {
    public static void onExportedActivityInlet(Activity activity) {
        try {
            C1236140iAD.LIZ(activity);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ent53.ExportedComposeEntry", "onExportedActivityInlet", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void onExportedServiceInlet(Service service, Intent intent) {
        try {
            C1236140iAD.LIZLLL(service);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ent53.ExportedComposeEntry", "onExportedServiceInlet", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void onExportedReceiverInlet(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        try {
            C1236140iAD.LIZJ(broadcastReceiver);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ent53.ExportedComposeEntry", "onExportedReceiverInlet", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void onExportedProviderInlet(ContentProvider contentProvider, String str, String str2, String str3) {
        try {
            C1236140iAD.LIZIZ(contentProvider);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.ent53.ExportedComposeEntry", "onExportedProviderInlet", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
