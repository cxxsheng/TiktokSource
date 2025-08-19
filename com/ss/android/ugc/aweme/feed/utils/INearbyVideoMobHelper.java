package com.ss.android.ugc.aweme.feed.utils;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public interface INearbyVideoMobHelper {
    void LIZIZ(Aweme aweme, String str, String str2, Function2<? super String, ? super String, Unit> function2);

    String LIZJ(Aweme aweme);

    String LIZLLL(NearbyPageType nearbyPageType);

    String LJ(NearbyPageType nearbyPageType);

    void LJFF(String str, Function2<? super String, ? super String, Unit> function2);

    String injectCommonTransInfo();

    String injectLifeExtraInfo();
}
