package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.AbstractC1313640kBD;
import X.C1315030kDS;
import X.C1315250kDo;
import X.C817460VvJ;
import X.C818910Vxe;
import X.C819790Vz4;
import Y.ACallableS15S1300000_28;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class AntiAddictionTipFragment extends AbstractC1313640kBD {
    public final String g = "teen_mode_old_curfew";

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/AntiAddictionTipFragment";
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AntiAddictionTipFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC1313640kBD, X.InterfaceC1313670kBG
    public final void onFailed() {
        super.onFailed();
        xV(false);
    }

    @Override // X.AbstractC1313640kBD, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (C1315250kDo.LIZJ) {
            C1315250kDo.LIZJ = false;
        }
    }

    @Override // X.AbstractC1313640kBD
    public final void CV() {
        xV(true);
        wV(this.c);
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b96).show();
        C818910Vxe.LIZ.LJFF().LIZLLL(Boolean.TRUE, false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseAntiAddictionEvent(C1315030kDS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        wV(this.c);
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        uV();
        Lazy lazy = TeenageEERefactorExp.LIZ;
        boolean zBooleanValue = ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(235), AFLambdaS326S0000000_28.get$arr$(236))).booleanValue();
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD) {
            if (str != null && str.length() != 0) {
                final HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, this.g);
                Futures.LIZ(ParentalPlatformApi.LJ(str), new FutureCallback<BaseResponse>() { // from class: X.0kDQ
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Task.call(new ACallableS15S1300000_28(this.LIZ, "/aweme/v1/guardian/platform/verify/password/", t2, map, 0), Task.UI_THREAD_EXECUTOR);
                    }

                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onSuccess(BaseResponse baseResponse) {
                        Task.call(new ACallableS15S1300000_28(this.LIZ, "/aweme/v1/guardian/platform/verify/password/", baseResponse, map, 1), Task.UI_THREAD_EXECUTOR);
                    }
                });
                return;
            }
            return;
        }
        if (zBooleanValue) {
            BV(null, str, this.g);
        } else if (TeenModeSpHelper.LIZ().getBoolean("did_has_passport", false)) {
            BV(null, str, this.g);
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b8de).show();
            onFailed();
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str = "android_fallback";
        } else {
            str = "";
        }
        linkedHashMap.put("target", "unlock_night");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_success", str2);
        linkedHashMap.put("teen_special_version", str);
        linkedHashMap.put("is_teen_mode", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", linkedHashMap, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.AntiAddictionTipFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.AntiAddictionTipFragment", "mobSubmitPassword", "(Z)V", "0");
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gcp)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        C1315250kDo.LIZLLL(view, "teen_mode", true, true, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str = "android_fallback";
        } else {
            str = "";
        }
        linkedHashMap.put("target", "unlock_night");
        linkedHashMap.put("is_teen_mode", ProfileManager.VERSION);
        linkedHashMap.put("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password_page_show", linkedHashMap, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.AntiAddictionTipFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.AntiAddictionTipFragment", "mobPageShow", "()V", "0");
        C817460VvJ.LIZJ(0);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a58, viewGroup, false);
    }
}
