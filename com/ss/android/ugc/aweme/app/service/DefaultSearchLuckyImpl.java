package com.ss.android.ugc.aweme.app.service;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultSearchLuckyImpl implements ISearchLuckyService {
    public static DefaultSearchLuckyImpl LIZIZ() {
        return new DefaultSearchLuckyImpl();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void addCount(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final String getCounterTaskStatus() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final String getQueryWord() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final String getTimerTaskStatus() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void handle(Uri uri) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void hidePendant(Task task, Activity activity) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final boolean isInterceptMainPageLanding(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final boolean isSearchAITask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final boolean isSearchInterest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final boolean isSearchTask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void showAIPageTip(View view) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void showMiddlePageTip(View view) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void showPendant(Task task, Activity activity) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void start() {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void startTimingPendant(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public final void stopTimingPendant(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    public static ISearchLuckyService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchLuckyService.class, false);
        if (serviceFromMap != null) {
            return (ISearchLuckyService) serviceFromMap;
        }
        return new DefaultSearchLuckyImpl();
    }
}
