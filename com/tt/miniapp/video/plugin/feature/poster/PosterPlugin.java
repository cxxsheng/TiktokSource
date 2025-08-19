package com.tt.miniapp.video.plugin.feature.poster;

import android.os.Bundle;
import android.view.View;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.tt.miniapp.video.plugin.feature.poster.PosterLayout;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class PosterPlugin extends BaseVideoPlugin {
    public boolean isFirstFrame;
    public PosterLayout mPosterLayout;
    public final VideoReportLogic mReporter;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 208;
    }

    private boolean isViewReady() {
        if (this.mPosterLayout != null) {
            return true;
        }
        return false;
    }

    public void initView() throws Throwable {
        if (this.mPosterLayout == null) {
            PosterLayout posterLayout = new PosterLayout();
            this.mPosterLayout = posterLayout;
            posterLayout.initView(getContext(), getPluginMainContainer(), getHost());
            this.mPosterLayout.setUIListener(new PosterLayout.PosterUIListener() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterPlugin.1
                @Override // com.tt.miniapp.video.plugin.feature.poster.PosterLayout.PosterUIListener
                public void onPlayClick(View view) {
                    PosterPlugin.this.getHost().execCommand(2007);
                }
            });
        }
    }

    public PosterPlugin(VideoReportLogic videoReportLogic) {
        this.mReporter = videoReportLogic;
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) throws Throwable {
        if (iVideoPluginEvent != null) {
            Bundle args = iVideoPluginEvent.getArgs();
            int type = iVideoPluginEvent.getType();
            if (type != 100) {
                if (type != 103) {
                    String string = null;
                    if (type != 116) {
                        if (type != 200) {
                            if (type != 108) {
                                if (type != 109) {
                                    if (type != 208) {
                                        if (type != 209) {
                                            switch (type) {
                                                case 202:
                                                    PosterLayout posterLayout = this.mPosterLayout;
                                                    if (posterLayout != null && args != null) {
                                                        posterLayout.setFullscreen(args.getBoolean("fullscreen"));
                                                        break;
                                                    }
                                                    break;
                                                case 203:
                                                    if (this.mPosterLayout != null) {
                                                        VideoModelWrap videoModelWrap = (VideoModelWrap) args.getSerializable("showState");
                                                        String string2 = args.getString(Constants.APP_ID);
                                                        if (videoModelWrap != null) {
                                                            this.mPosterLayout.setPostPlayEnableShow(videoModelWrap.controls);
                                                            if (videoModelWrap.hasPoster) {
                                                                this.mPosterLayout.setBackgroundUrl(string2, videoModelWrap.poster, videoModelWrap.posterSize, this.mReporter);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 204:
                                                    PosterLayout posterLayout2 = this.mPosterLayout;
                                                    if (posterLayout2 != null) {
                                                        posterLayout2.reset();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            PosterLayout posterLayout3 = this.mPosterLayout;
                                            if (posterLayout3 != null) {
                                                posterLayout3.invalidate(this.mReporter);
                                            }
                                        }
                                    } else {
                                        PosterLayout posterLayout4 = this.mPosterLayout;
                                        if (posterLayout4 != null) {
                                            posterLayout4.setVisible(true);
                                            if (args != null) {
                                                string = args.getString("poster");
                                            }
                                            this.mPosterLayout.setBackgroundUrl("", string, false, this.mReporter);
                                        }
                                    }
                                } else {
                                    PosterLayout posterLayout5 = this.mPosterLayout;
                                    if (posterLayout5 != null && !this.isFirstFrame) {
                                        posterLayout5.setVisible(false);
                                        this.mPosterLayout.setBackgroundUrl("", null, null, false, this.mReporter);
                                    }
                                    this.isFirstFrame = false;
                                }
                            } else {
                                PosterLayout posterLayout6 = this.mPosterLayout;
                                if (posterLayout6 != null) {
                                    posterLayout6.setLoading(false);
                                }
                            }
                        } else {
                            this.isFirstFrame = true;
                            if (!isViewReady()) {
                                initView();
                                return true;
                            }
                        }
                    } else if (args.containsKey("position") && "seekGesture".equals(args.getString("seekFrom", null))) {
                        this.mPosterLayout.setPostPlayEnableShow(false);
                    }
                } else {
                    this.mPosterLayout.setVideoStarted(true);
                    PosterLayout posterLayout7 = this.mPosterLayout;
                    if (posterLayout7 != null) {
                        posterLayout7.setVisible(false);
                        this.mPosterLayout.setBackgroundUrl("", null, null, false, this.mReporter);
                    }
                }
            } else {
                PosterLayout posterLayout8 = this.mPosterLayout;
                if (posterLayout8 != null) {
                    posterLayout8.setLoading(true);
                }
            }
        }
        return super.handleVideoEvent(iVideoPluginEvent);
    }
}
