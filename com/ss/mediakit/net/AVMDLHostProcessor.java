package com.ss.mediakit.net;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLHostProcessor;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes49.dex */
public class AVMDLHostProcessor {
    public int mBackUpDelayedTime;
    public int mBackUpDelayedTimeForExpiredCache;
    public int mBackUpType;
    public int mEnableParallel;
    public Handler mHandler;
    public String mHost;
    public HashMap<AVMDLDNSParserListener, Integer> mListeners;
    public int mMainType;
    public BaseDNS[] mParsers;
    public int[] mStates;

    public static /* synthetic */ String lambda$doParseInternal$18() {
        return String.format(Locale.US, "****do parse internal end", new Object[0]);
    }

    public static /* synthetic */ String lambda$processMsg$1() {
        return String.format(Locale.US, "main dns is idle call main dns", new Object[0]);
    }

    public static /* synthetic */ String lambda$processMsg$2() {
        return String.format(Locale.US, "main dns is not end or enable parrallel and backup dns is idle call backup dns", new Object[0]);
    }

    public static /* synthetic */ String lambda$processResult$10() {
        return String.format(Locale.US, "mian dns parse error, try back up dns", new Object[0]);
    }

    public static /* synthetic */ String lambda$processResult$8() {
        return String.format(Locale.US, "****process result err id is empty", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$doParseInternal$14() {
        return String.format(Locale.US, "mBackUpDelayedTimeForExpiredCache:%d send backup delay first", Integer.valueOf(this.mBackUpDelayedTimeForExpiredCache));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$doParseInternal$15() {
        return String.format(Locale.US, "BackUpDelayedTime:%d enableparallel:%d send backup delay first", Integer.valueOf(this.mBackUpDelayedTime), Integer.valueOf(this.mEnableParallel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$doParseInternal$16() {
        return String.format(Locale.US, "BackUpDelayedTime:%d enableparallel:%d send backup delay first", Integer.valueOf(this.mBackUpDelayedTime), Integer.valueOf(this.mEnableParallel));
    }

    public boolean isEnd() {
        int i;
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.mParsers[i2] != null && (i = this.mStates[i2]) != 3 && i != 2) {
                return false;
            }
        }
        AVMDLLog.d("AVMDLHostProcessor", "all dns parse is end");
        return true;
    }

    public static /* synthetic */ String lambda$isValidSourceId$4(String str) {
        return String.format(Locale.US, "id: %s is empty", str);
    }

    public static /* synthetic */ String lambda$isValidSourceId$6(String str) {
        return String.format(Locale.US, "id: %s is valid", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$doParseInternal$13(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "create main dns type:%d host:%s", Integer.valueOf(this.mMainType), aVMDLDNSInfo.mHost);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$doParseInternal$17(AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "create backup dns type:%d host:%s", Integer.valueOf(this.mBackUpType), aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processResult$9(int i) {
        return String.format(Locale.US, "****process result parser index:%d is end, be close", Integer.valueOf(i));
    }

    public boolean isValidSourceId(final String str) {
        if (TextUtils.isEmpty(str)) {
            AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzI
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHostProcessor.lambda$isValidSourceId$4(str);
                }
            });
            return false;
        }
        final int i = 0;
        do {
            BaseDNS baseDNS = this.mParsers[i];
            if (baseDNS != null && str.equals(baseDNS.mId)) {
                AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzP
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLHostProcessor.lambda$isValidSourceId$5(str, i);
                    }
                });
                return true;
            }
            i++;
        } while (i < 2);
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzQ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$isValidSourceId$6(str);
            }
        });
        return false;
    }

    public static /* synthetic */ String lambda$createDNSParser$19(String str, int i) {
        return String.format(Locale.US, "create custom httpdns parser for host:%s type:%d", str, Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$createDNSParser$20(String str, int i) {
        return String.format(Locale.US, "create local dns parser for host:%s type:%d", str, Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$doParseInternal$12(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----do parse internal what:%d info:%s", Integer.valueOf(i), aVMDLDNSInfo);
    }

    public static /* synthetic */ String lambda$isValidSourceId$5(String str, int i) {
        return String.format(Locale.US, "id: %s is valid index: %d", str, Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$processMsg$0(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----processor pro msg what:%d host:%s info:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost, aVMDLDNSInfo);
    }

    public static /* synthetic */ String lambda$processMsg$3(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "****end processor pro msg what:%d host:%s info:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost, aVMDLDNSInfo);
    }

    public static /* synthetic */ String lambda$processResult$11(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "****end process result what:%d id:%s host:%s", Integer.valueOf(i), aVMDLDNSInfo.mId, aVMDLDNSInfo.mHost);
    }

    public static /* synthetic */ String lambda$processResult$7(int i, AVMDLDNSInfo aVMDLDNSInfo) {
        return String.format(Locale.US, "----process result what:%d id:%s host:%s", Integer.valueOf(i), aVMDLDNSInfo.mId, aVMDLDNSInfo.mHost);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void processMsg(final int r6, final com.ss.mediakit.net.AVMDLDNSInfo r7) {
        /*
            r5 = this;
            X.1HzC r0 = new X.1HzC
            r0.<init>()
            java.lang.String r4 = "AVMDLHostProcessor"
            com.ss.mediakit.medialoader.AVMDLLog.d(r4, r0)
            r0 = 5
            r1 = 0
            if (r6 == r0) goto L3f
            r0 = 6
            if (r6 == r0) goto L1e
            r0 = 9
            if (r6 == r0) goto L3f
        L15:
            X.1HzD r0 = new X.1HzD
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r4, r0)
            return
        L1e:
            int[] r3 = r5.mStates
            r2 = r3[r1]
            r1 = 1
            if (r2 == r1) goto L2f
            r0 = 2
            if (r2 == r0) goto L2f
            r0 = 3
            if (r2 == r0) goto L2f
            int r0 = r5.mEnableParallel
            if (r0 <= 0) goto L15
        L2f:
            r0 = r3[r1]
            if (r0 != 0) goto L15
            X.1HzO r0 = new X.1HzO
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r4, r0)
            r5.doParseInternal(r6, r7)
            goto L15
        L3f:
            int[] r0 = r5.mStates
            r0 = r0[r1]
            if (r0 != 0) goto L15
            X.1HzN r0 = new X.1HzN
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r4, r0)
            r5.doParseInternal(r6, r7)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLHostProcessor.processMsg(int, com.ss.mediakit.net.AVMDLDNSInfo):void");
    }

    private void doParseInternal(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz7
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$doParseInternal$12(i, aVMDLDNSInfo);
            }
        });
        if (aVMDLDNSInfo == null) {
            return;
        }
        if ((i == 5 || i == 9) && this.mParsers[0] == null) {
            AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz8
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$doParseInternal$13(aVMDLDNSInfo);
                }
            });
            this.mStates[0] = 1;
            this.mParsers[0] = createDNSParser(aVMDLDNSInfo.mHost, this.mMainType, 0, aVMDLDNSInfo.mTaskType);
            this.mParsers[0].start();
            if (AVMDLDNSParser.mGloabalDisableParallelForExpiredCache > 0) {
                if (i == 9) {
                    Message message = new Message();
                    message.what = 6;
                    message.obj = aVMDLDNSInfo;
                    if (this.mBackUpDelayedTimeForExpiredCache > 0) {
                        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzF
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return this.LIZ.lambda$doParseInternal$14();
                            }
                        });
                        this.mHandler.sendMessageDelayed(message, this.mBackUpDelayedTimeForExpiredCache * 1000);
                    }
                } else {
                    Message message2 = new Message();
                    message2.what = 6;
                    message2.obj = aVMDLDNSInfo;
                    if (this.mBackUpDelayedTime > 0 || this.mEnableParallel > 0) {
                        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzG
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return this.LIZ.lambda$doParseInternal$15();
                            }
                        });
                        this.mHandler.sendMessageDelayed(message2, this.mBackUpDelayedTime * 1000);
                    }
                }
            } else {
                Message message3 = new Message();
                message3.what = 6;
                message3.obj = aVMDLDNSInfo;
                if (this.mBackUpDelayedTime > 0 || this.mEnableParallel > 0) {
                    AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzH
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$doParseInternal$16();
                        }
                    });
                    this.mHandler.sendMessageDelayed(message3, this.mBackUpDelayedTime * 1000);
                }
            }
        } else if (i == 6 && this.mParsers[1] == null) {
            AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hz9
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$doParseInternal$17(aVMDLDNSInfo);
                }
            });
            this.mStates[1] = 1;
            this.mParsers[1] = createDNSParser(aVMDLDNSInfo.mHost, this.mBackUpType, 1, aVMDLDNSInfo.mTaskType);
            this.mParsers[1].start();
        }
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzJ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$doParseInternal$18();
            }
        });
    }

    public void processResult(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        String str;
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzA
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$processResult$7(i, aVMDLDNSInfo);
            }
        });
        if ((i != 2 && i != 3) || aVMDLDNSInfo == null) {
            str = null;
        } else {
            str = aVMDLDNSInfo.mId;
        }
        if (TextUtils.isEmpty(str)) {
            AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzK
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHostProcessor.lambda$processResult$8();
                }
            });
            return;
        }
        final int i2 = 0;
        while (true) {
            BaseDNS baseDNS = this.mParsers[i2];
            if (baseDNS != null && str.equals(baseDNS.mId)) {
                this.mParsers[i2].close();
                this.mParsers[i2] = null;
                if (i == 3) {
                    this.mStates[i2] = 3;
                } else if (i == 2) {
                    this.mStates[i2] = 2;
                }
                AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzL
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLHostProcessor.lambda$processResult$9(i2);
                    }
                });
                if (i2 == 0 && i == 2) {
                    AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzM
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLHostProcessor.lambda$processResult$10();
                        }
                    });
                    processMsg(6, new AVMDLDNSInfo(this.mBackUpType, aVMDLDNSInfo.mHost, (String) null, 0L, (String) null, aVMDLDNSInfo.mTaskType));
                }
            } else {
                i2++;
                if (i2 >= 2) {
                    break;
                }
            }
        }
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzB
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$processResult$11(i, aVMDLDNSInfo);
            }
        });
    }

    private BaseDNS createDNSParser(final String str, final int i, int i2, int i3) {
        try {
            CreateConstructor createConstructor = AVMDLDNSManager.getInstance().getCreateConstructor(i);
            if (createConstructor != null) {
                return createConstructor.createDns(str, null, i, this.mHandler, i3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLHostProcessor", "createDNSParser", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i == 4 && AVMDLDNSParser.mCustomHttpDNSParser != null) {
            AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzR
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHostProcessor.lambda$createDNSParser$19(str, i);
                }
            });
            return new CustomHTTPDNS(str, this.mHandler, i3);
        }
        AVMDLLog.d("AVMDLHostProcessor", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzE
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLHostProcessor.lambda$createDNSParser$20(str, i);
            }
        });
        return new LocalDNS(i, str, this.mHandler, i3);
    }

    public AVMDLHostProcessor(String str, Handler handler, int i, int i2, int i3, int i4) {
        this.mMainType = i;
        this.mBackUpType = i2;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i3;
        this.mEnableParallel = i4;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        int i5 = 0;
        do {
            this.mParsers[i5] = null;
            i5++;
        } while (i5 < 2);
        int i6 = 0;
        do {
            this.mStates[i6] = 0;
            i6++;
        } while (i6 < 2);
        this.mListeners = new HashMap<>();
    }

    public AVMDLHostProcessor(String str, Handler handler, int i, int i2, int i3, int i4, int i5) {
        this.mMainType = i;
        this.mBackUpType = i2;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i3;
        this.mBackUpDelayedTimeForExpiredCache = i5;
        this.mEnableParallel = i4;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        int i6 = 0;
        do {
            this.mParsers[i6] = null;
            i6++;
        } while (i6 < 2);
        int i7 = 0;
        do {
            this.mStates[i7] = 0;
            i7++;
        } while (i7 < 2);
        this.mListeners = new HashMap<>();
    }
}
