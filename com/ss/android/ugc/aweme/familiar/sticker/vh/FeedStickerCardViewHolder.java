package com.ss.android.ugc.aweme.familiar.sticker.vh;

import X.C1340290ksC;
import X.C1676060tbl;
import X.C430001f5;
import X.InterfaceC1340260ks9;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676050tbk;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedStickerCardViewHolder extends MusicViewHolder {
    public final VideoViewHolderProducerParams k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public final C1676060tbl f9749m;
    public final View n;
    public boolean o;
    public int p;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 4008;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 23;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.l;
    }

    @Override // X.InterfaceC1114450ezw
    public final String getMusicURL() {
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        return RecommendFeedStickerCardManager.LJI;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.k.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        InterfaceC1676050tbk interfaceC1676050tbk;
        super.unBind();
        this.l = null;
        RecommendFeedStickerCardManager.LIZLLL = null;
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIIZILJ() {
        InterfaceC1676050tbk interfaceC1676050tbk;
        C1676060tbl c1676060tbl = this.f9749m;
        if (c1676060tbl.LIZIZ) {
            c1676060tbl.LIZIZ = false;
            c1676060tbl.LIZJ += System.currentTimeMillis() - c1676060tbl.LIZLLL;
        }
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIJJLI() {
        InterfaceC1676050tbk interfaceC1676050tbk;
        if (this.o) {
            this.o = false;
            LJIL(this.p);
            return;
        }
        C1676060tbl c1676060tbl = this.f9749m;
        if (!c1676060tbl.LIZIZ) {
            c1676060tbl.LIZIZ = true;
            c1676060tbl.LIZLLL = System.currentTimeMillis();
        }
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        InterfaceC1676050tbk interfaceC1676050tbk;
        super.onViewHolderUnSelected();
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk.LIZJ();
        }
        C1676060tbl c1676060tbl = this.f9749m;
        if (c1676060tbl.LIZIZ) {
            c1676060tbl.LIZIZ = false;
            long jCurrentTimeMillis = c1676060tbl.LIZJ + (System.currentTimeMillis() - c1676060tbl.LIZLLL);
            c1676060tbl.LIZJ = jCurrentTimeMillis;
            if (!c1676060tbl.LIZ) {
                c1676060tbl.LIZ = true;
                if (jCurrentTimeMillis < 2000) {
                    C1340290ksC.LIZ(true);
                } else {
                    C1340290ksC.LIZ(false);
                }
            }
        }
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        RecommendFeedStickerCardManager.LIZIZ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStickerCardViewHolder(VideoViewHolderProducerParams params) {
        super(params.LIZ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = params;
        this.f9749m = new C1676060tbl();
        this.n = params.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.k.LIZLLL;
        if (interfaceC1659530tB6 instanceof BaseListFragmentPanel) {
            Intrinsics.checkNotNull(interfaceC1659530tB6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel");
            if (!((BaseListFragmentPanel) interfaceC1659530tB6).isPageResumed()) {
                this.o = true;
                this.p = i;
            } else {
                LJIL(i);
            }
        }
    }

    public final void LJIL(int i) {
        InterfaceC1676050tbk interfaceC1676050tbk;
        super.onViewHolderSelected(i);
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk.LIZIZ();
        }
        if (!RecommendFeedStickerCardManager.LJIIJ) {
            RecommendFeedStickerCardManager.LJIIJ = true;
            C430001f5.LIZ().storeLong("display_time", System.currentTimeMillis());
            C1340290ksC.LIZIZ(false, false, 3);
        }
        C1676060tbl c1676060tbl = this.f9749m;
        if (!c1676060tbl.LIZIZ) {
            c1676060tbl.LIZIZ = true;
            c1676060tbl.LIZJ = 0L;
            c1676060tbl.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        InterfaceC1676050tbk interfaceC1676050tbk;
        InterfaceC1676050tbk interfaceC1676050tbk2;
        super.bind(aweme);
        this.l = aweme;
        KeyEvent.Callback callback = this.n;
        if ((callback instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk2 = (InterfaceC1676050tbk) callback) != null) {
            interfaceC1676050tbk2.getUniqueKey();
        }
        KeyEvent.Callback callback2 = this.n;
        if ((callback2 instanceof InterfaceC1676050tbk) && (interfaceC1676050tbk = (InterfaceC1676050tbk) callback2) != null) {
            interfaceC1676050tbk.LJ(this.k);
        }
        RecommendFeedStickerCardManager.LIZLLL = new InterfaceC1340260ks9() { // from class: X.0tbj
            @Override // X.InterfaceC1340260ks9
            public final void LIZ() {
                String aid;
                IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.k.LIZLLL.feedDataContext();
                Aweme aweme2 = this.LIZ.l;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
            }
        };
    }
}
