package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("comment_setting_enable_ai_clone")
/* loaded from: classes11.dex */
public final class CommentEnableAiCloneSetting {
    public static final CommentEnableAiCloneSetting LIZ = new CommentEnableAiCloneSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(85));

    @JvmStatic
    public static final boolean isOpen() {
        LIZ.getClass();
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
