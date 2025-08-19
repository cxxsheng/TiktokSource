package com.ss.android.ugc.aweme.deeplink;

import android.app.Activity;
import android.net.Uri;
import android.view.View;

/* loaded from: classes20.dex */
public interface ISearchLuckyService {
    void addCount(Task task);

    String getCounterTaskStatus();

    String getQueryWord();

    String getTimerTaskStatus();

    void handle(Uri uri);

    void hidePendant(Task task, Activity activity);

    boolean isInterceptMainPageLanding(String str);

    boolean isSearchAITask();

    boolean isSearchInterest();

    boolean isSearchTask();

    void showAIPageTip(View view);

    void showMiddlePageTip(View view);

    void showPendant(Task task, Activity activity);

    void start();

    void startTimingPendant(Task task);

    void stopTimingPendant(Task task);
}
