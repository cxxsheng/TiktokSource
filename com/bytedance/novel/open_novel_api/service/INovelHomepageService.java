package com.bytedance.novel.open_novel_api.service;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;

/* loaded from: classes42.dex */
public interface INovelHomepageService {
    Fragment createNovelFragment();

    boolean currentIsMainActivity(Context context);

    Fragment getFragmentInMainTab(Activity activity);

    String getNovelEnterFrom();

    String getNovelEnterMethod();

    Fragment getNovelFragment(Context context, String str);

    long getPageOutTimeThreshold();

    String getTabExtra(String str);

    IRouteListener getTabRouteListener();

    void goTab(String str, String str2, boolean z);

    boolean isDarkMode();

    boolean isNovelTabFragmentVisible(Context context);
}
