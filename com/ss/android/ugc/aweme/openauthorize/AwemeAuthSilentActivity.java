package com.ss.android.ugc.aweme.openauthorize;

import X.C0H7L;
import X.C0LIM;
import X.C0LIT;
import X.C0LJN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1301380jrR;
import X.C19926612r7;
import X.C19926712r8;
import X.C1GL6;
import X.C2334631GKc;
import X.C535900KtF;
import X.C545680LLn;
import X.C811890VmK;
import Y.ACListenerS266S0200000_51;
import Y.ADListenerS442S0200000_51;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.entity.CheckUserTicket;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS98S1000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class AwemeAuthSilentActivity extends AmeActivity implements C1GL6 {
    public String a;
    public AuthSilentViewModel b;
    public DmtStatusView c;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AuthSilentViewModel authSilentViewModel = this.b;
        if (authSilentViewModel != null) {
            authSilentViewModel.ul1();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope18.awe37", "com_ss_android_ugc_aweme_openauthorize_AwemeAuthSilentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ope18.awe37", "com_ss_android_ugc_aweme_openauthorize_AwemeAuthSilentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void requestAuthInfo() throws JSONException {
        AuthParams authParamsCl1;
        List<String> blockSchemeList;
        String scheme;
        String string;
        Uri data;
        Uri data2;
        String strLIZJ = null;
        if (C0LIM.LIZ().getBlockSchemeOpen() == 1 && (blockSchemeList = C0LIM.LIZ().getBlockSchemeList()) != null) {
            Intent intent = getIntent();
            if (intent != null && (data2 = intent.getData()) != null) {
                scheme = data2.getScheme();
            } else {
                scheme = null;
            }
            if (CollectionsKt___CollectionsKt.contains(blockSchemeList, scheme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema=");
                Intent intent2 = getIntent();
                if (intent2 != null && (data = intent2.getData()) != null) {
                    string = data.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(" int blockSchemeList");
                C535900KtF.LIZJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb), null);
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.errorCode = 10005;
                sendAuth$Response.errorMsg = getString(R.string.__res_0x7f1164ff);
                onAuthFailed(sendAuth$Response);
                return;
            }
        }
        C535900KtF.LJ("AwemeAuthSilentActivity", "requestAuthInfo");
        List<String> list = Utils.LIZ;
        AuthSilentViewModel authSilentViewModel = this.b;
        if (authSilentViewModel != null && (authParamsCl1 = authSilentViewModel.cl1()) != null) {
            strLIZJ = authParamsCl1.LIZJ();
        }
        Utils.LJIIJJI(this, strLIZJ, "aweme://authorizedy", "click_open_silent_auth");
        AuthSilentViewModel authSilentViewModel2 = this.b;
        if (authSilentViewModel2 != null) {
            authSilentViewModel2.xl1(this, this);
        }
    }

    @Override // X.C1GL6
    public final void onAuthSuccess(SendAuth$Response sendAuth$Response) throws JSONException {
        sendResponse(sendAuth$Response);
        Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
        C19926712r8.LIZ();
    }

    public final void getCallerInfo(Intent intent) {
        boolean z;
        String str;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        AuthParams authParamsCl12;
        AuthorizationRequest authorizationRequestLJIIJ2;
        AuthParams authParamsCl13;
        AuthorizationRequest authorizationRequestLJIIJ3;
        if (intent == null) {
            return;
        }
        String strLIZ = C545680LLn.LIZ(this);
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && C545680LLn.LIZJ(this, strLIZ)) {
            intent.putExtra("_bytedance_params_type_caller_package", strLIZ);
            AuthSilentViewModel authSilentViewModel = this.b;
            String str2 = null;
            if (authSilentViewModel != null && (authParamsCl13 = authSilentViewModel.cl1()) != null && (authorizationRequestLJIIJ3 = authParamsCl13.LJIIJ()) != null) {
                str = authorizationRequestLJIIJ3.callerPackage;
            } else {
                str = null;
            }
            AuthSilentViewModel authSilentViewModel2 = this.b;
            if (authSilentViewModel2 != null && (authParamsCl12 = authSilentViewModel2.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl12.LJIIJ()) != null) {
                authorizationRequestLJIIJ2.callerPackage = strLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("referPackageName: ");
            sb.append(strLIZ);
            sb.append(" \nnewPackageName: ");
            AuthSilentViewModel authSilentViewModel3 = this.b;
            if (authSilentViewModel3 != null && (authParamsCl1 = authSilentViewModel3.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null) {
                str2 = authorizationRequestLJIIJ.callerPackage;
            }
            sb.append(str2);
            sb.append("\noldPackageName: ");
            sb.append(str);
            C535900KtF.LJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb));
            try {
                List<String> listLIZ = C0H7L.LIZ(this, strLIZ);
                if (listLIZ != null && (!listLIZ.isEmpty())) {
                    this.a = listLIZ.get(0);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope18.awe37", "gcal7i", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("openplatform_package_name", strLIZ);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_call_package", intent.getStringExtra("_bytedance_params_type_caller_package"));
        eventJsonBuilderNewBuilder.addValuePair("client_key", intent.getStringExtra("_bytedance_params_client_key"));
        TerminalMonitor.monitorStatusRate("openplatform_get_package", 1, eventJsonBuilderNewBuilder.build());
    }

    @Override // X.C1GL6
    public final void onAuthFailed(SendAuth$Response response) throws JSONException {
        String name;
        CheckUserTicket.Info data;
        CheckUserTicket.User user;
        String nickname;
        CheckUserTicket.Info data2;
        CheckUserTicket.Client client;
        MutableLiveData<CheckUserTicket> mutableLiveData;
        AuthParams authParamsCl1;
        Intrinsics.checkNotNullParameter(response, "response");
        int i = response.errorCode;
        if (i != -2) {
            if (i != 10023) {
                CheckUserTicket value = null;
                authfromLJIILJJIL = null;
                AuthLevelViewModel.AUTHFROM authfromLJIILJJIL = null;
                value = null;
                if (i != 20001) {
                    if (i != 30004) {
                        switch (i) {
                            case 2190016:
                                C2334631GKc c2334631GKc = C2334631GKc.LIZ;
                                ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, response, 61);
                                c2334631GKc.getClass();
                                C2334631GKc.LJII(this, R.string.__res_0x7f11656b, aLambdaS576S0200000_51);
                                break;
                            case 2190017:
                                C2334631GKc c2334631GKc2 = C2334631GKc.LIZ;
                                ALambdaS576S0200000_51 aLambdaS576S0200000_512 = new ALambdaS576S0200000_51(this, response, 62);
                                c2334631GKc2.getClass();
                                C2334631GKc.LJII(this, R.string.__res_0x7f116532, aLambdaS576S0200000_512);
                                break;
                            default:
                                AuthSilentViewModel authSilentViewModel = this.b;
                                if (authSilentViewModel != null && (authParamsCl1 = authSilentViewModel.cl1()) != null) {
                                    authfromLJIILJJIL = authParamsCl1.LJIILJJIL();
                                }
                                if (authfromLJIILJJIL == AuthLevelViewModel.AUTHFROM.QR_CODE) {
                                    String str = response.errorMsg;
                                    if (str != null && str.length() != 0 && str != null) {
                                        DmtToast.makeNeutralToast(this, str).show();
                                        sendResponse(response);
                                        break;
                                    }
                                } else {
                                    C1301380jrR c1301380jrR = C1301380jrR.LIZ;
                                    String str2 = response.errorMsg;
                                    ACListenerS266S0200000_51 aCListenerS266S0200000_51 = new ACListenerS266S0200000_51(response, this, 2);
                                    c1301380jrR.getClass();
                                    C1301380jrR.LIZ(this, str2, aCListenerS266S0200000_51);
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                } else {
                    DmtDialog.Builder builder = new DmtDialog.Builder(this);
                    builder.setPositiveButton(R.string.__res_0x7f116536, new DialogInterface.OnClickListener() { // from class: X.1GwO
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.setTitle(getString(R.string.__res_0x7f11652e));
                    AuthSilentViewModel authSilentViewModel2 = this.b;
                    if (authSilentViewModel2 != null && (mutableLiveData = authSilentViewModel2.j) != null) {
                        value = mutableLiveData.getValue();
                    }
                    String string = getString(R.string.__res_0x7f11652d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[3];
                    String str3 = "";
                    if (value == null || (data2 = value.getData()) == null || (client = data2.getClient()) == null || (name = client.getName()) == null) {
                        name = "";
                    }
                    objArr[0] = name;
                    if (value != null && (data = value.getData()) != null && (user = data.getUser()) != null && (nickname = user.getNickname()) != null) {
                        str3 = nickname;
                    }
                    objArr[1] = str3;
                    objArr[2] = AccountProxyService.userService().getCurUser().getNickname();
                    String str4 = String.format(string, Arrays.copyOf(objArr, 3));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    builder.setMessage(str4);
                    Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
                    dialogShowDmtDialog.setCanceledOnTouchOutside(false);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS442S0200000_51(this, response, 0));
                    return;
                }
            } else {
                C1301380jrR c1301380jrR2 = C1301380jrR.LIZ;
                String str5 = response.errorMsg;
                ACListenerS266S0200000_51 aCListenerS266S0200000_512 = new ACListenerS266S0200000_51(response, this, 1);
                c1301380jrR2.getClass();
                C1301380jrR.LIZ(this, str5, aCListenerS266S0200000_512);
                return;
            }
        }
        sendResponse(response);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity.onCreate(android.os.Bundle):void");
    }

    public final void sendResponse(SendAuth$Response sendAuth$Response) throws JSONException {
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL;
        String str;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        String str2;
        AuthParams authParamsCl12;
        String str3;
        AuthParams authParamsCl13;
        AuthorizationRequest authorizationRequestLJIIJ2;
        AuthParams authParamsCl14;
        AuthorizationRequest authorizationRequestLJIIJ3;
        AuthParams authParamsCl15;
        int i;
        List<String> listEl1;
        if (sendAuth$Response == null) {
            C535900KtF.LJ("AwemeAuthSilentActivity", "sendResult fail: Response is null");
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeAuthSilentActivity_sendResponse_handler");
        transmitHandler.post(new Runnable() { // from class: X.1HKH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView = this.a.c;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
            }
        });
        AuthSilentViewModel authSilentViewModel = this.b;
        if (authSilentViewModel != null) {
            authSilentViewModel.ll1(sendAuth$Response);
        }
        AuthSilentViewModel authSilentViewModel2 = this.b;
        if (authSilentViewModel2 != null) {
            authSilentViewModel2.sl1(sendAuth$Response);
        }
        AuthSilentViewModel authSilentViewModel3 = this.b;
        if (authSilentViewModel3 != null && (listEl1 = authSilentViewModel3.el1()) != null && (!listEl1.isEmpty()) && sendAuth$Response != null) {
            StringBuilder sb = StringBuilderCache.get();
            String str4 = sendAuth$Response.errorMsg;
            if (str4 == null) {
                str4 = "";
            }
            sb.append(str4);
            sb.append(" deny scopes=");
            AuthSilentViewModel authSilentViewModel4 = this.b;
            Intrinsics.checkNotNull(authSilentViewModel4);
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(authSilentViewModel4.el1(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sendAuth$Response.errorMsg = StringBuilderCache.release(sb);
        }
        AuthSilentViewModel authSilentViewModel5 = this.b;
        if (authSilentViewModel5 != null) {
            if (sendAuth$Response != null) {
                i = sendAuth$Response.errorCode;
            } else {
                i = 0;
            }
            authSilentViewModel5.jl1(i);
        }
        AuthSilentViewModel authSilentViewModel6 = this.b;
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL2 = null;
        if (authSilentViewModel6 != null && (authParamsCl15 = authSilentViewModel6.cl1()) != null) {
            authfromLJIILJJIL = authParamsCl15.LJIILJJIL();
        } else {
            authfromLJIILJJIL = null;
        }
        if (authfromLJIILJJIL != AuthLevelViewModel.AUTHFROM.QR_CODE) {
            if (sendAuth$Response != null) {
                AuthSilentViewModel authSilentViewModel7 = this.b;
                if (authSilentViewModel7 != null && (authParamsCl14 = authSilentViewModel7.cl1()) != null && (authorizationRequestLJIIJ3 = authParamsCl14.LJIIJ()) != null) {
                    str = authorizationRequestLJIIJ3.state;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    AuthSilentViewModel authSilentViewModel8 = this.b;
                    if (authSilentViewModel8 != null && (authParamsCl13 = authSilentViewModel8.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl13.LJIIJ()) != null) {
                        str3 = authorizationRequestLJIIJ2.state;
                    } else {
                        str3 = null;
                    }
                    sendAuth$Response.LIZ = str3;
                }
                Bundle bundle = new Bundle();
                sendAuth$Response.toBundle(bundle);
                C0LJN c0ljn = new C0LJN();
                c0ljn.fromBundle(bundle);
                AuthSilentViewModel authSilentViewModel9 = this.b;
                if (authSilentViewModel9 != null && (authParamsCl1 = authSilentViewModel9.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendResult: resp: ");
                    sb2.append(C811890VmK.LIZIZ(c0ljn));
                    sb2.append(", req: ");
                    sb2.append(C811890VmK.LIZ(authorizationRequestLJIIJ));
                    C535900KtF.LJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb2));
                    AuthSilentViewModel authSilentViewModel10 = this.b;
                    if (authSilentViewModel10 != null && (authParamsCl12 = authSilentViewModel10.cl1()) != null) {
                        authfromLJIILJJIL2 = authParamsCl12.LJIILJJIL();
                    }
                    if (authfromLJIILJJIL2 == AuthLevelViewModel.AUTHFROM.JSB) {
                        AuthSilentViewModel authSilentViewModel11 = this.b;
                        if (authSilentViewModel11 != null && authSilentViewModel11.y) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        if (c0ljn.isSuccess()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("sendResult: isJSBAuth callBackWeb,autoAuth=");
                            sb3.append(str2);
                            C535900KtF.LJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb3));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("sendResult : isJSBAuth callBackWeb,autoAuth=");
                            sb4.append(str2);
                            sb4.append(", errCode=");
                            sb4.append(c0ljn.errorCode);
                            sb4.append(", errorMsg: ");
                            sb4.append(c0ljn.errorMsg);
                            C535900KtF.LJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb4));
                        }
                    } else {
                        C0LIT.LIZJ(this, authorizationRequestLJIIJ, c0ljn, this.a, new ALambdaS882S0100000_51(this, 301), AFLambdaS398S0000000_40.get$arr$(92), new ALambdaS935S0100000_51(this, 234));
                    }
                } else {
                    C535900KtF.LJ("AwemeAuthSilentActivity", "sendResult fail: originRequest is null");
                    AuthSilentViewModel authSilentViewModel12 = this.b;
                    if (authSilentViewModel12 != null) {
                        AuthSilentViewModel.tl1(authSilentViewModel12, "aweme_auth_send_response_error", new ALambdaS98S1000000_49("sendResult fail: originRequest is null", 3), 2);
                    }
                }
            }
        } else {
            C535900KtF.LJ("AwemeAuthSilentActivity", "sendResult : isFromQrCodeScan");
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
