package com.ss.android.ugc.aweme.comment.settings;

import X.C783202ux;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_comment_list_page_show_directly_magnifier")
/* loaded from: classes12.dex */
public final class SearchCommentListPageShowMagnifierDirectlySettings {
    public static final SearchCommentListPageShowMagnifierDirectlySettings LIZ = new SearchCommentListPageShowMagnifierDirectlySettings();
    public static final Set<String> LIZIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C783202ux LIZJ;
    public static final Lazy LIZLLL;

    static {
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "homepage_follow"});
        LIZIZ = of;
        LIZJ = new C783202ux(of);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(155));
    }
}
