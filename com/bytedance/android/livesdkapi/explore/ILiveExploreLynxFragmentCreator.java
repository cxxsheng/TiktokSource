package com.bytedance.android.livesdkapi.explore;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* loaded from: classes25.dex */
public interface ILiveExploreLynxFragmentCreator {
    void callPauseLiveBridge();

    void callPlayLiveBridge();

    Fragment createLiveLynxFragment(Context context);

    Fragment createLiveWebFragment();

    boolean isTop();

    void release();
}
