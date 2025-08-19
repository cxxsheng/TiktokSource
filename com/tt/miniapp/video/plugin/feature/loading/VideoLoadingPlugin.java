package com.tt.miniapp.video.plugin.feature.loading;

import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.util.WeakHandler;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout;

/* loaded from: classes43.dex */
public class VideoLoadingPlugin extends BaseVideoPlugin implements WeakHandler.IHandler {
    public WeakHandler mHandler;
    public VideoLoadingLayout mLoadingLayout;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 207;
    }

    private boolean isViewReady() {
        if (this.mLoadingLayout != null) {
            return true;
        }
        return false;
    }

    public VideoLoadingPlugin() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "VideoLoadingPlugin_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public TTBaseVideoController getTTBaseVideoController() {
        if (getHost() instanceof TTBaseVideoController) {
            return (TTBaseVideoController) getHost();
        }
        return null;
    }

    public void initView() throws Throwable {
        if (this.mLoadingLayout == null) {
            VideoLoadingLayout videoLoadingLayout = new VideoLoadingLayout();
            this.mLoadingLayout = videoLoadingLayout;
            videoLoadingLayout.initView(getContext(), getPluginMainContainer());
            final TTBaseVideoController tTBaseVideoController = getTTBaseVideoController();
            this.mLoadingLayout.setUIListener(new VideoLoadingLayout.LoadingUIListener() { // from class: com.tt.miniapp.video.plugin.feature.loading.VideoLoadingPlugin.1
                @Override // com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout.LoadingUIListener
                public void onFullscreenBackClick() {
                    if (VideoLoadingPlugin.this.getHost() != null) {
                        VideoLoadingPlugin.this.getHost().execCommand(1004);
                    }
                    TTBaseVideoController tTBaseVideoController2 = tTBaseVideoController;
                    if (tTBaseVideoController2 != null) {
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.BACK.getControlName(), null);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout.LoadingUIListener
                public void onRetryClick() {
                    VideoLoadingPlugin.this.showRetry(false);
                    VideoLoadingPlugin.this.showLoading(true);
                    if (VideoLoadingPlugin.this.getHost() != null) {
                        VideoLoadingPlugin.this.getHost().execCommand(2013);
                    }
                    TTBaseVideoController tTBaseVideoController2 = VideoLoadingPlugin.this.getTTBaseVideoController();
                    if (tTBaseVideoController2 != null) {
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.RETRY.getControlName(), null);
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.util.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 2001) {
            showLoading(true);
        }
    }

    public void showLoading(boolean z) {
        VideoLoadingLayout videoLoadingLayout;
        if (isViewReady() && (videoLoadingLayout = this.mLoadingLayout) != null) {
            videoLoadingLayout.showLoading(z);
        }
    }

    public void showRetry(boolean z) {
        VideoLoadingLayout videoLoadingLayout;
        if (isViewReady() && (videoLoadingLayout = this.mLoadingLayout) != null) {
            videoLoadingLayout.showRetry(z, isInSmallSize());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleVideoEvent(com.tt.miniapp.video.plugin.base.IVideoPluginEvent r7) throws java.lang.Throwable {
        /*
            r6 = this;
            if (r7 == 0) goto L35
            android.os.Bundle r5 = r7.getArgs()
            int r4 = r7.getType()
            r0 = 105(0x69, float:1.47E-43)
            r2 = 1
            if (r4 == r0) goto La2
            r0 = 110(0x6e, float:1.54E-43)
            r3 = 2001(0x7d1, float:2.804E-42)
            r1 = 0
            if (r4 == r0) goto L96
            r0 = 200(0xc8, float:2.8E-43)
            if (r4 == r0) goto L8c
            r0 = 107(0x6b, float:1.5E-43)
            if (r4 == r0) goto L88
            r0 = 108(0x6c, float:1.51E-43)
            if (r4 == r0) goto L7d
            r0 = 114(0x72, float:1.6E-43)
            if (r4 == r0) goto L79
            r0 = 115(0x73, float:1.61E-43)
            if (r4 == r0) goto L75
            r0 = 202(0xca, float:2.83E-43)
            if (r4 == r0) goto L67
            r0 = 203(0xcb, float:2.84E-43)
            if (r4 == r0) goto L54
            switch(r4) {
                case 100: goto L4a;
                case 101: goto L3e;
                case 102: goto L88;
                case 103: goto L3a;
                default: goto L35;
            }
        L35:
            boolean r0 = super.handleVideoEvent(r7)
            return r0
        L3a:
            r6.showRetry(r1)
            goto L35
        L3e:
            com.tt.miniapp.util.WeakHandler r0 = r6.mHandler
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
            r6.showLoading(r1)
            r6.showRetry(r1)
            goto L35
        L4a:
            com.tt.miniapp.util.WeakHandler r2 = r6.mHandler
            if (r2 == 0) goto L35
            r0 = 0
            r2.sendEmptyMessageDelayed(r3, r0)
            goto L35
        L54:
            com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout r1 = r6.mLoadingLayout
            boolean r0 = r6.isInSmallSize()
            r1.setIsInSmallSize(r0)
            com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout r1 = r6.mLoadingLayout
            boolean r0 = r6.isInSmallSize()
            r1.updateRetryTips(r0)
            goto L35
        L67:
            java.lang.String r0 = "fullscreen"
            boolean r1 = r5.getBoolean(r0)
            com.tt.miniapp.video.plugin.feature.loading.VideoLoadingLayout r0 = r6.mLoadingLayout
            if (r0 == 0) goto L35
            r0.setFullscreen(r1)
            goto L35
        L75:
            r6.showLoading(r1)
            goto L35
        L79:
            r6.showLoading(r2)
            goto L35
        L7d:
            com.tt.miniapp.util.WeakHandler r0 = r6.mHandler
            if (r0 == 0) goto L35
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
            r6.showLoading(r1)
            goto L35
        L88:
            r6.showLoading(r1)
            goto L35
        L8c:
            boolean r0 = r6.isViewReady()
            if (r0 != 0) goto L35
            r6.initView()
            return r2
        L96:
            r6.showLoading(r1)
            com.tt.miniapp.util.WeakHandler r0 = r6.mHandler
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
            r6.showRetry(r2)
            goto L35
        La2:
            r6.showLoading(r2)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.plugin.feature.loading.VideoLoadingPlugin.handleVideoEvent(com.tt.miniapp.video.plugin.base.IVideoPluginEvent):boolean");
    }
}
