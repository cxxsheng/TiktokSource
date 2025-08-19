package com.ss.android.ugc.aweme.profile.experiment;

import X.C19448010w7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("comment_collect_tab_text_config")
/* loaded from: classes33.dex */
public final class CommentCollectTabTextConfigSettings {
    public static final CommentCollectTabTextConfigSettings LIZ = new CommentCollectTabTextConfigSettings();

    @Group(isDefault = true, value = "default")
    public static final C19448010w7 LIZIZ = new C19448010w7("收藏信息仅你可见。\n私密、被拉黑等状态的账号信息会被隐藏", "收藏信息仅你可见。\n私密、被拉黑等状态的账号信息会被隐藏");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(519));
}
