package com.ss.bduploader.net;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.bduploader.BDUploadLog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes41.dex */
public class BDUploadDNSParser {
    public static int mGlobalBackType = 2;
    public static int mGlobalBackUpDelayedTime = 0;
    public static int mGlobalDefaultExpiredTime = 60;
    public static int mGlobalMainType;
    public static BDUploadDNSParser mInstance;
    public Handler mHandler;
    public int mRefCount;
    public int mState;
    public HandlerThread mThread;
    public int mType;
    public int mTimeOut = 5;
    public Lock mLock = new ReentrantLock();
    public Map<String, BDUploadHostProcessor> mProcessors = new HashMap();

    public void release() {
    }

    public static BDUploadDNSParser getInstance() {
        if (mInstance == null) {
            synchronized (BDUploadDNSParser.class) {
                if (mInstance == null) {
                    mInstance = new BDUploadDNSParser();
                }
            }
        }
        return mInstance;
    }

    public BDUploadDNSParser() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BDUploadDNSParser");
        this.mThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mThread.getLooper()) { // from class: com.ss.bduploader.net.BDUploadDNSParser.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ss_bduploader_net_BDUploadDNSParser$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_ss_bduploader_net_BDUploadDNSParser$1_fork_by_async_handleMessage(Message message) {
                BDUploadDNSInfo bDUploadDNSInfo;
                Object obj = message.obj;
                if (obj != null) {
                    bDUploadDNSInfo = (BDUploadDNSInfo) obj;
                } else {
                    bDUploadDNSInfo = null;
                }
                BDUploadLog.d("BDUploadDNSParser", String.format("----receive msg what:%d info:%s", Integer.valueOf(message.what), bDUploadDNSInfo));
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            BDUploadDNSParser.this.proccessSucMsg(i, bDUploadDNSInfo);
                        }
                    } else {
                        BDUploadDNSParser.this.proccessFailMsg(i, bDUploadDNSInfo);
                    }
                } else {
                    BDUploadDNSParser.this.processParseMsg(i, bDUploadDNSInfo);
                }
                BDUploadLog.d("BDUploadDNSParser", String.format("****end proc msg what:%d info:%s", Integer.valueOf(message.what), bDUploadDNSInfo));
            }
        };
        QmiHandler.setName2(transmitHandler, "BDUploadDNSParser_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public void addHost(String str, BDUploadDNSParserListener bDUploadDNSParserListener) {
        addListenerInternal(str, bDUploadDNSParserListener);
    }

    public void removeHost(String str, BDUploadDNSParserListener bDUploadDNSParserListener) {
        removeListenerInternal(str, bDUploadDNSParserListener);
    }

    public void postParseHostMsg(String str, int i) {
        BDUploadDNSInfo bDUploadDNSInfo = new BDUploadDNSInfo(i, str, null, 0L, null);
        Message message = new Message();
        message.what = 0;
        message.obj = bDUploadDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public static void setIntValue(int i, int i2) {
        BDUploadLog.d("BDUploadDNSParser", String.format("****set value:%d for key:%d", Integer.valueOf(i2), Integer.valueOf(i)));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        mGlobalBackUpDelayedTime = i2;
                        return;
                    }
                    return;
                }
                mGlobalDefaultExpiredTime = i2;
                return;
            }
            mGlobalBackType = i2;
            return;
        }
        mGlobalMainType = i2;
    }

    private void removeListenerInternal(String str, BDUploadDNSParserListener bDUploadDNSParserListener) {
        if (!TextUtils.isEmpty(str) && bDUploadDNSParserListener != null) {
            BDUploadLog.d("BDUploadDNSParser", String.format("---remove listener:%s for host:%s", bDUploadDNSParserListener, str));
            this.mLock.lock();
            try {
                BDUploadHostProcessor bDUploadHostProcessor = this.mProcessors.get(str);
                BDUploadLog.d("BDUploadDNSParser", String.format("get processor:%s", bDUploadHostProcessor));
                if (bDUploadHostProcessor != null) {
                    BDUploadLog.d("BDUploadDNSParser", String.format("remove listener", new Object[0]));
                    bDUploadHostProcessor.mListeners.remove(bDUploadDNSParserListener);
                    if (bDUploadHostProcessor.mListeners.size() == 0) {
                        BDUploadLog.d("BDUploadDNSParser", String.format("listeners empty remove host from processors", new Object[0]));
                        this.mProcessors.remove(str);
                    }
                }
                this.mLock.unlock();
                BDUploadLog.d("BDUploadDNSParser", String.format("****end remove listener", new Object[0]));
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
    }

    public void processParseMsg(int i, BDUploadDNSInfo bDUploadDNSInfo) {
        if (bDUploadDNSInfo != null && bDUploadDNSInfo.mHost != null) {
            BDUploadLog.d("BDUploadDNSParser", String.format("----proc parser msg what:%d host:%s", Integer.valueOf(i), bDUploadDNSInfo.mHost));
            this.mLock.lock();
            try {
                BDUploadHostProcessor bDUploadHostProcessor = this.mProcessors.get(bDUploadDNSInfo.mHost);
                if (bDUploadHostProcessor != null) {
                    BDUploadLog.d("BDUploadDNSParser", String.format("----get processor:%s host:%s", bDUploadHostProcessor, bDUploadDNSInfo.mHost));
                    bDUploadHostProcessor.processMsg(i, bDUploadDNSInfo);
                } else {
                    BDUploadLog.d("BDUploadDNSParser", String.format("****get processor null for host:%s", bDUploadDNSInfo.mHost));
                }
                this.mLock.unlock();
                BDUploadLog.d("BDUploadDNSParser", String.format("****end proc parser msg", new Object[0]));
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        BDUploadLog.d("BDUploadDNSParser", String.format("proc parser msg  fail, info or host is null", new Object[0]));
    }

    private void addListenerInternal(String str, BDUploadDNSParserListener bDUploadDNSParserListener) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BDUploadLog.d("BDUploadDNSParser", String.format("---add listener:%s for host:%s", bDUploadDNSParserListener, str));
        this.mLock.lock();
        try {
            BDUploadHostProcessor bDUploadHostProcessor = this.mProcessors.get(str);
            BDUploadLog.d("BDUploadDNSParser", String.format("get processor:%s", bDUploadHostProcessor));
            if (bDUploadHostProcessor == null) {
                bDUploadHostProcessor = new BDUploadHostProcessor(str, this.mHandler, mGlobalMainType, mGlobalBackType, mGlobalBackUpDelayedTime);
                BDUploadLog.d("BDUploadDNSParser", String.format("create processor:%s", bDUploadHostProcessor));
                z = true;
            } else {
                z = false;
            }
            if (bDUploadDNSParserListener != null && !bDUploadHostProcessor.mListeners.containsKey(bDUploadDNSParserListener)) {
                BDUploadLog.d("BDUploadDNSParser", String.format("add listener", new Object[0]));
                bDUploadHostProcessor.mListeners.put(bDUploadDNSParserListener, 1);
            }
            this.mProcessors.put(str, bDUploadHostProcessor);
            if (z) {
                BDUploadLog.d("BDUploadDNSParser", String.format("new processor implement parse", new Object[0]));
                bDUploadHostProcessor.processMsg(0, new BDUploadDNSInfo(mGlobalMainType, str, null, 0L, null));
            }
            this.mLock.unlock();
            BDUploadLog.d("BDUploadDNSParser", String.format("****end add listener", new Object[0]));
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public void proccessFailMsg(int i, BDUploadDNSInfo bDUploadDNSInfo) {
        if (bDUploadDNSInfo != null && bDUploadDNSInfo.mHost != null) {
            BDUploadLog.d("BDUploadDNSParser", String.format("----proc fail msg what:%d host:%s", Integer.valueOf(i), bDUploadDNSInfo.mHost));
            this.mLock.lock();
            try {
                BDUploadHostProcessor bDUploadHostProcessor = this.mProcessors.get(bDUploadDNSInfo.mHost);
                BDUploadLog.d("BDUploadDNSParser", String.format("get processor:%s host:%s", bDUploadHostProcessor, bDUploadDNSInfo.mHost));
                if (bDUploadHostProcessor != null && bDUploadHostProcessor.isValidSourceId(bDUploadDNSInfo.mId)) {
                    bDUploadHostProcessor.processResult(i, bDUploadDNSInfo);
                    if (bDUploadHostProcessor.isEnd()) {
                        BDUploadLog.d("BDUploadDNSParser", String.format("processor end, notify result", new Object[0]));
                        for (BDUploadDNSParserListener bDUploadDNSParserListener : bDUploadHostProcessor.mListeners.keySet()) {
                            if (bDUploadDNSParserListener != null) {
                                BDUploadLog.d("BDUploadDNSParser", String.format("listener:%s oncompletion fail", bDUploadDNSParserListener));
                                bDUploadDNSParserListener.onCompletion(0, bDUploadDNSInfo.mHost, null, 0L, null);
                            }
                        }
                        bDUploadHostProcessor.mListeners.clear();
                        this.mProcessors.remove(bDUploadDNSInfo.mHost);
                    } else {
                        BDUploadLog.d("BDUploadDNSParser", String.format("processor is not end", new Object[0]));
                    }
                }
                this.mLock.unlock();
                BDUploadLog.d("BDUploadDNSParser", String.format("****end proc fail msg what", new Object[0]));
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        BDUploadLog.d("BDUploadDNSParser", String.format("proc fail msg  fail, info or host is null", new Object[0]));
    }

    public void proccessSucMsg(int i, BDUploadDNSInfo bDUploadDNSInfo) {
        HashMap<BDUploadDNSParserListener, Integer> map;
        if (bDUploadDNSInfo != null && bDUploadDNSInfo.mHost != null) {
            BDUploadLog.d("BDUploadDNSParser", String.format("----proc suc msg what:%d host:%s", Integer.valueOf(i), bDUploadDNSInfo.mHost));
            this.mLock.lock();
            try {
                BDUploadHostProcessor bDUploadHostProcessor = this.mProcessors.get(bDUploadDNSInfo.mHost);
                BDUploadLog.d("BDUploadDNSParser", String.format("get processor:%s host:%s", bDUploadHostProcessor, bDUploadDNSInfo.mHost));
                if (bDUploadHostProcessor != null && (map = bDUploadHostProcessor.mListeners) != null) {
                    for (BDUploadDNSParserListener bDUploadDNSParserListener : map.keySet()) {
                        if (bDUploadDNSParserListener != null) {
                            BDUploadLog.d("BDUploadDNSParser", String.format("listener:%s oncompletion suc", bDUploadDNSParserListener));
                            bDUploadDNSParserListener.onCompletion(0, bDUploadDNSInfo.mHost, bDUploadDNSInfo.mIpList, bDUploadDNSInfo.mExpiredTime, null);
                        }
                    }
                    bDUploadHostProcessor.mListeners.clear();
                    this.mProcessors.remove(bDUploadDNSInfo.mHost);
                    BDUploadLog.d("BDUploadDNSParser", String.format("remove all listeners and remove host", new Object[0]));
                }
                this.mLock.unlock();
                BDUploadLog.d("BDUploadDNSParser", String.format("****end proc suc msg", new Object[0]));
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        BDUploadLog.d("BDUploadDNSParser", String.format("proc suc msg  fail, info or host is null", new Object[0]));
    }
}
