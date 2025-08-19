package com.ss.android.ugc.nimbleworker.scheduler.helper;

import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.serial.ConcurrentSerialControl;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class WorkerHelper {
    public final TracerChain chain = new TracerChain(null);
    public final ConcurrentHashMap<Integer, SerialControl> serials = new ConcurrentHashMap<>();

    public static final class InstanceHolder {
        public static final WorkerHelper instance = new WorkerHelper();
    }

    public interface Tracer {
        void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType);

        void start(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType);
    }

    public static WorkerHelper getInstance() {
        return InstanceHolder.instance;
    }

    public WorkerHelper() {
        registerSerial(1, new ConcurrentSerialControl());
        registerSerial(2, new ConcurrentSerialControl());
    }

    public static class TracerChain {
        public TracerChain chain;
        public Tracer tracer;

        public TracerChain(Tracer tracer) {
            this.tracer = tracer;
        }

        public void connect(Tracer tracer) {
            synchronized (this) {
                TracerChain tracerChain = this.chain;
                if (tracerChain == null) {
                    this.chain = new TracerChain(tracer);
                } else {
                    tracerChain.connect(tracer);
                }
            }
        }

        public TracerChain start(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
            Tracer tracer = this.tracer;
            if (tracer != null) {
                tracer.start(cacheWrapper, scheduleType, resourceType);
            }
            TracerChain tracerChain = this.chain;
            if (tracerChain != null) {
                return tracerChain.start(cacheWrapper, scheduleType, resourceType);
            }
            return this;
        }

        public void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType, TracerChain tracerChain) {
            TracerChain tracerChain2;
            if (this != tracerChain && (tracerChain2 = this.chain) != null) {
                tracerChain2.end(cacheWrapper, scheduleType, resourceType, tracerChain);
            }
            Tracer tracer = this.tracer;
            if (tracer != null) {
                tracer.end(cacheWrapper, scheduleType, resourceType);
            }
        }
    }

    public void addTracer(Tracer tracer) {
        if (tracer != null) {
            this.chain.connect(tracer);
        }
    }

    public SerialControl getSerial(int i) {
        return this.serials.get(Integer.valueOf(i));
    }

    public void registerSerial(int i, SerialControl serialControl) {
        if (serialControl != null) {
            this.serials.put(Integer.valueOf(i), serialControl);
        }
    }

    public Worker.Result<?> doWork(ScheduleType scheduleType, ResourceType resourceType, CacheWrapper cacheWrapper) {
        Worker.Result<?> resultDoWork = null;
        if (cacheWrapper != null && !cacheWrapper.checkScheduled()) {
            Worker worker = cacheWrapper.getWorker();
            if (worker != null) {
                TracerChain tracerChainStart = this.chain.start(cacheWrapper, scheduleType, resourceType);
                try {
                    resultDoWork = worker.doWork();
                } finally {
                    this.chain.end(cacheWrapper, scheduleType, resourceType, tracerChainStart);
                }
            }
            cacheWrapper.recycle();
        }
        return resultDoWork;
    }
}
