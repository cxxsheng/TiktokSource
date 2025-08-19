package com.ss.android.ugc.aweme.services.social.closefriends;

import androidx.lifecycle.LiveData;

/* loaded from: classes12.dex */
public interface IMomentAutoShootViewModel {
    LiveData<AutoShootEnableState> getEnableAutoShootEvent();

    boolean isAutoShooting();
}
