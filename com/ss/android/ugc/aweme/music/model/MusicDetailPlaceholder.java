package com.ss.android.ugc.aweme.music.model;

import com.ss.android.ugc.aweme.musicdsp.MDPromotedMusicStruct;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;

/* loaded from: classes22.dex */
public final class MusicDetailPlaceholder implements IMusicDetail {
    public final Music music;
    public final UnifiedMusicGroupStruct unifiedMusicGroup;

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final ClipMaterialInfo LJJJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final MDPromotedMusicStruct LJJJJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final MusicChartRankInfo LJJJJJL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final UnifiedMusicGroupStruct LJJI() {
        return this.unifiedMusicGroup;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final Music getMusic() {
        return this.music;
    }

    public MusicDetailPlaceholder(Music music, UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
        this.music = music;
        this.unifiedMusicGroup = unifiedMusicGroupStruct;
    }
}
