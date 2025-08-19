package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AttachedInfo implements Serializable {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public int hashCode() {
        List<? extends Aweme> list = this.awemeList;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AttachedInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.AttachedInfo");
        if (Intrinsics.areEqual(this.awemeList, ((AttachedInfo) obj).awemeList)) {
            return true;
        }
        return false;
    }
}
