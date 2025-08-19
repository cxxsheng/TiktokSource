package com.tt.miniapp.component.nativeview.bgplay.video;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoPlaySystemEventListener implements SystemEventCapture.OnSystemEventListener {
    public static final Companion Companion = new Companion();
    public final VideoBgPlayWindow videoBgPlayWindow;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onHome() {
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onRecentApps() {
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenOn() {
    }

    public final VideoBgPlayWindow getVideoBgPlayWindow() {
        return this.videoBgPlayWindow;
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenOff() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgPlay_SystemEventCapture", "user lock screen,pause play");
        }
        this.videoBgPlayWindow.pauseVideo(1);
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenUnLock() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BgPlay_SystemEventCapture", "user unlock screen, resume  play");
        }
        this.videoBgPlayWindow.startVideo(1);
    }

    public VideoPlaySystemEventListener(VideoBgPlayWindow videoBgPlayWindow) {
        Intrinsics.checkNotNullParameter(videoBgPlayWindow, "videoBgPlayWindow");
        this.videoBgPlayWindow = videoBgPlayWindow;
    }
}
