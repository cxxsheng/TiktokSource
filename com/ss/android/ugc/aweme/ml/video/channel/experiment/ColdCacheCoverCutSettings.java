package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ml_channel_cache_cover_cut_when_change")
/* loaded from: classes42.dex */
public final class ColdCacheCoverCutSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(741));

    public static boolean LIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.source;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "client_cache") || !PageLayoutSetting.LIZIZ()) {
            return false;
        }
        Lazy lazy = CacheRepository.LIZ;
        CacheRepository.LIZ().getClass();
        if (BaseCacheRepository.LJ().getInt("last_layout_style", -1) == PageLayoutSetting.LIZLLL().LIZ()) {
            return false;
        }
        return true;
    }
}
