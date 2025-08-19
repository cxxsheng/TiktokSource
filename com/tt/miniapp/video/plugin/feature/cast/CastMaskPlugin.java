package com.tt.miniapp.video.plugin.feature.cast;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.SimpleOnConnStatusChanged;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.tt.miniapp.video.plugin.base.IVideoPluginHost;
import com.tt.miniapp.video.plugin.event.BasePluginCommand;
import com.tt.miniapp.video.report.VideoReportLogic;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class CastMaskPlugin extends BaseVideoPlugin {
    public int mCastConnectState = 10003;
    public boolean mIsCastMaskLayoutInit;
    public boolean mIsFullScreen;
    public boolean mIsVideoPlayedBeforeCast;
    public VideoModelWrap mShowStateEntity;
    public CastMaskLayout vCastMaskLayout;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 212;
    }

    private final void updateShowState() {
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        if (pluginMainContainer != null) {
            TimonTransmit.android_view_View_post(pluginMainContainer, new Runnable() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskPlugin.updateShowState.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoModelWrap videoModelWrap;
                    CastMaskPlugin castMaskPlugin = CastMaskPlugin.this;
                    if (castMaskPlugin.vCastMaskLayout != null && (videoModelWrap = castMaskPlugin.mShowStateEntity) != null) {
                        boolean zShouldShowBottomPlayBtn = videoModelWrap.shouldShowBottomPlayBtn();
                        CastMaskLayout castMaskLayout = castMaskPlugin.vCastMaskLayout;
                        if (castMaskLayout != null) {
                            castMaskLayout.uiSetPlayOrPauseBtnVisibility(zShouldShowBottomPlayBtn);
                        }
                        boolean zShouldShowFullScreenBtn = videoModelWrap.shouldShowFullScreenBtn();
                        CastMaskLayout castMaskLayout2 = castMaskPlugin.vCastMaskLayout;
                        boolean z = true;
                        if (castMaskLayout2 != null) {
                            castMaskLayout2.uiSetFullScreenBtnVisibility(zShouldShowFullScreenBtn, true);
                        }
                        boolean z2 = videoModelWrap.controls;
                        CastMaskLayout castMaskLayout3 = castMaskPlugin.vCastMaskLayout;
                        if (castMaskLayout3 != null) {
                            castMaskLayout3.uiSetBottomToolbarVisibility(z2);
                        }
                        CastMaskLayout castMaskLayout4 = castMaskPlugin.vCastMaskLayout;
                        if (castMaskLayout4 != null) {
                            if (!z2 || !castMaskPlugin.mIsFullScreen) {
                                z = false;
                            }
                            castMaskLayout4.uiSetFullScreenBackBtnVisibility(z);
                        }
                    }
                }
            });
        }
    }

    public CastMaskPlugin(boolean z) {
        this.mIsFullScreen = z;
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) {
        Integer numValueOf;
        boolean z;
        Serializable serializable;
        VideoModelWrap videoModelWrap = null;
        if (iVideoPluginEvent != null && (numValueOf = Integer.valueOf(iVideoPluginEvent.getType())) != null) {
            if (numValueOf.intValue() == 203) {
                Bundle args = iVideoPluginEvent.getArgs();
                if (args != null) {
                    serializable = args.getSerializable("showState");
                } else {
                    serializable = null;
                }
                if (serializable instanceof VideoModelWrap) {
                    videoModelWrap = (VideoModelWrap) serializable;
                }
                this.mShowStateEntity = videoModelWrap;
                updateShowState();
            } else if (numValueOf.intValue() == 202) {
                Bundle args2 = iVideoPluginEvent.getArgs();
                if (args2 != null) {
                    z = args2.getBoolean("fullscreen");
                } else {
                    z = false;
                }
                this.mIsFullScreen = z;
                CastMaskLayout castMaskLayout = this.vCastMaskLayout;
                if (castMaskLayout != null) {
                    castMaskLayout.uiSetFullScreen(Boolean.valueOf(z));
                }
            }
        }
        return super.handleVideoEvent(iVideoPluginEvent);
    }

    public final void initView(CastInfo castInfo, boolean z, VideoModelWrap videoModelWrap) {
        if (castInfo == null) {
            BdpLogger.e("CastMaskPlugin", "cast info is null, initView failed.");
            return;
        }
        this.mIsVideoPlayedBeforeCast = z;
        if (this.vCastMaskLayout == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final CastMaskLayout castMaskLayout = new CastMaskLayout(context, Boolean.valueOf(this.mIsFullScreen), "CAST_MASK_TYPE_VIDEO");
            castMaskLayout.uiSetCastInfoAndUpdateView(castInfo);
            castMaskLayout.setOnCastMaskUIListener(new SimpleOnCastMaskUIListener() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskPlugin$initView$1$1
                @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
                public void onReConnectCastBtnClick() {
                }

                @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
                public void onFullScreenBtnClick() {
                    IVideoPluginHost host = this.this$0.getHost();
                    if (host != null) {
                        host.execCommand(1002);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
                public void onFullScreenBackBtnClick() {
                    TTBaseVideoController tTBaseVideoController;
                    VideoReportLogic videoReporter;
                    IVideoPluginHost host = this.this$0.getHost();
                    if (host != null) {
                        host.execCommand(1004);
                    }
                    if (this.this$0.getHost() instanceof TTBaseVideoController) {
                        IVideoPluginHost host2 = this.this$0.getHost();
                        if ((host2 instanceof TTBaseVideoController) && (tTBaseVideoController = (TTBaseVideoController) host2) != null && (videoReporter = tTBaseVideoController.getVideoReporter()) != null) {
                            videoReporter.reportVideoButtonTapControl(VideoEvents.ControlType.BACK.getControlName(), null);
                        }
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
                public void onExitCastBtnClick(long j) {
                    IVideoPluginHost host = this.this$0.getHost();
                    if (host != null) {
                        host.execCommand(2007);
                    }
                    IVideoPluginHost host2 = this.this$0.getHost();
                    if (host2 != null) {
                        host2.execCommand(new BasePluginCommand(2009, Long.valueOf(j)));
                    }
                    VideoGestureSupportViewGroup pluginMainContainer = this.this$0.getPluginMainContainer();
                    if (pluginMainContainer != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(pluginMainContainer, castMaskLayout);
                    }
                    IVideoPluginHost host3 = this.this$0.getHost();
                    if (host3 != null) {
                        host3.removePlugin(this.this$0);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
                public boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent) {
                    Integer numValueOf;
                    VideoGestureSupportViewGroup pluginMainContainer;
                    if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                        if (numValueOf.intValue() == 0) {
                            VideoGestureSupportViewGroup pluginMainContainer2 = this.this$0.getPluginMainContainer();
                            if (pluginMainContainer2 != null) {
                                pluginMainContainer2.requestDisallowInterceptTouchEvent(true);
                            }
                        } else if (numValueOf.intValue() == 3 && (pluginMainContainer = this.this$0.getPluginMainContainer()) != null) {
                            pluginMainContainer.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    return super.onSeekBarTouchEvent(view, motionEvent);
                }
            });
            this.vCastMaskLayout = castMaskLayout;
            ByteCastSourceManager.addOnConnStatusChangedListener(new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.plugin.feature.cast.CastMaskPlugin.initView.2
                @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
                public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                    Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
                }
            });
            this.mShowStateEntity = videoModelWrap;
            updateShowState();
            getPluginMainContainer().addView(this.vCastMaskLayout);
        }
        this.mIsCastMaskLayoutInit = true;
    }
}
