package com.bytedance.novel.open_novel_impl.service;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.novel.open_novel_api.service.INovelHomepageService;
import com.bytedance.novel.open_novel_impl.feed.NovelTabFragment;
import com.bytedance.novel.open_novel_impl.feed.NovelTabLazyFragment;
import com.bytedance.novel.open_novel_impl.feed.XTabUtil;
import com.bytedance.novel.open_novel_impl.setting.NovelHomepageConfigSettings;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NovelHomepageServiceDefault implements INovelHomepageService {
    public static volatile NovelHomepageServiceDefault LIZ;

    public static NovelHomepageServiceDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (NovelHomepageServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new NovelHomepageServiceDefault();
                }
            }
        }
        return LIZ;
    }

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
        return "";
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

    public static INovelHomepageService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelHomepageService.class, false);
        if (serviceFromMap != null) {
            return (INovelHomepageService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public final Fragment createNovelFragment() {
        Bundle bundle = new Bundle();
        NovelHomepageConfigSettings.LIZ.getClass();
        bundle.putString("novel_schema", NovelHomepageConfigSettings.LIZ().LIZLLL());
        XTabUtil.LIZ.getClass();
        if (XTabUtil.LIZ()) {
            NovelTabFragment novelTabFragment = new NovelTabFragment();
            novelTabFragment.setArguments(bundle);
            return novelTabFragment;
        }
        NovelTabLazyFragment novelTabLazyFragment = new NovelTabLazyFragment();
        novelTabLazyFragment.setArguments(bundle);
        return novelTabLazyFragment;
    }
}
