package com.bytedance.ug.sdk.luckycat.container;

import X.AbstractC1161020gD3;
import X.C1157010g6a;
import X.C1160410gC4;
import X.InterfaceC1161120gDD;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.init.TaskStyle;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyCatBulletLynxEnvWaitTask extends AbstractC1161020gD3 {
    public final C1157010g6a LIZ = new C1157010g6a();

    @Override // X.AbstractC1161020gD3
    public final String LIZLLL() {
        return "LuckyCatBulletLynxEnvWaitTask";
    }

    @Override // X.AbstractC1161020gD3
    public final TaskStyle LIZIZ() {
        return TaskStyle.Sync;
    }

    @Override // X.AbstractC1161020gD3
    public final Function1<InterfaceC1161120gDD, Unit> LIZ() {
        return new ALambdaS909S0100000_25(this, 37);
    }

    @Override // X.AbstractC1161020gD3
    public final Boolean LIZJ() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        boolean zIsLynxInited = luckyCatConfigManager.isLynxInited();
        if (zIsLynxInited) {
            LJFF();
        }
        return Boolean.valueOf(zIsLynxInited);
    }

    public static void LJFF() {
        Class<?> cls;
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IBulletService iBulletService = companion.instance().get("BDUG_BID", ILynxKitService.class);
        if (iBulletService != null && Intrinsics.areEqual("BDUG_BID", iBulletService.getBid())) {
            C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", "BDUG_BID has registered");
            return;
        }
        IBulletService iBulletService2 = companion.instance().get(ILynxKitService.class);
        if (iBulletService2 != null) {
            cls = iBulletService2.getClass();
        } else {
            cls = null;
        }
        if (cls != null) {
            try {
                IServiceCenter iServiceCenterInstance = companion.instance();
                Object objNewInstance = cls.newInstance();
                Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "lynxKitServiceImplClazz.newInstance()");
                iServiceCenterInstance.bind("BDUG_BID", ILynxKitService.class, (IBulletService) objNewInstance);
                C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", "add kitService success from default bid");
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxEnvWaitTask", "tryInitLynxKitService", "java/lang/Throwable", ProfileManager.VERSION);
                C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", th.getMessage());
                return;
            }
        }
        C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", "default kit service lynx kit service is null");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.LynxKitService");
            IServiceCenter iServiceCenterInstance2 = companion.instance();
            Object objNewInstance2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            if (objNewInstance2 != null) {
                iServiceCenterInstance2.bind("BDUG_BID", ILynxKitService.class, (ILynxKitService) objNewInstance2);
                C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", "add kitService success from class loader");
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.lynx.ILynxKitService");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.LuckyCatBulletLynxEnvWaitTask", "tryInitLynxKitService", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZJ("LuckyCatBulletLynxEnvWaitTask", th2.getMessage());
        }
    }
}
