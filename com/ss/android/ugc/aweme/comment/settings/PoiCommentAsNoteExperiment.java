package com.ss.android.ugc.aweme.comment.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("enable_publish_life_comment_as_note")
/* loaded from: classes28.dex */
public final class PoiCommentAsNoteExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(96));

    @ABKey("enable_publish_life_comment_feed_rate_opt")
    public static final class RateType {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(94));
    }

    @ABKey("enable_publish_life_comment_feed_tag_opt_style")
    public static final class TagType {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(95));
    }

    @ABKey("enable_publish_life_comment_feed_click_opt")
    public static final class ClickType {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(92));

        public static final boolean LIZ() {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
    }

    @ABKey("enable_publish_life_comment_feed_play_as_note")
    public static final class DotType {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(93));

        public static final boolean LIZ() {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
    }
}
