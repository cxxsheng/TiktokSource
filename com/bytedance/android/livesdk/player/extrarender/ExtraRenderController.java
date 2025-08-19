package com.bytedance.android.livesdk.player.extrarender;

import X.C0ZOB;
import X.C0ZP7;
import X.C0ZPO;
import X.C0ZQ9;
import X.C0ZQB;
import X.C0ZQE;
import X.C0ZQF;
import X.C0ZQG;
import X.C0ZQI;
import X.C0ZQJ;
import X.C0ZQK;
import X.C0ZQL;
import X.C0ZQN;
import X.C0ZQO;
import X.C1926707Zu;
import X.C903470ZPq;
import X.C903570ZQa;
import X.C903580ZQb;
import X.C904910ZVe;
import X.C905480ZXj;
import X.C905720ZYh;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.extrarender.game.GameExtraRenderViewManager;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExtraRenderController implements ILivePlayerExtraRenderController {
    public final C905480ZXj LIZ;
    public final LivePlayerClient LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public C0ZQN LJ;
    public PlayerExtraRenderInfo LJFF;
    public C0ZQO LJI;
    public boolean LJII;
    public C0ZQJ LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final PlayerExtraRenderInfo LIZIZ() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final C905480ZXj LJJI() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean isEnable() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final ILivePlayerExtraRenderController.EventHub LIZLLL() {
        return LJJIII();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIIIZZ() {
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj != null) {
            c0zqj.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean LJIL() {
        return isGameRoom();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean LJIJJ() {
        if (this.LJII && this.LJFF.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJJIFFI() {
        C0ZQI c0zqiLJJIIJZLJL = LJJIIJZLJL();
        if (c0zqiLJJIIJZLJL != null) {
            c0zqiLJJIIJZLJL.LJIIZILJ(false);
        }
    }

    public final C0ZQG LJJIII() {
        return (C0ZQG) this.LIZLLL.getValue();
    }

    public final C0ZQK LJJIIJ() {
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj instanceof C0ZQK) {
            return (C0ZQK) c0zqj;
        }
        return null;
    }

    public final C0ZQI LJJIIJZLJL() {
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj instanceof C0ZQI) {
            return (C0ZQI) c0zqj;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean isGameRoom() {
        if (this.LJII && this.LJFF.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIL() {
        C0ZQJ c0zqj;
        C0ZQI c0zqiLJJIIJZLJL = LJJIIJZLJL();
        if (c0zqiLJJIIJZLJL != null) {
            c0zqiLJJIIJZLJL.LJIJ();
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LJFF;
        if (!playerExtraRenderInfo.LJI) {
            return;
        }
        playerExtraRenderInfo.LJI = false;
        if (!playerExtraRenderInfo.LJ && (c0zqj = this.LJIIIIZZ) != null) {
            c0zqj.LJIIL();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final String LJIJ() {
        if (LJIJJ()) {
            C0ZQF c0zqf = this.LJFF.LJFF;
            if (c0zqf != null && c0zqf.LJ == 0) {
                return "live_streaming_priority";
            }
            return "live_streaming_personal_priority";
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final int LJIJJLI() {
        if (!this.LJII || !LJIJJ()) {
            return 0;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LJFF;
        if (!playerExtraRenderInfo.LJI || playerExtraRenderInfo.LJ) {
            return 0;
        }
        return playerExtraRenderInfo.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LIZ() {
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            this.LIZIZ.gameExtraRenderController().LIZ();
            return;
        }
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj != null) {
            c0zqj.LIZ();
        }
        this.LJFF.LIZJ.LJI = true;
        LJJIII().LIZLLL.setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final View LIZJ() {
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            return this.LIZIZ.gameExtraRenderController().LIZJ();
        }
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj != null) {
            return c0zqj.LIZJ();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final int LJIIIZ() {
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            return this.LIZIZ.gameExtraRenderController().LJIIIZ();
        }
        C0ZQF c0zqf = this.LJFF.LJFF;
        if (c0zqf == null || !isGameRoom()) {
            return 0;
        }
        int i = c0zqf.LJIIIZ;
        if (i == 2) {
            return 4;
        }
        if (i == 1) {
            return 3;
        }
        int i2 = c0zqf.LJII;
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 0) {
            return 0;
        }
        return 1;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIJJI() {
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            this.LIZIZ.gameExtraRenderController().LJIIJJI();
            return;
        }
        LJJ("showExtraRender", false);
        this.LJFF.LIZJ.LJI = false;
        LJJIII().LIZLLL.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILIIL() {
        C0ZQI c0zqiLJJIIJZLJL = LJJIIJZLJL();
        if (c0zqiLJJIIJZLJL != null) {
            c0zqiLJJIIJZLJL.LJIIIZ(true);
        }
        C0ZQI c0zqiLJJIIJZLJL2 = LJJIIJZLJL();
        if (c0zqiLJJIIJZLJL2 != null) {
            c0zqiLJJIIJZLJL2.LJIJ();
        }
        if (this.LJFF.LJI) {
            return;
        }
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj != null) {
            c0zqj.LJIILIIL();
        }
        this.LJFF.LJI = true;
        if (this.LJIIJ) {
            LJJ("onScreenPortrait hasNotCropEvent is true, forceReCrop()", false);
            C0ZQE c0zqe = (C0ZQE) this.LJIIIZ.getValue();
            C0ZQF c0zqf = c0zqe.LIZ.LJFF.LJFF;
            if (c0zqf != null) {
                C0ZQE.LJ(c0zqe, c0zqf, false, true, null, 10);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILJJIL(C903570ZQa c903570ZQa) {
        this.LJI = c903570ZQa;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILLIIL(C0ZOB c0zob) {
        this.LJ = c0zob;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ZQK c0zqkLJJIIJ = LJJIIJ();
        if (c0zqkLJJIIJ != null) {
            c0zqkLJJIIJ.LJIIJ(view);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJI(boolean z) {
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            this.LIZIZ.gameExtraRenderController().LJI(z);
            return;
        }
        C0ZQJ c0zqj = this.LJIIIIZZ;
        if (c0zqj != null) {
            c0zqj.LJIJI(z, this.LJII);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final PlayerMainApplyConfig LJII(PlayerMainRenderLayoutConfig mainConfig) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        if (LJIIIZ() >= 3) {
            C0ZQK c0zqkLJJIIJ = LJJIIJ();
            if (c0zqkLJJIIJ != null) {
                return c0zqkLJJIIJ.LJIIJJI(mainConfig);
            }
            return null;
        }
        C0ZQK c0zqkLJJIIJ2 = LJJIIJ();
        if (c0zqkLJJIIJ2 != null) {
            return c0zqkLJJIIJ2.LJII(mainConfig);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIJI(C903580ZQb desInfo) {
        Intrinsics.checkNotNullParameter(desInfo, "desInfo");
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LJFF;
        playerExtraRenderInfo.getClass();
        playerExtraRenderInfo.LIZLLL = desInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoomDescInfoByMessage desInfo : ");
        sb.append(desInfo);
        LJJ(StringBuilderCache.release(sb), false);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIZILJ(Map<String, String> map) {
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(this.LIZIZ.multiRenderController().LJ());
        int iLJIIIZ = LJIIIZ();
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                if (iLJIIIZ != 3) {
                    if (iLJIIIZ != 4) {
                        str = "customize";
                    } else {
                        str = "cam_temp_split";
                    }
                } else {
                    str = "cam_temp_floating";
                }
            } else {
                str = "cam_temp_left_right";
            }
        } else {
            str = "cam_temp_small";
        }
        map.put("model_type", str);
        C0ZQL c0zql = new C0ZQL();
        if (!this.LJII) {
            C0ZQO c0zqo = this.LJI;
            if (c0zqo == null || (c0zql = c0zqo.LIZ()) == null) {
                c0zql = new C0ZQL();
            }
        } else {
            c0zql.LIZ = this.LJFF.LIZLLL();
            LJIJ();
            String str3 = this.LJFF.LIZLLL.LIZLLL;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c0zql.LIZJ = str3;
            String str4 = this.LJFF.LIZLLL.LIZ;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c0zql.LIZIZ = str4;
            String str5 = this.LJFF.LIZLLL.LJ;
            Intrinsics.checkNotNullParameter(str5, "<set-?>");
            c0zql.LIZLLL = str5;
        }
        if (c0zql.LIZ) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_live_streaming", str2);
        if (!this.LJII) {
            map.remove("streaming_layout");
            map.remove("to_anchor_id");
            map.remove("to_room_id");
            map.remove("to_room_name");
            return;
        }
        String strLJIJ = LJIJ();
        if (strLJIJ != null) {
            map.put("streaming_layout", strLJIJ);
        }
        String str6 = c0zql.LIZIZ;
        if (str6.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("to_anchor_id", str6);
        }
        String str7 = c0zql.LIZJ;
        if (str7.length() > 0) {
            map.put("to_room_id", str7);
        }
        String str8 = c0zql.LIZLLL;
        if (str8.length() > 0) {
            map.put("to_room_name", str8);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILL(PlayerExtraRenderInfo info) {
        C0ZQJ c0zqb;
        LivePlayerAppLogger livePlayerAppLogger;
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.LIZIZ.gameExtraRenderController().isEnable()) {
            return;
        }
        if (((C903470ZPq) this.LIZJ.getValue()).LIZJ() != 3 && ((!info.LIZJ() || ((C903470ZPq) this.LIZJ.getValue()).LIZJ() != 1) && (!info.LIZLLL() || ((C903470ZPq) this.LIZJ.getValue()).LIZJ() != 2))) {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService != null) {
                Float fValueOf = Float.valueOf(iLivePlayerHostServiceHostService.deviceScore());
                fValueOf.floatValue();
                if (!info.LIZJ()) {
                    float fFloatValue = fValueOf.floatValue();
                    if (fFloatValue != 0.0f && fFloatValue < 6.76f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("degrade extra render! cur device score ");
                        sb.append(fFloatValue);
                        LJJ(StringBuilderCache.release(sb), true);
                        LivePlayerClient livePlayerClient = this.LIZIZ;
                        IPlayerFeature.LIZ.getClass();
                        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZ("extra_render_degrade"));
                    }
                }
            }
            if (this.LJII) {
                if (this.LJFF.LIZLLL.LIZLLL.length() == 0 && info.LIZLLL.LIZLLL.length() > 0) {
                    PlayerExtraRenderInfo playerExtraRenderInfo = this.LJFF;
                    C903580ZQb c903580ZQb = info.LIZLLL;
                    playerExtraRenderInfo.getClass();
                    Intrinsics.checkNotNullParameter(c903580ZQb, "<set-?>");
                    playerExtraRenderInfo.LIZLLL = c903580ZQb;
                    return;
                }
                return;
            }
            this.LJFF = info;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enable extra render!\n");
            sb2.append(info);
            LJJ(StringBuilderCache.release(sb2), true);
            this.LJII = true;
            C0ZQE c0zqe = (C0ZQE) this.LJIIIZ.getValue();
            LivePlayerClient livePlayerClient2 = c0zqe.LIZ.LIZ.g;
            livePlayerClient2.getEventHub().getSeiUpdate().observeForever(c0zqe.LJFF);
            if (Intrinsics.areEqual(livePlayerClient2.getEventHub().getPlayPrepared().getValue(), Boolean.TRUE)) {
                c0zqe.LIZ.LJJ("cropWithInjectSeiInfo with player prepared on observer", false);
                C0ZQF c0zqf = c0zqe.LIZ.LJFF.LJFF;
                if (c0zqf != null) {
                    C0ZQE.LJ(c0zqe, c0zqf, false, false, null, 14);
                }
            }
            livePlayerClient2.getEventHub().getPlayPrepared().observeForever(c0zqe.LJ);
            livePlayerClient2.getEventHub().getStopped().observeForever(c0zqe.LJI);
            livePlayerClient2.getEventHub().getReleased().observeForever(c0zqe.LJIIIIZZ);
            livePlayerClient2.getEventHub().getSceneChange().observeForever(c0zqe.LJIIIZ);
            livePlayerClient2.getEventHub().getStartPullStream().observeForever(c0zqe.LJII);
            if (isGameRoom()) {
                c0zqb = new GameExtraRenderViewManager(this);
            } else {
                c0zqb = new C0ZQB(this);
            }
            this.LJIIIIZZ = c0zqb;
            c0zqb.LJIJJ(null);
            this.LIZIZ.getEventHub().getSceneChange().observeForever((Observer) this.LJIIJJI.getValue());
            C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZIZ.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release != null && (livePlayerAppLogger = livePlayerLogger$live_player_impl_release.LIZ) != null) {
                livePlayerAppLogger.LJIIIZ("extra_render_type", String.valueOf(this.LJFF.LIZ));
                return;
            }
            return;
        }
        LJJ("degrade extra render!", true);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJ(PlayerMainRenderLayoutConfig mainConfig, C0ZQ9 c0zq9) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        C0ZQK c0zqkLJJIIJ = LJJIIJ();
        if (c0zqkLJJIIJ != null) {
            c0zqkLJJIIJ.LJ(mainConfig, c0zq9);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final View LJFF(Context context, C1926707Zu clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C0ZQI c0zqiLJJIIJZLJL = LJJIIJZLJL();
        if (c0zqiLJJIIJZLJL != null) {
            return c0zqiLJJIIJZLJL.LJFF(context, clickListener);
        }
        return null;
    }

    public ExtraRenderController(C905480ZXj playerContext, LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = playerContext;
        this.LIZIZ = client;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(532));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(531));
        this.LJFF = new PlayerExtraRenderInfo(0);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 416));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 415));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJJ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(" |@room");
            sb.append(this.LIZIZ.getIdentifier());
            sb.append(", @client");
            sb.append(this.LIZIZ.hashCode());
            sb.append(", @texture_render(");
            sb.append(this.LIZIZ.isTextureRender());
            sb.append(')');
            msg = StringBuilderCache.release(sb);
        }
        IPlayerLogger iPlayerLoggerLogger = this.LIZIZ.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logExtraRender(msg);
        }
    }

    public final void LJJII(C0ZPO areaInfo, int i) {
        Point videoSize;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(areaInfo, "areaInfo");
        if (((C904910ZVe) LivePlayerService.INSTANCE.getConfig(C904910ZVe.class)).LIZIZ() && !this.LIZ.g.isTextureRender()) {
            this.LIZ.g.dynamicOpenTextureRender();
        }
        LivePlayerClient livePlayerClient = this.LIZ.g;
        IPlayerFeature.LIZ.getClass();
        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("use_surface_crop"));
        ITTLivePlayer iTTLivePlayer = this.LIZ.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.cropSurfaceOrSurfaceHolder(areaInfo.LIZ, areaInfo.LIZIZ, areaInfo.LIZJ, areaInfo.LIZLLL, i);
        }
        if (i != 0) {
            if (i == 1) {
                PlayerExtraRenderInfo playerExtraRenderInfo = this.LJFF;
                playerExtraRenderInfo.LJ = areaInfo.LJ;
                C0ZP7 c0zp7 = playerExtraRenderInfo.LIZJ;
                c0zp7.getClass();
                c0zp7.LIZ = areaInfo;
                PlayerExtraRenderInfo playerExtraRenderInfo2 = this.LJFF;
                if (!playerExtraRenderInfo2.LJI && !playerExtraRenderInfo2.LJ && !isGameRoom()) {
                    this.LJIIJ = true;
                    LJJ("cur is landscape! jump crop extra render!", false);
                    return;
                }
                this.LJIIJ = false;
                C0ZQJ c0zqj = this.LJIIIIZZ;
                if (c0zqj != null) {
                    c0zqj.LJIILL();
                    return;
                }
                return;
            }
            return;
        }
        ITTLivePlayer iTTLivePlayer2 = this.LIZ.f2671m;
        if (iTTLivePlayer2 != null && (videoSize = iTTLivePlayer2.getVideoSize()) != null && (i2 = videoSize.x) != 0 && (i3 = videoSize.y) != 0) {
            int i4 = (int) (areaInfo.LIZJ * i2);
            int i5 = (int) (areaInfo.LIZLLL * i3);
            PlayerExtraRenderInfo playerExtraRenderInfo3 = this.LJFF;
            C0ZP7 c0zp72 = new C0ZP7(NitaOptAB.OPEN_ALL);
            c0zp72.LIZ = areaInfo;
            c0zp72.LIZIZ = i4;
            c0zp72.LIZJ = i5;
            playerExtraRenderInfo3.getClass();
            playerExtraRenderInfo3.LIZIZ = c0zp72;
            int iIntValue = this.LIZ.g.getVideoSize().getFirst().intValue();
            int iIntValue2 = this.LIZ.g.getVideoSize().getSecond().intValue();
            if (iIntValue == i4 && iIntValue2 == i5) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("main frame notify new size: (");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(") | origin size: ");
            sb.append(videoSize);
            LJJ(StringBuilderCache.release(sb), false);
            this.LIZ.g.setVideoSize(TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(i5)));
            this.LIZ.g.getEventHub().getVideoSizeChanged().setValue(this.LIZ.g.getVideoSize());
        }
    }
}
