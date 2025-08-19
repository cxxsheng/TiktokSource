package com.ss.cast.plugin.dy.source;

import android.content.Context;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.source.MirrorController;

/* loaded from: classes43.dex */
public interface ISourceController extends ISource {
    @Override // com.ss.cast.plugin.dy.source.ISource
    /* synthetic */ void deInit();

    @Override // com.ss.cast.plugin.dy.source.ISource
    /* synthetic */ MirrorController getMirrorController();

    @Override // com.ss.cast.plugin.dy.source.ISource
    /* synthetic */ void init(Context context, Config config, IInitListener iInitListener);

    void installAndLoaded(boolean z, IPluginInstallCallback iPluginInstallCallback);

    /* synthetic */ void setBrowseResultListener(IBrowseListener iBrowseListener);

    /* synthetic */ void startBrowse();

    /* synthetic */ void stopBrowse();
}
