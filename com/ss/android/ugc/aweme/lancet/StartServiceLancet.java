package com.ss.android.ugc.aweme.lancet;

import X.C0H7Z;
import X.C0H9N;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class StartServiceLancet {
    public static volatile IPushProcessLaunch sPushProcessLaunch;

    public static IPushProcessLaunch getPushProcessLaunch() {
        if (sPushProcessLaunch == null) {
            sPushProcessLaunch = PerfServiceImpl.LIZ().getPushProcessLaunch();
        }
        return sPushProcessLaunch;
    }

    public ComponentName startService(Intent intent) {
        if (C0H7Z.LIZLLL()) {
            return null;
        }
        Object obj = This.get();
        if (obj != null && (obj instanceof Context)) {
            if (getPushProcessLaunch().isIntercept((Context) obj, intent)) {
                return null;
            }
            return (ComponentName) Origin.call();
        }
        return (ComponentName) Origin.call();
    }

    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
        String className;
        Object obj = This.get();
        if (C0H7Z.LIZLLL()) {
            return true;
        }
        if (obj != null && (obj instanceof Context)) {
            Context context = (Context) obj;
            if (intent.getComponent() == null) {
                className = "";
            } else {
                className = intent.getComponent().getClassName();
            }
            if ((C0H9N.LIZ && ("com.bytedance.bdauditsdkbase.stub.p1.StubService2".equals(className) || "com.bytedance.common.process.service.CrossProcessServiceForPush".equals(className))) || getPushProcessLaunch().isIntercept(context, intent, serviceConnection, i)) {
                return true;
            }
            return ((Boolean) Origin.call()).booleanValue();
        }
        return ((Boolean) Origin.call()).booleanValue();
    }
}
