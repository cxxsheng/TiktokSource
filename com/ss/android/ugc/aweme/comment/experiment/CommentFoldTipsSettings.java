package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_fold_text_setting")
/* loaded from: classes18.dex */
public final class CommentFoldTipsSettings {

    @Group(isDefault = true, value = "评论折叠文案")
    public static final CommentFoldText LIZ = new CommentFoldText();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(107));
}
