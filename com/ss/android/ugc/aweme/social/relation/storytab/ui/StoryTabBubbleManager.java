package com.ss.android.ugc.aweme.social.relation.storytab.ui;

import X.C19382710la;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryTabBubbleManager {
    public static final Lazy<C19382710la> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(689));
    public final ProfileBubbleManager LIZ;

    public StoryTabBubbleManager(ProfileBubbleManager profileBubbleManager) {
        Intrinsics.checkNotNullParameter(profileBubbleManager, "profileBubbleManager");
        this.LIZ = profileBubbleManager;
    }
}
