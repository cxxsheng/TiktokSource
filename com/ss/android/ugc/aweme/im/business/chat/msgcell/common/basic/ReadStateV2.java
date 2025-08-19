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
public final class ReadStateV2 extends C05I4 {
    public final List<IMUser> cacheUserList;
    public final Function1<View, Unit> clickListener;
    public final String endText;
    public final ListLogicApi listLogicApi;
    public final long msgId;
    public final Integer resetMaxAvatar;
    public final boolean show;
    public final List<Long> userAvatars;

    public final ReadStateV2 copy(boolean z, String endText, List<Long> list, Integer num, ListLogicApi listLogicApi, Function1<? super View, Unit> function1, List<? extends IMUser> list2, long j) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        return new ReadStateV2(z, endText, list, num, listLogicApi, function1, list2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadStateV2)) {
            return false;
        }
        ReadStateV2 readStateV2 = (ReadStateV2) obj;
        return this.show == readStateV2.show && Intrinsics.areEqual(this.endText, readStateV2.endText) && Intrinsics.areEqual(this.userAvatars, readStateV2.userAvatars) && Intrinsics.areEqual(this.resetMaxAvatar, readStateV2.resetMaxAvatar) && Intrinsics.areEqual(this.listLogicApi, readStateV2.listLogicApi) && Intrinsics.areEqual(this.clickListener, readStateV2.clickListener) && Intrinsics.areEqual(this.cacheUserList, readStateV2.cacheUserList) && this.msgId == readStateV2.msgId;
    }

    public int hashCode() {
        int iHashCode = (((this.show ? 1231 : 1237) * 31) + this.endText.hashCode()) * 31;
        List<Long> list = this.userAvatars;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.resetMaxAvatar;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ListLogicApi listLogicApi = this.listLogicApi;
        int iHashCode4 = (iHashCode3 + (listLogicApi == null ? 0 : listLogicApi.hashCode())) * 31;
        Function1<View, Unit> function1 = this.clickListener;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        List<IMUser> list2 = this.cacheUserList;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        long j = this.msgId;
        return iHashCode6 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadStateV2(show=");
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
        sb.append(", cacheUserList=");
        sb.append(this.cacheUserList);
        sb.append(", msgId=");
        sb.append(this.msgId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<IMUser> getCacheUserList() {
        return this.cacheUserList;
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

    public final List<Long> getUserAvatars() {
        return this.userAvatars;
    }

    public ReadStateV2() {
        this(false, "", null, null, null, null, null, -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadStateV2(boolean z, String endText, List<Long> list, Integer num, ListLogicApi listLogicApi, Function1<? super View, Unit> function1, List<? extends IMUser> list2, long j) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        this.show = z;
        this.endText = endText;
        this.userAvatars = list;
        this.resetMaxAvatar = num;
        this.listLogicApi = listLogicApi;
        this.clickListener = function1;
        this.cacheUserList = list2;
        this.msgId = j;
    }
}
