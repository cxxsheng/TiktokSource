package com.ss.android.ugc.aweme.bullet.impl;

import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.lynx.IKitDynamicService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes26.dex */
public final class BulletKitDynamicService extends BaseBulletService implements IKitDynamicService {
    public final String TAG = "BulletKitDynamicService";
    public boolean doInstall;
    public boolean hasInit;

    /* loaded from: classes20.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KitType.values().length];
            try {
                iArr[KitType.LYNX.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.BulletKitDynamicService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean checkLynxInitialized(KitType kitType) {
        if (!this.hasInit) {
            this.hasInit = true;
            install(kitType);
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.IKitDynamicService
    public boolean checkInstalled(KitType type) {
        ILynxService iLynxServiceLIZLLL;
        Intrinsics.checkNotNullParameter(type, "type");
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] != 1 || ((iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL()) != null && iLynxServiceLIZLLL.isPluginLoaded() && checkLynxInitialized(type))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.IKitDynamicService
    public void install(KitType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.doInstall) {
            return;
        }
        this.doInstall = true;
        ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (iLynxServiceLIZLLL != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            iLynxServiceLIZLLL.LIZIZ((Application) applicationContext, null);
        }
        this.doInstall = false;
    }
}
