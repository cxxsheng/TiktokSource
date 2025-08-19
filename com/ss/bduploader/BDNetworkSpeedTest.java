package com.ss.bduploader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bduploader.smartserver.SmartSpeedTest;
import java.io.File;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BDNetworkSpeedTest extends BDAbstractUpload implements Handler.Callback {
    public boolean hasInit;
    public int mEnableIntelligentSpeedTest;
    public long mEndTime;
    public long mHandle;
    public Handler mHandler;
    public BDNetworkSpeedTestListener mListener;
    public final ReentrantReadWriteLock.ReadLock mReadLock;
    public final ReentrantReadWriteLock mReadWritedLock;
    public SmartSpeedTest mSmartSpeedTest;
    public long mStartTime;
    public final ReentrantReadWriteLock.WriteLock mWriteLock;
    public int mState = -1;
    public String mIntelligentModelURL = "";

    public static native void _close(long j);

    private final native long _create();

    public static native void _setIntValue(long j, int i, int i2);

    public static native void _setStringValue(long j, int i, String str);

    public static native void _start(long j);

    public static native void _stop(long j);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_bduploader_BDNetworkSpeedTest_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void onLogInfo(int i, int i2, String str) {
    }

    private void preloadModel() {
        SmartSpeedTest smartSpeedTest = this.mSmartSpeedTest;
        if (smartSpeedTest != null) {
            smartSpeedTest.preloadEnv();
        }
    }

    public void stop() {
        this.mWriteLock.lock();
        try {
            long j = this.mHandle;
            if (j != 0) {
                _stop(j);
                this.mState = 4;
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void close() {
        this.mWriteLock.lock();
        try {
            long j = this.mHandle;
            if (j != 0) {
                _close(j);
                this.mHandle = 0L;
                this.mState = 5;
                QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void start() {
        this.mReadLock.lock();
        String str = BDUploadUtil.sdkConfigDir;
        if (str != null && str.length() > 0) {
            setContextDir(BDUploadUtil.sdkConfigDir);
        }
        try {
            if (this.mHandle != 0) {
                this.mState = 1;
                this.mStartTime = System.currentTimeMillis();
                _start(this.mHandle);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public BDNetworkSpeedTest() throws Exception {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWritedLock = reentrantReadWriteLock;
        this.mListener = null;
        if (Looper.myLooper() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "BDNetworkSpeedTest_<init>_mHandler");
            this.mHandler = transmitHandler;
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(transmitHandler2, "BDNetworkSpeedTest_<init>_mHandler");
            this.mHandler = transmitHandler2;
        }
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        try {
            this.mHandle = _create();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.BDNetworkSpeedTest", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.mHandle = 0L;
        }
        long j = this.mHandle;
        if (j != 0) {
            _setIntValue(j, 421, BDUploadUtil.mEnableNativeLog.booleanValue() ? 1 : 0);
            return;
        }
        throw new Exception("create native speed tester fail");
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void setListener(BDNetworkSpeedTestListener bDNetworkSpeedTestListener) {
        this.mListener = bDNetworkSpeedTestListener;
    }

    public void setRegionName(String str) {
        setStringValue(47, str);
    }

    public void setSpaceName(String str) {
        setStringValue(45, str);
    }

    public void setTopAccessKey(String str) {
        setStringValue(42, str);
    }

    public void setTopSecretKey(String str) {
        setStringValue(43, str);
    }

    public void setTopSessionToken(String str) {
        setStringValue(44, str);
    }

    public void setUploadDomain(String str) {
        setStringValue(46, str);
    }

    private float predictIntelligentSpeed(JSONObject jSONObject) {
        SmartSpeedTest smartSpeedTest = this.mSmartSpeedTest;
        if (smartSpeedTest == null) {
            return -1.0f;
        }
        return smartSpeedTest.predictSpeedSync(jSONObject);
    }

    public void setAuthType(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 416, i);
    }

    public void setDataTransportProtocol(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 411, i);
        }
    }

    public void setEnableHttps(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 19, i);
        }
    }

    public void setFileRetryCount(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 6, i);
        }
    }

    public void setMaxFailTime(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 13, i);
        }
    }

    public void setProcessActionType(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 65, i);
    }

    public void setQueryAuth(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, 15, str);
        }
    }

    public void setRWTimeout(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 7, i);
        }
    }

    public void setServerParameter(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, 16, str);
        }
    }

    public void setTcpOpenTimeOutMilliSec(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 24, i);
        }
    }

    public void setTranTimeOutUnit(int i) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            _setIntValue(j, 64, i);
        }
    }

    public boolean com_ss_bduploader_BDNetworkSpeedTest_fork_by_async_handleMessage(Message message) {
        BDNetworkSpeedTestListener bDNetworkSpeedTestListener = this.mListener;
        if (bDNetworkSpeedTestListener != null) {
            Object obj = message.obj;
            if (obj instanceof BDNetworkSpeedTestInfo) {
                BDNetworkSpeedTestInfo bDNetworkSpeedTestInfo = (BDNetworkSpeedTestInfo) obj;
                bDNetworkSpeedTestListener.onSpeedTestContext(bDNetworkSpeedTestInfo.mContextType, bDNetworkSpeedTestInfo.mSpeed, bDNetworkSpeedTestInfo.mContext);
                return true;
            }
            return true;
        }
        return true;
    }

    public void setCustomHttpHeaders(TreeMap<String, Object> treeMap) {
        String strMapToString;
        if (this.mHandle != 0 && treeMap != null && (strMapToString = BDUploadUtil.mapToString(treeMap)) != null) {
            setStringValue(430, strMapToString);
        }
    }

    public void setEnableExternDNS(int i) {
        long j = this.mHandle;
        if (j != 0) {
            if (i != 0 && i != 1) {
                return;
            }
            _setIntValue(j, 21, i);
        }
    }

    public void setSDKConfigDir(String str) {
        if (this.mHandle != 0 && str != null) {
            BDUploadUtil.createDir(str);
            _setStringValue(this.mHandle, 417, str);
            setContextDir(str);
        }
    }

    public void setTraceId(String str) {
        if (this.mHandle != 0 && str != null && !str.isEmpty()) {
            _setStringValue(this.mHandle, 69, str);
        }
    }

    private void checkAndInit(String str) {
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SmartSpeedTest smartSpeedTest = new SmartSpeedTest();
        this.mSmartSpeedTest = smartSpeedTest;
        smartSpeedTest.init();
        this.mSmartSpeedTest.setUrl(str);
        this.mSmartSpeedTest.configServer();
    }

    private void setContextDir(String str) {
        if (this.mHandle != 0 && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(BDUploadUtil.SpeedTestcontextDir);
            String strRelease = StringBuilderCache.release(sb);
            BDUploadUtil.createDir(strRelease);
            _setStringValue(this.mHandle, 418, strRelease);
        }
    }

    public int checkNet(int i, int i2) {
        BDNetworkSpeedTestListener bDNetworkSpeedTestListener = this.mListener;
        if (bDNetworkSpeedTestListener != null) {
            return bDNetworkSpeedTestListener.speedTestCheckNetState(i, i2);
        }
        return 1;
    }

    public void setNetworkType(int i, int i2) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, i, i2);
    }

    public void setStringValue(int i, String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, i, str);
        }
    }

    public void setIntelligentSpeedTestInfo(int i, String str) {
        if (this.mHandle != 0 && str != null) {
            this.mEnableIntelligentSpeedTest = i;
            this.mIntelligentModelURL = str;
            if (i == 1) {
                checkAndInit(str);
                preloadModel();
            }
            _setIntValue(this.mHandle, 431, i);
        }
    }

    @Override // com.ss.bduploader.BDAbstractUpload
    public String intelligentInterface(int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 3 || i == 5) {
            if (i == 3) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            SmartSpeedTest smartSpeedTest = this.mSmartSpeedTest;
            if (smartSpeedTest == null) {
                return "";
            }
            smartSpeedTest.setSpeedTestUseVCN(i2);
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (this.mEnableIntelligentSpeedTest == 1) {
                    float fPredictIntelligentSpeed = predictIntelligentSpeed(jSONObject2);
                    if (fPredictIntelligentSpeed > 0.0f) {
                        jSONObject.put("intelligentTestResult", fPredictIntelligentSpeed);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.bdu.BDNetworkSpeedTest", "intelligentInterface", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = null;
            }
        }
        if (jSONObject == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void onNotify(int i, long j, int i2, String str) {
        JSONObject jSONObject;
        try {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "upload_log");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.BDNetworkSpeedTest", "ono", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        UploadEventManager.instance.addEvent(jSONObject);
        BDNetworkSpeedTestInfo bDNetworkSpeedTestInfo = new BDNetworkSpeedTestInfo(str, i, (int) j);
        Handler handler = this.mHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = i;
            messageObtainMessage.obj = bDNetworkSpeedTestInfo;
            messageObtainMessage.sendToTarget();
        }
    }
}
