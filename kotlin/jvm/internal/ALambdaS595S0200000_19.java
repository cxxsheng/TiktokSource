package kotlin.jvm.internal;

import X.C0VMG;
import X.C0WVT;
import X.C0X1W;
import X.C112J;
import X.C197347123a;
import X.C409001bh;
import X.C781050Udg;
import X.C799350VHe;
import X.C799570VIa;
import X.C800460VLl;
import X.C801500VPl;
import X.C812820Vnp;
import X.C837280WmB;
import X.InterfaceC809860Vj3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountGuideBindPhoneTask;
import com.ss.android.ugc.aweme.account.business.settings.AccountJumpToDouyinUrlSettings;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class ALambdaS595S0200000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(C837280WmB c837280WmB, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = c837280WmB;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(TicketGuardManager ticketGuardManager, C812820Vnp c812820Vnp, int i) {
        super(2);
        this.$t = i;
        this.l1 = ticketGuardManager;
        this.l0 = c812820Vnp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(TicketGuardManager ticketGuardManager, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = ticketGuardManager;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(DYUnbindMobileActivity dYUnbindMobileActivity, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l1 = dYUnbindMobileActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(MultiAccountsManagerActivity multiAccountsManagerActivity, MultiAccountsManagerActivity multiAccountsManagerActivity2, List<String> list) {
        super(2);
        this.$t = list;
        this.l1 = multiAccountsManagerActivity;
        this.l0 = multiAccountsManagerActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity, C801500VPl c801500VPl, int i) {
        super(2);
        this.$t = i;
        this.l1 = eBusinessMultiAccountsManagerActivity;
        this.l0 = c801500VPl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(MannorVideoComponent mannorVideoComponent, MannorVideoComponent mannorVideoComponent2, Map.Entry<String, ComponentData> entry) {
        super(2);
        this.$t = entry;
        this.l1 = mannorVideoComponent;
        this.l0 = mannorVideoComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(Function1 function1, Function1<? super Function1<? super C781050Udg, C781050Udg>, Unit> function12, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = function1;
        this.l0 = function12;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(Context context, C799570VIa c799570VIa, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = c799570VIa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(Aweme aweme, LiveFeedHelper liveFeedHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = liveFeedHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(C112J c112j, SubAccountGuideBindPhoneTask subAccountGuideBindPhoneTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = c112j;
        this.l1 = subAccountGuideBindPhoneTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        String eventName = (String) obj;
        Map params = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS595S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(15));
        ((Function2) aLambdaS595S0200000_19.l0).invoke(LiveDynamicPageFetchType.FANS, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) obj2).toString(), ProfileManager.VERSION)) {
            ((TicketGuardManager) aLambdaS595S0200000_19.l1).LJJIII(((C812820Vnp) aLambdaS595S0200000_19.l0).LIZ.LIZ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function0) aLambdaS595S0200000_19.l0).invoke();
        AccountMobHelper.LJIIIZ(((CreateSubAccountFragment) aLambdaS595S0200000_19.l1).getEnterFrom(), "in_use");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        Runnable runnable;
        ((Number) obj2).longValue();
        Map<String, ? extends Runnable> map = ((MannorVideoComponent) aLambdaS595S0200000_19.l1).L0;
        if (map != null && (runnable = map.get(((Map.Entry) aLambdaS595S0200000_19.l0).getKey())) != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        ICoCreatorService loadServiceByUser = (ICoCreatorService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS293S0300000_19((Context) aLambdaS595S0200000_19.l0, (InterfaceC809860Vj3) aLambdaS595S0200000_19.l1, loadServiceByUser, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) throws JSONException {
        List list = (List) obj;
        ((Number) obj2).intValue();
        if (list != null) {
            Aweme aweme = (Aweme) aLambdaS595S0200000_19.l0;
            LiveFeedHelper liveFeedHelper = (LiveFeedHelper) aLambdaS595S0200000_19.l1;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            liveFeedHelper.LJIJJ("stop", aid, "", CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) throws JSONException {
        Aweme aweme = (Aweme) obj;
        ((Number) obj2).intValue();
        if (aweme != null) {
            Aweme aweme2 = (Aweme) aLambdaS595S0200000_19.l0;
            LiveFeedHelper liveFeedHelper = (LiveFeedHelper) aLambdaS595S0200000_19.l1;
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            liveFeedHelper.LJIJJ("stop", aid, "", CollectionsKt__CollectionsKt.mutableListOf(aweme));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((EasySwitchAccountDialog) aLambdaS595S0200000_19.l1).addTransitionPage((C801500VPl) aLambdaS595S0200000_19.l0);
        } else if (StringUtilsKt.isNonNullOrEmpty(str)) {
            DmtToast.makeNeutralToast(((EasySwitchAccountDialog) aLambdaS595S0200000_19.l1).getContext(), str).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        boolean z;
        String str = (String) obj2;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS595S0200000_19.l0;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        TicketGuardManager ticketGuardManager = (TicketGuardManager) aLambdaS595S0200000_19.l1;
        byte[] bArrDecode = Base64.decode(str, 0);
        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(value, Base64.DEFAULT)");
        ticketGuardManager.LJIIJJI(null, new String(bArrDecode, Charsets.UTF_8));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((MultiAccountsManagerActivity) aLambdaS595S0200000_19.l1).k4((C801500VPl) ((Ref.ObjectRef) aLambdaS595S0200000_19.l0).element);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Verification failed: ");
            sb.append(str);
            AccountLog.LIZJ("MultiAccount", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((EBusinessMultiAccountsManagerActivity) aLambdaS595S0200000_19.l1).Z3((C801500VPl) aLambdaS595S0200000_19.l0);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Verification failed: ");
            sb.append(str);
            AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(Function0 function0, Function0<Unit> function02, CreateSubAccountFragment createSubAccountFragment) {
        super(2);
        this.$t = createSubAccountFragment;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        Object obj3;
        ArrayList arrayList;
        Map map = (Map) obj2;
        String str = null;
        if (map != null) {
            obj3 = map.get("enter_from");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str = (String) obj3;
        }
        Bundle bundleBuildSwitchBundle = AccountProxyService.get().buildSwitchBundle(true);
        List list = (List) aLambdaS595S0200000_19.l0;
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            arrayList = new ArrayList();
        }
        bundleBuildSwitchBundle.putStringArrayList("trust_user_filter_list", arrayList);
        Activity activity = ((EasySwitchAccountDialog) aLambdaS595S0200000_19.l1).getActivity();
        if (str == null || str.length() == 0) {
            str = ((EasySwitchAccountDialog) aLambdaS595S0200000_19.l1).enterFrom;
        }
        AccountProxyService.showLogin(activity, str, ((EasySwitchAccountDialog) aLambdaS595S0200000_19.l1).enterMethod, bundleBuildSwitchBundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        List deniedList = (List) obj;
        final Continuation continuation = (Continuation) obj2;
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPermanentDenied deniedList=");
        sb.append(deniedList);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        if (deniedList.contains("android.permission.ACCESS_COARSE_LOCATION")) {
            C837280WmB c837280WmB = (C837280WmB) aLambdaS595S0200000_19.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS595S0200000_19.l0;
            C0WVT c0wvt = new C0WVT() { // from class: X.0UcW
                @Override // X.C0WVT
                public final void cancel() {
                    C197347123a.LIZLLL("CGPermissionProvider", "neverAskDialog cancel");
                    Continuation<Boolean> continuation2 = continuation;
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                }

                @Override // X.C0WVT
                public final void execute() {
                    C197347123a.LIZLLL("CGPermissionProvider", "neverAskDialog execute");
                    Continuation<Boolean> continuation2 = continuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                }
            };
            String[] strArr = (String[]) deniedList.toArray(new String[0]);
            deniedList.toArray(new String[0]);
            c837280WmB.LIZ(fragmentActivity, c0wvt, strArr);
        } else {
            Boolean bool = Boolean.FALSE;
            Result.m1866constructorimpl(bool);
            continuation.resumeWith(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DYUnbindMobileActivity) aLambdaS595S0200000_19.l1).h = true;
        AccountMobHelper.LJIIJ("delete_second_mobile", "confirm");
        ((Bundle) aLambdaS595S0200000_19.l0).putString("enter_from", "delete_second_guide");
        C0X1W.LIZJ((Dialog) ((DYUnbindMobileActivity) aLambdaS595S0200000_19.l1).i.getValue());
        ((DYUnbindMobileActivity) aLambdaS595S0200000_19.l1).t4((Bundle) aLambdaS595S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        Object obj3;
        Map map = (Map) obj2;
        final String strLIZLLL = C800460VLl.LIZLLL();
        String str = null;
        if (map != null) {
            obj3 = map.get("enter_from");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str = (String) obj3;
        }
        AccountSwitcher.LIZ.getClass();
        Bundle bundleLIZ = AccountSwitcher.LIZ(true);
        bundleLIZ.putStringArrayList("trust_user_filter_list", C409001bh.LIZ((List) aLambdaS595S0200000_19.l0));
        ILoginService iLoginServiceLJ = C800460VLl.LJ();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        if (str == null || str.length() == 0) {
            str = "multi_account";
        }
        loginParamBuilder.setEnterFrom(str);
        loginParamBuilder.setEnterMethod("add_account");
        loginParamBuilder.LIZLLL = bundleLIZ;
        final MultiAccountsManagerActivity multiAccountsManagerActivity = (MultiAccountsManagerActivity) aLambdaS595S0200000_19.l1;
        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VPU
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj4) {
                BaseBundle baseBundle;
                if ((obj4 instanceof Bundle) && (baseBundle = (BaseBundle) obj4) != null) {
                    String strLIZLLL2 = C800460VLl.LIZLLL();
                    if (baseBundle.getBoolean("is_switching_account") && i == 1 && i2 == 1 && !Intrinsics.areEqual(strLIZLLL, strLIZLLL2)) {
                        C0X1W.LIZJ(multiAccountsManagerActivity.Z3());
                    } else {
                        C0X1W.LIZ(multiAccountsManagerActivity.Z3());
                    }
                }
            }
        });
        loginParamBuilder.setActivity((MultiAccountsManagerActivity) aLambdaS595S0200000_19.l1);
        iLoginServiceLJ.showLoginAndRegisterView(loginParamBuilder.build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Context context = (Context) aLambdaS595S0200000_19.l0;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.app93", "ismaidou2ins3", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.ugc.aweme", 0) == null) {
            C799350VHe.LIZ((Context) aLambdaS595S0200000_19.l0, (String) AccountJumpToDouyinUrlSettings.LIZ.getValue(), "", false);
        } else {
            TokenCert cert = TokenCert.Companion.with("bpea-user_need_jump_1128_app_to_login");
            Uri uri = Uri.parse((String) AccountJumpToDouyinUrlSettings.LIZ.getValue());
            Context context2 = (Context) aLambdaS595S0200000_19.l0;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(cert, "cert");
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            AppJumpEntry.startActivity(context2, intent, cert);
        }
        ((C799570VIa) aLambdaS595S0200000_19.l1).LJ = false;
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS595S0200000_19 aLambdaS595S0200000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Bundle bundle = new Bundle();
        bundle.putInt("next_page_need_to_jump", Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE.getValue());
        IBindService iBindServiceBindService = AccountProxyService.bindService();
        FragmentActivity fragmentActivityLIZJ = ((C112J) aLambdaS595S0200000_19.l0).LIZJ();
        final C112J c112j = (C112J) aLambdaS595S0200000_19.l0;
        final SubAccountGuideBindPhoneTask subAccountGuideBindPhoneTask = (SubAccountGuideBindPhoneTask) aLambdaS595S0200000_19.l1;
        ((C0VMG) iBindServiceBindService).LIZIZ(fragmentActivityLIZJ, "bind_normal_guide", bundle, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VJy
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj3) {
                FragmentActivity fragmentActivityLIZJ2;
                String afterBindTitle;
                if (i == 7 && i2 == 1 && (fragmentActivityLIZJ2 = c112j.LIZJ()) != null) {
                    subAccountGuideBindPhoneTask.getClass();
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivityLIZJ2);
                    SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
                    if (subAccountConfigDataLIZ == null || (afterBindTitle = subAccountConfigDataLIZ.getAfterBindTitle()) == null) {
                        afterBindTitle = "";
                    }
                    duxAlertDialogBuilder.title(afterBindTitle);
                    duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VH5
                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToDialog(DuxAlertDialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                        }

                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToParent(Context context, FrameLayout parent) {
                            String afterBindBeforeContent;
                            String afterBindAfterContent;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            StringBuilder sb = StringBuilderCache.get();
                            SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
                            String str = "";
                            if (subAccountConfigDataLIZ2 == null || (afterBindBeforeContent = subAccountConfigDataLIZ2.getAfterBindBeforeContent()) == null) {
                                afterBindBeforeContent = "";
                            }
                            sb.append(afterBindBeforeContent);
                            sb.append(AccountProxyService.userService().getSafeMobileInfo());
                            SubAccountConfigData subAccountConfigDataLIZ3 = SubAccountBackupDialogSettings.LIZ();
                            if (subAccountConfigDataLIZ3 != null && (afterBindAfterContent = subAccountConfigDataLIZ3.getAfterBindAfterContent()) != null) {
                                str = afterBindAfterContent;
                            }
                            sb.append(str);
                            DuxDialogUtils.LIZ(context, StringBuilderCache.release(sb), parent);
                        }
                    });
                    String string = fragmentActivityLIZJ2.getString(R.string.__res_0x7f110199);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    duxAlertDialogBuilder.negativeButton(string, AFLambdaS432S0000000_19.get$arr$(9));
                    String string2 = fragmentActivityLIZJ2.getString(R.string.__res_0x7f110900);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    duxAlertDialogBuilder.positiveButton(string2, new ALambdaS956S0100000_19(fragmentActivityLIZJ2, 18));
                    duxAlertDialogBuilder.cancelable(true);
                    C0X1W.LIZJ(duxAlertDialogBuilder.build());
                    AccountMobHelper.LJIIJJI("delete_second_mobile");
                }
            }
        });
        AccountMobHelper.LJIIJ("bind_normal_mobile", "confirm");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(Context context, InterfaceC809860Vj3 interfaceC809860Vj3, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC809860Vj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(EasySwitchAccountDialog easySwitchAccountDialog, EasySwitchAccountDialog easySwitchAccountDialog2, List<String> list) {
        super(2);
        this.$t = list;
        this.l1 = easySwitchAccountDialog;
        this.l0 = easySwitchAccountDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS595S0200000_19(MultiAccountsManagerActivity multiAccountsManagerActivity, MultiAccountsManagerActivity multiAccountsManagerActivity2, Ref.ObjectRef<C801500VPl> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = multiAccountsManagerActivity;
        this.l0 = multiAccountsManagerActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS595S0200000_19(EasySwitchAccountDialog easySwitchAccountDialog, C801500VPl c801500VPl, int i) {
        super(2);
        this.$t = i;
        this.l1 = easySwitchAccountDialog;
        this.l0 = c801500VPl;
    }
}
