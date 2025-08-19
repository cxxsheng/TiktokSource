package com.ss.android.ugc.aweme.profile.ui;

import X.C1507905oY;
import X.InterfaceC1508305oc;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS485S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EnterpriseSupplementaryFragment extends ProfileEditInputFragment {
    public static final C1507905oY Companion = new C1507905oY();
    public Function0<Unit> callback;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 367));
    public final Lazy scene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 365));
    public final Lazy maxImageCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 364));
    public final Lazy shouldFinishActivity$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 366));
    public final Function0<Unit> finishActivityBlock = new ALambdaS833S0100000_2(this, 363);

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/EnterpriseSupplementaryFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EnterpriseSupplementaryFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_ui_EnterpriseSupplementaryFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final int getMaxImageCount() {
        return ((Number) this.maxImageCount$delegate.getValue()).intValue();
    }

    public final int getScene() {
        return ((Number) this.scene$delegate.getValue()).intValue();
    }

    public final Boolean getShouldFinishActivity() {
        return (Boolean) this.shouldFinishActivity$delegate.getValue();
    }

    public final EnterpriseSupplementaryViewModel getViewModel() {
        return (EnterpriseSupplementaryViewModel) this.viewModel$delegate.getValue();
    }

    public final void submitAuditInfo() {
        NicknameSupplementaryView nicknameSupplementaryView = (NicknameSupplementaryView) _$_findCachedViewById(R.id.mx4);
        if (nicknameSupplementaryView != null && nicknameSupplementaryView.getImageCount() > 0) {
            nicknameSupplementaryView.LIZJ(new InterfaceC1508305oc() { // from class: X.05oZ
                @Override // X.InterfaceC1508305oc
                public final void LIZ(List<String> list) {
                    EnterpriseSupplementaryViewModel viewModel = this.LIZ.getViewModel();
                    int scene = this.LIZ.getScene();
                    AObjectS485S0100000_2 aObjectS485S0100000_2 = new AObjectS485S0100000_2(this.LIZ, 22);
                    viewModel.getClass();
                    EnterpriseSupplementaryViewModel.Zk1(scene, list, aObjectS485S0100000_2);
                }
            }, Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a31);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04mY
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4 && keyEvent.getAction() == 0) {
                    this.a.dismissAllowingStateLoss();
                    if (Intrinsics.areEqual(this.a.getShouldFinishActivity(), Boolean.TRUE)) {
                        this.a.finishActivityBlock.invoke();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._19e_res_0x7f0ab751);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (buttonTitleBar != null) {
            buttonTitleBar.setTitle(getString(R.string.__res_0x7f112bfe));
            ImageView startBtn = buttonTitleBar.getStartBtn();
            if (startBtn != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, new ACListenerS40S0100000_2(this, 3541));
            }
            DmtTextView endBtn = buttonTitleBar.getEndBtn();
            if (endBtn != null) {
                endBtn.setVisibility(8);
            }
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.chn);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 3542));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.chp);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 3543));
        }
        NicknameSupplementaryView nicknameSupplementaryView = (NicknameSupplementaryView) _$_findCachedViewById(R.id.mx4);
        if (nicknameSupplementaryView != null) {
            nicknameSupplementaryView.setMaxImageCount(getMaxImageCount());
        }
        getViewModel().Yk1(getScene()).observe(this, new AObjectS142S0100000_2(this, 96));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac2, viewGroup, false);
    }

    public void com_ss_android_ugc_aweme_profile_ui_EnterpriseSupplementaryFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        NicknameSupplementaryView nicknameSupplementaryView;
        super.onActivityResult(i, i2, intent);
        if (i == 10014 && (nicknameSupplementaryView = (NicknameSupplementaryView) _$_findCachedViewById(R.id.mx4)) != null) {
            nicknameSupplementaryView.LIZIZ(i, i2, intent);
        }
    }
}
