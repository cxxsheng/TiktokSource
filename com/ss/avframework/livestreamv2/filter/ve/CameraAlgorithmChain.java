package com.ss.avframework.livestreamv2.filter.ve;

import X.C1767280vyt;
import android.os.Handler;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class CameraAlgorithmChain implements CameraAlgorithm.Observer {
    public int algorithmValue;
    public final C1767280vyt capture;
    public final Handler handler;
    public CameraAlgorithm.Observer observer;
    public final List<CameraAlgorithm> processors;

    public final int getAlgorithmValue() {
        return this.algorithmValue;
    }

    public final CameraAlgorithm.Observer getObserver() {
        return this.observer;
    }

    public final void setObserver(CameraAlgorithm.Observer observer) {
        this.observer = observer;
    }

    @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm.Observer
    public void onStarted(int i) {
        this.algorithmValue |= i;
        CameraAlgorithm.Observer observer = this.observer;
        if (observer != null) {
            observer.onStarted(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm.Observer
    public void onStopped(int i) {
        this.algorithmValue &= ~i;
        CameraAlgorithm.Observer observer = this.observer;
        if (observer != null) {
            observer.onStopped(i);
        }
    }

    public final TECameraFrame process(TECameraFrame tECameraFrame) {
        this.capture.getClass();
        TECameraFrame tECameraFrameProcessAlgorithm = TECameraServer.INSTANCE.processAlgorithm(tECameraFrame);
        if (tECameraFrameProcessAlgorithm != null) {
            return tECameraFrameProcessAlgorithm;
        }
        return tECameraFrame;
    }

    public final JSONObject getStatus(int i) {
        for (CameraAlgorithm cameraAlgorithm : this.processors) {
            if (cameraAlgorithm.getFlag() == i) {
                return cameraAlgorithm.getStatus();
            }
        }
        return null;
    }

    public final void stopCameraAlgorithm(int i) {
        for (CameraAlgorithm cameraAlgorithm : this.processors) {
            if (cameraAlgorithm.getFlag() == i) {
                cameraAlgorithm.stop();
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.processors, (Function1) new ALambdaS30S0001000_15(i, 8));
    }

    public final void startCameraAlgorithm(LiveAlgorithmParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof LiveAlgorithmParam.RhythmicMotion) {
            List<CameraAlgorithm> list = this.processors;
            if ((list instanceof Collection) && list.isEmpty()) {
                this.processors.add(new CameraAlgorithm.RhythmMotion(this.capture, this.handler, this));
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof CameraAlgorithm.RhythmMotion) {
                        break;
                    }
                }
                this.processors.add(new CameraAlgorithm.RhythmMotion(this.capture, this.handler, this));
            }
        } else if (param instanceof LiveAlgorithmParam.OneKeyProcess) {
            List<CameraAlgorithm> list2 = this.processors;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                this.processors.add(new CameraAlgorithm.OneKeyProcess(this.capture, this.handler, this));
            } else {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof CameraAlgorithm.OneKeyProcess) {
                        break;
                    }
                }
                this.processors.add(new CameraAlgorithm.OneKeyProcess(this.capture, this.handler, this));
            }
        }
        for (CameraAlgorithm cameraAlgorithm : this.processors) {
            if (cameraAlgorithm.canProcess(param)) {
                cameraAlgorithm.start(param);
            }
        }
    }

    public CameraAlgorithmChain(C1767280vyt capture, Handler handler, CameraAlgorithm.Observer observer) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.capture = capture;
        this.handler = handler;
        this.observer = observer;
        this.processors = new ArrayList();
    }
}
