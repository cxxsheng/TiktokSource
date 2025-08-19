package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OneSeeReadStateState extends C05I4 {
    public final Function1<View, Unit> clickListener;
    public final Boolean isGroupChat;
    public final int readCount;
    public final boolean show;
    public final String textEnd;
    public final String textPre;

    public final OneSeeReadStateState copy(boolean z, String str, String str2, int i, Boolean bool, Function1<? super View, Unit> function1) {
        return new OneSeeReadStateState(z, str, str2, i, bool, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OneSeeReadStateState)) {
            return false;
        }
        OneSeeReadStateState oneSeeReadStateState = (OneSeeReadStateState) obj;
        return this.show == oneSeeReadStateState.show && Intrinsics.areEqual(this.textEnd, oneSeeReadStateState.textEnd) && Intrinsics.areEqual(this.textPre, oneSeeReadStateState.textPre) && this.readCount == oneSeeReadStateState.readCount && Intrinsics.areEqual(this.isGroupChat, oneSeeReadStateState.isGroupChat) && Intrinsics.areEqual(this.clickListener, oneSeeReadStateState.clickListener);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        String str = this.textEnd;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textPre;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.readCount) * 31;
        Boolean bool = this.isGroupChat;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Function1<View, Unit> function1 = this.clickListener;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneSeeReadStateState(show=");
        sb.append(this.show);
        sb.append(", textEnd=");
        sb.append(this.textEnd);
        sb.append(", textPre=");
        sb.append(this.textPre);
        sb.append(", readCount=");
        sb.append(this.readCount);
        sb.append(", isGroupChat=");
        sb.append(this.isGroupChat);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<View, Unit> getClickListener() {
        return this.clickListener;
    }

    public final int getReadCount() {
        return this.readCount;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getTextEnd() {
        return this.textEnd;
    }

    public final String getTextPre() {
        return this.textPre;
    }

    public final Boolean isGroupChat() {
        return this.isGroupChat;
    }

    public OneSeeReadStateState() {
        this(false, null, null, 0, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OneSeeReadStateState(boolean z, String str, String str2, int i, Boolean bool, Function1<? super View, Unit> function1) {
        this.show = z;
        this.textEnd = str;
        this.textPre = str2;
        this.readCount = i;
        this.isGroupChat = bool;
        this.clickListener = function1;
    }
}
