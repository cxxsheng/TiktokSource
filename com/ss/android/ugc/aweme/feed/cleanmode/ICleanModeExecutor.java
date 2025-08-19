package com.ss.android.ugc.aweme.feed.cleanmode;

import X.C409790FvK;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes28.dex */
public interface ICleanModeExecutor {
    CleanModeCommand getLastCommand(Fragment fragment, String str);

    CleanModeCommand getLastCommand(FragmentActivity fragmentActivity);

    CleanModeCommand getLatestCommandByRequest(Fragment fragment, String str, String str2);

    void observeHolderAlpha(Fragment fragment, String str, Observer<C409790FvK> observer);

    void observeHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer);

    void observeHolderClean(FragmentActivity fragmentActivity, String str, Observer<CleanModeCommand> observer);

    void observeNonHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer);

    void observeNonHolderClean(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer);

    void removeHolderAlphaObserver(Fragment fragment, String str, Observer<C409790FvK> observer);

    void removeHolderCleanObserver(Fragment fragment, String str, Observer<CleanModeCommand> observer);

    void removeNonHolderCleanObserver(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer);
}
