package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import X.C2246251CpA;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class InnerPushManagerWrapper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            IMLog2.LJIIL(IMModuleTag.INNER_PUSH, "hideNotification");
            C2246251CpA.f.hideShowingInnerPush();
            return;
        }
        ImInnerPushManager.INSTANCE.hideNotification();
    }

    public static void LIZIZ() {
        Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.1Cot
            @Override // bolts.Continuation
            public final Object then(Task task) {
                IMLog.i("InnerNoticePushManager", "init");
                if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
                    C2246251CpA c2246251CpA = C2246251CpA.a;
                } else {
                    ImInnerPushManager imInnerPushManager = ImInnerPushManager.INSTANCE;
                }
                NoticeInnerPushManager noticeInnerPushManager = NoticeInnerPushManager.INSTANCE;
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        if (InnerPushOptExp.INSTANCE.optClassPreload()) {
            InnerPushService.createIInnerPushServicebyMonsterPlugin(false).preload(AFLambdaS346S0000000_48.get$arr$(323));
        }
    }
}
