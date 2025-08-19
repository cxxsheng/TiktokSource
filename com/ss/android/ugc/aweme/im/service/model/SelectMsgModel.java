package com.ss.android.ugc.aweme.im.service.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SelectMsgModel implements Serializable {
    public boolean enterSelectChatMsgActivity;
    public String selectMsgIds = "";
    public int selectMsgType;

    public static /* synthetic */ void getSelectMsgType$annotations() {
    }

    public final boolean getEnterSelectChatMsgActivity() {
        return this.enterSelectChatMsgActivity;
    }

    public final String getSelectMsgIds() {
        return this.selectMsgIds;
    }

    public final int getSelectMsgType() {
        return this.selectMsgType;
    }

    public final void setEnterSelectChatMsgActivity(boolean z) {
        this.enterSelectChatMsgActivity = z;
    }

    public final void setSelectMsgType(int i) {
        this.selectMsgType = i;
    }

    public final void setSelectMsgIds(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectMsgIds = str;
    }
}
