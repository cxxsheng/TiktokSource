package com.ss.android.ugc.aweme.feed.widget.gamesticker;

import X.AbstractC925730a5Y;
import X.C0ZUU;
import X.C0ZVG;
import X.C1EWD;
import X.C1HOR;
import X.C1HOS;
import X.C1HOT;
import X.C1HOU;
import X.C2182191ALu;
import X.C2361201HOh;
import X.C2361211HOi;
import X.C2361221HOj;
import X.C529270KiY;
import X.InterfaceC2182201ALv;
import Y.AObserverS252S0100000_22;
import Y.AObserverS277S0100000_51;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.message.GameRoomStickerOprMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.layoutstategy.LivePreviewGameStickerLayoutStrategy;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePreviewGameStickerWidgetV2 extends AbstractC925730a5Y {
    public Room o;
    public C1HOS q;
    public boolean r;
    public LivePreviewGameStickerLayoutStrategy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10187t;
    public boolean u;
    public String p = "";
    public final AObserverS277S0100000_51 v = new AObserverS277S0100000_51(this, 14);
    public final AObserverS252S0100000_22 w = new AObserverS252S0100000_22(this, 17);
    public final C1HOR x = new OnMessageListener() { // from class: X.1HOR
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            Room room;
            String idStr;
            if (iMessage != null && (iMessage instanceof GameRoomStickerOprMessage) && (room = this.a.o) != null && ((AbstractC1602990rhu) iMessage).baseMessage.roomId == room.getRoomId()) {
                this.a.xi("onMessage");
                LivePreviewGameStickerWidgetV2 livePreviewGameStickerWidgetV2 = this.a;
                livePreviewGameStickerWidgetV2.u = true;
                livePreviewGameStickerWidgetV2.yi((C0ZVG) livePreviewGameStickerWidgetV2.Nh(C0ZVG.class));
                GameRoomStickerOprMessage gameRoomStickerOprMessage = (GameRoomStickerOprMessage) iMessage;
                this.a.ui(SetsKt__SetsJVMKt.setOf(Integer.valueOf(gameRoomStickerOprMessage.getStickerType())));
                this.a.getClass();
                C1HOT c1hotZi = LivePreviewGameStickerWidgetV2.zi();
                if (c1hotZi != null) {
                    c1hotZi.getTaskManager();
                    C2182191ALu c2182191ALu = C2182191ALu.LIZ;
                    Room room2 = this.a.o;
                    if (room2 == null || (idStr = room2.getIdStr()) == null) {
                        idStr = "";
                    }
                    c2182191ALu.LIZ(idStr, gameRoomStickerOprMessage);
                }
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewGameStickerWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.jr7;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        xi("onViewHolderSelect");
        this.r = true;
        wi("onViewHolderSelect");
    }

    public static C1HOT zi() {
        try {
            ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
            if (iLiveService != null) {
                return iLiveService.getGameStickerServiceV2();
            }
            return null;
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.gam10.LivePreviewGameStickerWidgetV2", "service", "java/lang/AbstractMethodError", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        xi("onViewHolderUnSelect");
        this.r = false;
        C1HOS c1hos = this.q;
        if (c1hos != null) {
            c1hos.LJII("onViewHolderUnSelect", this.o, GameStickerOrientation.VERTICAL, -1L);
        }
        Ai();
    }

    public final boolean isPortrait() {
        if (FoldScreenUtils.LJFF() || C0ZUU.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        xi("unBind");
        Ai();
        oi(MessageType.GAME_ROOM_STICKER_OPR_MESSAGE.getIntType(), this.x);
        this.u = false;
        C1HOT c1hotZi = zi();
        if (c1hotZi != null) {
            c1hotZi.getTaskManager();
            C2182191ALu.LIZ.LIZLLL(this.p);
        }
    }

    public final void vi() {
        Set<Integer> setEmptySet;
        C1HOT c1hotZi = zi();
        if (c1hotZi != null) {
            xi("view proxy attach");
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1HOU c1houLIZJ = c1hotZi.LIZJ(context, this.p, GameStickerScene.PREVIEW);
            this.q = c1houLIZJ;
            if (c1houLIZJ != null) {
                ViewGroup containerView = this.containerView;
                Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                c1houLIZJ.LJIIL(containerView);
            }
            Room room = this.o;
            if (room == null || (setEmptySet = room.getGameStickerTypes()) == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
            Set<Integer> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(setEmptySet);
            c1hotZi.LIZ();
            mutableSet.addAll(C529270KiY.LIZ.LIZIZ(this.p));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.p);
            sb.append(" stickerTypes:");
            sb.append(mutableSet);
            C1EWD.LIZJ(4, "LivePreviewGameStickerWidgetV2", StringBuilderCache.release(sb));
            C1HOS c1hos = this.q;
            if (c1hos != null) {
                c1hos.LJIIIIZZ(!mutableSet.isEmpty());
            }
            ui(mutableSet);
        }
    }

    public final void Ai() {
        IRoomEventHub eventHub;
        MutableLiveData<String> seiUpdate;
        xi("unLoadSticker");
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeSeiObserver ");
            sb.append(this.f10187t);
            xi(StringBuilderCache.release(sb));
            this.f10187t = false;
            ILivePlayerClient iLivePlayerClient = c0zvg.c;
            if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (seiUpdate = eventHub.getSeiUpdate()) != null) {
                seiUpdate.removeObserver(this.v);
            }
            xi("removeObservePlayerDataEvent");
            c0zvg.f2669t.removeObservers(this);
        }
        xi("detachLayoutStrategy");
        LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = this.s;
        if (livePreviewGameStickerLayoutStrategy != null) {
            livePreviewGameStickerLayoutStrategy.LIZ("detach");
            ((C2361211HOi) livePreviewGameStickerLayoutStrategy.LJFF.getValue()).LIZIZ();
            ((C2361201HOh) livePreviewGameStickerLayoutStrategy.LIZLLL.getValue()).LIZIZ();
            ((C2361221HOj) livePreviewGameStickerLayoutStrategy.LJ.getValue()).LIZIZ();
        }
        this.s = null;
        C1HOS c1hos = this.q;
        if (c1hos != null) {
            c1hos.LJI();
        }
        C1HOS c1hos2 = this.q;
        if (c1hos2 != null) {
            c1hos2.detachView();
        }
        this.q = null;
        xi("view proxy detach");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        xi("onHolderResumeP");
        this.r = true;
        wi("onHolderResumeP");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        xi("onHolderPauseP");
        this.r = false;
        C1HOS c1hos = this.q;
        if (c1hos != null) {
            c1hos.LJII("onHolderPauseP", this.o, GameStickerOrientation.VERTICAL, -1L);
        }
        Ai();
    }

    public final void xi(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p);
        sb.append(" preview ");
        sb.append(str);
        C1EWD.LIZJ(3, "PreviewGameStickerWidget", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        String idStr;
        this.o = room;
        if (room == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        this.p = idStr;
        xi("onBind");
        this.r = false;
        this.u = false;
        vi();
        Ig(MessageType.GAME_ROOM_STICKER_OPR_MESSAGE.getIntType(), this.x);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged isPortrait ");
        sb.append(isPortrait());
        xi(StringBuilderCache.release(sb));
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS882S0100000_51(this, 234));
    }

    public final void ui(Set<Integer> set) {
        C1HOS c1hos;
        C1HOT c1hotZi;
        C1HOT c1hotZi2 = zi();
        if (c1hotZi2 != null) {
            c1hotZi2.LIZ();
            C529270KiY.LIZ.LIZ(this.p, set);
        }
        if (!set.isEmpty() && (c1hos = this.q) != null && !c1hos.LJIJJLI() && (c1hotZi = zi()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("obtain task and bind task ");
            sb.append(set);
            xi(StringBuilderCache.release(sb));
            c1hotZi.getTaskManager();
            InterfaceC2182201ALv interfaceC2182201ALvLIZJ = C2182191ALu.LIZ.LIZJ(GameStickerScene.PREVIEW, this.p, set);
            C1HOS c1hos2 = this.q;
            if (c1hos2 != null) {
                c1hos2.LIZ(interfaceC2182201ALvLIZJ);
            }
        }
    }

    public final void wi(String str) {
        C1HOT c1hotZi;
        if (this.q == null) {
            vi();
        }
        C1HOS c1hos = this.q;
        if (c1hos != null) {
            c1hos.LJII(str, this.o, GameStickerOrientation.VERTICAL, System.currentTimeMillis());
        }
        Fragment fragment = Eh().z;
        if (fragment != null && (c1hotZi = zi()) != null) {
            c1hotZi.LJ(fragment, this, GameStickerScene.PREVIEW);
        }
        xi("loadSticker");
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null) {
            if (this.s == null) {
                xi("attachLayoutStrategy");
                LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = new LivePreviewGameStickerLayoutStrategy(this, c0zvg, this.p);
                this.s = livePreviewGameStickerLayoutStrategy;
                C1HOS c1hos2 = this.q;
                if (c1hos2 != null) {
                    livePreviewGameStickerLayoutStrategy.LJI = c1hos2;
                    livePreviewGameStickerLayoutStrategy.LIZ("attach");
                }
                LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy2 = this.s;
                if (livePreviewGameStickerLayoutStrategy2 != null) {
                    livePreviewGameStickerLayoutStrategy2.LIZIZ(isPortrait());
                }
            }
            xi("observePlayerDataEvent");
            c0zvg.f2669t.observe(this, this.w);
            yi(c0zvg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void yi(X.C0ZVG r6) {
        /*
            r5 = this;
            boolean r0 = r5.f10187t
            if (r0 != 0) goto L72
            boolean r0 = r5.r
            if (r0 == 0) goto L72
            X.1HOT r0 = zi()
            r4 = 0
            r2 = 1
            if (r0 == 0) goto L75
            r0.LIZ()
            X.0KiY r1 = X.C529270KiY.LIZ
            java.lang.String r0 = r5.p
            java.util.Set r0 = r1.LIZIZ(r0)
            if (r0 == 0) goto L75
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto L75
        L25:
            if (r6 == 0) goto L73
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r6.c
            if (r0 == 0) goto L73
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r0.getEventHub()
            if (r0 == 0) goto L73
            androidx.lifecycle.MutableLiveData r3 = r0.getSeiUpdate()
            if (r3 == 0) goto L38
            r4 = 1
        L38:
            r5.f10187t = r4
            X.1HOT r0 = zi()
            if (r0 == 0) goto L56
            r0.getTaskManager()
            X.1ALu r2 = X.C2182191ALu.LIZ
            java.lang.String r1 = r5.p
            if (r3 == 0) goto L51
            java.lang.Object r0 = r3.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L53
        L51:
            java.lang.String r0 = ""
        L53:
            r2.LIZIZ(r1, r0)
        L56:
            if (r3 == 0) goto L5d
            Y.AObserverS277S0100000_51 r0 = r5.v
            r3.observe(r5, r0)
        L5d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "observeSei "
            r1.append(r0)
            boolean r0 = r5.f10187t
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.xi(r0)
        L72:
            return
        L73:
            r3 = 0
            goto L38
        L75:
            boolean r0 = r5.u
            if (r0 == 0) goto L72
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2.yi(X.0ZVG):void");
    }
}
