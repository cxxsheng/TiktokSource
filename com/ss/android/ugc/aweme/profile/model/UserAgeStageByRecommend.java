package com.ss.android.ugc.aweme.profile.model;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes22.dex */
public @interface UserAgeStageByRecommend {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Set<Integer> ADULT_SET = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 4, 5});

        public static boolean LIZ(@UserAgeStageByRecommend int i) {
            return ADULT_SET.contains(Integer.valueOf(i));
        }
    }
}
