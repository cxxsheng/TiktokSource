package kotlin.jvm.internal;

import X.C0I9Q;
import X.C0I9W;
import X.C0V30;
import X.C0V6W;
import X.C0VA1;
import X.C0VMG;
import X.C0VSS;
import X.C0X1W;
import X.C112J;
import X.C1240920iHv;
import X.C1582970rBc;
import X.C1746720vRj;
import X.C780340UcX;
import X.C785060Uk9;
import X.C793650Uy0;
import X.C797470V9y;
import X.C799570VIa;
import X.C799730VIq;
import X.C801500VPl;
import X.C812730Vng;
import X.C812830Vnq;
import X.C923160a1P;
import X.InterfaceC791880Uv9;
import X.InterfaceC807570VfM;
import X.InterfaceC807590VfO;
import X.InterfaceC812740Vnh;
import X.InterfaceC812750Vni;
import X.ViewOnClickListenerC797480V9z;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.authorize.AuthorizeFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.errorhandler.HotsoonThirdPartyNoAccountHandler;
import com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.openplatform.ui.AuthSwitchAccountDialog;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity$startCountDownTime$1;
import com.ss.android.ugc.aweme.poi.ocr.model.Status;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.OnErrorAction;
import kotlin.io.TerminateException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class ALambdaS956S0100000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C799570VIa c799570VIa, int i) {
        super(2);
        this.$t = i;
        this.l0 = c799570VIa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C799730VIq c799730VIq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c799730VIq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C923160a1P c923160a1P, int i) {
        super(2);
        this.$t = i;
        this.l0 = c923160a1P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C1746720vRj c1746720vRj, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1746720vRj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C112J c112j, int i) {
        super(2);
        this.$t = i;
        this.l0 = c112j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(Fragment fragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = gamePromoteCommentDetailAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(AvCallPanelContainer avCallPanelContainer, int i) {
        super(2);
        this.$t = i;
        this.l0 = avCallPanelContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(LynxInitDataWrapper lynxInitDataWrapper, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxInitDataWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(Callback callback, int i) {
        super(2);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(TemplateData templateData, int i) {
        super(2);
        this.$t = i;
        this.l0 = templateData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(DYUnbindMobileActivity dYUnbindMobileActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = dYUnbindMobileActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(HotsoonThirdPartyNoAccountHandler hotsoonThirdPartyNoAccountHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = hotsoonThirdPartyNoAccountHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(TwiceAccountConfirmFragment twiceAccountConfirmFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = twiceAccountConfirmFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(ImStreamProcessor imStreamProcessor, int i) {
        super(2);
        this.$t = i;
        this.l0 = imStreamProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(AuthSwitchAccountDialog authSwitchAccountDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = authSwitchAccountDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(LifeServiceOCRScanActivity lifeServiceOCRScanActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = lifeServiceOCRScanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(EasySwitchAccountDialog easySwitchAccountDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = easySwitchAccountDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(PrivacyPrivateAccountItemAction privacyPrivateAccountItemAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = privacyPrivateAccountItemAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS956S0100000_19(List list, List<String> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(C1582970rBc c1582970rBc, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1582970rBc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(SearchFluencyMonitor searchFluencyMonitor, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchFluencyMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(MultiAccountsManagerActivity multiAccountsManagerActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = multiAccountsManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(ViewOnClickListenerC797480V9z viewOnClickListenerC797480V9z, int i) {
        super(2);
        this.$t = i;
        this.l0 = viewOnClickListenerC797480V9z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry, int i) {
        super(2);
        this.$t = i;
        this.l0 = fluxComponentLifecycleRegistry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS956S0100000_19(Function2 function2, Function2<? super TemplateBundle, ? super Long, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(InterfaceC812740Vnh interfaceC812740Vnh, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC812740Vnh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS956S0100000_19(AuthorizeFragment authorizeFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = authorizeFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((GamePromoteCommentDetailAdapterV2) aLambdaS956S0100000_19.l0).p.invoke(Boolean.valueOf(((Boolean) obj2).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        AccountMobHelper.LJIIJ("delete_second_mobile", "cancel");
        ((DYUnbindMobileActivity) aLambdaS956S0100000_19.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((C799570VIa) aLambdaS956S0100000_19.l0).LJ = false;
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        return Integer.valueOf(((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj).LIZJ) - ((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj2).LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        return Integer.valueOf(((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj).LIZJ) - ((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj2).LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C797470V9y.LIZIZ(Integer.valueOf(((TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0).P), "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((ViewOnClickListenerC797480V9z) aLambdaS956S0100000_19.l0).ZV();
        C797470V9y.LIZIZ(null, "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        C923160a1P c923160a1P = (C923160a1P) aLambdaS956S0100000_19.l0;
        c923160a1P.getClass();
        c923160a1P.LIZIZ.LIZJ.put(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        return Integer.valueOf(((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj).LIZJ) - ((List) aLambdaS956S0100000_19.l0).indexOf(((CountryCode) obj2).LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        if (iIntValue == 2) {
            ((AvCallPanelContainer) aLambdaS956S0100000_19.l0).LJIJJLI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        LifeServiceOCRScanActivity$startCountDownTime$1 lifeServiceOCRScanActivity$startCountDownTime$1 = ((LifeServiceOCRScanActivity) aLambdaS956S0100000_19.l0).v;
        if (lifeServiceOCRScanActivity$startCountDownTime$1 != null) {
            CallbackContextCarrier.captureAndSet(lifeServiceOCRScanActivity$startCountDownTime$1);
            lifeServiceOCRScanActivity$startCountDownTime$1.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        ((SearchFluencyMonitor) aLambdaS956S0100000_19.l0).a.put(k, obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        TemplateBundle templateBundle = (TemplateBundle) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        Function2 function2 = (Function2) aLambdaS956S0100000_19.l0;
        if (function2 != null) {
            function2.invoke(templateBundle, Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object v) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((TemplateData) aLambdaS956S0100000_19.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object v) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((TemplateData) aLambdaS956S0100000_19.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object v) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((LynxInitDataWrapper) aLambdaS956S0100000_19.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object v) {
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((TemplateData) aLambdaS956S0100000_19.l0).put(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        String a = (String) obj;
        String b = (String) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        C1582970rBc c1582970rBc = (C1582970rBc) aLambdaS956S0100000_19.l0;
        if (c1582970rBc.l) {
            c1582970rBc.l = false;
            return Boolean.FALSE;
        }
        return Boolean.valueOf(TextUtils.equals(a, b));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorDesc = (String) obj2;
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("platform", ((AuthorizeFragment) aLambdaS956S0100000_19.l0).YV());
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", errorDesc);
        TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", iIntValue, eventJsonBuilderNewBuilder.build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = ((HotsoonThirdPartyNoAccountHandler) aLambdaS956S0100000_19.l0).LIZ.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        Dialog dialog;
        DialogInterface dialog2 = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog2, "dialog");
        C799570VIa c799570VIa = (C799570VIa) aLambdaS956S0100000_19.l0;
        if (dialog2 instanceof Dialog) {
            dialog = (Dialog) dialog2;
        } else {
            dialog = null;
        }
        c799570VIa.getClass();
        C0X1W.LIZ(dialog);
        c799570VIa.LJ = false;
        c799570VIa.LIZ.GV();
        ((C799570VIa) aLambdaS956S0100000_19.l0).LJ = false;
        dialog2.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((C0VMG) AccountProxyService.bindService()).LJIIJ((Activity) aLambdaS956S0100000_19.l0, "delete_second_guide");
        AccountMobHelper.LJIIJ("delete_second_mobile", "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((C0VMG) AccountProxyService.bindService()).LJIIJ(((C112J) aLambdaS956S0100000_19.l0).LIZJ(), "delete_second_guide");
        AccountMobHelper.LJIIJ("delete_second_mobile", "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((SubAccountCallbackType) obj, "<unused var>");
        FragmentActivity activity = ((C799730VIq) aLambdaS956S0100000_19.l0).getActivity();
        String enterFrom = ((C799730VIq) aLambdaS956S0100000_19.l0).getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        AccountSwitcher.LIZ.getClass();
        AccountProxyService.showLogin(activity, enterFrom, "add_account", AccountSwitcher.LIZ(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        MediatorLiveData mediatorLiveDataLIZIZ;
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        d.dismiss();
        MediatorLiveData mediatorLiveDataLIZIZ2 = C0V6W.LIZIZ(((Fragment) aLambdaS956S0100000_19.l0).getActivity());
        if (mediatorLiveDataLIZIZ2 != null) {
            mediatorLiveDataLIZIZ2.setValue(Boolean.FALSE);
        }
        FragmentActivity activity = ((Fragment) aLambdaS956S0100000_19.l0).getActivity();
        if (activity != null && (mediatorLiveDataLIZIZ = C0V30.LIZIZ(activity)) != null) {
            mediatorLiveDataLIZIZ.setValue(((Fragment) aLambdaS956S0100000_19.l0).getArguments());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) throws TerminateException {
        File f = (File) obj;
        IOException e = (IOException) obj2;
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(e, "e");
        if (((Function2) aLambdaS956S0100000_19.l0).invoke(f, e) != OnErrorAction.TERMINATE) {
            return Unit.INSTANCE;
        }
        throw new TerminateException(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue == 0) {
            ((Callback) aLambdaS956S0100000_19.l0).invoke(0);
        } else {
            ((Callback) aLambdaS956S0100000_19.l0).invoke(1, errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        InterfaceC812740Vnh interfaceC812740Vnh = (InterfaceC812740Vnh) aLambdaS956S0100000_19.l0;
        Boolean boolLIZ = C812830Vnq.LIZ((InterfaceC812750Vni) obj2);
        C812730Vng c812730Vng = (C812730Vng) interfaceC812740Vnh;
        c812730Vng.getClass();
        if (boolLIZ.booleanValue()) {
            ((C0I9W) c812730Vng.LIZ).LIZ(boolLIZ.booleanValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TicketGuard# [init] ticket init result: ");
            sb.append(boolLIZ);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
        } else {
            ((C0I9W) c812730Vng.LIZ).LIZ(false);
            C0I9Q.LIZ("TicketGuard# [init] ticket init false");
        }
        c812730Vng.LIZJ.timestamp.put("ticket_init", Long.valueOf(System.currentTimeMillis() - c812730Vng.LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        String strLIZLLL;
        C0VA1 c0va1 = (C0VA1) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (c0va1 != null && (strLIZLLL = c0va1.LIZLLL()) != null) {
            TwiceAccountConfirmFragment twiceAccountConfirmFragment = (TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0;
            if (zBooleanValue) {
                twiceAccountConfirmFragment.N.add(strLIZLLL);
                Map<String, String> map = twiceAccountConfirmFragment.f8444O;
                String strLIZJ = c0va1.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                map.put(strLIZLLL, strLIZJ);
            } else {
                twiceAccountConfirmFragment.N.remove(strLIZLLL);
                twiceAccountConfirmFragment.f8444O.remove(strLIZLLL);
            }
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0)._$_findCachedViewById(R.id.r_k_res_0x7f0a7863);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(!((TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0).N.isEmpty());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        FluxComponentLifecycle.Event eventDown;
        FluxComponentLifecycle.State lastState = (FluxComponentLifecycle.State) obj;
        FluxComponentLifecycle.State currentState = (FluxComponentLifecycle.State) obj2;
        Intrinsics.checkNotNullParameter(lastState, "lastState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState.compareTo(lastState) > 0) {
            eventDown = lastState.up();
        } else if (currentState.compareTo(lastState) < 0) {
            eventDown = lastState.down();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ERROR：states equals when collect, state = ");
            sb.append(currentState);
            sb.append(", event = ");
            sb.append(((FluxComponentLifecycleRegistry) aLambdaS956S0100000_19.l0).g);
            C1240920iHv.LIZJ(StringBuilderCache.release(sb), null);
            eventDown = ((FluxComponentLifecycleRegistry) aLambdaS956S0100000_19.l0).g;
        }
        if (eventDown != null) {
            ((FluxComponentLifecycleRegistry) aLambdaS956S0100000_19.l0).d = currentState.toAndroidLifecycle();
            Iterator<InterfaceC791880Uv9> it = ((FluxComponentLifecycleRegistry) aLambdaS956S0100000_19.l0).f.iterator();
            while (it.hasNext()) {
                it.next().onLifecycleEvent(eventDown);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        boolean z;
        Pair p1 = (Pair) obj;
        Pair p2 = (Pair) obj2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        if (Intrinsics.areEqual(((C780340UcX) p1.getFirst()).LIZ, ((C780340UcX) p2.getFirst()).LIZ) && Intrinsics.areEqual(p1.getSecond(), p2.getSecond()) && !((C780340UcX) p2.getFirst()).LIZLLL) {
            z = true;
            if (!((ArrayList) ((C1746720vRj) aLambdaS956S0100000_19.l0).LJFF).isEmpty()) {
                C785060Uk9 c785060Uk9 = ((C1746720vRj) aLambdaS956S0100000_19.l0).LJIILJJIL;
                if (c785060Uk9.LIZJ <= 0) {
                    c785060Uk9.LIZJ = System.currentTimeMillis();
                }
            }
            return Boolean.valueOf(z);
        }
        z = false;
        ((C1746720vRj) aLambdaS956S0100000_19.l0).LJIILJJIL.LIZ();
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        C801500VPl c801500VPl = (C801500VPl) obj;
        int iIntValue = ((Number) obj2).intValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "account";
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                objectRef.element = "add";
                AuthSwitchAccountDialog authSwitchAccountDialog = (AuthSwitchAccountDialog) aLambdaS956S0100000_19.l0;
                authSwitchAccountDialog.check(new ALambdaS850S0100000_19(authSwitchAccountDialog, 538), AFLambdaS317S0000000_19.get$arr$(783));
            }
        } else {
            AuthSwitchAccountDialog authSwitchAccountDialog2 = (AuthSwitchAccountDialog) aLambdaS956S0100000_19.l0;
            authSwitchAccountDialog2.check(new ALambdaS544S0200000_19(c801500VPl, authSwitchAccountDialog2, 79), AFLambdaS317S0000000_19.get$arr$(782));
        }
        AuthSwitchAccountDialog authSwitchAccountDialog3 = (AuthSwitchAccountDialog) aLambdaS956S0100000_19.l0;
        AuthLevelViewModel authLevelViewModel = authSwitchAccountDialog3.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_switch_click", new ALambdaS492S0200000_19(authSwitchAccountDialog3, (AuthSwitchAccountDialog) objectRef, (Ref.ObjectRef<String>) 93), true);
        }
        C0X1W.LIZ((AuthSwitchAccountDialog) aLambdaS956S0100000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CompletionBlock<InterfaceC807570VfM> completionBlock = LifeServiceOCRScanActivity.y;
        if (completionBlock != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC807570VfM.class);
            InterfaceC807570VfM interfaceC807570VfM = (InterfaceC807570VfM) xBaseModelCreateXModel;
            interfaceC807570VfM.setStatus(Integer.valueOf(Status.TIMEOUT_CLOSE.getValue()));
            interfaceC807570VfM.setResult("");
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        InterfaceC807590VfO interfaceC807590VfO = LifeServiceOCRScanActivity.z;
        if (interfaceC807590VfO != null) {
            interfaceC807590VfO.LIZ("", Integer.valueOf(Status.TIMEOUT_CLOSE.getValue()), null);
        }
        ((LifeServiceOCRScanActivity) aLambdaS956S0100000_19.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        TwiceAccountConfirmFragment twiceAccountConfirmFragment = (TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0;
        if (!twiceAccountConfirmFragment.N.isEmpty()) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LIZ(twiceAccountConfirmFragment.P, "account_cnt");
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_next_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment", "unbindAccounts", "()V", "0");
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) twiceAccountConfirmFragment._$_findCachedViewById(R.id.r_k_res_0x7f0a7863);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.LOADING);
            }
            String str = "";
            for (String str2 : twiceAccountConfirmFragment.N) {
                if (str.length() == 0) {
                    str = str2;
                } else {
                    str = str + ',' + str2;
                }
            }
            NetworkHelper.LJJJIL(twiceAccountConfirmFragment, Scene.LOGIN, Step.TWICE_ACCOUNT_CONFIRM, str, twiceAccountConfirmFragment.M).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(twiceAccountConfirmFragment, 315), 94)).doOnComplete(new AActionS583S0100000_19(twiceAccountConfirmFragment, 92)).LJIIL();
        }
        C797470V9y.LIZIZ(Integer.valueOf(((TwiceAccountConfirmFragment) aLambdaS956S0100000_19.l0).P), "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        String strLIZLLL;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ViewOnClickListenerC797480V9z viewOnClickListenerC797480V9z = (ViewOnClickListenerC797480V9z) aLambdaS956S0100000_19.l0;
        DmtStatusView dmtStatusView = (DmtStatusView) viewOnClickListenerC797480V9z._$_findCachedViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(viewOnClickListenerC797480V9z.getContext()));
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) viewOnClickListenerC797480V9z._$_findCachedViewById(R.id.uje);
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        View view_$_findCachedViewById = viewOnClickListenerC797480V9z._$_findCachedViewById(R.id._5e8_res_0x7f0acbca);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setClickable(false);
        }
        View view_$_findCachedViewById2 = viewOnClickListenerC797480V9z._$_findCachedViewById(R.id.r_j);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setClickable(false);
        }
        ViewOnClickListenerC797480V9z viewOnClickListenerC797480V9z2 = (ViewOnClickListenerC797480V9z) aLambdaS956S0100000_19.l0;
        viewOnClickListenerC797480V9z2.getClass();
        C0VA1 c0va1 = viewOnClickListenerC797480V9z2.M;
        String str = "";
        if (c0va1 == null || (strLIZLLL = c0va1.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        String str2 = viewOnClickListenerC797480V9z2.P;
        if (str2 != null) {
            str = str2;
        }
        NetworkHelper.LJJJIL(viewOnClickListenerC797480V9z2, Scene.LOGIN, Step.TWICE_ACCOUNT_CONFIRM, strLIZLLL, str).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(viewOnClickListenerC797480V9z2, 317), 95)).LJIIL();
        C797470V9y.LIZIZ(null, "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        Pair p1 = (Pair) obj;
        Pair p2 = (Pair) obj2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        boolean z = true;
        if (Intrinsics.areEqual(p1.getFirst(), p2.getFirst()) && ((Number) p1.getSecond()).intValue() == ((Number) p2.getSecond()).intValue() && ((ImStreamProcessor) aLambdaS956S0100000_19.l0).LJFF.length() > 0) {
            C785060Uk9 c785060Uk9 = ((ImStreamProcessor) aLambdaS956S0100000_19.l0).LJIIJJI;
            if (c785060Uk9.LIZJ <= 0) {
                c785060Uk9.LIZJ = System.currentTimeMillis();
            }
        } else {
            ((ImStreamProcessor) aLambdaS956S0100000_19.l0).LJIIJJI.LIZ();
        }
        if (!Intrinsics.areEqual(p1.getFirst(), p2.getFirst()) || ((Number) p1.getSecond()).intValue() != ((Number) p2.getSecond()).intValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS956S0100000_19 aLambdaS956S0100000_19, Object obj, Object obj2) {
        Object obj3;
        Map map = (Map) obj2;
        if (map != null) {
            obj3 = map.get("enter_from");
        } else {
            obj3 = null;
        }
        if (Intrinsics.areEqual(obj3, "add_account_block_window")) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(((PrivacyPrivateAccountItemAction) aLambdaS956S0100000_19.l0).a);
            loginParamBuilder.setEnterFrom("add_account_block_window");
            loginParamBuilder.setEnterMethod("private_account");
            loginParamBuilder.LIZLLL = AccountProxyService.get().buildSwitchBundle(false);
            iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
        } else {
            FragmentActivity fragmentActivity = ((PrivacyPrivateAccountItemAction) aLambdaS956S0100000_19.l0).a;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("force_use_login_method", "PHONE_SMS");
            c0vss.LIZ.putBoolean("need_show_recommend_user", true);
            c0vss.LIZ.putBoolean("is_switching_account", true);
            c0vss.LIZ.putBoolean("login_activity_without_anim", true);
            c0vss.LIZ.putBoolean("only_login", true);
            c0vss.LIZ.putBoolean("need_restart", true);
            c0vss.LIZIZ("login_title", "请输入新手机号");
            c0vss.LIZ("show_half_page", true);
            AccountProxyService.showLogin(fragmentActivity, "privacy_setting", "private_account", c0vss.LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS956S0100000_19 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS956S0100000_19.invoke$12(kotlin.jvm.internal.ALambdaS956S0100000_19, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS956S0100000_19 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            java.lang.Number r12 = (java.lang.Number) r12
            int r1 = r12.intValue()
            X.0VeC r13 = (X.C806850VeC) r13
            r2 = 2131849395(0x7f1170b3, float:1.9332323E38)
            java.lang.String r5 = "logout"
            java.lang.String r4 = "enter_from"
            if (r1 == 0) goto L90
            r0 = 1
            if (r1 != r0) goto L62
            java.lang.Object r3 = r11.l0
            com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog r3 = (com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog) r3
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isRuleValid()
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r1 == r0) goto L65
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.UNLINK_LOCKED
            if (r1 == r0) goto L65
            java.lang.String r6 = "time_lock_block_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r0.appendParam(r4, r5)
            java.util.Map r7 = r0.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog"
            java.lang.String r9 = "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog$setupAdapter$1"
            java.lang.String r10 = "invoke"
            java.lang.String r11 = "(ILcom/ss/android/ugc/aweme/profile/api/SwitchUserInfoData;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            X.0VUk r1 = new X.0VUk
            r1.<init>()
            java.lang.String r0 = "add_account"
            r2.showLock(r1, r0)
        L62:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L65:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r1 = r0.isTimeLockOn()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isContentFilterOn()
            if (r1 != 0) goto L7d
            if (r0 != 0) goto L82
        L79:
            r3.addAccount()
            goto L62
        L7d:
            if (r0 != 0) goto L82
            r2 = 2131849396(0x7f1170b4, float:1.9332325E38)
        L82:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makePositiveToast(r0, r2)
            r0.show()
            goto L62
        L90:
            if (r13 == 0) goto L62
            java.lang.Object r3 = r11.l0
            com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog r3 = (com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog) r3
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isRuleValid()
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r1 == r0) goto Le1
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.UNLINK_LOCKED
            if (r1 == r0) goto Le1
            java.lang.String r6 = "time_lock_block_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r0.appendParam(r4, r5)
            java.util.Map r7 = r0.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog"
            java.lang.String r9 = "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog$setupAdapter$1"
            java.lang.String r10 = "invoke"
            java.lang.String r11 = "(ILcom/ss/android/ugc/aweme/profile/api/SwitchUserInfoData;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            X.0VUj r1 = new X.0VUj
            r1.<init>()
            java.lang.String r0 = "switch_account"
            r2.showLock(r1, r0)
            goto L62
        Le1:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r1 = r0.isTimeLockOn()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isContentFilterOn()
            if (r1 != 0) goto Lfa
            if (r0 != 0) goto Lff
        Lf5:
            r3.switchAccount(r13)
            goto L62
        Lfa:
            if (r0 != 0) goto Lff
            r2 = 2131849396(0x7f1170b4, float:1.9332325E38)
        Lff:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makePositiveToast(r0, r2)
            r0.show()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS956S0100000_19.invoke$35(kotlin.jvm.internal.ALambdaS956S0100000_19, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
