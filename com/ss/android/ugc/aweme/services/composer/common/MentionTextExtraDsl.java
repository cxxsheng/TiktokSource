package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.base.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MentionTextExtraDsl extends TextExtra implements Slab {
    public MentionTextExtraDsl() {
        super(0, 0, TextExtraType.TextExtraTypeUser, null, null, null);
    }

    public final User user(Function1<? super UserDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        UserDsl userDsl = new UserDsl();
        init.invoke(userDsl);
        setUser(userDsl);
        return userDsl;
    }
}
