package com.ss.bduploader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bduploader.net.BDUploadDNSParser;
import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BDImageXUploaderBase extends BDAbstractUpload implements Handler.Callback {
    public long mEndTime;
    public long mHandle;
    public Handler mHandler;
    public int mImageNum;
    public final ReentrantReadWriteLock.ReadLock mReadLock;
    public long mStartTime;
    public int mState;
    public final ReentrantReadWriteLock.WriteLock mWriteLock;
    public final ReentrantReadWriteLock mReadWritedLock = new ReentrantReadWriteLock();
    public BDImageXUploaderListener mListener = null;
    public BDImageXUploaderAbstractListener mAbstractListener = null;
    public String mEnd2EndEncryptionAESKey = null;
    public int mEnd2EndEncryptionOption = 0;

    public static native void _allowContinueUpload(long j);

    public static native void _cancelUpload(long j);

    public static native void _close(long j);

    private final native long _create(int i);

    public static native long _getLongValue(long j, int i);

    public static native String _getStrByKeyAndIndex(long j, int i, int i2);

    public static native String _getStringValue(long j, int i);

    public static native void _mergeUpload(long j);

    public static native void _setFileData(long j, int i, byte[][] bArr);

    public static native void _setFileName(long j, int i, String[] strArr);

    public static native void _setFileNum(long j, int i);

    public static native void _setFilePaths(long j, int i, String[] strArr);

    public static native void _setFileStoreKeys(long j, int i, String[] strArr);

    public static native void _setInt64Value(long j, int i, long j2);

    public static native void _setIntValue(long j, int i, int i2);

    public static native void _setObject(long j, int i, Object obj);

    public static native void _setSpecifiedContentType(long j, int i, String[] strArr);

    public static native void _setStringValue(long j, int i, String str);

    public static native void _start(long j);

    public static native void _stop(long j);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_bduploader_BDImageXUploaderBase_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static class LogInfo {
        public int code;
        public String info;

        public int getCode() {
            return this.code;
        }

        public String getInfo() {
            return this.info;
        }

        public LogInfo(int i, String str) {
            this.code = i;
            this.info = str;
        }
    }

    public static boolean isError() {
        return BDAbstractUpload.IsErrored;
    }

    public String getDNSIP() {
        return BDUploadUtil.getDNSServerIP();
    }

    private String getEnd2EndEncryptionAESKey() {
        String str;
        if (this.mEnd2EndEncryptionOption > 0 && ((str = this.mEnd2EndEncryptionAESKey) == null || str.length() == 0)) {
            this.mEnd2EndEncryptionAESKey = _getStringValue(this.mHandle, 441);
        }
        return this.mEnd2EndEncryptionAESKey;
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

    public void stop() {
        this.mWriteLock.lock();
        try {
            long j = this.mHandle;
            if (j != 0) {
                _stop(j);
                addLogToManager(_getStringValue(this.mHandle, 100));
                this.mState = 4;
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public BDImageXUploaderBase() throws Exception {
        this.mState = -1;
        try {
            this.mHandle = _create(1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.BDImageXUploaderBase", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.mHandle = 0L;
        }
        long j = this.mHandle;
        if (j != 0) {
            _setIntValue(j, 421, BDUploadUtil.mEnableNativeLog.booleanValue() ? 1 : 0);
            if (Looper.myLooper() != null) {
                TransmitHandler transmitHandler = new TransmitHandler(this);
                QmiHandler.setName2(transmitHandler, "BDImageXUploaderBase_<init>_mHandler");
                this.mHandler = transmitHandler;
            } else {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
                QmiHandler.setName2(transmitHandler2, "BDImageXUploaderBase_<init>_mHandler");
                this.mHandler = transmitHandler2;
            }
            this.mReadLock = this.mReadWritedLock.readLock();
            this.mWriteLock = this.mReadWritedLock.writeLock();
            this.mState = 0;
            getDNSIP();
            return;
        }
        throw new Exception("create native uploader fail");
    }

    public void setAbstractListener(BDImageXUploaderAbstractListener bDImageXUploaderAbstractListener) {
        this.mAbstractListener = bDImageXUploaderAbstractListener;
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void setListener(BDImageXUploaderListener bDImageXUploaderListener) {
        this.mListener = bDImageXUploaderListener;
    }

    public void setFileExtension(String str) {
        setStringValue(1010, str);
    }

    public void setFilePrefix(String str) {
        setStringValue(1011, str);
    }

    public void setServiceID(String str) {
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

    public void setEnableCommitUpload(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 401, i);
    }

    public void setEnableHttps(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 19, i);
        }
    }

    public void setEnableSkipMeta(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 435, z ? 1 : 0);
    }

    public void setEnd2EndEncryptionPublicKey(String str) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setStringValue(j, 440, str);
    }

    public void setFileNum(int i) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            this.mImageNum = i;
            _setFileNum(j, i);
        }
    }

    public void setFileRetryCount(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 6, i);
        }
    }

    public void setMaxConcurrentFileNum(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 400, i);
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

    public void setRWTimeout(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 7, i);
        }
    }

    public void setSDKMaxRetryCount(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 426, i);
    }

    public void setSDKMaxRetryTimeout(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 428, i);
    }

    public void setScenesTag(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, 85, str);
        }
    }

    public void setServerParameter(String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, 16, str);
        }
    }

    public void setSliceRetryCount(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 5, i);
        }
    }

    public void setSliceSize(int i) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            _setIntValue(j, 8, i);
        }
    }

    public void setSliceThreshold(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 402, i);
    }

    public void setSocketNum(int i) {
        long j = this.mHandle;
        if (j != 0 && i >= 0) {
            _setIntValue(j, 9, i);
        }
    }

    public void setTranTimeOutUnit(int i) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            _setIntValue(j, 64, i);
        }
    }

    public void setUploadDomain(String str) {
        if (this.mHandle != 0 && str != null) {
            setStringValue(46, str);
        }
    }

    @Override // com.ss.bduploader.BDAbstractUpload
    public String getStringFromExtern(int i) {
        if (i != 0) {
            if (i == 1) {
                return UUID.randomUUID().toString();
            }
            return null;
        }
        BDImageXUploaderAbstractListener bDImageXUploaderAbstractListener = this.mAbstractListener;
        if (bDImageXUploaderAbstractListener != null) {
            return bDImageXUploaderAbstractListener.getStringFromExtern(i);
        }
        return null;
    }

    public void setConfig(TreeMap<String, Object> treeMap) {
        String strMapToString;
        if (this.mHandle != 0 && treeMap != null && (strMapToString = BDUploadUtil.mapToString(treeMap)) != null) {
            setStringValue(56, strMapToString);
        }
    }

    public void setCustomHttpHeaders(TreeMap<String, Object> treeMap) {
        String strMapToString;
        if (this.mHandle != 0 && treeMap != null && (strMapToString = BDUploadUtil.mapToString(treeMap)) != null) {
            setStringValue(430, strMapToString);
        }
    }

    public void setEnableCommitUpload(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, 401, z ? 1 : 0);
    }

    public void setEnableEnd2EndEncryption(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        this.mEnd2EndEncryptionOption = i;
        _setIntValue(j, 439, i);
    }

    public void setEnableLogCallBack(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        if (z) {
            _setIntValue(j, 78, 1);
        } else {
            _setIntValue(j, 78, 0);
        }
    }

    public void setEnd2EndEncryptionAESKey(String str) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        this.mEnd2EndEncryptionAESKey = str;
        _setStringValue(j, 441, str);
    }

    public void setOpenBoe(boolean z) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        if (z) {
            _setIntValue(j, 67, 1);
        } else {
            _setIntValue(j, 67, 0);
        }
    }

    public void setPolicyParams(TreeMap<String, Object> treeMap) {
        String strMapToString;
        if (this.mHandle != 0 && treeMap != null && (strMapToString = BDUploadUtil.mapToString(treeMap)) != null) {
            setStringValue(55, strMapToString);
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

    public boolean com_ss_bduploader_BDImageXUploaderBase_fork_by_async_handleMessage(Message message) {
        long j;
        int i = message.what;
        Object obj = message.obj;
        if (obj instanceof LogInfo) {
            LogInfo logInfo = (LogInfo) obj;
            onLogInfoSync(i, logInfo.getCode(), logInfo.getInfo());
            return true;
        }
        BDImageXUploaderListener bDImageXUploaderListener = this.mListener;
        if (bDImageXUploaderListener == null) {
            return true;
        }
        BDImageXInfo bDImageXInfo = (BDImageXInfo) obj;
        if (bDImageXInfo != null) {
            j = bDImageXInfo.mProgress;
        } else {
            j = 0;
        }
        if (i == 124) {
            j = message.arg1;
        }
        bDImageXUploaderListener.onNotify(i, j, bDImageXInfo);
        return true;
    }

    public void addLogToManager(String str) throws JSONException {
        JSONObject jSONObject;
        String string = UUID.randomUUID().toString();
        if (string == null || string.length() <= 0) {
            string = "invalid_uuid";
        }
        try {
            jSONObject = new JSONObject(str);
            jSONObject.put("dns_version", BDUploadResolver.mDNSVersion);
            jSONObject.put("main_dns_type", BDUploadDNSParser.mGlobalMainType);
            jSONObject.put("main_back_type", BDUploadDNSParser.mGlobalBackType);
            jSONObject.put("back_delayed_time", BDUploadDNSParser.mGlobalBackUpDelayedTime);
            jSONObject.put("expired_time", BDUploadDNSParser.mGlobalDefaultExpiredTime);
            jSONObject.put(UserBox.TYPE, string);
            jSONObject.remove("event");
            jSONObject.put("event", "bd_image_upload_all");
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "image_array");
                if (jSONArray != null) {
                    jSONObject.remove("image_array");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        jSONObject2.remove("event");
                        jSONObject2.put("event", "bd_image_upload_single");
                        JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        Iterator<String> itKeys = jSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject3.get(next));
                        }
                        jSONObject2.put(UserBox.TYPE, string);
                        UploadEventManager.instance.addEvent(jSONObject2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.bdu.BDImageXUploaderBase", "addLogToManager", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.bdu.BDImageXUploaderBase", "addLogToManager", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        UploadEventManager.instance.addEvent(jSONObject);
    }

    public int checkNet(int i, int i2) {
        BDImageXUploaderListener bDImageXUploaderListener = this.mListener;
        if (bDImageXUploaderListener != null) {
            return bDImageXUploaderListener.imageXUploadCheckNetState(i, i2);
        }
        return 1;
    }

    public void setFileData(int i, byte[][] bArr) {
        long j = this.mHandle;
        if (j != 0 && bArr != null && i > 0) {
            _setFileData(j, i, bArr);
        }
    }

    public void setFileName(int i, String[] strArr) {
        long j = this.mHandle;
        if (j != 0 && strArr != null && i > 0) {
            _setFileName(j, i, strArr);
        }
    }

    public void setFileStoreKeys(int i, String[] strArr) {
        long j = this.mHandle;
        if (j != 0 && strArr != null && i > 0) {
            _setFileStoreKeys(j, i, strArr);
        }
    }

    public void setNetworkType(int i, int i2) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, i, i2);
    }

    public void setSpecifiedContentType(int i, String[] strArr) {
        long j = this.mHandle;
        if (j != 0 && strArr != null && i > 0) {
            _setSpecifiedContentType(j, i, strArr);
        }
    }

    public void setStringValue(int i, String str) {
        long j = this.mHandle;
        if (j != 0 && str != null) {
            _setStringValue(j, i, str);
        }
    }

    public void setFileNum(int i, int i2) {
        long j = this.mHandle;
        if (j != 0 && i > 0) {
            this.mImageNum = i;
            _setFileNum(j, i);
            _setIntValue(this.mHandle, 438, i2);
        }
    }

    public void setFilePath(int i, String[] strArr) {
        long j = this.mHandle;
        if (j != 0 && strArr != null && i > 0) {
            this.mImageNum = i;
            _setFilePaths(j, i, strArr);
            _setIntValue(this.mHandle, 81, 0);
        }
    }

    public void setMediaDataReader(BDMediaDataReader bDMediaDataReader, int i) {
        long j = this.mHandle;
        if (j != 0 && bDMediaDataReader != null && i > 0) {
            _setIntValue(j, 71, i);
            _setIntValue(this.mHandle, 81, 2);
            _setObject(this.mHandle, 201, bDMediaDataReader);
        }
    }

    private void setMediaDataReader(BDMediaDataReader bDMediaDataReader, int i, int i2) {
        if (this.mHandle != 0 && bDMediaDataReader != null && i > 0) {
            setMediaDataReader(bDMediaDataReader, i);
            _setIntValue(this.mHandle, 81, i2);
        }
    }

    public void onLogInfo(int i, int i2, String str) {
        if (this.mState != 1) {
            return;
        }
        LogInfo logInfo = new LogInfo(i2, str);
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = i;
        messageObtainMessage.obj = logInfo;
        messageObtainMessage.sendToTarget();
    }

    public void onLogInfoSync(int i, int i2, String str) {
        if (this.mListener != null) {
            if (i == 103) {
                long time = new Date().getTime();
                BDImageXUploaderAbstractListener bDImageXUploaderAbstractListener = this.mAbstractListener;
                if (bDImageXUploaderAbstractListener != null) {
                    bDImageXUploaderAbstractListener.onUploadStage(i2, time);
                }
            }
            this.mListener.onLog(i, i2, str);
        }
    }

    public void onNotify(int i, long j, int i2, String str) throws JSONException {
        BDImageXInfo bDImageXInfo;
        int i3 = 1;
        if (this.mState != 1) {
            return;
        }
        int i4 = (int) j;
        BDImageXInfo bDImageXInfo2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i != 123) {
                                    if (i == 124) {
                                        if (i4 != 0) {
                                            i3 = 0;
                                        }
                                        i4 = i3;
                                    }
                                } else {
                                    long j2 = i4;
                                    i4 = i4;
                                    bDImageXInfo = new BDImageXInfo(null, j2, i4, null, null, null);
                                }
                            } else {
                                bDImageXInfo = new BDImageXInfo(null, i2, i4, null, null, null);
                                bDImageXInfo.mErrorMsg = str;
                            }
                        } else {
                            this.mEndTime = System.currentTimeMillis();
                            bDImageXInfo2 = new BDImageXInfo(_getStrByKeyAndIndex(this.mHandle, 409, i4), 0L, i4, _getStrByKeyAndIndex(this.mHandle, 410, i4), _getStrByKeyAndIndex(this.mHandle, 407, i4), new BDImageXE2EEncryptionInfo(getEnd2EndEncryptionAESKey(), null, null));
                        }
                    } else {
                        addLogToManager(_getStringValue(this.mHandle, 100));
                        this.mState = 2;
                    }
                } else {
                    String dnsip = getDNSIP();
                    if (dnsip != null && !dnsip.isEmpty()) {
                        setStringValue(75, dnsip);
                    }
                    addLogToManager(_getStringValue(this.mHandle, 100));
                    this.mState = 2;
                }
            } else {
                i4 = i4;
                bDImageXInfo = new BDImageXInfo(null, i2, i4, null, null, null);
            }
            bDImageXInfo2 = bDImageXInfo;
        } else {
            String dnsip2 = getDNSIP();
            if (dnsip2 != null && !dnsip2.isEmpty()) {
                setStringValue(75, dnsip2);
            }
            addLogToManager(_getStringValue(this.mHandle, 100));
            this.mState = 3;
        }
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = i;
        messageObtainMessage.arg1 = i4;
        messageObtainMessage.obj = bDImageXInfo2;
        messageObtainMessage.sendToTarget();
    }
}
