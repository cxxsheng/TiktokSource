package com.ss.android.ugc.aweme.homepage.land;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface IHomePageTabsChangeService {
    void registerHomePageTabsChangeListener(Function1<? super String, Unit> function1);

    void removeAllHomePageTabsChangeListener();
}
