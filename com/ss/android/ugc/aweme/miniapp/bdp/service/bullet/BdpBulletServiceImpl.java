package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpBulletServiceImpl extends com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl {
    public final String f = "BdpLynxServiceImpl";
    public volatile boolean g;

    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl, com.tt.miniapp.lynx.BdpBulletService
    public final Class<? extends Activity> getBulletContainerActivityClass() {
        return BulletService.createIBulletServicebyMonsterPlugin(false).getBulletContainerActivityClass();
    }

    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl, com.tt.miniapp.lynx.BdpBulletService
    public final List<Behavior> getLynxBehaviors() {
        List<Behavior> lynxBehaviors = MiniGameServiceProxy.inst().getService().getLynxBehaviors();
        Intrinsics.checkNotNullExpressionValue(lynxBehaviors, "getLynxBehaviors(...)");
        return lynxBehaviors;
    }

    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl, com.tt.miniapp.lynx.BdpBulletService
    public final String getGeckoAccessKey() {
        GeckoGlobalConfig.ENVType eNVType;
        boolean zAreEqual = Intrinsics.areEqual("online", GeckoUtils.getGeckoXDeployment());
        if (GeckoUtils.isLocalTestChannel() && !zAreEqual) {
            eNVType = GeckoGlobalConfig.ENVType.DEV;
        } else {
            eNVType = GeckoGlobalConfig.ENVType.PROD;
        }
        if (eNVType != GeckoGlobalConfig.ENVType.PROD) {
            return this.b;
        }
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0106 A[Catch: all -> 0x0169, TryCatch #1 {, blocks: (B:6:0x000b, B:10:0x0011, B:15:0x00c7, B:17:0x00cd, B:18:0x00e6, B:20:0x0106, B:22:0x010e, B:24:0x0114, B:26:0x011a, B:27:0x011d, B:29:0x0124, B:30:0x0127, B:32:0x012b, B:34:0x0131, B:36:0x0137, B:38:0x013d, B:39:0x0140, B:14:0x00b5, B:12:0x003f), top: B:47:0x000b, inners: #0 }] */
    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl, com.tt.miniapp.lynx.BdpBulletService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ensureEnvInit(android.app.Application r11) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.BdpBulletServiceImpl.ensureEnvInit(android.app.Application):void");
    }

    @Override // com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl, com.tt.miniapp.lynx.BdpBulletService
    public final void handleBulletCardTagClick(ViewGroup containerView, View view) {
        ILocalTestDepend localTestDepend;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false);
        if (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin != null && (localTestDepend = iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin.getLocalTestDepend()) != null) {
            localTestDepend.handleBulletCardTagClick(containerView, view);
        }
    }
}
