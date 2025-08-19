package com.bytedance.bdp.app.miniapp.lynx.view;

import X.C2226341By9;
import X.C2226501ByP;
import X.C2226651Bye;
import X.InterfaceC2226711Byk;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS67S0500000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class MiniAppBulletPopup implements InterfaceC2226711Byk {
    public final String LIZ = "OneBullet_MiniAppBulletPopup";

    public String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2226711Byk
    public void LIZ(C2226651Bye openBulletConfig) {
        Intrinsics.checkNotNullParameter(openBulletConfig, "openBulletConfig");
        BdpLogger.d(LIZIZ(), "show");
        C2226501ByP c2226501ByP = openBulletConfig.LIZIZ;
        IBulletLifecycleListener iBulletLifecycleListener = openBulletConfig.LIZJ;
        Activity currentActivity = openBulletConfig.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            if (iBulletLifecycleListener != null) {
                iBulletLifecycleListener.onLoadFailed("context == null");
                return;
            }
            return;
        }
        BdpPool.runOnMain(new ALambdaS67S0500000_47(c2226501ByP, this, currentActivity, openBulletConfig, iBulletLifecycleListener, 0));
    }

    @Override // X.InterfaceC2226711Byk
    public final String ie(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        BdpLogger.i(LIZIZ(), "close");
        BdpPool.postMain(new ALambdaS171S1200000_47(containerId, this, C2226341By9.LIZJ(containerId), 2));
        return null;
    }

    public boolean LIZJ(Context context, C2226651Bye openBulletConfig, RouterOpenConfig routerOpenConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openBulletConfig, "openBulletConfig");
        Intrinsics.checkNotNullParameter(routerOpenConfig, "routerOpenConfig");
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Uri uri = Uri.parse(openBulletConfig.LIZIZ.LJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(openBulletConfig.bdpBulletContext.schema)");
        return bulletSdk.open(context, uri, routerOpenConfig, "miniapp");
    }
}
