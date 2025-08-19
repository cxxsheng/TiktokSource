package com.tt.miniapp.component.nativeview.liveplayer.core.base;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFECustomEvent;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class BaseLivePlayerPluginHost implements ILivePlayerPluginHost {
    public IFEEventDispatcher mFEEventDispatcher = new IFEEventDispatcher() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPluginHost$mFEEventDispatcher$1
        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public void handleEvent(Event event, JSONObject params) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public JSONObject addCommonParams(JSONObject jSONObject) {
            IFEEventDispatcher.DefaultImpls.addCommonParams(this, jSONObject);
            return jSONObject;
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher
        public void onEvent(Event event) {
            IFEEventDispatcher.DefaultImpls.onEvent(this, event);
        }
    };
    public PriorityQueue<ILivePlayerPlugin> mPlugins;

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public List<ILivePlayerPlugin> getPlugins() {
        PriorityQueue<ILivePlayerPlugin> priorityQueue = this.mPlugins;
        if (priorityQueue != null) {
            return CollectionsKt___CollectionsKt.toMutableList((Collection) priorityQueue);
        }
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void clearPlugins() {
        PriorityQueue<ILivePlayerPlugin> priorityQueue = this.mPlugins;
        if (priorityQueue != null) {
            Iterator<ILivePlayerPlugin> it = priorityQueue.iterator();
            while (it.hasNext()) {
                it.next().onUnregister(this);
            }
        }
        PriorityQueue<ILivePlayerPlugin> priorityQueue2 = this.mPlugins;
        if (priorityQueue2 != null) {
            priorityQueue2.clear();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getPluginMainContainer());
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void notifyPluginPriorityChanged() {
        PriorityQueue<ILivePlayerPlugin> priorityQueue;
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        PriorityQueue priorityQueue2 = new PriorityQueue((PriorityQueue) this.mPlugins);
        int size = priorityQueue2.size();
        int i = 0;
        while (!priorityQueue2.isEmpty()) {
            ILivePlayerPlugin iLivePlayerPlugin = (ILivePlayerPlugin) priorityQueue2.poll();
            if (iLivePlayerPlugin != null) {
                View pluginRootView = iLivePlayerPlugin.getPluginRootView();
                if (!iLivePlayerPlugin.getVisibility()) {
                    int iIndexOfChild = pluginMainContainer.indexOfChild(pluginRootView);
                    if (iIndexOfChild >= 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(pluginMainContainer, iIndexOfChild);
                    }
                } else if (pluginMainContainer.getChildCount() == i) {
                    pluginMainContainer.addView(pluginRootView, i);
                } else {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, pluginMainContainer.getChildCount() - 1);
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(pluginMainContainer, iCoerceAtMost), pluginRootView)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(pluginMainContainer, iCoerceAtMost);
                        int iIndexOfChild2 = pluginMainContainer.indexOfChild(pluginRootView);
                        if (iIndexOfChild2 >= 0) {
                            if (iIndexOfChild2 != iCoerceAtMost) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(pluginMainContainer, pluginRootView);
                                pluginMainContainer.addView(pluginRootView, iCoerceAtMost);
                            }
                        } else {
                            pluginMainContainer.addView(pluginRootView, iCoerceAtMost);
                        }
                    }
                    i++;
                    if (priorityQueue2.isEmpty() && size < pluginMainContainer.getChildCount()) {
                        int childCount = pluginMainContainer.getChildCount();
                        for (int i2 = i; i2 < childCount; i2++) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(pluginMainContainer, i2);
                        }
                    }
                }
            }
        }
        if (DebugUtil.DEBUGLOG && (priorityQueue = this.mPlugins) != null) {
            Iterator<ILivePlayerPlugin> it = priorityQueue.iterator();
            while (it.hasNext()) {
                ILivePlayerPlugin next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin{");
                sb.append(next);
                sb.append(", priority = ");
                sb.append(next.getPriority());
                sb.append(", visibile = ");
                sb.append(next.getVisibility());
                sb.append("}, view's position = ");
                sb.append(getPluginMainContainer().indexOfChild(next.getPluginRootView()));
                BdpLogger.d("BaseLivePlayerPluginHost", StringBuilderCache.release(sb));
            }
        }
    }

    public final void setEventDispatcher(IFEEventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.mFEEventDispatcher = eventDispatcher;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void dispatchFEEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mFEEventDispatcher.onEvent(event);
    }

    public final void dispatchFEEvent(LivePlayerFEAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        dispatchFEEvent(new LivePlayerFECustomEvent(action));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void removePlugin(ILivePlayerPlugin iLivePlayerPlugin) {
        PriorityQueue<ILivePlayerPlugin> priorityQueue;
        if (iLivePlayerPlugin != null && (priorityQueue = this.mPlugins) != null && CollectionsKt___CollectionsKt.indexOf(priorityQueue, iLivePlayerPlugin) >= 0) {
            PriorityQueue<ILivePlayerPlugin> priorityQueue2 = this.mPlugins;
            if (priorityQueue2 != null) {
                priorityQueue2.remove(iLivePlayerPlugin);
            }
            iLivePlayerPlugin.notifyPluginVisibilityChanged(false);
            iLivePlayerPlugin.onUnregister(this);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void addPlugin(ILivePlayerPlugin iLivePlayerPlugin) {
        if (iLivePlayerPlugin == null) {
            return;
        }
        if (this.mPlugins == null) {
            this.mPlugins = new PriorityQueue<>();
        }
        PriorityQueue<ILivePlayerPlugin> priorityQueue = this.mPlugins;
        if (priorityQueue != null && !priorityQueue.contains(iLivePlayerPlugin)) {
            PriorityQueue<ILivePlayerPlugin> priorityQueue2 = this.mPlugins;
            if (priorityQueue2 != null) {
                priorityQueue2.add(iLivePlayerPlugin);
            }
            iLivePlayerPlugin.onRegister(this);
            notifyPluginPriorityChanged();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public ILivePlayerPlugin findPlugin(int i) {
        boolean z;
        PriorityQueue<ILivePlayerPlugin> priorityQueue;
        PriorityQueue<ILivePlayerPlugin> priorityQueue2 = this.mPlugins;
        if (priorityQueue2 != null && !priorityQueue2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (priorityQueue = this.mPlugins) != null) {
            Iterator<ILivePlayerPlugin> it = priorityQueue.iterator();
            while (it.hasNext()) {
                ILivePlayerPlugin next = it.next();
                if (next.getPluginType() == i) {
                    return next;
                }
            }
        }
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public boolean notifyLivePlayerPluginEvent(ILivePlayerPluginEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PriorityQueue<ILivePlayerPlugin> priorityQueue = this.mPlugins;
        if (priorityQueue != null) {
            Iterator<ILivePlayerPlugin> it = priorityQueue.iterator();
            while (it.hasNext()) {
                if (it.next().handleLivePlayerEvent(event)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
