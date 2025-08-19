package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C581130Mk0;
import X.C581240MkB;
import X.C581250MkC;
import X.C581260MkD;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class NoticeState extends C05I4 {
    public final C581260MkD belowInfo;
    public final BaseContent content;
    public final C581240MkB groupNoticeData;
    public final C581130Mk0 info;
    public final boolean isWallpaperSet;
    public final Message msg;
    public final int noticeViewMaxWidth;
    public final C581250MkC smartAssistantTipsData;

    public final NoticeState copy(C581130Mk0 c581130Mk0, boolean z, C581260MkD c581260MkD, Message message, BaseContent baseContent, C581250MkC c581250MkC, C581240MkB c581240MkB, int i) {
        return new NoticeState(c581130Mk0, z, c581260MkD, message, baseContent, c581250MkC, c581240MkB, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeState)) {
            return false;
        }
        NoticeState noticeState = (NoticeState) obj;
        return Intrinsics.areEqual(this.info, noticeState.info) && this.isWallpaperSet == noticeState.isWallpaperSet && Intrinsics.areEqual(this.belowInfo, noticeState.belowInfo) && Intrinsics.areEqual(this.msg, noticeState.msg) && Intrinsics.areEqual(this.content, noticeState.content) && Intrinsics.areEqual(this.smartAssistantTipsData, noticeState.smartAssistantTipsData) && Intrinsics.areEqual(this.groupNoticeData, noticeState.groupNoticeData) && this.noticeViewMaxWidth == noticeState.noticeViewMaxWidth;
    }

    public int hashCode() {
        C581130Mk0 c581130Mk0 = this.info;
        int iHashCode = (((c581130Mk0 == null ? 0 : c581130Mk0.hashCode()) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31;
        C581260MkD c581260MkD = this.belowInfo;
        int iHashCode2 = (iHashCode + (c581260MkD == null ? 0 : c581260MkD.hashCode())) * 31;
        Message message = this.msg;
        int iHashCode3 = (iHashCode2 + (message == null ? 0 : message.hashCode())) * 31;
        BaseContent baseContent = this.content;
        int iHashCode4 = (iHashCode3 + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        C581250MkC c581250MkC = this.smartAssistantTipsData;
        int iHashCode5 = (iHashCode4 + (c581250MkC == null ? 0 : c581250MkC.hashCode())) * 31;
        C581240MkB c581240MkB = this.groupNoticeData;
        return ((iHashCode5 + (c581240MkB != null ? c581240MkB.hashCode() : 0)) * 31) + this.noticeViewMaxWidth;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeState(info=");
        sb.append(this.info);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", belowInfo=");
        sb.append(this.belowInfo);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", smartAssistantTipsData=");
        sb.append(this.smartAssistantTipsData);
        sb.append(", groupNoticeData=");
        sb.append(this.groupNoticeData);
        sb.append(", noticeViewMaxWidth=");
        sb.append(this.noticeViewMaxWidth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C581260MkD getBelowInfo() {
        return this.belowInfo;
    }

    public final BaseContent getContent() {
        return this.content;
    }

    public final C581240MkB getGroupNoticeData() {
        return this.groupNoticeData;
    }

    public final C581130Mk0 getInfo() {
        return this.info;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final int getNoticeViewMaxWidth() {
        return this.noticeViewMaxWidth;
    }

    public final C581250MkC getSmartAssistantTipsData() {
        return this.smartAssistantTipsData;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public NoticeState() {
        this(null, false, null, null, null, null, null, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 255, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public NoticeState(C581130Mk0 c581130Mk0, boolean z, C581260MkD c581260MkD, Message message, BaseContent baseContent, C581250MkC c581250MkC, C581240MkB c581240MkB, int i) {
        this.info = c581130Mk0;
        this.isWallpaperSet = z;
        this.belowInfo = c581260MkD;
        this.msg = message;
        this.content = baseContent;
        this.smartAssistantTipsData = c581250MkC;
        this.groupNoticeData = c581240MkB;
        this.noticeViewMaxWidth = i;
    }
}
