package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_gif_size_settings")
/* loaded from: classes18.dex */
public final class CommentGifSizeFixSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(111));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
