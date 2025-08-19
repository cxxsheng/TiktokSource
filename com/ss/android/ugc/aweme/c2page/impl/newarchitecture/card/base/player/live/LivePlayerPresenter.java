package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.live;

import X.AbstractC2204171B8i;
import X.C0MEN;
import X.C1030440coR;
import X.C1BB9;
import X.C1BBI;
import X.C1BBM;
import X.C1BBR;
import X.C1BCM;
import X.C1BFO;
import X.C2204811BAu;
import X.InterfaceC2204151B8g;
import Y.AObjectS182S0100000_46;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class LivePlayerPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    public static final Set<Long> p = new LinkedHashSet();
    public Aweme b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String a = String.valueOf(hashCode());
    public long h = -1;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 197));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 193));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 194));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 195));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8803m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 196));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 627));
    public final AObjectS182S0100000_46 o = new AObjectS182S0100000_46(this, 14);

    public final C1BFO LIZ() {
        return (C1BFO) this.n.getValue();
    }

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return (View) this.j.getValue();
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        Room roomLIZ;
        boolean z = false;
        if (this.e || this.f) {
            return false;
        }
        Aweme aweme = this.b;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.isFinish()) {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        NextLiveData<Boolean> nextLiveData;
        C0MEN c0men = (C0MEN) this.l.getValue();
        if (c0men != null && (nextLiveData = c0men.d) != null) {
            nextLiveData.removeObserver(this.o);
        }
    }

    public final void LIZIZ() {
        boolean zAreEqual;
        ILivePlayerClient playerClient;
        IRoomEventHub eventHub;
        C1BFO c1bfoLIZ;
        ILivePlayerClient playerClient2;
        LifecycleOwner lifecycleOwner;
        NextLiveData<Boolean> nextLiveData;
        this.h = -1L;
        C0MEN c0men = (C0MEN) this.l.getValue();
        if (c0men != null && (nextLiveData = c0men.d) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            this.g = true;
            return;
        }
        C1BFO c1bfoLIZ2 = LIZ();
        if (c1bfoLIZ2 != null) {
            c1bfoLIZ2.LIZIZ(true);
        }
        C1BFO c1bfoLIZ3 = LIZ();
        if (c1bfoLIZ3 != null) {
            c1bfoLIZ3.LIZLLL();
        }
        C1BFO c1bfoLIZ4 = LIZ();
        if (c1bfoLIZ4 != null && (playerClient = c1bfoLIZ4.getPlayerClient()) != null && (eventHub = playerClient.getEventHub()) != null && (c1bfoLIZ = LIZ()) != null && (playerClient2 = c1bfoLIZ.getPlayerClient()) != null && (lifecycleOwner = playerClient2.getLifecycleOwner()) != null) {
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C1030440coR(new ALambdaS930S0100000_46(this, 84)));
            eventHub.getPlaying().observe(lifecycleOwner, new C1030440coR(new ALambdaS930S0100000_46(this, 85)));
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.c) {
            this.c = false;
            C1BFO c1bfoLIZ = LIZ();
            if (c1bfoLIZ != null) {
                c1bfoLIZ.LIZ(false);
            }
            LIZLLL(false, false);
        }
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.c) {
            return;
        }
        this.c = true;
        if (LJJIII()) {
            LIZIZ();
            return;
        }
        OScrollStateHelper oScrollStateHelper = (OScrollStateHelper) this.f8803m.getValue();
        if (oScrollStateHelper == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        View rootView = getRootView();
        if (rootView != null) {
            rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0a9V
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Long lValueOf;
                    Intrinsics.checkNotNullParameter(v, "v");
                    Aweme aweme = this.a.b;
                    if (aweme != null && aweme.isLive() && aweme.getLiveRoom() != null) {
                        Long lValueOf2 = null;
                        if (1 != 0) {
                            C928170a9U c928170a9U = C928170a9U.LJFF;
                            LiveOuterService.LLLLLLIL().LLJIJIL();
                            C928130a9Q c928130a9Q = C928130a9Q.LIZ;
                            IRoom liveRoom = aweme.getLiveRoom();
                            if (liveRoom != null) {
                                lValueOf = Long.valueOf(liveRoom.getId());
                            } else {
                                lValueOf = null;
                            }
                            c928130a9Q.LJIILIIL(c928170a9U, String.valueOf(lValueOf));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("markLiveRead: ");
                            IRoom liveRoom2 = aweme.getLiveRoom();
                            if (liveRoom2 != null) {
                                lValueOf2 = Long.valueOf(liveRoom2.getId());
                            }
                            sb.append(lValueOf2);
                            sb.append(", scene: ");
                            sb.append("homepage_hot_video_outer");
                            StringBuilderCache.release(sb);
                        }
                    }
                }
            });
        }
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1BBM.class), new ALambdaS930S0100000_46(this, 83));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.live.LivePlayerPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZLLL(boolean z, boolean z2) {
        getCardContext().M70(new C2204811BAu(z, z2, true), IDispatcher.EventType.NONE);
        if (this.d == z && this.e == z2) {
            return;
        }
        this.e = z2;
        this.d = z;
        if (z) {
            this.h = System.currentTimeMillis();
            return;
        }
        if (this.h < 0) {
            this.h = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        if (jCurrentTimeMillis < 300) {
            this.h = -1L;
            return;
        }
        C1BBI ctx = C1BBR.LJ(this);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Aweme aweme = ctx.LIZ;
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", ctx.LJI.getEventType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "double_cover");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
            eventMapBuilderNewBuilder.appendParam("entrance_video_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("is_live_end", Boolean.valueOf(z2));
            C1BBR.LIZLLL(eventMapBuilderNewBuilder, ctx.LJI);
            C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
            eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.LIVE_SDK_LIVE_WINDOW_DURATION_V2, null));
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null) {
                eventMapBuilderNewBuilder.appendParam("room_id", roomLIZ.getRoomId());
                eventMapBuilderNewBuilder.appendParam("anchor_id", roomLIZ.getAnchorId());
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MobEvents.LIZ(eventMapBuilderNewBuilder, ctx);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobLiveWindowDuration", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;JZ)V", ProfileManager.VERSION);
        }
        this.h = -1L;
    }
}
