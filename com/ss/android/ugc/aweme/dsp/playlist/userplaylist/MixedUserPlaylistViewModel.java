package com.ss.android.ugc.aweme.dsp.playlist.userplaylist;

import X.C19883912kE;
import X.C2189431Afi;
import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCursor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MixedUserPlaylistViewModel extends BaseUserPlaylistViewModel {
    @Override // com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel
    public final void cl1(String str, int i, MusicMixedCursor mixedCursor) {
        Intrinsics.checkNotNullParameter(mixedCursor, "mixedCursor");
        Disposable disposableSubscribe = C19883912kE.LIZ.getMixedSongList(str, i, Long.valueOf(mixedCursor.getCreatedCursor()), i, Long.valueOf(mixedCursor.getCollectedCursor()), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 355), 58), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 356), 58));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }
}
