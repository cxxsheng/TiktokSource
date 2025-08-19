package com.ss.android.ugc.aweme.live;

import X.C0ZTJ;
import X.C0ZUV;
import X.C624702Pa;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.IPlayerStrategyService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class UnifyStrategyOuterService implements C0ZTJ {
    public static final UnifyStrategyOuterService LIZ = new UnifyStrategyOuterService();

    @Override // X.C0ZTJ
    public final IFeatureService LIZJ() {
        LJII();
        return (IFeatureService) ServiceManager.getService(IFeatureService.class);
    }

    @Override // X.C0ZTJ
    public final boolean isSmartSDKInit() {
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null) {
            return iStrategyService.isSmartSDKInit();
        }
        return false;
    }

    public static void LJII() {
        if (ServiceManager.getService(IFeatureService.class) == null) {
            LJIIIIZZ("com.bytedance.android.live.impl.FeatureService");
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && !iFeatureService.featureServiceHaveInit()) {
                iFeatureService.init(false, UnifyStrategyOuterService$checkFeatureService$1$1.INSTANCE);
            }
        }
    }

    public static void LJI() {
        LJII();
        if (ServiceManager.getService(IStrategyService.class) == null) {
            LJIIIIZZ("com.bytedance.android.live.impl.StrategyService");
            ServiceManager.getService(IStrategyService.class);
        }
        if (ServiceManager.getService(IResolutionService.class) == null) {
            LJIIIIZZ("com.bytedance.android.livesdk.chatroom.resolution.newresolution.ResolutionService");
        }
        if (ServiceManager.getService(IPlayerStrategyService.class) == null) {
            LJIIIIZZ("com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService");
            IPlayerStrategyService iPlayerStrategyService = (IPlayerStrategyService) ServiceManager.getService(IPlayerStrategyService.class);
            if (iPlayerStrategyService != null && !iPlayerStrategyService.haveInit()) {
                iPlayerStrategyService.start();
            }
        }
    }

    public static void LJIIIIZZ(String str) {
        try {
            C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uni31", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0ZTJ
    public final void LJ(Room room) {
        IFeatureService iFeatureService;
        LJII();
        if (room != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null) {
            iFeatureService.handleRoom(room);
        }
    }

    @Override // X.C0ZTJ
    public final C0ZUV LIZIZ(Room room) {
        C0ZUV c0zuv;
        LJI();
        ALogger.i("ResolutionInterceptor", "getResolutionResult");
        String str = "origin";
        if (room != null) {
            IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
            if (iResolutionService == null || (c0zuv = iResolutionService.getPullStreamResolution(room.getRoomId(), room.getStreamUrl(), false)) == null) {
                String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
                if (multiStreamDefaultQualitySdkKey != null) {
                    str = multiStreamDefaultQualitySdkKey;
                }
                c0zuv = new C0ZUV(str, "4", null, 12);
            }
            return c0zuv;
        }
        return new C0ZUV("origin", "4", null, 12);
    }

    @Override // X.C0ZTJ
    public final C0ZUV LIZLLL(Room room, String previousResolutionKey) {
        C0ZUV c0zuv;
        String multiStreamDefaultQualitySdkKey;
        Intrinsics.checkNotNullParameter(previousResolutionKey, "previousResolutionKey");
        LJI();
        ALogger.i("ResolutionInterceptor", "getPreviewResolutionResult");
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService == null || (c0zuv = iResolutionService.getPreviewResolution(room)) == null) {
            if (room == null || (multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey()) == null) {
                multiStreamDefaultQualitySdkKey = "";
            }
            c0zuv = new C0ZUV(multiStreamDefaultQualitySdkKey, "4", null, 12);
        }
        return c0zuv;
    }

    @Override // X.C0ZTJ
    public final String LIZ(Room room, String previousResolutionKey) {
        C0ZUV previewResolutionNew;
        String str;
        Intrinsics.checkNotNullParameter(previousResolutionKey, "previousResolutionKey");
        LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviewResolutionResultNew ");
        sb.append(true);
        ALogger.i("ResolutionInterceptor", StringBuilderCache.release(sb));
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            iFeatureService.unifyHandleRoom(room);
        }
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService != null && (previewResolutionNew = iResolutionService.getPreviewResolutionNew(room)) != null && (str = previewResolutionNew.LIZ) != null) {
            return str;
        }
        return previousResolutionKey;
    }

    @Override // X.C0ZTJ
    public final <T> T LJFF(String factor, T t2, boolean z, boolean z2) {
        LiveData<T> factor2;
        T value;
        Intrinsics.checkNotNullParameter(factor, "factor");
        if (ServiceManager.getService(IStrategyService.class) == null) {
            LJIIIIZZ("com.bytedance.android.live.impl.StrategyService");
            ServiceManager.getService(IStrategyService.class);
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor2 = iStrategyService.getFactor(factor, (String) t2, z, z2)) != null && (value = factor2.getValue()) != null) {
            return value;
        }
        return t2;
    }
}
