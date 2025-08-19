package com.ss.android.ugc.aweme.profile.guide;

import X.C1019090cW8;
import X.C802210VSe;
import X.InterfaceC802200VSd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS55S0100000_18;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ProfileGuideTtAvatarSyncDialogFragment extends ProfileGuideBottomSheetDialogFragment implements InterfaceC802200VSd {
    public static final C1019090cW8 Companion = new C1019090cW8();
    public CheckBox avatarCheckBox;
    public final int peekHeight = -2;
    public final String eventName = "guide_tt_avatar";

    @JvmStatic
    public static final boolean hasShown() {
        Companion.getClass();
        return C1019090cW8.LIZIZ();
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager) {
        Companion.getClass();
        C1019090cW8.LIZJ(fragmentManager);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideTtAvatarSyncDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideTtAvatarSyncDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void setPeekHeight() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getEventName() {
        return this.eventName;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    @JvmStatic
    public static final ProfileGuideTtAvatarSyncDialogFragment newInstance() {
        Companion.getClass();
        return new ProfileGuideTtAvatarSyncDialogFragment();
    }

    @Override // X.InterfaceC802200VSd
    public void onFailure(C802210VSe c802210VSe) {
        dismiss();
    }

    @Override // X.InterfaceC802200VSd
    public void onSuccess(C802210VSe c802210VSe) {
        boolean z;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (c802210VSe != null) {
            z = c802210VSe.LIZ;
        } else {
            z = false;
        }
        iAccountUserServiceUserService.updateTTAvatarSyncState(z);
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zr3), new ACListenerS40S0100000_2(this, 3483));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_sync_check);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.avatarCheckBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zr1), new ACListenerS55S0100000_18(this, 5));
        CheckBox checkBox = this.avatarCheckBox;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarCheckBox");
            checkBox = null;
        }
        checkBox.setEnabled(false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a66, viewGroup, false);
    }
}
