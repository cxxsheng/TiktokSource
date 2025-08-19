package kotlin.jvm.internal;

import X.C0PIE;
import X.C0PWQ;
import X.C0QBT;
import X.C646040PFn;
import X.C654600PfD;
import android.widget.FrameLayout;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PerformXPlayPreCheckResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusPreviewDialog;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS635S0200000_15 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS635S0200000_15(OpusPreviewDialog opusPreviewDialog, FrameLayout frameLayout, int i) {
        super(3);
        this.$t = i;
        this.l1 = opusPreviewDialog;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS635S0200000_15(PerformXPlayPreCheckResultModel performXPlayPreCheckResultModel, C0PIE c0pie, int i) {
        super(3);
        this.$t = i;
        this.l0 = performXPlayPreCheckResultModel;
        this.l1 = c0pie;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS635S0200000_15(IRoom iRoom, C0QBT c0qbt, int i) {
        super(3);
        this.$t = i;
        this.l0 = iRoom;
        this.l1 = c0qbt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS635S0200000_15 aLambdaS635S0200000_15, Object obj, Object obj2, Object obj3) {
        JsonObject jsonObjectLIZ;
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        C646040PFn c646040PFnLIZ = ((PerformXPlayPreCheckResultModel) aLambdaS635S0200000_15.l0).LIZ();
        if (c646040PFnLIZ != null && (jsonObjectLIZ = c646040PFnLIZ.LIZ()) != null) {
            jsonObjectLIZ.addProperty("code", Integer.valueOf(iIntValue));
            jsonObjectLIZ.addProperty("msg", msg);
            jsonObjectLIZ.addProperty("finished", Boolean.valueOf(zBooleanValue));
        }
        ((C0PIE) aLambdaS635S0200000_15.l1).finishWithResult((PerformXPlayPreCheckResultModel) aLambdaS635S0200000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS635S0200000_15 aLambdaS635S0200000_15, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        KtvMVInfo info = (KtvMVInfo) obj2;
        C654600PfD vh = (C654600PfD) obj3;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(vh, "vh");
        if (((OpusPreviewDialog) aLambdaS635S0200000_15.l1).getCurrentOpusModel().LJII().getValue() != null && Intrinsics.areEqual(((OpusPreviewDialog) aLambdaS635S0200000_15.l1).getCurrentOpusModel().LJII().getValue(), info)) {
            ((FrameLayout) aLambdaS635S0200000_15.l0).performClick();
            Function1<C0PWQ, Boolean> playImmediatelyChecker = ((OpusPreviewDialog) aLambdaS635S0200000_15.l1).getPlayImmediatelyChecker();
            boolean z = false;
            if (playImmediatelyChecker != null && playImmediatelyChecker.invoke(((OpusPreviewDialog) aLambdaS635S0200000_15.l1).getSongInfo()).booleanValue()) {
                z = true;
            }
            ((OpusPreviewDialog) aLambdaS635S0200000_15.l1).showPlayingCoverUI(z, vh);
        } else {
            vh.k2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS635S0200000_15 aLambdaS635S0200000_15, Object obj, Object obj2, Object obj3) throws JSONException {
        int uiLayout;
        int i;
        Pair pair;
        String clientUiInfo;
        C0QBT c0qbt;
        LivePlayerView livePlayerView;
        ILinkerDetail linkerDetail = ((IRoom) aLambdaS635S0200000_15.l0).getLinkerDetail();
        if (linkerDetail != null) {
            uiLayout = linkerDetail.getUiLayout();
        } else {
            uiLayout = 0;
        }
        int seiVersionFromUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getSeiVersionFromUILayout(uiLayout);
        JSONObject jSONObject = new JSONObject();
        C0QBT c0qbt2 = (C0QBT) aLambdaS635S0200000_15.l1;
        JSONObject jSONObject2 = c0qbt2.LJIILLIIL;
        int iOptInt = 640;
        if (jSONObject2 != null) {
            int iOptInt2 = jSONObject2.optInt("width");
            JSONObject jSONObject3 = c0qbt2.LJIILLIIL;
            if (jSONObject3 != null) {
                iOptInt = jSONObject3.optInt("height");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPreLoadCanvasWH, canvasWidth=");
            sb.append(iOptInt2);
            sb.append(", canvasHeight=");
            sb.append(iOptInt);
            ALogger.i("InteractPlayViewManager", StringBuilderCache.release(sb));
            pair = TuplesKt.to(Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt));
        } else {
            if (uiLayout == 13) {
                i = OpenOptimizeTakePhotoMaxH.OPTION_H;
                iOptInt = OpenOptimizeTakePhotoMaxW.OPTION_W;
            } else {
                i = 360;
                if (uiLayout == 14) {
                    i = 1440;
                    iOptInt = 1080;
                }
            }
            pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(iOptInt));
        }
        jSONObject.put("width", ((Number) pair.getFirst()).intValue());
        jSONObject.put("height", ((Number) pair.getSecond()).intValue());
        C0QBT c0qbt3 = (C0QBT) aLambdaS635S0200000_15.l1;
        ILinkerDetail linkerDetail2 = ((IRoom) aLambdaS635S0200000_15.l0).getLinkerDetail();
        if (linkerDetail2 != null) {
            linkerDetail2.getUiLayout();
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.LJIIJ(IInteractService.class);
        ILinkerDetail linkerDetail3 = ((IRoom) aLambdaS635S0200000_15.l0).getLinkerDetail();
        String clientUiInfo2 = null;
        if (linkerDetail3 != null) {
            clientUiInfo = linkerDetail3.getClientUiInfo();
        } else {
            clientUiInfo = null;
        }
        c0qbt3.LJIJI(iInteractService.parseClientUIInfo(clientUiInfo));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiLinkLoadWidget#onBackendCB#resizePlayView, mLivePlayView = ");
        sb2.append(((C0QBT) aLambdaS635S0200000_15.l1).LJIIJ);
        sb2.append(", ver = ");
        sb2.append(seiVersionFromUILayout);
        sb2.append(", uiLayout = ");
        sb2.append(uiLayout);
        sb2.append(", clientUiInfo = ");
        ILinkerDetail linkerDetail4 = ((IRoom) aLambdaS635S0200000_15.l0).getLinkerDetail();
        if (linkerDetail4 != null) {
            clientUiInfo2 = linkerDetail4.getClientUiInfo();
        }
        sb2.append(clientUiInfo2);
        ALogger.i("InteractPlayViewManager", StringBuilderCache.release(sb2));
        if (uiLayout != 0 && seiVersionFromUILayout != 0 && (livePlayerView = (c0qbt = (C0QBT) aLambdaS635S0200000_15.l1).LJIIJ) != null) {
            Intrinsics.checkNotNull(livePlayerView);
            c0qbt.LJIILL(seiVersionFromUILayout, uiLayout, jSONObject, livePlayerView, null);
        }
        return Unit.INSTANCE;
    }
}
