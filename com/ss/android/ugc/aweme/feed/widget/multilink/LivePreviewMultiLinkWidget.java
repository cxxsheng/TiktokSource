package com.ss.android.ugc.aweme.feed.widget.multilink;

import X.C0Q80;
import X.C0Q92;
import X.C0ZO6;
import X.C0ZOG;
import X.C0ZOJ;
import X.C0ZOL;
import X.C0ZT0;
import X.C0ZT1;
import X.C0ZVG;
import X.C0ZVI;
import X.C0ZVJ;
import X.C0ZVK;
import X.C1936407bT;
import X.C21234017wV;
import X.C668110Q2k;
import X.C670050Q9w;
import X.C904340ZSz;
import X.C909150Zeo;
import X.InterfaceC1162204Zt;
import X.InterfaceC15814060z;
import X.InterfaceC1616790s4A;
import X.InterfaceC311710C3q;
import X.InterfaceC669510Q7u;
import X.InterfaceC669630Q8g;
import X.InterfaceC904320ZSx;
import X.InterfaceC904330ZSy;
import X.InterfaceC909040Zed;
import X.InterfaceC909170Zeq;
import X.InterfaceC925580a5J;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class LivePreviewMultiLinkWidget extends VHWidget implements InterfaceC909040Zed, C0Q80, C0Q92, InterfaceC904330ZSy {
    public C0ZT0 A;
    public C0ZVK o;
    public C0ZVG p;
    public LivePreviewMultiLinkLoader q;
    public InterfaceC904320ZSx r;
    public InterfaceC311710C3q s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f10194t;
    public boolean u;
    public boolean v;
    public Room x;
    public long z;
    public final CompositeDisposable w = new CompositeDisposable();
    public String y = "";
    public final C0ZOL B = new OnWRDSDataUpdateListener() { // from class: X.0ZOL
        public OnRoomDataSyncListener a;

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final OnRoomDataSyncListener getDataSyncListener() {
            return this.a;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
            this.a = onRoomDataSyncListener;
        }

        @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
        public final void LIZLLL(Object obj, String syncKey) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            Intrinsics.checkNotNullParameter(syncKey, "syncKey");
            LivePreviewMultiLinkWidget livePreviewMultiLinkWidget = this.b;
            int iHashCode = livePreviewMultiLinkWidget.hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWRDSDataUpdate, syncKey: ");
            sb.append(syncKey);
            livePreviewMultiLinkWidget.a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), false);
            InterfaceC904320ZSx interfaceC904320ZSx = this.b.r;
            if (interfaceC904320ZSx != null && (interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s) != null) {
                interfaceC669510Q7u.LJLIIL(obj, syncKey);
            }
        }
    };
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(423));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(424));
    public final C0ZOJ E = new C0ZOG() { // from class: X.0ZOJ
        /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
        @Override // X.C0ZOG
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onSei(java.lang.String r7) {
            /*
                r6 = this;
                com.bytedance.android.livesdkapi.service.IMiddlewareLiveService r1 = com.bytedance.android.livesdkapi.TTLiveServiceMiddleware.getLiveService()
                r5 = 0
                java.lang.String r3 = ""
                if (r1 == 0) goto L3b
                if (r7 != 0) goto L39
                r0 = r3
            Lc:
                com.bytedance.android.livesdkapi.model.ParseSeiData r0 = r1.parseSeiDataBySei(r0)
            L10:
                com.bytedance.android.livesdkapi.service.IMiddlewareLiveService r4 = com.bytedance.android.livesdkapi.TTLiveServiceMiddleware.getLiveService()
                r2 = 0
                if (r4 == 0) goto L25
                if (r0 == 0) goto L36
                int r1 = r0.LIZ
                int r0 = r0.getSeiUiLayout()
            L1f:
                boolean r0 = r4.isSupportedCommonInteractFeedView(r1, r0)
                if (r0 != 0) goto L3d
            L25:
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r0 = r6.LIZ
                kotlin.Lazy r0 = r0.D
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L3d
                return
            L36:
                r1 = 0
                r0 = 0
                goto L1f
            L39:
                r0 = r7
                goto Lc
            L3b:
                r0 = r5
                goto L10
            L3d:
                if (r7 == 0) goto L4a
                java.lang.String r1 = "app_data"
                r0 = 2
                boolean r1 = kotlin.text.StringsKt.contains$default(r7, r1, r2, r0, r5)
                r0 = 1
                if (r1 != r0) goto L4a
                r2 = 1
            L4a:
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r0 = r6.LIZ
                kotlin.Lazy r0 = r0.D
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L7d
                if (r2 == 0) goto L63
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r1 = r6.LIZ
                if (r7 != 0) goto Lb0
                r0 = r3
            L61:
                r1.y = r0
            L63:
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r0 = r6.LIZ
                X.0ZSx r1 = r0.r
                if (r1 == 0) goto L71
                if (r7 != 0) goto Lae
                r0 = r3
            L6c:
                com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget r1 = (com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget) r1
                r1.LJIIZILJ(r0)
            L71:
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r0 = r6.LIZ
                com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader r0 = r0.q
                if (r0 == 0) goto L7d
                if (r7 == 0) goto L7a
                r3 = r7
            L7a:
                r0.LIZJ(r3)
            L7d:
                com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE
                r0.getClass()
                boolean r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.LIZ(r7, r2)
                if (r0 == 0) goto Lad
                java.lang.Class<com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService> r0 = com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService.class
                com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService r3 = (com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService) r3
                if (r3 == 0) goto Lad
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget r1 = r6.LIZ
                X.0ZVG r0 = r1.p
                if (r0 == 0) goto Lad
                com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager r2 = r0.r
                if (r2 == 0) goto Lad
                com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget$requestPlayerRelayout$1 r0 = new com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget$requestPlayerRelayout$1
                r0.<init>()
                com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r1 = r3.getLivePlayerLayoutContext(r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                java.lang.String r0 = "preview sei"
                r2.onLayout(r7, r1, r0)
            Lad:
                return
            Lae:
                r0 = r7
                goto L6c
            Lb0:
                r0 = r7
                goto L61
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0ZOJ.onSei(java.lang.String):void");
        }
    };
    public final C909150Zeo F = new C909150Zeo(this);

    @Override // X.C0Q80
    public final String getEnterMethod() {
        return "live_cell";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0Q80
    public final String Kc() {
        return this.y;
    }

    @Override // X.C0Q80
    public final MessageHub getMessageHub() {
        return this.F;
    }

    @Override // X.C0Q80
    public final InterfaceC311710C3q z5() {
        return this.s;
    }

    @Override // X.InterfaceC909040Zed
    public final InterfaceC904320ZSx z6() {
        return this.r;
    }

    @Override // X.C0Q80
    public final int LJJLIIIJLJLI() {
        return S6();
    }

    @Override // X.C0Q80
    public final FrameLayout getContainerView() {
        FrameLayout frameLayout = this.f10194t;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }

    @Override // X.C0Q80
    public final Context getContext() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return context;
    }

    @Override // X.C0Q80
    public final String getEnterFromMerge() {
        return Eh().j;
    }

    @Override // X.C0Q80
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        C0ZVG c0zvg = this.p;
        if (c0zvg != null) {
            return c0zvg.f;
        }
        return null;
    }

    @Override // X.InterfaceC904330ZSy
    public final IKtvComponentFeedView W() {
        InterfaceC311710C3q interfaceC311710C3q = this.s;
        if (interfaceC311710C3q != null) {
            return ((C670050Q9w) interfaceC311710C3q).LIZ;
        }
        return null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ei() {
        super.ei();
        C0ZT0 c0zt0 = this.A;
        if (c0zt0 != null) {
            c0zt0.LIZ();
        }
    }

    @Override // X.C0Q80
    public final int getDesiredTopSpaceHeight() {
        Lazy lazy = ServiceCache.LIZ;
        return ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).getDesiredTopSpaceHeight();
    }

    @Override // X.C0Q80
    public final ILivePlayerClient getLivePlayerClient() {
        C0ZVG c0zvg = this.p;
        if (c0zvg != null) {
            return c0zvg.c;
        }
        return null;
    }

    @Override // X.C0Q80
    public final LivePlayerView getLivePlayerView() {
        C0ZVG c0zvg = this.p;
        if (c0zvg != null) {
            return c0zvg.b;
        }
        return null;
    }

    @Override // X.C0Q80
    public final IRoom getRoom() {
        Room room = this.x;
        if (room == null) {
            return new Room();
        }
        return room;
    }

    @Override // X.C0Q80
    public final void z8() {
        InterfaceC311710C3q interfaceC311710C3q = this.s;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LIZLLL();
        }
    }

    @Override // X.C0Q80
    public final boolean X8() {
        return Eh().ql1().getValue().booleanValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call onViewHolderSelect", false);
        this.u = true;
        super.gi();
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call onViewHolderUnSelect", false);
        this.u = false;
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJI();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call unLoad", true);
        C0ZVK c0zvk = this.o;
        if (c0zvk != null) {
            c0zvk.c = null;
        }
        this.A = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e A[RETURN] */
    @Override // X.C0Q80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int S6() {
        /*
            r3 = this;
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r3.Eh()
            java.lang.String r2 = r0.j
            int r0 = r2.hashCode()
            r1 = 2
            switch(r0) {
                case -1842036323: goto L26;
                case -1825587757: goto L23;
                case -1271119582: goto L19;
                case 1691937916: goto Lf;
                default: goto Le;
            }
        Le:
            return r1
        Lf:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r1 = 4
            return r1
        L19:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Le
            r1 = 3
            return r1
        L23:
            java.lang.String r0 = "homepage_xlive"
            goto L28
        L26:
            java.lang.String r0 = "homepage_fresh"
        L28:
            r2.equals(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.multilink.LivePreviewMultiLinkWidget.S6():int");
    }

    @Override // X.InterfaceC909040Zed
    public final void O3() {
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unloadMultiLinkCommonWidget, multiLinkCommonWidget = ");
        sb.append(this.r);
        a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJI();
        }
        this.r = null;
        C0ZVK c0zvk = this.o;
        if (c0zvk != null) {
            c0zvk.b = null;
        }
        InterfaceC311710C3q interfaceC311710C3q = this.s;
        if (interfaceC311710C3q != null && ((C670050Q9w) interfaceC311710C3q).LIZ != null) {
            FrameLayout frameLayout = this.f10194t;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            InterfaceC311710C3q interfaceC311710C3q2 = this.s;
            if (interfaceC311710C3q2 != null) {
                ((C670050Q9w) interfaceC311710C3q2).LIZLLL();
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        FrameLayout frameLayout;
        super.Wh();
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onLoad, containerView=");
        sb.append(this.containerView);
        sb.append(", previewPlayerSeiUpdateOpt=");
        sb.append(((Boolean) this.C.getValue()).booleanValue());
        a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), true);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            if (viewGroup instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewGroup;
            } else {
                frameLayout = null;
            }
            this.f10194t = frameLayout;
        }
        C0ZVK c0zvk = (C0ZVK) Nh(C0ZVK.class);
        this.o = c0zvk;
        if (c0zvk != null) {
            c0zvk.c = this;
        }
        this.A = new C0ZT0();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C0ZVG c0zvg;
        ILivePlayerLayoutManager iLivePlayerLayoutManager;
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call unBind", true);
        this.w.clear();
        LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = this.q;
        if (livePreviewMultiLinkLoader != null) {
            InterfaceC15814060z interfaceC15814060z = livePreviewMultiLinkLoader.LJIJ;
            if (interfaceC15814060z != null) {
                C0Q80 c0q80 = livePreviewMultiLinkLoader.LIZIZ;
                int iHashCode = livePreviewMultiLinkLoader.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unbindBackupSeiGuestManager: roomId = ");
                sb.append(livePreviewMultiLinkLoader.LIZIZ.getRoom().getRoomId());
                c0q80.a8(iHashCode, "LivePreviewMultiLinkLoader", StringBuilderCache.release(sb), true);
                interfaceC15814060z.detach();
            }
            livePreviewMultiLinkLoader.LJIIJ.clear();
        }
        O3();
        InterfaceC311710C3q interfaceC311710C3q = this.s;
        if (interfaceC311710C3q != null) {
            C670050Q9w c670050Q9w = (C670050Q9w) interfaceC311710C3q;
            IKtvComponentFeedView iKtvComponentFeedView = c670050Q9w.LIZ;
            if (iKtvComponentFeedView != null) {
                iKtvComponentFeedView.reset();
            }
            c670050Q9w.LIZ = null;
            c670050Q9w.LIZIZ = false;
            c670050Q9w.LIZJ = false;
        }
        this.F.removeWRDSListener(PreviewSyncDataType.KTV_DRESS_SYNC_DATA, this.B);
        this.F.removeWRDSListener(PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, this.B);
        C0ZVG c0zvg2 = this.p;
        if (c0zvg2 != null) {
            c0zvg2.o = null;
        }
        if (C668110Q2k.LIZ.getValue().booleanValue() && (c0zvg = this.p) != null && (iLivePlayerLayoutManager = c0zvg.r) != null) {
            iLivePlayerLayoutManager.reset();
        }
        this.p = null;
        this.q = null;
        this.x = null;
    }

    @Override // X.InterfaceC909040Zed
    public final void u4() {
        FrameLayout frameLayout;
        InterfaceC904320ZSx livePreviewMultiLinkCommonWidget;
        InterfaceC904320ZSx interfaceC904320ZSx;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call loadMultiLinkCommonWidget, multiLinkCommonWidget = ");
        sb.append(this.r);
        sb.append(", multiLinkContainer=");
        sb.append(this.f10194t);
        sb.append(", LiveService=");
        sb.append(TTLiveServiceMiddleware.getLiveService());
        a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), true);
        if (this.r == null && (frameLayout = this.f10194t) != null) {
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            InterfaceC909170Zeq interfaceC909170Zeq = null;
            if (liveService != null) {
                livePreviewMultiLinkCommonWidget = liveService.getLivePreviewMultiLinkCommonWidget();
            } else {
                livePreviewMultiLinkCommonWidget = null;
            }
            this.r = livePreviewMultiLinkCommonWidget;
            if (livePreviewMultiLinkCommonWidget != null) {
                ((LivePreviewMultiLinkCommonWidget) livePreviewMultiLinkCommonWidget).LJIILJJIL(this, this, this.v, this.z);
            }
            InterfaceC311710C3q interfaceC311710C3q = this.s;
            if (interfaceC311710C3q != null) {
                ((C670050Q9w) interfaceC311710C3q).LJFF = this.r;
            }
            if (this.u && (interfaceC904320ZSx = this.r) != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
            }
            frameLayout.setVisibility(0);
            InterfaceC904320ZSx interfaceC904320ZSx2 = this.r;
            if (interfaceC904320ZSx2 instanceof InterfaceC909170Zeq) {
                interfaceC909170Zeq = (InterfaceC909170Zeq) interfaceC904320ZSx2;
            }
            C0ZVK c0zvk = this.o;
            if (c0zvk != null) {
                c0zvk.b = interfaceC909170Zeq;
            }
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void K(String str) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (str != null && (interfaceC311710C3q = this.s) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJI(str);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (videoStateSeiData != null && (interfaceC311710C3q = this.s) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF(videoStateSeiData);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void c5(ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        InterfaceC311710C3q interfaceC311710C3q = this.s;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJII(parseSeiData);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        InterfaceC669510Q7u interfaceC669510Q7u;
        super.Th(i);
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null && (interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s) != null) {
            interfaceC669510Q7u.LJIIIZ();
        }
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call onHolderPauseP", false);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        InterfaceC669510Q7u interfaceC669510Q7u;
        super.Vh(i);
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null && (interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s) != null) {
            interfaceC669510Q7u.LJIJI();
        }
        a8(hashCode(), "LivePreviewMultiLinkWidget", "call onHolderResumeP", false);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Long lValueOf;
        Map<String, Long> map;
        LinkerDetail linkerDetail;
        C0ZT0 c0zt0;
        C0ZT1 c0zt1;
        C0ZT1 c0zt12;
        InterfaceC311710C3q interfaceC311710C3q;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        Room room2;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onBind with room_id = ");
        InterfaceC311710C3q ktvComponentFeedViewManage = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("，linkMap = ");
        if (room != null) {
            map = room.linkMap;
        } else {
            map = null;
        }
        sb.append(map);
        sb.append(", linkerDetail = ");
        if (room != null) {
            linkerDetail = room.linkerDetail;
        } else {
            linkerDetail = null;
        }
        sb.append(linkerDetail);
        a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), true);
        this.z = System.currentTimeMillis();
        if (room != null && room.subMicRoom != null) {
            if (room != null) {
                room2 = room.subMicRoom;
            } else {
                room2 = null;
            }
            this.x = room2;
        } else {
            this.x = room;
        }
        Disposable disposableSubscribe3 = Eh().nl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 556), 211));
        if (disposableSubscribe3 != null) {
            this.w.add(disposableSubscribe3);
        }
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        this.p = c0zvg;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 557), 211), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 558), 211))) != null) {
            this.w.add(disposableSubscribe2);
        }
        if (((Boolean) this.C.getValue()).booleanValue()) {
            int iHashCode2 = hashCode();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call onLoad, set seiUpdateListener=");
            sb2.append(this.E);
            a8(iHashCode2, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb2), true);
            C0ZVG c0zvg2 = this.p;
            if (c0zvg2 != null) {
                c0zvg2.o = this.E;
            }
        }
        LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = new LivePreviewMultiLinkLoader(this, this);
        this.q = livePreviewMultiLinkLoader;
        Room room3 = this.x;
        if (room3 != null) {
            livePreviewMultiLinkLoader.LIZ(room3, Eh().ql1().getValue().booleanValue());
        }
        C0ZVK c0zvk = this.o;
        if (c0zvk != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c0zvk.d.LIZ(c0zvk, C0ZVK.e[0])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 559), 211))) != null) {
            this.w.add(disposableSubscribe);
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null) {
            ktvComponentFeedViewManage = liveService.getKtvComponentFeedViewManage();
        }
        this.s = ktvComponentFeedViewManage;
        if (ktvComponentFeedViewManage != null) {
            InterfaceC904320ZSx interfaceC904320ZSx = this.r;
            C670050Q9w c670050Q9w = (C670050Q9w) ktvComponentFeedViewManage;
            c670050Q9w.LJ = this;
            c670050Q9w.LJFF = interfaceC904320ZSx;
        }
        Room room4 = this.x;
        if (room4 != null && (interfaceC311710C3q = this.s) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJ(room4);
        }
        MessageHub.DefaultImpls.addWRDSListener$default(this.F, PreviewSyncDataType.KTV_DRESS_SYNC_DATA, this.B, false, 4, null);
        MessageHub.DefaultImpls.addWRDSListener$default(this.F, PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, this.B, false, 4, null);
        C0ZT0 c0zt02 = this.A;
        if (c0zt02 != null && (c0zt12 = c0zt02.LIZ) != null) {
            C1936407bT<VHPreviewContext> key = C0ZVJ.LIZ;
            VHPreviewContext value = Eh();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            c0zt12.LIZ.put(key, value);
        }
        C0ZVG c0zvg3 = this.p;
        if (c0zvg3 != null && (c0zt0 = this.A) != null && (c0zt1 = c0zt0.LIZ) != null) {
            C1936407bT<C0ZVG> key2 = C0ZVI.LIZ;
            Intrinsics.checkNotNullParameter(key2, "key");
            c0zt1.LIZ.put(key2, c0zvg3);
        }
        C0ZT0 c0zt03 = this.A;
        if (c0zt03 != null) {
            C21234017wV.LIZ(c0zt03.LIZIZ);
            C904340ZSz.LIZ = c0zt03.LIZIZ;
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void ba(int i, int i2, ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateUILayout, targetUILayout = ");
        sb.append(i);
        sb.append(", fromUILayout = ");
        sb.append(i2);
        sb.append(", parseSeiData = ");
        sb.append(parseSeiData);
        a8(iHashCode, "LivePreviewMultiLinkWidget", StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.r;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJIFFI(i, i2, parseSeiData);
        }
    }

    @Override // X.C0Q80
    public final void a8(int i, String subTag, String content, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        Long lValueOf = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomId=");
            Room room = this.x;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            sb.append(lValueOf);
            sb.append(", ");
            sb.append(subTag);
            sb.append('#');
            sb.append(i);
            sb.append(", ");
            sb.append(content);
            ALogger.e("LPFMultiLink", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("roomId=");
        Room room2 = this.x;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        sb2.append(lValueOf);
        sb2.append(", ");
        sb2.append(subTag);
        sb2.append('#');
        sb2.append(i);
        sb2.append(", ");
        sb2.append(content);
        ALogger.i("LPFMultiLink", StringBuilderCache.release(sb2));
    }
}
