package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("comment_search_top_hot_expand")
/* loaded from: classes20.dex */
public final class CommentSearchTopHotExpandExp {
    public static final CommentSearchTopHotExpandExp INSTANCE = new CommentSearchTopHotExpandExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(470));

    public static final class ExpandConfig {

        @SerializedName("type")
        public final int LIZ;

        @SerializedName("left")
        public final int LIZIZ;

        @SerializedName("right")
        public final int LIZJ;

        @SerializedName("right_back_margin")
        public final int LIZLLL;

        @SerializedName("right_back_margin_no_full_btn")
        public final int LJ;

        public final int getLeft() {
            return this.LIZIZ;
        }

        public final int getRight() {
            return this.LIZJ;
        }

        public final int getType() {
            return this.LIZ;
        }

        public ExpandConfig() {
            this(0, 0, 0, 96, 96);
        }

        public ExpandConfig(int i, int i2, int i3, int i4, int i5) {
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = i3;
            this.LIZLLL = i4;
            this.LJ = i5;
        }
    }

    public final boolean enable() {
        return !Intrinsics.areEqual(getConfig(), (Object) null);
    }

    public final ExpandConfig getConfig() {
        return (ExpandConfig) LIZ.getValue();
    }
}
