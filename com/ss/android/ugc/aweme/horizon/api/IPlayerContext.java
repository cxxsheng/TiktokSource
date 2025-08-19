package com.ss.android.ugc.aweme.horizon.api;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;

/* loaded from: classes28.dex */
public interface IPlayerContext {

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static boolean isInFastSpeedMode(IPlayerContext iPlayerContext) {
            return false;
        }
    }

    LifecycleOwner getLifeCycleOwner();

    LiveData<MusicProgressParams> getProgressLiveData();

    boolean isInFastSpeedMode();

    boolean isPlaying();
}
