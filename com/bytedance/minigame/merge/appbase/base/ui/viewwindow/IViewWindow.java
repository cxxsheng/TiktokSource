package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes10.dex */
public interface IViewWindow {
    Activity getActivity();

    Intent getIntent();

    ViewWindowRoot getRoot();

    void onActivityDestroy();

    void onActivityPause();

    void onActivityResult(int i, int i2, Intent intent);

    void onActivityResume();

    boolean onBackPressed();

    void onCreate();

    void onDestroy();

    void onThemeChanged(String str);

    void onViewPause(int i);

    void onViewResume(int i);
}
