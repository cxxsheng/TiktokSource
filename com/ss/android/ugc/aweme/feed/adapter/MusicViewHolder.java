package com.ss.android.ugc.aweme.feed.adapter;

import X.InterfaceC1114450ezw;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class MusicViewHolder extends BaseFeedViewHolder implements InterfaceC1114450ezw {
    public final View h;
    public boolean i;
    public final Lazy j;

    public abstract void LJIIZILJ();

    public abstract void LJIJJLI();

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPanelHandlePageResume() {
        this.i = true;
        LJIILIIL();
    }

    public void onResume() {
        if (this.i) {
            LJIILIIL();
        }
    }

    public final void LJIILIIL() {
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = true;
        musicPlayerDelegateLJIILJJIL.LIZIZ(3);
        LJIJJLI();
    }

    public final MusicPlayerDelegate LJIILJJIL() {
        return (MusicPlayerDelegate) this.j.getValue();
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.zd1);
    }

    public void onPause() {
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = false;
        musicPlayerDelegateLJIILJJIL.LIZIZ(2);
        LJIIZILJ();
    }

    public void onViewHolderUnSelected() {
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = false;
        musicPlayerDelegateLJIILJJIL.LIZIZ(2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onDestroyView() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.getClass();
        if (EventBusWrapper.isRegistered(musicPlayerDelegateLJIILJJIL)) {
            EventBusWrapper.unregister(musicPlayerDelegateLJIILJJIL);
        }
        musicPlayerDelegateLJIILJJIL.LJ.clear();
    }

    public void unBind() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.getClass();
        if (EventBusWrapper.isRegistered(musicPlayerDelegateLJIILJJIL)) {
            EventBusWrapper.unregister(musicPlayerDelegateLJIILJJIL);
        }
        musicPlayerDelegateLJIILJJIL.LJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onHolderResume(int i) {
        if (this.i) {
            LJIILIIL();
        }
    }

    public void onViewHolderSelected(int i) {
        this.i = true;
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = true;
        musicPlayerDelegateLJIILJJIL.LIZIZ(1);
    }

    public MusicViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = view;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 360));
    }

    public void bind(Aweme aweme) {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        LJIILJJIL().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onHolderPause(int i) {
        if (i == 1 || i == 4 || i == 5) {
            this.i = false;
        }
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = false;
        musicPlayerDelegateLJIILJJIL.LIZIZ(2);
        LJIIZILJ();
    }
}
