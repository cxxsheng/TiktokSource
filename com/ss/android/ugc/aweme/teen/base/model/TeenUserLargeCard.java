package com.ss.android.ugc.aweme.teen.base.model;

import X.C404590Fmw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TeenUserLargeCard extends C404590Fmw {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("user_info")
    public final User userInfo;

    public final TeenUserLargeCard copy(User user, List<? extends Aweme> list) {
        return new TeenUserLargeCard(user, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenUserLargeCard)) {
            return false;
        }
        TeenUserLargeCard teenUserLargeCard = (TeenUserLargeCard) obj;
        return Intrinsics.areEqual(this.userInfo, teenUserLargeCard.userInfo) && Intrinsics.areEqual(this.awemeList, teenUserLargeCard.awemeList);
    }

    public int hashCode() {
        User user = this.userInfo;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        List<? extends Aweme> list = this.awemeList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenUserLargeCard(userInfo=");
        sb.append(this.userInfo);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final User getUserInfo() {
        return this.userInfo;
    }

    public TeenUserLargeCard() {
        this(null, null);
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public TeenUserLargeCard(User user, List<? extends Aweme> list) {
        this.userInfo = user;
        this.awemeList = list;
    }
}
