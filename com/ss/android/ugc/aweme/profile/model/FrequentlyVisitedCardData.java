package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FrequentlyVisitedCardData {

    @SerializedName("subtile_unwatch_avatar")
    public final UrlModel subTitleUnwatchAvatar;

    @SerializedName("freq_user_buddle_avatar_list")
    public final List<UrlModel> unwatchUserAvatars;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrequentlyVisitedCardData)) {
            return false;
        }
        FrequentlyVisitedCardData frequentlyVisitedCardData = (FrequentlyVisitedCardData) obj;
        return Intrinsics.areEqual(this.unwatchUserAvatars, frequentlyVisitedCardData.unwatchUserAvatars) && Intrinsics.areEqual(this.subTitleUnwatchAvatar, frequentlyVisitedCardData.subTitleUnwatchAvatar);
    }

    public final int hashCode() {
        List<UrlModel> list = this.unwatchUserAvatars;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        UrlModel urlModel = this.subTitleUnwatchAvatar;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequentlyVisitedCardData(unwatchUserAvatars=");
        sb.append(this.unwatchUserAvatars);
        sb.append(", subTitleUnwatchAvatar=");
        sb.append(this.subTitleUnwatchAvatar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.subTitleUnwatchAvatar;
    }

    public FrequentlyVisitedCardData() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FrequentlyVisitedCardData(List<? extends UrlModel> list, UrlModel urlModel) {
        this.unwatchUserAvatars = list;
        this.subTitleUnwatchAvatar = urlModel;
    }
}
