package com.ss.android.ugc.aweme.feed.adapter;

import X.C1653180t0r;
import X.C20279914Gs;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC8240033r;
import X.InterfaceC928600aAB;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.DefaultFeedConfigExtImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoViewHolderProducerParams implements InterfaceC8240033r {
    public final View LIZ;
    public final int LIZIZ;
    public final InterfaceC2238708j8<C21629419e5> LIZJ;
    public final InterfaceC1659530tB6 LIZLLL;
    public final Fragment LJ;
    public final View.OnTouchListener LJFF;
    public final BaseFeedPageParams LJI;
    public final InterfaceC928600aAB LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;
    public final C1653180t0r LJIIJJI;
    public FeedConfigExt LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public SimpleFeedRootModuleConfig LJIILLIIL;
    public MemoriesConfig LJIIZILJ;
    public boolean LJIJ;

    public VideoViewHolderProducerParams() {
        throw null;
    }

    public final void setSimpleConfig(SimpleFeedRootModuleConfig simpleFeedRootModuleConfig) {
        this.LJIILLIIL = simpleFeedRootModuleConfig;
    }

    public VideoViewHolderProducerParams(View view, int i, InterfaceC2238708j8 listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay, C20279914Gs feedAllScreenHelper, String eventType, long j) {
        C1653180t0r c1653180t0r = new C1653180t0r();
        DefaultFeedConfigExtImpl defaultFeedConfigExtImpl = new DefaultFeedConfigExtImpl();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        Intrinsics.checkNotNullParameter(feedAllScreenHelper, "feedAllScreenHelper");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = listener;
        this.LIZLLL = feedContext;
        this.LJ = fragment;
        this.LJFF = tapTouchListener;
        this.LJI = baseFeedPageParams;
        this.LJII = iHandlePlay;
        this.LJIIIIZZ = eventType;
        this.LJIIIZ = j;
        this.LJIIJ = null;
        this.LJIIJJI = c1653180t0r;
        this.LJIIL = defaultFeedConfigExtImpl;
        this.LJIILIIL = false;
        this.LJIILJJIL = false;
        this.LJIILL = false;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = false;
    }
}
