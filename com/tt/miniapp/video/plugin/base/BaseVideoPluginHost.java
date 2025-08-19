package com.tt.miniapp.video.plugin.base;

import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.video.VideoView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class BaseVideoPluginHost implements IVideoPluginHost {
    public VideoView.EventSubscriber eventSubscriber = new VideoView.EventSubscriber() { // from class: com.tt.miniapp.video.plugin.base.BaseVideoPluginHost$eventSubscriber$1
        @Override // com.tt.miniapp.component.nativeview.video.VideoView.EventSubscriber
        public void onEvent(Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }
    };
    public ArrayList<IVideoPlugin> plugins;

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void execCommand(int i) {
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void execCommand(IVideoPluginCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public VideoView.EventSubscriber getEventsSubscriber() {
        return this.eventSubscriber;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public ArrayList<IVideoPlugin> getVideoPlugins() {
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void clearPlugins() {
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            Iterator<IVideoPlugin> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onUnregister(this);
            }
            ArrayList<IVideoPlugin> arrayList2 = this.plugins;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.clear();
        }
    }

    public final void subscribeEvents(VideoView.EventSubscriber eventSubscriber) {
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        this.eventSubscriber = eventSubscriber;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void removePlugin(IVideoPlugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            arrayList.remove(plugin);
        }
        plugin.onUnregister(this);
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void addPlugin(IVideoPlugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (this.plugins == null) {
            this.plugins = new ArrayList<>();
        }
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        Intrinsics.checkNotNull(arrayList);
        if (!arrayList.contains(plugin)) {
            ArrayList<IVideoPlugin> arrayList2 = this.plugins;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(plugin);
        }
        plugin.onRegister(this);
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public IVideoPlugin findPlugin(int i) {
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        if (arrayList == null) {
            return null;
        }
        Intrinsics.checkNotNull(arrayList);
        Iterator<IVideoPlugin> it = arrayList.iterator();
        while (it.hasNext()) {
            IVideoPlugin next = it.next();
            if (next.getPluginType() == i) {
                return next;
            }
        }
        return null;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public boolean notifyVideoPluginEvent(IVideoPluginEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ArrayList<IVideoPlugin> arrayList = this.plugins;
        boolean z = false;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            Iterator<IVideoPlugin> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().handleVideoEvent(event)) {
                    z = true;
                }
            }
        }
        return z;
    }
}
