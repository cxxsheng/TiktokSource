package com.ss.android.ugc.playerkit.videoview;

import X.AnonymousClass1455;
import X.C13Z0;
import X.C1677580teD;
import X.C20059413Tx;
import X.C20179113qk;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import Y.ARunnableS369S0100000_33;
import android.app.Application;
import android.provider.Settings;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: classes28.dex */
public final class VideoSurfaceHolderImpl implements VideoSurfaceHolder {
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public VideoSurfaceHolder a;
    public ARunnableS369S0100000_33 b = new ARunnableS369S0100000_33(this, 9);
    public InterfaceC20093313cu c = null;

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZ() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LIZ();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final int LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZJ() {
        this.a.LIZJ();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZLLL() {
        this.a.LIZLLL();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIJJI() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIL() {
        this.a.LJIIL();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIILJJIL() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIILL() {
        return this.a.LJIILL();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIJI() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIJI();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJJII() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJJII();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onScrollEnd() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onScrollEnd();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onScrolling() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onScrolling();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void release() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.release();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void resume() {
        this.a.resume();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIZ() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIIZ();
            this.c = null;
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIJ() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJIJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIJJLI() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJIJJLI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final FrameLayout LJJ() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final ImageView LJJIFFI() {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJJIFFI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View getView() {
        WeakReference<VideoSurfaceHolder> weakReference;
        VideoSurfaceHolder videoSurfaceHolder;
        View view;
        if (LJIJJ() && (weakReference = C1677580teD.LIZ) != null && (videoSurfaceHolder = weakReference.get()) != null && (view = videoSurfaceHolder.getView()) != null) {
            return view;
        }
        return this.a.getView();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean isTextureAvailable() {
        Surface surface = getSurface();
        if (surface != null) {
            return surface.isValid();
        }
        return this.a.isTextureAvailable();
    }

    public final boolean LJIJJ() {
        ISimplifyPlayer iSimplifyPlayer;
        InterfaceC20093313cu interfaceC20093313cu = this.c;
        WeakReference<ISimplifyPlayer> weakReference = C20059413Tx.LJIILJJIL;
        if (weakReference != null) {
            iSimplifyPlayer = weakReference.get();
        } else {
            iSimplifyPlayer = null;
        }
        if (interfaceC20093313cu != null && iSimplifyPlayer != null && ((Boolean) iSimplifyPlayer.execCommand(new C13Z0(interfaceC20093313cu.getSourceId()))).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final Surface getSurface() {
        WeakReference<VideoSurfaceHolder> weakReference;
        VideoSurfaceHolder videoSurfaceHolder;
        Surface surface;
        if (LJIJJ() && (weakReference = C1677580teD.LIZ) != null && (videoSurfaceHolder = weakReference.get()) != null && (surface = videoSurfaceHolder.getSurface()) != null) {
            ARunnableS369S0100000_33 aRunnableS369S0100000_33 = this.b;
            if (aRunnableS369S0100000_33 != null) {
                C1677580teD.LIZIZ = aRunnableS369S0100000_33;
                this.b = null;
            }
            return surface;
        }
        return this.a.getSurface();
    }

    public static boolean LJJI() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getDeclaredMethod("getInt", String.class, Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"ro.oplus.display.reset_two_pq_layer", -1});
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isSurfaceViewEnableByOppoProperty, oppo surfaceview enable property value = ");
                sb.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                if (((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() == 1) {
                    return true;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pla3.vid7.vid143", "issurvenabopppro1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean LJJIII() {
        Application application = C20059413Tx.LIZ;
        boolean z = false;
        if (application != null) {
            int i = Settings.Secure.getInt(application.getContentResolver(), "osie_iris5_switch", -1);
            int i2 = Settings.Secure.getInt(application.getContentResolver(), "customize_multimedia_osie", -1);
            int i3 = Settings.Secure.getInt(application.getContentResolver(), "osie_video_display_switch", -1);
            if (i != 1 && i2 != 1 && i3 != 1) {
                z = true;
            }
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isSurfaceViewEnableByOppoRealmeOSIESwitchOff, oppo osie state: originState = ");
                sb.append(i);
                sb.append(", oldState = ");
                sb.append(i2);
                sb.append(", newState = ");
                sb.append(i3);
                sb.append(", isOppoOSIESwitchOff = ");
                sb.append(z);
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILIIL() {
        /*
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getEnableSurfaceViewForOppoBlackDevices()
            r6 = 1
            java.lang.String r2 = "SurfaceView"
            r5 = 0
            if (r0 == 0) goto L48
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.d
            if (r0 != 0) goto L37
            boolean r0 = LJJI()
            if (r0 != 0) goto L45
            boolean r0 = LJJIII()
            if (r0 != 0) goto L45
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.e = r5
        L1c:
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isSurfaceViewEnabledWhenInOppoBlackList, isSurfaceViewEnabledWhenInOppoBlackList = "
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        L35:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.d = r6
        L37:
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.e
            if (r0 != 0) goto Lea
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto L44
            java.lang.String r0 = "enableSurfaceView, surfaceview is disabled for oppo black list phones"
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        L44:
            return r5
        L45:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.e = r6
            goto L1c
        L48:
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isUseGeneralExcludeOppoProblemPhoneForSurfaceView()
            if (r0 == 0) goto Lea
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.f
            if (r0 != 0) goto Ld9
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r3 = r0.toLowerCase()
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isDeviceBrandOppoRealme, device brand is "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        L6f:
            java.lang.String r0 = "oppo"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L87
            java.lang.String r0 = "realme"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L87
            java.lang.String r0 = "oneplus"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Le7
        L87:
            java.lang.String r4 = android.os.Build.HARDWARE
            java.lang.String r0 = "mt[0-9]*"
            boolean r3 = r4.matches(r0)
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isMediaTekChipset, hardware is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isMTKChipset = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        Lae:
            if (r3 == 0) goto Le7
            boolean r0 = LJJI()
            if (r0 != 0) goto Le7
            boolean r0 = LJJIII()
            if (r0 != 0) goto Le7
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.g = r5
        Lbe:
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto Ld7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isEnableSurfaceViewForGeneralDevices, isEnableSurfaceviewForGeneralDevice = "
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.g
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        Ld7:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.f = r6
        Ld9:
            boolean r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.g
            if (r0 != 0) goto Lea
            boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
            if (r0 == 0) goto Le6
            java.lang.String r0 = "enableSurfaceView, surfaceview is disabled after general check"
            com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZIZ(r2, r0)
        Le6:
            return r5
        Le7:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.g = r6
            goto Lbe
        Lea:
            com.ss.android.ugc.playerkit.model.Config r0 = com.ss.android.ugc.playerkit.model.Config.getInstance()
            boolean r0 = r0.isUseSurfaceView()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.LJIILIIL():boolean");
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        this.a.LJ(interfaceC20176913qO);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJI(boolean z) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJI(z);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJII(InterfaceC20176913qO interfaceC20176913qO) {
        this.a.LJII(interfaceC20176913qO);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIZILJ(View view) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIZILJ(view);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIL(View view) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIL(view);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onSelected(boolean z) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onSelected(z);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIIZZ(InterfaceC20093313cu interfaceC20093313cu) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIIIZZ(interfaceC20093313cu);
            this.c = interfaceC20093313cu;
        }
    }

    public static VideoSurfaceHolderImpl LJJIIJ(KeepSurfaceTextureView keepSurfaceTextureView) {
        Object tag = keepSurfaceTextureView.getTag();
        if (tag instanceof VideoSurfaceHolderImpl) {
            return (VideoSurfaceHolderImpl) tag;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = new VideoSurfaceHolderImpl();
        videoSurfaceHolderImpl.a = new C20179113qk(keepSurfaceTextureView);
        keepSurfaceTextureView.setTag(videoSurfaceHolderImpl);
        return videoSurfaceHolderImpl;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJFF(boolean z, boolean z2) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJFF(z, z2);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIILLIIL(ViewGroup viewGroup, AnonymousClass1455 anonymousClass1455) {
        VideoSurfaceHolder videoSurfaceHolder = this.a;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJIILLIIL(viewGroup, anonymousClass1455);
        }
        return null;
    }

    public static VideoSurfaceHolderImpl LJIIJ(ViewGroup viewGroup, boolean z) {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = new VideoSurfaceHolderImpl();
        if (LJIILIIL() && z) {
            videoSurfaceHolderImpl.a = new SurfaceViewWrapper(viewGroup);
        } else {
            videoSurfaceHolderImpl.a = new C20179113qk(viewGroup);
        }
        videoSurfaceHolderImpl.getView().setTag(videoSurfaceHolderImpl);
        return videoSurfaceHolderImpl;
    }
}
