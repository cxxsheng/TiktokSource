package com.ss.android.ugc.aweme.dsp.playerservice.datasource;

import X.C2189241AfP;
import X.C2194521Anv;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDLunaDataSource extends C2194521Anv {
    public final IPlayable LJJIFFI;

    public final IPlayable getLunaOriginData() {
        return this.LJJIFFI;
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final String getOriginMusicId() {
        return getId();
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final MusicPreviewInfoStruct getPreviewInfoStruct() {
        return this.LJJIFFI.getLunaPreviewInfoStruct();
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final String getSourceQueue() {
        return this.LJJIFFI.getSourceQueue();
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final boolean isInPlaylist() {
        return this.LJJIFFI.isInPlaylist();
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final Long getDspStatus() {
        return Long.valueOf(this.LJJIFFI.getStatus());
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public final void setInPlaylist(boolean z) {
        this.LJJIFFI.setInPlaylist(z);
    }

    @Override // X.C2194521Anv, X.C2194581Ao1
    public void setSourceQueue(String str) {
        this.LJJIFFI.setSourceQueue(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDLunaDataSource(C2189241AfP playlistType, long j, IPlayable lunaOriginData) {
        super(null, playlistType, j);
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        Intrinsics.checkNotNullParameter(lunaOriginData, "lunaOriginData");
        this.LJJIFFI = lunaOriginData;
    }
}
