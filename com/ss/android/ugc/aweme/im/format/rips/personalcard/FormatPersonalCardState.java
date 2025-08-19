package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatPersonalCardState extends C05I4 {
    public final UrlModel avatar;
    public final String description;
    public final String nickName;
    public final Function2<String, Integer, Unit> onClickListener;
    public final FormatPlayServiceLogic playServiceLogic;
    public final List<String> tags;

    public final FormatPersonalCardState copy(UrlModel urlModel, String str, String str2, List<String> list, Function2<? super String, ? super Integer, Unit> function2, FormatPlayServiceLogic formatPlayServiceLogic) {
        return new FormatPersonalCardState(urlModel, str, str2, list, function2, formatPlayServiceLogic);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormatPersonalCardState)) {
            return false;
        }
        FormatPersonalCardState formatPersonalCardState = (FormatPersonalCardState) obj;
        return Intrinsics.areEqual(this.avatar, formatPersonalCardState.avatar) && Intrinsics.areEqual(this.nickName, formatPersonalCardState.nickName) && Intrinsics.areEqual(this.description, formatPersonalCardState.description) && Intrinsics.areEqual(this.tags, formatPersonalCardState.tags) && Intrinsics.areEqual(this.onClickListener, formatPersonalCardState.onClickListener) && Intrinsics.areEqual(this.playServiceLogic, formatPersonalCardState.playServiceLogic);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatar;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.nickName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.tags;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Function2<String, Integer, Unit> function2 = this.onClickListener;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        FormatPlayServiceLogic formatPlayServiceLogic = this.playServiceLogic;
        return iHashCode5 + (formatPlayServiceLogic != null ? formatPlayServiceLogic.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatPersonalCardState(avatar=");
        sb.append(this.avatar);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", onClickListener=");
        sb.append(this.onClickListener);
        sb.append(", playServiceLogic=");
        sb.append(this.playServiceLogic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Function2<String, Integer, Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final FormatPlayServiceLogic getPlayServiceLogic() {
        return this.playServiceLogic;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public FormatPersonalCardState() {
        this(null, "", "", null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormatPersonalCardState(UrlModel urlModel, String str, String str2, List<String> list, Function2<? super String, ? super Integer, Unit> function2, FormatPlayServiceLogic formatPlayServiceLogic) {
        this.avatar = urlModel;
        this.nickName = str;
        this.description = str2;
        this.tags = list;
        this.onClickListener = function2;
        this.playServiceLogic = formatPlayServiceLogic;
    }
}
