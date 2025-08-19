package com.bytedance.android.xr.fusion.business;

import X.C1812790xAI;
import X.C1816420xG9;
import X.C1820310xMQ;
import X.C1820650xMy;
import X.C1820660xMz;
import X.C1820690xN2;
import X.C1820720xN5;
import X.C1820770xNA;
import X.C1820970xNU;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C810710VkQ;
import X.InterfaceC1820710xN4;
import X.InterfaceC1820960xNT;
import X.InterfaceC810720VkR;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.fusion.business.XrEffectGameView;
import com.bytedance.android.xr.fusion.net.XrGameReadyRequest;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGamePlayerRole;
import com.bytedance.android.xr.xrsdk_api.model.XrGamePrepareData;
import com.bytedance.android.xr.xrsdk_api.model.XrGameTerminateData;
import com.bytedance.android.xr.xrsdk_api.model.XrGameTerminateInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGamingData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.ALambdaS39S1101000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrGameScenePreview implements InterfaceC810720VkR {
    public final Context LIZ;
    public final XrRoomInfo LIZIZ;
    public final InterfaceC1820710xN4 LIZJ;
    public final Lazy LIZLLL;
    public String LJ;
    public volatile C1820660xMz LJFF;
    public volatile XrGamePrepareData LJI;
    public final CopyOnWriteArrayList<C1820660xMz> LJII;
    public volatile XrEffectGameView LJIIIIZZ;
    public View LJIIIZ;
    public ViewGroup LJIIJ;
    public ViewGroup LJIIJJI;
    public View LJIIL;
    public IXrEffectGameRequiredAbility LJIILIIL;
    public volatile long LJIILJJIL;
    public int LJIILL;
    public final XrGameScenePreview$effectLoadCallback$1 LJIILLIIL;

    public final void LJIIJ() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameScenePreview_xrgame", "showPreparePage", 1);
        C1822620xQ9.LIZ(new ALambdaS867S0100000_36(this, 128));
    }

    public final String LJII() {
        if (this.LIZJ.LJ()) {
            return "co_play_share_video_tab";
        }
        if (!Intrinsics.areEqual(this.LIZIZ.LJI.getClickFrom(), "action_bar") && !Intrinsics.areEqual(this.LIZIZ.LJI.getClickFrom(), "friend_online_call_remind") && !Intrinsics.areEqual(this.LIZIZ.LJI.getClickFrom(), "co_play_game_back_push")) {
            if (this.LIZIZ.LJI.isInitGameCall()) {
                if (Intrinsics.areEqual(this.LIZIZ.LJI.getEnterFrom(), "chat")) {
                    return "chat_plus";
                }
                return this.LIZIZ.LJI.getEnterFrom();
            }
            return "call";
        }
        return this.LIZIZ.LJI.getClickFrom();
    }

    public final void LJIIIZ() {
        XrEffectGameView xrEffectGameView;
        String unzipPath;
        Effect effect;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameScenePreview_xrgame", "recovery", 1);
        if (this.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue() && (xrEffectGameView = this.LJIIIIZZ) != null) {
            BEFView bEFView = xrEffectGameView.h;
            if (bEFView != null) {
                bEFView.removeMessageListener(xrEffectGameView.i);
            }
            BEFView bEFView2 = xrEffectGameView.h;
            if (bEFView2 != null) {
                bEFView2.onDestroy();
            }
            xrEffectGameView.h = null;
            C1820970xNU c1820970xNU = xrEffectGameView.c;
            if (c1820970xNU == null || (effect = c1820970xNU.LIZ) == null || (unzipPath = effect.getUnzipPath()) == null) {
                unzipPath = "";
            }
            xrEffectGameView.LJIIJJI(unzipPath);
        }
    }

    public final void LJ() {
        XrGamingData xrGamingData;
        boolean need_camera;
        C1820660xMz c1820660xMz;
        InterfaceC1820710xN4 interfaceC1820710xN4;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", "checkGameRequiredAbility", 1);
        C1820660xMz c1820660xMz2 = this.LJFF;
        if (c1820660xMz2 != null && (xrGamingData = c1820660xMz2.LIZ) != null) {
            Effect effectLIZ = C1820310xMQ.LIZ.LIZ(String.valueOf(xrGamingData.getGame_id()));
            if (effectLIZ == null) {
                need_camera = false;
            } else {
                need_camera = C1812790xAI.LIZ(effectLIZ).getNeed_camera();
            }
            boolean z = !this.LIZIZ.LJIIJJI().LJFF(FusionFeatureManager.FusionFeature.CAMERA_OFF);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkGameRequiredAbility, needCamera = ");
            sb.append(need_camera);
            sb.append(", canOpenCamera = ");
            sb.append(z);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
            if (need_camera && !this.LIZIZ.LJIIIZ().LIZLLL() && (c1820660xMz = this.LJFF) != null && !c1820660xMz.LJII && z && !this.LIZIZ.LJI.isFloatWindow() && (interfaceC1820710xN4 = this.LIZJ) != null) {
                interfaceC1820710xN4.LIZLLL(new ALambdaS920S0100000_36(this, 25));
            }
        }
    }

    @Override // X.InterfaceC810720VkR
    public final void LIZJ(XrGamingData newGame) {
        Intrinsics.checkNotNullParameter(newGame, "newGame");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGameInfoFirstCreated, newGame = ");
        sb.append(newGame);
        xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb));
        XrEffectGameView xrEffectGameView = this.LJIIIIZZ;
        if (xrEffectGameView != null) {
            xrEffectGameView.setJoinGameInfos(newGame);
        }
    }

    public final void LJIIIIZZ(IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility) {
        boolean z;
        C1820690xN2 c1820690xN2LIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectGameRequiredAbility  = ");
        if (iXrEffectGameRequiredAbility == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
        this.LJIILIIL = iXrEffectGameRequiredAbility;
        if (iXrEffectGameRequiredAbility != null) {
            iXrEffectGameRequiredAbility.getEffectHandler(new ALambdaS920S0100000_36(this, 28));
            int i = this.LIZIZ.LJIJJLI().LJIIL;
            C1820660xMz c1820660xMz = this.LJFF;
            if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null) {
                c1820690xN2LIZ.LIZ(iXrEffectGameRequiredAbility.getGameEffectAudioPlayer(), i);
            }
        }
    }

    public final C1820660xMz LJFF(XrGamingData xrGamingData) {
        long value;
        C1820660xMz c1820660xMz = new C1820660xMz(xrGamingData, this.LIZIZ);
        IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = this.LJIILIIL;
        if (iXrEffectGameRequiredAbility != null) {
            c1820660xMz.LIZ().LIZ(iXrEffectGameRequiredAbility.getGameEffectAudioPlayer(), this.LIZIZ.LJIJJLI().LJIIL);
        }
        List<ServerRoomParticipant> listLJIILL = c1820660xMz.LIZIZ.LJIILL();
        if (listLJIILL != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILL, 10));
            Iterator<T> it = listLJIILL.iterator();
            while (it.hasNext()) {
                long userImUid = ((ServerRoomParticipant) it.next()).getUserImUid();
                if (c1820660xMz.LIZ.getFrom_user_id() == XrUserManager.LIZJ()) {
                    value = XrGamePlayerRole.MASTER.getValue();
                } else {
                    value = XrGamePlayerRole.LOADING.getValue();
                }
                arrayList.add(new C1820720xN5(userImUid, value));
            }
            c1820660xMz.LIZLLL.addAll(arrayList);
        }
        this.LIZJ.LJFF(String.valueOf(xrGamingData.getGame_id()), new ALambdaS920S0100000_36(c1820660xMz, 26), false);
        this.LJII.add(c1820660xMz);
        return c1820660xMz;
    }

    public final void LJI(Integer num) {
        XrEffectGameView xrEffectGameView;
        boolean z;
        String roomId;
        String roomId2;
        long jLongValue;
        boolean z2;
        int i;
        XrGamingData xrGamingData;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishEffectGame, endReason() = ");
        sb.append(num);
        String roomId3 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
        if (this.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue()) {
            C1820660xMz c1820660xMz = this.LJFF;
            if (c1820660xMz != null && c1820660xMz.LJFF && this.LJIILL == 30) {
                this.LJIILL = 15;
                IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = this.LJIILIIL;
                if (iXrEffectGameRequiredAbility != null) {
                    iXrEffectGameRequiredAbility.updateCaptureFps(15);
                }
            }
            C1820660xMz c1820660xMz2 = this.LJFF;
            if (c1820660xMz2 != null) {
                C1820660xMz c1820660xMz3 = this.LJFF;
                if (c1820660xMz3 != null && (xrGamingData = c1820660xMz3.LIZ) != null && xrGamingData.getFrom_user_id() == XrUserManager.LIZJ()) {
                    z = true;
                } else {
                    z = false;
                }
                String strLJII = LJII();
                if (z) {
                    if (this.LIZIZ.LJI.getCallStartPoint() == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                    ServerRoom serverRoom = this.LIZIZ.LIZJ;
                    if (serverRoom != null) {
                        roomId3 = serverRoom.getRoomId();
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    String str = this.LJ;
                    Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - c1820660xMz2.LIZJ);
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    if (roomId3 != null) {
                        try {
                            jSONObject.put("room_id", roomId3);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgaove", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    if (boolValueOf != null) {
                        if (boolValueOf.booleanValue()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        jSONObject.put("is_answer", i);
                    }
                    if (strLJII != null) {
                        jSONObject.put("from_method", strLJII);
                    }
                    if (str != null) {
                        jSONObject.put("game_name", str);
                    }
                    if (lValueOf != null) {
                        jSONObject.put("duration", lValueOf.longValue());
                    }
                    C1820650xMy.LJFF(c1820650xMy, "livesdk_co_play_game_over", jSONObject, jSONObject2);
                } else {
                    C1820650xMy c1820650xMy2 = C1820650xMy.LIZ;
                    ServerRoom serverRoom2 = this.LIZIZ.LIZJ;
                    if (serverRoom2 != null) {
                        roomId = serverRoom2.getRoomId();
                    } else {
                        roomId = null;
                    }
                    Long lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - c1820660xMz2.LIZJ);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    if (roomId != null) {
                        try {
                            jSONObject3.put("room_id", roomId);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.mon.xre", "lgaenove", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    if (lValueOf2 != null) {
                        jSONObject3.put("duration", lValueOf2.longValue());
                    }
                    C1820650xMy.LJFF(c1820650xMy2, "livesdk_co_play_game_enter_over", jSONObject3, jSONObject4);
                }
                C1820650xMy c1820650xMy3 = C1820650xMy.LIZ;
                ServerRoom serverRoom3 = this.LIZIZ.LIZJ;
                if (serverRoom3 != null) {
                    roomId2 = serverRoom3.getRoomId();
                } else {
                    roomId2 = null;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Long l = c1820660xMz2.LJIIIIZZ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long lValueOf3 = Long.valueOf(jElapsedRealtime - jLongValue);
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = new JSONObject();
                if (roomId2 != null) {
                    try {
                        jSONObject5.put("room_id", roomId2);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.x.fus.mon.xre", "lgaend", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                if (num != null) {
                    jSONObject5.put("end_reason", num.intValue());
                }
                if (lValueOf3 != null) {
                    jSONObject5.put("duration", lValueOf3.longValue());
                }
                C1820650xMy.LJFF(c1820650xMy3, "rtv_effect_game_dev_game_end", jSONObject5, jSONObject6);
            }
            C1820660xMz c1820660xMz4 = this.LJFF;
            if (c1820660xMz4 != null && (xrEffectGameView = this.LJIIIIZZ) != null) {
                xrEffectGameView.LIZIZ(c1820660xMz4.LIZ);
            }
            C1820660xMz c1820660xMz5 = this.LJFF;
            if (c1820660xMz5 != null) {
                c1820660xMz5.LIZIZ();
            }
            XrEffectGameView xrEffectGameView2 = this.LJIIIIZZ;
            if (xrEffectGameView2 != null) {
                xrEffectGameView2.LJFF();
            }
            this.LJIIIIZZ = null;
            if (num == null || (num.intValue() != 210 && num.intValue() != 212 && num.intValue() != 260)) {
                this.LJIILJJIL = XrGameInfo.XrGameStage.PREPARE.getValue();
                LJIIJ();
            }
            this.LIZJ.LIZ(null, false);
        }
    }

    @Override // X.InterfaceC810720VkR
    public final void LIZIZ(long j, Object obj) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGameInfoFirstInit, stage = ");
        sb.append(j);
        sb.append(", data = ");
        sb.append(obj);
        xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb));
        if (j == XrGameInfo.XrGameStage.PREPARE.getValue()) {
            if (obj == null || (obj instanceof XrGamePrepareData)) {
                this.LJI = (XrGamePrepareData) obj;
                LJIIJ();
            }
        } else if (j == XrGameInfo.XrGameStage.GAMING.getValue() && (obj instanceof XrGamingData)) {
            XrGamingData xrGamingData = (XrGamingData) obj;
            if (xrGamingData.getFrom_user_id() != XrUserManager.LIZJ()) {
                this.LIZJ.LJFF(String.valueOf(xrGamingData.getGame_id()), new ALambdaS920S0100000_36(this, 29), true);
            }
            C1822620xQ9.LIZ(new ALambdaS561S0200000_36(this, obj, 49));
        }
        this.LJIILJJIL = j;
        this.LIZJ.LJI();
    }

    @Override // X.InterfaceC810720VkR
    public final void LIZLLL(XrGamingData oldGame, XrGamingData xrGamingData) {
        XrGamingData xrGamingData2;
        Intrinsics.checkNotNullParameter(oldGame, "oldGame");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGameChanged, oldGame = ");
        sb.append(oldGame);
        sb.append(", newGame = ");
        sb.append(xrGamingData);
        xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb));
        C1820660xMz c1820660xMz = this.LJFF;
        if (c1820660xMz != null && !c1820660xMz.LJI) {
            C1820660xMz c1820660xMz2 = this.LJFF;
            if (c1820660xMz2 != null) {
                c1820660xMz2.LIZIZ();
            }
            C1820660xMz c1820660xMz3 = this.LJFF;
            if (c1820660xMz3 != null && (xrGamingData2 = c1820660xMz3.LIZ) != null) {
                XrEffectGameView xrEffectGameView = this.LJIIIIZZ;
                if (xrEffectGameView != null) {
                    xrEffectGameView.LIZIZ(xrGamingData2);
                }
                XrEffectGameView xrEffectGameView2 = this.LJIIIIZZ;
                if (xrEffectGameView2 != null) {
                    xrEffectGameView2.LJIIIIZZ();
                }
            }
        }
        if (xrGamingData != null) {
            this.LJFF = LJFF(xrGamingData);
            if (this.LJIIIIZZ != null) {
                this.LIZJ.LJFF(String.valueOf(xrGamingData.getGame_id()), new ALambdaS509S0200000_36(this, xrGamingData, 7), false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.android.xr.fusion.business.XrGameScenePreview$effectLoadCallback$1] */
    public XrGameScenePreview(Context context, XrRoomInfo roomInfo, XrGameSceneManager$onFirstInitGameView$1 ability) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = context;
        this.LIZIZ = roomInfo;
        this.LIZJ = ability;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(132));
        this.LJII = new CopyOnWriteArrayList<>();
        this.LJIILJJIL = 1L;
        this.LJIILL = 15;
        this.LJIILLIIL = new InterfaceC1820960xNT() { // from class: com.bytedance.android.xr.fusion.business.XrGameScenePreview$effectLoadCallback$1
            @Override // X.InterfaceC1820960xNT
            public final void LJII() {
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIILIIL() {
                C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 126));
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIIL() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameScenePreview_xrgame", "onEffectGameShowChangePage", 1);
                C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 124));
            }

            @Override // X.InterfaceC1820960xNT
            public final void LIZLLL(XrEffectGameView.XrGameLoadErrorType errorType) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 125));
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJI(String filePath) {
                C1820690xN2 c1820690xN2LIZ;
                C1820770xNA c1820770xNA;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null && c1820690xN2LIZ.LIZIZ.keySet().contains(filePath) && (c1820770xNA = c1820690xN2LIZ.LIZIZ.get(filePath)) != null) {
                    IXrAudioPlayerAbility iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ;
                    if (iXrAudioPlayerAbility != null) {
                        iXrAudioPlayerAbility.resumeEffect(c1820770xNA.LIZ);
                    }
                    c1820770xNA.LIZIZ = XrGameAudioState.RESUME.getValue();
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIIIIZZ(String filePath) {
                C1820690xN2 c1820690xN2LIZ;
                C1820770xNA c1820770xNA;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null && c1820690xN2LIZ.LIZIZ.keySet().contains(filePath) && (c1820770xNA = c1820690xN2LIZ.LIZIZ.get(filePath)) != null) {
                    IXrAudioPlayerAbility iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ;
                    if (iXrAudioPlayerAbility != null) {
                        iXrAudioPlayerAbility.stopEffect(c1820770xNA.LIZ);
                    }
                    c1820770xNA.LIZIZ = XrGameAudioState.STOP.getValue();
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIIJJI(long j) {
                XrGamingData xrGamingData;
                Long game_room_id;
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (xrGamingData = c1820660xMz.LIZ) != null && (game_room_id = xrGamingData.getGame_room_id()) != null && j == game_room_id.longValue()) {
                    C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 123));
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIILLIIL(String filePath) {
                C1820690xN2 c1820690xN2LIZ;
                C1820770xNA c1820770xNA;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null && c1820690xN2LIZ.LIZIZ.keySet().contains(filePath) && (c1820770xNA = c1820690xN2LIZ.LIZIZ.get(filePath)) != null) {
                    IXrAudioPlayerAbility iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ;
                    if (iXrAudioPlayerAbility != null) {
                        iXrAudioPlayerAbility.pauseEffect(c1820770xNA.LIZ);
                    }
                    c1820770xNA.LIZIZ = XrGameAudioState.PAUSE.getValue();
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void preloadEffect(String filePath) {
                C1820690xN2 c1820690xN2LIZ;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null && !c1820690xN2LIZ.LIZIZ.keySet().contains(filePath)) {
                    int i = c1820690xN2LIZ.LIZ;
                    c1820690xN2LIZ.LIZ = i + 1;
                    c1820690xN2LIZ.LIZIZ.put(filePath, new C1820770xNA(i, XrGameAudioState.LOADED.getValue(), false));
                    C1822620xQ9.LIZJ(new ALambdaS39S1101000_36(c1820690xN2LIZ, i, filePath, 2));
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LIZJ(String uid) {
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList;
                C1820720xN5 next;
                Intrinsics.checkNotNullParameter(uid, "uid");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (copyOnWriteArrayList = c1820660xMz.LIZLLL) != null) {
                    Iterator<C1820720xN5> it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(String.valueOf(next.LIZ), uid)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1820720xN5 c1820720xN5 = next;
                    if (c1820720xN5 != null) {
                        c1820720xN5.LIZIZ = XrGamePlayerRole.MASTER.getValue();
                    }
                }
                this.LIZ.LIZJ.LJI();
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJFF(List<C1820720xN5> gameInfoList) {
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList;
                C1820720xN5 next;
                Intrinsics.checkNotNullParameter(gameInfoList, "gameInfoList");
                XrGameScenePreview xrGameScenePreview = this.LIZ;
                xrGameScenePreview.getClass();
                for (C1820720xN5 c1820720xN5 : gameInfoList) {
                    C1820660xMz c1820660xMz = xrGameScenePreview.LJFF;
                    if (c1820660xMz != null && (copyOnWriteArrayList = c1820660xMz.LIZLLL) != null) {
                        Iterator<C1820720xN5> it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next.LIZ == c1820720xN5.LIZ) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1820720xN5 c1820720xN52 = next;
                        if (c1820720xN52 != null) {
                            c1820720xN52.LIZIZ = c1820720xN5.LIZIZ;
                        }
                    }
                }
                xrGameScenePreview.LIZJ.LJI();
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIILL(long j) throws JSONException {
                String roomId;
                XrGamingData xrGamingData;
                Long game_room_id;
                C1820660xMz c1820660xMz;
                C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                ServerRoom serverRoom = this.LIZ.LIZIZ.LIZJ;
                if (serverRoom != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (roomId != null) {
                    try {
                        jSONObject.put("room_id", roomId);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.mon.xre", "lgast", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                C1820650xMy.LJFF(c1820650xMy, "rtv_effect_game_dev_game_start", jSONObject, jSONObject2);
                C1820660xMz c1820660xMz2 = this.LIZ.LJFF;
                if (c1820660xMz2 != null && (xrGamingData = c1820660xMz2.LIZ) != null && (game_room_id = xrGamingData.getGame_room_id()) != null && game_room_id.longValue() == j && (c1820660xMz = this.LIZ.LJFF) != null) {
                    c1820660xMz.LJIIIIZZ = Long.valueOf(SystemClock.elapsedRealtime());
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LIZIZ(Function1 sendMessage, boolean z) {
                Intrinsics.checkNotNullParameter(sendMessage, "sendMessage");
                this.LIZ.LIZJ.LIZIZ(sendMessage, z);
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJ(int i, Long l) {
                Long game_room_id;
                XrGamingData xrGamingData;
                XrGamingData xrGamingData2;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gameRoomId = ");
                sb.append(l);
                sb.append(", currentGameRoomId = ");
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                Long game_room_id2 = null;
                if (c1820660xMz != null && (xrGamingData2 = c1820660xMz.LIZ) != null) {
                    game_room_id = xrGamingData2.getGame_room_id();
                } else {
                    game_room_id = null;
                }
                sb.append(game_room_id);
                sb.append(", reason = ");
                sb.append(i);
                xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb));
                C1820660xMz c1820660xMz2 = this.LIZ.LJFF;
                if (c1820660xMz2 != null && (xrGamingData = c1820660xMz2.LIZ) != null) {
                    game_room_id2 = xrGamingData.getGame_room_id();
                }
                if (Intrinsics.areEqual(l, game_room_id2)) {
                    C1822620xQ9.LJ(new ALambdaS180S0101000_36(i, this.LIZ, 2));
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIIJ(String filePath, boolean z) {
                C1820690xN2 c1820690xN2LIZ;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                int i = this.LIZ.LIZIZ.LJIJJLI().LJIIL;
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (c1820690xN2LIZ = c1820660xMz.LIZ()) != null) {
                    if (c1820690xN2LIZ.LIZIZ.keySet().contains(filePath)) {
                        C1820770xNA c1820770xNA = c1820690xN2LIZ.LIZIZ.get(filePath);
                        if (c1820770xNA != null) {
                            IXrAudioPlayerAbility iXrAudioPlayerAbility = c1820690xN2LIZ.LIZJ;
                            if (iXrAudioPlayerAbility != null) {
                                iXrAudioPlayerAbility.playEffect(c1820770xNA.LIZ, filePath, true, !z ? 1 : 0, -1);
                            }
                            c1820770xNA.LIZIZ = XrGameAudioState.PLAYING.getValue();
                            c1820770xNA.LIZJ = z;
                        }
                    } else {
                        int i2 = c1820690xN2LIZ.LIZ;
                        c1820690xN2LIZ.LIZ = i2 + 1;
                        c1820690xN2LIZ.LIZIZ.put(filePath, new C1820770xNA(i2, XrGameAudioState.PLAYING.getValue(), z));
                        IXrAudioPlayerAbility iXrAudioPlayerAbility2 = c1820690xN2LIZ.LIZJ;
                        if (iXrAudioPlayerAbility2 != null) {
                            iXrAudioPlayerAbility2.playEffect(i2, filePath, true, !z ? 1 : 0, -1);
                        }
                    }
                    IXrAudioPlayerAbility iXrAudioPlayerAbility3 = c1820690xN2LIZ.LIZJ;
                    if (iXrAudioPlayerAbility3 != null) {
                        iXrAudioPlayerAbility3.setEffectVolume(i);
                    }
                }
            }

            @Override // X.InterfaceC1820960xNT
            public final void LJIILJJIL(long j, long j2) {
                long jLIZ;
                String callId;
                CopyOnWriteArrayList<C1820720xN5> copyOnWriteArrayList;
                C1820720xN5 next;
                C1820660xMz c1820660xMz = this.LIZ.LJFF;
                if (c1820660xMz != null && (copyOnWriteArrayList = c1820660xMz.LIZLLL) != null) {
                    Iterator<C1820720xN5> it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.LIZ == XrUserManager.LIZJ()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1820720xN5 c1820720xN5 = next;
                    if (c1820720xN5 != null) {
                        c1820720xN5.LIZJ = j2;
                    }
                }
                XrGameScenePreview xrGameScenePreview = this.LIZ;
                xrGameScenePreview.getClass();
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportGameReady gameRoomId = ");
                sb.append(j);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameScenePreview_xrgame", StringBuilderCache.release(sb), 1);
                ServerRoom serverRoom = xrGameScenePreview.LIZIZ.LIZJ;
                if (serverRoom != null && (callId = serverRoom.getCallId()) != null) {
                    jLIZ = C810710VkQ.LIZ(callId);
                } else {
                    jLIZ = 0;
                }
                C1816420xG9<ResultData<Object>> c1816420xG9 = new C1816420xG9<ResultData<Object>>() { // from class: X.0xG8
                };
                XrGameReadyRequest xrGameReadyRequest = new XrGameReadyRequest(jLIZ, j);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestGameReady ");
                sb2.append(xrGameReadyRequest);
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrGameApiManager", StringBuilderCache.release(sb2), null, 4);
                Lazy lazy = XQNetworkUtils.LIZ;
                XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "maya/game_together/ready/v1/", new ArrayList(), xrGameReadyRequest, c1816420xG9, new TypeToken<ResultData<Object>>() { // from class: X.0xN9
                }.getType(), false, 192);
            }
        };
    }

    @Override // X.InterfaceC810720VkR
    public final void LIZ(long j, long j2, Object obj) {
        String roomId;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStageChangedCallBack, oldStage = ");
        sb.append(j);
        sb.append(", newStage = ");
        sb.append(j2);
        sb.append(", data = ");
        sb.append(obj);
        xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb));
        if (this.LJIILJJIL == j2) {
            return;
        }
        XrGameInfo.XrGameStage xrGameStage = XrGameInfo.XrGameStage.QUIT;
        int i = 223;
        if (j2 < xrGameStage.getValue()) {
            if (this.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue() && j2 == XrGameInfo.XrGameStage.PREPARE.getValue()) {
                LJI(223);
                return;
            } else {
                this.LJIILJJIL = j2;
                LIZIZ(j2, obj);
                return;
            }
        }
        if (j2 != xrGameStage.getValue() || !(obj instanceof XrGameTerminateData)) {
            return;
        }
        int terminate_type = ((XrGameTerminateData) obj).getTerminate_type();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onGameSceneFinish, terminateType = ");
        sb2.append(terminate_type);
        xrRtcLogger.LJI("XrGameScenePreview_xrgame", StringBuilderCache.release(sb2));
        if (this.LJIILJJIL == XrGameInfo.XrGameStage.GAMING.getValue()) {
            if (terminate_type == XrGameTerminateInfo.TerminateType.BY_OWNER.getValue()) {
                i = 210;
            } else if (terminate_type == XrGameTerminateInfo.TerminateType.BY_PAGE_OWNER.getValue()) {
                i = 212;
            } else if (terminate_type == XrGameTerminateInfo.TerminateType.AFTER_GAME.getValue()) {
                i = 211;
            } else if (terminate_type == XrGameTerminateInfo.TerminateType.DURINGGAME_USER_LEAVE.getValue()) {
                i = 251;
            } else if (terminate_type != XrGameTerminateInfo.TerminateType.EXCEPTION.getValue()) {
                if (terminate_type == XrGameTerminateInfo.TerminateType.INSUFFICIENT_USER.getValue()) {
                    i = 250;
                } else {
                    i = -1;
                }
            }
            if (terminate_type != XrGameTerminateInfo.TerminateType.INSUFFICIENT_USER.getValue() && terminate_type != XrGameTerminateInfo.TerminateType.DURINGGAME_USER_LEAVE.getValue()) {
                LJI(Integer.valueOf(i));
            } else {
                XrToast xrToast = XrToast.a;
                ServerRoom serverRoom = this.LIZIZ.LIZJ;
                if (serverRoom != null) {
                    roomId = serverRoom.getRoomId();
                } else {
                    roomId = null;
                }
                XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f117703, ToastType.TYPE_NORMAL, null, 8);
                C1822620xQ9.LJFF(1000L, new ALambdaS180S0101000_36(this, i, 3));
            }
        }
        this.LJIILJJIL = j2;
    }
}
