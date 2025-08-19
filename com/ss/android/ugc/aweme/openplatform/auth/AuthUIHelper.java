package com.ss.android.ugc.aweme.openplatform.auth;

import X.C0VQK;
import X.C0X1W;
import X.C2334741GKn;
import X.C801500VPl;
import X.InterfaceC793790UyE;
import Y.ACListenerS567S0100000_48;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.openplatform.ui.AuthRiskStyleController;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS616S0200000_40;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AuthUIHelper {
    public static final /* synthetic */ int LIZIZ = 0;
    public final AuthLevelViewModel LIZ;

    public final void LIZLLL() {
        FragmentActivity fragmentActivity = this.LIZ.e.get();
        if (fragmentActivity != null) {
            DmtLoadingDialog dmtLoadingDialog = this.LIZ.A.get();
            if (dmtLoadingDialog == null) {
                dmtLoadingDialog = new DmtLoadingDialog(fragmentActivity, "账号切换中");
                dmtLoadingDialog.setCancelable(false);
                AuthLevelViewModel authLevelViewModel = this.LIZ;
                WeakReference<DmtLoadingDialog> weakReference = new WeakReference<>(dmtLoadingDialog);
                authLevelViewModel.getClass();
                authLevelViewModel.A = weakReference;
            }
            C0X1W.LIZJ(dmtLoadingDialog);
        }
    }

    public AuthUIHelper(AuthLevelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    public final void LJFF(C801500VPl targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        FragmentActivity fragmentActivity = this.LIZ.e.get();
        if (fragmentActivity != null) {
            InterfaceC793790UyE interfaceC793790UyEVcdService = AccountProxyService.vcdService();
            ALambdaS616S0200000_40 aLambdaS616S0200000_40 = new ALambdaS616S0200000_40(this, targetUser, 2);
            interfaceC793790UyEVcdService.getClass();
            AccountSwitcher.LIZ.getClass();
            AccountSwitcher.LJIILIIL(fragmentActivity, targetUser, aLambdaS616S0200000_40);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.12rF] */
    public final void LJ(C801500VPl user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZLLL();
        AuthLevelViewModel authLevelViewModel = this.LIZ;
        Bundle bundle = authLevelViewModel.a;
        bundle.putString("openplatform_after_switch_account", authLevelViewModel.cl1().LIZJ());
        if (this.LIZ.cl1().LJFF() != null) {
            Bundle bundleLJFF = this.LIZ.cl1().LJFF();
            if (bundleLJFF != null) {
                bundleLJFF.putBoolean("not_skip_confirm", true);
            }
            Bundle bundleLJFF2 = this.LIZ.cl1().LJFF();
            if (bundleLJFF2 != null) {
                bundleLJFF2.putBoolean("show_switch_account_dialog", false);
            }
        } else {
            Bundle bundle2 = new Bundle();
            bundle.putBundle("_bytedance_params_extra", bundle2);
            bundle2.putBoolean("not_skip_confirm", true);
            bundle2.putBoolean("show_switch_account_dialog", false);
        }
        AccountProxyService.loginService().LJIL(user, bundle, new C0VQK() { // from class: X.12rF
            @Override // X.C0VQK
            public final void onSuccess() {
                this.LIZ.LIZ.B = true;
                C19927512rG.LIZ(true);
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str) {
                this.LIZ.LIZ.B = false;
                C19927512rG.LIZ(false);
                C0X1W.LIZ(this.LIZ.LIZ.A.get());
                FragmentActivity fragmentActivity = this.LIZ.LIZ.e.get();
                if (fragmentActivity != null) {
                    DmtToast.makeNeutralToast(fragmentActivity.getApplicationContext(), "切换账号失败").show();
                }
            }
        });
    }

    public final void LIZ(final Function1<? super Boolean, Unit> onLoginResult) {
        Intrinsics.checkNotNullParameter(onLoginResult, "onLoginResult");
        FragmentActivity fragmentActivity = this.LIZ.e.get();
        if (fragmentActivity == null) {
            return;
        }
        AuthLevelViewModel authLevelViewModel = this.LIZ;
        final Bundle bundle = authLevelViewModel.a;
        bundle.putString("openplatform_after_switch_account", authLevelViewModel.cl1().LIZJ());
        if (this.LIZ.cl1().LJFF() != null) {
            Bundle bundleLJFF = this.LIZ.cl1().LJFF();
            if (bundleLJFF != null) {
                bundleLJFF.putBoolean("not_skip_confirm", true);
            }
            Bundle bundleLJFF2 = this.LIZ.cl1().LJFF();
            if (bundleLJFF2 != null) {
                bundleLJFF2.putBoolean("show_switch_account_dialog", false);
            }
        } else {
            Bundle bundle2 = new Bundle();
            bundle.putBundle("_bytedance_params_extra", bundle2);
            bundle2.putBoolean("not_skip_confirm", true);
            bundle2.putBoolean("show_switch_account_dialog", false);
        }
        bundle.putString("FORCE_LOGIN_METHOD", "PHONE_SMS");
        bundle.putBoolean("need_restart", true);
        bundle.putBoolean("is_switching_account", true);
        bundle.putString("multi_current_uid", AccountProxyService.userService().getCurUserId());
        String str = (String) this.LIZ.cl1().LJJI.getValue();
        String str2 = "authorize";
        if (str == null) {
            str = "authorize";
        }
        if (!Intrinsics.areEqual(str, "")) {
            str2 = str;
        }
        AccountProxyService.showLogin(fragmentActivity, str2, this.LIZ.cl1().LIZJ(), bundle, new AccountProxyService.OnLoginCallback() { // from class: X.12rE
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                if (TextUtils.equals(bundle.getString("multi_current_uid"), AccountProxyService.userService().getCurUserId())) {
                    return;
                }
                this.LIZ.B = true;
                C19927512rG.LIZ(true);
                this.LIZLLL();
                onLoginResult.invoke(Boolean.TRUE);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle3) {
                this.LIZ.B = false;
                C19927512rG.LIZ(false);
                C0X1W.LIZ(this.LIZ.A.get());
                FragmentActivity fragmentActivity2 = this.LIZ.e.get();
                if (fragmentActivity2 != null) {
                    DmtToast.makeNeutralToast(fragmentActivity2.getApplicationContext(), "添加账号失败").show();
                }
                onLoginResult.invoke(Boolean.FALSE);
            }
        });
    }

    /* loaded from: classes6.dex */
    public static final class MaxHeightLinearLayoutManager extends LinearLayoutManager {
        public final int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxHeightLinearLayoutManager(FragmentActivity context, int i) {
            super(context, 1, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void setMeasuredDimension(Rect rect, int i, int i2) {
            super.setMeasuredDimension(rect, i, View.MeasureSpec.makeMeasureSpec(this.a, Integer.MIN_VALUE));
        }
    }

    public final void LIZIZ(Context context, C2334741GKn c2334741GKn) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f08300a, null);
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        this.LIZ.yl1("aweme_auth_risk_push_show", new ALambdaS97S1000000_48(null, 1), true);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.LJFF(drawableMutate);
        duxAlertDialogBuilder.title(context.getString(R.string.__res_0x7f116509));
        AuthRiskStyleController authRiskStyleController = new AuthRiskStyleController(context);
        if (c2334741GKn == null || (string = c2334741GKn.LIZJ()) == null) {
            string = context.getString(R.string.__res_0x7f11650e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Object value = authRiskStyleController.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(string);
        duxAlertDialogBuilder.body(authRiskStyleController);
        String string2 = context.getString(R.string.__res_0x7f116506);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string2, new ALambdaS984S0100000_48(this, 39));
        String string3 = context.getString(R.string.__res_0x7f116504);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string3, new ACListenerS567S0100000_48(this, 2), ButtonStyleController.TextColorType.TextReverse);
        duxAlertDialogBuilder.show();
    }

    public final void LIZJ(final List<String> checkQuotaScopes, Function0<Unit> onConfirm, Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(checkQuotaScopes, "checkQuotaScopes");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        final FragmentActivity fragmentActivity = this.LIZ.e.get();
        if (fragmentActivity == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
        duxAlertDialogBuilder.title(fragmentActivity.getString(R.string.__res_0x7f116503));
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0LiU
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d272b, parent, false);
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wxf);
                recyclerView.setLayoutManager(new AuthUIHelper.MaxHeightLinearLayoutManager(fragmentActivity, (int) UIUtils.dip2Px(fragmentActivity, 200.0f)));
                final FragmentActivity fragmentActivity2 = fragmentActivity;
                final List<String> list = checkQuotaScopes;
                recyclerView.setAdapter(new RecyclerView.Adapter<C554720LiV>(fragmentActivity2, list) { // from class: X.0LiW
                    public final List<String> a;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                        Intrinsics.checkNotNullParameter(list, "scopes");
                        this.a = list;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        C554720LiV holder = (C554720LiV) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                        if (str != null) {
                            holder.a.setText(Html.fromHtml(str));
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent2, int i) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent2, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d272c, parent2, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new C554720LiV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }
                });
                parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        duxAlertDialogBuilder.positiveButton("继续授权", new ALambdaS939S0100000_2(onConfirm, (Function0<Unit>) 56));
        duxAlertDialogBuilder.negativeButton("终止授权", new ALambdaS939S0100000_2(onCancel, (Function0<Unit>) 57));
        AbstractDialogBuilder.LIZJ(duxAlertDialogBuilder, true);
        AbstractDialog.CloseIconStyle style = AbstractDialog.CloseIconStyle.CUSTOM;
        Integer numValueOf = Integer.valueOf(R.color.TextReverse);
        Integer numValueOf2 = Integer.valueOf(R.color.BGInputReverse);
        Intrinsics.checkNotNullParameter(style, "style");
        duxAlertDialogBuilder.LJII = style;
        duxAlertDialogBuilder.LJIIIIZZ = TuplesKt.to(numValueOf, numValueOf2);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (!fragmentActivity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        }
    }
}
