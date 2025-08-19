package com.bytedance.android.xr.fusion.business;

import X.C1442905e4;
import X.C1812790xAI;
import X.C1814130xCS;
import X.C1815710xF0;
import X.C1816380xG5;
import X.C1816420xG9;
import X.C1816900xGv;
import X.C1817870xIU;
import X.C1817920xIZ;
import X.C1820260xML;
import X.C1820310xMQ;
import X.C1820650xMy;
import X.C1820660xMz;
import X.C1820670xN0;
import X.C1820690xN2;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824690xTU;
import X.C810710VkQ;
import X.InterfaceC1813980xCD;
import X.InterfaceC1815200xEB;
import X.InterfaceC1815360xER;
import X.InterfaceC1816770xGi;
import X.InterfaceC1820700xN3;
import X.InterfaceC1820710xN4;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.business.XrEffectGameView;
import com.bytedance.android.xr.fusion.business.XrGameSceneModel;
import com.bytedance.android.xr.fusion.business.XrGameScenePreview;
import com.bytedance.android.xr.fusion.net.XrGameChangeRequest;
import com.bytedance.android.xr.fusion.net.XrGameCreateRequest;
import com.bytedance.android.xr.fusion.net.XrGameCreateRequestData;
import com.bytedance.android.xr.fusion.net.XrGameEndRequest;
import com.bytedance.android.xr.group.room.AvCallFrequencyChecker;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGamePlayerRole;
import com.bytedance.android.xr.xrsdk_api.model.XrGamingData;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrGameSceneManager {
    public static final /* synthetic */ int LJIJI = 0;
    public final XrRoomInfo LIZ;
    public volatile XrGameSceneModel LIZIZ;
    public final CopyOnWriteArrayList<XrGameSceneModel> LIZJ;
    public volatile XrGameScenePreview LIZLLL;
    public IXrEffectGameRequiredAbility LJ;
    public volatile boolean LJFF;
    public InterfaceC1815360xER LJI;
    public volatile InterfaceC1820700xN3 LJII;
    public long LJIIIIZZ;
    public final InterfaceC1815200xEB LJIIIZ;
    public final Lazy LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public final C1820670xN0 LJIILJJIL;
    public final XrGameSceneManager$roomStateCallback$1 LJIILL;
    public final XrGameSceneManager$messageObservable$1 LJIILLIIL;
    public volatile boolean LJIIZILJ;
    public volatile boolean LJIJ;

    public final boolean LJIIJ() {
        if (LJII() && this.LJFF) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        XrGameSceneModel xrGameSceneModel;
        if (this.LIZIZ == null || ((xrGameSceneModel = this.LIZIZ) != null && xrGameSceneModel.getHasRelease())) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL() {
        if (this.LJIILIIL) {
            this.LJIIIZ.LIZ(Integer.valueOf(this.LJIIJJI), "EFFECT_GAME_MIC_VOLUME");
        }
        this.LJIIIZ.LIZ(Integer.valueOf(this.LJIIL), "EFFECT_GAME_VOLUME");
    }

    public final void LJIILJJIL() {
        C1820690xN2 c1820690xN2LIZ;
        IXrAudioPlayerAbility iXrAudioPlayerAbility;
        XrGameScenePreview xrGameScenePreview = this.LIZLLL;
        if (xrGameScenePreview != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", "onPause", 1);
            XrEffectGameView xrEffectGameView = xrGameScenePreview.LJIIIIZZ;
            if (xrEffectGameView != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", "onPause", 1);
                xrEffectGameView.l = Boolean.FALSE;
                BEFView bEFView = xrEffectGameView.h;
                if (bEFView != null) {
                    bEFView.onPause();
                }
            }
            C1820660xMz c1820660xMz = xrGameScenePreview.LJFF;
            if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null && (iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ) != null) {
                iXrAudioPlayerAbility.pauseAllEffects();
            }
        }
    }

    public final String LJI() {
        if (this.LJIJ) {
            return "co_play_share_video_tab";
        }
        if (!Intrinsics.areEqual(this.LIZ.LJI.getClickFrom(), "action_bar") && !Intrinsics.areEqual(this.LIZ.LJI.getClickFrom(), "friend_online_call_remind") && !Intrinsics.areEqual(this.LIZ.LJI.getClickFrom(), "co_play_game_back_push")) {
            if (this.LIZ.LJI.isInitGameCall()) {
                if (Intrinsics.areEqual(this.LIZ.LJI.getEnterFrom(), "chat")) {
                    return "chat_plus";
                }
                return this.LIZ.LJI.getEnterFrom();
            }
            return "call";
        }
        return this.LIZ.LJI.getClickFrom();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r10 = this;
            com.bytedance.android.xr.fusion.business.XrGameScenePreview r5 = r10.LIZLLL
            if (r5 == 0) goto Lb3
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.String r1 = "XrGameScenePreview_xrgame"
            java.lang.String r0 = "onResume"
            r7 = 0
            r6 = 1
            X.C1822560xQ3.LIZLLL(r2, r7, r1, r0, r6)
            X.0xMz r0 = r5.LJFF
            if (r0 == 0) goto Lae
            java.util.concurrent.CopyOnWriteArrayList<X.0xN5> r0 = r0.LIZLLL
            if (r0 == 0) goto Lae
            java.util.Iterator r9 = r0.iterator()
        L1b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r8 = r9.next()
            r0 = r8
            X.0xN5 r0 = (X.C1820720xN5) r0
            long r1 = r0.LIZ
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L1b
        L32:
            X.0xN5 r8 = (X.C1820720xN5) r8
            if (r8 == 0) goto Lae
            long r0 = r8.LIZJ
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L3c:
            com.bytedance.android.xr.fusion.business.XrEffectGameView r3 = r5.LJIIIIZZ
            if (r3 == 0) goto L69
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onResume, roleId = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XrEffectGameView_xrgame"
            X.C1822560xQ3.LIZLLL(r2, r7, r0, r1, r6)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.l = r0
            com.bytedance.android.xr.xrsdk_api.model.XrGamingData r0 = r3.d
            if (r0 == 0) goto L62
            r0.setRoleId(r4)
        L62:
            com.bef.effectsdk.view.BEFView r0 = r3.h
            if (r0 == 0) goto L69
            r0.onResume()
        L69:
            X.0xMz r0 = r5.LJFF
            if (r0 == 0) goto Lb0
            X.0xN2 r4 = r0.LIZ()
            if (r4 == 0) goto Lb0
            java.util.HashMap<java.lang.String, X.0xNA> r0 = r4.LIZIZ
            java.util.Collection r1 = r0.values()
            java.lang.String r0 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r3 = r1.iterator()
        L82:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r2 = r3.next()
            X.0xNA r2 = (X.C1820770xNA) r2
            int r1 = r2.LIZIZ
            com.bytedance.android.xr.fusion.business.XrGameAudioState r0 = com.bytedance.android.xr.fusion.business.XrGameAudioState.PLAYING
            int r0 = r0.getValue()
            if (r1 == r0) goto La2
            int r1 = r2.LIZIZ
            com.bytedance.android.xr.fusion.business.XrGameAudioState r0 = com.bytedance.android.xr.fusion.business.XrGameAudioState.RESUME
            int r0 = r0.getValue()
            if (r1 != r0) goto L82
        La2:
            com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility r1 = r4.LIZJ
            if (r1 == 0) goto L82
            int r0 = r2.LIZ
            r1.resumeEffect(r0)
            goto L82
        Lac:
            r8 = r7
            goto L32
        Lae:
            r4 = r7
            goto L3c
        Lb0:
            r5.LJ()
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.business.XrGameSceneManager.LJIILL():void");
    }

    public final void LJIL() {
        XrGameInfo gameInfo;
        ArrayList arrayList;
        IXrRTCMsgAbility messageAbility;
        String roomId;
        XrGameSceneModel xrGameSceneModel = this.LIZIZ;
        if (xrGameSceneModel != null && (gameInfo = xrGameSceneModel.getGameInfo()) != null) {
            List<ServerRoomParticipant> listLJIILLIIL = this.LIZ.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()));
            if (listLJIILLIIL != null) {
                ArrayList arrayList2 = new ArrayList();
                for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                    ServerRoomParticipant serverRoomParticipant2 = serverRoomParticipant;
                    if (serverRoomParticipant2.isOnTheCall() || serverRoomParticipant2.isAccepted()) {
                        arrayList2.add(serverRoomParticipant);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((ServerRoomParticipant) it.next()).getUserImUid()));
                }
            } else {
                arrayList = null;
            }
            IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = this.LJ;
            if (iXrEffectGameRequiredAbility != null && (messageAbility = iXrEffectGameRequiredAbility.getMessageAbility()) != null) {
                ServerRoom serverRoom = this.LIZ.LIZJ;
                if (serverRoom != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                messageAbility.sendRTMMessage(null, roomId, arrayList, new XrMsgModel(UUID.randomUUID().toString(), Integer.valueOf(XrMsgType.GAME.getValue()), GsonUtil.toJson(gameInfo), null));
            }
        }
    }

    public final void LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LJIIZILJ = true;
        this.LJIJ = true;
        LJIJJ(new ALambdaS509S0200000_36(this, effect, 6), false);
    }

    public final void LJIIIZ(C1817920xIZ c1817920xIZ) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameSceneManager_xrgame", "injectGameRequiredAbility", 1);
        this.LJ = c1817920xIZ;
        if (LJII() && c1817920xIZ != null) {
            if (this.LJFF) {
                c1817920xIZ.switchScene(XrSceneEnum.INTERACT, XrSceneEnum.CALLING);
            }
            IXrRTCMsgAbility messageAbility = c1817920xIZ.getMessageAbility();
            if (messageAbility != null) {
                messageAbility.addMessageObservable(this.LJIILLIIL);
            }
            XrGameScenePreview xrGameScenePreview = this.LIZLLL;
            if (xrGameScenePreview != null) {
                xrGameScenePreview.LJIIIIZZ(c1817920xIZ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0xN0] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.android.xr.fusion.business.XrGameSceneManager$roomStateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.android.xr.fusion.business.XrGameSceneManager$messageObservable$1] */
    public XrGameSceneManager(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        this.LIZJ = new CopyOnWriteArrayList<>();
        InterfaceC1815200xEB interfaceC1815200xEBLJ = C1815710xF0.LIZJ.LJ();
        this.LJIIIZ = interfaceC1815200xEBLJ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(131));
        this.LJIIJ = lazy;
        this.LJIIJJI = interfaceC1815200xEBLJ.getInt("EFFECT_GAME_MIC_VOLUME", ((IXrConfigFetchApi) lazy.getValue()).LJJIJIL());
        this.LJIIL = interfaceC1815200xEBLJ.getInt("EFFECT_GAME_VOLUME", 60);
        this.LJIILJJIL = new InterfaceC1816770xGi() { // from class: X.0xN0
            @Override // X.InterfaceC1816770xGi
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJII(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIIIZ(BizInfo bizInfo) throws JSONException {
                XrGameInfo game_info;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBizInfoChanged, gameInfo = ");
                if (bizInfo != null) {
                    game_info = bizInfo.getGame_info();
                } else {
                    game_info = null;
                }
                sb.append(game_info);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
                if (bizInfo != null) {
                    XrGameInfo game_info2 = bizInfo.getGame_info();
                    if (game_info2 != null) {
                        this.a.LJJ(game_info2);
                    }
                    if (bizInfo.getGame_info() != null) {
                        return;
                    }
                }
                if (this.a.LJII() && !this.a.LJIJ) {
                    this.a.LJ(false, true, false, AFLambdaS394S0000000_36.get$arr$(15));
                }
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZJ(String str, long j, CameraState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZLLL(String str, long j, RecordState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList;
                XrEffectGameView xrEffectGameView;
                XrEffectGameView xrEffectGameView2;
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList2;
                C1820660xMz c1820660xMz;
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList3;
                Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                XrGameScenePreview xrGameScenePreview = this.a.LIZLLL;
                if (xrGameScenePreview != null) {
                    int i2 = C1812770xAG.LIZ[updateAction.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2 && (c1820660xMz = xrGameScenePreview.LJFF) != null && (copyOnWriteArrayList3 = c1820660xMz.LIZLLL) != null) {
                            CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList3, (Function1) new ALambdaS34S0000100_36(j, 0));
                            return;
                        }
                        return;
                    }
                    if (xrGameScenePreview.LJIIIIZZ != null && (xrEffectGameView = xrGameScenePreview.LJIIIIZZ) != null && xrEffectGameView.LIZLLL() && (xrEffectGameView2 = xrGameScenePreview.LJIIIIZZ) != null && !xrEffectGameView2.LJ()) {
                        C1820660xMz c1820660xMz2 = xrGameScenePreview.LJFF;
                        if (c1820660xMz2 == null || (copyOnWriteArrayList2 = c1820660xMz2.LIZLLL) == null) {
                            return;
                        }
                        copyOnWriteArrayList2.add(new C1820720xN5(j, XrGamePlayerRole.GUSETER.getValue()));
                        return;
                    }
                    C1820660xMz c1820660xMz3 = xrGameScenePreview.LJFF;
                    if (c1820660xMz3 == null || (copyOnWriteArrayList = c1820660xMz3.LIZLLL) == null) {
                        return;
                    }
                    copyOnWriteArrayList.add(new C1820720xN5(j, XrGamePlayerRole.LOADING.getValue()));
                }
            }
        };
        this.LJIILL = new InterfaceC1813980xCD() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$roomStateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                if (toState == RoomState.ONTHECALL) {
                    C1822620xQ9.LIZ(new ALambdaS867S0100000_36(this.a, BuildConfig.VERSION_CODE));
                }
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
            }
        };
        this.LJIILLIIL = new IXrMsgObservable() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$messageObservable$1
            @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
            public final void onRTMMsgSendResult(long j, int i, String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
            public final void onReceiveSEISyncInfo(VoipSEISyncInfo voipSEISyncInfo, boolean z) {
                Intrinsics.checkNotNullParameter(voipSEISyncInfo, "voipSEISyncInfo");
            }

            @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
            public final void onReceiveRTMInfo(XrMsgModel model, String str, boolean z) {
                Intrinsics.checkNotNullParameter(model, "model");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveRTMInfo, model.type = ");
                sb.append(model.getType());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
                Integer type = model.getType();
                int value = XrMsgType.GAME.getValue();
                if (type != null && type.intValue() == value) {
                    try {
                        String content = model.getContent();
                        if (content != null) {
                            C1822620xQ9.LJ(new ALambdaS561S0200000_36(this.a, (XrGameInfo) GsonUtil.fromJson(content, XrGameInfo.class), 48));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.XrGameSceneManager$messageObservable$1", "orec1rtmi", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
    }

    public final void LJJI(boolean z) {
        XrGameScenePreview xrGameScenePreview = this.LIZLLL;
        if (xrGameScenePreview != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMyCameraState, cameraOpen = ");
            sb.append(z);
            sb.append(", currentStage=");
            sb.append(xrGameScenePreview.LJIILJJIL);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
            if (xrGameScenePreview.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue()) {
                if (z) {
                    IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = xrGameScenePreview.LJIILIIL;
                    if (iXrEffectGameRequiredAbility != null) {
                        iXrEffectGameRequiredAbility.getEffectHandler(new ALambdaS920S0100000_36(xrGameScenePreview, 32));
                    }
                    C1820660xMz c1820660xMz = xrGameScenePreview.LJFF;
                    if (c1820660xMz != null && c1820660xMz.LJFF && xrGameScenePreview.LJIILL == 15) {
                        xrGameScenePreview.LJIILL = 30;
                        IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility2 = xrGameScenePreview.LJIILIIL;
                        if (iXrEffectGameRequiredAbility2 != null) {
                            iXrEffectGameRequiredAbility2.updateCaptureFps(30);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xrGameScenePreview.LJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(long r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.business.XrGameSceneManager.LJIIJJI(long):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.xr.fusion.business.XrGameSceneManager$onFirstInitGameView$1] */
    public final void LJIILIIL(XrGameSceneModel xrGameSceneModel) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (xrGameSceneModel == null) {
            return;
        }
        XrGameScenePreview xrGameScenePreview = new XrGameScenePreview(XQContext.INSTANCE.getContextSecurity(), this.LIZ, new InterfaceC1820710xN4() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$onFirstInitGameView$1
            @Override // X.InterfaceC1820710xN4
            public final boolean LJ() {
                return this.LIZ.LJIJ;
            }

            @Override // X.InterfaceC1820710xN4
            public final void LJI() {
                C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 120));
            }

            @Override // X.InterfaceC1820710xN4
            public final void LJII() {
                if (this.LIZ.LJIIJJI(XrUserManager.LIZJ())) {
                    this.LIZ.LJIL();
                }
            }

            @Override // X.InterfaceC1820710xN4
            public final void LIZLLL(Function1<? super Boolean, Unit> result) {
                InterfaceC1820700xN3 interfaceC1820700xN3;
                Intrinsics.checkNotNullParameter(result, "result");
                if ((!this.LIZ.LIZ.LJJIFFI() || this.LIZ.LIZ.LJI.getHasClickAccept()) && (interfaceC1820700xN3 = this.LIZ.LJII) != null) {
                    interfaceC1820700xN3.LIZLLL(result);
                }
            }

            @Override // X.InterfaceC1820710xN4
            public final void LIZIZ(Function1 sendMessage, boolean z) {
                Intrinsics.checkNotNullParameter(sendMessage, "sendMessage");
                InterfaceC1820700xN3 interfaceC1820700xN3 = this.LIZ.LJII;
                if (interfaceC1820700xN3 != null) {
                    interfaceC1820700xN3.LIZIZ(sendMessage, z);
                }
            }

            @Override // X.InterfaceC1820710xN4
            public final void LIZ(Effect effect, boolean z) {
                if (this.LIZ.LIZ.LJJIFFI() && !this.LIZ.LIZ.LJI.getHasClickAccept()) {
                    return;
                }
                InterfaceC1820700xN3 interfaceC1820700xN3 = this.LIZ.LJII;
                if (interfaceC1820700xN3 != null) {
                    interfaceC1820700xN3.LIZ(effect, z);
                }
                if (this.LIZ.LJIIJJI(XrUserManager.LIZJ())) {
                    this.LIZ.LJIL();
                }
            }

            @Override // X.InterfaceC1820710xN4
            public final void LIZJ(Boolean bool, boolean z) {
                InterfaceC1820700xN3 interfaceC1820700xN3;
                if (!this.LIZ.LJII()) {
                    z = false;
                }
                if (this.LIZ.LJIIZILJ) {
                    return;
                }
                if ((!this.LIZ.LIZ.LJJIFFI() || this.LIZ.LIZ.LJI.getHasClickAccept()) && (interfaceC1820700xN3 = this.LIZ.LJII) != null) {
                    interfaceC1820700xN3.LIZJ(bool, z);
                }
            }

            @Override // X.InterfaceC1820710xN4
            public final void LJFF(String gameId, Function1 callback, boolean z) {
                Intrinsics.checkNotNullParameter(gameId, "gameId");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.LJFF(gameId, callback, z);
            }
        });
        ViewGroup.LayoutParams layoutParams = null;
        if (xrGameScenePreview.LJIIIZ == null) {
            xrGameScenePreview.LJIIIZ = LayoutInflater.from(xrGameScenePreview.LIZ).inflate(R.layout.__res_0x7f0d452d, (ViewGroup) null);
        }
        View view = xrGameScenePreview.LJIIIZ;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uf8);
        } else {
            viewGroup = null;
        }
        xrGameScenePreview.LJIIJ = viewGroup;
        View view2 = xrGameScenePreview.LJIIIZ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jq8);
        } else {
            viewGroup2 = null;
        }
        xrGameScenePreview.LJIIJJI = viewGroup2;
        View view3 = xrGameScenePreview.LJIIIZ;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kz__res_0x7f0a4a8b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        xrGameScenePreview.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = (int) (((((Number) xrGameScenePreview.LIZLLL.getValue()).floatValue() - C1814130xCS.LIZ(Float.valueOf(36.0f)).floatValue()) / 2.0f) + C1814130xCS.LIZ(Float.valueOf(36.0f)).floatValue());
        }
        xrGameScenePreview.LJIIJ();
        xrGameSceneModel.addXrGameInfoCallback(xrGameScenePreview);
        xrGameScenePreview.LJIIIIZZ(this.LJ);
        this.LIZLLL = xrGameScenePreview;
    }

    public final void LJIJI(boolean z) {
        boolean z2;
        boolean z3;
        Effect effectLIZ;
        String roomId;
        Long gameId;
        View view;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show, animate = ");
        sb.append(z);
        sb.append(", isEffectGameViewShown = ");
        sb.append(this.LJFF);
        sb.append(", effectGameContainer = ");
        if (this.LJII != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        xrRtcLogger.LJI("XrGameSceneManager_xrgame", StringBuilderCache.release(sb));
        if (this.LIZ.LJJIFFI() && !this.LIZ.LJI.getHasClickAccept()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!this.LJFF && this.LJII != null && !z3) {
            InterfaceC1820700xN3 interfaceC1820700xN3 = this.LJII;
            String roomId2 = null;
            if (interfaceC1820700xN3 != null) {
                XrGameScenePreview xrGameScenePreview = this.LIZLLL;
                if (xrGameScenePreview != null) {
                    view = xrGameScenePreview.LJIIIZ;
                } else {
                    view = null;
                }
                interfaceC1820700xN3.LJI(view);
            }
            XrGameScenePreview xrGameScenePreview2 = this.LIZLLL;
            if (xrGameScenePreview2 != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", "show", 1);
                if (xrGameScenePreview2.LJIILJJIL == XrGameInfo.XrGameStage.PREPARE.getValue()) {
                    xrGameScenePreview2.LIZJ.LIZJ(Boolean.FALSE, true);
                }
            }
            XrGameSceneModel xrGameSceneModel = this.LIZIZ;
            if (xrGameSceneModel != null && (gameId = xrGameSceneModel.getGameId()) != null) {
                effectLIZ = C1820310xMQ.LIZ.LIZ(String.valueOf(gameId.longValue()));
            } else {
                effectLIZ = null;
            }
            InterfaceC1820700xN3 interfaceC1820700xN32 = this.LJII;
            if (interfaceC1820700xN32 != null) {
                interfaceC1820700xN32.onSwitchPanel(true);
            }
            InterfaceC1820700xN3 interfaceC1820700xN33 = this.LJII;
            if (interfaceC1820700xN33 != null) {
                interfaceC1820700xN33.LJIIIZ(effectLIZ, z, null);
            }
            IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = this.LJ;
            if (iXrEffectGameRequiredAbility != null) {
                iXrEffectGameRequiredAbility.switchScene(XrSceneEnum.INTERACT, null);
            }
            this.LJFF = true;
            LJIILL();
            if (this.LIZ.LJI.isInitGameCall() && !this.LIZ.LJIIIZ().LJ() && this.LIZ.LJI.getShowMicGuide()) {
                this.LIZ.LJI.setShowMicGuide(false);
                XrToast xrToast = XrToast.a;
                ServerRoom serverRoom = this.LIZ.LIZJ;
                if (serverRoom != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f11ba83, ToastType.TYPE_NORMAL, null, 8);
            }
            if (!LJIIJJI(XrUserManager.LIZJ())) {
                String strLJI = LJI();
                C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                ServerRoom serverRoom2 = this.LIZ.LIZJ;
                if (serverRoom2 != null) {
                    roomId2 = serverRoom2.getRoomId();
                }
                C1820650xMy.LIZIZ(roomId2, strLJI);
            }
        }
    }

    public final synchronized void LJJ(XrGameInfo xrGameInfo) {
        String roomId;
        XrGameSceneModel next;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEffectGameInfo, gameInfo = ");
        sb.append(xrGameInfo);
        String roomId2 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
        if (this.LIZIZ == null) {
            Iterator<XrGameSceneModel> it = this.LIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    XrGameInfo gameInfo = next.getGameInfo();
                    if (gameInfo != null && gameInfo.getGame_unique_id() == xrGameInfo.getGame_unique_id()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            XrGameSceneModel xrGameSceneModel = next;
            if (xrGameSceneModel != null && xrGameSceneModel.getHasRelease()) {
                return;
            }
            XrGameSceneModel xrGameSceneModel2 = new XrGameSceneModel();
            if (xrGameInfo != null) {
                xrGameSceneModel2.updateGameInfo(xrGameInfo);
            }
            xrGameSceneModel2.setOwner(false);
            this.LIZJ.add(xrGameSceneModel2);
            this.LIZIZ = xrGameSceneModel2;
            InterfaceC1815360xER interfaceC1815360xER = this.LJI;
            if (interfaceC1815360xER != null) {
                interfaceC1815360xER.LIZ(InteractState.EFFECT_GAME.getValue());
            }
            if (this.LJII != null) {
                long jLIZJ = XrUserManager.LIZJ();
                Long gameSceneOwner = xrGameInfo.getGameSceneOwner();
                if (gameSceneOwner == null || jLIZJ != gameSceneOwner.longValue()) {
                    LJIILIIL(this.LIZIZ);
                    if (this.LIZLLL != null) {
                        LJIJI(true);
                    }
                }
            }
            C1817870xIU c1817870xIU = this.LIZ.LJIJJ;
            if (!c1817870xIU.q) {
                c1817870xIU.q = true;
                c1817870xIU.LJIIIIZZ();
            }
            C1820650xMy c1820650xMy = C1820650xMy.LIZ;
            ServerRoom serverRoom = this.LIZ.LIZJ;
            if (serverRoom != null) {
                roomId2 = serverRoom.getRoomId();
            }
            C1820650xMy.LIZLLL(roomId2);
        } else {
            XrGameSceneModel xrGameSceneModel3 = this.LIZIZ;
            if (xrGameSceneModel3 != null && xrGameSceneModel3.getGameInfo() != null) {
                XrGameSceneModel xrGameSceneModel4 = this.LIZIZ;
                if (xrGameSceneModel4 != null) {
                    xrGameSceneModel4.updateGameInfo(xrGameInfo);
                }
            } else {
                Long gameSceneOwner2 = xrGameInfo.getGameSceneOwner();
                long jLIZJ2 = XrUserManager.LIZJ();
                if (gameSceneOwner2 != null && gameSceneOwner2.longValue() == jLIZJ2) {
                    this.LJIIIIZZ = SystemClock.elapsedRealtime();
                    LJIL();
                    InterfaceC1815360xER interfaceC1815360xER2 = this.LJI;
                    if (interfaceC1815360xER2 != null) {
                        interfaceC1815360xER2.LIZ(InteractState.EFFECT_GAME.getValue());
                    }
                    String strLJI = LJI();
                    C1817870xIU c1817870xIU2 = this.LIZ.LJIJJ;
                    if (!c1817870xIU2.q) {
                        c1817870xIU2.q = true;
                        c1817870xIU2.LJIIIIZZ();
                    }
                    C1820650xMy c1820650xMy2 = C1820650xMy.LIZ;
                    ServerRoom serverRoom2 = this.LIZ.LIZJ;
                    if (serverRoom2 != null) {
                        roomId = serverRoom2.getRoomId();
                    } else {
                        roomId = null;
                    }
                    C1820650xMy.LIZIZ(roomId, strLJI);
                    ServerRoom serverRoom3 = this.LIZ.LIZJ;
                    if (serverRoom3 != null) {
                        roomId2 = serverRoom3.getRoomId();
                    }
                    C1820650xMy.LJ(roomId2, strLJI);
                }
                XrGameSceneModel xrGameSceneModel5 = this.LIZIZ;
                if (xrGameSceneModel5 != null) {
                    xrGameSceneModel5.updateGameInfo(xrGameInfo);
                }
            }
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide, animate = ");
        sb.append(z);
        sb.append(", isEffectGameViewShown = ");
        sb.append(this.LJFF);
        xrRtcLogger.LJI("XrGameSceneManager_xrgame", StringBuilderCache.release(sb));
        if (this.LJFF && this.LJII != null) {
            if (!z2) {
                InterfaceC1820700xN3 interfaceC1820700xN3 = this.LJII;
                if (interfaceC1820700xN3 != null) {
                    interfaceC1820700xN3.onSwitchPanel(false);
                }
                InterfaceC1820700xN3 interfaceC1820700xN32 = this.LJII;
                if (interfaceC1820700xN32 != null) {
                    interfaceC1820700xN32.LJIIJ(z, null);
                }
                IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = this.LJ;
                if (iXrEffectGameRequiredAbility != null) {
                    iXrEffectGameRequiredAbility.switchScene(XrSceneEnum.CALLING, XrSceneEnum.INTERACT);
                }
            } else {
                InterfaceC1820700xN3 interfaceC1820700xN33 = this.LJII;
                if (interfaceC1820700xN33 != null) {
                    interfaceC1820700xN33.LJIIJ(z, null);
                }
            }
            XrGameScenePreview xrGameScenePreview = this.LIZLLL;
            if (xrGameScenePreview != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", "hide", 1);
                if (xrGameScenePreview.LJIILJJIL == XrGameInfo.XrGameStage.PREPARE.getValue()) {
                    xrGameScenePreview.LIZJ.LIZJ(null, false);
                }
            }
            this.LJFF = false;
            LJIILJJIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.xr.fusion.business.XrGameSceneManager$showEffectGamePage$2] */
    public final synchronized void LJIJJ(final Function1 onGameInfoReady, boolean z) {
        long jLongValue;
        C1816900xGv roomMetaData;
        Long lLJIIL;
        Intrinsics.checkNotNullParameter(onGameInfoReady, "onGameInfoReady");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showEffectGamePage, animate = ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
        if (this.LIZIZ == null) {
            XrGameSceneModel xrGameSceneModel = new XrGameSceneModel();
            xrGameSceneModel.setOwner(true);
            this.LIZJ.add(xrGameSceneModel);
            this.LIZIZ = xrGameSceneModel;
            ServerRoom serverRoom = this.LIZ.LIZJ;
            if (serverRoom != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (lLJIIL = roomMetaData.LJIIL()) != null) {
                jLongValue = lLJIIL.longValue();
            } else {
                jLongValue = 0;
            }
            C1816380xG5.LIZ(jLongValue, new C1816420xG9<ResultData<XrGameInfo>>() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$showEffectGamePage$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(true);
                }

                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    C1822620xQ9.LJFF(500L, new ALambdaS867S0100000_36(this, 122));
                    onGameInfoReady.invoke(Boolean.FALSE);
                }

                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onSuccess(Object obj, List list) {
                    XrGameInfo xrGameInfo;
                    ResultData resultData = (ResultData) obj;
                    if (resultData != null && (xrGameInfo = (XrGameInfo) resultData.getData()) != null) {
                        this.LJJ(xrGameInfo);
                    }
                    onGameInfoReady.invoke(Boolean.TRUE);
                }
            });
            LJIILIIL(this.LIZIZ);
        } else {
            onGameInfoReady.invoke(Boolean.TRUE);
        }
        LJIJI(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LIZ(InterfaceC1820700xN3 interfaceC1820700xN3, boolean z) {
        View view;
        boolean z2;
        Long gameId;
        XrGameScenePreview xrGameScenePreview;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachGameContainer, effectGameContainer = ");
        sb.append(interfaceC1820700xN3);
        sb.append(", isFromFloatWindow = ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
        if (Intrinsics.areEqual(interfaceC1820700xN3, this.LJII)) {
            return;
        }
        this.LJII = interfaceC1820700xN3;
        if (interfaceC1820700xN3 == null) {
            this.LJFF = false;
            return;
        }
        if (this.LIZLLL == null && this.LIZIZ == null) {
            return;
        }
        XrGameScenePreview xrGameScenePreview2 = this.LIZLLL;
        if (xrGameScenePreview2 != null) {
            view = xrGameScenePreview2.LJIIIZ;
        } else {
            view = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("attachGameContainer, gameView = ");
        if (view != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb2), 1);
        if (view == null) {
            if (this.LIZIZ != null) {
                LJIILIIL(this.LIZIZ);
            }
            if (this.LIZLLL != null) {
                LJIJI(true);
            }
        } else {
            C1822360xPj.LIZ(view);
            if (z && (xrGameScenePreview = this.LIZLLL) != null) {
                xrGameScenePreview.LJIIIZ();
            }
            LJIJI(true);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            XrGameSceneModel xrGameSceneModel = this.LIZIZ;
            if (xrGameSceneModel != null && (gameId = xrGameSceneModel.getGameId()) != null) {
                LJFF(String.valueOf(gameId.longValue()), new ALambdaS885S0100000_1(objectRef, (Ref.ObjectRef<Effect>) 27), false);
            }
            interfaceC1820700xN3.LJII();
            interfaceC1820700xN3.LIZ((Effect) objectRef.element, true);
            this.LJFF = true;
        }
    }

    public final void LJIIZILJ(final Function1 onGameApply, final Effect effect) throws JSONException {
        Long lValueOf;
        boolean z;
        String roomId;
        long jLongValue;
        C1816900xGv roomMetaData;
        Long lLJIIL;
        XrGameInfo gameInfo;
        XrGamingData game_data;
        Long game_room_id;
        long jLongValue2;
        C1816900xGv roomMetaData2;
        Long lLJIIL2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onGameApply, "onGameApply");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestApplyEffectGame, effect = ");
        sb.append(effect.getName());
        sb.append(", currentStage = ");
        XrGameScenePreview xrGameScenePreview = this.LIZLLL;
        if (xrGameScenePreview != null) {
            lValueOf = Long.valueOf(xrGameScenePreview.LJIILJJIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        xrRtcLogger.LJI("XrGameSceneManager_xrgame", StringBuilderCache.release(sb));
        XrGameScenePreview xrGameScenePreview2 = this.LIZLLL;
        if (xrGameScenePreview2 != null && xrGameScenePreview2.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            XrGameSceneModel xrGameSceneModel = this.LIZIZ;
            if (xrGameSceneModel != null && (gameInfo = xrGameSceneModel.getGameInfo()) != null && (game_data = gameInfo.getGame_data()) != null && (game_room_id = game_data.getGame_room_id()) != null) {
                long jLongValue3 = game_room_id.longValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeEffectGame, gameRoomId = ");
                sb2.append(jLongValue3);
                sb2.append(", effect = ");
                sb2.append(effect.getName());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb2), 1);
                final String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (AvCallFrequencyChecker.LIZ(string, true)) {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    String gameName = C1812790xAI.LIZIZ(effect);
                    long jLIZ = C810710VkQ.LIZ(effect.getEffectId());
                    ServerRoom serverRoom = this.LIZ.LIZJ;
                    if (serverRoom != null && (roomMetaData2 = serverRoom.getRoomMetaData()) != null && (lLJIIL2 = roomMetaData2.LJIIL()) != null) {
                        jLongValue2 = lLJIIL2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    C1816420xG9<ResultData<XrGameInfo>> c1816420xG9 = new C1816420xG9<ResultData<XrGameInfo>>() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$changeEffectGame$2
                        @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                        public final void onSuccess(Object obj, List list) {
                            ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                            AvCallFrequencyChecker.LIZIZ(string, new ALambdaS113S0400000_36((ResultData) obj, (ResultData<XrGameInfo>) onGameApply, (Function1<? super Boolean, Unit>) effect, (Effect) this, (XrGameSceneManager) 0), true);
                        }

                        @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                        public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                            String roomId2;
                            Intrinsics.checkNotNullParameter(errorData, "errorData");
                            super.onError(errorData, list);
                            ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                            AvCallFrequencyChecker.LIZIZ(string, AFLambdaS394S0000000_36.get$arr$(13), false);
                            C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                            String effectId = effect.getEffectId();
                            String name = effect.getName();
                            ServerRoom serverRoom2 = this.LIZ.LIZJ;
                            if (serverRoom2 != null) {
                                roomId2 = serverRoom2.getRoomId();
                            } else {
                                roomId2 = null;
                            }
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            String strValueOf = String.valueOf(errorData.LIZ);
                            String strValueOf2 = String.valueOf(errorData.LIZLLL);
                            Long lValueOf2 = Long.valueOf(jElapsedRealtime2);
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            if (roomId2 != null) {
                                try {
                                    jSONObject.put("room_id", roomId2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lcgachares", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            if (effectId != null) {
                                jSONObject.put("game_id", effectId);
                            }
                            if (name != null) {
                                jSONObject.put("game_name", name);
                            }
                            jSONObject.put("is_success", "0");
                            if (strValueOf != null) {
                                jSONObject.put("error_code", strValueOf);
                            }
                            if (strValueOf2 != null) {
                                jSONObject.put("error_interval_code", strValueOf2);
                            }
                            if (lValueOf2 != null) {
                                jSONObject.put("duration", lValueOf2.longValue());
                            }
                            C1820650xMy.LJFF(c1820650xMy, "rtv_effect_game_dev_change_result", jSONObject, jSONObject2);
                            onGameApply.invoke(Boolean.FALSE);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(true);
                        }
                    };
                    if (gameName == null) {
                        gameName = effect.getName();
                    }
                    Intrinsics.checkNotNullParameter(gameName, "gameName");
                    XrGameChangeRequest xrGameChangeRequest = new XrGameChangeRequest(Long.valueOf(jLongValue2), Long.valueOf(jLongValue3), null, GsonUtil.toJson(new XrGameCreateRequestData(jLIZ, gameName)));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestGameChange ");
                    sb3.append(xrGameChangeRequest);
                    C1822560xQ3.LIZLLL(xrRtcLogger, "XrGameApiManager", StringBuilderCache.release(sb3), null, 4);
                    Lazy lazy = XQNetworkUtils.LIZ;
                    XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "maya/game_together/change/v1/", new ArrayList(), xrGameChangeRequest, c1816420xG9, new TypeToken<ResultData<XrGameInfo>>() { // from class: X.0xN7
                    }.getType(), false, 192);
                    return;
                }
                return;
            }
            return;
        }
        final String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String gameName2 = C1812790xAI.LIZIZ(effect);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("applyEffectGame, effect = ");
        sb4.append(effect.getName());
        sb4.append(", requestName = ");
        sb4.append(gameName2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb4), 1);
        C1820650xMy c1820650xMy = C1820650xMy.LIZ;
        String effectId = effect.getEffectId();
        String name = effect.getName();
        ServerRoom serverRoom2 = this.LIZ.LIZJ;
        if (serverRoom2 != null) {
            roomId = serverRoom2.getRoomId();
        } else {
            roomId = null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lcgac", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (effectId != null) {
            jSONObject.put("game_id", effectId);
        }
        if (name != null) {
            jSONObject.put("game_name", name);
        }
        C1820650xMy.LJFF(c1820650xMy, "rtv_effect_game_dev_create", jSONObject, jSONObject2);
        if (AvCallFrequencyChecker.LIZ(string2, true)) {
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long jLIZ2 = C810710VkQ.LIZ(effect.getEffectId());
            if (gameName2 == null) {
                gameName2 = effect.getName();
            }
            ServerRoom serverRoom3 = this.LIZ.LIZJ;
            if (serverRoom3 != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null && (lLJIIL = roomMetaData.LJIIL()) != null) {
                jLongValue = lLJIIL.longValue();
            } else {
                jLongValue = 0;
            }
            C1816420xG9<ResultData<XrGameInfo>> c1816420xG92 = new C1816420xG9<ResultData<XrGameInfo>>() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$applyEffectGame$2
                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onSuccess(Object obj, List list) {
                    final ResultData resultData = (ResultData) obj;
                    ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                    String str = string2;
                    final XrGameSceneManager xrGameSceneManager = this;
                    final Effect effect2 = effect;
                    final long j = jElapsedRealtime2;
                    final Function1<Boolean, Unit> function1 = onGameApply;
                    AvCallFrequencyChecker.LIZIZ(str, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.fusion.business.XrGameSceneManager$applyEffectGame$2$onSuccess$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                            XrGameInfo data;
                            String roomId2;
                            String roomId3;
                            bool.booleanValue();
                            ResultData<XrGameInfo> resultData2 = resultData;
                            if (resultData2 != null && (data = resultData2.getData()) != null) {
                                XrGameSceneManager xrGameSceneManager2 = xrGameSceneManager;
                                Effect effect3 = effect2;
                                long j2 = j;
                                Function1<Boolean, Unit> function12 = function1;
                                String strLJI = xrGameSceneManager2.LJI();
                                C1820650xMy c1820650xMy2 = C1820650xMy.LIZ;
                                ServerRoom serverRoom4 = xrGameSceneManager2.LIZ.LIZJ;
                                if (serverRoom4 != null) {
                                    roomId2 = serverRoom4.getRoomId();
                                } else {
                                    roomId2 = null;
                                }
                                String name2 = effect3.getName();
                                JSONObject jSONObject3 = new JSONObject();
                                JSONObject jSONObject4 = new JSONObject();
                                if (roomId2 != null) {
                                    try {
                                        jSONObject3.put("room_id", roomId2);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.mon.xre", "lgatak", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                if (strLJI != null) {
                                    jSONObject3.put("from_method", strLJI);
                                }
                                if (name2 != null) {
                                    jSONObject3.put("game_name", name2);
                                }
                                C1820650xMy.LJFF(c1820650xMy2, "livesdk_co_play_game_take", jSONObject3, jSONObject4);
                                String effectId2 = effect3.getEffectId();
                                String name3 = effect3.getName();
                                ServerRoom serverRoom5 = xrGameSceneManager2.LIZ.LIZJ;
                                if (serverRoom5 != null) {
                                    roomId3 = serverRoom5.getRoomId();
                                } else {
                                    roomId3 = null;
                                }
                                C1820650xMy.LIZ(roomId3, effectId2, name3, ProfileManager.VERSION, null, null, Long.valueOf(SystemClock.elapsedRealtime() - j2), 432);
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("applyEffectGame, result = ");
                                sb5.append(data);
                                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb5), 1);
                                xrGameSceneManager2.LJJ(data);
                                function12.invoke(Boolean.TRUE);
                            }
                            return Unit.INSTANCE;
                        }
                    }, true);
                }

                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                    AvCallFrequencyChecker.LIZIZ(string2, AFLambdaS394S0000000_36.get$arr$(12), false);
                    XrGameSceneModel xrGameSceneModel2 = this.LIZIZ;
                    String roomId2 = null;
                    if (xrGameSceneModel2 != null) {
                        xrGameSceneModel2.mockOperation(XrGameSceneModel.MockType.CANCEL_APPLY, null);
                    }
                    C1820650xMy c1820650xMy2 = C1820650xMy.LIZ;
                    String effectId2 = effect.getEffectId();
                    String name2 = effect.getName();
                    ServerRoom serverRoom4 = this.LIZ.LIZJ;
                    if (serverRoom4 != null) {
                        roomId2 = serverRoom4.getRoomId();
                    }
                    C1820650xMy.LIZ(roomId2, effectId2, name2, "0", String.valueOf(errorData.LIZ), String.valueOf(errorData.LIZLLL), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), 384);
                    onGameApply.invoke(Boolean.FALSE);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                }
            };
            Intrinsics.checkNotNullParameter(gameName2, "gameName");
            XrGameCreateRequest xrGameCreateRequest = new XrGameCreateRequest(Long.valueOf(jLongValue), null, GsonUtil.toJson(new XrGameCreateRequestData(jLIZ2, gameName2)));
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("requestCreateGame ");
            sb5.append(xrGameCreateRequest);
            C1822560xQ3.LIZLLL(xrRtcLogger2, "XrGameApiManager", StringBuilderCache.release(sb5), null, 4);
            Lazy lazy2 = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "maya/game_together/create/v1/", new ArrayList(), xrGameCreateRequest, c1816420xG92, new TypeToken<ResultData<XrGameInfo>>() { // from class: X.0xN6
            }.getType(), false, 192);
        }
        XrGameSceneModel xrGameSceneModel2 = this.LIZIZ;
        if (xrGameSceneModel2 == null) {
            return;
        }
        xrGameSceneModel2.mockOperation(XrGameSceneModel.MockType.APPLY, effect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.03Bi] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final java.lang.String r3, final kotlin.jvm.functions.Function1 r4, boolean r5) {
        /*
            r2 = this;
            if (r5 == 0) goto Lc
            X.0xMQ r0 = X.C1820310xMQ.LIZ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ(r3)
            r4.invoke(r0)
        Lb:
            return
        Lc:
            X.0xMQ r1 = X.C1820310xMQ.LIZ
            monitor-enter(r1)
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r0 = X.C1820310xMQ.LIZIZ     // Catch: java.lang.Throwable -> L40
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L40
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L20
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L40
            if (r0 != 0) goto L20
            goto L22
        L20:
            r0 = 1
            goto L23
        L22:
            r0 = 0
        L23:
            r0 = r0 ^ 1
            monitor-exit(r1)
            if (r0 != 0) goto L38
            X.03Bi r0 = new X.03Bi
            r0.<init>()
            r1.LIZIZ(r0)
            X.0xN3 r0 = r2.LJII
            if (r0 == 0) goto Lb
            r0.LJFF()
            return
        L38:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r1.LIZ(r3)
            r4.invoke(r0)
            return
        L40:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.business.XrGameSceneManager.LJFF(java.lang.String, kotlin.jvm.functions.Function1, boolean):void");
    }

    public final void LIZJ(Integer num, boolean z, boolean z2, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrGameScenePreview xrGameScenePreview = this.LIZLLL;
        boolean z3 = true;
        if (xrGameScenePreview != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release, endReason = ");
            sb.append(num);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
            long j = xrGameScenePreview.LJIILJJIL;
            if (j != XrGameInfo.XrGameStage.PREPARE.getValue() && j == XrGameInfo.XrGameStage.GAMING.getValue()) {
                xrGameScenePreview.LJI(num);
            }
            xrGameScenePreview.LJFF = null;
            xrGameScenePreview.LJII.clear();
        }
        if (num == null || num.intValue() != 260) {
            z3 = false;
        }
        LJ(z, z2, z3, callback);
    }

    public final void LJ(boolean z, boolean z2, boolean z3, final Function1<? super Boolean, Unit> function1) throws JSONException {
        XrGameSceneModel xrGameSceneModel;
        boolean z4;
        String roomId;
        String str;
        XrGameSceneModel xrGameSceneModel2;
        XrGameInfo gameInfo;
        Long game_room_id;
        View view;
        View view2;
        XrGameSceneModel xrGameSceneModel3;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishGameScene, syncData = ");
        sb.append(z);
        sb.append(", animate = ");
        sb.append(z2);
        int i = 1;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
        if (this.LIZIZ == null || ((xrGameSceneModel = this.LIZIZ) != null && xrGameSceneModel.getHasRelease())) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", "finishGameScene, has release", 1);
            return;
        }
        LJIIIIZZ(z2, z3);
        XrGameScenePreview xrGameScenePreview = this.LIZLLL;
        if (xrGameScenePreview != null) {
            xrGameScenePreview.LJIIIIZZ(null);
        }
        XrGameScenePreview xrGameScenePreview2 = this.LIZLLL;
        if (xrGameScenePreview2 != null && (xrGameSceneModel3 = this.LIZIZ) != null) {
            xrGameSceneModel3.removeXrGameInfoCallback(xrGameScenePreview2);
        }
        if (this.LIZ.LJI.getCallStartPoint() == 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        String strLJI = LJI();
        C1817870xIU c1817870xIU = this.LIZ.LJIJJ;
        if (c1817870xIU.q) {
            c1817870xIU.q = false;
            c1817870xIU.LJIIIIZZ();
        }
        C1820650xMy c1820650xMy = C1820650xMy.LIZ;
        ServerRoom serverRoom = this.LIZ.LIZJ;
        if (serverRoom != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z4);
        XrGameScenePreview xrGameScenePreview3 = this.LIZLLL;
        if (xrGameScenePreview3 != null) {
            str = xrGameScenePreview3.LJ;
        } else {
            str = null;
        }
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - this.LJIIIIZZ);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgapagove", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (strLJI != null) {
            jSONObject.put("from_method", strLJI);
        }
        if (str != null) {
            jSONObject.put("game_name", str);
        }
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                i = 0;
            }
            jSONObject.put("is_answer", i);
        }
        if (lValueOf != null) {
            jSONObject.put("duration", lValueOf.longValue());
        }
        C1820650xMy.LJFF(c1820650xMy, "livesdk_co_game_page_over", jSONObject, jSONObject2);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        xrRtcLogger2.LJI("XrGameSceneManager_xrgame", "stop");
        LJIILLIIL();
        InterfaceC1820700xN3 interfaceC1820700xN3 = this.LJII;
        if (interfaceC1820700xN3 != null) {
            XrGameScenePreview xrGameScenePreview4 = this.LIZLLL;
            if (xrGameScenePreview4 != null) {
                view2 = xrGameScenePreview4.LJIIIZ;
            } else {
                view2 = null;
            }
            interfaceC1820700xN3.LJIIJJI(view2);
        }
        InterfaceC1820700xN3 interfaceC1820700xN32 = this.LJII;
        if (interfaceC1820700xN32 != null) {
            XrGameScenePreview xrGameScenePreview5 = this.LIZLLL;
            if (xrGameScenePreview5 != null) {
                view = xrGameScenePreview5.LJIIIZ;
            } else {
                view = null;
            }
            interfaceC1820700xN32.LJIIIIZZ(view);
        }
        this.LIZLLL = null;
        if (z && (xrGameSceneModel2 = this.LIZIZ) != null && (gameInfo = xrGameSceneModel2.getGameInfo()) != null) {
            long stage = gameInfo.getStage();
            XrGamingData game_data = gameInfo.getGame_data();
            if (game_data != null) {
                game_room_id = game_data.getGame_room_id();
            } else {
                game_room_id = null;
            }
            long game_unique_id = gameInfo.getGame_unique_id();
            long room_id = gameInfo.getRoom_id();
            C1816420xG9<ResultData<Object>> c1816420xG9 = new C1816420xG9<ResultData<Object>>() { // from class: X.0xG7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(false);
                }

                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onSuccess(Object obj, List list) {
                    function1.invoke(Boolean.TRUE);
                }

                @Override // X.C1816420xG9, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    function1.invoke(Boolean.FALSE);
                }
            };
            XrGameEndRequest xrGameEndRequest = new XrGameEndRequest(stage, room_id, game_room_id, Long.valueOf(game_unique_id));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestGameEnd ");
            sb2.append(xrGameEndRequest);
            C1822560xQ3.LIZLLL(xrRtcLogger2, "XrGameApiManager", StringBuilderCache.release(sb2), null, 4);
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "maya/game_together/terminate/v1/", new ArrayList(), xrGameEndRequest, c1816420xG9, new TypeToken<ResultData<Object>>() { // from class: X.0xN8
            }.getType(), false, 192);
        }
        InterfaceC1815360xER interfaceC1815360xER = this.LJI;
        if (interfaceC1815360xER != null) {
            interfaceC1815360xER.LIZ(InteractState.OFF.getValue());
        }
        InterfaceC1820700xN3 interfaceC1820700xN33 = this.LJII;
        if (interfaceC1820700xN33 != null) {
            interfaceC1820700xN33.LJ();
        }
        this.LJIJ = false;
        XrGameSceneModel xrGameSceneModel4 = this.LIZIZ;
        if (xrGameSceneModel4 != null) {
            xrGameSceneModel4.release();
        }
        this.LIZIZ = null;
    }
}
