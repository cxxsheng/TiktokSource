package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C012E;
import X.C0VA9;
import X.C0VRM;
import X.C0X1W;
import X.C1515905pq;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795760V3j;
import X.InterfaceC539680KzL;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Maybe;
import io.reactivex.functions.Predicate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CreateSubAccountFragment extends BaseAccountFlowFragment implements InterfaceC539680KzL {
    public static final /* synthetic */ int U = 0;
    public String N;
    public DmtLoadingDialog P;
    public final C795760V3j Q;
    public Long R;
    public int S;
    public boolean T;
    public Map<Integer, View> L = new LinkedHashMap();
    public final String M = "CreateSubAccountFragment";

    /* renamed from: O, reason: collision with root package name */
    public final C1515905pq f8441O = new C1515905pq();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "CreateSubAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037b;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/subaccount/CreateSubAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CreateSubAccountFragment";
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.CREATE_SUB_ACCOUNT.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        FragmentActivity activity;
        super.onResume();
        if (this.T && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    public CreateSubAccountFragment() {
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        this.Q = C793460Uxh.LIZ().LJFF;
        this.S = 1;
    }

    public final int aW() {
        String string;
        Editable text;
        if (C012E.LIZ) {
            AppCompatEditText appCompatEditText = (AppCompatEditText) _$_findCachedViewById(R.id.hym);
            if (appCompatEditText != null && (text = appCompatEditText.getText()) != null) {
                string = text.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, getString(R.string.__res_0x7f1108d6, this.R))) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    public final void cW() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("click_type", "avatar");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("altaccount_create_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment", "mobClickAvatar", "()V", "0");
    }

    public final void YV(boolean z) {
        if (z) {
            View view = this.B;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view);
            if (view_$_findCachedViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(view_$_findCachedViewById);
                return;
            }
            return;
        }
        View view2 = this.B;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.root_view);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view_$_findCachedViewById2);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.Q.LIZIZ();
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.bgz);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("sub_account_avatar_path", str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.bindImage((RemoteImageView) _$_findCachedViewById(R.id.iv_avatar), uri.toString());
        ((TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6)).setText(getString(R.string.__res_0x7f11085b));
        this.S = 0;
    }

    public final void ZV(final String str, Function0 function0) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
        duxAlertDialogBuilder.title("请确认手机号是否在用");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请确认手机号 ");
        sb.append(AccountProxyService.userService().getCurUser().getBindPhone());
        sb.append(" 当前是否还在正常使用");
        duxAlertDialogBuilder.message(StringBuilderCache.release(sb));
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            duxAlertDialogBuilder.verticalButton();
        } else {
            duxAlertDialogBuilder.horizontalButton();
        }
        duxAlertDialogBuilder.negativeButton("使用中，去验证", new ALambdaS595S0200000_19(function0, (Function0<Unit>) this, (CreateSubAccountFragment) 10));
        duxAlertDialogBuilder.positiveButton("已停机，去换绑", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment$handleTwiceSafeDialog$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Context contextRequireContext2 = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                C0VRM.LIZIZ(contextRequireContext2, this.this$0.getEnterFrom(), str, false);
                C0X1W.LIZ(this.this$0.P);
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                AccountMobHelper.LJIIIZ(this.this$0.getEnterFrom(), "not_in_use");
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0VEV
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C0X1W.LIZ(this.a.P);
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
        duxAlertDialogBuilder.cancelable(true);
        duxAlertDialogBuilder.show();
        String enterFrom = getEnterFrom();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_mobile_usable_check_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobCreateSubAccountUseableDialogShow", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 333));
        }
        Context context = getContext();
        if (context != null) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(context);
            dmtLoadingDialog.setCanceledOnTouchOutside(false);
            this.P = dmtLoadingDialog;
        }
        C0X1W.LIZJ(this.P);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.wiw);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 306);
        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(this, (CreateSubAccountFragment) aLambdaS903S0100000_19, (Function1<? super String, Unit>) 39);
        C795760V3j c795760V3j = this.Q;
        if (c795760V3j.LIZLLL) {
            c795760V3j.LIZIZ = System.currentTimeMillis();
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity");
        Maybe maybeDoOnSuccess = NetworkHelper.LJI((BaseAccountFlowActivity) activity, "assist_register", "assist_register", "").doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, (CreateSubAccountFragment) aLambdaS903S0100000_19, (Function1<? super String, Unit>) aLambdaS544S0200000_19, (Function0<Unit>) 9), 91));
        final ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(this, (CreateSubAccountFragment) aLambdaS544S0200000_19, (Function0<Unit>) 56);
        maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS492S0200000_19) { // from class: X.0VEX
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS492S0200000_19, "function");
                this.a = aLambdaS492S0200000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        YV(false);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        this.f8441O.LIZ.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
