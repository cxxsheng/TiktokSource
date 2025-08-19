package com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin;

import X.C1312860k9x;
import X.InterfaceC20281814Hl;
import X.InterfaceC20282114Ho;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.homepage.experiment.HomeSkinConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TabBarSkinServiceImpl implements ITabBarSkinService {
    public static volatile TabBarSkinServiceImpl LIZ;

    public static TabBarSkinServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (TabBarSkinServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TabBarSkinServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LIZ() {
        return HomepageBottomSkinManager.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LIZJ() {
        return HomeSkinConfigMigrateExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LJII() {
        return HomepageBottomSkinManager.LIZ.LJIIIIZZ(false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final long LIZLLL() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        }
        if (serverTime <= 0) {
            return System.currentTimeMillis();
        }
        return serverTime * 1000;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final void LJ(InterfaceC20282114Ho interfaceC20282114Ho) {
        if (HomeSkinConfigMigrateExp.LIZ()) {
            HomepageBottomSkinManager.LIZ.getClass();
            HomepageBottomSkinManager.LJ = interfaceC20282114Ho;
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final InterfaceC20281814Hl LIZIZ(ConfigMode mode) {
        InterfaceC20281814Hl homepageBottomSkinManagerOp;
        Intrinsics.checkNotNullParameter(mode, "mode");
        synchronized (HomepageBottomSkinManagerOp.LJIILL) {
            Map<ConfigMode, WeakReference<InterfaceC20281814Hl>> map = HomepageBottomSkinManagerOp.LJIILLIIL;
            WeakReference weakReference = (WeakReference) ((LinkedHashMap) map).get(mode);
            if (weakReference == null || (homepageBottomSkinManagerOp = (InterfaceC20281814Hl) weakReference.get()) == null) {
                homepageBottomSkinManagerOp = new HomepageBottomSkinManagerOp(mode);
                map.put(mode, new WeakReference<>(homepageBottomSkinManagerOp));
            }
        }
        return homepageBottomSkinManagerOp;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LJFF(boolean z, boolean z2) {
        return HomepageBottomSkinManager.LIZ.LIZJ(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final void LJI(ConfigMode mode, C1312860k9x listener) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (HomeSkinConfigMigrateExp.LIZ()) {
            HomepageBottomSkinManager homepageBottomSkinManager = HomepageBottomSkinManager.LIZ;
            homepageBottomSkinManager.getClass();
            if (!HomepageBottomSkinManager.LJIIJJI(mode)) {
                return;
            }
            homepageBottomSkinManager.LJIIIZ(mode);
            homepageBottomSkinManager.LJ(listener);
        }
    }
}
