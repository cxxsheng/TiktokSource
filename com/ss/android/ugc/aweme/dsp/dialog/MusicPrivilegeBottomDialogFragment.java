package com.ss.android.ugc.aweme.dsp.dialog;

import X.C0G80;
import X.C0W5M;
import X.C21289618Db;
import X.C2244551CmQ;
import X.InterfaceC21289518Da;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS181S0100000_44;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MusicPrivilegeBottomDialogFragment extends BottomSheetDialogFragment implements C0W5M, SceneInterface {
    public static final C21289618Db Companion = new Object() { // from class: X.18Db
    };
    public View mCheckPrivilegeFriend;
    public View mCheckPrivilegePrivate;
    public View mCheckPrivilegePublic;
    public View mItemPrivilegeFriend;
    public View mItemPrivilegePrivate;
    public View mItemPrivilegePublic;
    public InterfaceC21289518Da mOnItemClickListener;
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 276));
    public int mDefaultCheckedId = -1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/dialog/MusicPrivilegeBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicPrivilegeBottomDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    @Override // X.C0W5M
    public void onFailed(Exception exc) {
    }

    public final void setOnItemClickListener(InterfaceC21289518Da listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    private final MusicPrivilegeViewModel getMViewModel() {
        return (MusicPrivilegeViewModel) this.mViewModel$delegate.getValue();
    }

    private final void observeLiveData() {
        getMViewModel().d.observe(this, new AObjectS181S0100000_44(this, 185));
    }

    public final void refreshUserSettings() {
        C2244551CmQ<C0G80<PushSettings>, C0W5M> c2244551CmQProvidePushSettingFetchPresenter = SettingServiceImpl.LIZ().providePushSettingFetchPresenter();
        c2244551CmQProvidePushSettingFetchPresenter.LJJ(this);
        c2244551CmQProvidePushSettingFetchPresenter.sendRequest(new Object[0]);
    }

    @Override // X.C0W5M
    public void onSuccess(PushSettings pushSettings) {
        getMViewModel().Yk1();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0b92, (ViewGroup) null);
        dialogOnCreateDialog.setContentView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        bindView(viewInflate);
        MusicPrivilegeViewModel mViewModel = getMViewModel();
        mViewModel.getClass();
        C2244551CmQ<C0G80<PushSettings>, C0W5M> c2244551CmQProvidePushSettingFetchPresenter = SettingServiceImpl.LIZ().providePushSettingFetchPresenter();
        c2244551CmQProvidePushSettingFetchPresenter.LJJ(mViewModel);
        c2244551CmQProvidePushSettingFetchPresenter.sendRequest(new Object[0]);
        return dialogOnCreateDialog;
    }

    public final void handleClick(View view) {
        int iIntValue;
        String str;
        Integer num;
        Object tag = view.getTag();
        if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        int i = this.mDefaultCheckedId;
        String str2 = "public";
        if (i == 0) {
            str = "private";
        } else if (i == 1) {
            str = "friend";
        } else if (i == 2) {
            str = "public";
        } else {
            str = "error: " + i;
        }
        if (iIntValue == 0) {
            str2 = "private";
        } else if (iIntValue == 1) {
            str2 = "friend";
        } else if (iIntValue != 2) {
            str2 = "error: " + iIntValue;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "my_music");
        eventMapBuilder.appendParam("from_status", str);
        eventMapBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_authorization", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logChangeAuthorization", "(IIZ)V", "0");
        checkItem(view.getId());
        dismiss();
    }

    private final void bindView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pmn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mItemPrivilegePublic = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pml);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mItemPrivilegeFriend = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pmm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mItemPrivilegePrivate = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view2 = this.mItemPrivilegePublic;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePublic");
            view2 = null;
        }
        view2.setTag(2);
        View view4 = this.mItemPrivilegeFriend;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegeFriend");
            view4 = null;
        }
        view4.setTag(1);
        View view5 = this.mItemPrivilegePrivate;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePrivate");
            view5 = null;
        }
        view5.setTag(0);
        View view6 = this.mItemPrivilegePublic;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePublic");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.mqk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mCheckPrivilegePublic = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view7 = this.mItemPrivilegeFriend;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegeFriend");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mCheckPrivilegeFriend = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view8 = this.mItemPrivilegePrivate;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePrivate");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.mqj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mCheckPrivilegePrivate = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(this, 1919));
        }
        observeLiveData();
        getMViewModel().Yk1();
        View view9 = this.mItemPrivilegePublic;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePublic");
            view9 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS40S0100000_2(this, 1920));
        View view10 = this.mItemPrivilegeFriend;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegeFriend");
            view10 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view10, new ACListenerS40S0100000_2(this, 1921));
        View view11 = this.mItemPrivilegePrivate;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemPrivilegePrivate");
        } else {
            view3 = view11;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 1922));
    }

    public final void checkItem(int i) {
        View view = null;
        if (i == R.id.pmn) {
            View view2 = this.mCheckPrivilegePublic;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePublic");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.mCheckPrivilegeFriend;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegeFriend");
                view3 = null;
            }
            view3.setVisibility(4);
            View view4 = this.mCheckPrivilegePrivate;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePrivate");
            } else {
                view = view4;
            }
            view.setVisibility(4);
            return;
        }
        if (i == R.id.pml) {
            View view5 = this.mCheckPrivilegePublic;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePublic");
                view5 = null;
            }
            view5.setVisibility(4);
            View view6 = this.mCheckPrivilegeFriend;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegeFriend");
                view6 = null;
            }
            view6.setVisibility(0);
            View view7 = this.mCheckPrivilegePrivate;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePrivate");
            } else {
                view = view7;
            }
            view.setVisibility(4);
            return;
        }
        if (i != R.id.pmm) {
            return;
        }
        View view8 = this.mCheckPrivilegePublic;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePublic");
            view8 = null;
        }
        view8.setVisibility(4);
        View view9 = this.mCheckPrivilegeFriend;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegeFriend");
            view9 = null;
        }
        view9.setVisibility(4);
        View view10 = this.mCheckPrivilegePrivate;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCheckPrivilegePrivate");
        } else {
            view = view10;
        }
        view.setVisibility(0);
    }
}
