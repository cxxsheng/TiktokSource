package com.bytedance.novel.open_novel_api.service;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DefaultNovelHomepageService implements INovelHomepageService {
    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final boolean currentIsMainActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final Fragment getFragmentInMainTab(Activity activity) {
        return null;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final String getNovelEnterFrom() {
        return "";
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final String getNovelEnterMethod() {
        return "";
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final Fragment getNovelFragment(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final long getPageOutTimeThreshold() {
        return PageSessionHandleDelay.DEFAULT;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final String getTabExtra(String str) {
        return null;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final IRouteListener getTabRouteListener() {
        return null;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final void goTab(String str, String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final boolean isDarkMode() {
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final boolean isNovelTabFragmentVisible(Context context) {
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final Fragment createNovelFragment() {
        return new Fragment();
    }
}
