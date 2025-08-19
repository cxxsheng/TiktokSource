package com.tt.miniapp.component.nativeview.liveplayer.core.event;

import android.os.Bundle;

/* loaded from: classes43.dex */
public final class LivePlayerPluginEvent implements ILivePlayerPluginEvent {
    public static final Companion Companion = new Companion();
    public final int mAction;
    public Bundle mArgs;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent
    public int getAction() {
        return this.mAction;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent
    public Bundle getArgs() {
        return this.mArgs;
    }

    public final Bundle getMArgs() {
        return this.mArgs;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent
    public void setArgs(Bundle bundle) {
        this.mArgs = bundle;
    }

    public final void setMArgs(Bundle bundle) {
        this.mArgs = bundle;
    }

    public LivePlayerPluginEvent(int i) {
        this(i, null);
    }

    public LivePlayerPluginEvent(int i, Bundle bundle) {
        this.mAction = i;
        this.mArgs = bundle;
    }
}
