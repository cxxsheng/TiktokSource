package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.AbstractC1315510kEE;
import X.C020P;
import X.C0V36;
import X.C1315200kDj;
import X.C1315250kDo;
import X.C818910Vxe;
import X.C837190Wm2;
import X.C837200Wm3;
import X.C858660XfZ;
import X.InterfaceC1315890kEq;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingResp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.entity.MinorSettingData;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSettingNew;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class TimeLockConfirmFragmentV2 extends AbstractC1315510kEE {
    public ViewGroup h;
    public ViewGroup j;
    public String k;

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockConfirmFragmentV2";
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockConfirmFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC1314610kCm
    public final int vV() {
        return R.string.__res_0x7f118b76;
    }

    public final Map<String, String> EV() {
        String str;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (this.d) {
            renamedArrayMap.put("enter_method", "edit");
        } else {
            renamedArrayMap.put("enter_method", "no_password");
        }
        if (BV() == 1) {
            renamedArrayMap.put("type", "teen_mode");
        } else if (BV() == 0) {
            renamedArrayMap.put("type", "time_lock");
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if ("teen_mode_setting".equals(str)) {
            renamedArrayMap.put("teen_mode_method", "navigation_panel");
            return renamedArrayMap;
        }
        if ("teen_mode_alert".equals(str)) {
            renamedArrayMap.put("teen_mode_method", "alert");
            return renamedArrayMap;
        }
        if ("teen_mode_message_tab".equals(str)) {
            renamedArrayMap.put("teen_mode_method", str);
            return renamedArrayMap;
        }
        renamedArrayMap.put("teen_mode_method", "fast_entrance");
        return renamedArrayMap;
    }

    @Override // X.AbstractC1315510kEE, X.InterfaceC1313670kBG
    public final void onSuccess() {
        super.onSuccess();
        if (CV()) {
            C020P.LIZ("TimeLockConfirmFragmentV2 onSuccess");
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZJ(new C858660XfZ(TokenEnum.SET_PROTECTION_PASSWORD_SUCCESS).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }, new InterfaceC1315890kEq() { // from class: X.0kEI
                @Override // X.InterfaceC1315890kEq
                public final void onFinished() {
                    ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                    if (!ComplianceManager.LJIILIIL()) {
                        C020P.LIZ("TimeLockConfirmFragmentV2 onSuccess onFinished");
                        if (TeenageEERefactorExp.LIZIZ()) {
                            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
                            TeenageModeManagerNew.LJIIJJI(this.LIZ.getActivity(), new C858660XfZ(TokenEnum.CONFIRM_PROTECTION_PASSWORD_SUCCESS_FROM_U14_GROW).LIZJ(), this.LIZ.BV(), this.LIZ.d);
                            return;
                        } else {
                            TeenageModeManager.LIZ.LJIIJJI(this.LIZ.getActivity(), new C858660XfZ(TokenEnum.CONFIRM_PROTECTION_PASSWORD_SUCCESS_FROM_U14_GROW).LIZJ(), this.LIZ.BV(), this.LIZ.d);
                            return;
                        }
                    }
                    DmtToast.makeNeutralToast(this.LIZ.getContext(), "退出U14失败");
                }
            });
        } else {
            C020P.LIZ("TimeLockConfirmFragmentV2 onSuccess else");
            if (TeenageEERefactorExp.LIZIZ()) {
                TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
                TeenageModeManagerNew.LJIIJJI(getActivity(), new C858660XfZ(TokenEnum.SET_PROTECTION_PASSWORD_SUCCESS_AND_PROCESS_SETTING_STATUS).LIZJ(), BV(), this.d);
            } else {
                TeenageModeManager.LIZ.LJIIJJI(getActivity(), new C858660XfZ(TokenEnum.SET_PROTECTION_PASSWORD_SUCCESS_AND_PROCESS_SETTING_STATUS).LIZJ(), BV(), this.d);
            }
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        Map<String, String> mapEV = EV();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapEV.put("is_success", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_password_confirm", mapEV, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2", "mobSubmitPassword", "(Z)V", "0");
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String password) throws NumberFormatException {
        boolean zLJII;
        int iLJ;
        uV();
        TeenageModeSettingNew teenageModeSettingNewCopy = null;
        if (!this.k.equals(password)) {
            CrashlyticsWrapper.log("TimeLockConfirmFragmentV2", "set password is not equal confirm password");
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f118b75).show();
            this.c.setText((CharSequence) null);
            xV(false);
            return;
        }
        xV(true);
        wV(this.c);
        boolean z = this.d;
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJII = TeenageModeManagerNew.LJII();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJII = TeenageModeManager.LJII();
        }
        if (zLJII && this.f != null && getActivity() != null) {
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            if (z) {
                BV();
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullParameter(password, "password");
                Intrinsics.checkNotNullParameter(activity, "activity");
                String strLIZ = C1315200kDj.LIZ(password);
                MinorSettingData minorSettingData = new MinorSettingData();
                minorSettingData.setEventType(3);
                minorSettingData.setEventValue(strLIZ);
                minorSettingData.setPassword(C1315200kDj.LIZ(C1315200kDj.LIZ));
                final String json = GsonProtectorUtils.toJson(new Gson(), CollectionsKt__CollectionsJVMKt.listOf(minorSettingData));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                final TeenagerModePresenter teenagerModePresenter = this.f;
                teenagerModePresenter.getClass();
                String str = teenagerModePresenter.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setMinorSettings:");
                sb.append(json);
                C0V36.LIZ(str, StringBuilderCache.release(sb));
                teenagerModePresenter.LIZIZ.setMinorSettings(json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MinorSettingResp>() { // from class: X.0kDZ
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(MinorSettingResp t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C0V36.LIZ(teenagerModePresenter.LIZ, "setMinorSettings success");
                        InterfaceC1313670kBG interfaceC1313670kBG = teenagerModePresenter.LIZJ;
                        if (interfaceC1313670kBG != null) {
                            interfaceC1313670kBG.onSuccess();
                        }
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("type", "/aweme/v1/minor/user/set/settings/");
                        eventJsonBuilderNewBuilder.addValuePair("param", json);
                        eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 0);
                        C1271630j5S.monitorCommonLog("compliance_api_status", "", eventJsonBuilderNewBuilder.build());
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        int errorCode;
                        String imprId;
                        String errorMsg;
                        Intrinsics.checkNotNullParameter(e, "e");
                        String str2 = teenagerModePresenter.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setMinorSettings error:");
                        sb2.append(e.getMessage());
                        C0V36.LIZ(str2, StringBuilderCache.release(sb2));
                        boolean z2 = e instanceof ApiServerException;
                        if (z2) {
                            ApiServerException apiServerException = (ApiServerException) e;
                            if (TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                                errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11891f);
                            } else {
                                errorMsg = apiServerException.getErrorMsg();
                            }
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
                        } else {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11891f).show();
                        }
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("type", "/aweme/v1/minor/user/set/settings/");
                        if (z2) {
                            errorCode = ((ApiException) e).getErrorCode();
                        } else {
                            errorCode = -1;
                        }
                        eventJsonBuilderNewBuilder.addValuePair(PushMessageHelper.ERROR_MESSAGE, Integer.valueOf(errorCode));
                        eventJsonBuilderNewBuilder.addValuePair("param", json);
                        eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 1);
                        if (!z2) {
                            imprId = "";
                        } else {
                            Object rawResponse = ((ApiServerException) e).getRawResponse();
                            Intrinsics.checkNotNull(rawResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingResp");
                            LogPbBean logPb = ((MinorSettingResp) rawResponse).getLogPb();
                            if (logPb != null) {
                                imprId = logPb.getImprId();
                            } else {
                                imprId = null;
                            }
                        }
                        eventJsonBuilderNewBuilder.addValuePair("tns_logId", imprId);
                        C1271630j5S.monitorCommonLog("compliance_api_status", "", eventJsonBuilderNewBuilder.build());
                        InterfaceC1313670kBG interfaceC1313670kBG = teenagerModePresenter.LIZJ;
                        if (interfaceC1313670kBG != null) {
                            interfaceC1313670kBG.onFailed();
                        }
                    }
                });
                return;
            }
            if (CV()) {
                this.f.LIZIZ(password, 1, 1, null);
                return;
            }
            if (TeenageEERefactorExp.LIZIZ()) {
                TeenageModeManagerNew teenageModeManagerNew2 = TeenageModeManagerNew.LIZ;
                iLJ = TeenageModeManagerNew.LJ(getActivity());
            } else {
                TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
                FragmentActivity activity2 = getActivity();
                teenageModeManager.getClass();
                iLJ = TeenageModeManager.LJ(activity2);
            }
            if (BV() != 0) {
                iLJ = 1;
            }
            this.f.LIZIZ(password, BV(), iLJ, null);
            return;
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew3 = TeenageModeManagerNew.LIZ;
            TeenageModeManagerNew.LJIIJ = C1315200kDj.LIZ(password);
        } else {
            TeenageModeManager teenageModeManager2 = TeenageModeManager.LIZ;
            String strLIZ2 = C1315200kDj.LIZ(password);
            teenageModeManager2.getClass();
            TeenageModeManager.LJIIL = strLIZ2;
        }
        FragmentActivity activity3 = getActivity();
        int iBV = BV();
        CrashlyticsWrapper.log("TimeLockHelper", "processOpenLocal " + iBV);
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew4 = TeenageModeManagerNew.LIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            TeenageModeManager.LJI = false;
        }
        if (iBV == 0) {
            DmtToast.makeNeutralToast(activity3, R.string.__res_0x7f118b7a).show();
            C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(activity3).get(C837190Wm2.class)).a.getValue();
            if (value != null && value.LIZ != 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", C1315250kDo.LIZ);
                eventMapBuilderNewBuilder.appendParam("set_time", value.LIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "processOpenLocal", "(Landroidx/fragment/app/FragmentActivity;I)V", ProfileManager.VERSION);
                C1315250kDo.LJIIZILJ(iBV, activity3);
                return;
            }
            throw new RuntimeException("@dongzesong");
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew5 = TeenageModeManagerNew.LIZ;
            C0V36.LIZ("TeenageModeManagerNew", "processOpenTeenModeLocal");
            TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
            if (teenageModeSettingNew != null) {
                teenageModeSettingNew.screenTime();
            }
            if (!TimeLockRuler.isTimeLockOn() && !C818910Vxe.LIZ.LJI().getCache().booleanValue() && TeenageModeManagerNew.LIZIZ != null) {
                TeenModeSpHelper.LIZIZ(1);
                TeenageModeSettingNew teenageModeSettingNew2 = TeenageModeManagerNew.LIZIZ;
                if (teenageModeSettingNew2 != null) {
                    teenageModeSettingNewCopy = teenageModeSettingNew2.copy(true, 2, teenageModeSettingNew2.minorModeType, 40);
                }
                TeenageModeManagerNew.LJIJ(teenageModeSettingNewCopy);
            }
            TeenageModeManagerNew.LIZIZ(TeenageModeManagerNew.LIZIZ);
            TeenageModeManagerNew.LJIIZILJ();
            return;
        }
        C1315250kDo.LJIIJJI();
    }

    @Override // X.AbstractC1315510kEE, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        this.k = getArguments().getString("password");
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0cv_res_0x7f0aabd6);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.g = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if (str.equals("teen_mode_alert")) {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            if (ComplianceManager.LJIIZILJ()) {
                C1315250kDo.LJFF(view);
            }
        }
        CrashlyticsWrapper.log("TimeLockConfirmFragmentV2", "confirm password page show ");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_password_confirm_page_show", EV(), "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockConfirmFragmentV2", "mobPageShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a63, viewGroup, false);
    }
}
