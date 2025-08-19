package com.tt.miniapp.component.nativeview.liveplayer.core.event;

import android.os.Bundle;

/* loaded from: classes43.dex */
public interface ILivePlayerPluginEvent {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    int getAction();

    Bundle getArgs();

    void setArgs(Bundle bundle);
}
