package com.ss.android.ugc.aweme.feed.widget;

import X.C0ZOC;
import X.C0ZOG;
import X.C0ZOH;
import X.C0ZP4;
import X.C0ZVG;
import X.C0ZVH;
import X.C1257150ii6;
import X.C183O;
import X.C1EWD;
import X.C1HOT;
import X.C903220ZOr;
import X.C903270ZOw;
import X.C903530ZPw;
import X.C904250ZSq;
import X.C904260ZSr;
import X.C904290ZSu;
import X.C904300ZSv;
import X.C908000Zcx;
import X.C909160Zep;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.live.platformplayer.layout.ExtraLayoutData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.FeedCouplePkEndEvent;
import com.ss.android.ugc.aweme.feed.model.FeedPkShowTeamTaskEvent;
import com.ss.android.ugc.aweme.feed.model.FeedPkTeamTaskReadyEvent;
import com.ss.android.ugc.aweme.feed.widget.LiveRevenueWidget;
import com.ss.android.ugc.aweme.live.FeedViewRevOptHandler;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveRevenueWidget extends VHWidget {
    public final C909160Zep A;
    public final C904250ZSq B;
    public FrameLayout C;
    public FrameLayout D;
    public ILivePreviewKtvComponentWidget E;
    public C0ZOC F;
    public ViewGroup G;
    public View H;
    public final C908000Zcx I;

    /* renamed from: J, reason: collision with root package name */
    public final C904300ZSv f10167J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public long f10168O;
    public C904260ZSr P;
    public Room o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final C0ZOH s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10169t;
    public boolean u;
    public int v;
    public C0ZVG w;
    public C0ZVH x;
    public C904290ZSu y;
    public InteractFeedViewManager z;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveRevenueWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        this.f10168O = System.currentTimeMillis();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ei() {
        super.ei();
        this.K = false;
        this.L = 0;
        this.M = false;
        this.N = 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int Jh() {
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService == null) {
            return 0;
        }
        return liveService.getLiveViewKtvRoomFeedResId(false);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIILL();
        }
        InteractFeedViewManager interactFeedViewManager2 = this.z;
        if (interactFeedViewManager2 != null) {
            interactFeedViewManager2.LJIIZILJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIILJJIL(System.currentTimeMillis() - Eh().T);
        }
        InteractFeedViewManager interactFeedViewManager2 = this.z;
        if (interactFeedViewManager2 != null) {
            interactFeedViewManager2.LJIJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            Disposable disposable = interactFeedViewManager.f11005J;
            if (disposable != null) {
                disposable.dispose();
            }
            IInteractFeedView iInteractFeedView = interactFeedViewManager.y;
            if (iInteractFeedView != null) {
                iInteractFeedView.reset();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ZOH] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0ZSq] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ZSv] */
    public LiveRevenueWidget() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(124));
        this.p = lazy;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(852));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(853));
        this.s = new C0ZOG() { // from class: X.0ZOH
            @Override // X.C0ZOG
            public final void onSei(String str) {
                ParseSeiData seiDataBySei;
                int i;
                String str2;
                ILiveService liveService;
                ILiveService liveService2;
                ILiveService liveService3 = TTLiveService.getLiveService();
                int seiUiLayout = 0;
                if (liveService3 != null && liveService3.shouldUseNewLivePlayerLayout() && (liveService = TTLiveService.getLiveService()) != null && liveService.isLayoutSei(str) && (liveService2 = TTLiveService.getLiveService()) != null) {
                    this.LIZ.ui(liveService2, str);
                }
                ILiveService liveService4 = TTLiveService.getLiveService();
                if (liveService4 != null) {
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    seiDataBySei = liveService4.parseSeiDataBySei(str2);
                } else {
                    seiDataBySei = null;
                }
                ILiveService liveService5 = TTLiveService.getLiveService();
                if (liveService5 != null) {
                    if (seiDataBySei != null) {
                        i = seiDataBySei.LIZ;
                        seiUiLayout = seiDataBySei.getSeiUiLayout();
                    } else {
                        i = 0;
                    }
                    if (liveService5.isSupportedCommonInteractFeedView(i, seiUiLayout) && ((Boolean) this.LIZ.r.getValue()).booleanValue()) {
                        return;
                    }
                }
                InteractFeedViewManager interactFeedViewManager = this.LIZ.z;
                if (interactFeedViewManager != null) {
                    if (str == null) {
                        str = "";
                    }
                    interactFeedViewManager.parseSeiData(str);
                }
            }
        };
        this.f10169t = true;
        this.v = -1;
        C909160Zep c909160Zep = new C909160Zep(this);
        this.A = c909160Zep;
        this.B = new InteractFeedActionCaller() { // from class: X.0ZSq
            @Override // com.bytedance.android.livesdkapi.service.InteractFeedActionCaller
            public final void LIZ() {
                Room room = this.LIZ.o;
                if (room != null) {
                    EventBusWrapper.post(new FeedCouplePkEndEvent(Long.valueOf(room.getRoomId())));
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.InteractFeedActionCaller
            public final void onPkToNormal() {
                LiveRevenueWidget liveRevenueWidget = this.LIZ;
                if (liveRevenueWidget.d != null) {
                    liveRevenueWidget.Eh().il1().LIZ(Unit.INSTANCE);
                }
            }
        };
        this.I = new C908000Zcx(c909160Zep);
        this.f10167J = new OnWRDSDataUpdateListener() { // from class: X.0ZSv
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
                RoomLinkMicSyncData roomLinkMicSyncData;
                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                InteractFeedViewManager interactFeedViewManager = this.b.z;
                if (interactFeedViewManager != null) {
                    IInteractFeedView iInteractFeedView = interactFeedViewManager.y;
                    if (iInteractFeedView == null) {
                        if (obj != null) {
                            LinkerBaseInfo linkerBaseInfo = null;
                            if ((obj instanceof RoomLinkMicSyncData) && (roomLinkMicSyncData = (RoomLinkMicSyncData) obj) != null) {
                                linkerBaseInfo = roomLinkMicSyncData.linkerBaseInfo;
                            }
                            if (((Boolean) interactFeedViewManager.f11009m.getValue()).booleanValue() && !interactFeedViewManager.LJIIJJI() && linkerBaseInfo != null && linkerBaseInfo.getScene() == 9) {
                                SeiAppData seiAppData = new SeiAppData();
                                seiAppData.LJJIIJZLJL(3);
                                seiAppData.LJJIII(linkerBaseInfo.getUiLayout());
                                seiAppData.LJJ(9);
                                interactFeedViewManager.updateSceneByVer(seiAppData);
                            }
                            interactFeedViewManager.f11007X.put(syncKey, obj);
                        }
                    } else {
                        iInteractFeedView.LLF(obj, syncKey);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWRDSDataUpdate, syncKey: ");
                sb.append(syncKey);
                C1EWD.LIZJ(4, "LiveRevenueWidget", StringBuilderCache.release(sb));
            }
        };
        if (!C1257150ii6.LIZ) {
            lazy.getValue();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.o = null;
        this.I.LIZJ();
        ILivePreviewKtvComponentWidget iLivePreviewKtvComponentWidget = this.E;
        if (iLivePreviewKtvComponentWidget != null) {
            iLivePreviewKtvComponentWidget.unBind();
        }
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIJI(false);
            FeedViewRevOptHandler feedViewRevOptHandler = interactFeedViewManager.Z;
            if (feedViewRevOptHandler != null) {
                feedViewRevOptHandler.LIZLLL();
                ((ArrayList) feedViewRevOptHandler.b).clear();
            }
            interactFeedViewManager.f11007X.clear();
        }
        qi(PreviewSyncDataType.ROOM_LINKMIC_SYNC_DATA, this.f10167J);
        qi(PreviewSyncDataType.KTV_DRESS_SYNC_DATA, this.f10167J);
        qi(PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, this.f10167J);
        qi(PreviewSyncDataType.ORDER_SING_SYNC_DATA, this.f10167J);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ZSr] */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Wh() {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveRevenueWidget.Wh():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ai(View view) {
        super.ai(view);
        this.H = view;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIILLIIL();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        IInteractFeedView iInteractFeedView;
        super.Th(i);
        InteractFeedViewManager interactFeedViewManager = this.z;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIILJJIL(System.currentTimeMillis() - Eh().T);
        }
        InteractFeedViewManager interactFeedViewManager2 = this.z;
        if (interactFeedViewManager2 != null && (iInteractFeedView = interactFeedViewManager2.y) != null) {
            iInteractFeedView.LJIIIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        ILiveService liveService;
        List<InterfaceC908010Zcy> interactFeedViewImCaches;
        int i;
        ILivePlayerClient iLivePlayerClient;
        this.K = false;
        this.L = 0;
        this.M = false;
        this.N = 0;
        Kg(PreviewSyncDataType.ROOM_LINKMIC_SYNC_DATA, this.f10167J, false);
        Kg(PreviewSyncDataType.KTV_DRESS_SYNC_DATA, this.f10167J, false);
        Kg(PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, this.f10167J, false);
        Kg(PreviewSyncDataType.ORDER_SING_SYNC_DATA, this.f10167J, false);
        this.o = room;
        ILivePreviewKtvComponentWidget livePreviewKtvComponentWidget = null;
        if (room != null) {
            InteractFeedViewManager interactFeedViewManager = this.z;
            if (interactFeedViewManager != null) {
                interactFeedViewManager.LJFF(room, Eh().ql1().getValue().booleanValue(), Eh().j, "live_cell");
            }
            InteractFeedViewManager interactFeedViewManager2 = this.z;
            if (interactFeedViewManager2 != null) {
                C0ZVG c0zvg = this.w;
                if (c0zvg != null) {
                    iLivePlayerClient = c0zvg.c;
                } else {
                    iLivePlayerClient = null;
                }
                interactFeedViewManager2.LJJII(iLivePlayerClient);
            }
            if (!room.isLiveTypeAudio() && ((i = room.linkMicScene) == 0 || i == 1 || i == 2)) {
                if (this.E == null && this.containerView != null && !((Boolean) this.r.getValue()).booleanValue()) {
                    ILiveService liveService2 = TTLiveService.getLiveService();
                    if (liveService2 != null) {
                        ViewGroup viewGroup = this.containerView;
                        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
                        livePreviewKtvComponentWidget = liveService2.getLivePreviewKtvComponentWidget(viewGroup, this.z);
                    }
                    this.E = livePreviewKtvComponentWidget;
                }
                ILivePreviewKtvComponentWidget iLivePreviewKtvComponentWidget = this.E;
                if (iLivePreviewKtvComponentWidget != null) {
                    iLivePreviewKtvComponentWidget.onBind(room);
                }
            }
        }
        this.f10169t = Eh().ql1().getValue().booleanValue();
        if (this.z != null && (liveService = TTLiveService.getLiveService()) != null && (interactFeedViewImCaches = liveService.getInteractFeedViewImCaches()) != null) {
            this.I.LIZ(interactFeedViewImCaches);
        }
    }

    @Subscribe
    public final void onFeedPkShowTeamTaskEvent(FeedPkShowTeamTaskEvent event) {
        Long lValueOf;
        String strLIZIZ;
        IInteractFeedView iInteractFeedView;
        InterfaceC904270ZSs iPkFeedView;
        IInteractFeedView iInteractFeedView2;
        InterfaceC904270ZSs iPkFeedView2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1EWD.LIZJ(4, "LiveRevenueWidget", "onFeedPkShowTeamTaskEvent");
        Room room = this.o;
        if (room != null) {
            long roomId = room.getRoomId();
            Long lLIZ = event.LIZ();
            if (lLIZ != null && lLIZ.longValue() == roomId) {
                Room room2 = this.o;
                View viewLIZ = null;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getRoomId());
                } else {
                    lValueOf = null;
                }
                InteractFeedViewManager interactFeedViewManager = this.z;
                if (interactFeedViewManager != null && (iInteractFeedView2 = interactFeedViewManager.y) != null && (iPkFeedView2 = iInteractFeedView2.getIPkFeedView()) != null) {
                    viewLIZ = iPkFeedView2.LIZ();
                }
                InteractFeedViewManager interactFeedViewManager2 = this.z;
                if (interactFeedViewManager2 == null || (iInteractFeedView = interactFeedViewManager2.y) == null || (iPkFeedView = iInteractFeedView.getIPkFeedView()) == null || (strLIZIZ = iPkFeedView.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                if (lValueOf != null && viewLIZ != null) {
                    C1EWD.LIZJ(4, "LiveRevenueWidget", "sendPkTeamTaskReadyEvent");
                    EventBusWrapper.post(new FeedPkTeamTaskReadyEvent(viewLIZ, strLIZIZ, lValueOf));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendPkTeamTaskReadyEvent roomId=");
                sb.append(lValueOf);
                sb.append(" view=");
                sb.append(viewLIZ);
                sb.append(", abort");
                C1EWD.LIZJ(4, "LiveRevenueWidget", StringBuilderCache.release(sb));
            }
        }
    }

    public final void ui(final ILiveService iLiveService, String str) {
        ILivePlayerLayoutManager iLivePlayerLayoutManager;
        C0ZVG c0zvg = this.w;
        if (c0zvg != null && (iLivePlayerLayoutManager = c0zvg.r) != null) {
            LivePlayerLayoutContext livePlayerLayoutContext = iLiveService.getLivePlayerLayoutContext(new LayoutContextCollect() { // from class: com.ss.android.ugc.aweme.feed.widget.LiveRevenueWidget$requestPlayerRelayout$1
                public final Pair<Integer, Integer> LIZ;
                public final Pair<Integer, Integer> LIZIZ;
                public final Function0<ExtraLayoutData> LIZJ;

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Function0<ExtraLayoutData> LIZ() {
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C903270ZOw LIZIZ() {
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final DataCenter getDataCenter() {
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final ILivePlayerPosition getPreviewPlayerPosition() {
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Function0<ExtraLayoutData> LIZLLL() {
                    return this.LIZJ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Context getActivityContext() {
                    return this.LIZLLL.context;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getMarginTop() {
                    return LayoutContextCollect.DefaultImpls.getMarginTop(this);
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final Room getRoom() {
                    return this.LIZLLL.o;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final ILivePlayerClient getLivePlayerClient() {
                    C0ZVG c0zvg2 = this.LIZLLL.w;
                    if (c0zvg2 != null) {
                        return c0zvg2.c;
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getScreenHeight() {
                    return this.LIZIZ.getSecond().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getScreenWidth() {
                    return this.LIZIZ.getFirst().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final LiveMode getStreamType() {
                    Room room = this.LIZLLL.o;
                    if (room != null) {
                        return room.getStreamType();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final StreamUrl getStreamUrl() {
                    Room room = this.LIZLLL.o;
                    if (room != null) {
                        return room.getStreamUrl();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getVideoHeight() {
                    return this.LIZ.getSecond().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final int getVideoWidth() {
                    return this.LIZ.getFirst().intValue();
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final boolean isPortrait() {
                    C0ZVG c0zvg2 = this.LIZLLL.w;
                    if (c0zvg2 != null) {
                        return c0zvg2.u;
                    }
                    return true;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C903220ZOr LIZJ() {
                    C183O c183oLJFF;
                    C1HOT gameStickerServiceV2 = iLiveService.getGameStickerServiceV2();
                    if (gameStickerServiceV2 != null && (c183oLJFF = gameStickerServiceV2.LJFF(GameStickerScene.PREVIEW)) != null) {
                        return c183oLJFF.al1();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public final C0ZP4 getUseScene() {
                    ILivePlayerClient iLivePlayerClient;
                    C903530ZPw c903530ZPwContext;
                    C0ZP4 c0zp4;
                    C0ZVG c0zvg2 = this.LIZLLL.w;
                    if (c0zvg2 == null || (iLivePlayerClient = c0zvg2.c) == null || (c903530ZPwContext = iLivePlayerClient.context()) == null || (c0zp4 = c903530ZPwContext.LIZJ) == null) {
                        return C0ZP4.LIZ;
                    }
                    return c0zp4;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                public void onPlayerEvent(LivePlayerEvent event) {
                    MutableLiveData<LivePlayerEvent> mutableLiveData;
                    Intrinsics.checkNotNullParameter(event, "event");
                    C0ZVG c0zvg2 = this.LIZLLL.w;
                    if (c0zvg2 != null && (mutableLiveData = c0zvg2.f2669t) != null) {
                        mutableLiveData.setValue(event);
                    }
                }

                {
                    MutableLiveData<Pair<Integer, Integer>> mutableLiveData;
                    Pair<Integer, Integer> value;
                    ILivePlayerClient iLivePlayerClient;
                    Pair<Integer, Integer> videoSize;
                    C0ZVG c0zvg2 = this.LIZLLL.w;
                    this.LIZ = (c0zvg2 == null || (iLivePlayerClient = c0zvg2.c) == null || (videoSize = iLivePlayerClient.getVideoSize()) == null) ? TuplesKt.to(0, 0) : videoSize;
                    C0ZVG c0zvg3 = this.LIZLLL.w;
                    this.LIZIZ = (c0zvg3 == null || (mutableLiveData = c0zvg3.v) == null || (value = mutableLiveData.getValue()) == null) ? TuplesKt.to(-1, -1) : value;
                    this.LIZJ = new ALambdaS853S0100000_22(this.LIZLLL, 706);
                }
            });
            Intrinsics.checkNotNullExpressionValue(livePlayerLayoutContext, "getLivePlayerLayoutContext(...)");
            iLivePlayerLayoutManager.onLayout(str, livePlayerLayoutContext, "preview sei");
        }
    }
}
