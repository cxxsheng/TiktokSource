package com.bytedance.novel.open_novel_impl.feed;

import X.C1013620cNJ;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TabChangeListener implements IRouteListener {
    public static final String a;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        a = "NovelSDKTabChange";
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Bundle routeParams;
        String string;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        XTabUtil.LIZ.getClass();
        if (Intrinsics.areEqual(tabId, "homepage_novel_lite")) {
            ALog.i(a, "[onSuccess]");
            IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
            if (iHomePageRouteServiceLJIIIIZZ != null && (routeParams = iHomePageRouteServiceLJIIIIZZ.getRouteParams()) != null && (string = routeParams.getString("key_web_extra")) != null && string.length() != 0) {
                FeedWebExtraManager.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[addFeedWebExtra] category:");
                sb.append(tabId);
                sb.append(" extra ");
                sb.append(string);
                ALog.d("NovelSDKFeedWebExtraManager", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(tabId) && !TextUtils.isEmpty(string) && string != null) {
                    ConcurrentHashMap<String, FeedWebExtraItem> concurrentHashMap = FeedWebExtraManager.LIZIZ;
                    FeedWebExtraItem feedWebExtraItem = concurrentHashMap.get(tabId);
                    if (feedWebExtraItem == null) {
                        concurrentHashMap.put(tabId, new FeedWebExtraItem(string));
                    } else {
                        feedWebExtraItem.LIZIZ = SystemClock.elapsedRealtime();
                        feedWebExtraItem.LIZ = string;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        XTabUtil.LIZ.getClass();
        if (Intrinsics.areEqual(tabId, "homepage_novel_lite")) {
            String str = a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onFailed] go tab failed ");
            sb.append(url);
            ALog.e(str, StringBuilderCache.release(sb));
        }
    }
}
