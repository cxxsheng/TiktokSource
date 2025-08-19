package com.hihonor.mcs.system.diagnosis.manager;

import android.content.Context;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.hihonor.mcs.system.diagnosis.core.BinderCallbackWrapper;
import com.hihonor.mcs.system.diagnosis.core.DiagHandlerExecutor;
import com.hihonor.mcs.system.diagnosis.core.DiagKitInterface;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressureCallback;
import com.hihonor.mcs.system.diagnosis.core.pressure.Resource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes36.dex */
public class PressureDiagnosis {
    public static Handler mainThreadHandler;
    public static PressureDiagnosis pressureDiagnosis;
    public static WeakHashMap<PressureCallback, WeakReference<BinderCallbackWrapper>> pressureWrappers = new WeakHashMap<>();
    public DiagKitInterface diagKitInterface = null;

    public static PressureDiagnosis getInstance(Context context) {
        PressureDiagnosis pressureDiagnosis2;
        synchronized (PressureDiagnosis.class) {
            if (pressureDiagnosis == null) {
                pressureDiagnosis = new PressureDiagnosis();
            }
            TransmitHandler transmitHandler = new TransmitHandler(context.getMainLooper());
            QmiHandler.setName2(transmitHandler, "PressureDiagnosis_getInstance_mainThreadHandler");
            mainThreadHandler = transmitHandler;
            pressureDiagnosis.diagKitInterface = DiagKitInterface.getInstance(context);
            pressureDiagnosis2 = pressureDiagnosis;
        }
        return pressureDiagnosis2;
    }

    public void subscribePressure(Resource resource, PressureCallback pressureCallback, Handler handler) {
        BinderCallbackWrapper binderCallbackWrapper;
        Objects.requireNonNull(pressureCallback, "pressureCallback must not be null.");
        if (handler == null) {
            handler = mainThreadHandler;
        }
        DiagHandlerExecutor diagHandlerExecutor = new DiagHandlerExecutor(handler);
        synchronized (pressureWrappers) {
            WeakReference<BinderCallbackWrapper> weakReference = pressureWrappers.get(pressureCallback);
            if (weakReference == null || (binderCallbackWrapper = weakReference.get()) == null) {
                binderCallbackWrapper = new BinderCallbackWrapper(pressureCallback);
                pressureWrappers.put(pressureCallback, new WeakReference<>(binderCallbackWrapper));
            }
        }
        binderCallbackWrapper.setExecutor(diagHandlerExecutor);
        this.diagKitInterface.registerPressurePayload(resource, binderCallbackWrapper, diagHandlerExecutor);
    }

    public void unSubscribePressure(PressureCallback pressureCallback) {
        BinderCallbackWrapper binderCallbackWrapper;
        Objects.requireNonNull(pressureCallback, "pressureCallback must not be null.");
        synchronized (pressureWrappers) {
            WeakReference<BinderCallbackWrapper> weakReference = pressureWrappers.get(pressureCallback);
            binderCallbackWrapper = weakReference != null ? weakReference.get() : null;
        }
        if (binderCallbackWrapper == null) {
            return;
        }
        this.diagKitInterface.unregisterPressurePayload(binderCallbackWrapper);
    }
}
