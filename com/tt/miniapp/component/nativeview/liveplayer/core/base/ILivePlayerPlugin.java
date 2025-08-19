package com.tt.miniapp.component.nativeview.liveplayer.core.base;

import android.view.View;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface ILivePlayerPlugin extends Comparable<ILivePlayerPlugin> {
    int compareTo(ILivePlayerPlugin iLivePlayerPlugin);

    ILivePlayerPluginHost getHost();

    View getPluginRootView();

    int getPluginType();

    int getPriority();

    boolean getVisibility();

    boolean handleLivePlayerEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent);

    void notifyPluginVisibilityChanged(boolean z);

    void onRegister(ILivePlayerPluginHost iLivePlayerPluginHost);

    void onUnregister(ILivePlayerPluginHost iLivePlayerPluginHost);

    void setHost(ILivePlayerPluginHost iLivePlayerPluginHost);

    public static final class DefaultImpls {
        public static void setMPriority(ILivePlayerPlugin iLivePlayerPlugin, int i) {
        }

        public static int getMPriority(ILivePlayerPlugin iLivePlayerPlugin) {
            return iLivePlayerPlugin.getPluginType();
        }

        public static int getPriority(ILivePlayerPlugin iLivePlayerPlugin) {
            return getMPriority(iLivePlayerPlugin);
        }

        public static void notifyPluginVisibilityChanged(ILivePlayerPlugin iLivePlayerPlugin, boolean z) {
            ILivePlayerPluginHost host = iLivePlayerPlugin.getHost();
            if (host != null) {
                host.notifyPluginPriorityChanged();
            }
        }

        public static int compareTo(ILivePlayerPlugin iLivePlayerPlugin, ILivePlayerPlugin other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.compare(getMPriority(iLivePlayerPlugin), getMPriority(other));
        }
    }
}
