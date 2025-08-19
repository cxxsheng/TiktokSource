package com.ss.android.ugc.aweme.jingxuan.core.api;

import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public interface IWatchLaterServiceJX {
    void cacheCurrentAweme(Aweme aweme);

    void checkIfCanShowWatchLaterGuide(Activity activity);

    Aweme consumeCurrentAweme();

    void markAddWatchLater();

    void markSideBarEntered();

    void startAddWatchLaterAnim(View view, Function0<Unit> function0);

    void startAddWatchLaterAnimInDetail(View view, Function0<Unit> function0);
}
