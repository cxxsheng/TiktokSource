package com.ss.android.ugc.aweme.live;

import X.C0ZT7;
import X.C284070Ay2;
import X.C908000Zcx;
import X.C930780aDh;
import X.InterfaceC284080Ay3;
import X.InterfaceC669630Q8g;
import X.InterfaceC908010Zcy;
import X.InterfaceC908850ZeK;
import X.InterfaceC908870ZeM;
import X.InterfaceC908990ZeY;
import X.InterfaceC909240Zex;
import Y.AConsumerS109S0100000_22;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewIMExtend;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class IMRevFeedViewManager implements InterfaceC284080Ay3, InterfaceC908990ZeY, MessageHub {
    public final InterfaceC909240Zex a;
    public final ViewGroup b;
    public Room c;
    public IMessageManager d;
    public final C284070Ay2 e;
    public final InterfaceC908850ZeK f;
    public IInteractFeedView g;
    public final int h;
    public int i;
    public int j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f11003m;
    public String n;
    public SeiAppData o;
    public Integer p;
    public List<? extends SeiRegion> q;
    public final Lazy r;
    public ILivePlayerClient s;

    /* renamed from: t, reason: collision with root package name */
    public final FeedViewRevOptHandler f11004t;
    public final C908000Zcx u;
    public final CompositeDisposable v;
    public final MutableLiveData<C930780aDh> w;
    public final MutableLiveData x;
    public final C0ZT7 y;

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final <T extends IMessage> T LJ(String messageMethod, String str) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void LJIIJ() {
        IInteractFeedView iInteractFeedView;
        IInteractFeedView iInteractFeedView2;
        String str = this.n;
        if (str != null && (iInteractFeedView2 = this.g) != null) {
            iInteractFeedView2.LJIILJJIL(str);
        }
        SeiAppData seiAppData = this.o;
        if (seiAppData != null && (iInteractFeedView = this.g) != null) {
            iInteractFeedView.onSeiUpdated(seiAppData);
        }
    }

    public final void LJIIIIZZ() {
        IInteractFeedView iInteractFeedView;
        if (!LJII()) {
            return;
        }
        InterfaceC908850ZeK interfaceC908850ZeK = this.f;
        if (interfaceC908850ZeK != null) {
            interfaceC908850ZeK.resetSeiTime();
        }
        C284070Ay2 c284070Ay2 = this.e;
        if (c284070Ay2 != null) {
            c284070Ay2.LIZIZ = 0L;
        }
        this.l = true;
        IInteractFeedView iInteractFeedView2 = this.g;
        if (iInteractFeedView2 != null) {
            iInteractFeedView2.LIZIZ();
        }
        List<IMessage> listLIZ = this.f11004t.LIZ();
        if (this.g != null && (true ^ ((ArrayList) listLIZ).isEmpty()) && (iInteractFeedView = this.g) != null) {
            iInteractFeedView.LJJJJI(listLIZ);
        }
    }

    public final void LJIIIZ() {
        if (!LJII()) {
            return;
        }
        this.l = false;
        IInteractFeedView iInteractFeedView = this.g;
        if (iInteractFeedView != null) {
            iInteractFeedView.onViewHolderUnSelected();
        }
        LJFF();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        MutableLiveData<C930780aDh> mutableLiveData = this.w;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(LJI());
        }
    }

    public final void LJFF() {
        boolean z;
        ViewGroup viewGroup;
        IInteractFeedView iInteractFeedView = this.g;
        if (iInteractFeedView == null) {
            z = true;
        } else {
            z = false;
            iInteractFeedView.reset();
            this.g = null;
            this.n = null;
            this.v.clear();
        }
        Room room = this.c;
        if (room != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue() && (viewGroup = this.f11003m) != null) {
            viewGroup.setVisibility(4);
        }
        this.i = 0;
        if (!z) {
            this.w.setValue(LJI());
        }
        if (this.b.getVisibility() == 0) {
            this.b.setVisibility(8);
        }
    }

    public final boolean LJII() {
        Room room;
        Room room2;
        Room room3 = this.c;
        if (((room3 != null && room3.getLiveRoomMode() == LiveRoomMode.Audio.getValue()) || (((room = this.c) != null && room.getLiveRoomMode() == LiveRoomMode.Normal.getValue()) || ((room2 = this.c) != null && room2.getLiveRoomMode() == LiveRoomMode.ThirdParty.getValue()))) && this.h != 0) {
            return true;
        }
        this.w.setValue(new C930780aDh(null, null, null, null, null, -1, null, 95));
        return false;
    }

    public final C930780aDh LJI() {
        PreviewExposeData previewExposeData;
        PreviewIMExtend previewIMExtend;
        Long lValueOf;
        if (LJII()) {
            Room room = this.c;
            if (room != null && (previewExposeData = room.exposeData) != null && (previewIMExtend = previewExposeData.getPreviewIMExtend()) != null) {
                JSONObject jSONObject = new JSONObject(previewIMExtend.getExtra());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://webcast_room?room_id=");
                Room room2 = this.c;
                String ownerUserIdString = null;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getRoomId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append("&user_id=");
                Room room3 = this.c;
                if (room3 != null) {
                    ownerUserIdString = room3.getOwnerUserIdString();
                }
                sb.append(ownerUserIdString);
                String strRelease = StringBuilderCache.release(sb);
                if (this.h == 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("&schema=");
                    sb2.append(Uri.encode(String.valueOf(jSONObject.get("wish_schema"))));
                    strRelease = StringBuilderCache.release(sb2);
                }
                return new C930780aDh(previewIMExtend.getIcon(), previewIMExtend.getMainTitle(), previewIMExtend.getSubTitle(), strRelease, null, 1, "wishlist", 16);
            }
            return new C930780aDh(null, null, null, null, null, -1, null, 95);
        }
        return new C930780aDh(null, null, null, null, null, -1, null, 95);
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        IInteractFeedView iInteractFeedView = this.g;
        if (iInteractFeedView != null) {
            iInteractFeedView.LJJIJLIJ(sei);
        }
    }

    @Override // X.InterfaceC284080Ay3
    public final void LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        this.n = sei;
        IInteractFeedView iInteractFeedView = this.g;
        if (iInteractFeedView != null) {
            iInteractFeedView.LJIILJJIL(sei);
        }
    }

    @Override // X.InterfaceC908990ZeY
    public final void LIZLLL(int i) {
        SeiAppData seiAppData = new SeiAppData();
        seiAppData.LJJIIJZLJL(i);
        LJIIL(seiAppData);
    }

    public final void LJIIL(SeiAppData seiAppData) {
        IInteractFeedView interactFeedViewByVer;
        View viewCompat;
        LivePlayerView playerView;
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL;
        IInteractFeedView iInteractFeedView;
        Disposable disposableSubscribe;
        List<String> imCacheTags;
        C908000Zcx c908000Zcx;
        IInteractFeedView iInteractFeedView2;
        Room room;
        ViewGroup viewGroup;
        int iLJIILIIL = seiAppData.LJIILIIL();
        int iLJIIIIZZ = seiAppData.LJIIIIZZ();
        if (this.i != iLJIILIIL || this.j != iLJIIIIZZ) {
            LJFF();
            ILiveService liveService = TTLiveService.getLiveService();
            IRenderView renderView = null;
            if (liveService != null) {
                interactFeedViewByVer = liveService.getInteractFeedViewByVer(this.b.getContext(), seiAppData, 6, this.y);
            } else {
                interactFeedViewByVer = null;
            }
            this.g = interactFeedViewByVer;
            if (iLJIILIIL != 2 && iLJIILIIL != 6) {
                this.g = null;
            }
            if (this.g != null && (room = this.c) != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue() && (viewGroup = this.f11003m) != null) {
                viewGroup.setVisibility(0);
            }
            IInteractFeedView iInteractFeedView3 = this.g;
            if (iInteractFeedView3 != null) {
                iInteractFeedView3.L0(this);
            }
            IInteractPlayView iInteractPlayView = (IInteractPlayView) this.r.getValue();
            if (iInteractPlayView != null && (iInteractFeedView2 = this.g) != null) {
                iInteractFeedView2.setInteractPlayView(iInteractPlayView);
            }
            IInteractFeedView iInteractFeedView4 = this.g;
            if (iInteractFeedView4 != null && (imCacheTags = iInteractFeedView4.getImCacheTags()) != null && (c908000Zcx = this.u) != null) {
                iInteractFeedView4.LJJJJL(c908000Zcx.LIZIZ(imCacheTags));
            }
            IInteractFeedView iInteractFeedView5 = this.g;
            if (iInteractFeedView5 != null && (viewCompat = iInteractFeedView5.getViewCompat()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
                this.b.setVisibility(0);
                this.b.addView(viewCompat);
                IInteractFeedView iInteractFeedView6 = this.g;
                if (iInteractFeedView6 != null) {
                    if (this.l) {
                        iInteractFeedView6.LIZIZ();
                    } else {
                        iInteractFeedView6.onViewHolderUnSelected();
                    }
                    Observable<InterfaceC908870ZeM> observableLJJIJIL = iInteractFeedView6.LJJIJIL();
                    if (observableLJJIJIL != null && (disposableSubscribe = observableLJJIJIL.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 584), 230))) != null) {
                        this.v.add(disposableSubscribe);
                    }
                }
                Room room2 = this.c;
                if (room2 != null && (iInteractFeedView = this.g) != null) {
                    iInteractFeedView.updateRoom(room2);
                }
                IInteractFeedView iInteractFeedView7 = this.g;
                if (iInteractFeedView7 != null) {
                    InterfaceC909240Zex interfaceC909240Zex = this.a;
                    if (interfaceC909240Zex != null) {
                        interfaceC669630Q8gLJJIIJZLJL = interfaceC909240Zex.LJJIIJZLJL();
                    } else {
                        interfaceC669630Q8gLJJIIJZLJL = null;
                    }
                    iInteractFeedView7.setLivePlayerContainerAbility(interfaceC669630Q8gLJJIIJZLJL);
                }
                IInteractFeedView iInteractFeedView8 = this.g;
                if (iInteractFeedView8 != null) {
                    InterfaceC909240Zex interfaceC909240Zex2 = this.a;
                    if (interfaceC909240Zex2 != null && (playerView = interfaceC909240Zex2.getPlayerView()) != null) {
                        renderView = playerView.getRenderView();
                    }
                    iInteractFeedView8.setLivePlayerView(renderView);
                }
                LJIIJ();
                TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0ZeJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b.requestLayout();
                    }
                });
            }
            this.i = iLJIILIIL;
            this.j = iLJIIIIZZ;
        }
    }

    @Override // X.InterfaceC908990ZeY
    public final void LIZ(SeiAppData seiAppData, String str) {
        this.n = str;
        this.o = seiAppData;
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.addMessageListener(method, listener);
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.removeMessageListener(method, listener);
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.addMessageListener(i, listener);
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.removeMessageListener(i, listener);
    }

    public final void LJIIJJI(IMessageManager messageManager, Room room) {
        List<InterfaceC908010Zcy> interactFeedViewImCaches;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(room, "room");
        this.d = messageManager;
        this.c = room;
        this.u.LIZJ();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (interactFeedViewImCaches = liveService.getInteractFeedViewImCaches()) != null) {
            this.u.LIZ(interactFeedViewImCaches);
        }
        MutableLiveData<C930780aDh> mutableLiveData = this.w;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(LJI());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ZT7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IMRevFeedViewManager(X.InterfaceC909240Zex r14, com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout r15, com.bytedance.android.livesdkapi.depend.model.live.Room r16, com.ss.ugc.live.sdk.message.interfaces.IMessageManager r17) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.IMRevFeedViewManager.<init>(X.0Zex, com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout, com.bytedance.android.livesdkapi.depend.model.live.Room, com.ss.ugc.live.sdk.message.interfaces.IMessageManager):void");
    }
}
