package kotlin.jvm.internal;

import X.C0HAM;
import X.C0V5I;
import X.C0V5M;
import X.C0V6K;
import X.C0V6N;
import X.C0V6R;
import X.C0VB8;
import X.C1790350wa6;
import X.C1790570waS;
import X.C1847680y4Z;
import X.C1EHZ;
import X.C2313031FZa;
import X.C2323751Fqs;
import X.C784920Ujv;
import X.C793730Uy8;
import X.C798140VCn;
import X.C802590VTq;
import X.C802600VTr;
import X.C812840Vnr;
import X.C812860Vnt;
import X.C813060VoD;
import X.InterfaceC812900Vnx;
import X.ViewOnClickListenerC821070W2s;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.EmailPasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fFollowWaitViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.vcd.guide.VcdAccountDialog;
import com.ss.android.ugc.vcd.guide.VcdRelationDialog;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS144S1100000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(C2323751Fqs c2323751Fqs, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2323751Fqs;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(MainTicketGuardManager mainTicketGuardManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mainTicketGuardManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(AccountOverseasEmailInputCodeContainerFragment accountOverseasEmailInputCodeContainerFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountOverseasEmailInputCodeContainerFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountOverseasEmailInputEmailContainerFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(F2fFollowWaitViewModel f2fFollowWaitViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = f2fFollowWaitViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(PreviewNleImageRender previewNleImageRender, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewNleImageRender;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(VcdRelationDialog vcdRelationDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vcdRelationDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(String str, ViewOnClickListenerC821070W2s viewOnClickListenerC821070W2s, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = viewOnClickListenerC821070W2s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(String str, UpdatePasswordFragment updatePasswordFragment, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = updatePasswordFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(String str, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S1100000_19(String str, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S1100000_19(String str, String str2, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) throws JSONException {
        ((JSONObject) obj).putOpt(aLambdaS144S1100000_19.s0, (JSONObject) aLambdaS144S1100000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        F2fFollowWaitViewModel f2fFollowWaitViewModel = (F2fFollowWaitViewModel) aLambdaS144S1100000_19.l1;
        TypeIntrinsics.asMutableMap(f2fFollowWaitViewModel.a).remove(aLambdaS144S1100000_19.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1847680y4Z.LIZIZ.LIZIZ((Aweme) aLambdaS144S1100000_19.l1, aLambdaS144S1100000_19.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel f2fFollowWaitViewModel = (com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel) aLambdaS144S1100000_19.l1;
        TypeIntrinsics.asMutableMap(f2fFollowWaitViewModel.a).remove(aLambdaS144S1100000_19.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("error_code", (Integer) aLambdaS144S1100000_19.l1);
        it.addValuePair("error_msg", aLambdaS144S1100000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        Keva keva = C2313031FZa.LIZ;
        C2313031FZa.LJI(99, aLambdaS144S1100000_19.s0);
        Function0 function0 = (Function0) aLambdaS144S1100000_19.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        boolean zLJIIJ = ((MainTicketGuardManager) aLambdaS144S1100000_19.l1).LJJIJLIJ().LJIIJ(aLambdaS144S1100000_19.s0);
        InterfaceC812900Vnx.LIZ.getClass();
        if (zLJIIJ) {
            return C812860Vnt.LIZIZ;
        }
        return C812840Vnr.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        if (((CommonRequestResponse) obj).success) {
            C0V6R.LJIIJ((BaseAccountFlowFragment) aLambdaS144S1100000_19.l1, aLambdaS144S1100000_19.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        NetworkHelper.LJIILLIIL(aLambdaS144S1100000_19.s0, new ALambdaS903S0100000_19((UpdatePasswordFragment) aLambdaS144S1100000_19.l1, BuildConfig.VERSION_CODE), new ALambdaS903S0100000_19((UpdatePasswordFragment) aLambdaS144S1100000_19.l1, 191));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append(" : ");
        sb.append((Throwable) aLambdaS144S1100000_19.l1);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append(" engineMetrics: ");
        sb.append((JSONObject) aLambdaS144S1100000_19.l1);
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        Bundle arguments = ((UpdatePasswordFragment) aLambdaS144S1100000_19.l1).getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        UpdatePasswordFragment updatePasswordFragment = (UpdatePasswordFragment) aLambdaS144S1100000_19.l1;
        arguments.putString("password_to_verify", aLambdaS144S1100000_19.s0);
        arguments.putInt("current_show_page", Step.UPDATE_PASSWORD_PASSWORD.getValue());
        updatePasswordFragment.notifyResult(arguments, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append(" bulletMetrics: ");
        sb.append((JSONObject) aLambdaS144S1100000_19.l1);
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        UserLiveStatus userLiveStatus = (UserLiveStatus) obj;
        if (userLiveStatus == null) {
            userLiveStatus = new UserLiveStatus();
            userLiveStatus.LJFF(Long.parseLong(aLambdaS144S1100000_19.s0));
            userLiveStatus.setRoomId(0L);
            userLiveStatus.setLiveStatus(0);
        }
        ((Function1) aLambdaS144S1100000_19.l1).invoke(userLiveStatus);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        String str = (String) obj;
        C1790570waS c1790570waS = C1790570waS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("did changed:");
        sb.append(str);
        sb.append('.');
        c1790570waS.LJI("Remote", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap<String, C1790350wa6> concurrentHashMap = PzConfigDataManager.LIZ;
            PzConfigDataManager.LIZ(aLambdaS144S1100000_19.s0, false);
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS144S1100000_19.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        if (((Number) obj).intValue() == 1) {
            String str = aLambdaS144S1100000_19.s0;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerPermissionFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerPermissionFragment$showSystemAuthDialog$1$1", "invoke", "(I)V", "0");
            C0HAM.LJFF(((ViewOnClickListenerC821070W2s) aLambdaS144S1100000_19.l1).requireActivity());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PreviewNleImageRender previewNleImageRender = (PreviewNleImageRender) aLambdaS144S1100000_19.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeLayer ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append(" fail ");
        sb.append(iIntValue);
        previewNleImageRender.LJJ(1005, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((VcdAccountDialog) aLambdaS144S1100000_19.l1).getActivity(), "//webview");
        smartRouteBuildRoute.withParam("url", aLambdaS144S1100000_19.s0);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append(" : ");
        sb.append((Throwable) aLambdaS144S1100000_19.l1);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((VcdRelationDialog) aLambdaS144S1100000_19.l1).getActivity(), "//webview");
        smartRouteBuildRoute.withParam("url", aLambdaS144S1100000_19.s0);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C2323751Fqs) aLambdaS144S1100000_19.l1).LIZ);
        sb.append("] onLoadSuccess from ");
        sb.append(aLambdaS144S1100000_19.s0);
        sb.append('.');
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C1EHZ<C0V6N> c1ehz;
        HashMap<String, Long> map;
        C0V5M c0v5m = ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).L;
        if (c0v5m != null && (map = c0v5m.g) != null) {
            map.put(aLambdaS144S1100000_19.s0, Long.valueOf(System.currentTimeMillis()));
        }
        AccountCountDownComponent accountCountDownComponent = ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).R;
        if (accountCountDownComponent != null && (c1ehz = accountCountDownComponent.b) != null) {
            c1ehz.LIZLLL(AFLambdaS377S0000000_19.get$arr$(189));
        }
        DuxTextView duxTextView = ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).Q;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        C802590VTq.LIZ(new C802600VTr(((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).getEnterFrom(), ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).getEnterMethod(), "resend", "password_recovery", C0V6K.LIZ(aLambdaS144S1100000_19.s0), 0, true, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof NetworkException) {
            NetworkException networkException = (NetworkException) th;
            C0V6R.LJ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1, networkException);
            String enterFrom = ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).getEnterFrom();
            String enterMethod = ((AccountOverseasEmailFindPasswordFragment) aLambdaS144S1100000_19.l1).getEnterMethod();
            String strLIZ = C0V6K.LIZ(aLambdaS144S1100000_19.s0);
            int errorCode = networkException.getErrorCode();
            String errorMsg = networkException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C802590VTq.LIZ(new C802600VTr(enterFrom, enterMethod, "resend", "password_recovery", strLIZ, errorCode, false, errorMsg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        C1EHZ<C0V6N> c1ehz;
        HashMap<String, Long> map;
        C0V5M c0v5m = ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).L;
        if (c0v5m != null && (map = c0v5m.f) != null) {
            map.put(aLambdaS144S1100000_19.s0, Long.valueOf(System.currentTimeMillis()));
        }
        AccountCountDownComponent accountCountDownComponent = ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).R;
        if (accountCountDownComponent != null && (c1ehz = accountCountDownComponent.b) != null) {
            c1ehz.LIZLLL(AFLambdaS377S0000000_19.get$arr$(194));
        }
        DuxTextView duxTextView = ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).Q;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        C802590VTq.LIZ(new C802600VTr(((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).getEnterFrom(), ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).getEnterMethod(), "resend", "login", C0V6K.LIZ(aLambdaS144S1100000_19.s0), 0, true, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof NetworkException) {
            NetworkException networkException = (NetworkException) th;
            C0V6R.LJ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1, networkException);
            String enterFrom = ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).getEnterFrom();
            String enterMethod = ((AccountOverseasEmailInputCodeContainerFragment) aLambdaS144S1100000_19.l1).getEnterMethod();
            String strLIZ = C0V6K.LIZ(aLambdaS144S1100000_19.s0);
            int errorCode = networkException.getErrorCode();
            String errorMsg = networkException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C802590VTq.LIZ(new C802600VTr(enterFrom, enterMethod, "resend", "login", strLIZ, errorCode, false, errorMsg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        HashMap<String, Long> map;
        C0V5M c0v5m = ((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1).S;
        if (c0v5m != null && (map = c0v5m.f) != null) {
            map.put(aLambdaS144S1100000_19.s0, Long.valueOf(System.currentTimeMillis()));
        }
        AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment = (AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1;
        accountOverseasEmailInputEmailContainerFragment.getClass();
        Step step = Step.EMAIL_SMS_INPUT_CODE;
        Boolean bool = Boolean.FALSE;
        Bundle arguments = accountOverseasEmailInputEmailContainerFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C0V5I.LJII(accountOverseasEmailInputEmailContainerFragment, step, bool, null, arguments);
        C802590VTq.LIZ(new C802600VTr(((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1).getEnterFrom(), ((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1).getEnterMethod(), "user_click", "login", C0V6K.LIZ(aLambdaS144S1100000_19.s0), 0, true, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof NetworkException) {
            NetworkException networkException = (NetworkException) th;
            C0V6R.LJ((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1, networkException);
            String enterFrom = ((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1).getEnterFrom();
            String enterMethod = ((AccountOverseasEmailInputEmailContainerFragment) aLambdaS144S1100000_19.l1).getEnterMethod();
            String strLIZ = C0V6K.LIZ(aLambdaS144S1100000_19.s0);
            int errorCode = networkException.getErrorCode();
            String errorMsg = networkException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C802590VTq.LIZ(new C802600VTr(enterFrom, enterMethod, "user_click", "login", strLIZ, errorCode, false, errorMsg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        HashMap<String, Long> map;
        C0V5M c0v5m = ((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1).T;
        if (c0v5m != null && (map = c0v5m.g) != null) {
            map.put(aLambdaS144S1100000_19.s0, Long.valueOf(System.currentTimeMillis()));
        }
        EmailPasswordLoginFragmentV2 emailPasswordLoginFragmentV2 = (EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1;
        emailPasswordLoginFragmentV2.getClass();
        Step step = Step.EMAIL_FIND_PASSWORD;
        Boolean bool = Boolean.FALSE;
        Bundle arguments = emailPasswordLoginFragmentV2.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C0V5I.LJII(emailPasswordLoginFragmentV2, step, bool, null, arguments);
        C802590VTq.LIZ(new C802600VTr(((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1).getEnterFrom(), ((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1).getEnterMethod(), "user_click", "password_recovery", C0V6K.LIZ(aLambdaS144S1100000_19.s0), 0, true, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof NetworkException) {
            NetworkException networkException = (NetworkException) th;
            C0V6R.LJ((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1, networkException);
            String enterFrom = ((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1).getEnterFrom();
            String enterMethod = ((EmailPasswordLoginFragmentV2) aLambdaS144S1100000_19.l1).getEnterMethod();
            String strLIZ = C0V6K.LIZ(aLambdaS144S1100000_19.s0);
            int errorCode = networkException.getErrorCode();
            String errorMsg = networkException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C802590VTq.LIZ(new C802600VTr(enterFrom, enterMethod, "user_click", "password_recovery", strLIZ, errorCode, false, errorMsg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) {
        boolean z;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        ((Boolean) obj).booleanValue();
        AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment = (AccountSmsInputCodeContainerFragment) aLambdaS144S1100000_19.l1;
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = accountSmsInputCodeContainerFragment.wW();
        if (accountPhoneSmsViewV2WW != null && accountPhoneSmsViewV2WW.E1()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !accountSmsInputCodeContainerFragment.V) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = accountSmsInputCodeContainerFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String string = accountSmsInputCodeContainerFragment.getString(R.string.__res_0x7f11b7ee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxToastV2.LJFF(fragmentActivityRequireActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        } else if (accountSmsInputCodeContainerFragment.yW()) {
            SendCodeBySecUidOrTokenTransformer.Params params = accountSmsInputCodeContainerFragment.V0;
            if (params != null) {
                accountSmsInputCodeContainerFragment.CW(null, true, C793730Uy8.LIZ(params));
            }
        } else {
            AccountMobHelper.LJIJ(accountSmsInputCodeContainerFragment, "24", "user_click", "voice", null);
            accountSmsInputCodeContainerFragment.V = false;
            C0VB8 c0vb8 = accountSmsInputCodeContainerFragment.Z;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                Bundle arguments = accountSmsInputCodeContainerFragment.getArguments();
                if (arguments != null) {
                    arguments.putSerializable("phone_number", value);
                }
                accountSmsInputCodeContainerFragment.CW(value, true, null);
            }
        }
        AccountMobHelper.LJIILL((AccountSmsInputCodeContainerFragment) aLambdaS144S1100000_19.l1, new C798140VCn("window", "submit", aLambdaS144S1100000_19.s0), ((AccountSmsInputCodeContainerFragment) aLambdaS144S1100000_19.l1).yW(), "send_voice_code", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS144S1100000_19 aLambdaS144S1100000_19, Object obj) throws JSONException {
        boolean zLJIIJ = ((MainTicketGuardManager) aLambdaS144S1100000_19.l1).LJJJ().LJIIJ(aLambdaS144S1100000_19.s0);
        if (zLJIIJ) {
            ArrayList arrayList = new ArrayList();
            for (C813060VoD c813060VoD : ((MainTicketGuardManager) aLambdaS144S1100000_19.l1).LJJIL().values()) {
                String strLIZ = c813060VoD.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    TeeKeyHelper teeKeyHelperLJJJ = ((MainTicketGuardManager) aLambdaS144S1100000_19.l1).LJJJ();
                    teeKeyHelperLJJJ.getClass();
                    byte[] bArrDecode = Base64.decode(strLIZ, 0);
                    Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(base64Cert, Base64.DEFAULT)");
                    if (Intrinsics.areEqual(teeKeyHelperLJJJ.LJIILLIIL(bArrDecode), Boolean.FALSE)) {
                        arrayList.add(c813060VoD);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MainTicketGuardManager) aLambdaS144S1100000_19.l1).LJJJIL((C813060VoD) it.next());
                }
            }
        }
        InterfaceC812900Vnx.LIZ.getClass();
        if (zLJIIJ) {
            return C812860Vnt.LIZIZ;
        }
        return C812840Vnr.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(VcdAccountDialog vcdAccountDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vcdAccountDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(BaseAccountFlowFragment baseAccountFlowFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseAccountFlowFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel f2fFollowWaitViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = f2fFollowWaitViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountSmsInputCodeContainerFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S1100000_19(Function1 function1, Function1<? super UserLiveStatus, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(AccountOverseasEmailFindPasswordFragment accountOverseasEmailFindPasswordFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountOverseasEmailFindPasswordFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(UpdatePasswordFragment updatePasswordFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = updatePasswordFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1100000_19(EmailPasswordLoginFragmentV2 emailPasswordLoginFragmentV2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = emailPasswordLoginFragmentV2;
        this.s0 = str;
    }
}
