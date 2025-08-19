package com.ss.android.ugc.aweme.comment.settings;

import X.C801102xq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_magnifier_black_list_settings")
/* loaded from: classes12.dex */
public final class SearchMagnifierBlackListSettings {
    public static final Set<String> LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C801102xq LIZIZ;
    public static final Lazy LIZJ;

    static {
        Set<String> of = SetsKt__SetsJVMKt.setOf("recommend_page");
        LIZ = of;
        LIZIZ = new C801102xq(of);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(156));
    }
}
