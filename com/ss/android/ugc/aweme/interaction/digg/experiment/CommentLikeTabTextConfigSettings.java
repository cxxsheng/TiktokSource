package com.ss.android.ugc.aweme.interaction.digg.experiment;

import X.AnonymousClass1141;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("comment_like_tab_text_config")
/* loaded from: classes33.dex */
public final class CommentLikeTabTextConfigSettings {
    public static final CommentLikeTabTextConfigSettings LIZ = new CommentLikeTabTextConfigSettings();

    @Group(isDefault = true, value = "default")
    public static final AnonymousClass1141 LIZIZ = new AnonymousClass1141("点赞信息仅你可见，", "\n私密、被拉黑等状态的账号信息会被隐藏", "点赞信息公开可见，", "\n私密、被拉黑等状态的账号信息会被隐藏", "点赞信息你的互关朋友可见，", "\n私密、被拉黑等状态的账号信息会被隐藏");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(402));

    public static AnonymousClass1141 LIZ() {
        return (AnonymousClass1141) LIZJ.getValue();
    }
}
