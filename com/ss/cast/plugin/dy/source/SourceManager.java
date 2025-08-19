package com.ss.cast.plugin.dy.source;

import android.content.Context;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.ss.cast.plugin.dy.factory.SourceFactory;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.plugin.dy.utils.FactoryUtil;
import com.ss.cast.source.MirrorController;

/* loaded from: classes43.dex */
public class SourceManager implements ISourceController {
    public volatile ISourceController LIZ;
    public final SourceFactory LIZIZ = FactoryUtil.newDefaultSourceFactoryInst();

    public static SourceManager LIZ() {
        return new SourceManager();
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
    public final void deInit() {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            iSourceControllerLIZIZ.deInit();
        }
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
    public final MirrorController getMirrorController() {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            return iSourceControllerLIZIZ.getMirrorController();
        }
        return null;
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController
    public final void startBrowse() {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            iSourceControllerLIZIZ.startBrowse();
        }
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController
    public final void stopBrowse() {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            iSourceControllerLIZIZ.stopBrowse();
        }
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController
    public final void setBrowseResultListener(IBrowseListener iBrowseListener) {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            iSourceControllerLIZIZ.setBrowseResultListener(iBrowseListener);
        }
    }

    public final ISourceController LIZIZ(boolean z) {
        SourceFactory sourceFactory;
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null && (sourceFactory = this.LIZIZ) != null) {
                    this.LIZ = sourceFactory.newControllerInst(this, z);
                }
            }
        }
        return this.LIZ;
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController
    public final void installAndLoaded(boolean z, IPluginInstallCallback iPluginInstallCallback) {
        SourceFactory sourceFactory = this.LIZIZ;
        if (sourceFactory != null) {
            sourceFactory.setInstallCallback(iPluginInstallCallback);
        }
        if (LIZIZ(z) != null) {
            iPluginInstallCallback.onSuccess("com.ss.android.ugc.aweme.bytecast", z);
        }
    }

    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
    public final void init(Context context, Config config, IInitListener iInitListener) {
        ISourceController iSourceControllerLIZIZ = LIZIZ(false);
        if (iSourceControllerLIZIZ != null) {
            iSourceControllerLIZIZ.init(context, config, iInitListener);
        } else {
            iInitListener.onFail(66, "插件还没有加载成功", new IllegalStateException("bytecast_plugin not loaded"));
        }
    }
}
