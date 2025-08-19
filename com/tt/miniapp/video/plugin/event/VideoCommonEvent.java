package com.tt.miniapp.video.plugin.event;

import android.os.Bundle;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;

/* loaded from: classes43.dex */
public class VideoCommonEvent implements IVideoPluginEvent {
    public Bundle mArgs;
    public final int mType;

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginEvent
    public Bundle getArgs() {
        return this.mArgs;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginEvent
    public int getType() {
        return this.mType;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginEvent
    public void setArgs(Bundle bundle) {
        this.mArgs = bundle;
    }

    public VideoCommonEvent(int i) {
        this.mType = i;
    }

    public VideoCommonEvent(int i, Bundle bundle) {
        this.mType = i;
        this.mArgs = bundle;
    }
}
