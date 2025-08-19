package com.ss.android.ugc.aweme.feed.cleanmode;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes28.dex */
public interface ICleanModeService {
    void checkXiaomiPushPermission(Context context);

    boolean isActivityCleanModeOn(FragmentActivity fragmentActivity);

    boolean isCleanModeOn(Fragment fragment, String str);

    void markXiaomiPushPermissionGranted();

    void toggleCleanMode(Fragment fragment, String str, CleanModeCommand cleanModeCommand);

    void toggleCleanMode(FragmentActivity fragmentActivity, String str, CleanModeCommand cleanModeCommand);

    void toggleCleanModeInVH(Fragment fragment, String str, CleanModeCommand cleanModeCommand);

    void toggleHolderAlpha(Fragment fragment, String str, float f, boolean z);
}
