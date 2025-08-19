package com.bytedance.android.xr.fusion.net;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrGameCreateRequestData {
    public long game_id;
    public String game_name;

    public final long getGame_id() {
        return this.game_id;
    }

    public final String getGame_name() {
        return this.game_name;
    }

    public final void setGame_id(long j) {
        this.game_id = j;
    }

    public final void setGame_name(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.game_name = str;
    }

    public XrGameCreateRequestData(long j, String game_name) {
        Intrinsics.checkNotNullParameter(game_name, "game_name");
        this.game_id = j;
        this.game_name = game_name;
    }
}
