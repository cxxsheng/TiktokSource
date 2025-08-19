package com.bytedance.push.client.intelligence;

import X.AbstractC440820HAf;
import X.C0HC1;
import X.C0HC2;
import X.C0HTK;
import X.C0HZ3;
import X.C0HZA;
import X.C440770HAa;
import X.C443750HLm;
import X.C443810HLs;
import X.C448020Han;
import X.C448040Hap;
import X.C448070Has;
import X.C448210Hb6;
import X.C448430HbS;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.client.ai.IClientAICallback;
import com.bytedance.android.service.manager.client.ai.IClientAiExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.interfaze.IClientIntelligenceService;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ClientIntelligenceServiceImpl extends AbstractC440820HAf implements IClientIntelligenceService, Handler.Callback, IClientAICallback {
    public final int MSG_WHAT_CHECK_CLIENT_STATUS;
    public final int MSG_WHAT_SHOW_CACHED_MESSAGE;
    public final int MSG_WHAT_SHOW_NOTIFICATION_AFTER_TIMEOUT;
    public final String TAG;
    public AsyncContext _async_context;
    public C0HC2 mClientIntelligenceEventService;
    public C448040Hap mClientIntelligenceSettingsModel;
    public Context mContext;
    public boolean mCurIsHighCtr;
    public boolean mCurIsLowCtr;
    public Handler mHandler;
    public KeyguardManager mKeyguardManager;
    public long mLastJudgeHighCtrTimeStamp;
    public long mLastJudgeLowCtrTimeStamp;
    public int mMonitorNotificationBarSupportLevel;
    public int mMonitorUserPresentSupportLevel;
    public PowerManager mPowerManager;
    public final Map<Long, C443810HLs> mPushNotificationMessageMapNeedToShow;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_push_client_intelligence_ClientIntelligenceServiceImpl_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService
    public C448210Hb6 getLocalPushClientIntelligenceSettings() {
        return getClientIntelligenceSettings().LJIILJJIL;
    }

    @Override // com.bytedance.push.interfaze.IClientIntelligenceService
    public C448040Hap getClientIntelligenceSettings() {
        if (this.mClientIntelligenceSettingsModel == null) {
            this.mClientIntelligenceSettingsModel = ((PushOnlineSettings) C0HTK.LIZ(this.mContext, PushOnlineSettings.class)).getClientIntelligenceSettings();
        }
        return this.mClientIntelligenceSettingsModel;
    }

    @Override // com.bytedance.push.interfaze.IClientIntelligenceService
    public boolean enableClientIntelligencePushShow() {
        if (!getClientIntelligenceSettings().LIZJ) {
            return false;
        }
        if (ToolUtils.LJJIFFI(this.mContext) && getClientIntelligenceSettings().LJIIIZ == 2 && !PushServiceManager.get().getIClientAiExternalService().isClientAiReady()) {
            this.mClientIntelligenceEventService.onClientAiParalysisEvent();
            return false;
        }
        return true;
    }

    public void checkClientStatusForMessageShow() {
        if (curIsLowCtr()) {
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[checkClientStatusForMessageShow] cur is low ctr");
            if (this.mPushNotificationMessageMapNeedToShow.size() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[checkClientStatusForMessageShow] message need to show size is not 0, send next MSG_WHAT_CHECK_CLIENT_STATUS delay ");
                sb.append(getClientIntelligenceSettings().LJ);
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
                QmiHandler.removeMessages2(this.mHandler, 2091558);
                this.mHandler.sendEmptyMessageDelayed(2091558, getClientIntelligenceSettings().LJ);
                return;
            }
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[checkClientStatusForMessageShow]  message need to show size is 0, cancel all MSG_WHAT_CHECK_CLIENT_STATUS");
            QmiHandler.removeMessages2(this.mHandler, 2091558);
            return;
        }
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[checkClientStatusForMessageShow] cur is not low ctr, show the cached message");
        synchronized (this.mPushNotificationMessageMapNeedToShow) {
            showMessageWithInterval(this.mPushNotificationMessageMapNeedToShow.keySet());
        }
    }

    @Override // com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService
    public boolean curIsHighCtr() throws InterruptedException {
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "start judge curIsHighCtr or not");
        if (System.currentTimeMillis() - this.mLastJudgeHighCtrTimeStamp < getLocalPushClientIntelligenceSettings().c) {
            return this.mCurIsHighCtr;
        }
        this.mLastJudgeHighCtrTimeStamp = System.currentTimeMillis();
        this.mCurIsHighCtr = false;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        FeatureCollectionHelper.getInstance(this.mContext).getFeatureForLocalPush(new C448070Has(this, countDownLatch));
        try {
            countDownLatch.await(C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZLLL + 1000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.cli.intelligence.ClientIntelligenceServiceImpl", "curIsHighCtr", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.mCurIsHighCtr;
    }

    @Override // com.bytedance.push.interfaze.IClientIntelligenceService
    public boolean curIsLowCtr() throws InterruptedException {
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "start judge curIsLowCtr or not");
        if (ToolUtils.LJFF() - this.mLastJudgeLowCtrTimeStamp < getClientIntelligenceSettings().LJ) {
            return this.mCurIsLowCtr;
        }
        this.mLastJudgeLowCtrTimeStamp = ToolUtils.LJFF();
        this.mCurIsLowCtr = false;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        FeatureCollectionHelper.getInstance(this.mContext).getFeatureForPushShow(new C448020Han(this, countDownLatch));
        try {
            countDownLatch.await(C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZLLL + 1000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.cli.intelligence.ClientIntelligenceServiceImpl", "curIsLowCtr", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.mCurIsLowCtr;
    }

    @Override // X.AbstractC440820HAf
    public void onNotificationBarPull() {
        if (this.mMonitorNotificationBarSupportLevel < 1) {
            this.mMonitorNotificationBarSupportLevel = 1;
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[onUserPresent] update  monitorNotificationBarSupportLevel to support");
            ((LocalSettings) C0HTK.LIZ(this.mContext, LocalSettings.class)).LJIIIZ();
        }
        synchronized (this.mPushNotificationMessageMapNeedToShow) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, C443810HLs> entry : this.mPushNotificationMessageMapNeedToShow.entrySet()) {
                C448040Hap clientIntelligenceSettings = getClientIntelligenceSettings();
                int i = entry.getValue().LJJ().D;
                clientIntelligenceSettings.getClass();
                if (C448040Hap.LIZ(i)) {
                    arrayList.add(entry.getKey());
                }
            }
            if (arrayList.size() > 0) {
                showMessageWithInterval(arrayList);
            }
        }
    }

    @Override // X.AbstractC440820HAf
    public void onUserPresent() {
        if (this.mMonitorUserPresentSupportLevel < 1) {
            this.mMonitorUserPresentSupportLevel = 1;
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[onUserPresent] update  monitorUserPresentSupportLevel to support");
            ((LocalSettings) C0HTK.LIZ(this.mContext, LocalSettings.class)).LJJJI();
        }
        synchronized (this.mPushNotificationMessageMapNeedToShow) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, C443810HLs> entry : this.mPushNotificationMessageMapNeedToShow.entrySet()) {
                C448040Hap clientIntelligenceSettings = getClientIntelligenceSettings();
                int i = entry.getValue().LJJ().D;
                clientIntelligenceSettings.getClass();
                if ((i & 2) == 2) {
                    arrayList.add(entry.getKey());
                }
            }
            if (arrayList.size() > 0) {
                showMessageWithInterval(arrayList);
            }
        }
    }

    @Override // com.bytedance.push.interfaze.IClientIntelligenceService
    public void onPushStart() {
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[onPushStart] handle message that not shown");
        if (!getClientIntelligenceSettings().LIZJ) {
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[onPushStart] enableClientIntelligencePushShow is false,need't handle cache message that not show");
            return;
        }
        List<C443810HLs> listLIZJ = C443750HLm.LIZLLL(this.mContext).LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPushStart] allMessageNotShown size is ");
        ArrayList arrayList = (ArrayList) listLIZJ;
        sb.append(arrayList.size());
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        if (arrayList.size() > 0) {
            long jLJFF = ToolUtils.LJFF();
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C443810HLs c443810HLs = (C443810HLs) it.next();
                PushBody pushBodyLJJ = c443810HLs.LJJ();
                C448040Hap clientIntelligenceSettings = getClientIntelligenceSettings();
                int i = pushBodyLJJ.D;
                clientIntelligenceSettings.getClass();
                if (!C448040Hap.LIZ(i)) {
                    C448040Hap clientIntelligenceSettings2 = getClientIntelligenceSettings();
                    int i2 = pushBodyLJJ.D;
                    clientIntelligenceSettings2.getClass();
                    if ((i2 & 2) != 2) {
                        if (jLJFF - c443810HLs.c > getClientIntelligenceSettings().LJFF) {
                            synchronized (this.mPushNotificationMessageMapNeedToShow) {
                                this.mPushNotificationMessageMapNeedToShow.put(Long.valueOf(c443810HLs.c), c443810HLs);
                            }
                            arrayList2.add(Long.valueOf(c443810HLs.c));
                        } else {
                            showPushWithClientIntelligenceStrategy(c443810HLs, true);
                        }
                    }
                }
                C448040Hap clientIntelligenceSettings3 = getClientIntelligenceSettings();
                int i3 = pushBodyLJJ.D;
                clientIntelligenceSettings3.getClass();
                if (C448040Hap.LIZ(i3)) {
                    pushBodyLJJ.s = "";
                }
                synchronized (this.mPushNotificationMessageMapNeedToShow) {
                    this.mPushNotificationMessageMapNeedToShow.put(Long.valueOf(c443810HLs.c), c443810HLs);
                }
                arrayList2.add(Long.valueOf(c443810HLs.c));
            }
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hb8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.showMessageWithInterval(arrayList2);
                }
            }, getClientIntelligenceSettings().LJI);
        }
    }

    @Override // com.bytedance.android.service.manager.client.ai.IClientAICallback
    public void onPushShow(final long j) {
        ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0HLr
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #4 {all -> 0x00e9, blocks: (B:31:0x00a3, B:42:0x00c3, B:43:0x00c9, B:32:0x00aa, B:17:0x007d, B:30:0x009f, B:39:0x00be, B:40:0x00c1, B:19:0x0082, B:29:0x0091), top: B:63:0x0047, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
            /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC443800HLr.run():void");
            }
        });
    }

    public boolean com_bytedance_push_client_intelligence_ClientIntelligenceServiceImpl_fork_by_async_handleMessage(Message message) {
        switch (message.what) {
            case 2091558:
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[handleMessage of MSG_WHAT_CHECK_CLIENT_STATUS] start check cur client status ");
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HbN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.checkClientStatusForMessageShow();
                    }
                });
                return true;
            case 2091559:
                long jLongValue = ((Long) message.obj).longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[handleMessage of MSG_WHAT_SHOW_NOTIFICATION_AFTER_TIMEOUT] show message ");
                sb.append(jLongValue);
                sb.append(" because timeout");
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
                showCachedMessage(jLongValue);
                return true;
            case 2091560:
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[handleMessage of MSG_WHAT_SHOW_CACHED_MESSAGE] show message ");
                showCachedMessage(((Long) message.obj).longValue());
                return false;
            default:
                return false;
        }
    }

    public void showMessageWithInterval(Collection<Long> collection) {
        long j = 0;
        int i = 1;
        for (Long l : collection) {
            if (i > getClientIntelligenceSettings().LJIIIIZZ) {
                j += getClientIntelligenceSettings().LJII;
            }
            Message messageObtainMessage = this.mHandler.obtainMessage(2091560, l);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[checkClientStatusForMessageShow] show ");
            sb.append(l);
            sb.append(" after ");
            sb.append(j);
            sb.append(" mill");
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
            this.mHandler.sendMessageDelayed(messageObtainMessage, j);
            i++;
        }
    }

    public ClientIntelligenceServiceImpl(Context context) {
        super(context);
        this.TAG = "CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl";
        this.mPushNotificationMessageMapNeedToShow = new LinkedHashMap();
        this.MSG_WHAT_CHECK_CLIENT_STATUS = 2091558;
        this.MSG_WHAT_SHOW_NOTIFICATION_AFTER_TIMEOUT = 2091559;
        this.MSG_WHAT_SHOW_CACHED_MESSAGE = 2091560;
        this.mContext = context;
        C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
        c440770HAaLIZJ.LIZ(this);
        this.mHandler = c440770HAaLIZJ.a;
        this.mClientIntelligenceEventService = new C0HC1();
        if (getClientIntelligenceSettings().LJIIIZ == 2) {
            PushServiceManager.get().getIClientAiExternalService().registerClientAICallback(this);
            return;
        }
        if (getClientIntelligenceSettings().LJIIIZ != 1) {
            return;
        }
        LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(this.mContext, LocalSettings.class);
        this.mMonitorNotificationBarSupportLevel = localSettings.LLILZLL();
        this.mMonitorUserPresentSupportLevel = localSettings.LJLJJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ClientIntelligenceServiceImpl] mMonitorNotificationBarSupportLevel is ");
        sb.append(this.mMonitorNotificationBarSupportLevel);
        sb.append(" mMonitorUserPresentSupportLevel is ");
        sb.append(this.mMonitorUserPresentSupportLevel);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        startMonitorNotificationBarPull();
        startMonitorScreenOn();
        if (getClientIntelligenceSettings().LJIIL) {
            startMonitorSystemBroadCastForUnDoze();
        }
        if ((getClientIntelligenceSettings().LJIIJ & 2) != 2) {
            return;
        }
        this.mKeyguardManager = (KeyguardManager) this.mContext.getSystemService("keyguard");
        this.mPowerManager = (PowerManager) this.mContext.getSystemService("power");
    }

    private void showCachedMessage(long j) {
        C443810HLs c443810HLs;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showCachedMessage] localMessageId is  ");
        sb.append(j);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        synchronized (this.mPushNotificationMessageMapNeedToShow) {
            c443810HLs = this.mPushNotificationMessageMapNeedToShow.get(Long.valueOf(j));
            this.mPushNotificationMessageMapNeedToShow.remove(Long.valueOf(j));
        }
        if (c443810HLs != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[showCachedMessage] finally show message: ");
            sb2.append(j);
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb2));
            C448040Hap clientIntelligenceSettings = getClientIntelligenceSettings();
            int i = c443810HLs.LJJ().D;
            clientIntelligenceSettings.getClass();
            if ((i & 2) == 2) {
                str = "screen_on";
            } else {
                C448040Hap clientIntelligenceSettings2 = getClientIntelligenceSettings();
                int i2 = c443810HLs.LJJ().D;
                clientIntelligenceSettings2.getClass();
                if (C448040Hap.LIZ(i2)) {
                    str = "notification_bar";
                } else {
                    str = null;
                }
            }
            showNotification(c443810HLs.a, c443810HLs.LJJ(), c443810HLs.e, str);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[showCachedMessage] message with localMessageId ");
        sb3.append(j);
        sb3.append(" is null");
        C0HZA.LJ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb3));
    }

    public void showPushWithOldClientIntelligencePersonalStrategy(C443810HLs c443810HLs) {
        if (!curIsLowCtr()) {
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread] cur is not  low ctr, show notification directly");
            showNotification(c443810HLs.a, c443810HLs.LJJ(), c443810HLs.e);
            return;
        }
        long j = c443810HLs.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showPushWithClientIntelligenceStrategyOnChildThread] cur is low ctr, put ");
        sb.append(j);
        sb.append(" to mPushNotificationMessageMapNeedToShow");
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        synchronized (this.mPushNotificationMessageMapNeedToShow) {
            this.mPushNotificationMessageMapNeedToShow.put(Long.valueOf(j), c443810HLs);
            if (this.mPushNotificationMessageMapNeedToShow.size() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[showPushWithClientIntelligenceStrategyOnChildThread] send  MSG_WHAT_CHECK_CLIENT_STATUS delay ");
                sb2.append(getClientIntelligenceSettings().LJ);
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb2));
                this.mHandler.sendEmptyMessageDelayed(2091558, getClientIntelligenceSettings().LJ);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[showPushWithClientIntelligenceStrategyOnChildThread] send MSG_WHAT_SHOW_NOTIFICATION_AFTER_TIMEOUT for  ");
        sb3.append(j);
        sb3.append(" delay ");
        sb3.append(getClientIntelligenceSettings().LJFF);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb3));
        Message messageObtainMessage = this.mHandler.obtainMessage(2091559, Long.valueOf(j));
        long jLJFF = getClientIntelligenceSettings().LJFF - (ToolUtils.LJFF() - c443810HLs.c);
        if (jLJFF < 0) {
            jLJFF = 0;
        }
        this.mHandler.sendMessageDelayed(messageObtainMessage, jLJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private X.C448430HbS showPushWithOldClientIntelligencePersonalStrategyV2(X.C443810HLs r11) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.client.intelligence.ClientIntelligenceServiceImpl.showPushWithOldClientIntelligencePersonalStrategyV2(X.0HLs):X.0HbS");
    }

    public void showPushWithClientIntelligenceModelStrategy(C443810HLs c443810HLs, boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showPushWithClientIntelligenceModelStrategy] isRetry:");
        sb.append(z);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        IClientAiExternalService iClientAiExternalService = PushServiceManager.get().getIClientAiExternalService();
        c443810HLs.getClass();
        JSONObject jSONObject = new JSONObject();
        c443810HLs.add(jSONObject, "run_type", "show_push");
        c443810HLs.add(jSONObject, "client_time", System.currentTimeMillis());
        c443810HLs.add(jSONObject, "expire_time", c443810HLs.d);
        c443810HLs.add(jSONObject, "rule_id", c443810HLs.h.b);
        c443810HLs.add(jSONObject, "rule_id64", c443810HLs.h.c);
        c443810HLs.add(jSONObject, "client_feature", PushServiceManager.get().getPushExternalService().getClientFeatureService().getClientFeatureSync("pitaya"));
        iClientAiExternalService.runTask(jSONObject);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[showPushWithClientIntelligenceModelStrategy] finish isRetry:");
        sb2.append(z);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.push.interfaze.IClientIntelligenceService
    public C448430HbS showPushWithClientIntelligenceStrategy(final C443810HLs c443810HLs, final boolean z) {
        C448430HbS c448430HbS = new C448430HbS();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showPushWithClientIntelligenceStrategyOnChildThread] localMessageId is ");
        sb.append(c443810HLs.c);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        if (!enableClientIntelligencePushShow()) {
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread] enableClientIntelligencePushShow is false, show notification directly");
            showNotification(c443810HLs.a, c443810HLs.LJJ(), c443810HLs.e, false);
            c448430HbS.LIZIZ = false;
            c448430HbS.LIZJ = "enableClientIntelligencePushShow is false";
            return c448430HbS;
        }
        if (getClientIntelligenceSettings().LJIIIZ == 1) {
            if (getClientIntelligenceSettings().LJIIJ == 0) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hb2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread]show notification with default personal strategy");
                        this.b.showPushWithOldClientIntelligencePersonalStrategy(c443810HLs);
                    }
                });
                c448430HbS.LIZIZ = true;
                c448430HbS.LIZJ = "success";
                return c448430HbS;
            }
            if (!C448040Hap.LIZ(getClientIntelligenceSettings().LJIIJ) && (getClientIntelligenceSettings().LJIIJ & 2) != 2) {
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread] CLIENT_INTELLIGENCE_SUB_MODE is invalid, show notification directly");
                showNotification(c443810HLs.a, c443810HLs.LJJ(), c443810HLs.e, false);
                c448430HbS.LIZIZ = false;
                c448430HbS.LIZJ = "no legal client intelligence sub mode";
                return c448430HbS;
            }
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread]show notification with  personal strategy v2");
            return showPushWithOldClientIntelligencePersonalStrategyV2(c443810HLs);
        }
        if (getClientIntelligenceSettings().LJIIIZ == 2) {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hb3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread]show notification with model");
                    this.c.showPushWithClientIntelligenceModelStrategy(c443810HLs, z);
                }
            });
            c448430HbS.LIZIZ = true;
            c448430HbS.LIZJ = "success";
            return c448430HbS;
        }
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showPushWithClientIntelligenceStrategyOnChildThread] show notification for  backup");
        showNotification(c443810HLs.a, c443810HLs.LJJ(), c443810HLs.e, false);
        c448430HbS.LIZIZ = false;
        c448430HbS.LIZJ = "back up show notification";
        return c448430HbS;
    }

    private void showNotification(int i, PushBody pushBody, boolean z) {
        showNotification(i, pushBody, z, true);
    }

    public void showNotification(int i, PushBody pushBody, boolean z, boolean z2) {
        showNotification(i, pushBody, z, z2, null);
    }

    private void showNotification(int i, PushBody pushBody, boolean z, String str) {
        showNotification(i, pushBody, z, true, str);
    }

    private void showNotification(int i, PushBody pushBody, boolean z, boolean z2, String str) {
        boolean z3;
        if (pushBody.B < System.currentTimeMillis()) {
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "[showNotification] message expired , not show !");
            z3 = true;
        } else {
            z3 = false;
        }
        ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJIIIZ(i, pushBody, z, z2, z3, str, -1L);
    }
}
