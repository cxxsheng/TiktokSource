package com.bytedance.bdp.live.livecontainer.base;

import android.view.Surface;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener;
import com.bytedance.bdp.live.livecontainer.base.LiveContainerParams;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;

/* loaded from: classes25.dex */
public interface ILivePluginInstanceLauncher<P extends LiveContainerParams, L extends ILivePluginStatusListener> {
    void download(LiveSchemaInfo liveSchemaInfo, P p, L l);

    void open(LiveSchemaInfo liveSchemaInfo, P p, L l);

    void setSurface(String str, Surface surface);
}
