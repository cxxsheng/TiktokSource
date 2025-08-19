package com.ss.android.ugc.aweme.innerpush.services;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.push.PushBody;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.innerpush.PushBodyConvert;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.MockMarketingInnerPushContent;
import com.ss.android.ugc.aweme.innerpush.handler.MarketingMockPushHandler;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager;
import com.ss.android.ugc.aweme.innerpush.pull.InnerPushPullManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushPortingService implements IInnerPushPortingService {
    public static volatile InnerPushPortingService singletonServiceImplInstanceOfSPI;

    public static InnerPushPortingService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (InnerPushPortingService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new InnerPushPortingService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void delayTriggerByNative() {
        InnerPushPullManager.INSTANCE.delayPullRequest();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public boolean hasPulledWhenColdStart() {
        return InnerPushPullManager.INSTANCE.hasPulledWhenColdStart();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void pullInnerPush(String str) {
        InnerPushPullManager.INSTANCE.triggerPull(str);
    }

    public static IInnerPushPortingService createIInnerPushPortingServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInnerPushPortingService.class, z);
        if (serviceFromMap != null) {
            return (IInnerPushPortingService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void tryShowMarketingMockPush(MockMarketingInnerPushContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        MarketingMockPushHandler.tryShowMarketingMockPush(content);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void onGetInnerPushMessage(final InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        message.setSourceType("push");
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (Intrinsics.areEqual(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, Looper.myLooper()) && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
            InnerPushManager.INSTANCE.onGetInnerPushMessage(message);
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.services.InnerPushPortingService$onGetInnerPushMessage$$inlined$runOnUIThread$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InnerPushManager.INSTANCE.onGetInnerPushMessage(message);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void onReceiveInnerPush(PushBody pushBody) {
        final InnerPushMessage innerPushMessageCovertPushBody = PushBodyConvert.INSTANCE.covertPushBody(pushBody);
        if (innerPushMessageCovertPushBody == null) {
            return;
        }
        innerPushMessageCovertPushBody.setSourceType("push");
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (Intrinsics.areEqual(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, Looper.myLooper()) && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
            InnerPushManager.INSTANCE.onGetInnerPushMessage(innerPushMessageCovertPushBody);
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.services.InnerPushPortingService$onReceiveInnerPush$$inlined$runOnUIThread$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InnerPushManager.INSTANCE.onGetInnerPushMessage(innerPushMessageCovertPushBody);
                }
            });
        }
    }
}
