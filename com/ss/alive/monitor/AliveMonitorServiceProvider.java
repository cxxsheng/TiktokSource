package com.ss.alive.monitor;

import X.C0HD1;
import X.C441410HCm;
import X.C448260HbB;
import X.C448320HbH;
import android.content.Context;
import com.bytedance.android.service.manager.alive.monitor.AliveMonitorService;
import com.bytedance.android.service.manager.alive.monitor.IMonitorCallback;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AliveMonitorServiceProvider implements AliveMonitorService {
    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public void onUserActive() {
        ((C448320HbH) C448320HbH.LIZJ()).LIZ().onUserActive();
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public boolean curProcessIsFirstProcess(Context context) {
        return C441410HCm.LIZLLL(context).LIZJ;
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public void startDetectProcessLaunchReason(Context context) {
        C441410HCm.LIZLLL(context).LIZJ();
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public boolean hasHookActivityManagerSuccess(Context context) {
        return ((C448260HbB) ((C448320HbH) C448320HbH.LIZJ()).LIZIZ(context)).h;
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public boolean hasHookActivityTaskManagerSuccess(Context context) {
        return ((C448260HbB) ((C448320HbH) C448320HbH.LIZJ()).LIZIZ(context)).i;
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public void monitorAssociationStart(Context context) {
        ((C448260HbB) ((C448320HbH) C448320HbH.LIZJ()).LIZIZ(context)).LJIIIIZZ();
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public JSONObject getProcessStartInfoObject(Context context) {
        C0HD1 c0hd1 = C441410HCm.LIZLLL(context).LIZ().LJI;
        if (c0hd1 == null) {
            return null;
        }
        return c0hd1.LIZ();
    }

    @Override // com.bytedance.android.service.manager.alive.monitor.AliveMonitorService
    public void monitorAssociationStart(Context context, IMonitorCallback iMonitorCallback) {
        C448260HbB c448260HbB = (C448260HbB) ((C448320HbH) C448320HbH.LIZJ()).LIZIZ(context);
        c448260HbB.k = iMonitorCallback;
        if (c448260HbB.h) {
            iMonitorCallback.onHookActivityManagerResult(true);
        }
        if (c448260HbB.i) {
            c448260HbB.k.onHookActivityTaskManagerResult(true);
        }
        c448260HbB.LJIIIIZZ();
    }
}
