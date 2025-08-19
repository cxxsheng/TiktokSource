package com.ss.android.ugc.aweme.common.follow;

import X.C19322510bs;
import X.C19322610bt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowUserButtonTextConfig implements Serializable {
    public static final C19322610bt Companion = new Object() { // from class: X.10bt
    };

    @SerializedName("friends")
    public String doubleFollowedText;

    @SerializedName("be_followed")
    public String followBackText;

    @SerializedName("follow")
    public String followText;

    @SerializedName("followed")
    public String followedText;

    @SerializedName("request")
    public String requestedText;

    public final String getDoubleFollowedText() {
        return this.doubleFollowedText;
    }

    public final String getFollowBackText() {
        return this.followBackText;
    }

    public final String getFollowText() {
        return this.followText;
    }

    public final String getFollowedText() {
        return this.followedText;
    }

    public final String getRequestedText() {
        return this.requestedText;
    }

    @JvmStatic
    public static final FollowUserButtonTextConfig build() {
        Companion.getClass();
        return new C19322510bs().LIZ();
    }

    @JvmStatic
    public static final FollowUserButtonTextConfig build(Function1<? super C19322510bs, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        C19322510bs c19322510bs = new C19322510bs();
        block.invoke(c19322510bs);
        return c19322510bs.LIZ();
    }
}
