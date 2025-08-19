package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C05I4;
import X.C1707510uQU;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatPersonalCardStateV2 extends C05I4 {
    public final UrlModel avatar;
    public final String creatorNickName;
    public final String description;
    public final Message msg;
    public final String nickName;
    public final Function1<String, Unit> onClickListener;
    public final List<C1707510uQU> tags;
    public final long visitorNum;

    public final FormatPersonalCardStateV2 copy(Message message, UrlModel urlModel, String str, String str2, long j, String str3, List<C1707510uQU> list, Function1<? super String, Unit> function1) {
        return new FormatPersonalCardStateV2(message, urlModel, str, str2, j, str3, list, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormatPersonalCardStateV2)) {
            return false;
        }
        FormatPersonalCardStateV2 formatPersonalCardStateV2 = (FormatPersonalCardStateV2) obj;
        return Intrinsics.areEqual(this.msg, formatPersonalCardStateV2.msg) && Intrinsics.areEqual(this.avatar, formatPersonalCardStateV2.avatar) && Intrinsics.areEqual(this.nickName, formatPersonalCardStateV2.nickName) && Intrinsics.areEqual(this.creatorNickName, formatPersonalCardStateV2.creatorNickName) && this.visitorNum == formatPersonalCardStateV2.visitorNum && Intrinsics.areEqual(this.description, formatPersonalCardStateV2.description) && Intrinsics.areEqual(this.tags, formatPersonalCardStateV2.tags) && Intrinsics.areEqual(this.onClickListener, formatPersonalCardStateV2.onClickListener);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.nickName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.creatorNickName;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        long j = this.visitorNum;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.description;
        int iHashCode5 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1707510uQU> list = this.tags;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Function1<String, Unit> function1 = this.onClickListener;
        return iHashCode6 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatPersonalCardStateV2(msg=");
        sb.append(this.msg);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", creatorNickName=");
        sb.append(this.creatorNickName);
        sb.append(", visitorNum=");
        sb.append(this.visitorNum);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", onClickListener=");
        sb.append(this.onClickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getCreatorNickName() {
        return this.creatorNickName;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Function1<String, Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final List<C1707510uQU> getTags() {
        return this.tags;
    }

    public final long getVisitorNum() {
        return this.visitorNum;
    }

    public FormatPersonalCardStateV2() {
        this(null, null, "", "", 0L, "", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormatPersonalCardStateV2(Message message, UrlModel urlModel, String str, String str2, long j, String str3, List<C1707510uQU> list, Function1<? super String, Unit> function1) {
        this.msg = message;
        this.avatar = urlModel;
        this.nickName = str;
        this.creatorNickName = str2;
        this.visitorNum = j;
        this.description = str3;
        this.tags = list;
        this.onClickListener = function1;
    }
}
