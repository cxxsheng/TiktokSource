package com.ss.mediakit.net;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLDNSParser;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class AVMDLDNSParser {
    public static AVMDLCustomHTTPDNSParser mCustomHttpDNSParser = null;
    public static int mGloabalDisableParallelForExpiredCache = 0;
    public static int mGlobalBackType = 2;
    public static int mGlobalBackUpDelayedTime = 0;
    public static int mGlobalBackUpDelayedTimeForExpiredCache = 0;
    public static int mGlobalDefaultExpiredTime = 60;
    public static int mGlobalDisableAuthentication = 0;
    public static int mGlobalEnableAuthentication = 0;
    public static int mGlobalEnableBackUpIp = 0;
    public static int mGlobalEnableDNSLog = 0;
    public static int mGlobalEnableParallel = 0;
    public static int mGlobalEnableRefresh = 0;
    public static int mGlobalForceExpiredTime = 0;
    public static String mGlobalGoogleDNSParseHost = "";
    public static int mGlobalHTTPDNSNeedRank = 0;
    public static int mGlobalHTTPDNSNewCache = 0;
    public static String mGlobalHttpDNSAccountId = "";
    public static String mGlobalHttpDNSSecretKey = "";
    public static String mGlobalHttpDNSTimeStamp = "2524579199000";
    public static int mGlobalMainType = 0;
    public static String mGlobalOwnDNSParseHost = "";
    public static volatile AVMDLDNSParser mInstance;
    public static AVMDLNetClientMaker mNetClientMaker;
    public Handler mHandler;
    public int mRefCount;
    public int mState;
    public HandlerThread mThread;
    public int mType;
    public int mTimeOut = 5;
    public Lock mLock = new ReentrantLock();
    public Map<String, AVMDLHostProcessor> mProcessors = new HashMap();

    public void release() {
    }

    public static /* synthetic */ String lambda$addListenerInternal$43() {
        return String.format(Locale.US, "add listener", new Object[0]);
    }

    public static /* synthetic */ String lambda$addListenerInternal$44() {
        return String.format(Locale.US, "new processor implement parse", new Object[0]);
    }

    public static /* synthetic */ String lambda$addListenerInternal$45() {
        return String.format(Locale.US, "****end add listener", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$29() {
        return String.format(Locale.US, "proc fail msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$32() {
        return String.format(Locale.US, "processor end, notify result", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$34() {
        return String.format(Locale.US, "processor is not end", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$35() {
        return String.format(Locale.US, "****end proc fail msg what", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessPreParseMsg$25() {
        return String.format(Locale.US, "proc pre msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$16() {
        return String.format(Locale.US, "proc suc msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$20() {
        return String.format(Locale.US, "remove all listeners and remove host", new Object[0]);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$21() {
        return String.format(Locale.US, "****end proc suc msg", new Object[0]);
    }

    public static /* synthetic */ String lambda$processBackupParseMsg$11() {
        return String.format(Locale.US, "****end proc parser msg", new Object[0]);
    }

    public static /* synthetic */ String lambda$processBackupParseMsg$7() {
        return String.format(Locale.US, "proc parser msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$processBatchParseMsg$12() {
        return String.format(Locale.US, "proc parser msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$processBatchParseMsg$15() {
        return String.format(Locale.US, "****end proc batch parser msg", new Object[0]);
    }

    public static /* synthetic */ String lambda$processDNSTypeChangedParseMsg$22() {
        return String.format(Locale.US, "proc main parse msg  fail, info or host is null", new Object[0]);
    }

    public static /* synthetic */ String lambda$processDNSTypeChangedParseMsg$24() {
        return String.format(Locale.US, "****end proc main parse msg", new Object[0]);
    }

    public static /* synthetic */ String lambda$removeListenerInternal$48() {
        return String.format(Locale.US, "remove listener", new Object[0]);
    }

    public static /* synthetic */ String lambda$removeListenerInternal$49() {
        return String.format(Locale.US, "listeners empty for processors", new Object[0]);
    }

    public static /* synthetic */ String lambda$removeListenerInternal$50() {
        return String.format(Locale.US, "****end remove listener", new Object[0]);
    }

    public static /* synthetic */ String lambda$sendBatchParseMsg$38() {
        return String.format(Locale.US, "send msg for batch parse", new Object[0]);
    }

    public static AVMDLDNSParser getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDNSParser.class) {
                if (mInstance == null) {
                    mInstance = new AVMDLDNSParser();
                }
            }
        }
        return mInstance;
    }

    public static AVMDLNetClient getNetClient() {
        AVMDLNetClient netClient;
        synchronized (AVMDLDNSParser.class) {
            AVMDLNetClientMaker aVMDLNetClientMaker = mNetClientMaker;
            if (aVMDLNetClientMaker != null) {
                netClient = aVMDLNetClientMaker.getNetClient();
            } else {
                netClient = null;
            }
        }
        if (netClient == null) {
            return new AVMDLHTTPNetwork();
        }
        return netClient;
    }

    public static /* synthetic */ String lambda$processHijack$4() {
        return String.format(Locale.US, "----process hijack old dnsmain:%d back:%d", Integer.valueOf(mGlobalMainType), Integer.valueOf(mGlobalBackType));
    }

    public static /* synthetic */ String lambda$processHijack$5() {
        return String.format(Locale.US, "****process hijack new dnsmain:%d back:%d", Integer.valueOf(mGlobalMainType), Integer.valueOf(mGlobalBackType));
    }

    public static void processHijack() {
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyv
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$processHijack$4();
            }
        });
        int i = mGlobalMainType;
        if (i == 0) {
            mGlobalMainType = mGlobalBackType;
            mGlobalBackType = i;
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyx
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$processHijack$5();
            }
        });
    }

    public AVMDLDNSParser() {
        FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("AVMDLDNSParser");
        this.mThread = fakeHandlerThread;
        ThreadMethodProxy.start(fakeHandlerThread);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.mThread.getLooper());
        QmiHandler.setName2(anonymousClass1, "AVMDLDNSParser_<init>");
        this.mHandler = HandlerHub.createHandler(anonymousClass1);
    }

    public static String decodeBase64(String str) {
        return new String(Base64.getDecoder().decode(str));
    }

    public static /* synthetic */ String lambda$addListenerInternal$40(AVMDLHostProcessor aVMDLHostProcessor) {
        return String.format(Locale.US, "get processor:%s", aVMDLHostProcessor);
    }

    public static /* synthetic */ String lambda$addListenerInternal$42(AVMDLHostProcessor aVMDLHostProcessor) {
        return String.format(Locale.US, "create processor:%s", aVMDLHostProcessor);
    }

    public static /* synthetic */ String lambda$doParseHosts$36(String str) {
        return String.format(Locale.US, "for host:%s has dns info not need do batch parse", str);
    }

    public static /* synthetic */ String lambda$doParseHosts$37(String str) {
        return String.format(Locale.US, "for host:%s has processor not need do batch parse", str);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$33(AVMDLDNSParserListener aVMDLDNSParserListener) {
        return String.format(Locale.US, "listener:%s oncompletion fail", aVMDLDNSParserListener);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$19(AVMDLDNSParserListener aVMDLDNSParserListener) {
        return String.format(Locale.US, "listener:%s oncompletion suc", aVMDLDNSParserListener);
    }

    public static /* synthetic */ String lambda$removeListenerInternal$47(AVMDLHostProcessor aVMDLHostProcessor) {
        return String.format(Locale.US, "get processor:%s", aVMDLHostProcessor);
    }

    public static void setClientMaker(AVMDLNetClientMaker aVMDLNetClientMaker) {
        synchronized (AVMDLDNSParser.class) {
            if (aVMDLNetClientMaker != null) {
                mNetClientMaker = aVMDLNetClientMaker;
            }
        }
    }

    public static /* synthetic */ String lambda$getIntValue$1(int i) {
        return String.format(Locale.US, "----get value for key:%d", Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$proccessPreParseMsg$27(AVMDLDNSInfo aVMDLDNSInfo) {
        long j;
        Locale locale = Locale.US;
        Object[] objArr = new Object[2];
        objArr[0] = aVMDLDNSInfo;
        if (aVMDLDNSInfo == null) {
            j = -1;
        } else {
            j = aVMDLDNSInfo.mExpiredTime;
        }
        objArr[1] = Long.valueOf(j);
        return String.format(locale, "cache:%s expiredT:%d", objArr);
    }

    public static /* synthetic */ String lambda$processBackupParseMsg$10(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "****get processor null for host:%s", aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processBatchParseMsg$13(int i) {
        return String.format(Locale.US, "----proc batch parse msg what:%d", Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$processBatchParseMsg$14(Exception exc) {
        Locale locale = Locale.US;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse end create httpdnshosts fail");
        sb.append(exc);
        return String.format(locale, StringBuilderCache.release(sb), new Object[0]);
    }

    public static /* synthetic */ String lambda$setCustomHttpDNSParser$6(AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser) {
        Locale locale = Locale.US;
        int i = 1;
        Object[] objArr = new Object[1];
        if (aVMDLCustomHTTPDNSParser == null) {
            i = 0;
        }
        objArr[0] = Integer.valueOf(i);
        return String.format(locale, "set custom http dns parser:%d", objArr);
    }

    public static void setCustomHttpDNSParser(final AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser) {
        synchronized (AVMDLDNSParser.class) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyN
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$setCustomHttpDNSParser$6(aVMDLCustomHTTPDNSParser);
                }
            });
            if (aVMDLCustomHTTPDNSParser != null) {
                mCustomHttpDNSParser = aVMDLCustomHTTPDNSParser;
            }
        }
    }

    private void sendBatchParseMsg(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(mGlobalMainType, strArr, (String) null, 0L, (String) null, -1);
            Message message = new Message();
            message.what = 7;
            message.obj = aVMDLDNSInfo;
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyc
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$sendBatchParseMsg$38();
                }
            });
            this.mHandler.sendMessage(message);
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", "hosts null not need do batch parse");
    }

    /* renamed from: com.ss.mediakit.net.AVMDLDNSParser$1, reason: invalid class name */
    public class AnonymousClass1 extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_mediakit_net_AVMDLDNSParser$1_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_ss_mediakit_net_AVMDLDNSParser$1_fork_by_async_handleMessage(Message message) {
            final AVMDLDNSInfo aVMDLDNSInfo;
            Object obj = message.obj;
            if (obj != null) {
                aVMDLDNSInfo = (AVMDLDNSInfo) obj;
            } else {
                aVMDLDNSInfo = null;
            }
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i = message.what;
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxK
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.AnonymousClass1.lambda$handleMessage$0(i, aVMDLDNSInfo);
                    }
                });
            }
            int i2 = message.what;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 6) {
                            if (i2 != 7) {
                                if (i2 == 8) {
                                    AVMDLDNSParser.this.processDNSTypeChangedParseMsg(i2, aVMDLDNSInfo);
                                }
                            } else {
                                AVMDLDNSParser.this.processBatchParseMsg(i2, aVMDLDNSInfo);
                            }
                        } else {
                            AVMDLDNSParser.this.processBackupParseMsg(i2, aVMDLDNSInfo);
                        }
                    } else {
                        AVMDLDNSParser.this.proccessPreParseMsg(i2, aVMDLDNSInfo);
                    }
                } else {
                    AVMDLDNSParser.this.proccessSucMsg(i2, aVMDLDNSInfo);
                }
            } else {
                AVMDLDNSParser.this.proccessFailMsg(i2, aVMDLDNSInfo);
            }
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i3 = message.what;
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxJ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.AnonymousClass1.lambda$handleMessage$1(i3, aVMDLDNSInfo);
                    }
                });
            }
        }

        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        public static /* synthetic */ String lambda$handleMessage$0(int i, AVMDLDNSInfo aVMDLDNSInfo) {
            return String.format(Locale.US, "----receive msg what:%d info:%s", Integer.valueOf(i), aVMDLDNSInfo);
        }

        public static /* synthetic */ String lambda$handleMessage$1(int i, AVMDLDNSInfo aVMDLDNSInfo) {
            return String.format(Locale.US, "****end proc msg what:%d info:%s", Integer.valueOf(i), aVMDLDNSInfo);
        }
    }

    public static int getIntValue(final int i) {
        final int i2;
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyz
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$getIntValue$1(i);
            }
        });
        synchronized (AVMDLDNSParser.class) {
            switch (i) {
                case 0:
                    i2 = mGlobalMainType;
                    break;
                case 1:
                    i2 = mGlobalBackType;
                    break;
                case 2:
                    i2 = mGlobalDefaultExpiredTime;
                    break;
                case 3:
                    i2 = mGlobalBackUpDelayedTime;
                    break;
                case 4:
                    i2 = mGlobalEnableParallel;
                    break;
                case 5:
                    i2 = mGlobalEnableBackUpIp;
                    break;
                case 6:
                    i2 = mGlobalEnableRefresh;
                    break;
                case 7:
                    i2 = mGlobalEnableDNSLog;
                    break;
                case 8:
                case 9:
                default:
                    i2 = Integer.MIN_VALUE;
                    break;
                case 10:
                    i2 = mGlobalForceExpiredTime;
                    break;
                case 11:
                    i2 = mGloabalDisableParallelForExpiredCache;
                    break;
                case 12:
                    i2 = mGlobalBackUpDelayedTimeForExpiredCache;
                    break;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz0
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$getIntValue$2(i2, i);
            }
        });
        return i2;
    }

    private void reportLog(AVMDLDNSInfo aVMDLDNSInfo) throws JSONException {
        if (aVMDLDNSInfo != null && !TextUtils.isEmpty(aVMDLDNSInfo.mIpList) && mGlobalEnableDNSLog > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("log_type", "mdl_dns_log");
                jSONObject.put("dns_type", aVMDLDNSInfo.mType);
                jSONObject.put("ip_list", aVMDLDNSInfo.mIpList);
                AVMDLDataLoader.getInstance().onLogInfo(15, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLDNSParser", "reportLog", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void doParseHosts(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            int length = strArr.length;
            for (int i = 0; i < strArr.length; i++) {
                if (!TextUtils.isEmpty(strArr[i])) {
                    if (IPCache.getInstance().get(strArr[i]) != null) {
                        if (AVMDLLog.isLogLevelEnabled(1)) {
                            final String str = strArr[i];
                            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyh
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return AVMDLDNSParser.lambda$doParseHosts$36(str);
                                }
                            });
                        }
                        strArr[i] = null;
                        length--;
                    } else {
                        this.mLock.lock();
                        try {
                            if (this.mProcessors.get(strArr[i]) != null) {
                                if (AVMDLLog.isLogLevelEnabled(1)) {
                                    final String str2 = strArr[i];
                                    AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyw
                                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                        public final String get() {
                                            return AVMDLDNSParser.lambda$doParseHosts$37(str2);
                                        }
                                    });
                                }
                                strArr[i] = null;
                                length--;
                            }
                        } finally {
                            this.mLock.unlock();
                        }
                    }
                }
            }
            if (length == 0) {
                AVMDLLog.d("AVMDLDNSParser", "has no hosts need do batch parse");
                return;
            } else {
                sendBatchParseMsg(strArr);
                return;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", "hosts is null, not need do batch host parse");
    }

    public void removeHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener) {
        removeListenerInternal(str, aVMDLDNSParserListener);
    }

    public static /* synthetic */ String lambda$addListenerInternal$41(int i, int i2) {
        return String.format(Locale.US, "mainType:%d backType:%d", Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static /* synthetic */ String lambda$getIntValue$2(int i, int i2) {
        return String.format(Locale.US, "****get value:%d for key:%d", Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static /* synthetic */ String lambda$proccessFailMsg$30(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----proc fail msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$proccessFailMsg$31(AVMDLHostProcessor aVMDLHostProcessor, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$proccessPreParseMsg$26(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----proc pre parse msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$17(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----proc suc msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$proccessSucMsg$18(AVMDLHostProcessor aVMDLHostProcessor, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processBackupParseMsg$8(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----proc parser msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processBackupParseMsg$9(AVMDLHostProcessor aVMDLHostProcessor, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processDNSTypeChangedParseMsg$23(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----proc dnstype change parse msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$removeListenerInternal$46(AVMDLDNSParserListener aVMDLDNSParserListener, String str) {
        return String.format(Locale.US, "---remove listener:%s for host:%s", aVMDLDNSParserListener, str);
    }

    public static /* synthetic */ String lambda$sendPreParseMsg$28(AVMDLDNSInfo aVMDLDNSInfo, long j) {
        return String.format(Locale.US, "send preparse for host:%s delayTime:%d", aVMDLDNSInfo.mHost, Long.valueOf(j + PageSessionHandleDelay.DEFAULT));
    }

    public static /* synthetic */ String lambda$setIntValue$0(int i, int i2) {
        return String.format(Locale.US, "****set value:%d for key:%d", Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static /* synthetic */ String lambda$setStringValue$3(String str, int i) {
        return String.format(Locale.US, "****set value:%s for key:%d", str, Integer.valueOf(i));
    }

    public void postDNSInfoRefreshMsg(String str, int i) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i, str, (String) null, 0L, (String) null, -1);
        Message message = new Message();
        message.what = 8;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public void setBackUpIP(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null, -1));
        }
    }

    private void removeListenerInternal(final String str, final AVMDLDNSParserListener aVMDLDNSParserListener) {
        if (!TextUtils.isEmpty(str) && aVMDLDNSParserListener != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyI
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$removeListenerInternal$46(aVMDLDNSParserListener, str);
                }
            });
            this.mLock.lock();
            try {
                final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(str);
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyJ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$removeListenerInternal$47(aVMDLHostProcessor);
                    }
                });
                if (aVMDLHostProcessor != null) {
                    AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hym
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLDNSParser.lambda$removeListenerInternal$48();
                        }
                    });
                    aVMDLHostProcessor.mListeners.remove(aVMDLDNSParserListener);
                    if (aVMDLHostProcessor.mListeners.size() == 0) {
                        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyo
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return AVMDLDNSParser.lambda$removeListenerInternal$49();
                            }
                        });
                    }
                }
                this.mLock.unlock();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyq
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$removeListenerInternal$50();
                    }
                });
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
    }

    public static void setIntValue(final int i, final int i2) {
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyu
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$setIntValue$0(i2, i);
            }
        });
        synchronized (AVMDLDNSParser.class) {
            switch (i) {
                case 0:
                    mGlobalMainType = i2;
                    break;
                case 1:
                    mGlobalBackType = i2;
                    break;
                case 2:
                    mGlobalDefaultExpiredTime = i2;
                    break;
                case 3:
                    mGlobalBackUpDelayedTime = i2;
                    break;
                case 4:
                    mGlobalEnableParallel = i2;
                    break;
                case 5:
                    mGlobalEnableBackUpIp = i2;
                    break;
                case 6:
                    mGlobalEnableRefresh = i2;
                    break;
                case 7:
                    mGlobalEnableDNSLog = i2;
                    break;
                case 10:
                    mGlobalForceExpiredTime = i2;
                    break;
                case 11:
                    mGloabalDisableParallelForExpiredCache = i2;
                    break;
                case 12:
                    mGlobalBackUpDelayedTimeForExpiredCache = i2;
                    break;
                case 15:
                    mGlobalEnableAuthentication = i2;
                    break;
                case 16:
                    mGlobalHTTPDNSNeedRank = i2;
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    mGlobalDisableAuthentication = i2;
                    break;
                case 18:
                    mGlobalHTTPDNSNewCache = i2;
                    break;
            }
        }
    }

    public static void setStringValue(final int i, final String str) {
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hye
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$setStringValue$3(str, i);
            }
        });
        synchronized (AVMDLDNSParser.class) {
            if (i != 8) {
                if (i != 9) {
                    if (i != 13) {
                        if (i == 14 && !TextUtils.isEmpty(str)) {
                            mGlobalHttpDNSSecretKey = decodeBase64(str);
                        }
                    } else if (!TextUtils.isEmpty(str)) {
                        mGlobalHttpDNSAccountId = str;
                    }
                } else if (!TextUtils.isEmpty(str)) {
                    mGlobalGoogleDNSParseHost = str;
                }
            } else if (!TextUtils.isEmpty(str)) {
                mGlobalOwnDNSParseHost = str;
            }
        }
    }

    public void proccessPreParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (mGlobalEnableRefresh <= 0) {
            AVMDLLog.d("AVMDLDNSParser", "not support preparse");
            return;
        }
        if (aVMDLDNSInfo != null && aVMDLDNSInfo.mHost != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyO
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$proccessPreParseMsg$26(i, aVMDLDNSInfo);
                }
            });
            final AVMDLDNSInfo aVMDLDNSInfo2 = IPCache.getInstance().get(aVMDLDNSInfo.mHost);
            long jCurrentTimeMillis = System.currentTimeMillis();
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyQ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$proccessPreParseMsg$27(aVMDLDNSInfo2);
                }
            });
            if (aVMDLDNSInfo2 == null || aVMDLDNSInfo2.mExpiredTime < jCurrentTimeMillis) {
                AVMDLLog.d("AVMDLDNSParser", "add host for preparse");
                addListenerInternal(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType, aVMDLDNSInfo.mTaskType);
            }
            AVMDLLog.d("AVMDLDNSParser", "****proc pre parse msg what:%d host:%s");
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyt
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$proccessPreParseMsg$25();
            }
        });
    }

    public void processBackupParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo != null && aVMDLDNSInfo.mHost != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyU
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$processBackupParseMsg$8(i, aVMDLDNSInfo);
                }
            });
            this.mLock.lock();
            try {
                final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
                if (aVMDLHostProcessor != null) {
                    AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyA
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLDNSParser.lambda$processBackupParseMsg$9(aVMDLHostProcessor, aVMDLDNSInfo);
                        }
                    });
                    aVMDLHostProcessor.processMsg(i, aVMDLDNSInfo);
                } else {
                    AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyD
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLDNSParser.lambda$processBackupParseMsg$10(aVMDLDNSInfo);
                        }
                    });
                }
                this.mLock.unlock();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyX
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$processBackupParseMsg$11();
                    }
                });
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz2
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$processBackupParseMsg$7();
            }
        });
    }

    public void processBatchParseMsg(final int i, AVMDLDNSInfo aVMDLDNSInfo) {
        String[] strArr;
        int i2;
        if (aVMDLDNSInfo != null && (strArr = aVMDLDNSInfo.mHosts) != null && strArr.length != 0) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyb
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$processBatchParseMsg$13(i);
                }
            });
            int i3 = 2;
            if (mGlobalEnableParallel <= 0 && (i2 = mGlobalMainType) != 2 && i2 != 5) {
                new LocalDNSHosts(aVMDLDNSInfo.mHosts, this.mHandler).start();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyg
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$processBatchParseMsg$15();
                    }
                });
                return;
            }
            try {
                if (mGlobalMainType == 5) {
                    i3 = 5;
                }
                new HTTPDNSHosts(aVMDLDNSInfo.mHosts, null, i3, this.mHandler).start();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLDNSParser", "processBatchParseMsg", "java/lang/Exception", ProfileManager.VERSION);
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyH
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$processBatchParseMsg$14(e);
                    }
                });
                return;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyZ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$processBatchParseMsg$12();
            }
        });
    }

    public void processDNSTypeChangedParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo != null && aVMDLDNSInfo.mHost != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyL
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$processDNSTypeChangedParseMsg$23(i, aVMDLDNSInfo);
                }
            });
            this.mLock.lock();
            try {
                getInstance().addHost(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType, aVMDLDNSInfo.mTaskType);
                this.mLock.unlock();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz3
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$processDNSTypeChangedParseMsg$24();
                    }
                });
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyV
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$processDNSTypeChangedParseMsg$22();
            }
        });
    }

    public void proccessFailMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo != null && aVMDLDNSInfo.mHost != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyK
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$proccessFailMsg$30(i, aVMDLDNSInfo);
                }
            });
            this.mLock.lock();
            try {
                final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy9
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$proccessFailMsg$31(aVMDLHostProcessor, aVMDLDNSInfo);
                    }
                });
                if (aVMDLHostProcessor != null && aVMDLHostProcessor.isValidSourceId(aVMDLDNSInfo.mId)) {
                    aVMDLHostProcessor.processResult(i, aVMDLDNSInfo);
                    if (aVMDLHostProcessor.isEnd()) {
                        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyp
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return AVMDLDNSParser.lambda$proccessFailMsg$32();
                            }
                        });
                        for (final AVMDLDNSParserListener aVMDLDNSParserListener : aVMDLHostProcessor.mListeners.keySet()) {
                            if (aVMDLDNSParserListener != null) {
                                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyM
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return AVMDLDNSParser.lambda$proccessFailMsg$33(aVMDLDNSParserListener);
                                    }
                                });
                                aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, null, 0L, null, aVMDLDNSInfo.mType);
                            }
                        }
                        aVMDLHostProcessor.mListeners.clear();
                        this.mProcessors.remove(aVMDLDNSInfo.mHost);
                    } else {
                        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyr
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return AVMDLDNSParser.lambda$proccessFailMsg$34();
                            }
                        });
                    }
                }
                this.mLock.unlock();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hys
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$proccessFailMsg$35();
                    }
                });
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyj
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$proccessFailMsg$29();
            }
        });
    }

    public void proccessSucMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        HashMap<AVMDLDNSParserListener, Integer> map;
        if (aVMDLDNSInfo != null && aVMDLDNSInfo.mHost != null) {
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyB
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$proccessSucMsg$17(i, aVMDLDNSInfo);
                }
            });
            this.mLock.lock();
            try {
                final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy8
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$proccessSucMsg$18(aVMDLHostProcessor, aVMDLDNSInfo);
                    }
                });
                if (aVMDLHostProcessor != null && (map = aVMDLHostProcessor.mListeners) != null) {
                    for (final AVMDLDNSParserListener aVMDLDNSParserListener : map.keySet()) {
                        if (aVMDLDNSParserListener != null) {
                            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyE
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return AVMDLDNSParser.lambda$proccessSucMsg$19(aVMDLDNSParserListener);
                                }
                            });
                            aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, aVMDLDNSInfo.mExtraInfo, aVMDLDNSInfo.mType);
                        }
                    }
                    aVMDLHostProcessor.mListeners.clear();
                    this.mProcessors.remove(aVMDLDNSInfo.mHost);
                    AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyY
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLDNSParser.lambda$proccessSucMsg$20();
                        }
                    });
                }
                sendPreParseMsg(aVMDLDNSInfo.mType, aVMDLDNSInfo.mHost, aVMDLDNSInfo.mExpiredTime - System.currentTimeMillis(), aVMDLDNSInfo.mTaskType);
                reportLog(aVMDLDNSInfo);
                this.mLock.unlock();
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hya
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$proccessSucMsg$21();
                    }
                });
                return;
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz6
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$proccessSucMsg$16();
            }
        });
    }

    public static /* synthetic */ String lambda$addListenerInternal$39(AVMDLDNSParserListener aVMDLDNSParserListener, String str, int i) {
        return String.format(Locale.US, "---add listener:%s for host:%s dnstype:%d", aVMDLDNSParserListener, str, Integer.valueOf(i));
    }

    public void postParseHostMsg(String str, int i, int i2) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i, str, (String) null, 0L, (String) null, i2);
        Message message = new Message();
        message.what = 5;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public static void updateDNSInfo(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(10, str, str2, (j + mGlobalDefaultExpiredTime) * 1000, (String) null, -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server iplist, host = ");
            sb.append(str);
            sb.append(" type = ");
            sb.append(10);
            sb.append(" iplist = ");
            sb.append(str2);
            AVMDLLog.d("AVMDLDNSParser", StringBuilderCache.release(sb));
            IPCache.getInstance().put(str, aVMDLDNSInfo);
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", "ip direct info invalid");
    }

    public static void updateFeedDNS(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(12, str, str2, j, (String) null, -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed iplist, host = ");
            sb.append(str);
            sb.append(" type = ");
            sb.append(12);
            sb.append(" iplist = ");
            sb.append(str2);
            AVMDLLog.d("AVMDLDNSParser", StringBuilderCache.release(sb));
            IPCache.getInstance().put(str, aVMDLDNSInfo);
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", "input host or ipList is empty");
    }

    public void addHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener, int i, int i2) {
        addListenerInternal(str, aVMDLDNSParserListener, i, i2);
    }

    private void sendPreParseMsg(int i, String str, final long j, int i2) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            if (mGlobalEnableRefresh > 0) {
                final AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i, str, (String) null, 0L, (String) null, i2);
                Message message = new Message();
                message.what = 4;
                message.obj = aVMDLDNSInfo;
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyP
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$sendPreParseMsg$28(aVMDLDNSInfo, j);
                    }
                });
                this.mHandler.sendMessageDelayed(message, j + PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", "host is null or delayTimeMs invalid,not support preparse");
    }

    private void addListenerInternal(final String str, final AVMDLDNSParserListener aVMDLDNSParserListener, int i, int i2) {
        final int i3 = i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyR
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParser.lambda$addListenerInternal$39(aVMDLDNSParserListener, str, i3);
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(str);
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyS
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$addListenerInternal$40(aVMDLHostProcessor);
                }
            });
            int i4 = mGlobalMainType;
            final int i5 = mGlobalBackType;
            int i6 = mGlobalEnableParallel;
            boolean z = false;
            if (i3 != 2 && i3 != 3 && i3 != 5) {
                if (i3 == 6) {
                    i3 = 6;
                    i5 = 2;
                    i6 = 0;
                } else {
                    i3 = i4;
                }
            } else {
                i5 = 0;
            }
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hyy
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$addListenerInternal$41(i3, i5);
                }
            });
            if (aVMDLHostProcessor == null) {
                aVMDLHostProcessor = new AVMDLHostProcessor(str, this.mHandler, i3, i5, mGlobalBackUpDelayedTime, i6, mGlobalBackUpDelayedTimeForExpiredCache);
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1HyT
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$addListenerInternal$42(aVMDLHostProcessor);
                    }
                });
                z = true;
            }
            if (aVMDLDNSParserListener != null && !aVMDLHostProcessor.mListeners.containsKey(aVMDLDNSParserListener)) {
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz1
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$addListenerInternal$43();
                    }
                });
                aVMDLHostProcessor.mListeners.put(aVMDLDNSParserListener, 1);
            }
            this.mProcessors.put(str, aVMDLHostProcessor);
            if (z) {
                AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz4
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDNSParser.lambda$addListenerInternal$44();
                    }
                });
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i3, str, (String) null, 0L, (String) null, i2);
                if (mGloabalDisableParallelForExpiredCache > 0 && aVMDLDNSParserListener == null) {
                    aVMDLHostProcessor.processMsg(9, aVMDLDNSInfo);
                } else {
                    aVMDLHostProcessor.processMsg(5, aVMDLDNSInfo);
                }
            }
            this.mLock.unlock();
            AVMDLLog.d("AVMDLDNSParser", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz5
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParser.lambda$addListenerInternal$45();
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }
}
