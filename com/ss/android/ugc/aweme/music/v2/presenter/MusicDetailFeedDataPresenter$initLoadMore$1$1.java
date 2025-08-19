package com.ss.android.ugc.aweme.music.v2.presenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class MusicDetailFeedDataPresenter$initLoadMore$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MusicDetailFeedDataPresenter$initLoadMore$1$1(Object obj) {
        super(0, obj, MusicDetailFeedDataPresenter.class, "onMusicCardRequestError", "onMusicCardRequestError()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MusicDetailFeedDataPresenter musicDetailFeedDataPresenter = (MusicDetailFeedDataPresenter) this.receiver;
        if (musicDetailFeedDataPresenter.LIZLLL.isEmpty()) {
            musicDetailFeedDataPresenter.LIZJ().Zk1(false);
        } else {
            musicDetailFeedDataPresenter.LIZJ().Zk1(true);
        }
    }
}
