package com.ss.android.ugc.aweme.search.video;

import X.InterfaceC904320ZSx;
import X.InterfaceC906620Zaj;
import X.InterfaceC909240Zex;
import android.widget.FrameLayout;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class SearchFeedViewManager implements InterfaceC906620Zaj {
    public final FrameLayout LIZ;
    public final FrameLayout LIZIZ;
    public final FrameLayout LIZJ;
    public InterfaceC909240Zex LIZLLL;
    public IPaidLivePresenter LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final InteractFeedViewManager LIZIZ() {
        return (InteractFeedViewManager) this.LJI.getValue();
    }

    @Override // X.InterfaceC906620Zaj
    public final void onSei(String seiStr) {
        Intrinsics.checkNotNullParameter(seiStr, "seiStr");
        LIZIZ().parseSeiData(seiStr);
        SearchLivePreviewMultiLinkWidget searchLivePreviewMultiLinkWidget = (SearchLivePreviewMultiLinkWidget) this.LJII.getValue();
        searchLivePreviewMultiLinkWidget.getClass();
        if (searchLivePreviewMultiLinkWidget.LIZ()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) seiStr, (CharSequence) "app_data", false, 2, (Object) null)) {
                searchLivePreviewMultiLinkWidget.f12149m = seiStr;
            }
            InterfaceC904320ZSx interfaceC904320ZSx = searchLivePreviewMultiLinkWidget.e;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIIZILJ(seiStr);
            }
            LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = searchLivePreviewMultiLinkWidget.c;
            if (livePreviewMultiLinkLoader != null) {
                livePreviewMultiLinkLoader.LIZJ(seiStr);
            }
        }
    }

    public final void LIZJ(SearchLiveCore searchLiveCore) {
        LIZIZ().LJJIFFI(searchLiveCore);
        SearchLivePreviewMultiLinkWidget searchLivePreviewMultiLinkWidget = (SearchLivePreviewMultiLinkWidget) this.LJII.getValue();
        if (searchLivePreviewMultiLinkWidget.LIZ()) {
            String str = searchLivePreviewMultiLinkWidget.b;
            int iHashCode = searchLivePreviewMultiLinkWidget.hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call updateMsgHub: ");
            sb.append(searchLiveCore);
            searchLivePreviewMultiLinkWidget.a8(iHashCode, str, StringBuilderCache.release(sb), false);
            searchLivePreviewMultiLinkWidget.h = searchLiveCore;
            if (searchLiveCore != null) {
                MessageHub.DefaultImpls.addWRDSListener$default(searchLiveCore, PreviewSyncDataType.KTV_DRESS_SYNC_DATA, searchLivePreviewMultiLinkWidget.o, false, 4, null);
            }
            MessageHub messageHub = searchLivePreviewMultiLinkWidget.h;
            if (messageHub != null) {
                MessageHub.DefaultImpls.addWRDSListener$default(messageHub, PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, searchLivePreviewMultiLinkWidget.o, false, 4, null);
            }
        }
    }

    @Override // X.InterfaceC906620Zaj
    public final void LIZ(long j, boolean z) {
        if (z) {
            LIZIZ().LJIJJ(j);
        }
    }

    public SearchFeedViewManager(FrameLayout container, FrameLayout multiLinkContainer, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(multiLinkContainer, "multiLinkContainer");
        this.LIZ = container;
        this.LIZIZ = multiLinkContainer;
        this.LIZJ = frameLayout;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 771));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 772));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(396));
    }
}
