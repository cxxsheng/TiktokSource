package com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.experiment;

import X.C0IIG;
import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class PadMoviePlayTogetherConfig implements Serializable {

    @SerializedName("support_float_window_entrance")
    public Integer supportFloatWindowEntrance;

    public final Integer getSupportFloatWindowEntrance() {
        return this.supportFloatWindowEntrance;
    }

    public PadMoviePlayTogetherConfig() {
        int i;
        if (C0IIG.LIZ()) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            i = 1;
        } else {
            i = 0;
        }
        this.supportFloatWindowEntrance = Integer.valueOf(i);
    }

    public final void setSupportFloatWindowEntrance(Integer num) {
        this.supportFloatWindowEntrance = num;
    }
}
