package com.ss.cast.plugin.dy.source;

import android.content.Context;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.ss.cast.source.MirrorController;

/* loaded from: classes43.dex */
public interface ISource {
    void deInit();

    MirrorController getMirrorController();

    void init(Context context, Config config, IInitListener iInitListener);
}
