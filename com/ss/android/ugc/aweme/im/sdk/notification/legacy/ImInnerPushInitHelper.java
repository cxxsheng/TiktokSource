package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C1355370lGW;
import X.C1754270vdu;
import X.C2245551Co2;
import X.InterfaceC1237800iCt;
import android.os.SystemClock;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.InnerPushHandlerServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeFollowInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind.StreakRemindInnerPushHander;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;

/* loaded from: classes44.dex */
public final class ImInnerPushInitHelper {
    public static boolean LIZ;

    public static void LIZ() {
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_module_load");
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_request");
        C1754270vdu.LIZIZ().LJJJJZ();
        if (IMServiceInitOptAB.LJFF()) {
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.setNeedHandlerListener(new ALambdaS879S0100000_48(iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin, 283));
        } else {
            LIZIZ();
        }
        final AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(291);
        if (IMServiceInitOptAB.LJFF()) {
            PlatformAbility.LIZIZ.getLego().LJI(new InterfaceC1237800iCt() { // from class: X.0vUL
                @Override // X.InterfaceC1237800iCt
                public final TriggerTypeStub triggerType() {
                    return TriggerTypeStub.TASK_BOOT_FINISH;
                }

                @Override // X.InterfaceC1237800iCt
                public final WorkTypeStub type() {
                    return WorkTypeStub.BOOT_FINISH;
                }

                @Override // X.InterfaceC1237800iCt
                public final void run() {
                    aFLambdaS346S0000000_48.invoke();
                }

                @Override // X.InterfaceC1237800iCt
                public final int targetProcess() {
                    C1748310vUI.LIZ();
                    return 233832311;
                }
            });
        } else {
            aFLambdaS346S0000000_48.invoke();
        }
    }

    public static void LIZIZ() {
        IInnerPushHandlerService iInnerPushHandlerServiceLIZ;
        List<AbsBaseInnerPushHandler> arrayList;
        if (LIZ) {
            return;
        }
        LIZ = true;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInnerPushHandlerService.class, false);
        if (serviceFromMap != null) {
            iInnerPushHandlerServiceLIZ = (IInnerPushHandlerService) serviceFromMap;
        } else {
            iInnerPushHandlerServiceLIZ = InnerPushHandlerServiceImpl.LIZ();
        }
        if (iInnerPushHandlerServiceLIZ == null || (arrayList = iInnerPushHandlerServiceLIZ.getHandler()) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(new BirthDayWishPushHandler());
        arrayList.add(new QRCodeFollowInnerPushHandler());
        arrayList.add(new PromoteFollowInnerPushHandler());
        arrayList.add(new C2245551Co2());
        arrayList.add(new StreakRemindInnerPushHander());
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        if (iLegouBizServiceLJJIJLIJ != null) {
            iLegouBizServiceLJJIJLIJ.LJJIJL();
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerInnerPushHandler((AbsBaseInnerPushHandler) it.next());
        }
    }
}
