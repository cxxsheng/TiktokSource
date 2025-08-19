package com.bytedance.apm.doctor;

import X.C1286180jSv;
import X.C1286230jT0;
import X.InterfaceRunnableC1286260jT3;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DoctorManager {
    public final List<ApmListener> LIZ = new ArrayList();

    public interface ApmListener {
        void onDataEvent(int i, String str, JSONObject jSONObject);

        void onEvent(String str, String str2);
    }

    public static DoctorManager getInstance() {
        return C1286180jSv.LIZ;
    }

    public void registerApmListener(ApmListener apmListener) {
        if (apmListener != null) {
            ((ArrayList) this.LIZ).add(apmListener);
        }
    }

    public void onDataEvent(final String str, final JSONObject jSONObject) {
        if (!ListUtils.LIZIZ(this.LIZ) && jSONObject != null) {
            final ArrayList arrayList = new ArrayList(this.LIZ);
            C1286230jT0.LIZ.LJII(new InterfaceRunnableC1286260jT3() { // from class: X.0jQd
                public CallbackRunnable _d_p;

                @Override // X.InterfaceRunnableC1286260jT3
                public final AsyncTaskType getTaskType() {
                    return AsyncTaskType.LIGHT_WEIGHT;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "DATA_DOCTOR");
                        jSONObject2.put(str, System.currentTimeMillis());
                        int iOptInt = jSONObject2.optInt("DATA_ID");
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((DoctorManager.ApmListener) it.next()).onDataEvent(iOptInt, str, jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public void onEvent(final String str, final String str2) {
        if (ListUtils.LIZIZ(this.LIZ)) {
            return;
        }
        final ArrayList arrayList = new ArrayList(this.LIZ);
        C1286230jT0.LIZ.LJII(new InterfaceRunnableC1286260jT3() { // from class: X.0jRW
            public CallbackRunnable _d_p;

            @Override // X.InterfaceRunnableC1286260jT3
            public final AsyncTaskType getTaskType() {
                return AsyncTaskType.LIGHT_WEIGHT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((DoctorManager.ApmListener) it.next()).onEvent(str, str2);
                }
            }
        });
    }
}
