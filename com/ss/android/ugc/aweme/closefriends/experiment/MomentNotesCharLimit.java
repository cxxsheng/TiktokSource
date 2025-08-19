package com.ss.android.ugc.aweme.closefriends.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("notes_moment_max_input_count")
/* loaded from: classes24.dex */
public final class MomentNotesCharLimit {
    public static final MomentNotesCharLimit INSTANCE = new MomentNotesCharLimit();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(194));

    public final int getLimit() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
