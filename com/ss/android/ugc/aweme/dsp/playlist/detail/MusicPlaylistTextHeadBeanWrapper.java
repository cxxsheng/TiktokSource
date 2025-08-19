package com.ss.android.ugc.aweme.dsp.playlist.detail;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistTextHeadBeanWrapper extends MusicPlaylistWrapper {
    public String itemId;
    public String playlistId;

    public final String getItemId() {
        return this.itemId;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public MusicPlaylistTextHeadBeanWrapper() {
        setItemType(MusicPlaylistDetailItemType.ITEM_TEXT_HEAD);
        this.itemId = "";
        this.playlistId = "";
    }

    public final void setItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemId = str;
    }

    public final void setPlaylistId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playlistId = str;
    }
}
