package com.ss.android.ugc.aweme.comment.settings;

import X.C801202xr;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_magnifier_entrance_settings")
/* loaded from: classes12.dex */
public final class SearchMagnifierEntranceSettings {
    public static final Set<String> LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C801202xr LIZIZ;
    public static final Lazy LIZJ;

    static {
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "chat", "personal_homepage", "general_search", "recommend_page", "homepage_mediumvideo", "homepage_follow", "others_homepage", "search_result", "single_song", "homepage_fresh"});
        LIZ = of;
        LIZIZ = new C801202xr(of);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(157));
    }
}
