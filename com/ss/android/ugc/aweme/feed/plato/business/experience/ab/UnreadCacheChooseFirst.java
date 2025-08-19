package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("unread_choose_first")
/* loaded from: classes.dex */
public final class UnreadCacheChooseFirst {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UnreadCacheChooseFirst$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnreadCacheChooseFirst$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = UnreadCacheChooseFirst.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "unread_choose_first", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnreadCacheChooseFirst", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
