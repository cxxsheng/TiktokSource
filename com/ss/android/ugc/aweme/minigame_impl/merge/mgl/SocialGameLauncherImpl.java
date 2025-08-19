package com.ss.android.ugc.aweme.minigame_impl.merge.mgl;

import android.content.Intent;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame_api.merge.services.downgrade.mgl.SocialGameLauncherDowngradeService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISGameSurfaceMiniGameView;
import com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher;
import java.util.Map;

/* loaded from: classes49.dex */
public class SocialGameLauncherImpl implements ISocialGameLauncher {
    public static volatile SocialGameLauncherImpl LIZIZ;
    public final ISocialGameLauncher LIZ;

    public static SocialGameLauncherImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (SocialGameLauncherImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SocialGameLauncherImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final ISGameSurfaceMiniGameView getGameSurfaceMiniGameView() {
        return this.LIZ.getGameSurfaceMiniGameView();
    }

    public SocialGameLauncherImpl() {
        try {
            this.LIZ = (ISocialGameLauncher) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.minigame.merge.mgl.SocialGameLauncher").newInstance();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.mgl1.soc9", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.mgl1.soc9", "<i", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min3.me.mgl1.soc9", "<i", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        if (this.LIZ == null) {
            this.LIZ = new SocialGameLauncherDowngradeService();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final void clearGameResource(String str) {
        this.LIZ.clearGameResource(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final boolean isGamePackageDownloaded(String str) {
        return this.LIZ.isGamePackageDownloaded(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final boolean onBackPressed(String str) {
        return this.LIZ.onBackPressed(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final void preload(String str, ISocialGameLauncher.ISocialGameCallback iSocialGameCallback) {
        this.LIZ.preload(str, iSocialGameCallback);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final void preload(String str, String str2, ISocialGameLauncher.ISocialGameCallback iSocialGameCallback) {
        this.LIZ.preload(str, str2, iSocialGameCallback);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final boolean onActivityResult(String str, int i, int i2, Intent intent) {
        return this.LIZ.onActivityResult(str, i, i2, intent);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final void onRequestPermissionsResult(String str, int i, String[] strArr, int[] iArr) {
        this.LIZ.onRequestPermissionsResult(str, i, strArr, iArr);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher
    public final void startGame(String str, TextureView textureView, ISocialGameLauncher.ISocialGameCallback iSocialGameCallback, Map<String, Object> map) {
        this.LIZ.startGame(str, textureView, iSocialGameCallback, map);
    }
}
