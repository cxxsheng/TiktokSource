package com.ss.bduploader.net;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDUploadLog;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes41.dex */
public class BDUploadDNSParserBridge implements BDUploadDNSParserListener {
    public String host;
    public String ipList;
    public boolean isFinish;
    public Lock lock = new ReentrantLock();
    public long handle = 0;

    public static native void _notifyParserResult(long j, String str, String str2, long j2, String str3);

    public boolean isFinish() {
        return this.isFinish;
    }

    public void release() {
        this.lock.lock();
        try {
            this.handle = 0L;
            BDUploadDNSParser.getInstance().removeHost(this.host, this);
        } finally {
            this.lock.unlock();
        }
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.ipList;
            this.lock.unlock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("****get result:");
            sb.append(str);
            BDUploadLog.d("BDUploadDNSParserBridge", StringBuilderCache.release(sb));
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----start parse host:");
        sb.append(str);
        BDUploadLog.d("BDUploadDNSParserBridge", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("****end parse fail for host:");
            sb2.append(str);
            BDUploadLog.d("BDUploadDNSParserBridge", StringBuilderCache.release(sb2));
            return -1;
        }
        this.lock.lock();
        this.handle = j;
        try {
            this.host = str;
            BDUploadDNSInfo bDUploadDNSInfo = IPCache.getInstance().get(str);
            int i = 0;
            if (bDUploadDNSInfo != null) {
                this.ipList = bDUploadDNSInfo.mIpList;
                long jCurrentTimeMillis = System.currentTimeMillis();
                BDUploadLog.d("BDUploadDNSParserBridge", String.format("get result from cache expiredT:%d curT:%d ", Long.valueOf(bDUploadDNSInfo.mExpiredTime), Long.valueOf(jCurrentTimeMillis)));
                if (bDUploadDNSInfo.mExpiredTime <= jCurrentTimeMillis) {
                    BDUploadLog.d("BDUploadDNSParserBridge", String.format("has expired try call parse:", new Object[0]));
                    BDUploadDNSParser.getInstance().addHost(str, null);
                }
                long j2 = this.handle;
                if (j2 != 0) {
                    _notifyParserResult(j2, str, this.ipList, bDUploadDNSInfo.mExpiredTime, null);
                }
                i = 1;
            } else {
                BDUploadLog.d("BDUploadDNSParserBridge", "****add host to parser");
                BDUploadDNSParser.getInstance().addHost(str, this);
            }
            return i;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.bduploader.net.BDUploadDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3) {
        this.lock.lock();
        try {
            if (!this.isFinish) {
                BDUploadLog.d("BDUploadDNSParserBridge", String.format("receive completion code:%d result:%s", Integer.valueOf(i), str2));
                this.ipList = str2;
                this.isFinish = true;
                long j2 = this.handle;
                if (j2 != 0) {
                    _notifyParserResult(j2, str, str2, j, str3);
                }
            } else {
                BDUploadLog.d("BDUploadDNSParserBridge", String.format("has finished not nedd cur completion code:%d result:%s expiredTime:%lld", Integer.valueOf(i), str2, Long.valueOf(j)));
            }
        } finally {
            this.lock.unlock();
        }
    }
}
