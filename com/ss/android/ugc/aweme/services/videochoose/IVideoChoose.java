package com.ss.android.ugc.aweme.services.videochoose;

import androidx.fragment.app.Fragment;

/* loaded from: classes48.dex */
public interface IVideoChoose {

    public interface Callback {
        void onData(String str);
    }

    Fragment fragment();

    void loadData();
}
