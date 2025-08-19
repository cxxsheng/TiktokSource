package com.tt.miniapp.video.plugin.feature.darkwatermark;

import android.content.Context;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DarkWaterMarkPlugin extends BaseVideoPlugin {
    public DarkWaterMarkLayout waterMarkLayout;
    public DarkWaterMarkRequester waterMarkRequester;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 213;
    }

    private final void init() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        Intrinsics.checkNotNullExpressionValue(pluginMainContainer, "pluginMainContainer");
        this.waterMarkLayout = new DarkWaterMarkLayout(context, pluginMainContainer);
        this.waterMarkRequester = DarkWaterMarkRequester.Companion.obtain(getHostMiniAppContext());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) {
        if (iVideoPluginEvent == null) {
            return false;
        }
        int type = iVideoPluginEvent.getType();
        if (type != 200) {
            if (type != 503) {
                if (type != 504) {
                    switch (type) {
                        case 102:
                        case 104:
                            DarkWaterMarkLayout darkWaterMarkLayout = this.waterMarkLayout;
                            if (darkWaterMarkLayout != null) {
                                darkWaterMarkLayout.pause();
                                return false;
                            }
                            break;
                        case 103:
                            DarkWaterMarkLayout darkWaterMarkLayout2 = this.waterMarkLayout;
                            if (darkWaterMarkLayout2 != null) {
                                darkWaterMarkLayout2.play();
                                return false;
                            }
                            break;
                    }
                } else {
                    DarkWaterMarkRequester darkWaterMarkRequester = this.waterMarkRequester;
                    if (darkWaterMarkRequester != null) {
                        darkWaterMarkRequester.cancelRequest();
                    }
                    DarkWaterMarkLayout darkWaterMarkLayout3 = this.waterMarkLayout;
                    if (darkWaterMarkLayout3 != null) {
                        darkWaterMarkLayout3.removeImage();
                        return false;
                    }
                }
            } else {
                DarkWaterMarkRequester darkWaterMarkRequester2 = this.waterMarkRequester;
                if (darkWaterMarkRequester2 != null) {
                    darkWaterMarkRequester2.requestImage(getHostMiniAppContext(), new ALambdaS919S0100000_35(this, 232));
                    return false;
                }
            }
            return false;
        }
        init();
        return true;
    }
}
