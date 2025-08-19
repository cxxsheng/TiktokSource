package com.ss.android.ugc.aweme.services;

import X.C0RQT;
import X.C695330R9c;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativeRecordMusicServiceImpl implements C0RQT {
    public void handleChooseMusic(AVChooseMusicResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.C0RQT
    public long resolveMusicDuration(AVMusic music, String str) {
        Intrinsics.checkNotNullParameter(music, "music");
        return C695330R9c.LIZ(music, str);
    }

    public void onChooseMusicDone(boolean z, String str, AVMusic aVMusic, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.C0RQT
    public void preloadRecommendInfo(String str, String effectId, String resourceId, String str2, String contextInfo, Function1<? super MusicModel, Unit> onDownloadSuccess) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        RecommendMusicModule.LIZ.getClass();
        RecommendMusicModule.LIZJ(str, effectId, resourceId, str2, contextInfo, onDownloadSuccess);
    }

    @Override // X.C0RQT
    public void preloadRecommendWithSoftBind(String effectId, String resourceId, String str, String contextInfo, String musicId, Function1<? super MusicModel, Unit> onDownloadSuccess) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        RecommendMusicModule.LIZ.getClass();
        RecommendMusicModule.LIZLLL(effectId, resourceId, str, contextInfo, musicId, onDownloadSuccess);
    }
}
