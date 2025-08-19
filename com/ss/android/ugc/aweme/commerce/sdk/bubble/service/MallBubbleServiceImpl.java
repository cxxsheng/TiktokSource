package com.ss.android.ugc.aweme.commerce.sdk.bubble.service;

import X.C1FB1;
import X.C1FB8;
import X.C1FB9;
import X.C1FBA;
import X.C2306731FAu;
import Y.AConsumerS137S0100000_50;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallAbstractBubbleResult;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.api.MallBubbleGetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.MallMessageCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete.MallMessageDelegateV1;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallBubbleServiceImpl implements IMallBubbleService {
    public static volatile MallBubbleServiceImpl LIZ;

    public static MallBubbleServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (MallBubbleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MallBubbleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZ() {
        MallBubbleManager.LIZ.getClass();
        MallBubbleManager.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LJ(long j, String messageData) {
        Intrinsics.checkNotNullParameter(messageData, "messageData");
        MallBubbleManager.LIZ.getClass();
        if (messageData.length() != 0) {
            try {
                MallBubbleMessage mallBubbleMessage = (MallBubbleMessage) GsonUtil.fromJson(messageData, MallBubbleMessage.class);
                if (mallBubbleMessage != null) {
                    ALog.i("mall_message", "onReceiveMessage, bizId=" + j + ", data=" + messageData + ", bubbleId=" + mallBubbleMessage.hashCode());
                    if (mallBubbleMessage.shoRedTextBadge()) {
                        MallBubbleManager.LJIIJ(mallBubbleMessage);
                    } else {
                        MallBubbleManager.LJIIIZ(mallBubbleMessage);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.bub.mal11", "hbubme", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZIZ(long j, String str) {
        ConcurrentLinkedQueue<String> concurrentLinkedQueue;
        MallMessageCenter mallMessageCenter = MallMessageCenter.a;
        if (str.length() != 0) {
            try {
                mallMessageCenter.LJ();
                MallBubbleMessage mallBubbleMessage = (MallBubbleMessage) GsonUtil.fromJson(str, MallBubbleMessage.class);
                if (mallBubbleMessage != null) {
                    ALog.i("mall_message", "onReceiveMessage, bizId=" + j + ", data=" + mallBubbleMessage.getLogMessage());
                    String strLIZJ = MallMessageCenter.LIZJ(mallBubbleMessage);
                    ConcurrentHashMap<String, ConcurrentLinkedQueue<String>> concurrentHashMap = MallMessageCenter.b;
                    if (concurrentHashMap.containsKey(strLIZJ) && (concurrentLinkedQueue = concurrentHashMap.get(strLIZJ)) != null && concurrentLinkedQueue.contains(mallBubbleMessage.getMsgUniqueId())) {
                        ALog.i("mall_message", "MallMessageCenter, onReceiveMessage, discard repeated message, bubbleId=" + mallBubbleMessage.hashCode());
                        C2306731FAu.LIZIZ(mallBubbleMessage, MallAbstractBubbleResult.SAME_UNIQUE_ID);
                        return;
                    }
                    MallMessageCenter.LIZIZ(MallMessageCenter.LIZJ(mallBubbleMessage), mallBubbleMessage.getMsgUniqueId());
                    if (!MallMessageCenter.f) {
                        if (!MallMessageCenter.g) {
                            MallMessageCenter.g = true;
                            Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
                            if (mainThreadHandler != null) {
                                mainThreadHandler.postDelayed(new Runnable() { // from class: X.1FB6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MallMessageCenter.f = true;
                                        final C1FB8 c1fb8 = MallMessageCenter.i;
                                        Iterator<MallBubbleMessage> it = c1fb8.LIZIZ.LIZIZ.iterator();
                                        while (it.hasNext()) {
                                            final MallBubbleMessage next = it.next();
                                            ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete.MallMessageDelegateV0$startHandleMessage$1$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Observable observableSubscribeOn;
                                                    Observable observableObserveOn;
                                                    MallBubbleGetAPI.LIZ.getClass();
                                                    Observable observableLIZJ = C1FB1.LIZJ(Integer.valueOf(next.getMsgType()), Integer.valueOf(next.getMsgSubType()), Integer.valueOf(C1FB1.LIZIZ()), C1FB1.LIZ(), next.getExtra());
                                                    if (observableLIZJ != null && (observableSubscribeOn = observableLIZJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                                        observableObserveOn.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(next, c1fb8, 28), 33), new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(c1fb8, next, 29), 33));
                                                    }
                                                    MallBubbleMessage mallBubbleMessage2 = next;
                                                    Intrinsics.checkNotNull(mallBubbleMessage2);
                                                    C2306731FAu.LIZIZ(mallBubbleMessage2, MallAbstractBubbleResult.SUCCESS);
                                                }
                                            });
                                        }
                                    }
                                }, PageSessionHandleDelay.DEFAULT);
                            }
                        }
                        C1FB8 c1fb8 = MallMessageCenter.i;
                        c1fb8.getClass();
                        int msgType = mallBubbleMessage.getMsgType();
                        int msgSubType = mallBubbleMessage.getMsgSubType();
                        if (msgType == 1 && (msgSubType == 3 || msgSubType == 5 || msgSubType == 6)) {
                            c1fb8.LIZIZ.LIZ(mallBubbleMessage);
                        }
                    } else {
                        MallMessageDelegateV1 mallMessageDelegateV1 = MallMessageCenter.h;
                        mallMessageDelegateV1.getClass();
                        mallMessageDelegateV1.LIZIZ.LIZ(mallBubbleMessage);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mes.mal8", "orec1me", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZJ(int i, String toastText, String productId) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Intrinsics.checkNotNullParameter(productId, "productId");
        C1FBA c1fba = new C1FBA();
        c1fba.LJFF = "5";
        c1fba.LJI = toastText;
        c1fba.LJ = "TEMAI";
        c1fba.LIZIZ("enter_from", "homepage_hot");
        c1fba.LIZIZ("ad_type", String.valueOf(i));
        c1fba.LIZIZ("product_id", productId);
        c1fba.LJI();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZLLL(int i, String toastText, String productId) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Intrinsics.checkNotNullParameter(productId, "productId");
        C1FB9 c1fb9 = new C1FB9();
        c1fb9.LJFF = "5";
        c1fb9.LJI = toastText;
        c1fb9.LJ = "TEMAI";
        c1fb9.LIZIZ("enter_from", "homepage_hot");
        c1fb9.LIZIZ("ad_type", String.valueOf(i));
        c1fb9.LIZIZ("product_id", productId);
        c1fb9.LJI();
    }
}
