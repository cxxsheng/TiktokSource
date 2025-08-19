package com.ss.android.ugc.aweme.choosemusic.searchmusic.impl;

import X.C0ZGB;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMusicInfoEx extends C0ZGB {
    public final SearchMusic LIZ;
    public final LogPbBean LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    public final MusicModel LIZ() {
        return (MusicModel) this.LIZLLL.getValue();
    }

    public final boolean LIZIZ() {
        if (LIZ().getAwemeList() != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    public SearchMusicInfoEx(SearchMusic searchMusic, LogPbBean logPb, String logPbStr) {
        Intrinsics.checkNotNullParameter(searchMusic, "searchMusic");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(logPbStr, "logPbStr");
        this.LIZ = searchMusic;
        this.LIZIZ = logPb;
        this.LIZJ = logPbStr;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 137));
    }
}
