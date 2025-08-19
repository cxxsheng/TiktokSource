package com.bytedance.android.livesdkapi.drawer;

import androidx.fragment.app.Fragment;

/* loaded from: classes52.dex */
public interface ILiveDrawerCommonFragment {
    Fragment getFragment();

    void refresh();

    long tabId();

    void tabOnClick();
}
