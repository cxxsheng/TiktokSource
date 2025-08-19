package com.ss.android.ugc.aweme.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class FeedDescStableEntryTimeConfig {
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(130));

    public static final class Config implements Serializable {

        @SerializedName("video_duration")
        public final long videoDuration = 60;

        public final long getVideoDuration() {
            return this.videoDuration;
        }
    }
}
