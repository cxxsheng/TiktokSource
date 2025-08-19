package com.ss.android.ugc.aweme.discover.mixfeed.player.live;

import X.AnonymousClass0128;
import X.C00CN;
import X.C07V1;
import X.C0XNL;
import X.C0Y11;
import X.C0Y31;
import X.C0Y3J;
import X.C0Y9M;
import X.C0Y9R;
import X.C0YBS;
import X.C0YD3;
import X.C0ZP5;
import X.C1181120gjT;
import X.C513720JyZ;
import X.C670050Q9w;
import X.C878690YSi;
import X.C897660Z3h;
import X.C909270Zf0;
import X.C909290Zf2;
import X.C909320Zf5;
import X.C922760a0l;
import X.C941390aUo;
import X.InterfaceC279930ArM;
import X.InterfaceC311710C3q;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.InterfaceC883500YeX;
import X.InterfaceC904320ZSx;
import X.InterfaceC909240Zex;
import X.InterfaceC909250Zey;
import X.InterfaceC909280Zf1;
import Y.ACallableS28S0400000_21;
import Y.AObjectS157S0100000_19;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.absettings.SearchLivePlayerShareDelayIntervalExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchLivePlayerShareExperiment;
import com.ss.android.ugc.aweme.discover.metrics.SearchLivePatchMonitorEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.live.player.PlayerConfig;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.MixAutoPlayExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.video.SearchFeedViewManager;
import com.ss.android.ugc.aweme.search.video.SearchLivePreviewMultiLinkWidget;
import com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class SearchLiveCore extends FrameLayout implements InterfaceC873680Y9b, C0YD3, SearchPlayer, MessageHub {
    public final boolean a;
    public final Lazy b;
    public FrameLayout c;
    public Room d;
    public long e;
    public final long f;
    public long g;
    public final Lazy h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9426m;
    public boolean n;
    public FrameLayout o;
    public final Lazy p;
    public final Lazy q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9427t;
    public IMessageManager u;
    public final C909290Zf2 v;
    public final C909270Zf0 w;
    public RelativeLayout x;
    public VSWatermark y;
    public C922760a0l z;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    public final void setPaidLiveStatus(Integer num) {
    }

    public final int getFitType() {
        return this.j;
    }

    public final boolean getMute() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final boolean isMutePlayer() {
        return this.i;
    }

    private final boolean getAttached() {
        return getDataProvider().k;
    }

    private final InterfaceC872300Y3t getContainerStatusProvider() {
        return getDataProvider().q;
    }

    private final InterfaceC909240Zex getMLivePlayHelper() {
        return getDataProvider().h;
    }

    private final boolean getMLiveStarted() {
        return getDataProvider().j;
    }

    private final IPaidLivePresenter getMPaidLivePresenter() {
        return getDataProvider().i;
    }

    public final Aweme getMAweme() {
        return getDataProvider().f;
    }

    @Override // android.view.View, android.view.ViewParent, X.C0YD3
    public InterfaceC873680Y9b getParent() {
        return getDataProvider().p;
    }

    private final boolean getInteractManagerInitOpt() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    private final C0Y31 getMMuteInCurrentPageObserver() {
        return (C0Y31) this.q.getValue();
    }

    private final Room getRoom() {
        Aweme aweme = getDataProvider().f;
        if (aweme != null) {
            return AwemeUtilsKt.LIZ(aweme);
        }
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        new ALambdaS853S0100000_22(this, 640).invoke();
    }

    public final void LJIIJJI() {
        getStatusDelegate().LIZIZ();
        LJJIIZI();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        new ALambdaS853S0100000_22(this, 641).invoke();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJJ(new ALambdaS853S0100000_22(this, 643));
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
            return null;
        }
        return frameLayout;
    }

    public final C0Y9M getDataProvider() {
        return (C0Y9M) this.b.getValue();
    }

    public final SearchFeedViewManager getMFeedViewManager() {
        return (SearchFeedViewManager) this.p.getValue();
    }

    public final SearchLiveStatusListenerDelegate getStatusDelegate() {
        return (SearchLiveStatusListenerDelegate) this.h.getValue();
    }

    private final void LJJIIZ() {
        ViewGroup viewGroup;
        RelativeLayout relativeLayout = this.x;
        if (relativeLayout == null) {
            return;
        }
        ViewParent parent = relativeLayout.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.x);
        }
        this.x = null;
        this.z = null;
    }

    private final void LJJIIZI() {
        if (!getMLiveStarted()) {
            LJIIIZ();
        }
        if (!getAttached()) {
            releaseMedia();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        LJIL(new ALambdaS853S0100000_22(this, 642));
        LJJI(new ALambdaS853S0100000_22(this, 646));
    }

    public final void LJIIL() {
        getStatusDelegate().onPlaying();
        LJJIIZI();
        LJJI(new ALambdaS853S0100000_22(this, 646));
    }

    public final void LJIILL() {
        getStatusDelegate().onStop();
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IPaidLivePresenter mPaidLivePresenter = getMPaidLivePresenter();
        if (mPaidLivePresenter != null) {
            mPaidLivePresenter.LIZIZ();
        }
    }

    public final void LJIIZILJ() {
        if (getInteractManagerInitOpt() && !this.f9427t) {
            return;
        }
        LJIJJLI(new ALambdaS853S0100000_22(this, 644));
    }

    public final void LJJIJIIJI() {
        if (!getMLiveStarted() && this.n) {
            FrameLayout frameLayout = this.c;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                frameLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            LIZIZ();
            LJJIJ(false);
        }
    }

    public final InterfaceC909240Zex getLivePlayHelperOpt() {
        if (this.a && getMLivePlayHelper() == null) {
            LivePlayHelper livePlayHelperLJZI = LiveOuterService.LLLLLLIL().LJZI(null);
            Intrinsics.checkNotNullExpressionValue(livePlayHelperLJZI, "generateLivePlayHelper(...)");
            setMLivePlayHelper(livePlayHelperLJZI);
        }
        return getMLivePlayHelper();
    }

    public final Integer getPaidLiveStatus() {
        IPaidLivePresenter mPaidLivePresenter = getMPaidLivePresenter();
        if (mPaidLivePresenter != null) {
            return Integer.valueOf(mPaidLivePresenter.LJI());
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
        getStatusDelegate().LJFF();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9426m = true;
        setAttached(false);
        getStatusDelegate().LJ();
        releaseMedia();
        EventBusWrapper.unregister(this);
    }

    private final void LJJIIJZLJL() {
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ROOM_STATS.getWsMethod(), this.v);
            IMessageManager iMessageManager2 = this.u;
            if (iMessageManager2 != null) {
                iMessageManager2.stopMessage(false);
            }
            IMessageManager iMessageManager3 = this.u;
            if (iMessageManager3 != null) {
                iMessageManager3.release();
            }
        }
        this.u = null;
    }

    public final void LIZIZ() {
        C0Y9R c0y9r = getDataProvider().l;
        if (c0y9r != null) {
            c0y9r.LJJJLIIL();
            return;
        }
        Room room = getRoom();
        if (room == null || !this.n) {
            return;
        }
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        if (livePlayHelperOpt != null) {
            FrameLayout frameLayout = this.c;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                frameLayout = null;
            }
            livePlayHelperOpt.LJJIJIIJI(room, frameLayout);
        }
        this.n = false;
    }

    public final void LJIIJ() {
        if (((Boolean) SearchGeneralAutoPlayAfterTabSwitchExperiment.LIZ.getValue()).booleanValue() && !getMLiveStarted()) {
            return;
        }
        getStatusDelegate().onPause();
        setMLiveStarted(false);
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        if (livePlayHelperOpt != null) {
            livePlayHelperOpt.destroy();
        }
        this.n = true;
        LJJIJ(false);
        setKeepScreenOn(false);
    }

    public final InterfaceC883500YeX getMultiColumnHittingArea() {
        IHittingArea iHittingArea;
        a0 a0Var = getDataProvider().b;
        IHittingArea iHittingArea2 = null;
        if (a0Var != null) {
            iHittingArea = a0Var.LJII;
        } else {
            iHittingArea = null;
        }
        if (!(iHittingArea instanceof InterfaceC883500YeX)) {
            return null;
        }
        a0 a0Var2 = getDataProvider().b;
        if (a0Var2 != null) {
            iHittingArea2 = a0Var2.LJII;
        }
        Intrinsics.checkNotNull(iHittingArea2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.ISearchMultiColumnHittingArea");
        return (InterfaceC883500YeX) iHittingArea2;
    }

    public final void LJFF() {
        Integer numValueOf;
        ScrollStateObserver scrollStateObserverLJIIJ;
        a0 a0Var = getDataProvider().b;
        if (a0Var != null && (scrollStateObserverLJIIJ = a0Var.LJIIJ()) != null) {
            numValueOf = Integer.valueOf(scrollStateObserverLJIIJ.LJIIJJI());
        } else {
            numValueOf = null;
        }
        EventBusWrapper.post(new C0Y3J(numValueOf));
        if (System.currentTimeMillis() - this.e >= this.f) {
            this.e = System.currentTimeMillis();
            Room room = getRoom();
            if (room != null) {
                LiveOuterService.LLLLLLIL().getLive().asyncCheckRoomStatus(room.getId(), new InterfaceC279930ArM() { // from class: X.0Zez
                    @Override // X.InterfaceC279930ArM
                    public final void onFailed() {
                    }

                    @Override // X.InterfaceC279930ArM
                    public final void onSuccess(boolean z) {
                        InterfaceC909280Zf1 interfaceC909280Zf1;
                        if (!z) {
                            SearchLiveCore searchLiveCore = this.LIZ;
                            searchLiveCore.getClass();
                            searchLiveCore.LJIL(new ALambdaS853S0100000_22(searchLiveCore, 642));
                            this.LIZ.getStatusDelegate().onFinish();
                            SearchFeedViewManager mFeedViewManager = this.LIZ.getMFeedViewManager();
                            if (mFeedViewManager != null) {
                                InterfaceC909240Zex interfaceC909240Zex = mFeedViewManager.LIZLLL;
                                if ((interfaceC909240Zex instanceof InterfaceC909280Zf1) && (interfaceC909280Zf1 = (InterfaceC909280Zf1) interfaceC909240Zex) != null) {
                                    interfaceC909280Zf1.LIZ();
                                }
                                IPaidLivePresenter iPaidLivePresenter = mFeedViewManager.LJ;
                                if (iPaidLivePresenter != null) {
                                    iPaidLivePresenter.LIZ();
                                }
                            }
                        }
                    }
                });
            }
        }
        LJIIZILJ();
    }

    public final void LJIJ() {
        IMessageManager searchPreviewMessageManager;
        long roomId;
        LJJIIJZLJL();
        ILiveService liveService = TTLiveService.getLiveService();
        long roomId2 = 0;
        if (liveService != null) {
            Room room = getRoom();
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            searchPreviewMessageManager = liveService.getSearchPreviewMessageManager(roomId, getContext(), new HashMap());
        } else {
            searchPreviewMessageManager = null;
        }
        this.u = searchPreviewMessageManager;
        if (searchPreviewMessageManager != null) {
            searchPreviewMessageManager.addMessageListener(MessageType.ROOM_STATS.getWsMethod(), this.v);
            IMessageManager iMessageManager = this.u;
            if (iMessageManager != null) {
                iMessageManager.startMessage();
            }
            SearchFeedViewManager mFeedViewManager = getMFeedViewManager();
            if (mFeedViewManager != null) {
                mFeedViewManager.LIZJ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init and start message manager,roomId is ");
            Room room2 = getRoom();
            if (room2 != null) {
                roomId2 = room2.getRoomId();
            }
            sb.append(roomId2);
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJIL(new ALambdaS853S0100000_22(this, 642));
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        if (livePlayHelperOpt != null) {
            livePlayHelperOpt.destroy();
        }
        getStatusDelegate().onDestroy();
        setMLiveStarted(false);
        this.n = true;
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        LJJIIZ();
        LJIIZILJ();
        LJJIIJZLJL();
        IPaidLivePresenter mPaidLivePresenter = getMPaidLivePresenter();
        if (mPaidLivePresenter != null) {
            mPaidLivePresenter.release();
        }
    }

    private final void LJIJI() {
        String strLIZ;
        String str;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        String str3;
        if (getMPaidLivePresenter() == null) {
            setMPaidLivePresenter(LiveOuterService.LLLLLLIL().LJIL());
        }
        int i = 1;
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(getMAweme())));
        SearchFeedViewManager mFeedViewManager = getMFeedViewManager();
        if (mFeedViewManager != null) {
            IPaidLivePresenter mPaidLivePresenter = getMPaidLivePresenter();
            Room room = getRoom();
            SearchLiveStatusListenerDelegate statusDelegate = getStatusDelegate();
            ItemMobParam itemMobParam = getDataProvider().g;
            C909270Zf0 c909270Zf0 = this.w;
            mFeedViewManager.LJ = mPaidLivePresenter;
            if (mapHashMapOf == null) {
                mapHashMapOf = new HashMap();
            }
            if (room != null) {
                mapHashMapOf.putAll(LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room).toHashMap());
            }
            String str4 = null;
            if (itemMobParam == null || ((((map4 = itemMobParam.LJJIIJZLJL) == null || (str3 = map4.get("enter_method")) == null) && (str3 = itemMobParam.LJIIIIZZ) == null) || (strLIZ = C897660Z3h.LIZ(str3)) == null)) {
                strLIZ = "live_cell";
            }
            mapHashMapOf.put("enter_method", strLIZ);
            if (itemMobParam != null && ((map3 = itemMobParam.LJJIIJZLJL) == null || (str4 = map3.get("enter_from_merge")) == null)) {
                str4 = itemMobParam.LJII;
            }
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            mapHashMapOf.put("enter_from_merge", str4);
            if (itemMobParam == null || (((map2 = itemMobParam.LJJIIJZLJL) == null || (str = map2.get("enter_from_merge")) == null) && (str = itemMobParam.LJII) == null)) {
                str = "";
            }
            mapHashMapOf.put("enter_from", str);
            mapHashMapOf.put("ticket_entrance", "paidlive_window_tryend_card");
            if (itemMobParam != null && (((map = itemMobParam.LJJIIJZLJL) != null && (str2 = map.get("search_params")) != null) || (str2 = itemMobParam.LJIILIIL) != null)) {
                str5 = str2;
            }
            mapHashMapOf.put("search_params", str5);
            if (itemMobParam == null || itemMobParam.LIZIZ != 9) {
                i = 0;
            }
            IPaidLivePresenter iPaidLivePresenter = mFeedViewManager.LJ;
            if (iPaidLivePresenter != null) {
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter, room, mFeedViewManager.LIZJ, false, mapHashMapOf, statusDelegate, Integer.valueOf(i), null, c909270Zf0, null, 256, null);
            }
        }
    }

    public final void LJII() {
        VSWatermark vSWatermark;
        Integer numValueOf;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        final C0YBS c0ybsLJLI;
        EpisodeExtraInfo episodeExtraInfo;
        long id;
        boolean z;
        int i = 1;
        if (this.g > 0) {
            Room room = getRoom();
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            Room room2 = getRoom();
            if (room2 != null && room2.isMergeVSRoom()) {
                z = true;
            } else {
                z = false;
            }
            C941390aUo.LIZ(id, jCurrentTimeMillis, "live", z);
        }
        this.g = 0L;
        getStatusDelegate().onFirstFrame();
        LJJIIZI();
        final FrameLayout frameLayout = this.c;
        String str = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
            frameLayout = null;
        }
        Room room3 = getRoom();
        if (room3 != null && (episodeExtraInfo = room3.episodeExtra) != null) {
            vSWatermark = episodeExtraInfo.vsWatermark;
        } else {
            vSWatermark = null;
        }
        this.y = vSWatermark;
        if (vSWatermark != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (c0ybsLJLI = iLiveOuterServiceLLLLLLIL.LJLI()) != null && AnonymousClass0128.LIZ) {
            LJJIIZ();
            this.x = new RelativeLayout(frameLayout.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            RelativeLayout relativeLayout = this.x;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
            }
            if (frameLayout.getChildCount() <= 0) {
                i = 0;
            }
            frameLayout.addView(this.x, i);
            RelativeLayout relativeLayout2 = this.x;
            if (relativeLayout2 != null) {
                TimonTransmit.android_view_View_post(relativeLayout2, new Runnable() { // from class: X.0YBU
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean c = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        RelativeLayout relativeLayout3;
                        SearchLiveCore searchLiveCore = this.a;
                        C0YBT c0ybt = c0ybsLJLI;
                        RelativeLayout relativeLayout4 = searchLiveCore.x;
                        if (relativeLayout4 != null && (context = relativeLayout4.getContext()) != null) {
                            VSWatermark vsWatermark = this.a.y;
                            Intrinsics.checkNotNull(vsWatermark);
                            boolean z2 = this.c;
                            int width = frameLayout.getWidth();
                            c0ybt.getClass();
                            Intrinsics.checkNotNullParameter(vsWatermark, "vsWatermark");
                            searchLiveCore.z = new C922760a0l(context, vsWatermark, z2, width, true);
                            SearchLiveCore searchLiveCore2 = this.a;
                            C922760a0l c922760a0l = searchLiveCore2.z;
                            if (c922760a0l != null && (relativeLayout3 = searchLiveCore2.x) != null) {
                                relativeLayout3.addView(c922760a0l);
                            }
                            C922760a0l c922760a0l2 = this.a.z;
                            if (c922760a0l2 != null) {
                                c922760a0l2.LJI(frameLayout.getWidth(), this.c);
                            }
                        }
                    }
                });
            }
        }
        ItemMobParam itemMobParam = getDataProvider().g;
        SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
        searchLivePatchMonitorEvent.LJLJL("first_frame");
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchLivePatchMonitorEvent.LJJLIIJ(numValueOf);
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        }
        searchLivePatchMonitorEvent.LJJIJIIJI(str);
        searchLivePatchMonitorEvent.post();
    }

    public final void LJJIJIIJIL() {
        InterfaceC909240Zex livePlayHelperOpt;
        Room room = getRoom();
        if (room != null) {
            SearchFeedViewManager mFeedViewManager = getMFeedViewManager();
            if (mFeedViewManager != null && (livePlayHelperOpt = getLivePlayHelperOpt()) != null) {
                mFeedViewManager.LIZLLL = livePlayHelperOpt;
                mFeedViewManager.LIZ.setVisibility(0);
                mFeedViewManager.LIZIZ().LJJI(livePlayHelperOpt.LJJIIJZLJL());
                mFeedViewManager.LIZIZ().setMLivePlayerView(livePlayHelperOpt.getPlayerView());
                mFeedViewManager.LIZIZ().LJFF(room, true, "", "");
                mFeedViewManager.LIZIZ().LJIILLIIL();
                mFeedViewManager.LIZIZ().LJIIZILJ();
                mFeedViewManager.LIZIZ().LJJII(livePlayHelperOpt.getLivePlayerClient());
                mFeedViewManager.LIZIZ.setVisibility(0);
                SearchLivePreviewMultiLinkWidget searchLivePreviewMultiLinkWidget = (SearchLivePreviewMultiLinkWidget) mFeedViewManager.LJII.getValue();
                searchLivePreviewMultiLinkWidget.getClass();
                if (searchLivePreviewMultiLinkWidget.LIZ()) {
                    String str = searchLivePreviewMultiLinkWidget.b;
                    int iHashCode = searchLivePreviewMultiLinkWidget.hashCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("call bind: roomId = ");
                    sb.append(room.getId());
                    sb.append(", linkMap = ");
                    sb.append(room.linkMap);
                    sb.append(", linkerDetail = ");
                    sb.append(room.linkerDetail);
                    searchLivePreviewMultiLinkWidget.a8(iHashCode, str, StringBuilderCache.release(sb), true);
                    searchLivePreviewMultiLinkWidget.O3();
                    searchLivePreviewMultiLinkWidget.j = livePlayHelperOpt;
                    searchLivePreviewMultiLinkWidget.i = room;
                    InterfaceC311710C3q ktvComponentFeedViewManage = null;
                    searchLivePreviewMultiLinkWidget.k = null;
                    searchLivePreviewMultiLinkWidget.l = true;
                    LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = new LivePreviewMultiLinkLoader(searchLivePreviewMultiLinkWidget, searchLivePreviewMultiLinkWidget);
                    searchLivePreviewMultiLinkWidget.c = livePreviewMultiLinkLoader;
                    livePreviewMultiLinkLoader.LIZ(room, true);
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        ktvComponentFeedViewManage = liveService.getKtvComponentFeedViewManage();
                    }
                    searchLivePreviewMultiLinkWidget.f = ktvComponentFeedViewManage;
                    if (ktvComponentFeedViewManage != null) {
                        InterfaceC904320ZSx interfaceC904320ZSx = searchLivePreviewMultiLinkWidget.e;
                        C670050Q9w c670050Q9w = (C670050Q9w) ktvComponentFeedViewManage;
                        c670050Q9w.LJ = searchLivePreviewMultiLinkWidget;
                        c670050Q9w.LJFF = interfaceC904320ZSx;
                    }
                }
                SearchLivePreviewMultiLinkWidget searchLivePreviewMultiLinkWidget2 = (SearchLivePreviewMultiLinkWidget) mFeedViewManager.LJII.getValue();
                if (searchLivePreviewMultiLinkWidget2.LIZ()) {
                    searchLivePreviewMultiLinkWidget2.g = true;
                    InterfaceC904320ZSx interfaceC904320ZSx2 = searchLivePreviewMultiLinkWidget2.e;
                    if (interfaceC904320ZSx2 != null) {
                        ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx2).LJIJ();
                    }
                }
                mFeedViewManager.LJFF = true;
                livePlayHelperOpt.LJJIIZI(mFeedViewManager);
            }
            this.f9427t = true;
        }
    }

    public final void LJIILIIL() {
        boolean z;
        InterfaceC872300Y3t containerStatusProvider;
        int iLJIIJJI;
        State currentState;
        boolean z2;
        Integer numValueOf;
        String str;
        C0Y11 c0y11;
        PlayerConfig playerConfig;
        ViewParent parent;
        LiveNearbyTVInfo liveNearbyTVInfo;
        LivePlayerView playerView;
        ILivePlayerClient client;
        if (!getAttached()) {
            return;
        }
        InterfaceC872300Y3t containerStatusProvider2 = getContainerStatusProvider();
        if (containerStatusProvider2 != null && containerStatusProvider2.isActive()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || ((containerStatusProvider = getContainerStatusProvider()) != null && !containerStatusProvider.M())) {
            C1181120gjT.LIZLLL("SearchLiveForLynx", "playVideo: container is paused, abort play");
            return;
        }
        Room room = getRoom();
        if (room != null && room.isFinish()) {
            C1181120gjT.LIZLLL("SearchLiveForLynx", "liveRoomStruct is finished.");
            return;
        }
        if (getMLiveStarted()) {
            C1181120gjT.LIZLLL("SearchLiveForLynx", "mLiveStarted is TRUE.");
            return;
        }
        ScrollStateObserver scrollStateObserver = getDataProvider().c;
        if (scrollStateObserver != null) {
            iLJIIJJI = scrollStateObserver.LJIIJJI();
        } else {
            iLJIIJJI = -1;
        }
        InterfaceC883500YeX multiColumnHittingArea = getMultiColumnHittingArea();
        if (!MixAutoPlayExperiment.LIZIZ && MixMultiColumnExperiment.LIZIZ && multiColumnHittingArea != null && !multiColumnHittingArea.LJII().contains(Integer.valueOf(iLJIIJJI))) {
            C1181120gjT.LIZLLL("SearchLiveForLynx", "mix multi colum disable auto play");
            return;
        }
        InterfaceC909240Zex mLivePlayHelper = getMLivePlayHelper();
        FrameLayout frameLayout = null;
        if (mLivePlayHelper != null && (playerView = mLivePlayHelper.getPlayerView()) != null && (client = playerView.getClient()) != null) {
            currentState = client.getCurrentState();
        } else {
            currentState = null;
        }
        if ((currentState instanceof State.Playing) && Intrinsics.areEqual(this.d, getRoom())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.r) {
            if (z2) {
                LJJIJIIJI();
                C1181120gjT.LIZ("SearchLiveCore", "直播共享播放器失败");
            } else {
                LJIILLIIL(false);
                Aweme mAweme = getMAweme();
                C0Y9M dataProvider = getDataProvider();
                Room room2 = getRoom();
                Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
                ItemMobParam itemMobParam = dataProvider.g;
                if (itemMobParam != null) {
                    Task.call(new ACallableS28S0400000_21(mAweme, itemMobParam, room2, dataProvider, 1), MobClickHelper.getExecutorService());
                }
                C1181120gjT.LIZ("SearchLiveCore", "直播共享播放器成功");
            }
        } else {
            LJJIJIIJI();
        }
        Room room3 = getRoom();
        if (room3 != null && (liveNearbyTVInfo = room3.tvInfo) != null && liveNearbyTVInfo.isIdle) {
            return;
        }
        setMLiveStarted(true);
        ItemMobParam itemMobParam2 = getDataProvider().g;
        SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
        searchLivePatchMonitorEvent.LJLJL("request_play");
        if (itemMobParam2 != null) {
            numValueOf = Integer.valueOf(itemMobParam2.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchLivePatchMonitorEvent.LJJLIIJ(numValueOf);
        if (itemMobParam2 != null) {
            str = itemMobParam2.LJII;
        } else {
            str = null;
        }
        searchLivePatchMonitorEvent.LJJIJIIJI(str);
        searchLivePatchMonitorEvent.post();
        Room room4 = getRoom();
        if (room4 != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.processPicoRoom(getRoom(), getContext());
            }
            PlayerConfig.Builder builder = new PlayerConfig.Builder();
            builder.LIZ = this.i;
            LivePlayerScene.LIZ.getClass();
            C0ZP5 clientScene = LivePlayerScene.LIZLLL;
            Intrinsics.checkNotNullParameter(clientScene, "clientScene");
            builder.LIZJ = clientScene;
            if (C00CN.LIZ) {
                builder.setShareFromOthor(false);
            }
            if (this.r) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("直播共享播放器delay: ");
                Lazy lazy = SearchLivePlayerShareDelayIntervalExperiment.LIZ;
                sb.append(((Number) lazy.getValue()).intValue());
                C1181120gjT.LIZ("SearchLiveCore", StringBuilderCache.release(sb));
                long jIntValue = ((Number) lazy.getValue()).intValue();
                builder.LJFF = jIntValue;
                playerConfig = new PlayerConfig(builder.LIZ, builder.LIZIZ, builder.LIZJ, builder.LIZLLL, builder.LJ, jIntValue);
            } else {
                playerConfig = new PlayerConfig(builder.LIZ, builder.LIZIZ, builder.LIZJ, builder.LIZLLL, builder.LJ, builder.LJFF);
            }
            this.g = System.currentTimeMillis();
            C941390aUo.LIZIZ(room4.getId(), "live", room4.isMergeVSRoom());
            ViewParent parent2 = getParent();
            if ((parent2 == null || isLayoutRequested() != parent2.isLayoutRequested()) && (parent = getParent()) != null) {
                parent.requestLayout();
            }
            InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
            if (livePlayHelperOpt != null) {
                FrameLayout frameLayout2 = this.c;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                } else {
                    frameLayout = frameLayout2;
                }
                livePlayHelperOpt.LJJIJIIJIL(playerConfig, room4, frameLayout, new ALambdaS495S0200000_22(this, room4, 79));
            }
            this.d = room4;
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null && (c0y11 = getDataProvider().a) != null) {
            c0y11.IU(mAweme2);
        }
        setKeepScreenOn(true);
        getStatusDelegate().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final void mutePlayer(boolean z) {
        setMute(z);
    }

    private final void setAttached(boolean z) {
        getDataProvider().k = z;
    }

    private final void setMLivePlayHelper(InterfaceC909240Zex interfaceC909240Zex) {
        getDataProvider().h = interfaceC909240Zex;
    }

    private final void setMLiveStarted(boolean z) {
        getDataProvider().j = z;
    }

    private final void setMPaidLivePresenter(IPaidLivePresenter iPaidLivePresenter) {
        getDataProvider().i = iPaidLivePresenter;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final void muteInCurrentPage(boolean z) {
        getMMuteInCurrentPageObserver().LIZ(z);
    }

    public final void setMAweme(Aweme aweme) {
        getDataProvider().f = aweme;
    }

    @Override // X.C0YD3
    public void setParent(InterfaceC873680Y9b interfaceC873680Y9b) {
        getDataProvider().p = interfaceC873680Y9b;
    }

    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIJJ(aweme, new ALambdaS906S0100000_22(this, 351));
    }

    public void LJIJJLI(Function0<? extends Object> realHide) {
        Intrinsics.checkNotNullParameter(realHide, "realHide");
        realHide.invoke();
    }

    public void LJIL(Function0<? extends Object> realPause) {
        Intrinsics.checkNotNullParameter(realPause, "realPause");
        realPause.invoke();
    }

    public void LJJ(Function0<? extends Object> realPlay) {
        Intrinsics.checkNotNullParameter(realPlay, "realPlay");
        realPlay.invoke();
    }

    public void LJJI(Function0<? extends Object> realShow) {
        Intrinsics.checkNotNullParameter(realShow, "realShow");
        realShow.invoke();
    }

    public final void setFitType(int i) {
        if (i >= 0 && i <= 1) {
            this.j = i;
            LJIILJJIL(this.k, this.l);
        }
    }

    public final void setMute(boolean z) {
        this.i = z;
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        if (livePlayHelperOpt != null) {
            livePlayHelperOpt.setMute(this.i);
        }
    }

    public final void LJIILLIIL(boolean z) {
        if (this.f9426m) {
            this.f9426m = false;
            InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
            if (livePlayHelperOpt != null) {
                livePlayHelperOpt.LJJJJZ(z);
            }
            C0Y9R c0y9r = getDataProvider().l;
            if (c0y9r != null) {
                c0y9r.LJJJJZ(z);
            }
        }
    }

    public final void LJJII(ILivePlayerClient iLivePlayerClient) {
        if (getMPaidLivePresenter() == null) {
            LJIJI();
        }
        IPaidLivePresenter mPaidLivePresenter = getMPaidLivePresenter();
        if (mPaidLivePresenter != null) {
            mPaidLivePresenter.LJFF(iLivePlayerClient, Boolean.TRUE);
        }
    }

    public final void LIZ(Function0<? extends InterfaceC909250Zey> listenerProvider) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
        InterfaceC909250Zey interfaceC909250ZeyInvoke = listenerProvider.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" addLiveStatusListener : ");
        if (interfaceC909250ZeyInvoke != null) {
            numValueOf = Integer.valueOf(interfaceC909250ZeyInvoke.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        SearchLiveStatusListenerDelegate statusDelegate = getStatusDelegate();
        if (interfaceC909250ZeyInvoke == null) {
            return;
        }
        statusDelegate.getClass();
        statusDelegate.LIZLLL().add(interfaceC909250ZeyInvoke);
    }

    public final void LJJIII(IRoom iRoom) {
        Room room;
        InterfaceC909240Zex mLivePlayHelper;
        FrameLayout frameLayout = null;
        if ((iRoom instanceof Room) && (room = (Room) iRoom) != null && (mLivePlayHelper = getMLivePlayHelper()) != null) {
            LivePlayerScene.LIZ.getClass();
            C0ZP5 c0zp5 = LivePlayerScene.LIZJ;
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
            } else {
                frameLayout = frameLayout2;
            }
            mLivePlayHelper.LJJIIZ(false, c0zp5, room, frameLayout, "paid_live_refresh_stream", new ALambdaS906S0100000_22(this, 352));
        }
    }

    public final void LJJIJ(boolean z) {
        C0Y9R c0y9r;
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        boolean z2 = false;
        if (livePlayHelperOpt != null && livePlayHelperOpt.showCover()) {
            z2 = true;
        }
        boolean z3 = this.f9426m | z2;
        this.f9426m = z3;
        if (z3 && (c0y9r = getDataProvider().l) != null) {
            c0y9r.LJJJJLL(z);
        }
    }

    @Subscribe
    public final void onEvent(C909320Zf5 event) {
        Room room;
        InterfaceC909240Zex mLivePlayHelper;
        LivePlayerView playerView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.r && (room = getRoom()) != null && event.LIZ == room.getRoomId() && (mLivePlayHelper = getMLivePlayHelper()) != null && (playerView = mLivePlayHelper.getPlayerView()) != null) {
            playerView.resumePlay(null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.l.SearchLiveCore", "com_ss_android_ugc_aweme_discover_mixfeed_player_live_SearchLiveCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(Aweme aweme) {
        InterfaceC909280Zf1 interfaceC909280Zf1;
        releaseMedia();
        this.f9426m = true;
        setMAweme(aweme);
        setTag(aweme);
        getStatusDelegate().onBind();
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(getMAweme())));
        SearchFeedViewManager mFeedViewManager = getMFeedViewManager();
        if (mFeedViewManager != null) {
            InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
            getRoom();
            getStatusDelegate();
            getDataProvider();
            mFeedViewManager.LIZLLL = livePlayHelperOpt;
            if ((livePlayHelperOpt instanceof InterfaceC909280Zf1) && (interfaceC909280Zf1 = (InterfaceC909280Zf1) livePlayHelperOpt) != null) {
                interfaceC909280Zf1.LJ();
            }
        }
        LJIJI();
    }

    public final void LJJIFFI(String str) {
        InterfaceC909280Zf1 interfaceC909280Zf1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (getContext() instanceof LynxContext) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.lynx.tasm.behavior.LynxContext");
            context = ((ContextWrapper) context2).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        SearchFeedViewManager mFeedViewManager = getMFeedViewManager();
        if (mFeedViewManager != null) {
            InterfaceC909240Zex interfaceC909240Zex = mFeedViewManager.LIZLLL;
            if ((interfaceC909240Zex instanceof InterfaceC909280Zf1) && (interfaceC909280Zf1 = (InterfaceC909280Zf1) interfaceC909240Zex) != null) {
                interfaceC909280Zf1.LIZLLL();
            }
            IPaidLivePresenter iPaidLivePresenter = mFeedViewManager.LJ;
            if (iPaidLivePresenter != null) {
                iPaidLivePresenter.LJIIJ(context, str, Boolean.FALSE, null, true);
            }
        }
    }

    public final void LJJIIJ(LifecycleOwner lifecycleOwner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LJJIIZI();
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        if (livePlayHelperOpt != null && (playerView = livePlayHelperOpt.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getStartPullStream().observe(lifecycleOwner, new C513720JyZ(new ALambdaS495S0200000_22(eventHub, lifecycleOwner, 80)));
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 47));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 48));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 49));
            eventHub.getPlayPrepared().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 50));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS159S0100000_21(this, 192));
            eventHub.getPlaying().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 51));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 52));
            Room room = getRoom();
            if (room != null && room.isOfficialChannelRoom) {
                eventHub.getSeiUpdate().observe(lifecycleOwner, new AObjectS159S0100000_21(this, 193));
            }
        }
    }

    public void LJIJJ(Aweme aweme, Function1<? super Aweme, ? extends Object> realBind) {
        Intrinsics.checkNotNullParameter(realBind, "realBind");
        realBind.invoke(aweme);
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final <T extends IMessage> T LJ(String messageMethod, String str) {
        T t2;
        IWRDSMessageManager iWRDSMessageManager;
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        IMessageManager iMessageManager = this.u;
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            t2 = (T) iWRDSMessageManager.getNewestWRDSMessage(messageMethod, str);
        } else {
            t2 = null;
        }
        if (t2 instanceof IMessage) {
            return t2;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(method, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.u;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(method, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        IWRDSManager iWRDSManager;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        OnRoomDataSyncListener dataSyncListener = listener.getDataSyncListener();
        if (dataSyncListener != null) {
            IMessageManager iMessageManager = this.u;
            if ((iMessageManager instanceof IWRDSManager) && (iWRDSManager = (IWRDSManager) iMessageManager) != null) {
                iWRDSManager.removeDataSyncListener(dataSyncListener);
            }
        }
    }

    public final void LJIILJJIL(int i, int i2) {
        ViewParent parent;
        LivePlayerView playerView;
        View selfView;
        LivePlayerView playerView2;
        IRenderView renderView;
        LivePlayerView playerView3;
        IRenderView renderView2;
        View selfView2;
        InterfaceC909240Zex livePlayHelperOpt = getLivePlayHelperOpt();
        FrameLayout frameLayout = null;
        if (livePlayHelperOpt != null && (playerView3 = livePlayHelperOpt.getPlayerView()) != null && (renderView2 = playerView3.getRenderView()) != null && (selfView2 = renderView2.getSelfView()) != null) {
            parent = selfView2.getParent();
        } else {
            parent = null;
        }
        InterfaceC909240Zex livePlayHelperOpt2 = getLivePlayHelperOpt();
        if (livePlayHelperOpt2 != null) {
            playerView = livePlayHelperOpt2.getPlayerView();
        } else {
            playerView = null;
        }
        if (!Intrinsics.areEqual(parent, playerView)) {
            return;
        }
        this.k = i;
        this.l = i2;
        InterfaceC909240Zex livePlayHelperOpt3 = getLivePlayHelperOpt();
        if (livePlayHelperOpt3 != null && (playerView2 = livePlayHelperOpt3.getPlayerView()) != null && (renderView = playerView2.getRenderView()) != null) {
            selfView = renderView.getSelfView();
        } else {
            selfView = null;
        }
        if ((selfView instanceof TextureView) && selfView != null) {
            if (getContext() instanceof LynxContext) {
                if (i > 0 && i2 > 0) {
                    FrameLayout frameLayout2 = this.c;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                        frameLayout2 = null;
                    }
                    int width = frameLayout2.getWidth();
                    FrameLayout frameLayout3 = this.c;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                    } else {
                        frameLayout = frameLayout3;
                    }
                    int height = frameLayout.getHeight();
                    if (width > 0 && height > 0) {
                        float f = i2 / i;
                        float f2 = height;
                        float f3 = width;
                        float f4 = f2 / f3;
                        if (selfView.getLayoutParams() != null) {
                            ViewGroup.LayoutParams layoutParams = selfView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            if (this.j == 0) {
                                if (f4 >= f) {
                                    layoutParams2.height = height;
                                    layoutParams2.width = (int) (f2 / f);
                                } else {
                                    layoutParams2.width = width;
                                    layoutParams2.height = (int) (f3 * f);
                                }
                            } else if (f4 >= f) {
                                layoutParams2.width = width;
                                layoutParams2.height = (int) (f3 * f);
                            } else {
                                layoutParams2.height = height;
                                layoutParams2.width = (int) (f2 / f);
                            }
                            layoutParams2.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(selfView, layoutParams2);
                        }
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLiveVideoSizeChanged: textureView: ");
                sb.append(selfView.hashCode());
                sb.append("; width: ");
                sb.append(i);
                sb.append("; height: ");
                sb.append(i2);
                StringBuilderCache.release(sb);
                if (i > 0 && i2 > 0) {
                    FrameLayout frameLayout4 = this.c;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                        frameLayout4 = null;
                    }
                    int width2 = frameLayout4.getWidth();
                    FrameLayout frameLayout5 = this.c;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLiveStreamContainer");
                    } else {
                        frameLayout = frameLayout5;
                    }
                    int height2 = frameLayout.getHeight();
                    if (width2 > 0 && height2 > 0) {
                        float f5 = height2;
                        float f6 = f5 / width2;
                        if (this.j == 0) {
                            C878690YSi.LIZJ(selfView, width2, height2, i, i2);
                        } else if (selfView.getLayoutParams() != null) {
                            ViewGroup.LayoutParams layoutParams3 = selfView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                            float f7 = i2 / i;
                            if (f7 >= f6) {
                                layoutParams4.width = (int) (f5 / f7);
                                layoutParams4.height = height2;
                            } else {
                                layoutParams4.width = width2;
                                layoutParams4.height = height2;
                            }
                            layoutParams4.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(selfView, layoutParams4);
                        }
                    }
                }
            }
            List<InterfaceC909250Zey> listLIZLLL = getStatusDelegate().LIZLLL();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                ((InterfaceC909250Zey) it.next()).LIZIZ();
                arrayList.add(Unit.INSTANCE);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addWRDSListener(IPreviewSyncDataType type, final OnWRDSDataUpdateListener listener, boolean z) {
        IWRDSManager iWRDSManager;
        RoomDataSync dataSync;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.u;
        if (iMessageManager instanceof IWRDSManager) {
            iWRDSManager = (IWRDSManager) iMessageManager;
        } else {
            iWRDSManager = null;
        }
        if (z && iWRDSManager != null && (dataSync = iWRDSManager.getDataSync(type.getSyncKey())) != null) {
            listener.LIZLLL(dataSync.getDecodeValue(), type.getSyncKey());
        }
        listener.setDataSyncListener(new OnRoomDataSyncListener() { // from class: X.0Zev
            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onClear() {
            }

            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onRoomDataSync(RoomDataSync roomDataSync) {
                Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                listener.LIZLLL(roomDataSync.getDecodeValue(), roomDataSync.getKey());
            }
        });
        if (iWRDSManager != null) {
            String syncKey = type.getSyncKey();
            OnRoomDataSyncListener dataSyncListener = listener.getDataSyncListener();
            Intrinsics.checkNotNull(dataSyncListener);
            iWRDSManager.addDataSyncListener(syncKey, dataSyncListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Zf0] */
    public SearchLiveCore(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getBooleanValue(true, "search_live_core_lazy_init_opt", 31744, false)) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(258));
        this.f = 5000L;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(729));
        this.f9426m = true;
        this.n = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 645));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 366));
        this.r = ((Boolean) SearchLivePlayerShareExperiment.LIZ.getValue()).booleanValue();
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(82));
        this.v = C909290Zf2.a;
        this.w = new C07V1() { // from class: X.0Zf0
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.u;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.u;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.u;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.u;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        getStatusDelegate().onIdle();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.setGyroInitialStatus(VRGyroStatusExperiment.INSTANCE.getVrGyroStatus());
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        addView(frameLayout);
        if (!z) {
            InterfaceC909240Zex interfaceC909240ZexLJZI = LiveOuterService.LLLLLLIL().LJZI(null);
            Intrinsics.checkNotNullExpressionValue(interfaceC909240ZexLJZI, "generateLivePlayHelper(...)");
            setMLivePlayHelper(interfaceC909240ZexLJZI);
        }
        setMLiveStarted(false);
        getStatusDelegate().onInit();
    }
}
