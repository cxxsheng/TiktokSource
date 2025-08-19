package com.bytedance.vcloud.iesnetworkpredictnative;

import X.C13A2;
import X.C13A3;
import X.C20010713Be;
import X.C20010913Bg;
import X.InterfaceC200076139z;
import X.InterfaceC20011313Bk;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.iesnetworkpredictnative.IntelligentSpeedAlgorithm;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class NetworkSpeedManager implements ISpeedPredictorAwemePredictor {
    public static int DEFAULT_QUEUE_CAPACITY = 10;
    public static volatile NetworkSpeedManager insts;
    public static final Lock sLock = new ReentrantLock();
    public SpeedAlgorithm defaultAlgorithm;
    public SpeedRecord mRecycledSpeedRecord;
    public IntelligentSpeedMLModelConfigImp modelConfigImp;
    public ISpeedPredictorAwemeListener predictorAwemeListener;
    public SpeedAlgorithm speedAlgorithm;
    public int speedAlgorithmType;
    public double mAverageSpeed = -1.0d;
    public double mDefaultInitialSpeed = -1.0d;
    public Queue<SpeedRecord> mSpeedRecordQueue = new ArrayBlockingQueue(DEFAULT_QUEUE_CAPACITY);
    public SpeedRecord[] mSortBuffer = new SpeedRecord[DEFAULT_QUEUE_CAPACITY];
    public final List<OnSpeedChangeListener> listeners = new ArrayList();

    public interface OnSpeedChangeListener {
        void onChange();
    }

    public interface SpeedAlgorithm {
        double calculate(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr);

        double getSpeed(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr);
    }

    private boolean state2String(int i) {
        return false;
    }

    public static int getAverageSpeedInKBps() {
        double speed = getInstance().getSpeed();
        if (speed == -1.0d) {
            return -1;
        }
        return (int) ((speed / 8.0d) / 1000.0d);
    }

    public static NetworkSpeedManager getInstance() {
        if (insts == null) {
            synchronized (NetworkSpeedManager.class) {
                if (insts == null) {
                    insts = new NetworkSpeedManager();
                }
            }
        }
        return insts;
    }

    public NetworkSpeedManager() {
        DefaultSpeedAlgorithm defaultSpeedAlgorithm = new DefaultSpeedAlgorithm();
        this.defaultAlgorithm = defaultSpeedAlgorithm;
        this.speedAlgorithm = defaultSpeedAlgorithm;
        this.speedAlgorithmType = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$setSpeedAlgorithmType$0() {
        if (this.predictorAwemeListener == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("country", this.predictorAwemeListener.getCountry());
        map.put("access", this.predictorAwemeListener.getNetworkType());
        map.put("signal", Integer.valueOf(this.predictorAwemeListener.getPhoneSignal()));
        return map;
    }

    public void notifySpeedChange() {
        this.mAverageSpeed = -1.0d;
        synchronized (this.listeners) {
            Iterator<OnSpeedChangeListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onChange();
            }
        }
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public double calculateSpeed() {
        double dCalculate;
        sLock.lock();
        try {
            dCalculate = this.speedAlgorithm.calculate(this.mSpeedRecordQueue, this.mSortBuffer);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                dCalculate = -1.0d;
            } catch (Throwable th2) {
                th = th2;
                dCalculate = -1.0d;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                    return dCalculate;
                } finally {
                    sLock.unlock();
                }
            }
        }
        if (-1.0d == dCalculate) {
            try {
                SpeedAlgorithm speedAlgorithm = this.defaultAlgorithm;
                if (speedAlgorithm != this.speedAlgorithm) {
                    dCalculate = speedAlgorithm.calculate(this.mSpeedRecordQueue, this.mSortBuffer);
                }
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                return dCalculate;
            }
        }
        return dCalculate;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public double getSpeed() {
        SpeedAlgorithm speedAlgorithm;
        double speed = this.mAverageSpeed;
        if (speed == -1.0d) {
            Lock lock = sLock;
            lock.lock();
            try {
                speed = this.mAverageSpeed;
                if (speed == -1.0d) {
                    speed = this.speedAlgorithm.getSpeed(this.mSpeedRecordQueue, this.mSortBuffer);
                    if (speed == -1.0d && (speedAlgorithm = this.defaultAlgorithm) != this.speedAlgorithm) {
                        speed = speedAlgorithm.getSpeed(this.mSpeedRecordQueue, this.mSortBuffer);
                    }
                    this.mAverageSpeed = speed;
                }
                lock.unlock();
            } catch (Throwable th) {
                sLock.unlock();
                throw th;
            }
        }
        if (speed <= 0.001d) {
            double d = this.mDefaultInitialSpeed;
            if (d > 0.001d) {
                return d;
            }
        }
        return speed;
    }

    public SpeedRecord[] getSpeedRecordQueue() {
        Lock lock = sLock;
        lock.lock();
        try {
            Queue<SpeedRecord> queue = this.mSpeedRecordQueue;
            if (queue != null) {
                SpeedRecord[] speedRecordArr = new SpeedRecord[queue.size()];
                int i = 0;
                for (SpeedRecord speedRecord : this.mSpeedRecordQueue) {
                    speedRecordArr[i] = new SpeedRecord(speedRecord.getSpeed(), speedRecord.getWeight(), speedRecord.getCostTime(), speedRecord.getCurrentTime());
                    i++;
                }
                return speedRecordArr;
            }
            lock.unlock();
            return null;
        } finally {
            sLock.unlock();
        }
    }

    public void setDefaultInitialSpeed(double d) {
        this.mDefaultInitialSpeed = d;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public void setPredictorListener(ISpeedPredictorAwemeListener iSpeedPredictorAwemeListener) {
        this.predictorAwemeListener = iSpeedPredictorAwemeListener;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public void configMlModel(ISpeedPredictorMLConfig iSpeedPredictorMLConfig) {
        this.modelConfigImp = new IntelligentSpeedMLModelConfigImp(iSpeedPredictorMLConfig);
    }

    public void addSpeedChangeListener(OnSpeedChangeListener onSpeedChangeListener) {
        if (onSpeedChangeListener == null) {
            return;
        }
        synchronized (this.listeners) {
            this.listeners.add(onSpeedChangeListener);
        }
    }

    public void removeSpeedChangeListener(OnSpeedChangeListener onSpeedChangeListener) {
        if (onSpeedChangeListener == null) {
            return;
        }
        synchronized (this.listeners) {
            this.listeners.remove(onSpeedChangeListener);
        }
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public void setSpeedAlgorithmType(int i) {
        if (i != this.speedAlgorithmType) {
            if (i == 4) {
                this.speedAlgorithm = new DefaultSpeedAlgorithm();
            } else if (i == 5) {
                this.speedAlgorithm = new IntelligentSpeedAlgorithm(new IntelligentSpeedAlgorithm.IFeatureSupplier() { // from class: X.13CM
                    @Override // com.bytedance.vcloud.iesnetworkpredictnative.IntelligentSpeedAlgorithm.IFeatureSupplier
                    public final Map getFeatures() {
                        return this.LIZ.lambda$setSpeedAlgorithmType$0();
                    }
                });
                if (this.modelConfigImp != null) {
                    String filesCachePath = this.predictorAwemeListener.getFilesCachePath();
                    C20010913Bg c20010913Bg = new C20010913Bg();
                    c20010913Bg.LIZ = filesCachePath;
                    c20010913Bg.LIZIZ = new InterfaceC200076139z() { // from class: X.13CN
                        @Override // X.InterfaceC200076139z
                        public final boolean LIZ(String str, String str2, String str3) {
                            return this.LIZ.lambda$setSpeedAlgorithmType$1(str, str2, str3);
                        }
                    };
                    c20010913Bg.LIZJ = new InterfaceC20011313Bk() { // from class: com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager.1
                        @Override // X.InterfaceC20011313Bk
                        public <T> T fromJSON(String str, Type type) {
                            return (T) GsonProtectorUtils.fromJson(new Gson(), new JsonReader(new StringReader(str)), type);
                        }
                    };
                    c20010913Bg.LIZLLL = new C13A2() { // from class: X.13CO
                        @Override // X.C13A2
                        public final void LIZ(int i2, String str, String str2) throws JSONException {
                            this.LIZ.lambda$setSpeedAlgorithmType$2(str, i2, str2);
                        }
                    };
                    c20010913Bg.LJFF = new MLLogger();
                    c20010913Bg.LJII = (ExecutorService) this.predictorAwemeListener.getIOExecutor();
                    C20010713Be c20010713Be = new C20010713Be(c20010913Bg);
                    C13A3 c13a3LIZ = C13A3.LIZ();
                    if (!C13A3.LIZIZ) {
                        C13A3.LIZIZ = true;
                        c13a3LIZ.LIZ = c20010713Be;
                    }
                    IntelligentSpeedModelClient.INSTANCE().configurate(this.modelConfigImp).LIZLLL();
                }
            }
            this.speedAlgorithmType = i;
        }
    }

    public void setSpeedQueueSize(int i) {
        if (i >= 1 && i != this.mSpeedRecordQueue.size()) {
            Lock lock = sLock;
            lock.lock();
            try {
                try {
                    ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
                    arrayBlockingQueue.addAll(this.mSpeedRecordQueue);
                    this.mSortBuffer = new SpeedRecord[i];
                    this.mSpeedRecordQueue = arrayBlockingQueue;
                    lock.unlock();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "sespe1qusi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sLock.unlock();
                }
            } catch (Throwable th) {
                sLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setSpeedAlgorithmType$1(String str, String str2, String str3) {
        try {
            return this.predictorAwemeListener.getDownFileState(str, str2, str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "lambda$setSpeedAlgorithmType$1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSpeedAlgorithmType$2(String str, int i, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("model", str);
            jSONObject.put("state", state2String(i));
            jSONObject.put("message", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.iesnetworkpredictnative.NetworkSpeedManager", "lambda$setSpeedAlgorithmType$2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemePredictor
    public void monitorVideoSpeed(double d, double d2, long j) {
        Lock lock = sLock;
        lock.lock();
        try {
            SpeedRecord speedRecord = this.mRecycledSpeedRecord;
            if (speedRecord != null) {
                speedRecord.setSpeed(d);
                speedRecord.setWeight(d2);
                speedRecord.setCostTime(j);
                speedRecord.setCurrentTime(SystemClock.elapsedRealtime());
            } else {
                speedRecord = new SpeedRecord(d, d2, j, SystemClock.elapsedRealtime());
            }
            if (!this.mSpeedRecordQueue.offer(speedRecord)) {
                this.mRecycledSpeedRecord = this.mSpeedRecordQueue.poll();
                this.mSpeedRecordQueue.offer(speedRecord);
            }
            notifySpeedChange();
            lock.unlock();
        } catch (Throwable th) {
            notifySpeedChange();
            sLock.unlock();
            throw th;
        }
    }
}
