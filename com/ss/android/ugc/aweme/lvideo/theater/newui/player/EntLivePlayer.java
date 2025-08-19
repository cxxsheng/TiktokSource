package com.ss.android.ugc.aweme.lvideo.theater.newui.player;

import X.AbstractC922680a0d;
import X.AbstractC942050aVs;
import X.C07V1;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C1697090u9g;
import X.C509960JsV;
import X.C620150ODy;
import X.C923160a1P;
import X.C937470aOU;
import X.C941960aVj;
import X.InterfaceC909240Zex;
import X.InterfaceC942030aVq;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EntLivePlayer extends AbstractC942050aVs {
    public final C941960aVj A;
    public InterfaceC909240Zex n;
    public IMessageManager o;
    public FrameLayout p;
    public FrameLayout q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public DuxRadiusImageView f11158t;
    public ImageView u;
    public long v;
    public IPaidLivePresenter w;
    public Room x;
    public Boolean y;
    public final EntLivePlayer$paidLiveCallback$1 z;

    @Override // X.InterfaceC943460aY9
    public final void LIZIZ(Map<String, Object> param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC943460aY9
    public final void LJ(float f) {
    }

    @Override // X.InterfaceC943460aY9
    public final ISimPlayer getPlayer() {
        return null;
    }

    @Override // X.InterfaceC943460aY9
    public final void release() {
        IMessageManager iMessageManager = this.o;
        if (iMessageManager != null) {
            iMessageManager.release();
        }
        this.n = null;
        this.p = null;
    }

    @Override // X.InterfaceC943460aY9
    public final void resume() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            LIZJ(this.x, frameLayout, this.j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntLivePlayer$paidLiveCallback$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aVj] */
    public EntLivePlayer() {
        super(0);
        this.z = new PaidLiveCallback() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntLivePlayer$paidLiveCallback$1
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                Room room;
                EntLivePlayer entLivePlayer;
                InterfaceC909240Zex interfaceC909240Zex;
                if ((iRoom instanceof Room) && (room = (Room) iRoom) != null && (interfaceC909240Zex = (entLivePlayer = this.a).n) != null) {
                    boolean z = entLivePlayer.f;
                    LivePlayerScene.LIZ.getClass();
                    interfaceC909240Zex.LJJIIZ(z, LivePlayerScene.LIZJ, room, entLivePlayer.r, "paid_live_refresh_stream", new ALambdaS906S0100000_22(entLivePlayer, 612));
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                String string;
                String string2;
                IPaidLivePresenter iPaidLivePresenter;
                IPaidLivePresenter iPaidLivePresenter2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateUpdate: ");
                sb.append(i);
                sb.append(' ');
                sb.append(l);
                sb.append(' ');
                IPaidLivePresenter iPaidLivePresenter3 = this.a.w;
                if (iPaidLivePresenter3 != null) {
                    boolValueOf = Boolean.valueOf(iPaidLivePresenter3.LJIIIZ());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(' ');
                IPaidLivePresenter iPaidLivePresenter4 = this.a.w;
                if (iPaidLivePresenter4 != null) {
                    boolValueOf2 = Boolean.valueOf(iPaidLivePresenter4.checkTempWatchEndMaskShow());
                } else {
                    boolValueOf2 = null;
                }
                sb.append(boolValueOf2);
                StringBuilderCache.release(sb);
                IPaidLivePresenter iPaidLivePresenter5 = this.a.w;
                if (iPaidLivePresenter5 == null || !iPaidLivePresenter5.LJIIIZ() || ((iPaidLivePresenter2 = this.a.w) != null && iPaidLivePresenter2.checkTempWatchEndMaskShow())) {
                    IPaidLivePresenter iPaidLivePresenter6 = this.a.w;
                    if ((iPaidLivePresenter6 == null || !iPaidLivePresenter6.checkTempWatchEndMaskShow()) && l != null) {
                        InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                        if (interfaceC942030aVq != null) {
                            interfaceC942030aVq.LIZJ(0, l.longValue() * 1000);
                        }
                        this.a.LJIIJ(false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("remainTime: ");
                        sb2.append(l);
                        ALog.d("EntLivePlayer", StringBuilderCache.release(sb2));
                    }
                } else {
                    this.a.LJIIJ(false);
                }
                IPaidLivePresenter iPaidLivePresenter7 = this.a.w;
                if (iPaidLivePresenter7 != null && !iPaidLivePresenter7.LJIIIZ() && (iPaidLivePresenter = this.a.w) != null && iPaidLivePresenter.checkTempWatchEndMaskShow()) {
                    this.a.LJIIJ(true);
                }
                this.a.LJIIJJI();
                EntLivePlayer entLivePlayer = this.a;
                if (entLivePlayer.l != null && entLivePlayer.f2739m != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l2 = this.a.l;
                    Intrinsics.checkNotNull(l2);
                    long jLongValue = jCurrentTimeMillis - l2.longValue();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Long l3 = this.a.f2739m;
                    Intrinsics.checkNotNull(l3);
                    long jLongValue2 = jCurrentTimeMillis2 - l3.longValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    EntLivePlayer entLivePlayer2 = this.a;
                    Map<String, Object> map = entLivePlayer2.i;
                    String str2 = "";
                    if (map == null || (string = map.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("log_extra", string);
                    linkedHashMap.put("first_frame_duration", String.valueOf(jLongValue));
                    linkedHashMap.put("init_to_first_frame_duration", String.valueOf(jLongValue2));
                    linkedHashMap.put("player_type", "live");
                    Room room = entLivePlayer2.x;
                    if (room != null && (string2 = Long.valueOf(room.getId()).toString()) != null) {
                        str2 = string2;
                    }
                    linkedHashMap.put("from_content_id", str2);
                    C1697090u9g.LJIILJJIL("ent-mix-player", "ent_video_player_invoke_play", linkedHashMap, null, null);
                    EntLivePlayer entLivePlayer3 = this.a;
                    entLivePlayer3.f2739m = null;
                    entLivePlayer3.l = null;
                }
            }
        };
        this.A = new C07V1() { // from class: X.0aVj
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.o;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.o;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.o;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.o;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
    }

    @Override // X.InterfaceC943460aY9
    public final void pause() {
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
        IMessageManager iMessageManager = this.o;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            interfaceC942030aVq.onPause();
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void stop() {
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
        IMessageManager iMessageManager = this.o;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            interfaceC942030aVq.onStop();
        }
    }

    public final void LJII() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        ViewPropertyAnimator listener;
        DuxRadiusImageView duxRadiusImageView = this.f11158t;
        if (duxRadiusImageView != null && (viewPropertyAnimatorAnimate = duxRadiusImageView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null && (startDelay = duration.setStartDelay(0L)) != null && (listener = startDelay.setListener(new AnimatorListenerAdapter() { // from class: X.0aVk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DuxRadiusImageView duxRadiusImageView2 = this.a.f11158t;
                if (duxRadiusImageView2 != null) {
                    duxRadiusImageView2.setVisibility(0);
                }
            }
        })) != null) {
            listener.start();
        }
    }

    public final void LJIIJJI() {
        boolean z;
        Boolean bool = this.y;
        IPaidLivePresenter iPaidLivePresenter = this.w;
        boolean z2 = true;
        boolean zBooleanValue = false;
        if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(bool, Boolean.valueOf(z))) {
            return;
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.w;
        if (iPaidLivePresenter2 == null || !iPaidLivePresenter2.LJIIIZ()) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        this.y = boolValueOf;
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            interfaceC942030aVq.LIZIZ(CollectionsKt__CollectionsKt.emptyList(), zBooleanValue);
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void LIZ() {
        String multiStreamData;
        StreamUrl streamUrl;
        StreamUrl streamUrl2;
        FrameLayout frameLayout = this.p;
        if (frameLayout == null || frameLayout.getContext() == null || this.x == null) {
            return;
        }
        pause();
        Bundle bundle = new Bundle();
        Room room = this.x;
        String multiStreamData2 = null;
        if (room != null && (streamUrl2 = room.getStreamUrl()) != null) {
            multiStreamData = streamUrl2.getMultiStreamData();
        } else {
            multiStreamData = null;
        }
        bundle.putString("live.intent.extra.PULL_STREAM_DATA", multiStreamData);
        Room room2 = this.x;
        if (room2 != null && (streamUrl = room2.getStreamUrl()) != null) {
            multiStreamData2 = streamUrl.getMultiStreamData();
        }
        bundle.putString("live.intent.extra.PULL_SHARE_URL", multiStreamData2);
        bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", "origin");
        bundle.putString("animationType", "alpha");
        Room room3 = this.x;
        if (room3 != null) {
            bundle.putLong("live.intent.extra.ROOM_ID", room3.getRoomId());
        }
        bundle.putBoolean("extra_smooth_leave", true);
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        FrameLayout frameLayout2 = this.p;
        Intrinsics.checkNotNull(frameLayout2);
        Context context = frameLayout2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Room room4 = this.x;
        Intrinsics.checkNotNull(room4);
        C923160a1P c923160a1P = new C923160a1P(context, room4);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "familiar";
        abstractC922680a0d.LJFF = "click";
        FrameLayout view = this.p;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        c923160a1P.LIZLLL = view;
        c923160a1P.LIZIZ.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }

    @Override // X.InterfaceC943460aY9
    public final void mute(boolean z) {
        this.f = z;
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.setMute(z);
        }
    }

    public final void LJIIJ(boolean z) {
        if (z) {
            InterfaceC942030aVq interfaceC942030aVq = this.a;
            if (interfaceC942030aVq != null) {
                interfaceC942030aVq.LIZ(1);
            }
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = this.s;
            if (frameLayout2 != null) {
                frameLayout2.invalidate();
            }
            ImageView imageView = this.u;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.u;
            if (imageView2 != null) {
                imageView2.invalidate();
                return;
            }
            return;
        }
        ImageView imageView3 = this.u;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.s;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setVisibility(8);
    }

    public final void LJI(LifecycleOwner lifecycleOwner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new C509960JsV(new ALambdaS906S0100000_22(this, 614)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C509960JsV(new ALambdaS906S0100000_22(this, 615)));
            eventHub.getStopped().observe(lifecycleOwner, new C509960JsV(new ALambdaS906S0100000_22(this, 616)));
        }
    }

    @Override // X.AbstractC942050aVs
    public final void LJFF(Object playerData, FrameLayout container) {
        Room room;
        IMessageManager iMessageManagerCreateCustomSceneMessageManager;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        DuxRadiusImageView duxRadiusImageView;
        FrameLayout frameLayout3;
        long roomId;
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(container, "container");
        ImageView imageView = null;
        if ((playerData instanceof Room) && (room = (Room) playerData) != null) {
            this.x = room;
            super.LJFF(playerData, container);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            this.p = container;
            this.n = LiveOuterService.LLLLLLIL().LJZI(null);
            IMessageManager iMessageManager = this.o;
            if (iMessageManager != null) {
                iMessageManager.stopMessage(false);
            }
            IMessageManager iMessageManager2 = this.o;
            if (iMessageManager2 != null) {
                iMessageManager2.release();
            }
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null) {
                Room room2 = this.x;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                iMessageManagerCreateCustomSceneMessageManager = live.createCustomSceneMessageManager("lvideo_theater", roomId, container.getContext(), new HashMap());
            } else {
                iMessageManagerCreateCustomSceneMessageManager = null;
            }
            this.o = iMessageManagerCreateCustomSceneMessageManager;
            Object systemService = container.getContext().getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d2363, container);
            if (viewInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewInflate;
            } else {
                frameLayout = null;
            }
            this.q = frameLayout;
            if (frameLayout != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.hq4);
            } else {
                frameLayout2 = null;
            }
            this.r = frameLayout2;
            FrameLayout frameLayout4 = this.q;
            if (frameLayout4 != null) {
                duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.hq6);
            } else {
                duxRadiusImageView = null;
            }
            this.f11158t = duxRadiusImageView;
            FrameLayout frameLayout5 = this.q;
            if (frameLayout5 != null) {
                frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.hq7);
            } else {
                frameLayout3 = null;
            }
            this.s = frameLayout3;
            FrameLayout frameLayout6 = this.q;
            if (frameLayout6 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id.hq5);
            }
            this.u = imageView;
            IPaidLivePresenter iPaidLivePresenterLJIL = LiveOuterService.LLLLLLIL().LJIL();
            this.w = iPaidLivePresenterLJIL;
            if (iPaidLivePresenterLJIL != null) {
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenterLJIL, this.x, this.s, false, null, this.z, 6, null, this.A, null, 320, null);
            }
            LJIIJJI();
        }
    }

    @Override // X.AbstractC942050aVs, X.InterfaceC943460aY9
    public final void LIZJ(Object obj, FrameLayout viewContainer, Map<String, Object> propParam) {
        String string;
        InterfaceC909240Zex interfaceC909240Zex;
        Object obj2;
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(propParam, "propParam");
        super.LIZJ(obj, viewContainer, propParam);
        this.y = null;
        ImageView imageView = this.u;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        Map<String, Object> map = this.i;
        if (map == null || (obj2 = map.get(Scene.SCENE_SERVICE)) == null || (string = obj2.toString()) == null) {
            string = "";
        }
        Room room = this.x;
        if (room != null && (interfaceC909240Zex = this.n) != null) {
            boolean z = this.f;
            FrameLayout frameLayout2 = this.r;
            C0ZP5 c0zp5 = C0ZP4.LIZ;
            interfaceC909240Zex.LJJIJ(z, room, frameLayout2, C0ZP6.LIZ(string), new ALambdaS906S0100000_22(this, 613));
        }
    }
}
