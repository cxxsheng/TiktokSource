package com.ss.android.ugc.aweme.minigame_api.merge.depend;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class MiniInviteSimpleUser {
    public Object extraObj;
    public Boolean isOnline;
    public MiniInvitePayload payload;
    public String uid = "";

    public final Object getExtraObj() {
        return this.extraObj;
    }

    public final MiniInvitePayload getPayload() {
        return this.payload;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Boolean isOnline() {
        return this.isOnline;
    }

    public final void setExtraObj(Object obj) {
        this.extraObj = obj;
    }

    public final void setOnline(Boolean bool) {
        this.isOnline = bool;
    }

    public final void setPayload(MiniInvitePayload miniInvitePayload) {
        this.payload = miniInvitePayload;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }
}
