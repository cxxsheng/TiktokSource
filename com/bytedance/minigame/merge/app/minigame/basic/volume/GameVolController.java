package com.bytedance.minigame.merge.app.minigame.basic.volume;

import android.R;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class GameVolController implements IVolController {
    public final AudioManager mAudioManager;
    public final BdpAppContext mContext;
    public final VolHolder mSysCall;
    public final VolHolder mSysMusic;
    public GameVolUIManager mUIManager;

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController.<init>()");
    }

    public void onActivityDestroy() {
        this.mUIManager = null;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getCallVolume() {
        return this.mSysCall.current;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getCallVolumeMax() {
        return this.mSysCall.max;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getCallVolumeMin() {
        return this.mSysCall.min;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getMusicVolume() {
        return this.mSysMusic.current;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getMusicVolumeMax() {
        return this.mSysMusic.max;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public int getMusicVolumeMin() {
        return this.mSysMusic.min;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void onAppReady() {
        AppBrandLogger.d("_Volume_Ctrl.G", "onAppReady isRTCLoaded:", Boolean.FALSE);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void onWindowFocusChanged(boolean z) {
        if (!z) {
            return;
        }
        syncSystemVolume(this.mSysMusic);
    }

    public static View findContentView(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
        }
        return viewFindViewById;
    }

    private void keepCurrentValid(VolHolder volHolder) {
        int iMax = Math.max(volHolder.min, volHolder.current);
        volHolder.current = iMax;
        volHolder.current = Math.min(volHolder.max, iMax);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void adjustCallVolume(byte b) {
        adjustVolume(b, this.mSysCall);
        ((RtcCtxService) this.mContext.getService(RtcCtxService.class)).adjustRtcVolume(this.mSysCall.current);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void adjustMusicVolume(byte b) {
        adjustVolume(b, this.mSysMusic);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(this.mAudioManager, 3, this.mSysMusic.current, 0);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void setCallVolume(int i) {
        if (setVolume(i, this.mSysCall)) {
            ((RtcCtxService) this.mContext.getService(RtcCtxService.class)).adjustRtcVolume(this.mSysCall.current);
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController
    public void setMusicVolume(int i) {
        if (setVolume(i, this.mSysMusic)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(this.mAudioManager, 3, this.mSysMusic.current, 0);
        }
    }

    private void syncSystemVolume(VolHolder volHolder) {
        int systemVolume;
        int i = volHolder.streamType;
        if (i == 3841) {
            systemVolume = getSystemVolume(0, this.mAudioManager, 3, volHolder.current);
        } else if (i != 3842) {
            return;
        } else {
            systemVolume = getSystemVolume(0, this.mAudioManager, 0, volHolder.current);
        }
        if (systemVolume != volHolder.current) {
            volHolder.current = systemVolume;
            GameVolUIManager gameVolUIManager = this.mUIManager;
            if (gameVolUIManager != null) {
                gameVolUIManager.refreshVolumeOnResume(volHolder.streamType, false);
            }
            AppBrandLogger.d("_Volume_Ctrl.G", "syncSystemVolume streamType=", Integer.valueOf(volHolder.streamType), ",vol=", Integer.valueOf(volHolder.current));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController tryNewInst(com.bytedance.bdp.appbase.context.BdpAppContext r10) {
        /*
            java.lang.String r7 = "1"
            r9 = 0
            if (r10 == 0) goto L8b
            android.app.Activity r0 = r10.getCurrentActivity()
            if (r0 == 0) goto L8b
            r8 = 0
            r4 = 1
            android.app.Activity r1 = r10.getCurrentActivity()     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = "audio"
            java.lang.Object r5 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L77
            android.media.AudioManager r5 = (android.media.AudioManager) r5     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L8a
            android.app.Activity r6 = r10.getCurrentActivity()
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            boolean r0 = r6 instanceof X.AbstractActivityC494880JMd
            if (r0 == 0) goto L43
            X.0JMd r6 = (X.AbstractActivityC494880JMd) r6
            android.view.View r1 = r6.a
            if (r1 != 0) goto L68
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r6.findViewById(r1)     // Catch: java.lang.Exception -> L4e
            if (r0 != 0) goto L40
            android.view.Window r0 = r6.getWindow()     // Catch: java.lang.Exception -> L4e
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Exception -> L4e
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)     // Catch: java.lang.Exception -> L4e
        L40:
            r6.a = r0     // Catch: java.lang.Exception -> L4e
            goto L66
        L43:
            android.view.View r1 = findContentView(r6)
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L76
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L6e
        L4e:
            r3 = move-exception
            java.lang.String r2 = "c.mi.me.min1.v.bas183"
            java.lang.String r1 = "gcon2v"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r7)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "findContentView Exception"
            r1[r8] = r0
            r1[r4] = r3
            java.lang.String r0 = "BaseActivity"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L66:
            android.view.View r1 = r6.a
        L68:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L76
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L6e:
            if (r1 == 0) goto L76
            com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController r0 = new com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController
            r0.<init>(r10, r5, r1)
            return r0
        L76:
            return r9
        L77:
            r3 = move-exception
            java.lang.String r2 = "trneins7"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.b.mi.me.ap.mi.bas1.vol.gam25"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r7)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r8] = r3
            java.lang.String r0 = "_Volume_Ctrl.G"
            com.tt.miniapphost.AppBrandLogger.e(r0, r1)
        L8a:
            return r9
        L8b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController.tryNewInst(com.bytedance.bdp.appbase.context.BdpAppContext):com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController");
    }

    private void adjustVolume(byte b, VolHolder volHolder) {
        boolean z = true;
        if (1 == b) {
            volHolder.current += volHolder.step;
        } else if (-1 == b) {
            volHolder.current -= volHolder.step;
        } else if (Byte.MIN_VALUE == b) {
            volHolder.def = volHolder.current;
            volHolder.current = volHolder.min;
        } else {
            if (Byte.MAX_VALUE != b) {
                return;
            }
            int i = volHolder.def;
            volHolder.current = i;
            if (i <= 0) {
                volHolder.current = volHolder.step;
            }
        }
        keepCurrentValid(volHolder);
        GameVolUIManager gameVolUIManager = this.mUIManager;
        if (gameVolUIManager != null) {
            int i2 = volHolder.streamType;
            if (i2 != 3842) {
                z = false;
            }
            gameVolUIManager.onVolumeChangedByKey(i2, z);
        }
    }

    private boolean setVolume(int i, VolHolder volHolder) {
        boolean z;
        int i2 = volHolder.current;
        volHolder.current = i;
        keepCurrentValid(volHolder);
        int i3 = volHolder.current;
        int i4 = volHolder.step;
        if (i3 % i4 != 0) {
            int i5 = (i3 / i4) * i4;
            int i6 = i4 + i5;
            if (Math.abs(i5 - i3) < Math.abs(i6 - volHolder.current)) {
                volHolder.current = i5;
            } else {
                volHolder.current = i6;
            }
        }
        keepCurrentValid(volHolder);
        int i7 = volHolder.current;
        int i8 = volHolder.min;
        if (i7 == i8) {
            volHolder.def = i8;
        }
        GameVolUIManager gameVolUIManager = this.mUIManager;
        if (gameVolUIManager != null) {
            int i9 = volHolder.streamType;
            if (i9 == 3842) {
                z = true;
            } else {
                z = false;
            }
            gameVolUIManager.onVolumeChangeByKeepStep(i9, z);
        }
        if (i2 != volHolder.current) {
            return true;
        }
        return false;
    }

    public GameVolController(BdpAppContext bdpAppContext, AudioManager audioManager, ViewGroup viewGroup) {
        this.mContext = bdpAppContext;
        this.mAudioManager = audioManager;
        int systemVolume = getSystemVolume(-1, audioManager, 3, 0);
        this.mSysMusic = new VolHolder(systemVolume, getSystemVolume(1, audioManager, 3, 15), getSystemVolume(0, audioManager, 3, systemVolume), 1, 3841);
        int systemVolume2 = getSystemVolume(-1, audioManager, 0, 1);
        this.mSysCall = new VolHolder(systemVolume2, getSystemVolume(1, audioManager, 0, 15), getSystemVolume(0, audioManager, 0, systemVolume2), 1, 3842);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.q26);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(bdpAppContext.getApplicationContext());
            android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout, com.ss.android.ugc.aweme.R.id.q26);
            viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        frameLayout.setVisibility(8);
        this.mUIManager = new GameVolUIManager(this, frameLayout);
    }

    private int getSystemVolume(int i, AudioManager audioManager, int i2, int i3) {
        try {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        return i3;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, i2);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, i2);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume(audioManager, i2);
            }
            return i3;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.vol.gam25", "gsysvo", "java/lang/RuntimeException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSystemVolume type=");
            sb.append(i);
            sb.append(",streamType=");
            sb.append(i2);
            sb.append(" exp");
            AppBrandLogger.e("_Volume_Ctrl.G", StringBuilderCache.release(sb), e);
            return i3;
        }
    }
}
