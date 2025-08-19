package com.hihonor.mcs.system.diagnosis.core;

import com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressureCallback;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressurePayload;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;

/* loaded from: classes36.dex */
public class BinderCallbackWrapper extends IPressureCallbackPayload.Stub implements Runnable {
    public static final String TAG = "BinderCallbackWrapper";
    public CallbackRunnable _d_p;
    public IDoPlayloadComplete mCompletion;
    public Executor mExecutor;
    public PressureCallback pressureCallback;
    public PressurePayload pressurePayload = new PressurePayload();
    public ClassType type = ClassType.PRESSURE;

    /* renamed from: com.hihonor.mcs.system.diagnosis.core.BinderCallbackWrapper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$hihonor$mcs$system$diagnosis$core$BinderCallbackWrapper$ClassType;

        static {
            int[] iArr = new int[ClassType.values().length];
            $SwitchMap$com$hihonor$mcs$system$diagnosis$core$BinderCallbackWrapper$ClassType = iArr;
            try {
                iArr[ClassType.PRESSURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public enum ClassType {
        PRESSURE
    }

    public BinderCallbackWrapper(PressureCallback pressureCallback) {
        this.pressureCallback = null;
        this.pressureCallback = pressureCallback;
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload
    public void receivePayloadData(PressureCallbackPayload pressureCallbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
        if (AnonymousClass1.$SwitchMap$com$hihonor$mcs$system$diagnosis$core$BinderCallbackWrapper$ClassType[this.type.ordinal()] == 1 && pressureCallbackPayload != null) {
            this.pressurePayload = pressureCallbackPayload.getPressurePayload();
        }
        this.mCompletion = iDoPlayloadComplete;
        this.mExecutor.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (AnonymousClass1.$SwitchMap$com$hihonor$mcs$system$diagnosis$core$BinderCallbackWrapper$ClassType[this.type.ordinal()] == 1) {
                this.pressureCallback.onPressureReported(this.pressurePayload);
            }
        } finally {
            try {
                IDoPlayloadComplete iDoPlayloadComplete = this.mCompletion;
                if (iDoPlayloadComplete != null) {
                    iDoPlayloadComplete.doPayloadComplete(this);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void setExecutor(Executor executor) {
        this.mExecutor = executor;
    }
}
