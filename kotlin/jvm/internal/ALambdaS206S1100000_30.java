package kotlin.jvm.internal;

import X.C1355870lHK;
import X.C1429820nCb;
import X.C1432250nGW;
import X.C1432260nGX;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1464410o6O;
import X.C1465310o7q;
import X.C1465630o8M;
import X.C1465850o8i;
import X.C1482800oa3;
import X.C268930AZc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1280804t1;
import X.InterfaceC1432320nGd;
import X.InterfaceC1458630nx4;
import X.InterfaceC1465010o7M;
import X.InterfaceC1482660oZp;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.broadcastgame.opengame.runtime.AudiencePluginRuntime;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.OpenOPAppHelper;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS206S1100000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIZILJ(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        ((PreviewToolbarDataContext) aLambdaS206S1100000_30.l1).LJIIL(aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        InterfaceC1432320nGd.LJJIII.LIZJ(((C1432250nGW) aLambdaS206S1100000_30.l1).f, Boolean.TRUE);
        InterfaceC1280804t1 interfaceC1280804t1 = ((C1432250nGW) aLambdaS206S1100000_30.l1).s;
        if (interfaceC1280804t1 != null) {
            interfaceC1280804t1.LIZJ(aLambdaS206S1100000_30.s0, false, true);
        }
        RxBus.LIZJ().LIZ(new C1355870lHK(aLambdaS206S1100000_30.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        InterfaceC1432320nGd.LJJIII.LIZJ(((LiveStickerDialog) aLambdaS206S1100000_30.l1).type, Boolean.TRUE);
        StickerSearchBox stickerSearchBox = (StickerSearchBox) ((LiveStickerDialog) aLambdaS206S1100000_30.l1)._$_findCachedViewById(R.id.w44);
        if (stickerSearchBox != null) {
            stickerSearchBox.D1(aLambdaS206S1100000_30.s0);
        }
        C1432260nGX.LJII(aLambdaS206S1100000_30.s0, ((LiveStickerDialog) aLambdaS206S1100000_30.l1).page);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on small card anim end, anim url:");
        sb.append(aLambdaS206S1100000_30.s0);
        C268930AZc.LIZJ("SnowToolbarContextService", StringBuilderCache.release(sb));
        ((Function0) aLambdaS206S1100000_30.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS206S1100000_30 aLambdaS206S1100000_30) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        if (!((JSBridgeManager) aLambdaS206S1100000_30.l1).LJIILL) {
            ((JSBridgeManager) aLambdaS206S1100000_30.l1).LJ();
        }
        JSBridgeManager jSBridgeManager = (JSBridgeManager) aLambdaS206S1100000_30.l1;
        boolean z = !jSBridgeManager.LJIILL;
        String str2 = aLambdaS206S1100000_30.s0;
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("total", z);
        JSONObject jSONObject2 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(jSBridgeManager.LIZLLL());
        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
            str = "88888";
        }
        jSONObject2.put("virtual_aid", str);
        interfaceC1458630nx4LJZ.LIZIZ(null, "async_register_jsb_method", str2, jSONObject, null, null, jSONObject2, 0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ((OpenOPAppHelper.CheckMiniAppRunningNode) aLambdaS206S1100000_30.l1).LIZIZ.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
        IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String strLIZJ = "";
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk12 = c1462200o2pLIZ.Zk1()) == null || (value2 = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo = value2.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            strLIZJ = value.LIZJ();
        }
        iOpenPlatformAnchorService.reportExitMpBind(str, strLIZJ, "change_mp");
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).unmount();
        OpenOPAppHelper.LIZJ(((OpenOPAppHelper.CheckMiniAppRunningNode) aLambdaS206S1100000_30.l1).LIZ, aLambdaS206S1100000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS206S1100000_30 aLambdaS206S1100000_30) {
        String strOptString;
        C1465850o8i c1465850o8i;
        C1465850o8i c1465850o8i2;
        AudiencePluginRuntime audiencePluginRuntime;
        AudiencePluginManager audiencePluginManager = (AudiencePluginManager) aLambdaS206S1100000_30.l1;
        String str = aLambdaS206S1100000_30.s0;
        audiencePluginManager.getClass();
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "open_game_heartbeat_sei", false, 2, (Object) null)) {
            try {
                LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
                String strOptString2 = liveSeiUtil.getRawSeiJsonObject(str).optString("open_game_heartbeat_sei");
                if (strOptString2 != null) {
                    try {
                        JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(strOptString2);
                        rawSeiJsonObject.optInt("interact_id");
                        if (LiveFlavorUtils.isDouyinOrHuoshan && !Intrinsics.areEqual(rawSeiJsonObject.optString("interact_id"), String.valueOf(InteractID.OpenMicroApp.getValue())) && (strOptString = rawSeiJsonObject.optString("conn_id")) != null) {
                            long jOptLong = rawSeiJsonObject.optLong("time_stamp", 0L);
                            InterfaceC1465010o7M interfaceC1465010o7M = audiencePluginManager.f;
                            if ((interfaceC1465010o7M instanceof AudiencePluginRuntime) && (audiencePluginRuntime = (AudiencePluginRuntime) interfaceC1465010o7M) != null) {
                                audiencePluginRuntime.LJJ(jOptLong);
                            }
                            long jOptLong2 = rawSeiJsonObject.optLong("game_status", 2L);
                            if (jOptLong2 == 1 && audiencePluginManager.o && (c1465850o8i2 = audiencePluginManager.f5714m) != null) {
                                audiencePluginManager.o = false;
                                OpenPlatformMonitorUtils openPlatformMonitorUtils = OpenPlatformMonitorUtils.LIZ;
                                C1464410o6O c1464410o6O = new C1464410o6O(c1465850o8i2.LIZ, c1465850o8i2.LJ, c1465850o8i2.LJI);
                                C1465630o8M c1465630o8M = new C1465630o8M(audiencePluginManager.LJIILJJIL(), "audience", 12);
                                LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
                                openPlatformMonitorUtils.getClass();
                                OpenPlatformMonitorUtils.LIZJ("ttlive_open_platform_audience_receive_status_sei", eventType, c1464410o6O, c1465630o8M, 0, null, null, null).LIZLLL();
                            }
                            if (audiencePluginManager.l && (c1465850o8i = audiencePluginManager.f5714m) != null && c1465850o8i.LJII == Long.parseLong(strOptString) && jOptLong2 == 2) {
                                C1465310o7q.LJI("命中sei兜底逻辑, 结束插件", "");
                                audiencePluginManager.LJJ("sei");
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.aud16", "orec1sei", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.aud16", "orec1sei", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(JSBridgeManager jSBridgeManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSBridgeManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(AudiencePluginManager audiencePluginManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = audiencePluginManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(OpenOPAppHelper.CheckMiniAppRunningNode checkMiniAppRunningNode, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkMiniAppRunningNode;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(C1432250nGW c1432250nGW, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1432250nGW;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(LiveStickerDialog liveStickerDialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveStickerDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S1100000_30(PreviewToolbarDataContext previewToolbarDataContext, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewToolbarDataContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS206S1100000_30(String str, String str2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }
}
