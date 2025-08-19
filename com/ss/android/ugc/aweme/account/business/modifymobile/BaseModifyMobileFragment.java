package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C0V8G;
import X.C795810V3o;
import Y.ACListenerS12S0400000_19;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseModifyMobileFragment extends BaseAccountFlowFragment {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f8393X = 0;
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 145));
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 149));
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 150));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8394O = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 142));
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 141));
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 143));
    public final Lazy R = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final Lazy S = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 144));
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment$bindChannel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String string;
            Bundle arguments = this.this$0.getArguments();
            if (arguments == null || (string = arguments.getString("bind_channel")) == null) {
                string = "";
            }
            Bundle arguments2 = this.this$0.getArguments();
            if (arguments2 != null) {
                arguments2.remove("bind_channel");
            }
            return string;
        }
    });
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 146));
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 148));
    public MediatorLiveData<PhoneNumberUtil.PhoneNumber> W;

    public abstract DmtEditText gW();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/BaseModifyMobileFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseModifyMobileFragment";
    }

    public abstract View hW();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onBackPressed() {
        return false;
    }

    public final ModifyMobileStep ZV() {
        return (ModifyMobileStep) this.L.getValue();
    }

    public final String aW() {
        return (String) this.U.getValue();
    }

    public final Integer cW() {
        return (Integer) this.R.getValue();
    }

    public final boolean dW() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    public final boolean eW() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    public final boolean fW() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        KeyboardUtils.dismissKeyboard(gW());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View viewHW;
        super.onResume();
        if (C0V8G.LIZ(this) && (viewHW = hW()) != null) {
            TimonTransmit.android_view_View_postDelayed(viewHW, new Runnable() { // from class: X.0V4U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditTextGW;
                    if (this.a.MV() && (dmtEditTextGW = this.a.gW()) != null) {
                        dmtEditTextGW.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(dmtEditTextGW);
                    }
                }
            }, 500L);
        }
    }

    public static String YV(PhoneNumberUtil.PhoneNumber phoneNumber) {
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        return strLIZIZ;
    }

    public final void jW(Function0<Unit> function0) {
        String string;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("keep_dialog_msg");
            } else {
                string = null;
            }
            NonMainlandDialog nonMainlandDialog = new NonMainlandDialog(activity);
            ACListenerS12S0400000_19 aCListenerS12S0400000_19 = new ACListenerS12S0400000_19(nonMainlandDialog, this, activity, function0, 0);
            nonMainlandDialog.setContentText(string);
            nonMainlandDialog.setLeftButton(getString(R.string.__res_0x7f116354), aCListenerS12S0400000_19);
            nonMainlandDialog.setRightButton(getString(R.string.__res_0x7f116353), new ACListenerS40S0100000_2(nonMainlandDialog, 1263));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nonMainlandDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void notifyResult(Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putInt("flow_step", i);
        bundle.putInt("current_modify_step", ZV().getValue());
        super.notifyResult(bundle, i);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveDataLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setClickable(true);
        view.setFocusable(true);
        View viewHW = hW();
        if (viewHW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHW, new ACListenerS40S0100000_2(this, 1262));
        }
        if (this.W == null && (activity = getActivity()) != null) {
            if (((Boolean) this.f8394O.getValue()).booleanValue()) {
                mediatorLiveDataLIZ = C795810V3o.LIZIZ(activity);
            } else {
                mediatorLiveDataLIZ = C795810V3o.LIZ(activity);
            }
            this.W = mediatorLiveDataLIZ;
        }
    }
}
