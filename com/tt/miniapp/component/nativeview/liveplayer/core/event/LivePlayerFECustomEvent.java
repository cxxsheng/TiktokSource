package com.tt.miniapp.component.nativeview.liveplayer.core.event;

import com.tt.miniapp.component.Event;

/* loaded from: classes43.dex */
public final class LivePlayerFECustomEvent extends Event {
    public final LivePlayerFEAction mAction;

    public final LivePlayerFEAction getMAction() {
        return this.mAction;
    }

    public LivePlayerFECustomEvent(LivePlayerFEAction livePlayerFEAction) {
        super("live_player_fe_action");
        this.mAction = livePlayerFEAction;
    }
}
