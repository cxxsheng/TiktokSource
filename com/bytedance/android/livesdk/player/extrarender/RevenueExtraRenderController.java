package com.bytedance.android.livesdk.player.extrarender;

import X.C0ZOB;
import X.C0ZP7;
import X.C0ZPO;
import X.C0ZQ9;
import X.C0ZQS;
import X.C0ZQU;
import X.C1926707Zu;
import X.C903570ZQa;
import X.C903580ZQb;
import X.C905480ZXj;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderView;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class RevenueExtraRenderController implements ILivePlayerExtraRenderController {
    public final C905480ZXj LIZ;
    public final LivePlayerClient LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public C0ZPO LJFF;
    public C0ZPO LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public PlayerExtraRenderInfo LJIIIZ;

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final View LIZJ() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJ(PlayerMainRenderLayoutConfig mainConfig, C0ZQ9 c0zq9) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final int LJIIIZ() {
        return 2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIL() {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILIIL() {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILJJIL(C903570ZQa c903570ZQa) {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final String LJIJ() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean LJIL() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJJ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean isGameRoom() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final PlayerExtraRenderInfo LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final C905480ZXj LJJI() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final boolean isEnable() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final ILivePlayerExtraRenderController.EventHub LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final int LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJJIFFI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LIZ() {
        ViewGroup viewGroup;
        C0ZQU c0zqu = (C0ZQU) this.LJIIIIZZ.getValue();
        ExtraRenderView extraRenderView = c0zqu.LIZIZ;
        if (extraRenderView != null) {
            extraRenderView.setVisibility(8);
        }
        ExtraRenderView extraRenderView2 = c0zqu.LIZIZ;
        if (extraRenderView2 != null) {
            ViewParent parent = extraRenderView2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, extraRenderView2);
            }
        }
        c0zqu.LIZIZ = null;
    }

    public final void LJJIII() {
        ITTLivePlayer iTTLivePlayer;
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        C0ZQS c0zqs = (C0ZQS) this.LJII.getValue();
        c0zqs.LIZ.LIZIZ.getEventHub().getSeiUpdate().removeObserver(c0zqs.LIZIZ);
        RevenueExtraRenderController revenueExtraRenderController = c0zqs.LIZ;
        if (revenueExtraRenderController.LJ) {
            revenueExtraRenderController.LJ = false;
            if (!revenueExtraRenderController.LIZIZ.multiRenderController().isEnable() && (iTTLivePlayer = revenueExtraRenderController.LIZ.f2671m) != null) {
                iTTLivePlayer.cropSurfaceOrSurfaceHolder(0.0f, 0.0f, 1.0f, 1.0f, 0);
            }
            c0zqs.LIZ.LIZ();
            RevenueExtraRenderController revenueExtraRenderController2 = c0zqs.LIZ;
            revenueExtraRenderController2.LJFF = null;
            revenueExtraRenderController2.LJI = null;
            revenueExtraRenderController2.LIZLLL = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final PlayerMainApplyConfig LJII(PlayerMainRenderLayoutConfig mainConfig) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        return new PlayerMainApplyConfig(0, 0, 0, 0, false, false, 0, null, 255);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILLIIL(C0ZOB c0zob) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIIZILJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIJI(C903580ZQb desInfo) {
        Intrinsics.checkNotNullParameter(desInfo, "desInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final void LJIILL(PlayerExtraRenderInfo renderInfo) {
        JSONObject jSONObject;
        Context context;
        PlayerExtraRenderInfo playerExtraRenderInfo;
        String str;
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        if (this.LIZJ) {
            return;
        }
        String str2 = renderInfo.LJIIIIZZ;
        if (str2 == null) {
            str2 = "";
        }
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService == null || (jSONObject = iLivePlayerHostServiceHostService.readSeiJsonCache(str2)) == null) {
                jSONObject = new JSONObject(str2);
            }
            JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "app_data"));
            JSONObject jSONObject3 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject2, "anchor_interact_info"));
            int i = JSONObjectProtectorUtils.getInt(jSONObject3, "layout_type");
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject3, "is_horizontal");
            if (new JSONArray(JSONObjectProtectorUtils.getString(jSONObject2, "grids")).length() <= 2 && i == 2 && i2 == 1) {
                this.LIZJ = true;
                C0ZQU c0zqu = (C0ZQU) this.LJIIIIZZ.getValue();
                IRenderView renderView = this.LIZIZ.getRenderView();
                if (renderView != null) {
                    context = renderView.getContext();
                } else {
                    context = null;
                }
                c0zqu.LIZ(context);
                this.LJIIIZ = renderInfo;
                C0ZQS c0zqs = (C0ZQS) this.LJII.getValue();
                c0zqs.LIZ.LIZ.g.getEventHub().getSeiUpdate().observeForever(c0zqs.LIZIZ);
                RevenueExtraRenderController revenueExtraRenderController = c0zqs.LIZ;
                if (revenueExtraRenderController != null && (playerExtraRenderInfo = revenueExtraRenderController.LJIIIZ) != null && (str = playerExtraRenderInfo.LJIIIIZZ) != null) {
                    revenueExtraRenderController.LIZLLL = str;
                    C0ZQS.LIZIZ(c0zqs, str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.RevenueExtraRenderController", "chseival", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController
    public final View LJFF(Context context, C1926707Zu clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public RevenueExtraRenderController(C905480ZXj playerContext, LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = playerContext;
        this.LIZIZ = client;
        this.LIZLLL = "";
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 418));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 419));
        this.LJIIIZ = new PlayerExtraRenderInfo(0);
    }

    public final void LJJII(C0ZPO areaInfo, int i) {
        Point videoSize;
        int i2;
        View selfView;
        Intrinsics.checkNotNullParameter(areaInfo, "areaInfo");
        if (!this.LIZ.g.isTextureRender() && !this.LIZ.g.isDynamicOpenTextureRender()) {
            this.LIZ.g.dynamicOpenTextureRender();
        }
        this.LJ = true;
        LivePlayerClient livePlayerClient = this.LIZ.g;
        IPlayerFeature.LIZ.getClass();
        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("use_surface_crop"));
        ITTLivePlayer iTTLivePlayer = this.LIZ.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.cropSurfaceOrSurfaceHolder(areaInfo.LIZ, areaInfo.LIZIZ, areaInfo.LIZJ, areaInfo.LIZLLL, i);
        }
        if (i != 0) {
            if (i == 1) {
                final C0ZQU c0zqu = (C0ZQU) this.LJIIIIZZ.getValue();
                c0zqu.getClass();
                c0zqu.LIZ(null);
                c0zqu.LIZJ = true;
                IRenderView renderView = c0zqu.LIZ.LIZIZ.getRenderView();
                if (renderView != null && (selfView = renderView.getSelfView()) != null) {
                    TimonTransmit.android_view_View_post(selfView, new Runnable() { // from class: X.0ZQT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup viewGroup;
                            JSONObject jSONObject;
                            JSONObject jSONObject2;
                            ViewGroup viewGroup2;
                            View selfView2;
                            C0ZQU c0zqu2 = c0zqu;
                            c0zqu2.LIZJ = false;
                            IRenderView renderView2 = c0zqu2.LIZ.LIZIZ.getRenderView();
                            ViewParent parent = null;
                            if (renderView2 != null && (selfView2 = renderView2.getSelfView()) != null) {
                                parent = selfView2.getParent();
                            }
                            if ((parent instanceof LivePlayerView) && (viewGroup = (ViewGroup) parent) != null) {
                                C0ZQU c0zqu3 = c0zqu;
                                ExtraRenderView extraRenderView = c0zqu3.LIZIZ;
                                if (extraRenderView != null) {
                                    ViewParent parent2 = extraRenderView.getParent();
                                    if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, extraRenderView);
                                    }
                                    extraRenderView.LIZ();
                                    c0zqu3.LIZ.getClass();
                                    extraRenderView.setScaleType(3);
                                    extraRenderView.setVideoSize(new Pair<>(Integer.valueOf(c0zqu3.LIZ.LJIIIZ.LIZJ.LIZIZ), Integer.valueOf(c0zqu3.LIZ.LJIIIZ.LIZJ.LIZJ)));
                                    viewGroup.addView(extraRenderView);
                                    if (extraRenderView.getVisibility() == 8) {
                                        extraRenderView.setVisibility(0);
                                    }
                                }
                                try {
                                    C0ZQU c0zqu4 = c0zqu;
                                    String str = c0zqu4.LIZ.LIZLLL;
                                    if (str != null) {
                                        try {
                                            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                                            if (iLivePlayerHostServiceHostService == null || (jSONObject = iLivePlayerHostServiceHostService.readSeiJsonCache(str)) == null) {
                                                jSONObject = new JSONObject(str);
                                            }
                                            JSONArray jSONArray = new JSONArray(JSONObjectProtectorUtils.getString(new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "app_data")), "grids"));
                                            if (jSONArray.length() >= 2) {
                                                if (JSONArrayProtectorUtils.getJSONObject(jSONArray, 0).optDouble("w") == 1.0d) {
                                                    jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 1);
                                                } else {
                                                    jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
                                                }
                                                Intrinsics.checkNotNull(jSONObject2);
                                                c0zqu4.LIZIZ(jSONObject2);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.RevenueExtraRenderViewManager$cropExtraRender$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                    ExtraRenderView extraRenderView2 = c0zqu.LIZIZ;
                                    if (extraRenderView2 != null) {
                                        extraRenderView2.setVisibility(0);
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.ext7.RevenueExtraRenderViewManager$cropExtraRender$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        ITTLivePlayer iTTLivePlayer2 = this.LIZ.f2671m;
        if (iTTLivePlayer2 == null || (videoSize = iTTLivePlayer2.getVideoSize()) == null || (i2 = videoSize.x) == 0 || videoSize.y == 0) {
            return;
        }
        Pair pair = new Pair(Float.valueOf(i2), Float.valueOf(videoSize.y));
        int iFloatValue = (int) (areaInfo.LIZJ * ((Number) pair.getFirst()).floatValue());
        int iFloatValue2 = (int) (areaInfo.LIZLLL * ((Number) pair.getSecond()).floatValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main frame notify new video size width : ");
        sb.append(iFloatValue);
        sb.append(", height : ");
        sb.append(iFloatValue2);
        sb.append("; origin video size width : ");
        sb.append(((Number) pair.getFirst()).floatValue());
        sb.append(", height : ");
        sb.append(((Number) pair.getSecond()).floatValue());
        LJJ(StringBuilderCache.release(sb), false);
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LJIIIZ;
        C0ZP7 c0zp7 = new C0ZP7(NitaOptAB.OPEN_ALL);
        c0zp7.LIZ = areaInfo;
        c0zp7.LIZIZ = iFloatValue;
        c0zp7.LIZJ = iFloatValue2;
        playerExtraRenderInfo.getClass();
        playerExtraRenderInfo.LIZIZ = c0zp7;
        this.LIZ.g.setVideoSize(TuplesKt.to(Integer.valueOf(iFloatValue), Integer.valueOf(iFloatValue2)));
        this.LIZ.g.getEventHub().getVideoSizeChanged().setValue(this.LIZ.g.getVideoSize());
    }
}
