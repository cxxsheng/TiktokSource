package com.ss.android.ugc.aweme.feed.plato.core;

import X.C0O4J;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import X.InterfaceC320060CZt;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.components.FeedState;

/* loaded from: classes49.dex */
public interface IFeedComponent extends IFeedLifeComponent, InterfaceC2238708j8<C21629419e5>, InterfaceC320060CZt, C0O4J<FeedState> {
    void Hq(IFeedViewHolder iFeedViewHolder, int i);

    void VL();

    @UnStickyLifecycle
    boolean WI(MotionEvent motionEvent, MotionEvent motionEvent2);

    @UnStickyLifecycle
    void YE();

    void ce(IFeedViewHolder iFeedViewHolder);

    @UnStickyLifecycle
    boolean checkCanPlay(Aweme aweme, int i);

    @UnStickyLifecycle
    void handleSingleClick();

    boolean handleVideoEvent(C21629419e5 c21629419e5);

    @UnStickyLifecycle
    boolean ignorePageSelectedForPlayer();

    /* synthetic */ void onInternalEvent(Object obj);

    @UnStickyLifecycle
    boolean qJ(Aweme aweme);

    @UnStickyLifecycle
    boolean rq(Aweme aweme);
}
