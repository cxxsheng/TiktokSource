package com.ss.android.ugc.aweme.live;

import X.C14HE;
import X.C1621630sBy;
import X.C284070Ay2;
import X.C666900Pz3;
import X.C908000Zcx;
import X.C908740Ze9;
import X.C908750ZeA;
import X.InterfaceC21043117Gg;
import X.InterfaceC284080Ay3;
import X.InterfaceC669630Q8g;
import X.InterfaceC908770ZeC;
import X.InterfaceC908850ZeK;
import X.InterfaceC908870ZeM;
import X.InterfaceC908990ZeY;
import X.InterfaceC909070Zeg;
import Y.AConsumerS106S0100000_19;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewListener;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class InteractFeedViewManager implements InterfaceC284080Ay3, InterfaceC908990ZeY, ISingleBroadcastPreviewKtvComponent {
    public Room A;
    public boolean B;
    public ParseSeiData C;
    public int D;
    public int E;
    public int F;
    public String G;
    public long H;
    public final C908750ZeA H0;
    public final long I;

    /* renamed from: J, reason: collision with root package name */
    public Disposable f11005J;
    public final EventMapBuilder K;
    public VoiceLiveTheme L;
    public final C908740Ze9 L0;
    public String M;
    public SeiAppData N;

    /* renamed from: O, reason: collision with root package name */
    public String f11006O;
    public String P;
    public boolean Q;
    public List<? extends SeiRegion> R;
    public final Lazy S;
    public IMultiScenePreviewStatistics T;
    public long U;
    public final Map<String, Long> V;
    public final Map<String, String> W;

    /* renamed from: X, reason: collision with root package name */
    public final ConcurrentHashMap<String, Object> f11007X;

    /* renamed from: Y, reason: collision with root package name */
    public long f11008Y;
    public final FeedViewRevOptHandler Z;
    public final ViewGroup a;
    public final int b;
    public final View c;
    public boolean d;
    public VideoStateSeiData e;
    public MessageHub f;
    public C908000Zcx g;
    public InteractFeedActionCaller h;
    public Function1<? super InterfaceC908870ZeM, Unit> i;
    public IFeedRevenueContext j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11009m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public LivePlayerView s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC669630Q8g f11010t;
    public ILivePlayerClient u;
    public final List<IInteractFeedViewListener> v;
    public final C284070Ay2 w;
    public InterfaceC908850ZeK x;
    public IInteractFeedView y;
    public final HashMap<String, Boolean> z;

    public final int getSeiVersion() {
        return this.D;
    }

    public final IInteractPlayView LJIIIZ() {
        return (IInteractPlayView) this.S.getValue();
    }

    public final boolean LJIIJJI() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent
    public final View getFeedView() {
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            return iInteractFeedView.getViewCompat();
        }
        return null;
    }

    public final boolean LJIILIIL() {
        if (((Boolean) this.k.getValue()).booleanValue() && C666900Pz3.LIZ(this.b)) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        IInteractFeedView iInteractFeedView;
        MessageHub messageHub = this.f;
        if (messageHub != null && (iInteractFeedView = this.y) != null) {
            iInteractFeedView.L0(messageHub);
        }
        IInteractFeedView iInteractFeedView2 = this.y;
        if (iInteractFeedView2 != null) {
            iInteractFeedView2.LJIJI();
        }
    }

    public final boolean LJJIII() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            int i = this.b;
            if (i == 2 || i == 3 || i == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIJ() {
        IInteractPlayView iInteractPlayViewLJIIIZ;
        LJIJI(false);
        if (LJIILIIL() && (iInteractPlayViewLJIIIZ = LJIIIZ()) != null) {
            iInteractPlayViewLJIIIZ.LIZJ();
        }
        this.Q = false;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.onViewHolderUnSelected();
        }
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.T;
        if (iMultiScenePreviewStatistics != null) {
            iMultiScenePreviewStatistics.onViewHolderUnSelected();
        }
    }

    public final void LJIL() {
        if (this.y != null) {
            List<IMessage> listLIZ = this.Z.LIZ();
            if (!((ArrayList) listLIZ).isEmpty()) {
                IInteractFeedView iInteractFeedView = this.y;
                if (iInteractFeedView != null) {
                    iInteractFeedView.LJJJJI(listLIZ);
                }
                FeedViewRevOptHandler feedViewRevOptHandler = this.Z;
                if (feedViewRevOptHandler != null) {
                    ((ArrayList) feedViewRevOptHandler.b).clear();
                }
            }
        }
    }

    public final void LJJ() {
        IInteractFeedView iInteractFeedView;
        InterfaceC908770ZeC iKtvInteractFeedView;
        InterfaceC908770ZeC interfaceC908770ZeC;
        IKtvRoomFeedView iKtvRoomFeedView;
        IInteractFeedView iInteractFeedView2 = this.y;
        if (iInteractFeedView2 == null) {
            return;
        }
        if (iInteractFeedView2 instanceof IKtvRoomFeedView) {
            if ((iInteractFeedView2 instanceof IKtvRoomFeedView) && (iKtvRoomFeedView = (IKtvRoomFeedView) iInteractFeedView2) != null) {
                iKtvRoomFeedView.LJIIIIZZ();
                return;
            }
            return;
        }
        if (iInteractFeedView2 instanceof InterfaceC908770ZeC) {
            if (!(iInteractFeedView2 instanceof InterfaceC908770ZeC) || (interfaceC908770ZeC = (InterfaceC908770ZeC) iInteractFeedView2) == null) {
                return;
            }
            interfaceC908770ZeC.LJIIIIZZ();
            return;
        }
        if (iInteractFeedView2.getIKtvInteractFeedView() == null || (iInteractFeedView = this.y) == null || (iKtvInteractFeedView = iInteractFeedView.getIKtvInteractFeedView()) == null) {
            return;
        }
        iKtvInteractFeedView.LJIIIIZZ();
    }

    public final void LJII() {
        IInteractFeedView iInteractFeedView;
        if (this.y != null) {
            if (((Boolean) this.p.getValue()).booleanValue() && (iInteractFeedView = this.y) != null) {
                iInteractFeedView.onViewHolderUnSelected();
            }
            IInteractFeedView iInteractFeedView2 = this.y;
            if (iInteractFeedView2 != null) {
                iInteractFeedView2.reset();
            }
            this.y = null;
            this.M = null;
            this.G = null;
        }
        if (this.a.getVisibility() == 0) {
            this.a.setVisibility(8);
            if (LJJIII()) {
                this.C = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
                this.D = 0;
                this.F = 0;
                return;
            }
            LJ(8, this.a);
            FeedViewRevOptHandler feedViewRevOptHandler = this.Z;
            int i = this.D;
            feedViewRevOptHandler.getClass();
            if (i == 2 || i == 6) {
                this.D = 0;
                this.F = 0;
            }
        }
    }

    public final String LJIIIIZZ() {
        IInteractFeedView iInteractFeedView;
        InterfaceC908770ZeC iKtvInteractFeedView;
        String currentSingUserId;
        InterfaceC908770ZeC interfaceC908770ZeC;
        String currentSingUserId2;
        IKtvRoomFeedView iKtvRoomFeedView;
        String currentSingUserIdString;
        IInteractFeedView iInteractFeedView2 = this.y;
        if (iInteractFeedView2 == null) {
            return "";
        }
        if (iInteractFeedView2 instanceof IKtvRoomFeedView) {
            if (!(iInteractFeedView2 instanceof IKtvRoomFeedView) || (iKtvRoomFeedView = (IKtvRoomFeedView) iInteractFeedView2) == null || (currentSingUserIdString = iKtvRoomFeedView.getCurrentSingUserIdString()) == null) {
                return "";
            }
            return currentSingUserIdString;
        }
        if (iInteractFeedView2 instanceof InterfaceC908770ZeC) {
            if (!(iInteractFeedView2 instanceof InterfaceC908770ZeC) || (interfaceC908770ZeC = (InterfaceC908770ZeC) iInteractFeedView2) == null || (currentSingUserId2 = interfaceC908770ZeC.getCurrentSingUserId()) == null) {
                return "";
            }
            return currentSingUserId2;
        }
        if (iInteractFeedView2.getIKtvInteractFeedView() == null || (iInteractFeedView = this.y) == null || (iKtvInteractFeedView = iInteractFeedView.getIKtvInteractFeedView()) == null || (currentSingUserId = iKtvInteractFeedView.getCurrentSingUserId()) == null) {
            return "";
        }
        return currentSingUserId;
    }

    public final Object LJIIJ() {
        IInteractFeedView iInteractFeedView;
        InterfaceC908770ZeC iKtvInteractFeedView;
        Object ktvSeiModelObject;
        IInteractFeedView iInteractFeedView2 = this.y;
        if (iInteractFeedView2 == null) {
            return null;
        }
        if (iInteractFeedView2 instanceof IKtvRoomFeedView) {
            Intrinsics.checkNotNull(iInteractFeedView2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView");
            Object ktvSeiModelObject2 = ((IKtvRoomFeedView) iInteractFeedView2).getKtvSeiModelObject();
            if (ktvSeiModelObject2 == null) {
                return "";
            }
            return ktvSeiModelObject2;
        }
        if (iInteractFeedView2 instanceof InterfaceC908770ZeC) {
            Intrinsics.checkNotNull(iInteractFeedView2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IKtvInteractFeedView");
            Object ktvSeiModelObject3 = ((InterfaceC908770ZeC) iInteractFeedView2).getKtvSeiModelObject();
            if (ktvSeiModelObject3 == null) {
                return "";
            }
            return ktvSeiModelObject3;
        }
        if (iInteractFeedView2.getIKtvInteractFeedView() == null || (iInteractFeedView = this.y) == null || (iKtvInteractFeedView = iInteractFeedView.getIKtvInteractFeedView()) == null || (ktvSeiModelObject = iKtvInteractFeedView.getKtvSeiModelObject()) == null) {
            return "";
        }
        return ktvSeiModelObject;
    }

    public final void LJIIZILJ() {
        IInteractPlayView iInteractPlayViewLJIIIZ;
        LJIIL(this.A, this.f11006O, this.P);
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.T;
        if (iMultiScenePreviewStatistics != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(iMultiScenePreviewStatistics, "feed_view_selected", 0L, 2, null);
        }
        InterfaceC908850ZeK interfaceC908850ZeK = this.x;
        if (interfaceC908850ZeK != null) {
            interfaceC908850ZeK.resetSeiTime();
        }
        C284070Ay2 c284070Ay2 = this.w;
        if (c284070Ay2 != null) {
            c284070Ay2.LIZIZ = 0L;
        }
        if (LJIILIIL() && (iInteractPlayViewLJIIIZ = LJIIIZ()) != null) {
            iInteractPlayViewLJIIIZ.LIZJ();
        }
        this.Q = true;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            Room room = this.A;
            if (room != null) {
                iInteractFeedView.LLLLIIL(room);
            }
            iInteractFeedView.LIZIZ();
        }
        LJIL();
    }

    public final void LJIJJLI() {
        IInteractFeedView iInteractFeedView;
        IInteractFeedView iInteractFeedView2;
        IRenderView renderView;
        try {
            if (LJIILIIL()) {
                LJ(0, this.a);
                SeiAppData seiAppData = this.N;
                if (seiAppData != null && this.C.LIZ == seiAppData.LJIILIIL()) {
                    IInteractPlayView iInteractPlayViewLJIIIZ = LJIIIZ();
                    if (iInteractPlayViewLJIIIZ != null) {
                        iInteractPlayViewLJIIIZ.LIZIZ(C14HE.LJIIJJI());
                    }
                    IInteractPlayView iInteractPlayViewLJIIIZ2 = LJIIIZ();
                    if (iInteractPlayViewLJIIIZ2 != null) {
                        JSONObject jSONObject = this.C.LIZLLL;
                        LivePlayerView livePlayerView = this.s;
                        if (livePlayerView != null) {
                            renderView = livePlayerView.getRenderView();
                        } else {
                            renderView = null;
                        }
                        Room room = this.A;
                        int i = this.b;
                        ParseSeiData parseSeiData = this.C;
                        iInteractPlayViewLJIIIZ2.resizeRenderViewByLastSei(jSONObject, renderView, room, i, parseSeiData.LIZ, parseSeiData.getSeiUiLayout());
                    }
                    IInteractFeedView iInteractFeedView3 = this.y;
                    if (iInteractFeedView3 != null) {
                        iInteractFeedView3.LJLLLL(this.C.LIZLLL);
                    }
                }
            }
            String str = this.M;
            if (str != null && (iInteractFeedView2 = this.y) != null) {
                iInteractFeedView2.LJIILJJIL(str);
            }
            SeiAppData seiAppData2 = this.N;
            if (seiAppData2 != null && (iInteractFeedView = this.y) != null) {
                iInteractFeedView.onSeiUpdated(seiAppData2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.InteractFeedViewManager", "refreshByLastSei", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.InteractFeedViewManager.LJIILL():void");
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.LJJIJLIJ(sei);
        }
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        this.M = sei;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.LJIILJJIL(sei);
        }
    }

    @Override // X.InterfaceC908990ZeY
    public final void LIZLLL(int i) {
        SeiAppData seiAppData = new SeiAppData();
        seiAppData.LJJIIJZLJL(i);
        updateSceneByVer(seiAppData);
    }

    public final void LJJI(InterfaceC669630Q8g interfaceC669630Q8g) {
        this.f11010t = interfaceC669630Q8g;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.setLivePlayerContainerAbility(interfaceC669630Q8g);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent
    public final void unregisterFeedViewListener(IInteractFeedViewListener iInteractFeedViewListener) {
        if (iInteractFeedViewListener == null) {
            return;
        }
        this.v.remove(iInteractFeedViewListener);
    }

    public final void LJIJI(boolean z) {
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics;
        Room room = this.A;
        if (room != null && this.B && (iMultiScenePreviewStatistics = this.T) != null) {
            iMultiScenePreviewStatistics.recordAudiencePreviewStayDuration("multi_scene_preview", room, z, this.D, this.E, this.f11006O, this.P);
        }
    }

    public final void LJIJJ(long j) {
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.T;
        if (iMultiScenePreviewStatistics != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(iMultiScenePreviewStatistics, "player_first_frame", 0L, 2, null);
        }
        if (this.b == 5) {
            this.f11008Y = j;
        }
    }

    public final void LJJIFFI(MessageHub messageHub) {
        this.f = messageHub;
        if (messageHub != null) {
            IInteractFeedView iInteractFeedView = this.y;
            if (iInteractFeedView != null) {
                iInteractFeedView.L0(messageHub);
            }
            this.Z.LIZJ(messageHub);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent
    public final void registerFeedViewListener(IInteractFeedViewListener iInteractFeedViewListener) {
        if (iInteractFeedViewListener != null && !this.v.contains(iInteractFeedViewListener)) {
            this.v.add(iInteractFeedViewListener);
        }
    }

    public final void setMLivePlayerView(LivePlayerView livePlayerView) {
        IRenderView renderView;
        this.s = livePlayerView;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            iInteractFeedView.setLivePlayerView(renderView);
        }
        LJIJJLI();
    }

    public final void LJJII(ILivePlayerClient iLivePlayerClient) {
        Room room;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        this.u = iLivePlayerClient;
        IInteractFeedView iInteractFeedView = this.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.setLivePlayerClient(iLivePlayerClient);
        }
        if (((Boolean) this.r.getValue()).booleanValue() && (room = this.A) != null) {
            if (room.getStreamType() == LiveMode.SCREEN_RECORD || room.getStreamType() == LiveMode.THIRD_PARTY) {
                PlayerExtraRenderInfo playerExtraRenderInfo = new PlayerExtraRenderInfo(0);
                ILivePlayerClient iLivePlayerClient2 = this.u;
                if (iLivePlayerClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient2.extraRenderController(1)) != null) {
                    iLivePlayerExtraRenderControllerExtraRenderController.LJIILL(playerExtraRenderInfo);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(long r9) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.InteractFeedViewManager.LJIILJJIL(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0101, code lost:
    
        if (r12 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void parseSeiData(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.InteractFeedViewManager.parseSeiData(java.lang.String):void");
    }

    public final void updateSceneByVer(SeiAppData seiAppData) {
        boolean z;
        IInteractFeedView interactFeedViewByVer;
        View viewCompat;
        IInteractFeedView iInteractFeedView;
        List<String> imCacheTags;
        C908000Zcx c908000Zcx;
        IInteractFeedView iInteractFeedView2;
        IInteractFeedView iInteractFeedView3;
        IInteractFeedView iInteractFeedView4;
        Observable<InterfaceC908870ZeM> observableLJJIJIL;
        IRenderView renderView;
        int iLJIILIIL = seiAppData.LJIILIIL();
        int iLJIIIIZZ = seiAppData.LJIIIIZZ();
        int iLJIIL = seiAppData.LJIIL();
        this.G = seiAppData.LJI();
        int i = this.F;
        boolean z2 = true;
        if (i != iLJIIL && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(iLJIIL)}).contains(24)) {
            z = true;
        } else {
            z = false;
        }
        int i2 = this.F;
        if (i2 == iLJIIL || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i2), Integer.valueOf(iLJIIL)}).contains(61)) {
            z2 = false;
        }
        if (this.D == iLJIILIIL && this.E == iLJIIIIZZ && !z && !z2) {
            if (this.F != iLJIIL) {
                IInteractFeedView iInteractFeedView5 = this.y;
                if (iInteractFeedView5 != null) {
                    iInteractFeedView5.LLLLLLL(iLJIILIIL, iLJIIL);
                }
                this.F = iLJIIL;
            }
        } else {
            IRenderView renderView2 = null;
            if (LJIILIIL()) {
                IInteractPlayView iInteractPlayViewLJIIIZ = LJIIIZ();
                if (iInteractPlayViewLJIIIZ != null) {
                    iInteractPlayViewLJIIIZ.LIZIZ(C14HE.LJIIJJI());
                }
                IInteractPlayView iInteractPlayViewLJIIIZ2 = LJIIIZ();
                if (iInteractPlayViewLJIIIZ2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    LivePlayerView livePlayerView = this.s;
                    if (livePlayerView != null) {
                        renderView = livePlayerView.getRenderView();
                    } else {
                        renderView = null;
                    }
                    iInteractPlayViewLJIIIZ2.resizeRenderViewByLastSei(jSONObject, renderView, this.A, this.b, iLJIILIIL, iLJIIL);
                }
            }
            LJII();
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                interactFeedViewByVer = liveService.getInteractFeedViewByVer(this.a.getContext(), seiAppData, this.b, this.j);
            } else {
                interactFeedViewByVer = null;
            }
            this.y = interactFeedViewByVer;
            if (interactFeedViewByVer != null && (observableLJJIJIL = interactFeedViewByVer.LJJIJIL()) != null) {
                observableLJJIJIL.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 586), 167));
            }
            IInteractFeedView iInteractFeedView6 = this.y;
            if (iInteractFeedView6 != null) {
                iInteractFeedView6.LLIIJLIL(this.T);
            }
            for (Map.Entry<String, Object> entry : this.f11007X.entrySet()) {
                IInteractFeedView iInteractFeedView7 = this.y;
                if (iInteractFeedView7 != null) {
                    iInteractFeedView7.LLF(entry.getValue(), entry.getKey());
                }
            }
            this.f11007X.clear();
            MessageHub messageHub = this.f;
            if (messageHub != null && (iInteractFeedView4 = this.y) != null) {
                iInteractFeedView4.L0(messageHub);
            }
            InteractFeedActionCaller interactFeedActionCaller = this.h;
            if (interactFeedActionCaller != null && (iInteractFeedView3 = this.y) != null) {
                iInteractFeedView3.e0(interactFeedActionCaller);
            }
            IInteractPlayView iInteractPlayViewLJIIIZ3 = LJIIIZ();
            if (iInteractPlayViewLJIIIZ3 != null && (iInteractFeedView2 = this.y) != null) {
                iInteractFeedView2.setInteractPlayView(iInteractPlayViewLJIIIZ3);
            }
            IInteractFeedView iInteractFeedView8 = this.y;
            if (iInteractFeedView8 != null && (imCacheTags = iInteractFeedView8.getImCacheTags()) != null && (c908000Zcx = this.g) != null) {
                iInteractFeedView8.LJJJJL(c908000Zcx.LIZIZ(imCacheTags));
            }
            IInteractFeedView iInteractFeedView9 = this.y;
            if (iInteractFeedView9 != null && (viewCompat = iInteractFeedView9.getViewCompat()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
                this.a.setVisibility(0);
                this.a.addView(viewCompat);
                LJ(0, this.a);
                IInteractFeedView iInteractFeedView10 = this.y;
                if (iInteractFeedView10 != null) {
                    if (this.Q) {
                        iInteractFeedView10.LLLLIIL(this.A);
                        iInteractFeedView10.LIZIZ();
                        LJIL();
                    } else {
                        iInteractFeedView10.onViewHolderUnSelected();
                    }
                }
                IInteractFeedView iInteractFeedView11 = this.y;
                if (iInteractFeedView11 != null) {
                    iInteractFeedView11.A0(this.f11006O, this.P);
                }
                Room room = this.A;
                if (room != null && (iInteractFeedView = this.y) != null) {
                    Room room2 = AwemeUtilsKt.toRoom(room);
                    Intrinsics.checkNotNull(room2);
                    iInteractFeedView.updateRoom(room2);
                }
                if (LJIILIIL()) {
                    IInteractFeedView iInteractFeedView12 = this.y;
                    if (iInteractFeedView12 != null) {
                        iInteractFeedView12.LJLLLL(this.C.LIZLLL);
                    }
                    IInteractFeedView iInteractFeedView13 = this.y;
                    if (iInteractFeedView13 != null) {
                        iInteractFeedView13.setLivePlayerContainerAbility(this.f11010t);
                    }
                    IInteractFeedView iInteractFeedView14 = this.y;
                    if (iInteractFeedView14 != null) {
                        LivePlayerView livePlayerView2 = this.s;
                        if (livePlayerView2 != null) {
                            renderView2 = livePlayerView2.getRenderView();
                        }
                        iInteractFeedView14.setLivePlayerView(renderView2);
                    }
                    IInteractFeedView iInteractFeedView15 = this.y;
                    if (iInteractFeedView15 != null) {
                        iInteractFeedView15.setLivePlayerClient(this.u);
                    }
                    LJIJJLI();
                    this.a.requestLayout();
                } else {
                    IInteractFeedView iInteractFeedView16 = this.y;
                    if (iInteractFeedView16 != null) {
                        iInteractFeedView16.setLivePlayerContainerAbility(this.f11010t);
                    }
                    IInteractFeedView iInteractFeedView17 = this.y;
                    if (iInteractFeedView17 != null) {
                        LivePlayerView livePlayerView3 = this.s;
                        if (livePlayerView3 != null) {
                            renderView2 = livePlayerView3.getRenderView();
                        }
                        iInteractFeedView17.setLivePlayerView(renderView2);
                    }
                    IInteractFeedView iInteractFeedView18 = this.y;
                    if (iInteractFeedView18 != null) {
                        iInteractFeedView18.setLivePlayerClient(this.u);
                    }
                    LJIJJLI();
                    TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0ZeB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.requestLayout();
                        }
                    });
                }
                this.V.put("feed_view_load_duration", Long.valueOf(System.currentTimeMillis() - this.U));
                IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.T;
                if (iMultiScenePreviewStatistics != null) {
                    IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(iMultiScenePreviewStatistics, "feed_view_loaded", 0L, 2, null);
                }
            }
            this.D = iLJIILIIL;
            this.E = iLJIIIIZZ;
            this.F = iLJIIL;
            IMultiScenePreviewStatistics iMultiScenePreviewStatistics2 = this.T;
            if (iMultiScenePreviewStatistics2 != null) {
                iMultiScenePreviewStatistics2.LIZIZ(iLJIILIIL, iLJIIIIZZ, seiAppData.LJIIL());
            }
            List<IInteractFeedViewListener> interactFeedViewListeners = this.v;
            Intrinsics.checkNotNullExpressionValue(interactFeedViewListeners, "interactFeedViewListeners");
            Iterator it = CollectionsKt___CollectionsKt.toList(interactFeedViewListeners).iterator();
            while (it.hasNext()) {
                ((IInteractFeedViewListener) it.next()).updateSceneByVer(seiAppData);
            }
        }
        if (((Boolean) this.n.getValue()).booleanValue() && System.currentTimeMillis() - this.H > this.I) {
            this.H = System.currentTimeMillis();
            LJIJJLI();
        }
    }

    @Override // X.InterfaceC908990ZeY
    public final void LIZ(SeiAppData seiAppData, String str) {
        this.M = str;
        this.N = seiAppData;
    }

    public static void LJI(int i, ViewGroup viewGroup) {
        if (i == 0 && C14HE.LJIIJJI() == 0 && viewGroup != null && viewGroup.getTranslationY() == 0.0f && viewGroup != null) {
            viewGroup.setTranslationY(C1621630sBy.LJJII());
        }
    }

    public final void LJ(int i, ViewGroup viewGroup) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        Object parent2;
        int top;
        Object parent3;
        Float fValueOf;
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout.LayoutParams layoutParams2;
        View view5;
        int i3;
        Object parent4;
        Object parent5;
        View view6;
        View view7;
        if (C666900Pz3.LIZ(this.b) && !LJJIII() && LJIILIIL()) {
            if (this.y instanceof IKtvRoomFeedView) {
                if (((Boolean) this.l.getValue()).booleanValue()) {
                    LJI(i, viewGroup);
                    return;
                }
                if (i == 0 && C14HE.LJIIJJI() == 0) {
                    if (viewGroup == null) {
                        return;
                    }
                    if (viewGroup.getTranslationY() == 0.0f) {
                        if (viewGroup == null) {
                            return;
                        }
                        viewGroup.setTranslationY(C1621630sBy.LJJII());
                        return;
                    }
                }
                if (viewGroup == null) {
                    return;
                }
                viewGroup.setTranslationY(0.0f);
                return;
            }
            Object parent6 = null;
            if (i == 8) {
                this.C = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
                this.D = 0;
                this.F = 0;
                LivePlayerView livePlayerView = this.s;
                if (livePlayerView != null) {
                    parent4 = livePlayerView.getParent();
                } else {
                    parent4 = null;
                }
                if ((parent4 instanceof View) && (view7 = (View) parent4) != null) {
                    view7.setLeft(0);
                }
                LivePlayerView livePlayerView2 = this.s;
                if (livePlayerView2 != null) {
                    parent5 = livePlayerView2.getParent();
                } else {
                    parent5 = null;
                }
                if ((parent5 instanceof View) && (view6 = (View) parent5) != null) {
                    view6.setTop(0);
                }
            }
            int i4 = this.D;
            if (i4 < 8 && i4 != 3) {
                return;
            }
            LJI(i, viewGroup);
            if (((Boolean) this.o.getValue()).booleanValue() && ((i3 = this.D) == 23 || i3 == 24)) {
                return;
            }
            LivePlayerView livePlayerView3 = this.s;
            if (livePlayerView3 != null) {
                parent = livePlayerView3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view5 = (View) parent) != null) {
                layoutParams = view5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                i2 = layoutParams2.topMargin;
            } else {
                i2 = 0;
            }
            LivePlayerView livePlayerView4 = this.s;
            if (livePlayerView4 != null) {
                parent2 = livePlayerView4.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (view4 = (View) parent2) != null) {
                top = view4.getTop();
            } else {
                top = 0;
            }
            if (i2 != top) {
                float f = i2 - top;
                if (f != 0.0f) {
                    LivePlayerView livePlayerView5 = this.s;
                    if (livePlayerView5 != null) {
                        parent6 = livePlayerView5.getParent();
                    }
                    if (!(parent6 instanceof ViewGroup) || (view3 = (View) parent6) == null) {
                        return;
                    }
                    view3.setTranslationY(f);
                    return;
                }
            }
            LivePlayerView livePlayerView6 = this.s;
            if (livePlayerView6 != null) {
                parent3 = livePlayerView6.getParent();
            } else {
                parent3 = null;
            }
            if ((parent3 instanceof ViewGroup) && (view2 = (View) parent3) != null) {
                fValueOf = Float.valueOf(view2.getTranslationY());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                return;
            }
            LivePlayerView livePlayerView7 = this.s;
            if (livePlayerView7 != null) {
                parent6 = livePlayerView7.getParent();
            }
            if (!(parent6 instanceof ViewGroup) || (view = (View) parent6) == null) {
                return;
            }
            view.setTranslationY(0.0f);
        }
    }

    public final void LJIIL(Room room, String str, String str2) {
        IMultiScenePreviewStatistics multiScenePreviewStatistics;
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics;
        if (LJIIJJI()) {
            return;
        }
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null) {
            multiScenePreviewStatistics = liveService.getMultiScenePreviewStatistics(System.currentTimeMillis());
        } else {
            multiScenePreviewStatistics = null;
        }
        this.T = multiScenePreviewStatistics;
        if (multiScenePreviewStatistics != null) {
            multiScenePreviewStatistics.LIZJ(room, str, str2, this.b, 0L);
        }
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics2 = this.T;
        if (iMultiScenePreviewStatistics2 != null) {
            iMultiScenePreviewStatistics2.LIZ();
        }
        if (this.b == 5 && this.f11008Y != 0 && (iMultiScenePreviewStatistics = this.T) != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(iMultiScenePreviewStatistics, "player_first_frame", 0L, 2, null);
        }
        ((LinkedHashMap) this.V).clear();
        ((LinkedHashMap) this.W).clear();
        this.U = System.currentTimeMillis();
        this.d = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Ze9, X.0Zen, X.17Gg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ZeA, X.0Zeg] */
    public InteractFeedViewManager(int i, View view, ViewGroup mContainer) {
        InterfaceC908850ZeK interfaceC908850ZeKCreateLiveSeiHelper;
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.a = mContainer;
        this.b = i;
        this.c = view;
        if (mContainer.getContext() == null) {
            C1621630sBy.LJI();
        }
        this.i = AFLambdaS380S0000000_22.get$arr$(209);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(900));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(429));
        this.f11009m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(899));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(432));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(431));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(901));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(898));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(430));
        this.v = Collections.synchronizedList(new ArrayList());
        this.z = new HashMap<>();
        this.C = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
        this.I = 15000L;
        this.K = EventMapBuilder.newBuilder();
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 751));
        this.V = new LinkedHashMap();
        this.W = new LinkedHashMap();
        this.f11007X = new ConcurrentHashMap<>();
        this.Z = new FeedViewRevOptHandler(this);
        ?? r2 = new InterfaceC909070Zeg() { // from class: X.0ZeA
            @Override // X.InterfaceC909070Zeg
            public final void K(String str) {
                IInteractFeedView iInteractFeedView;
                InterfaceC908770ZeC iKtvInteractFeedView;
                if (str == null) {
                    return;
                }
                InteractFeedViewManager interactFeedViewManager = this.a;
                IInteractFeedView iInteractFeedView2 = interactFeedViewManager.y;
                if (iInteractFeedView2 != null) {
                    if (iInteractFeedView2 instanceof InterfaceC908770ZeC) {
                        Intrinsics.checkNotNull(iInteractFeedView2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IKtvInteractFeedView");
                        ((InterfaceC908770ZeC) iInteractFeedView2).m0(str);
                    } else if (iInteractFeedView2 instanceof IKtvRoomFeedView) {
                        Intrinsics.checkNotNull(iInteractFeedView2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView");
                        iInteractFeedView2.LJIILJJIL(str);
                    } else if (iInteractFeedView2.getIKtvInteractFeedView() != null && (iInteractFeedView = interactFeedViewManager.y) != null && (iKtvInteractFeedView = iInteractFeedView.getIKtvInteractFeedView()) != null) {
                        iKtvInteractFeedView.m0(str);
                    }
                }
                List<IInteractFeedViewListener> interactFeedViewListeners = this.a.v;
                Intrinsics.checkNotNullExpressionValue(interactFeedViewListeners, "interactFeedViewListeners");
                Iterator it = CollectionsKt___CollectionsKt.toList(interactFeedViewListeners).iterator();
                while (it.hasNext()) {
                    ((IInteractFeedViewListener) it.next()).onSeiUpdateRaw(str);
                }
            }
        };
        this.H0 = r2;
        ?? r1 = new InterfaceC21043117Gg() { // from class: X.0Ze9
            @Override // X.InterfaceC21043117Gg
            public final void F4(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.y) != null) {
                    iInteractFeedView.LJJIJIIJI(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void ca(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.y) != null) {
                    iInteractFeedView.LJJIL(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void db(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.y) != null) {
                    iInteractFeedView.LJJJJ(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void oa(JSONObject seiObj) {
                Intrinsics.checkNotNullParameter(seiObj, "seiObj");
                IInteractFeedView iInteractFeedView = this.a.y;
                if (iInteractFeedView != null) {
                    iInteractFeedView.LJJJJLI(seiObj);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void s7(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.y) != null) {
                    iInteractFeedView.LJJLL(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void LJLL(VideoStateSeiData videoStateSeiData) {
                IKtvRoomFeedView iKtvRoomFeedView;
                if (videoStateSeiData != null) {
                    IInteractFeedView iInteractFeedView = this.a.y;
                    if ((iInteractFeedView instanceof IKtvRoomFeedView) && (iKtvRoomFeedView = (IKtvRoomFeedView) iInteractFeedView) != null) {
                        iKtvRoomFeedView.onKtvVideoStateChange(videoStateSeiData);
                    }
                }
                InteractFeedViewManager interactFeedViewManager = this.a;
                interactFeedViewManager.e = videoStateSeiData;
                if (videoStateSeiData != null) {
                    List<IInteractFeedViewListener> interactFeedViewListeners = interactFeedViewManager.v;
                    Intrinsics.checkNotNullExpressionValue(interactFeedViewListeners, "interactFeedViewListeners");
                    Iterator it = CollectionsKt___CollectionsKt.toList(interactFeedViewListeners).iterator();
                    while (it.hasNext()) {
                        ((IInteractFeedViewListener) it.next()).onKtvVideoStateChange(videoStateSeiData);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
            @Override // X.InterfaceC909140Zen
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r9) {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    r0.updateSceneByVer(r9)
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    r0.N = r9
                    com.bytedance.android.livesdkapi.feed.IInteractFeedView r0 = r0.y
                    if (r0 == 0) goto L10
                    r0.onSeiUpdated(r9)
                L10:
                    java.util.List r0 = r9.LJFF()
                    r1 = 1
                    if (r0 == 0) goto Lef
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 != r1) goto Lef
                    java.util.List r3 = r9.LJFF()
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    java.util.List<? extends com.bytedance.android.livesdkapi.model.SeiRegion> r0 = r0.R
                    if (r0 == 0) goto L91
                    int r1 = r0.size()
                    int r0 = r3.size()
                    if (r1 != r0) goto L91
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    java.util.List<? extends com.bytedance.android.livesdkapi.model.SeiRegion> r1 = r0.R
                    if (r1 != 0) goto L3d
                    java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
                L3d:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r6 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
                    r2.<init>(r0)
                    java.util.Iterator r1 = r1.iterator()
                L4f:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L61
                    java.lang.Object r0 = r1.next()
                    com.bytedance.android.livesdkapi.model.SeiRegion r0 = (com.bytedance.android.livesdkapi.model.SeiRegion) r0
                    java.lang.String r0 = r0.uidStr
                    r2.add(r0)
                    goto L4f
                L61:
                    java.util.Set r5 = kotlin.collections.CollectionsKt.toMutableSet(r2)
                    int r4 = r5.size()
                    java.util.ArrayList r2 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r6)
                    r2.<init>(r0)
                    java.util.Iterator r1 = r3.iterator()
                L76:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L88
                    java.lang.Object r0 = r1.next()
                    com.bytedance.android.livesdkapi.model.SeiRegion r0 = (com.bytedance.android.livesdkapi.model.SeiRegion) r0
                    java.lang.String r0 = r0.uidStr
                    r2.add(r0)
                    goto L76
                L88:
                    r5.addAll(r2)
                    int r0 = r5.size()
                    if (r0 == r4) goto L9a
                L91:
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    com.bytedance.android.livesdkapi.feed.IInteractFeedView r0 = r0.y
                    if (r0 == 0) goto L9a
                    r0.LJJJJJ()
                L9a:
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r0 = r8.a
                    r0.R = r3
                    int r7 = r3.size()
                    java.lang.String[] r6 = new java.lang.String[r7]
                    r1 = 0
                La5:
                    if (r1 >= r7) goto Lae
                    java.lang.String r0 = ""
                    r6[r1] = r0
                    int r1 = r1 + 1
                    goto La5
                Lae:
                    int[] r5 = new int[r7]
                    r2 = 0
                Lb1:
                    if (r2 >= r7) goto Lc9
                    java.lang.Object r1 = r3.get(r2)
                    com.bytedance.android.livesdkapi.model.SeiRegion r1 = (com.bytedance.android.livesdkapi.model.SeiRegion) r1
                    java.lang.String r0 = r1.getInteractId()
                    r0.toString()
                    r6[r2] = r0
                    int r0 = r1.talk
                    r5[r2] = r0
                    int r2 = r2 + 1
                    goto Lb1
                Lc9:
                    com.ss.android.ugc.aweme.live.InteractFeedViewManager r4 = r8.a
                    r4.getClass()
                    r3 = 0
                Lcf:
                    if (r3 >= r7) goto Le6
                    r0 = r5[r3]
                    java.util.HashMap<java.lang.String, java.lang.Boolean> r2 = r4.z
                    r1 = r6[r3]
                    if (r0 <= 0) goto Le4
                    r0 = 1
                Lda:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r2.put(r1, r0)
                    int r3 = r3 + 1
                    goto Lcf
                Le4:
                    r0 = 0
                    goto Lda
                Le6:
                    com.bytedance.android.livesdkapi.feed.IInteractFeedView r1 = r4.y
                    if (r1 == 0) goto Lef
                    java.util.HashMap<java.lang.String, java.lang.Boolean> r0 = r4.z
                    r1.LJJJLZIJ(r0)
                Lef:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C908740Ze9.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
            }

            @Override // X.InterfaceC909140Zen
            public final boolean Pd(int i2, int i3) {
                boolean z;
                int i4;
                boolean z2;
                boolean z3;
                Room room = this.a.A;
                if (room != null && room.isLiveTypeAudio()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && i2 == 0) {
                    i4 = -1;
                } else {
                    i4 = i2;
                }
                ILiveService liveService = TTLiveService.getLiveService();
                if ((liveService != null && liveService.isSupportedCommonInteractFeedView(i2, i3)) || i4 == -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i2 != 3 && i3 != 61) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if ((z2 || z3) && this.a.LJIIJJI()) {
                    return false;
                }
                if (i4 == -1) {
                    SeiAppData seiAppData = new SeiAppData();
                    seiAppData.LJJIIJZLJL(i4);
                    seiAppData.LJJ(0);
                    this.a.updateSceneByVer(seiAppData);
                }
                return true;
            }
        };
        this.L0 = r1;
        this.w = new C284070Ay2(this);
        IPreviewSeiService iPreviewSeiService = (IPreviewSeiService) ServiceManager.getService(IPreviewSeiService.class);
        if (iPreviewSeiService != 0) {
            interfaceC908850ZeKCreateLiveSeiHelper = iPreviewSeiService.createLiveSeiHelper(r1, r2, r1);
        } else {
            interfaceC908850ZeKCreateLiveSeiHelper = null;
        }
        this.x = interfaceC908850ZeKCreateLiveSeiHelper;
    }

    public final void LJFF(Room room, boolean z, String str, String str2) {
        LinkerDetail linkerDetail;
        Intrinsics.checkNotNullParameter(room, "room");
        LJIIL(room, str, str2);
        this.A = room;
        IInteractPlayView iInteractPlayViewLJIIIZ = LJIIIZ();
        if (iInteractPlayViewLJIIIZ != null) {
            iInteractPlayViewLJIIIZ.updateRoom(room);
        }
        this.B = z;
        this.f11006O = str;
        this.P = str2;
        LJII();
        this.C = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
        this.D = 0;
        this.F = 0;
        VoiceLiveTheme voiceLiveTheme = null;
        this.G = null;
        this.e = null;
        Room room2 = this.A;
        if (room2 != null) {
            voiceLiveTheme = room2.voiceLiveTheme;
        }
        this.L = voiceLiveTheme;
        C284070Ay2 c284070Ay2 = this.w;
        if (c284070Ay2 != null) {
            c284070Ay2.LIZIZ = 0L;
        }
        InterfaceC908850ZeK interfaceC908850ZeK = this.x;
        if (interfaceC908850ZeK != null) {
            interfaceC908850ZeK.resetSeiTime();
        }
        if (((Boolean) this.f11009m.getValue()).booleanValue() && !LJIIJJI() && (linkerDetail = room.linkerDetail) != null && linkerDetail.uiLayout == 61) {
            SeiAppData seiAppData = new SeiAppData();
            seiAppData.LJJIIJZLJL(3);
            seiAppData.LJJIII(61);
            seiAppData.LJJ(9);
            updateSceneByVer(seiAppData);
        }
    }
}
