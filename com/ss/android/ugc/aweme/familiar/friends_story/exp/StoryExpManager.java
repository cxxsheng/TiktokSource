package com.ss.android.ugc.aweme.familiar.friends_story.exp;

import com.ss.android.ugc.aweme.familiar.story.exp.FriendsStoryStyleExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class StoryExpManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(477));

    @JvmStatic
    public static final boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue() || !((Boolean) FriendsStoryStyleExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
