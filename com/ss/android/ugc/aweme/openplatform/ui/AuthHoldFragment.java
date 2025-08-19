package com.ss.android.ugc.aweme.openplatform.ui;

import X.C05GI;
import X.C0WXF;
import X.C1299940jp7;
import X.C1301380jrR;
import X.C1492000oot;
import X.C19926612r7;
import X.C19926712r8;
import X.C1HKN;
import X.C20608415dn;
import X.C20610615e9;
import X.C20847416bF;
import X.C2334631GKc;
import X.C535900KtF;
import X.InterfaceC20610815eB;
import X.InterfaceC2334821GKv;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.auth.AuthModelManager;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthFragment;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.ui.AuthPageDialog;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class AuthHoldFragment extends Fragment implements C0WXF, InterfaceC2334821GKv, SceneInterface {
    public static final /* synthetic */ int j = 0;
    public AuthLoadingDialog c;
    public AuthPageDialog d;
    public IAuthHalfResponseListener e;
    public AuthJsbType f = AuthJsbType.AUTH_NORMAL;
    public int g = -1;
    public AuthLevelViewModel h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/ui/AuthHoldFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthHoldFragment";
    }

    @Override // X.InterfaceC2334821GKv
    public final void showLynxAuthView() {
        vV(AuthPageDialog.AuthPageShowType.LYNX_AUTH_PAGE);
    }

    @Override // X.InterfaceC2334821GKv
    public final void showRiskAuthPage() {
        C535900KtF.LJ("AUTH_AuthHoldFragment", "showRiskAuthPage");
        vV(AuthPageDialog.AuthPageShowType.HIGH_RISK_PAGE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
        AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
        AuthLevelViewModel authLevelViewModel = this.h;
        if (authLevelViewModel == null) {
            authModelManagerLIZ.getClass();
        } else {
            ((Map) authModelManagerLIZ.LIZ.getValue()).remove(authLevelViewModel.d);
        }
    }

    @Override // X.InterfaceC2334821GKv
    public final void onAuthSuccess(SendAuth$Response sendAuth$Response) throws JSONException {
        C535900KtF.LJ("AUTH_AuthHoldFragment", "onAuthSuccess");
        AuthPageDialog authPageDialog = this.d;
        if (authPageDialog != null) {
            authPageDialog.dismissAllowingStateLoss();
        }
        uV(sendAuth$Response, new ALambdaS935S0100000_51(this, 242));
        Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
        C19926712r8.LIZ();
    }

    @Override // X.C0WXF
    public final void zG(DialogFragment dialogFragment) {
        C1HKN c1hkn;
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        dialogFragment.dismissAllowingStateLoss();
        AuthLevelViewModel authLevelViewModel = this.h;
        if (authLevelViewModel != null) {
            authLevelViewModel.Al1();
        }
        AuthLevelViewModel authLevelViewModel2 = this.h;
        if (authLevelViewModel2 != null && (c1hkn = authLevelViewModel2.I) != null) {
            c1hkn.onBack();
        }
    }

    @Override // X.InterfaceC2334821GKv
    public final void onLynxAuthResult(SendAuth$Response response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        AuthPageDialog authPageDialog = this.d;
        if (authPageDialog != null) {
            authPageDialog.dismissAllowingStateLoss();
        }
        uV(response, new ALambdaS523S0200000_51(response, this, 44));
        if (response.isSuccess()) {
            Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
            C19926712r8.LIZ();
        }
    }

    @Override // X.InterfaceC2334821GKv
    public final void showAuthPage(PageInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAuthPage, scopes=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(it.getScopes(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C535900KtF.LJ("AUTH_AuthHoldFragment", StringBuilderCache.release(sb));
        vV(AuthPageDialog.AuthPageShowType.NATIVE_AUTH_PAGE);
    }

    public final void vV(AuthPageDialog.AuthPageShowType authPageShowType) {
        if (this.h == null) {
            return;
        }
        AuthLoadingDialog authLoadingDialog = this.c;
        if (authLoadingDialog != null) {
            authLoadingDialog.dismissAllowingStateLoss();
            this.c = null;
        }
        AuthPageDialog authPageDialog = this.d;
        if (authPageDialog != null && authPageDialog.isAdded()) {
            authPageDialog.dismissAllowingStateLoss();
        }
        C20608415dn c20608415dn = AuthPageDialog.Companion;
        int i = this.g;
        boolean z = true;
        if (i != 1 && (i == 2 || getResources().getConfiguration().orientation != 2)) {
            z = false;
        }
        AuthLevelViewModel authLevelModel = this.h;
        Intrinsics.checkNotNull(authLevelModel);
        c20608415dn.getClass();
        Intrinsics.checkNotNullParameter(authLevelModel, "authLevelModel");
        Intrinsics.checkNotNullParameter(authPageShowType, "authPageShowType");
        AuthPageDialog authPageDialog2 = new AuthPageDialog();
        authPageDialog2.isHorizontal = z;
        authPageDialog2.authLeveModel = authLevelModel;
        authPageDialog2.callback = this;
        authPageDialog2.authPageShowType = authPageShowType;
        this.d = authPageDialog2;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        AuthPageDialog authPageDialog3 = this.d;
        Intrinsics.checkNotNull(authPageDialog3);
        fragmentTransactionBeginTransaction.add(authPageDialog3, "AuthPageDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.InterfaceC2334821GKv
    public final void onAuthFailed(final SendAuth$Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAuthFailed errCode=");
        sb.append(response.errorCode);
        sb.append(" errMsg=");
        sb.append(response.errorMsg);
        C535900KtF.LJ("AUTH_AuthHoldFragment", StringBuilderCache.release(sb));
        AuthPageDialog authPageDialog = this.d;
        if (authPageDialog != null) {
            authPageDialog.dismissAllowingStateLoss();
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        int i = response.errorCode;
        if (i != -2) {
            if (i != 10023) {
                if (i != 30004) {
                    switch (i) {
                        case 2190016:
                            C2334631GKc c2334631GKc = C2334631GKc.LIZ;
                            ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, response, 65);
                            c2334631GKc.getClass();
                            C2334631GKc.LJII(activity, R.string.__res_0x7f11656b, aLambdaS576S0200000_51);
                            break;
                        case 2190017:
                            C2334631GKc c2334631GKc2 = C2334631GKc.LIZ;
                            ALambdaS576S0200000_51 aLambdaS576S0200000_512 = new ALambdaS576S0200000_51(this, response, 66);
                            c2334631GKc2.getClass();
                            C2334631GKc.LJII(activity, R.string.__res_0x7f116532, aLambdaS576S0200000_512);
                            break;
                        default:
                            C1301380jrR c1301380jrR = C1301380jrR.LIZ;
                            String str = response.errorMsg;
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment.onAuthFailed.5
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                                    AuthHoldFragment authHoldFragment = AuthHoldFragment.this;
                                    authHoldFragment.uV(response, new ALambdaS935S0100000_51(authHoldFragment, 241));
                                }
                            };
                            c1301380jrR.getClass();
                            C1301380jrR.LIZ(activity, str, onClickListener);
                            break;
                    }
                    return;
                }
            } else {
                C1301380jrR c1301380jrR2 = C1301380jrR.LIZ;
                String str2 = response.errorMsg;
                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment.onAuthFailed.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                        AuthHoldFragment authHoldFragment = AuthHoldFragment.this;
                        authHoldFragment.uV(response, new ALambdaS935S0100000_51(authHoldFragment, 239));
                    }
                };
                c1301380jrR2.getClass();
                C1301380jrR.LIZ(activity, str2, onClickListener2);
                return;
            }
        }
        uV(response, new ALambdaS935S0100000_51(this, ReportExperiment.MASK_REPORT));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.h = (AuthLevelViewModel) ViewModelProviders.of(this, new C1299940jp7(activity, arguments, this.f, 1)).get(AuthLevelViewModel.class);
            Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
            AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
            AuthLevelViewModel authLevelViewModel = this.h;
            if (authLevelViewModel == null) {
                authModelManagerLIZ.getClass();
            } else {
                ((Map) authModelManagerLIZ.LIZ.getValue()).remove(authLevelViewModel.d);
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                C535900KtF.LJ("AUTH_AuthHoldFragment", "Teen Mode On");
                C2334631GKc c2334631GKc = C2334631GKc.LIZ;
                FragmentActivity activity2 = getActivity();
                ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 306);
                c2334631GKc.getClass();
                C2334631GKc.LJII(activity2, R.string.__res_0x7f11656b, aLambdaS882S0100000_51);
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C535900KtF.LJ("AUTH_AuthHoldFragment", "Guest Mode On");
                C2334631GKc c2334631GKc2 = C2334631GKc.LIZ;
                FragmentActivity activity3 = getActivity();
                ALambdaS882S0100000_51 aLambdaS882S0100000_512 = new ALambdaS882S0100000_51(this, 305);
                c2334631GKc2.getClass();
                C2334631GKc.LJII(activity3, R.string.__res_0x7f116532, aLambdaS882S0100000_512);
                return;
            }
            AuthLoadingDialog authLoadingDialog = new AuthLoadingDialog();
            this.c = authLoadingDialog;
            authLoadingDialog.setBackPressCallback(this);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            AuthLoadingDialog authLoadingDialog2 = this.c;
            Intrinsics.checkNotNull(authLoadingDialog2);
            fragmentTransactionBeginTransaction.add(authLoadingDialog2, "AuthLoadingDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            AuthLevelViewModel authLevelViewModel2 = this.h;
            if (authLevelViewModel2 == null) {
                return;
            }
            authLevelViewModel2.Jl1(this, this);
            return;
        }
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.errorCode = BuildConfig.VERSION_CODE;
        sendAuth$Response.errorMsg = "";
        onAuthFailed(sendAuth$Response);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(com.bytedance.sdk.account.common.model.SendAuth$Response r13, kotlin.jvm.functions.Function1<? super com.bytedance.sdk.account.common.model.SendAuth$Response, kotlin.Unit> r14) throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onAuthFinished resp: "
            r1.append(r0)
            org.json.JSONObject r0 = X.C811890VmK.LIZIZ(r13)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AUTH_AuthHoldFragment"
            X.C535900KtF.LJ(r0, r1)
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r0 = r12.h
            if (r0 == 0) goto L20
            r0.ll1(r13)
        L20:
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r0 = r12.h
            r1 = 1
            r7 = 0
            if (r0 == 0) goto Lae
            boolean r0 = r0.gl1()
            if (r0 != r1) goto Lae
        L2c:
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r2 = r12.h
            if (r2 == 0) goto L37
            if (r13 == 0) goto Lac
            int r0 = r13.errorCode
        L34:
            r2.jl1(r0)
        L37:
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r0 = r12.h
            if (r0 == 0) goto La7
            java.util.List r0 = r0.el1()
            if (r0 == 0) goto La7
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto La7
            if (r13 == 0) goto Laa
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r13.errorMsg
            if (r0 != 0) goto L55
            java.lang.String r0 = ""
        L55:
            r2.append(r0)
            java.lang.String r0 = " deny scopes="
            r2.append(r0)
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r0 = r12.h
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r3 = r0.el1()
            java.lang.String r4 = ","
            r5 = 0
            r10 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r11 = r5
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r13.errorMsg = r0
        L7c:
            android.os.Bundle r0 = r13.extras
            if (r0 != 0) goto L87
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r13.extras = r0
        L87:
            r0 = 0
            if (r1 == 0) goto L92
            if (r14 == 0) goto L92
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r14.invoke(r13)
        L92:
            r12.e = r0
            androidx.fragment.app.FragmentManager r0 = r12.getFragmentManager()
            if (r0 == 0) goto La6
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            if (r0 == 0) goto La6
            r0.remove(r12)
            r0.commitAllowingStateLoss()
        La6:
            return
        La7:
            if (r13 == 0) goto Laa
            goto L7c
        Laa:
            r1 = 0
            goto L87
        Lac:
            r0 = 0
            goto L34
        Lae:
            com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel r0 = r12.h
            if (r0 == 0) goto L2c
            r0.xl1(r13)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment.uV(com.bytedance.sdk.account.common.model.SendAuth$Response, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC2334821GKv
    public final void showRelationAuthView(C20847416bF relationAuthParams, InterfaceC20610815eB service, C05GI listener) {
        Intrinsics.checkNotNullParameter(relationAuthParams, "relationAuthParams");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C535900KtF.LJ("AUTH_AuthHoldFragment", "showRelationAuthView");
        AuthLoadingDialog authLoadingDialog = this.c;
        if (authLoadingDialog != null) {
            authLoadingDialog.dismissAllowingStateLoss();
        }
        C20610615e9 c20610615e9 = RelationAuthFragment.Companion;
        int i = this.g;
        boolean z = true;
        if (i != 1 && (i == 2 || getResources().getConfiguration().orientation != 2)) {
            z = false;
        }
        c20610615e9.getClass();
        RelationAuthFragment relationAuthFragmentLIZ = C20610615e9.LIZ(relationAuthParams, service, listener, this, z);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(relationAuthFragmentLIZ, "RelationAuthFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
