package com.bytedance.bdlocation.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public final class ThreadLooperManager {
    public static HandlerThread sBeaconPollingWorker;
    public static HandlerThread sBeaconTaskWorker;
    public static HandlerThread sBleScanWorker;
    public static HandlerThread sConfigWorker;
    public static HandlerThread sLBSLightLocationWorker;
    public static HandlerThread sLocationWorker;
    public static HandlerThread sNetworkCollectWorker;
    public static HandlerThread sPollUploadWorker;
    public static HandlerThread sSchedulerWorker;
    public static HandlerThread sSensorCollectWorker;
    public static HandlerThread sShakeTaskWorker;
    public static Handler sWorkerHandler;

    public static synchronized Looper getBeaconPollingWorker() {
        if (sBeaconPollingWorker == null) {
            sBeaconPollingWorker = getNewThread("BeaconPollingWorker");
        }
        return sBeaconPollingWorker.getLooper();
    }

    public static synchronized Looper getBeaconTaskWorker() {
        if (sBeaconTaskWorker == null) {
            sBeaconTaskWorker = getNewThread("BeaconTaskWorker");
        }
        return sBeaconTaskWorker.getLooper();
    }

    public static synchronized Looper getBleScanWorker() {
        if (sBleScanWorker == null) {
            sBleScanWorker = getNewThread("BleScanWorker");
        }
        return sBleScanWorker.getLooper();
    }

    public static synchronized Looper getConfigWorker() {
        if (sConfigWorker == null) {
            sConfigWorker = getNewThread("ConfigWorker");
        }
        return sConfigWorker.getLooper();
    }

    public static synchronized Looper getLBSLightLocationWorker() {
        if (sLBSLightLocationWorker == null) {
            sLBSLightLocationWorker = getNewThread("LBSLightLocationWorker");
        }
        return sLBSLightLocationWorker.getLooper();
    }

    public static synchronized Looper getLocationWorker() {
        if (sLocationWorker == null) {
            sLocationWorker = getNewThread("LocationWorker");
        }
        return sLocationWorker.getLooper();
    }

    public static synchronized Looper getNetworkCollectWorker() {
        if (sNetworkCollectWorker == null) {
            sNetworkCollectWorker = getNewThread("NetworkCollectWorker");
        }
        return sNetworkCollectWorker.getLooper();
    }

    public static synchronized Looper getPollUploadWorker() {
        if (sPollUploadWorker == null) {
            sPollUploadWorker = getNewThread("PollUploadWorker");
        }
        return sPollUploadWorker.getLooper();
    }

    public static synchronized Looper getSchedulerWorker() {
        if (sSchedulerWorker == null) {
            sSchedulerWorker = getNewThread("SchedulerWorker");
        }
        return sSchedulerWorker.getLooper();
    }

    public static synchronized Looper getSensorCollectWorker() {
        if (sSensorCollectWorker == null) {
            sSensorCollectWorker = getNewThread("SensorCollectWorker");
        }
        return sSensorCollectWorker.getLooper();
    }

    public static synchronized Looper getShakeTaskWorker() {
        if (sShakeTaskWorker == null) {
            sShakeTaskWorker = getNewThread("ShakeTaskWorker");
        }
        return sShakeTaskWorker.getLooper();
    }

    public static HandlerThread getNewThread(String str) {
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM(str, 2);
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        return handlerThreadObtainReuseHandlerThreadForASM;
    }

    public static synchronized void postWorkRunner(Runnable runnable) {
        if (sWorkerHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(getConfigWorker());
            QmiHandler.setName2(transmitHandler, "ThreadLooperManager_postWorkRunner_sWorkerHandler");
            sWorkerHandler = transmitHandler;
        }
        sWorkerHandler.post(runnable);
    }
}
