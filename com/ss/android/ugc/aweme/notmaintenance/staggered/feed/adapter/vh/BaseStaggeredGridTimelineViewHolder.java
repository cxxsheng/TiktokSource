package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh;

import X.AbstractC874350YBq;
import X.C883750Yew;
import X.C926340a6X;
import X.C930110aCc;
import X.InterfaceC909240Zex;
import X.RunnableC926360a6Z;
import Y.AObjectS157S0100000_19;
import Y.AObjectS160S0100000_22;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class BaseStaggeredGridTimelineViewHolder extends AbstractC874350YBq {
    public final WeakHandler A;
    public final C926340a6X B;
    public final String i;
    public final int j;
    public final C883750Yew k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f11455m;
    public InterfaceC909240Zex n;
    public final RunnableC926360a6Z o;
    public final FrameLayout p;
    public long q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f11456t;
    public boolean u;
    public boolean v;
    public final InteractFeedViewManager w;
    public Room x;
    public boolean y;
    public final WeakHandler.IHandler z;

    public abstract void A2();

    public abstract void H2();

    public final boolean C2() {
        Room room;
        Room room2 = this.x;
        if (room2 == null || !room2.isLiveTypeAudio() || (room = this.x) == null || !room.withLinkMic) {
            return false;
        }
        return true;
    }

    private final void G2() {
        Room room;
        FrameLayout frameLayout = this.p;
        if (frameLayout != null && (room = this.x) != null && room.tvInfo != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C930110aCc.LIZ(this.h);
            }
            FrameLayout frameLayout2 = this.p;
            if (frameLayout2 != null) {
                frameLayout2.requestLayout();
            }
        }
    }

    public final void D2() {
        LiveNearbyTVInfo liveNearbyTVInfo;
        this.y = true;
        this.u = false;
        if (this.r) {
            return;
        }
        Room room = this.x;
        if (room != null && (liveNearbyTVInfo = room.tvInfo) != null && liveNearbyTVInfo.isIdle) {
            return;
        }
        G2();
        this.r = true;
        Room room2 = this.x;
        if (room2 != null) {
            this.q = System.currentTimeMillis();
            InterfaceC909240Zex interfaceC909240Zex = this.n;
            if (interfaceC909240Zex != null) {
                FrameLayout frameLayout = this.p;
                LivePlayerScene.LIZ.getClass();
                interfaceC909240Zex.LJJIJ(true, room2, frameLayout, LivePlayerScene.LJ, new ALambdaS906S0100000_22(this, 632));
            }
            this.w.LJFF(room2, true, "", "");
        }
    }

    public static String x2(Room room) {
        if (room == null || !room.withLinkMic || (!room.isLiveTypeAudio() && room.getLinkMicLayout() != 16)) {
            return "";
        }
        return "chat_room";
    }

    public final String z2(Room room) {
        if (room == null) {
            return "";
        }
        if (room.roomLayout == 1) {
            return "game";
        }
        if (room.isLiveTypeAudio()) {
            return "voice_type";
        }
        if (room.isOfficialType) {
            return "thirdparty";
        }
        return "vedio_live";
    }

    public void F2(LifecycleOwner owner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        Intrinsics.checkNotNullParameter(owner, "owner");
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getVideoSizeChanged().observe(owner, new AObjectS160S0100000_22(this, 248));
            eventHub.getSeiUpdate().observe(owner, new AObjectS157S0100000_19(this, 76));
            eventHub.getFirstFrame().observe(owner, new AObjectS157S0100000_19(this, 77));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0a6X] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0a6Z] */
    public BaseStaggeredGridTimelineViewHolder(String str, int i, final View itemView, C883750Yew c883750Yew) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = str;
        this.j = i;
        this.k = c883750Yew;
        this.l = new Rect();
        this.f11455m = new int[2];
        this.q = -1L;
        this.v = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i0u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = new InteractFeedViewManager(1, null, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.y = true;
        LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_feed_support_ktv_room", Boolean.FALSE);
        this.z = new WeakHandler.IHandler() { // from class: X.0Zf6
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                Integer numValueOf;
                InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL;
                LivePlayerView playerView = null;
                if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
                    if (numValueOf.intValue() == 65281) {
                        this.a.D2();
                        return;
                    }
                    if (numValueOf.intValue() == 65282) {
                        this.a.H2();
                        return;
                    }
                    if (numValueOf.intValue() != 65283) {
                        return;
                    }
                    this.a.n = LiveOuterService.LLLLLLIL().LJZI(this.a.o);
                    BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.a;
                    InteractFeedViewManager interactFeedViewManager = baseStaggeredGridTimelineViewHolder.w;
                    InterfaceC909240Zex interfaceC909240Zex = baseStaggeredGridTimelineViewHolder.n;
                    if (interfaceC909240Zex != null) {
                        interfaceC669630Q8gLJJIIJZLJL = interfaceC909240Zex.LJJIIJZLJL();
                    } else {
                        interfaceC669630Q8gLJJIIJZLJL = null;
                    }
                    interactFeedViewManager.LJJI(interfaceC669630Q8gLJJIIJZLJL);
                    BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder2 = this.a;
                    InteractFeedViewManager interactFeedViewManager2 = baseStaggeredGridTimelineViewHolder2.w;
                    InterfaceC909240Zex interfaceC909240Zex2 = baseStaggeredGridTimelineViewHolder2.n;
                    if (interfaceC909240Zex2 != null) {
                        playerView = interfaceC909240Zex2.getPlayerView();
                    }
                    interactFeedViewManager2.setMLivePlayerView(playerView);
                }
            }
        };
        WeakHandler weakHandler = new WeakHandler(this.z);
        QmiHandler.setName2(weakHandler, "BaseStaggeredGridTimelineViewHolder_<init>_mHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.A = weakHandler2;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.0a6Y
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.a;
                C883750Yew c883750Yew2 = baseStaggeredGridTimelineViewHolder.k;
                if (c883750Yew2 != null) {
                    C926340a6X c926340a6X = baseStaggeredGridTimelineViewHolder.B;
                    if (c926340a6X != null) {
                        c926340a6X.LJIIIZ();
                    }
                    c883750Yew2.LIZIZ.add(c926340a6X);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.a;
                C883750Yew c883750Yew2 = baseStaggeredGridTimelineViewHolder.k;
                if (c883750Yew2 != null) {
                    C926340a6X c926340a6X = baseStaggeredGridTimelineViewHolder.B;
                    if (c926340a6X != null) {
                        if (c926340a6X.a == 16) {
                            c926340a6X.LJIJ();
                        }
                        c926340a6X.LJIIIZ();
                    }
                    c883750Yew2.LIZIZ.remove(c926340a6X);
                }
            }
        };
        this.B = new ScrollStateObserver() { // from class: X.0a6X
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final boolean LIZ() {
                Boolean boolValueOf;
                Aweme aweme = (Aweme) this.j.a;
                if (aweme != null) {
                    boolValueOf = Boolean.valueOf(aweme.isLive());
                } else {
                    boolValueOf = null;
                }
                Intrinsics.checkNotNull(boolValueOf);
                return boolValueOf.booleanValue();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                User author;
                Aweme aweme = (Aweme) this.j.a;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    return UserNameUtils.LIZIZ(author, "");
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, this.j.f11455m);
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.j;
                Rect rect = baseStaggeredGridTimelineViewHolder.l;
                int[] iArr = baseStaggeredGridTimelineViewHolder.f11455m;
                int i2 = iArr[0];
                rect.set(i2, iArr[1], itemView.getWidth() + i2, this.j.f11455m[1] + itemView.getHeight());
                return this.j.l;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                String idStr;
                Long lValueOf;
                Set<Map.Entry> setEntrySet;
                com.bytedance.android.live.base.model.user.User owner;
                String liveReaSon;
                String idStr2;
                Long lValueOf2;
                String str2;
                String str3;
                Set<Map.Entry> setEntrySet2;
                com.bytedance.android.live.base.model.user.User owner2;
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.j;
                if (baseStaggeredGridTimelineViewHolder.r && baseStaggeredGridTimelineViewHolder.s > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str4 = baseStaggeredGridTimelineViewHolder.i;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("order", ((Aweme) baseStaggeredGridTimelineViewHolder.a).getAwemePosition());
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
                    eventMapBuilderNewBuilder.appendParam("request_id", C16EO.LJJIIZ(baseStaggeredGridTimelineViewHolder.j, (Aweme) baseStaggeredGridTimelineViewHolder.a));
                    eventMapBuilderNewBuilder.appendParam("action_type", "click");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
                    Aweme aweme = (Aweme) baseStaggeredGridTimelineViewHolder.a;
                    if (aweme != null) {
                        liveReaSon = aweme.getLiveReaSon();
                    } else {
                        liveReaSon = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("live_reason", liveReaSon);
                    Room room = baseStaggeredGridTimelineViewHolder.x;
                    if (room != null && (owner2 = room.getOwner()) != null) {
                        idStr2 = owner2.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("anchor_id", idStr2);
                    Room room2 = baseStaggeredGridTimelineViewHolder.x;
                    if (room2 != null) {
                        lValueOf2 = Long.valueOf(room2.getId());
                    } else {
                        lValueOf2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", lValueOf2);
                    Map<String, String> mapLIZJ = C930890aDs.LIZJ(baseStaggeredGridTimelineViewHolder.x, (Aweme) baseStaggeredGridTimelineViewHolder.a);
                    if (mapLIZJ != null && (setEntrySet2 = ((HashMap) mapLIZJ).entrySet()) != null) {
                        for (Map.Entry entry : setEntrySet2) {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    Room room3 = baseStaggeredGridTimelineViewHolder.x;
                    if (room3 != null) {
                        str2 = room3.itemExplicitInfo;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        Room room4 = baseStaggeredGridTimelineViewHolder.x;
                        Intrinsics.checkNotNull(room4);
                        str3 = room4.itemExplicitInfo;
                    } else {
                        str3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("live_recommend_info", str3);
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - baseStaggeredGridTimelineViewHolder.s);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("livesdk_live_window_duration_v2", mapBuilder);
                }
                if (baseStaggeredGridTimelineViewHolder.f11456t > 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String str5 = baseStaggeredGridTimelineViewHolder.i;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("order", ((Aweme) baseStaggeredGridTimelineViewHolder.a).getAwemePosition());
                    eventMapBuilderNewBuilder2.appendParam("enter_from_merge", str5);
                    eventMapBuilderNewBuilder2.appendParam("action_type", "click");
                    eventMapBuilderNewBuilder2.appendParam("enter_method", "live_cover");
                    eventMapBuilderNewBuilder2.appendParam("request_id", C16EO.LJJIIZ(baseStaggeredGridTimelineViewHolder.j, (Aweme) baseStaggeredGridTimelineViewHolder.a));
                    Room room5 = baseStaggeredGridTimelineViewHolder.x;
                    if (room5 != null && (owner = room5.getOwner()) != null) {
                        idStr = owner.getIdStr();
                    } else {
                        idStr = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("anchor_id", idStr);
                    Room room6 = baseStaggeredGridTimelineViewHolder.x;
                    if (room6 != null) {
                        lValueOf = Long.valueOf(room6.getId());
                    } else {
                        lValueOf = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("room_id", lValueOf);
                    Map<String, String> mapLIZJ2 = C930890aDs.LIZJ(baseStaggeredGridTimelineViewHolder.x, (Aweme) baseStaggeredGridTimelineViewHolder.a);
                    if (mapLIZJ2 != null && (setEntrySet = ((HashMap) mapLIZJ2).entrySet()) != null) {
                        for (Map.Entry entry2 : setEntrySet) {
                            eventMapBuilderNewBuilder2.appendParam((String) entry2.getKey(), (String) entry2.getValue());
                        }
                    }
                    eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis2 - baseStaggeredGridTimelineViewHolder.f11456t);
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("livesdk_live_window_duration", mapBuilder2);
                }
                baseStaggeredGridTimelineViewHolder.s = 0L;
                baseStaggeredGridTimelineViewHolder.r = false;
                WeakHandler weakHandler3 = baseStaggeredGridTimelineViewHolder.A;
                if (weakHandler3 != null) {
                    QmiHandler.removeMessages2(weakHandler3, 65281);
                }
                if (!baseStaggeredGridTimelineViewHolder.u) {
                    Room room7 = baseStaggeredGridTimelineViewHolder.x;
                    if (room7 == null || room7.linkmicDisplayType < 2 || !baseStaggeredGridTimelineViewHolder.C2()) {
                        baseStaggeredGridTimelineViewHolder.H2();
                    }
                    InterfaceC909240Zex interfaceC909240Zex = baseStaggeredGridTimelineViewHolder.n;
                    if (interfaceC909240Zex != null) {
                        interfaceC909240Zex.stop();
                    }
                } else {
                    WeakHandler weakHandler4 = baseStaggeredGridTimelineViewHolder.A;
                    if (weakHandler4 != null) {
                        QmiHandler.removeMessages2(weakHandler4, 65282);
                    }
                    Message message = new Message();
                    message.what = 65282;
                    WeakHandler weakHandler5 = baseStaggeredGridTimelineViewHolder.A;
                    if (weakHandler5 != null) {
                        weakHandler5.sendMessageDelayed(message, 150L);
                    }
                    baseStaggeredGridTimelineViewHolder.u = false;
                }
                baseStaggeredGridTimelineViewHolder.w.LJIILJJIL(System.currentTimeMillis() - baseStaggeredGridTimelineViewHolder.f11456t);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i2) {
                WeakHandler weakHandler3;
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.j;
                baseStaggeredGridTimelineViewHolder.getClass();
                baseStaggeredGridTimelineViewHolder.f11456t = System.currentTimeMillis();
                if (baseStaggeredGridTimelineViewHolder.a != 0 && (weakHandler3 = baseStaggeredGridTimelineViewHolder.A) != null) {
                    Intrinsics.checkNotNull(weakHandler3);
                    QmiHandler.removeMessages2(weakHandler3, 65281);
                    Message message = new Message();
                    message.what = 65281;
                    message.obj = baseStaggeredGridTimelineViewHolder.a;
                    WeakHandler weakHandler4 = baseStaggeredGridTimelineViewHolder.A;
                    Intrinsics.checkNotNull(weakHandler4);
                    weakHandler4.sendMessageDelayed(message, 150L);
                }
                baseStaggeredGridTimelineViewHolder.w.LJIILL();
                baseStaggeredGridTimelineViewHolder.w.LJIIZILJ();
            }
        };
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ct);
        itemView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.o = new Runnable() { // from class: X.0a6Z
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                String liveReaSon;
                String idStr;
                Set<Map.Entry> setEntrySet;
                com.bytedance.android.live.base.model.user.User owner;
                Long lValueOf;
                String liveReaSon2;
                BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder = this.a;
                if (baseStaggeredGridTimelineViewHolder.y) {
                    baseStaggeredGridTimelineViewHolder.y = false;
                    long jCurrentTimeMillis = 0;
                    Long lValueOf2 = null;
                    if (baseStaggeredGridTimelineViewHolder.q >= 0) {
                        Room room = baseStaggeredGridTimelineViewHolder.x;
                        if (room != null && room.linkmicDisplayType > 1 && baseStaggeredGridTimelineViewHolder.C2()) {
                            return;
                        }
                        this.a.A2();
                        BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder2 = this.a;
                        baseStaggeredGridTimelineViewHolder2.getClass();
                        MobClick mobClickObtain = MobClick.obtain();
                        mobClickObtain.setEventName("livesdk_live_stream_load_duration");
                        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                        eventJsonBuilder.addValuePair("enter_from_merge", baseStaggeredGridTimelineViewHolder2.i);
                        eventJsonBuilder.addValuePair("enter_method", "live_cover");
                        eventJsonBuilder.addValuePair("action_type", "click");
                        eventJsonBuilder.addValuePair("anchor_id", C16EO.LIZJ((Aweme) baseStaggeredGridTimelineViewHolder2.a));
                        Room room2 = baseStaggeredGridTimelineViewHolder2.x;
                        if (room2 != null) {
                            lValueOf = Long.valueOf(room2.getId());
                        } else {
                            lValueOf = null;
                        }
                        eventJsonBuilder.addValuePair("room_id", lValueOf);
                        eventJsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(baseStaggeredGridTimelineViewHolder2.j, (Aweme) baseStaggeredGridTimelineViewHolder2.a));
                        eventJsonBuilder.addValuePair("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ((Aweme) baseStaggeredGridTimelineViewHolder2.a)));
                        Aweme aweme = (Aweme) baseStaggeredGridTimelineViewHolder2.a;
                        if (aweme != null) {
                            liveReaSon2 = aweme.getLiveReaSon();
                        } else {
                            liveReaSon2 = null;
                        }
                        eventJsonBuilder.addValuePair("live_reason", liveReaSon2);
                        eventJsonBuilder.addValuePair(Scene.SCENE_SERVICE, "preview");
                        if (baseStaggeredGridTimelineViewHolder2.q >= 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() - baseStaggeredGridTimelineViewHolder2.q;
                        }
                        eventJsonBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
                        mobClickObtain.setJsonObject(eventJsonBuilder.build());
                        MobClickHelper.onEvent(mobClickObtain);
                        this.a.q = -1L;
                    }
                    this.a.s = System.currentTimeMillis();
                    String str2 = this.a.i;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", str2);
                    Aweme aweme2 = (Aweme) this.a.a;
                    if (aweme2 != null) {
                        liveReaSon = aweme2.getLiveReaSon();
                    } else {
                        liveReaSon = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("live_reason", liveReaSon);
                    Room room3 = this.a.x;
                    if (room3 != null && (owner = room3.getOwner()) != null) {
                        idStr = owner.getIdStr();
                    } else {
                        idStr = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
                    Room room4 = this.a.x;
                    if (room4 != null) {
                        lValueOf2 = Long.valueOf(room4.getId());
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", lValueOf2);
                    BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder3 = this.a;
                    eventMapBuilderNewBuilder.appendParam("request_id", C16EO.LJJIIZ(baseStaggeredGridTimelineViewHolder3.j, (Aweme) baseStaggeredGridTimelineViewHolder3.a));
                    BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder4 = this.a;
                    eventMapBuilderNewBuilder.appendParam("live_type", baseStaggeredGridTimelineViewHolder4.z2(baseStaggeredGridTimelineViewHolder4.x));
                    BaseStaggeredGridTimelineViewHolder baseStaggeredGridTimelineViewHolder5 = this.a;
                    Map<String, String> mapLIZJ = C930890aDs.LIZJ(baseStaggeredGridTimelineViewHolder5.x, (Aweme) baseStaggeredGridTimelineViewHolder5.a);
                    if (mapLIZJ != null && (setEntrySet = ((HashMap) mapLIZJ).entrySet()) != null) {
                        for (Map.Entry entry : setEntrySet) {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("interact_function", BaseStaggeredGridTimelineViewHolder.x2(this.a.x));
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("livesdk_live_window_show", mapBuilder);
                }
            }
        };
        if (weakHandler2 != null) {
            weakHandler2.sendEmptyMessage(65283);
        }
        G2();
    }
}
