package kotlin.jvm.internal;

import X.AbstractC1469590oEk;
import X.C1432260nGX;
import X.C1440740nUD;
import X.C1464590o6g;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1469600oEl;
import X.C1469650oEq;
import X.C1470590oGM;
import X.C1474180oM9;
import X.InterfaceC1162204Zt;
import X.InterfaceC1415590mpe;
import X.InterfaceC1465010o7M;
import X.InterfaceC1616790s4A;
import android.app.Activity;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewVisibilityGroupLiveSchemaHandlerWidget;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchPageView;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchTabView;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS158S1200000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        Activity activity = (Activity) aLambdaS158S1200000_30.l1;
        String str = aLambdaS158S1200000_30.s0;
        InterfaceC1415590mpe interfaceC1415590mpe = (InterfaceC1415590mpe) aLambdaS158S1200000_30.l2;
        minorInterceptor.getClass();
        MinorInterceptor.LJFF(activity, 2, str, interfaceC1415590mpe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        Activity activity = (Activity) aLambdaS158S1200000_30.l1;
        String str = aLambdaS158S1200000_30.s0;
        InterfaceC1415590mpe interfaceC1415590mpe = (InterfaceC1415590mpe) aLambdaS158S1200000_30.l2;
        minorInterceptor.getClass();
        MinorInterceptor.LJFF(activity, 2, str, interfaceC1415590mpe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        StickerSearchBox searchBox = ((StickerSearchPageView) aLambdaS158S1200000_30.l2).getSearchBox();
        if (searchBox != null) {
            searchBox.D1(aLambdaS158S1200000_30.s0);
        }
        C1432260nGX.LJII(aLambdaS158S1200000_30.s0, ((LiveEffectScene) aLambdaS158S1200000_30.l1).getPage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        AbstractC1469590oEk.openMiniApp$default((PreviewAnchorLaunchContextService) aLambdaS158S1200000_30.l2, aLambdaS158S1200000_30.s0, (C1469600oEl) aLambdaS158S1200000_30.l1, null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        StickerSearchViewModel searchViewModel = ((StickerSearchTabView) aLambdaS158S1200000_30.l2).getSearchViewModel();
        if (searchViewModel != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) searchViewModel.l.LIZ(searchViewModel, StickerSearchViewModel.f5791m[3])) != null) {
            interfaceC1616790s4A.LIZ(aLambdaS158S1200000_30.s0);
        }
        C1432260nGX.LJII(aLambdaS158S1200000_30.s0, ((LiveEffectScene) aLambdaS158S1200000_30.l1).getPage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        LiveLoadingDialog liveLoadingDialog = ((PreviewVisibilityGroupLiveSchemaHandlerWidget) aLambdaS158S1200000_30.l2).s;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
        if (!((PreviewVisibilityGroupLiveSchemaHandlerWidget) aLambdaS158S1200000_30.l2).r) {
            ((StartLiveViewModel) aLambdaS158S1200000_30.l1).Rl1().setValue(15);
            ToastUtil.centerToast(R.string.__res_0x7f11ab91);
            ALogger.i(((PreviewVisibilityGroupLiveSchemaHandlerWidget) aLambdaS158S1200000_30.l2).p, "updateAllVisibilityUsers success");
            ((StartLiveViewModel) aLambdaS158S1200000_30.l1).pm1().setValue(Boolean.TRUE);
            InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1 = ((StartLiveViewModel) aLambdaS158S1200000_30.l1).dl1();
            if (interfaceC1162204ZtDl1 != null) {
                interfaceC1162204ZtDl1.setValue(new C1440740nUD(1, aLambdaS158S1200000_30.s0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        C1464590o6g pluginInfo;
        C1464590o6g pluginInfo2;
        Object[] objArr = new Object[3];
        objArr[0] = "on certificate success";
        objArr[1] = ", boot info: ";
        InterfaceC1465010o7M interfaceC1465010o7M = ((AudiencePluginManager) aLambdaS158S1200000_30.l2).f;
        C1465560o8F c1465560o8F = null;
        if (interfaceC1465010o7M != null && (pluginInfo2 = interfaceC1465010o7M.getPluginInfo()) != null) {
            c1465560o8F = pluginInfo2.LJ;
        }
        objArr[2] = c1465560o8F;
        C1465310o7q.LJFF("AudiencePluginManager", objArr);
        InterfaceC1465010o7M interfaceC1465010o7M2 = ((AudiencePluginManager) aLambdaS158S1200000_30.l2).f;
        if (interfaceC1465010o7M2 != null && (pluginInfo = interfaceC1465010o7M2.getPluginInfo()) != null && pluginInfo.LJ != null) {
            AudiencePluginManager audiencePluginManager = (AudiencePluginManager) aLambdaS158S1200000_30.l2;
            audiencePluginManager.p.LJ = true;
            audiencePluginManager.w = aLambdaS158S1200000_30.s0;
            audiencePluginManager.x = (Map) aLambdaS158S1200000_30.l1;
            audiencePluginManager.v = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS158S1200000_30 aLambdaS158S1200000_30) {
        if (C1470590oGM.LIZ.getValue().LIZJ()) {
            ((CommonLaunchContextService) aLambdaS158S1200000_30.l2).doOpenMicroApp(aLambdaS158S1200000_30.s0, (Function0) aLambdaS158S1200000_30.l1);
        } else {
            ((C1474180oM9) ((CommonLaunchContextService) aLambdaS158S1200000_30.l2).getOpenPlatformContext().LIZIZ(C1474180oM9.class)).LJII(new ALambdaS112S1200000_30((CommonLaunchContextService) aLambdaS158S1200000_30.l2, (CommonLaunchContextService) aLambdaS158S1200000_30.s0, (String) aLambdaS158S1200000_30.l1, (Function0<Unit>) 12), C1469650oEq.LIZ(aLambdaS158S1200000_30.s0), AFLambdaS328S0000000_30.get$arr$(359));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S1200000_30(CommonLaunchContextService commonLaunchContextService, CommonLaunchContextService commonLaunchContextService2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = commonLaunchContextService;
        this.s0 = commonLaunchContextService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1200000_30(PreviewAnchorLaunchContextService previewAnchorLaunchContextService, String str, C1469600oEl c1469600oEl, int i) {
        super(0);
        this.$t = i;
        this.l2 = previewAnchorLaunchContextService;
        this.s0 = str;
        this.l1 = c1469600oEl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S1200000_30(AudiencePluginManager audiencePluginManager, AudiencePluginManager audiencePluginManager2, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = audiencePluginManager;
        this.s0 = audiencePluginManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1200000_30(StickerSearchTabView stickerSearchTabView, String str, LiveEffectScene liveEffectScene, int i) {
        super(0);
        this.$t = i;
        this.l2 = stickerSearchTabView;
        this.s0 = str;
        this.l1 = liveEffectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1200000_30(StickerSearchPageView stickerSearchPageView, String str, LiveEffectScene liveEffectScene, int i) {
        super(0);
        this.$t = i;
        this.l2 = stickerSearchPageView;
        this.s0 = str;
        this.l1 = liveEffectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1200000_30(Activity activity, String str, InterfaceC1415590mpe interfaceC1415590mpe, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
        this.l2 = interfaceC1415590mpe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1200000_30(PreviewVisibilityGroupLiveSchemaHandlerWidget previewVisibilityGroupLiveSchemaHandlerWidget, StartLiveViewModel startLiveViewModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = previewVisibilityGroupLiveSchemaHandlerWidget;
        this.l1 = startLiveViewModel;
        this.s0 = str;
    }
}
