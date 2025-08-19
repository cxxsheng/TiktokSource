package com.tt.miniapp.base.ui.viewwindow;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes4.dex */
public interface IViewWindow {
    Activity getActivity();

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

    void onViewStop();
}
