package kotlin.jvm.internal;

import X.InterfaceC812750Vni;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager;
import com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class ALambdaS87S2100000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S2100000_19 aLambdaS87S2100000_19, Object obj, Object obj2) {
        ((TicketGuardProvider) aLambdaS87S2100000_19.l2).notifyInitChange(aLambdaS87S2100000_19.s0, aLambdaS87S2100000_19.s1, (InterfaceC812750Vni) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS87S2100000_19 aLambdaS87S2100000_19, Object obj, Object obj2) throws JSONException {
        Aweme aweme = (Aweme) obj;
        ((Number) obj2).intValue();
        if (aweme != null) {
            ((LiveFeedHelper) aLambdaS87S2100000_19.l2).LJIJJ(aLambdaS87S2100000_19.s1, aLambdaS87S2100000_19.s0, "data_from_client_cache_pool", CollectionsKt__CollectionsKt.mutableListOf(aweme));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.app.Dialog, com.ss.android.ugc.aweme.views.DmtLoadingDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S2100000_19 aLambdaS87S2100000_19, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Lazy lazy = GuideBindPhoneManager.LIZ;
        GuideBindPhoneManager.LJFF(aLambdaS87S2100000_19.s1, "click");
        ALambdaS148S1200000_19 aLambdaS148S1200000_19 = new ALambdaS148S1200000_19(dialog, (Activity) aLambdaS87S2100000_19.l2, aLambdaS87S2100000_19.s0, 2);
        if (GuideBindPhoneManager.LIZIZ(GuideBindPhoneManager.LIZIZ, GuideBindPhoneManager.LJ.LJ() * GuideBindPhoneManager.LIZLLL)) {
            Activity activity = (Activity) aLambdaS87S2100000_19.l2;
            final ALambdaS225S0300000_2 aLambdaS225S0300000_2 = new ALambdaS225S0300000_2((Function0) aLambdaS148S1200000_19, (Function0<Unit>) dialog, (DialogInterface) activity, (Activity) 4);
            GuideBindPhoneManager.LIZIZ = System.currentTimeMillis();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (activity != null && !activity.isFinishing()) {
                ?? dmtLoadingDialog = new DmtLoadingDialog(activity);
                dmtLoadingDialog.setCancelable(false);
                dmtLoadingDialog.setCanceledOnTouchOutside(false);
                objectRef.element = dmtLoadingDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
            }
            BDAccountDelegate.getCommonRequestProxy().LJI("/user/need_bind_mobile/", MapsKt__MapsKt.emptyMap(), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VMJ
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                    DmtLoadingDialog dmtLoadingDialog2 = objectRef.element;
                    if (dmtLoadingDialog2 != null) {
                        dmtLoadingDialog2.dismiss();
                    }
                    if (commonRequestResponse != null && commonRequestResponse.success) {
                        boolean zOptBoolean = commonRequestResponse.data.optBoolean("need_bind_mobile");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("need bind phone request success, val = ");
                        sb.append(zOptBoolean);
                        AccountLog.LIZJ("GuideBindPhoneManager", StringBuilderCache.release(sb));
                        GuideBindPhoneManager.LJII(zOptBoolean);
                        aLambdaS225S0300000_2.invoke(Boolean.valueOf(zOptBoolean));
                        return;
                    }
                    aLambdaS225S0300000_2.invoke(Boolean.FALSE);
                }
            });
        } else {
            aLambdaS148S1200000_19.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S2100000_19 aLambdaS87S2100000_19, Object obj, Object obj2) throws Throwable {
        Bundle bundle;
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        AccountMobHelper.LJIIL(aLambdaS87S2100000_19.s0, aLambdaS87S2100000_19.s1);
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).X3(true);
        ILoginService iLoginServiceLoginService = AccountProxyService.get().loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setEnterFrom("login_loss");
        loginParamBuilder.setEnterMethod(aLambdaS87S2100000_19.s1);
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).getClass();
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            bundle = new Bundle();
            bundle.putBoolean("force_full_screen_login", true);
        } else {
            bundle = new Bundle();
        }
        loginParamBuilder.LIZLLL = bundle;
        loginParamBuilder.setActivity((LogoutDialogActivity) aLambdaS87S2100000_19.l2);
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
        d.dismiss();
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).finish();
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).overridePendingTransition(0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S2100000_19 aLambdaS87S2100000_19, Object obj, Object obj2) throws Throwable {
        Bundle bundle;
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        AccountMobHelper.LJIIL(aLambdaS87S2100000_19.s0, aLambdaS87S2100000_19.s1);
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).X3(true);
        ILoginService iLoginServiceLoginService = AccountProxyService.get().loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setEnterFrom("login_loss");
        loginParamBuilder.setEnterMethod(aLambdaS87S2100000_19.s1);
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).getClass();
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            bundle = new Bundle();
            bundle.putBoolean("force_full_screen_login", true);
        } else {
            bundle = new Bundle();
        }
        loginParamBuilder.LIZLLL = bundle;
        loginParamBuilder.setActivity((LogoutDialogActivity) aLambdaS87S2100000_19.l2);
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
        d.dismiss();
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).finish();
        ((LogoutDialogActivity) aLambdaS87S2100000_19.l2).overridePendingTransition(0, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S2100000_19(String str, String str2, LogoutDialogActivity logoutDialogActivity, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = logoutDialogActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S2100000_19(TicketGuardProvider ticketGuardProvider, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = ticketGuardProvider;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S2100000_19(String str, Activity activity, String str2, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.l2 = activity;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S2100000_19(LiveFeedHelper liveFeedHelper, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = liveFeedHelper;
        this.s1 = str;
        this.s0 = str2;
    }
}
