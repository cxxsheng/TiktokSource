package com.ss.mediakit.net;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.IPCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes49.dex */
public class IPCache {
    public static volatile IPCache mInstance = null;
    public static String mNetExtraInfo = null;
    public static int mNetType = -1;
    public ConcurrentHashMap<String, AVMDLDNSInfo> mDNSRecord = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, AVMDLDNSInfo> mBackUps = new ConcurrentHashMap<>();
    public Lock lock = new ReentrantLock();
    public Lock backUplock = new ReentrantLock();

    public String getCurNetExtraInfo() {
        return mNetExtraInfo;
    }

    public int getCurNetType() {
        return mNetType;
    }

    public static IPCache getInstance() {
        if (mInstance == null) {
            synchronized (IPCache.class) {
                if (mInstance == null) {
                    mInstance = new IPCache();
                }
            }
        }
        return mInstance;
    }

    public void clear() {
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public int getRecordSize() {
        int size;
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                size = concurrentHashMap.size();
            } else {
                size = -1;
            }
            return size;
        } finally {
            this.lock.unlock();
        }
    }

    public static void setCurNetExtraInfo(String str) {
        mNetExtraInfo = str;
    }

    public void setCurNetType(int i) {
        mNetType = i;
    }

    public static /* synthetic */ String lambda$get$0(String str) {
        return String.format(Locale.US, "enable backup try get backup ip for:%s", str);
    }

    public static /* synthetic */ String lambda$get$1(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "succ get backup ip:%s", aVMDLDNSInfo.mIpList);
    }

    public static /* synthetic */ String lambda$put$3(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "put for host:%s type:%d ip:%s", aVMDLDNSInfo.mHost, Integer.valueOf(aVMDLDNSInfo.mType), aVMDLDNSInfo.mIpList);
    }

    public static /* synthetic */ String lambda$putBackUpIp$4(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "put backupip for host:%s type:%d ip:%s", aVMDLDNSInfo.mHost, Integer.valueOf(aVMDLDNSInfo.mType), aVMDLDNSInfo.mIpList);
    }

    public AVMDLDNSInfo getBackUpIp(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.backUplock.lock();
        try {
            return this.mBackUps.get(str);
        } finally {
            this.backUplock.unlock();
        }
    }

    public AVMDLDNSInfo get(final String str) {
        AVMDLDNSInfo aVMDLDNSInfo = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null && (aVMDLDNSInfo = concurrentHashMap.get(str)) != null && !TextUtils.isEmpty(aVMDLDNSInfo.mIpList) && AVMDLDNSParser.mGlobalEnableBackUpIp > 0) {
                AVMDLLog.d("AVMDLIPCache", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxP
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return IPCache.lambda$get$0(str);
                    }
                });
                final AVMDLDNSInfo backUpIp = getBackUpIp(str);
                if (backUpIp != null && !TextUtils.isEmpty(backUpIp.mIpList)) {
                    AVMDLLog.d("AVMDLIPCache", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxL
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return IPCache.lambda$get$1(backUpIp);
                        }
                    });
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aVMDLDNSInfo.mIpList);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(backUpIp.mIpList);
                    aVMDLDNSInfo.mIpList = StringBuilderCache.release(sb);
                }
            }
            return aVMDLDNSInfo;
        } finally {
            this.lock.unlock();
        }
    }

    public void putBackUpIp(String str, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo != null && !TextUtils.isEmpty(str)) {
            this.backUplock.lock();
            try {
                AVMDLLog.d("AVMDLIPCache", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxM
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return IPCache.lambda$putBackUpIp$4(aVMDLDNSInfo);
                    }
                });
                this.mBackUps.put(str, aVMDLDNSInfo);
            } finally {
                this.backUplock.unlock();
            }
        }
    }

    public void put(final String str, final AVMDLDNSInfo aVMDLDNSInfo) {
        int i;
        if (aVMDLDNSInfo != null && !TextUtils.isEmpty(str)) {
            this.lock.lock();
            try {
                ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
                if (concurrentHashMap != null) {
                    final AVMDLDNSInfo aVMDLDNSInfo2 = concurrentHashMap.get(str);
                    if (AVMDLDNSParser.mGlobalEnableParallel > 0 && aVMDLDNSInfo2 != null && (i = aVMDLDNSInfo.mType) == 0 && aVMDLDNSInfo2.mType > i && aVMDLDNSInfo2.mExpiredTime > System.currentTimeMillis()) {
                        AVMDLLog.d("AVMDLIPCache", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxN
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return IPCache.lambda$put$2(str, aVMDLDNSInfo, aVMDLDNSInfo2);
                            }
                        });
                        return;
                    } else {
                        AVMDLLog.d("AVMDLIPCache", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxO
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return IPCache.lambda$put$3(aVMDLDNSInfo);
                            }
                        });
                        this.mDNSRecord.put(str, aVMDLDNSInfo);
                    }
                }
                this.lock.unlock();
                AVMDLLog.d("AVMDLIPCache", "update dns info to native");
                AVMDLDataLoader.getInstance().updateDNSInfo(str, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, aVMDLDNSInfo.mExtraInfo, aVMDLDNSInfo.mType);
            } finally {
                this.lock.unlock();
            }
        }
    }

    public static /* synthetic */ String lambda$put$2(String str, AVMDLDNSInfo aVMDLDNSInfo, AVMDLDNSInfo aVMDLDNSInfo2) {
        return String.format(Locale.US, "put for host:%s enable parallel info.type:%d info.expiredT:%d cache.type:%d cache.expiredT:%d curT:%d info can not replace cache", str, Integer.valueOf(aVMDLDNSInfo.mType), Long.valueOf(aVMDLDNSInfo.mExpiredTime), Integer.valueOf(aVMDLDNSInfo2.mType), Long.valueOf(aVMDLDNSInfo2.mExpiredTime), Long.valueOf(System.currentTimeMillis()));
    }
}
