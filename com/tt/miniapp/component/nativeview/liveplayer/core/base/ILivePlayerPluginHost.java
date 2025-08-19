package com.tt.miniapp.component.nativeview.liveplayer.core.base;

import android.content.Context;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerPluginEvent;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import java.util.List;

/* loaded from: classes43.dex */
public interface ILivePlayerPluginHost {
    void addPlugin(ILivePlayerPlugin iLivePlayerPlugin);

    void clearPlugins();

    void dispatchFEEvent(Event event);

    void execCommand(int i, LivePlayerFEAction livePlayerFEAction);

    void execCommand(LivePlayerPluginEvent livePlayerPluginEvent, LivePlayerFEAction livePlayerFEAction);

    ILivePlayerPlugin findPlugin(int i);

    Context getContext();

    MiniAppContext getHostMiniAppContext();

    VideoGestureSupportViewGroup getPluginMainContainer();

    List<ILivePlayerPlugin> getPlugins();

    boolean notifyLivePlayerPluginEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent);

    void notifyPluginPriorityChanged();

    void removePlugin(ILivePlayerPlugin iLivePlayerPlugin);
}
