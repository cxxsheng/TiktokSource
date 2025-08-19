package com.ss.android.ugc.aweme.discover.mixfeed.player.live;

import X.C0Y11;
import X.C0YB7;
import X.C0YBE;
import X.C0YBO;
import X.C10838045p;
import X.C1176270gbe;
import X.C1184410gom;
import X.C860360XiJ;
import X.C874000YAh;
import X.C875950YHu;
import X.C921650Zyy;
import X.C922760a0l;
import X.InterfaceC1992507kW;
import X.InterfaceC871950Y2k;
import X.InterfaceC872300Y3t;
import X.InterfaceC872580Y4v;
import X.InterfaceC873680Y9b;
import X.InterfaceC909240Zex;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationV2MobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchLiveDurationMobEvent;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveCoreOld implements InterfaceC873680Y9b {
    public boolean A;
    public long B;
    public long C;
    public Room D;
    public long E;
    public View a;
    public View b;
    public InterfaceC872300Y3t c;
    public C0Y11 d;
    public a0 e;
    public ScrollStateObserver f;
    public InterfaceC871950Y2k g;
    public C0YBO h;
    public Aweme i;
    public String j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9428m;
    public IMessageManager n;
    public RelativeLayout p;
    public VSWatermark q;
    public C922760a0l r;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC909240Zex f9429t;
    public IPaidLivePresenter u;
    public InterfaceC872580Y4v w;
    public C0YB7 x;
    public FrameLayout y;
    public boolean l = true;
    public final C0YBE o = C0YBE.a;
    public final String s = "general_search";
    public int v = -1;
    public long z = -1;
    public final long F = 5000;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(259));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(260));

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        LJIIJ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        LJIIJ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        LIZLLL();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LIZLLL();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC909240Zex interfaceC909240Zex = this.f9429t;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.destroy();
        }
        LJFF();
        LJ();
    }

    public final void LJFF() {
        ViewGroup viewGroup;
        RelativeLayout relativeLayout = this.p;
        if (relativeLayout == null) {
            return;
        }
        ViewParent parent = relativeLayout.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.p);
        }
        this.p = null;
        this.r = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r3 = this;
            X.0Zex r0 = r3.f9429t
            r2 = 0
            if (r0 == 0) goto L1b
            boolean r0 = r0.showCover()
            r1 = 1
            if (r0 != r1) goto L1b
        Lc:
            boolean r0 = r3.l
            r0 = r0 | r1
            r3.l = r0
            if (r0 == 0) goto L1a
            android.view.View r0 = r3.b
            if (r0 == 0) goto L1a
            r0.setVisibility(r2)
        L1a:
            return
        L1b:
            r1 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld.LJII():void");
    }

    public final void LJ() {
        IMessageManager iMessageManager = this.n;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ROOM_STATS.getWsMethod(), this.o);
            IMessageManager iMessageManager2 = this.n;
            if (iMessageManager2 != null) {
                iMessageManager2.stopMessage(false);
            }
            IMessageManager iMessageManager3 = this.n;
            if (iMessageManager3 != null) {
                iMessageManager3.release();
            }
        }
        this.n = null;
    }

    public final void LJI() {
        View view;
        if (this.y != null && (view = this.a) != null && view.getContext() != null) {
            FrameLayout frameLayout = this.y;
            Intrinsics.checkNotNull(frameLayout);
            ViewOutlineProvider outlineProvider = frameLayout.getOutlineProvider();
            if (outlineProvider == null || !(outlineProvider instanceof C10838045p)) {
                this.G.getValue();
            }
            FrameLayout frameLayout2 = this.y;
            Intrinsics.checkNotNull(frameLayout2);
            frameLayout2.setClipToOutline(true);
        }
    }

    public final void LIZLLL() {
        String userDisplayName;
        InterfaceC872300Y3t interfaceC872300Y3t;
        LiveNearbyTVInfo liveNearbyTVInfo;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayLive: ");
        Aweme aweme = this.i;
        if (aweme == null || (author = aweme.getAuthor()) == null || (userDisplayName = author.getUserDisplayName()) == null) {
            userDisplayName = "null";
        }
        sb.append(userDisplayName);
        StringBuilderCache.release(sb);
        if (this.k && (interfaceC872300Y3t = this.c) != null && interfaceC872300Y3t.isActive()) {
            InterfaceC872300Y3t interfaceC872300Y3t2 = this.c;
            if (interfaceC872300Y3t2 != null && !interfaceC872300Y3t2.M()) {
                return;
            }
            if (!this.A) {
                LJII();
            }
            Room room = this.D;
            if (room != null && room.isFinish()) {
                return;
            }
            if (this.A) {
                Room room2 = this.D;
                if ((room2 != null && room2.liveTypeAudio) || !this.f9428m) {
                    return;
                }
                LIZJ(false);
                return;
            }
            Room room3 = this.D;
            if (room3 != null && (liveNearbyTVInfo = room3.tvInfo) != null && liveNearbyTVInfo.isIdle) {
                LJII();
                return;
            }
            LJI();
            this.A = true;
            Room room4 = this.D;
            if (room4 != null) {
                this.z = System.currentTimeMillis();
                InterfaceC909240Zex interfaceC909240Zex = this.f9429t;
                if (interfaceC909240Zex != null) {
                    FrameLayout frameLayout = this.y;
                    LivePlayerScene.LIZ.getClass();
                    interfaceC909240Zex.LJJIJ(false, room4, frameLayout, LivePlayerScene.LIZLLL, new ALambdaS494S0200000_21(this, room4, 22));
                }
            }
            C0Y11 c0y11 = this.d;
            if (c0y11 != null) {
                Intrinsics.checkNotNull(c0y11);
                c0y11.IU(this.i);
            }
            InterfaceC872580Y4v interfaceC872580Y4v = this.w;
            if (interfaceC872580Y4v == null) {
                return;
            }
            interfaceC872580Y4v.LIZ();
        }
    }

    public final void LJIIJ() {
        Integer numValueOf;
        Integer numValueOf2;
        Aweme aweme;
        Integer numValueOf3;
        C875950YHu scene;
        this.f9428m = false;
        Room room = this.D;
        if (room != null && room.isFinish()) {
            return;
        }
        InterfaceC872580Y4v interfaceC872580Y4v = this.w;
        if (interfaceC872580Y4v != null && (scene = interfaceC872580Y4v.setScene("pause")) != null) {
            scene.LIZJ();
            scene.LIZLLL();
        }
        Room roomLIZ = null;
        if (this.A && this.B > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = this.s;
            View view = this.a;
            Intrinsics.checkNotNull(view);
            ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(view);
            if (C860360XiJ.LIZ && (aweme = this.i) != null) {
                Intrinsics.checkNotNull(aweme);
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZIZ = "live_cell";
                liveLogParamLJFF.LIZJ("anchor_id", LIZ(this.D));
                liveLogParamLJFF.LIZJ("room_id", LIZIZ(this.D));
                liveLogParamLJFF.LIZJ("search_keyword", itemMobParamLIZ.LJFF);
                liveLogParamLJFF.LIZJ("account_type", "click");
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("request_id", C1176270gbe.LIZLLL());
                liveLogParamLJFF.LIZIZ(Long.valueOf(jCurrentTimeMillis - this.B), "duration");
                Aweme aweme2 = this.i;
                if (aweme2 != null) {
                    numValueOf3 = Integer.valueOf(aweme2.getAwemePosition());
                } else {
                    numValueOf3 = null;
                }
                liveLogParamLJFF.LIZ(numValueOf3, "order");
                liveLogParamLJFF.LIZJ("watch_paidlive_status", C874000YAh.LIZLLL(this.u));
                liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.i));
                liveLogParamLJFF.LIZLLL(itemMobParamLIZ.LJJIIJZLJL);
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_live_window_duration_v2", liveLogParamLJFF);
            } else {
                LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent = new LivesdkLiveWindowDurationV2MobEvent();
                livesdkLiveWindowDurationV2MobEvent.LJLJLJ(str);
                livesdkLiveWindowDurationV2MobEvent.LJJJLZIJ("live_cell");
                livesdkLiveWindowDurationV2MobEvent.LJJJJIZL(LIZ(this.D));
                livesdkLiveWindowDurationV2MobEvent.LJLJLLL(LIZIZ(this.D));
                livesdkLiveWindowDurationV2MobEvent.LJJZ(itemMobParamLIZ.LJFF);
                livesdkLiveWindowDurationV2MobEvent.LJLJL();
                livesdkLiveWindowDurationV2MobEvent.LJJJI(C1176270gbe.LIZLLL());
                livesdkLiveWindowDurationV2MobEvent.LJJJLIIL(jCurrentTimeMillis - this.B);
                livesdkLiveWindowDurationV2MobEvent.LJLL(this.D);
                Aweme aweme3 = this.i;
                if (aweme3 != null) {
                    numValueOf2 = Integer.valueOf(aweme3.getAwemePosition());
                } else {
                    numValueOf2 = null;
                }
                livesdkLiveWindowDurationV2MobEvent.LJJLIIIJLJLI(numValueOf2);
                livesdkLiveWindowDurationV2MobEvent.LJLJJLL(C874000YAh.LIZLLL(this.u));
                livesdkLiveWindowDurationV2MobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.i));
                livesdkLiveWindowDurationV2MobEvent.appendExtraParams(itemMobParamLIZ.LJJIIJZLJL);
                livesdkLiveWindowDurationV2MobEvent.getClass();
                livesdkLiveWindowDurationV2MobEvent.LJ("action_type", "click", InterfaceC1992507kW.LIZ);
                livesdkLiveWindowDurationV2MobEvent.post();
            }
            final Room room2 = this.D;
            final long j = jCurrentTimeMillis - this.B;
            View view2 = this.a;
            Intrinsics.checkNotNull(view2);
            final ItemMobParam itemMobParamLIZ2 = C1184410gom.LIZ(view2);
            Task.call(new Callable() { // from class: X.0Y8D
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String groupId;
                    SearchLiveDurationMobEvent searchLiveDurationMobEvent = new SearchLiveDurationMobEvent(this.a.i, itemMobParamLIZ2);
                    searchLiveDurationMobEvent.LJJJLZIJ(itemMobParamLIZ2.LJIIIIZZ);
                    searchLiveDurationMobEvent.LJJIJIIJI(itemMobParamLIZ2.LJII);
                    searchLiveDurationMobEvent.LJJLL(itemMobParamLIZ2.LJIIL);
                    searchLiveDurationMobEvent.LJJZ(itemMobParamLIZ2.LJFF);
                    searchLiveDurationMobEvent.LJLIIIL(itemMobParamLIZ2.LIZLLL);
                    searchLiveDurationMobEvent.LJJLIIIJL(itemMobParamLIZ2.LJIILLIIL);
                    searchLiveDurationMobEvent.LJJLIIIJ(itemMobParamLIZ2.LJIILJJIL);
                    SearchLiveCoreOld searchLiveCoreOld = this.a;
                    Room room3 = room2;
                    searchLiveCoreOld.getClass();
                    searchLiveDurationMobEvent.LJJJJIZL(SearchLiveCoreOld.LIZ(room3));
                    SearchLiveCoreOld searchLiveCoreOld2 = this.a;
                    Room room4 = room2;
                    searchLiveCoreOld2.getClass();
                    searchLiveDurationMobEvent.LJJLIIIJJIZ(SearchLiveCoreOld.LIZIZ(room4));
                    searchLiveDurationMobEvent.LJLI(String.valueOf(this.a.j));
                    searchLiveDurationMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLIZ2.LJIIZILJ));
                    searchLiveDurationMobEvent.LJJJLIIL(j);
                    Aweme aweme4 = this.a.i;
                    if (aweme4 != null) {
                        groupId = aweme4.getGroupId();
                    } else {
                        groupId = null;
                    }
                    searchLiveDurationMobEvent.LJ("list_item_id", String.valueOf(groupId), InterfaceC1992507kW.LIZ);
                    searchLiveDurationMobEvent.appendExtraParams(itemMobParamLIZ2.LJJIIJZLJL);
                    searchLiveDurationMobEvent.post();
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
            LJII();
        }
        if (this.C > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str2 = this.s;
            View view3 = this.a;
            Intrinsics.checkNotNull(view3);
            ItemMobParam itemMobParamLIZ3 = C1184410gom.LIZ(view3);
            LivesdkLiveWindowDurationMobEvent livesdkLiveWindowDurationMobEvent = new LivesdkLiveWindowDurationMobEvent();
            livesdkLiveWindowDurationMobEvent.LJLJLJ(str2);
            livesdkLiveWindowDurationMobEvent.LJJJLZIJ("live_cell");
            livesdkLiveWindowDurationMobEvent.LJJJJIZL(LIZ(this.D));
            livesdkLiveWindowDurationMobEvent.LJLJLLL(LIZIZ(this.D));
            livesdkLiveWindowDurationMobEvent.LJLJL();
            livesdkLiveWindowDurationMobEvent.LJJJI(C1176270gbe.LIZLLL());
            livesdkLiveWindowDurationMobEvent.LJJJLIIL(jCurrentTimeMillis2 - this.C);
            Aweme aweme4 = this.i;
            if (aweme4 != null) {
                numValueOf = Integer.valueOf(aweme4.getAwemePosition());
            } else {
                numValueOf = null;
            }
            livesdkLiveWindowDurationMobEvent.LJJLIIIJLJLI(numValueOf);
            Aweme aweme5 = this.i;
            if (aweme5 != null) {
                roomLIZ = AwemeUtilsKt.LIZ(aweme5);
            }
            livesdkLiveWindowDurationMobEvent.LJLL(roomLIZ);
            livesdkLiveWindowDurationMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.u));
            livesdkLiveWindowDurationMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.i));
            livesdkLiveWindowDurationMobEvent.appendExtraParams(itemMobParamLIZ3.LJJIIJZLJL);
            livesdkLiveWindowDurationMobEvent.post();
        }
        this.B = 0L;
        IPaidLivePresenter iPaidLivePresenter = this.u;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        this.A = false;
        IMessageManager iMessageManager = this.n;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        InterfaceC909240Zex interfaceC909240Zex = this.f9429t;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r1) {
        /*
            if (r1 == 0) goto L17
            java.lang.String r0 = r1.getOwnerUserIdString()
            if (r0 != 0) goto L12
            com.bytedance.android.live.base.model.user.User r0 = r1.getOwner()
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.getIdString()
        L12:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L17:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.lang.String");
    }

    public static String LIZIZ(Room room) {
        Long lValueOf;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final void LIZJ(boolean z) {
        if (this.l) {
            this.l = false;
            InterfaceC909240Zex interfaceC909240Zex = this.f9429t;
            if (interfaceC909240Zex != null) {
                interfaceC909240Zex.LJJJJZ(z);
            }
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }
}
