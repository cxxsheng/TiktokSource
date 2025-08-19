package com.ss.android.ugc.aweme.feedliveshare.api.viewmodel;

import androidx.lifecycle.ViewModel;

/* loaded from: classes12.dex */
public final class DefaultFeedVoipShareViewModel extends ViewModel implements IFeedVoipShareViewModel {
    public static volatile DefaultFeedVoipShareViewModel a;

    public static DefaultFeedVoipShareViewModel Yk1() {
        if (a == null) {
            synchronized (DefaultFeedVoipShareViewModel.class) {
                if (a == null) {
                    a = new DefaultFeedVoipShareViewModel();
                }
            }
        }
        return a;
    }
}
