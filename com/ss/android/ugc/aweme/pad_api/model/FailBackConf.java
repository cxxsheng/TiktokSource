package com.ss.android.ugc.aweme.pad_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FailBackConf {

    @SerializedName("failback_landing_time")
    public Integer failBackLandingTime;

    @SerializedName("landing_disable_scene")
    public List<String> landingDisableScene;

    public final FailBackConf copy(List<String> list, Integer num) {
        return new FailBackConf(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FailBackConf)) {
            return false;
        }
        FailBackConf failBackConf = (FailBackConf) obj;
        return Intrinsics.areEqual(this.landingDisableScene, failBackConf.landingDisableScene) && Intrinsics.areEqual(this.failBackLandingTime, failBackConf.failBackLandingTime);
    }

    public int hashCode() {
        List<String> list = this.landingDisableScene;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.failBackLandingTime;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FailBackConf(landingDisableScene=");
        sb.append(this.landingDisableScene);
        sb.append(", failBackLandingTime=");
        sb.append(this.failBackLandingTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFailBackLandingTime() {
        return this.failBackLandingTime;
    }

    public final List<String> getLandingDisableScene() {
        return this.landingDisableScene;
    }

    public FailBackConf() {
        this(null, null);
    }

    public final void setFailBackLandingTime(Integer num) {
        this.failBackLandingTime = num;
    }

    public final void setLandingDisableScene(List<String> list) {
        this.landingDisableScene = list;
    }

    public FailBackConf(List<String> list, Integer num) {
        this.landingDisableScene = list;
        this.failBackLandingTime = num;
    }
}
