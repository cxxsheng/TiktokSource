package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import com.bytedance.android.livesdkapi.depend.model.live.ChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LivePendantInfoState extends C05I4 {
    public final boolean canShow;
    public final IChatGroupExtendData chatGroupExtendData;
    public final boolean needAnim;
    public final boolean preViewEnd;

    private Object[] getObjects() {
        return new Object[]{this.chatGroupExtendData, Boolean.valueOf(this.canShow), Boolean.valueOf(this.needAnim), Boolean.valueOf(this.preViewEnd)};
    }

    public final LivePendantInfoState copy(IChatGroupExtendData chatGroupExtendData, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(chatGroupExtendData, "chatGroupExtendData");
        return new LivePendantInfoState(chatGroupExtendData, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePendantInfoState) {
            return CheckNpe.checkEqual(((LivePendantInfoState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePendantInfoState:%s,%s,%s,%s", getObjects());
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final IChatGroupExtendData getChatGroupExtendData() {
        return this.chatGroupExtendData;
    }

    public final boolean getNeedAnim() {
        return this.needAnim;
    }

    public final boolean getPreViewEnd() {
        return this.preViewEnd;
    }

    public LivePendantInfoState() {
        this(new ChatGroupExtendData(), false, false, false);
    }

    public LivePendantInfoState(IChatGroupExtendData chatGroupExtendData, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(chatGroupExtendData, "chatGroupExtendData");
        this.chatGroupExtendData = chatGroupExtendData;
        this.canShow = z;
        this.needAnim = z2;
        this.preViewEnd = z3;
    }
}
