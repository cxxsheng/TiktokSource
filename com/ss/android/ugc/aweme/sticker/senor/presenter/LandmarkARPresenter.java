package com.ss.android.ugc.aweme.sticker.senor.presenter;

import X.C1HRC;
import X.C1HRN;
import X.C1HRT;
import X.C2361951HRe;
import X.C2361961HRf;
import X.C696210RCm;
import X.InterfaceC699700RPx;
import X.InterfaceC699930RQu;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LandmarkARPresenter extends C1HRN {
    public final boolean g;
    public final InterfaceC699700RPx h;
    public final int i;
    public final C1HRT j;

    @Override // X.C1HRN, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1HRN, X.C0RO5
    public final void unRegister() {
        super.unRegister();
        this.j.LIZIZ(false);
    }

    @Override // X.C1HRN, X.C0RO5
    public final void register() {
        this.c = true;
        Sensor sensorLJIIIIZZ = this.h.LJIIIIZZ(this.d, 15, C2361951HRe.LIZ);
        if (sensorLJIIIIZZ == null) {
            sensorLJIIIIZZ = this.h.LJIIIIZZ(this.d, 11, C2361961HRf.LIZ);
        }
        if (sensorLJIIIIZZ == null) {
            return;
        }
        this.j.LIZIZ(true);
        this.h.LLILII(new ALambdaS935S0100000_51(this, 274));
        final boolean z = this.g;
        final C1HRT c1hrt = this.j;
        C1HRC c1hrc = new C1HRC(z, c1hrt) { // from class: X.1HRM
            public final C1HRT b;

            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i) {
            }

            @Override // android.hardware.SensorEventListener
            public final void onSensorChanged(SensorEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                double dLIZ = C1HRC.LIZ(event);
                if (this.a) {
                    this.b.LIZ(event.values, dLIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1hrt, "holder");
                this.b = c1hrt;
            }
        };
        try {
            SensorEntry.Companion companion = SensorEntry.Companion;
            SensorManager sensorManager = this.d;
            int i = this.e.get(sensorLJIIIIZZ.getType(), this.i);
            Handler handler = this.b;
            C696210RCm c696210RCm = C696210RCm.LIZ;
            companion.registerListener(sensorManager, c1hrc, sensorLJIIIIZZ, i, handler, (Cert) null);
            LIZ(c1hrc);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sen5.pre.lan34", "reg", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BPEA-registerRotationVectorSenor: ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            interfaceC699930RQuLJFF.w(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LandmarkARPresenter(Context context, LifecycleOwner lifecycleOwner, boolean z, InterfaceC699700RPx processor, Handler handler, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        handler = (i2 & 16) != 0 ? null : handler;
        i = (i2 & 32) != 0 ? 5000 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        super(context, lifecycleOwner, handler);
        this.g = z;
        this.h = processor;
        this.i = i;
        this.j = processor.LIZ();
    }
}
