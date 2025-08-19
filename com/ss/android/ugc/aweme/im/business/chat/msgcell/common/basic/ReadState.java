package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadState extends C05I4 {
    public final Function1<View, Unit> clickListener;
    public final String endText;
    public final ListLogicApi listLogicApi;
    public final long msgId;
    public final Integer resetMaxAvatar;
    public final boolean show;
    public final List<IMUser> userAvatars;

    public final ReadState copy(boolean z, String endText, List<? extends IMUser> list, Integer num, ListLogicApi listLogicApi, Function1<? super View, Unit> function1, long j) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        return new ReadState(z, endText, list, num, listLogicApi, function1, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadState)) {
            return false;
        }
        ReadState readState = (ReadState) obj;
        return this.show == readState.show && Intrinsics.areEqual(this.endText, readState.endText) && Intrinsics.areEqual(this.userAvatars, readState.userAvatars) && Intrinsics.areEqual(this.resetMaxAvatar, readState.resetMaxAvatar) && Intrinsics.areEqual(this.listLogicApi, readState.listLogicApi) && Intrinsics.areEqual(this.clickListener, readState.clickListener) && this.msgId == readState.msgId;
    }

    public int hashCode() {
        int iHashCode = (((this.show ? 1231 : 1237) * 31) + this.endText.hashCode()) * 31;
        List<IMUser> list = this.userAvatars;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.resetMaxAvatar;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ListLogicApi listLogicApi = this.listLogicApi;
        int iHashCode4 = (iHashCode3 + (listLogicApi == null ? 0 : listLogicApi.hashCode())) * 31;
        Function1<View, Unit> function1 = this.clickListener;
        int iHashCode5 = (iHashCode4 + (function1 != null ? function1.hashCode() : 0)) * 31;
        long j = this.msgId;
        return iHashCode5 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadState(show=");
        sb.append(this.show);
        sb.append(", endText=");
        sb.append(this.endText);
        sb.append(", userAvatars=");
        sb.append(this.userAvatars);
        sb.append(", resetMaxAvatar=");
        sb.append(this.resetMaxAvatar);
        sb.append(", listLogicApi=");
        sb.append(this.listLogicApi);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(", msgId=");
        sb.append(this.msgId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<View, Unit> getClickListener() {
        return this.clickListener;
    }

    public final String getEndText() {
        return this.endText;
    }

    public final ListLogicApi getListLogicApi() {
        return this.listLogicApi;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final Integer getResetMaxAvatar() {
        return this.resetMaxAvatar;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final List<IMUser> getUserAvatars() {
        return this.userAvatars;
    }

    public ReadState() {
        this(false, "", null, null, null, null, -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadState(boolean z, String endText, List<? extends IMUser> list, Integer num, ListLogicApi listLogicApi, Function1<? super View, Unit> function1, long j) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        this.show = z;
        this.endText = endText;
        this.userAvatars = list;
        this.resetMaxAvatar = num;
        this.listLogicApi = listLogicApi;
        this.clickListener = function1;
        this.msgId = j;
    }
}
