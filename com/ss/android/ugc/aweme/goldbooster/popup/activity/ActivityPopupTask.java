package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.AbstractC1022380cbR;
import X.C0LNW;
import X.C0WJ2;
import X.C112J;
import X.C1139710feg;
import X.C1143070fk6;
import X.C1143210fkK;
import X.C1143240fkN;
import X.C1143260fkP;
import X.C1143290fkS;
import X.C1150310fvm;
import X.C1316000kF1;
import X.C19504711Co;
import X.C549160LYx;
import X.C779860Ubl;
import X.C788130Up6;
import X.C856600XcF;
import X.C963110b3q;
import X.C967010bA8;
import X.C967020bA9;
import X.InterfaceC1143300fkT;
import X.InterfaceC1146120fp1;
import X.InterfaceC1676750tcs;
import X.InterfaceC1676770tcu;
import Y.AConsumerS112S0100000_25;
import Y.ADListenerS711S0100000_25;
import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.BaseBundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.api.LuckyCatApi;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.LimitInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupManageInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.SignInCompensateTrigger;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS19S1100100_25;
import kotlin.jvm.internal.ALambdaS19S1500000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class ActivityPopupTask extends AbstractC1022380cbR implements InterfaceC1143300fkT, DialogInterface.OnShowListener {
    public final String a = null;
    public Disposable b;
    public C1143210fkK c;
    public long d;
    public InterfaceC1143300fkT e;
    public final TransmitHandler f;
    public final IGoldBoosterDialog g;
    public C0WJ2 h;
    public boolean i;
    public boolean j;
    public Disposable k;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public ActivityPopupTask() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityPopupTask_<init>_handler");
        this.f = transmitHandler;
        this.g = GoldBoosterDialogDowngradeImpl.LIZ();
        this.h = new C0WJ2(PopType.POP_TYPE_DYNAMIC, PopKey.DYNAMIC_PRE_LINK.getValue(), -1);
    }

    public final boolean LJIIIZ() {
        String key;
        PopupStruct popupStructLJIIIZ;
        C1143210fkK c1143210fkK = this.c;
        if (c1143210fkK != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
            key = popupStructLJIIIZ.getKey();
        } else {
            key = null;
        }
        if (!Intrinsics.areEqual(key, "allowance_newbie_watch_withdraw_task_popup_key") && !Intrinsics.areEqual(key, "allowance_buy")) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJ() {
        String key;
        PopupStruct popupStructLJIIIZ;
        C1143210fkK c1143210fkK = this.c;
        if (c1143210fkK != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
            key = popupStructLJIIIZ.getKey();
        } else {
            key = null;
        }
        if (!Intrinsics.areEqual(key, "allowance_newbie_watch_withdraw_task_popup_key") && !Intrinsics.areEqual(key, "allowance_buy") && !Intrinsics.areEqual(key, "watch_video_limit")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1143300fkT
    public final void onDismiss(DialogInterface dialogInterface) {
        InterfaceC1143300fkT interfaceC1143300fkT = this.e;
        if (interfaceC1143300fkT != null) {
            interfaceC1143300fkT.onDismiss(dialogInterface);
        }
        this.e = null;
        C1143070fk6.LIZ();
        C1143070fk6.LIZLLL = null;
    }

    public static boolean LJII(C1143210fkK c1143210fkK) {
        String key;
        PopupStruct popupStructLJIIIZ;
        if (c1143210fkK != null && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null) {
            key = popupStructLJIIIZ.getKey();
        } else {
            key = null;
        }
        return Intrinsics.areEqual(key, "sign_in_feed");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1143300fkT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShow(android.content.DialogInterface r5) {
        /*
            r4 = this;
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L3d
            X.0fkH r0 = r0.LJ()
            if (r0 == 0) goto L3d
            java.lang.String r3 = r0.LIZJ()
        Le:
            X.0fkK r0 = r4.c
            r2 = 0
            if (r0 == 0) goto L31
            boolean r1 = r0.LJJ
            r0 = 1
            if (r1 != r0) goto L31
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L31
            java.lang.String r3 = "interactive_video_pop_show"
        L20:
            r4.LJIIIIZZ(r3)
        L23:
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L29
            r0.LJJII = r2
        L29:
            X.0fkT r0 = r4.e
            if (r0 == 0) goto L30
            r0.onShow(r5)
        L30:
            return
        L31:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L3a
            java.lang.String r3 = "feedpage_activity_pop_show"
            goto L20
        L3a:
            if (r3 == 0) goto L23
            goto L20
        L3d:
            r3 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask.onShow(android.content.DialogInterface):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    @Override // X.InterfaceC1143300fkT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.DialogInterface r5) {
        /*
            r4 = this;
            X.0fkK r0 = r4.c
            r3 = 0
            if (r0 == 0) goto L49
            X.0fkH r0 = r0.LJ()
            if (r0 == 0) goto L49
            java.lang.String r2 = r0.LIZIZ()
        Lf:
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L3d
            boolean r1 = r0.LJJ
            r0 = 1
            if (r1 != r0) goto L3d
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L3d
            java.lang.String r2 = "close_interactive_video_pop"
        L20:
            r4.LJIIIIZZ(r2)
        L23:
            if (r5 == 0) goto L28
            r5.dismiss()
        L28:
            X.0fkT r0 = r4.e
            if (r0 == 0) goto L2f
            r0.LIZ(r5)
        L2f:
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r3 = r0.LJIIIZ()
        L37:
            java.lang.String r0 = "close"
            LJIIL(r0, r3)
            return
        L3d:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L46
            java.lang.String r2 = "feedpage_activity_pop_close"
            goto L20
        L46:
            if (r2 == 0) goto L23
            goto L20
        L49:
            r2 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask.LIZ(android.content.DialogInterface):void");
    }

    public final void LJIIIIZZ(String str) {
        JsonElement jsonElementLJFF;
        JsonElement jsonElementLJFF2;
        JSONObject jSONObject = new JSONObject();
        C1143210fkK c1143210fkK = this.c;
        String str2 = null;
        if (c1143210fkK != null) {
            jsonElementLJFF = c1143210fkK.LJFF();
        } else {
            jsonElementLJFF = null;
        }
        if (jsonElementLJFF instanceof JsonObject) {
            C1143210fkK c1143210fkK2 = this.c;
            if (c1143210fkK2 != null) {
                jsonElementLJFF2 = c1143210fkK2.LJFF();
            } else {
                jsonElementLJFF2 = null;
            }
            jSONObject = FastJSONObject.LIZIZ(jsonElementLJFF2);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonElementToJSONObject(...)");
        }
        C1143210fkK c1143210fkK3 = this.c;
        if (c1143210fkK3 != null && c1143210fkK3.LJJ && !TextUtils.isEmpty(c1143210fkK3.LJJI)) {
            C1143210fkK c1143210fkK4 = this.c;
            if (c1143210fkK4 != null) {
                str2 = c1143210fkK4.LJJI;
            }
            jSONObject.put("group_id", str2);
        }
        jSONObject.put("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "mocEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    @Override // X.InterfaceC1143300fkT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final android.content.DialogInterface r7) {
        /*
            r6 = this;
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.d
            long r3 = r3 - r0
            r1 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Le
            return
        Le:
            X.0fkT r0 = r6.e
            if (r0 == 0) goto L15
            r0.LIZJ(r7)
        L15:
            X.0fkK r0 = r6.c
            r3 = 0
            if (r0 == 0) goto Lbd
            X.0fkH r0 = r0.LJ()
            if (r0 == 0) goto Lbd
            java.lang.String r4 = r0.LIZ()
        L24:
            X.0fkK r0 = r6.c
            r2 = 1
            r1 = 0
            if (r0 == 0) goto Laf
            boolean r0 = r0.LJJ
            if (r0 != r2) goto Laf
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Laf
            java.lang.String r4 = "interactive_video_pop_click"
        L36:
            r6.LJIIIIZZ(r4)
        L39:
            X.0fkK r0 = r6.c
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonInfo r0 = r0.LIZIZ()
            if (r0 == 0) goto La5
            boolean r0 = r0.getJumpLogin()
            if (r0 != r2) goto La5
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto La5
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r5 = r0.getCurrentActivity()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "red_packet_login_style"
            r4.putInt(r0, r1)
            X.0fkK r0 = r6.c
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonInfo r0 = r0.LIZIZ()
            if (r0 == 0) goto La3
            java.lang.String r2 = r0.getJumpLoginSource()
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L79
            java.lang.String r2 = "activity_popup"
        L79:
            if (r5 == 0) goto La1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask$doClickStageOfLogin$1$1 r1 = new com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask$doClickStageOfLogin$1$1
            r1.<init>()
            java.lang.String r0 = "click_big_red_packet"
            com.ss.android.ugc.aweme.account.AccountProxyService.showLogin(r5, r0, r2, r4, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L8a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        L8d:
            X.0fkK r0 = r6.c
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct r3 = r0.LJIIIZ()
        L95:
            java.lang.String r0 = "open"
            LJIIL(r0, r3)
            long r0 = java.lang.System.currentTimeMillis()
            r6.d = r0
            return
        La1:
            r0 = r3
            goto L8a
        La3:
            r2 = r3
            goto L71
        La5:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            r6.LJFF(r7, r1, r0)
            goto L8d
        Laf:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Lb9
            java.lang.String r4 = "feedpage_activity_pop_click"
            goto L36
        Lb9:
            if (r4 == 0) goto L39
            goto L36
        Lbd:
            r4 = r3
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask.LIZJ(android.content.DialogInterface):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1139710feg r5) {
        /*
            r4 = this;
            X.0fdo r2 = new X.0fdo
            r2.<init>()
            r1 = 0
            if (r5 == 0) goto L84
            java.lang.String r0 = r5.LIZJ()
        Lc:
            r2.LIZIZ = r0
            r3 = 1
            if (r0 == 0) goto L17
            int r0 = r0.length()
            if (r0 != 0) goto L27
        L17:
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.goldbooster_api.popup.ToastInfo r0 = r0.LJIIJ()
            if (r0 == 0) goto L25
            java.lang.String r1 = r0.getFailInfo()
        L25:
            r2.LIZIZ = r1
        L27:
            java.lang.CharSequence r0 = r2.LIZIZ
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L35
        L31:
            java.lang.String r0 = "网络错误"
            r2.LIZIZ = r0
        L35:
            X.0fkK r0 = r4.c
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.goldbooster_api.popup.ToastInfo r0 = r0.LJIIJ()
            if (r0 == 0) goto L81
            int r0 = r0.getStyle()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L81
            int r0 = r1.intValue()
            if (r0 != 0) goto L6e
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastGoldIcon
        L51:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZ = r1
            java.lang.CharSequence r0 = r2.LIZIZ
            if (r0 == 0) goto L6d
            int r0 = r0.length()
            if (r0 == 0) goto L6d
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto L6d
            r2.LIZJ(r0)
        L6d:
            return
        L6e:
            int r0 = r1.intValue()
            if (r0 != r3) goto L77
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastNormal
            goto L51
        L77:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L81
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastRedPacketIcon
            goto L51
        L81:
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastNormal
            goto L51
        L84:
            r0 = r1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask.LJIIJJI(X.0feg):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    public boolean canShowBySync(C112J context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            this.g.mobShowFailureEvent("User disagree privacy policy", this.h, this.j);
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        SignInCompensateTrigger signInCompensateTrigger = SignInCompensateTrigger.LIZ;
        signInCompensateTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(signInCompensateTrigger));
        if (baseBundle != null) {
            z = baseBundle.getBoolean("is_compensate");
        } else {
            z = false;
        }
        this.j = z;
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iComplianceBusinessServiceLIZ, "getService(...)");
        if (iComplianceBusinessServiceLIZ.isGuestMode()) {
            this.g.mobShowFailureEvent("Guest mode", this.h, this.j);
            return false;
        }
        if (C1143070fk6.LIZ) {
            this.g.mobShowFailureEvent("Activity popup showing", this.h, this.j);
            C1143210fkK c1143210fkK = this.c;
            if (c1143210fkK != null) {
                C1143070fk6.LIZLLL = c1143210fkK;
            }
            return false;
        }
        if (!TextUtils.isEmpty(TeaAgent.getServerDeviceId()) && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        this.g.mobShowFailureEvent("Did is empty or is teen mode", this.h, this.j);
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        String key;
        PopupStruct popupStructLJIIIZ;
        String key2;
        Intrinsics.checkNotNullParameter(context, "context");
        C1143070fk6.LIZ = true;
        this.c = null;
        this.d = 0L;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        C1143210fkK c1143210fkK = C1143070fk6.LIZIZ;
        String strLJIIIIZZ = "dynamic_no_key";
        if (c1143210fkK != null) {
            this.c = c1143210fkK;
            PopType popType = PopType.POP_TYPE_DYNAMIC;
            PopupStruct popupStructLJIIIZ2 = c1143210fkK.LJIIIZ();
            if (popupStructLJIIIZ2 == null || (key2 = popupStructLJIIIZ2.getKey()) == null) {
                C1143210fkK c1143210fkK2 = this.c;
                if (c1143210fkK2 != null) {
                    strLJIIIIZZ = c1143210fkK2.LJIIIIZZ();
                }
                key2 = strLJIIIIZZ;
            }
            this.h = new C0WJ2(popType, key2, -1);
            C549160LYx.LIZ(this, true);
            return;
        }
        if (LJII(C1143070fk6.LIZLLL)) {
            C1143210fkK c1143210fkK3 = C1143070fk6.LIZLLL;
            this.c = c1143210fkK3;
            PopType popType2 = PopType.POP_TYPE_DYNAMIC;
            if (c1143210fkK3 == null || (popupStructLJIIIZ = c1143210fkK3.LJIIIZ()) == null || (key = popupStructLJIIIZ.getKey()) == null) {
                C1143210fkK c1143210fkK4 = this.c;
                if (c1143210fkK4 != null) {
                    strLJIIIIZZ = c1143210fkK4.LJIIIIZZ();
                }
                key = strLJIIIIZZ;
            }
            this.h = new C0WJ2(popType2, key, -1);
            C549160LYx.LIZ(this, true);
            return;
        }
        String str = this.a;
        if (str == null) {
            str = C1143070fk6.LIZJ;
        }
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask$runAsyncTask$buildBDNetworkTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
        this.b = IncentiveFeedPopupManager.LIZIZ(str, (String) pairBuildBDNetworkTag.second).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS19S1100100_25(this, jCurrentTimeMillis, str, 3), 66), new AConsumerS112S0100000_25((Function1) new ALambdaS150S1100000_25(this, str, 3), 66));
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        final C1143210fkK c1143210fkK;
        boolean zLIZLLL;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        C967010bA8 c967010bA8;
        String frequencyCheckKey;
        Intrinsics.checkNotNullParameter(context, "context");
        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && !fragmentActivityLIZJ.isFinishing() && (c1143210fkK = this.c) != null) {
            LimitInfo limitInfoLIZLLL = c1143210fkK.LIZLLL();
            if (limitInfoLIZLLL != null && limitInfoLIZLLL.getEnableFrequencyCheck()) {
                zLIZLLL = C1150310fvm.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "luckycat_activity_popup").LIZLLL(limitInfoLIZLLL.getFrequencyCheckKey(), Boolean.TRUE);
            } else {
                zLIZLLL = true;
            }
            String frequencyCheckKey2 = null;
            if (!zLIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key[");
                LimitInfo limitInfoLIZLLL2 = c1143210fkK.LIZLLL();
                if (limitInfoLIZLLL2 != null) {
                    frequencyCheckKey = limitInfoLIZLLL2.getFrequencyCheckKey();
                } else {
                    frequencyCheckKey = null;
                }
                sb.append(frequencyCheckKey);
                sb.append("] has been consumed.");
                C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb));
                IGoldBoosterDialog iGoldBoosterDialog = this.g;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key[");
                LimitInfo limitInfoLIZLLL3 = c1143210fkK.LIZLLL();
                if (limitInfoLIZLLL3 != null) {
                    frequencyCheckKey2 = limitInfoLIZLLL3.getFrequencyCheckKey();
                }
                sb2.append(frequencyCheckKey2);
                sb2.append("] has been consumed");
                iGoldBoosterDialog.mobShowFailureEvent(StringBuilderCache.release(sb2), this.h, this.j);
            } else if (!Intrinsics.areEqual(GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().getValue(), Boolean.FALSE)) {
                C779860Ubl.LIZ("gold_popup", "Task tab is showing.");
                this.g.mobShowFailureEvent("Task tab is showing", this.h, this.j);
                C1143070fk6.LIZLLL = c1143210fkK;
            } else {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab2 = null;
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall") && !Intrinsics.areEqual(strCurrentShowTab, "homepage_notification") && !Intrinsics.areEqual(strCurrentShowTab, "homepage_profile") && !Intrinsics.areEqual(strCurrentShowTab2, "homepage_mall")) {
                    C967010bA8 c967010bA82 = C967020bA9.LIZ;
                    try {
                        c967010bA8 = (C967010bA8) SettingsManager.getInstance().getValueSafely("rapid_dialog_configs", C967010bA8.class, C967020bA9.LIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.act.dia45", "g", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (c967010bA8 == null) {
                        Result.m1866constructorimpl(null);
                        c967010bA8 = new C967010bA8(C1316000kF1.LIZ);
                    }
                    String[] strArrLIZ = c967010bA8.LIZ();
                    int length = strArrLIZ.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            String str = strArrLIZ[i];
                            if (TextUtils.equals(str, fragmentActivityLIZJ.getClass().getSimpleName())) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("black = ");
                                sb3.append(str);
                                C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb3));
                                IGoldBoosterDialog iGoldBoosterDialog2 = this.g;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("black = ");
                                sb4.append(str);
                                iGoldBoosterDialog2.mobShowFailureEvent(StringBuilderCache.release(sb4), this.h, this.j);
                                C1143070fk6.LIZLLL = c1143210fkK;
                                break;
                            }
                            i++;
                        } else {
                            LimitInfo limitInfoLIZLLL4 = c1143210fkK.LIZLLL();
                            if (limitInfoLIZLLL4 != null && limitInfoLIZLLL4.getEnableFrequencyCheck()) {
                                C1150310fvm.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "luckycat_activity_popup").LJII(limitInfoLIZLLL4.getFrequencyCheckKey(), false);
                            }
                            if (!c1143210fkK.LJIIJJI()) {
                                return true;
                            }
                            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivityLIZJ, new Runnable() { // from class: X.0fkM
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    JSONObject jSONObjectLIZIZ;
                                    JsonElement jsonElementLIZIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("go lynx popup schema = ");
                                    sb5.append(c1143210fkK.LJI());
                                    sb5.append(" fromPolaris = ");
                                    sb5.append(c1143210fkK.LJIIL());
                                    C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb5));
                                    String strLJI = c1143210fkK.LJI();
                                    if (strLJI == null) {
                                        return;
                                    }
                                    if (c1143210fkK.LJIIL()) {
                                        C1143260fkP c1143260fkPLIZJ = c1143210fkK.LIZJ();
                                        if (c1143260fkPLIZJ != null && (jsonElementLIZIZ = c1143260fkPLIZJ.LIZIZ()) != null) {
                                            jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonElementLIZIZ);
                                        } else {
                                            jSONObjectLIZIZ = null;
                                        }
                                    } else {
                                        jSONObjectLIZIZ = c1143210fkK.LJJIFFI;
                                    }
                                    C1144210flw.LIZ(fragmentActivityLIZJ, strLJI, jSONObjectLIZIZ, null);
                                }
                            });
                        }
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("matchInvalidPage, bottomTab:");
                    sb5.append(strCurrentShowTab);
                    sb5.append(" topTab:");
                    sb5.append(strCurrentShowTab2);
                    C779860Ubl.LIZJ("activity_popup", StringBuilderCache.release(sb5));
                    this.g.mobShowFailureEvent("matchInvalidPage", this.h, false);
                    C1143070fk6.LIZLLL = c1143210fkK;
                }
            }
        }
        C1143070fk6.LIZ();
        return false;
    }

    public static void LJIIL(String str, PopupStruct popupStruct) {
        String str2;
        Map<String, String> logExtra;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            str2 = "sdk_ug_resource_click";
        } else {
            str2 = "sdk_ug_resource_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (popupStruct != null && (logExtra = popupStruct.getLogExtra()) != null) {
            for (String str3 : logExtra.keySet()) {
                eventMapBuilderNewBuilder.appendParam(str3, logExtra.get(str3));
            }
        }
        eventMapBuilderNewBuilder.appendParam("page_type", "feed");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("button_type", str);
            eventMapBuilderNewBuilder.appendParam("button_name", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "sendSDKPopupEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/goldbooster_api/popup/PopupStruct;)V", "0");
    }

    public final void LJI(DialogInterface dialogInterface, boolean z) {
        final ButtonInfo buttonInfoLIZIZ;
        Observable<C1139710feg<JsonElement>> observablePost;
        C1143210fkK c1143210fkK = this.c;
        if (c1143210fkK != null && (buttonInfoLIZIZ = c1143210fkK.LIZIZ()) != null) {
            if (TextUtils.isEmpty(buttonInfoLIZIZ.getJumpLink())) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
            }
            if (buttonInfoLIZIZ.getJumpType() == 2) {
                C1143210fkK c1143210fkK2 = this.c;
                if (c1143210fkK2 != null) {
                    c1143210fkK2.LJJII = true;
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                if (z) {
                    this.f.postDelayed(new Runnable() { // from class: X.0fkO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(AppMonitor.INSTANCE.getCurrentActivity(), buttonInfoLIZIZ.getJumpLink(), "");
                        }
                    }, 1000L);
                    return;
                } else {
                    AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(AppMonitor.INSTANCE.getCurrentActivity(), buttonInfoLIZIZ.getJumpLink(), "");
                    return;
                }
            }
            if (buttonInfoLIZIZ.getJumpType() != 1) {
                return;
            }
            Uri uri = Uri.parse(buttonInfoLIZIZ.getJumpLink());
            HashMap map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                map.put(str, uri.getQueryParameter(str));
            }
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            C1143240fkN c1143240fkN = LuckyCatApi.LIZ;
            String str2 = GoldBoosterKtxKt.LIZ;
            c1143240fkN.getClass();
            LuckyCatApi luckyCatApiLIZ = C1143240fkN.LIZ(str2);
            String path = uri.getPath();
            if (path == null) {
                return;
            }
            if (buttonInfoLIZIZ.getMethodType() == 1) {
                observablePost = luckyCatApiLIZ.get(path, map);
            } else {
                observablePost = luckyCatApiLIZ.post(path, map, new JsonObject());
            }
            WeakReference weakReference = new WeakReference(dialogInterface);
            observablePost.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (ActivityPopupTask) weakReference, (WeakReference<DialogInterface>) 25), 66), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (ActivityPopupTask) weakReference, (WeakReference<DialogInterface>) 26), 66));
        }
    }

    public void showPopView(C112J context, C856600XcF wrapper) {
        PopupStruct popupStructLJIIIZ;
        PopupManageInfo manageInfo;
        List<String> popPage;
        boolean z;
        Fragment fragmentSY0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        C1143210fkK c1143210fkK = this.c;
        if (c1143210fkK != null && fragmentActivityLIZJ != null) {
            C19504711Co c19504711Co = C19504711Co.LIZ;
            String str = (String) PopViewManager.LIZLLL("ActivityPopupWatchVideoRegistry");
            if (LJIIJ() && (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) != null && (manageInfo = popupStructLJIIIZ.getManageInfo()) != null && (popPage = manageInfo.getPopPage()) != null) {
                Iterator<T> it = popPage.iterator();
                loop0: while (true) {
                    z = true;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next(), "feed")) {
                            if (ActivityStack.getTopActivity() instanceof IMainActivity) {
                                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                Activity topActivity = ActivityStack.getTopActivity();
                                Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                c788130Up6.getClass();
                                InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, (ComponentActivity) topActivity);
                                if (interfaceC1676770tcu != null) {
                                    fragmentSY0 = interfaceC1676770tcu.SY0();
                                } else {
                                    fragmentSY0 = null;
                                }
                                if (fragmentSY0 instanceof InterfaceC1676750tcs) {
                                    break;
                                }
                            }
                            z = false;
                        }
                    }
                }
                if (!z) {
                    C779860Ubl.LIZJ("activity_popup", "current not in recommend");
                    C1143070fk6.LIZ();
                    C1143070fk6.LIZLLL = null;
                    wrapper.LIZIZ();
                    return;
                }
            }
            if (c1143210fkK.LJIIIZ() != null) {
                GoldBoosterKtxKt.LIZ(new ALambdaS19S1500000_25(this, c1143210fkK, fragmentActivityLIZJ, context, wrapper, str, 1));
                return;
            }
            ActivityPopupDialog activityPopupDialog = new ActivityPopupDialog(fragmentActivityLIZJ, c1143210fkK);
            activityPopupDialog.setCallBack(this);
            activityPopupDialog.setOnShowListener(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(activityPopupDialog, new ADListenerS711S0100000_25(wrapper, 3));
            if (activityPopupDialog.tryShow()) {
                wrapper.LJ();
                return;
            } else {
                wrapper.LIZLLL();
                return;
            }
        }
        this.g.mobShowFailureEvent("data or activity is null", this.h, this.j);
        wrapper.LIZLLL();
    }

    public final void LJFF(final DialogInterface dialogInterface, final boolean z, final Activity activity) {
        C1143210fkK c1143210fkK;
        C1143260fkP c1143260fkPLIZJ;
        List<C1143290fkS> listLIZ;
        C1143210fkK c1143210fkK2;
        C1143260fkP c1143260fkPLIZJ2;
        List<C1143290fkS> listLIZ2;
        C1143290fkS c1143290fkS;
        C1143260fkP c1143260fkPLIZJ3;
        List<C1143290fkS> listLIZ3;
        if (activity == null || (c1143210fkK = this.c) == null || (c1143260fkPLIZJ = c1143210fkK.LIZJ()) == null || (listLIZ = c1143260fkPLIZJ.LIZ()) == null || Integer.valueOf(listLIZ.size()) == null || ((c1143210fkK2 = this.c) != null && (c1143260fkPLIZJ3 = c1143210fkK2.LIZJ()) != null && (listLIZ3 = c1143260fkPLIZJ3.LIZ()) != null && listLIZ3.size() == 0)) {
            LJI(dialogInterface, z);
            return;
        }
        C1143210fkK c1143210fkK3 = this.c;
        if (c1143210fkK3 != null && (c1143260fkPLIZJ2 = c1143210fkK3.LIZJ()) != null && (listLIZ2 = c1143260fkPLIZJ2.LIZ()) != null && (c1143290fkS = listLIZ2.get(0)) != null) {
            final CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = new CalendarReminderManagerProxyNew(activity);
            calendarReminderManagerProxyNew.LIZJ(activity, c1143290fkS.LJFF(), c1143290fkS.LJFF(), c1143290fkS.LJ(), c1143290fkS.LIZIZ(), c1143290fkS.LIZLLL(), c1143290fkS.LIZ(), c1143290fkS.LIZJ(), new InterfaceC1146120fp1() { // from class: X.0fkL
                @Override // X.InterfaceC1146120fp1
                public final void onResult(int i) {
                    C1143260fkP c1143260fkPLIZJ4;
                    List<C1143290fkS> listLIZ4;
                    if (i != 1) {
                        DialogInterface dialogInterface2 = dialogInterface;
                        if (dialogInterface2 != null) {
                            dialogInterface2.dismiss();
                        }
                        C1139170fdo c1139170fdo = new C1139170fdo();
                        c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
                        c1139170fdo.LIZLLL = 0;
                        c1139170fdo.LIZIZ = C817760Vvn.LJFF(R.string.__res_0x7f11378a);
                        c1139170fdo.LIZJ(activity);
                        return;
                    }
                    C1143210fkK c1143210fkK4 = this.c;
                    if (c1143210fkK4 != null && (c1143260fkPLIZJ4 = c1143210fkK4.LIZJ()) != null && (listLIZ4 = c1143260fkPLIZJ4.LIZ()) != null) {
                        CalendarReminderManagerProxyNew calendarReminderManagerProxyNew2 = calendarReminderManagerProxyNew;
                        Activity activity2 = activity;
                        int size = listLIZ4.size();
                        for (int i2 = 1; i2 < size; i2++) {
                            calendarReminderManagerProxyNew2.LIZJ(activity2, listLIZ4.get(i2).LJFF(), listLIZ4.get(i2).LJFF(), listLIZ4.get(i2).LJ(), listLIZ4.get(i2).LIZIZ(), listLIZ4.get(i2).LIZLLL(), listLIZ4.get(i2).LIZ(), listLIZ4.get(i2).LIZJ(), null);
                        }
                    }
                    this.LJI(dialogInterface, z);
                }
            });
        }
    }
}
