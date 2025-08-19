package com.ss.android.ugc.aweme.compliance.common.serviceimpl;

import X.C020P;
import X.C1294960jh5;
import X.C1315910kEs;
import X.C2126908Eu;
import X.C819790Vz4;
import X.C858660XfZ;
import X.InterfaceC1315830kEk;
import X.InterfaceC1315840kEl;
import X.InterfaceC1315890kEq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.Certification;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ComplianceSettingsServiceImpl implements IComplianceSettingsService {
    public static volatile ComplianceSettingsServiceImpl LIZ;

    public static ComplianceSettingsServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (ComplianceSettingsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ComplianceSettingsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LJII() {
        C2126908Eu.LIZ("tfe-CombineComplianceRequest");
    }

    public static IComplianceSettingsService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IComplianceSettingsService.class, false);
        if (serviceFromMap != null) {
            return (IComplianceSettingsService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final boolean isVerified() {
        Certification certification;
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (certification = complianceSettingLIZ.getCertification()) != null && certification.isVerified()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C020P.LIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LJFF(ComplianceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        C020P.LIZ("ComplianceSettingsServiceImpl cacheAndProcessComplianceSetting");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LJIILJJIL(setting);
        ComplianceManager.LIZJ.getClass();
        C819790Vz4.LIZLLL(setting);
        C020P.LIZ("ComplianceManager cacheAndProcessComplianceSetting");
        ComplianceServiceProvider.teenModeService().processComplianceSettings(new C858660XfZ(TokenEnum.CACHE_AND_PROCESS_COMPLIANCE_SETTINGS).LIZJ(), setting);
        EventBusWrapper.postSticky(new C1294960jh5());
        ComplianceManager.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LJ(C1315910kEs token, BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceSettingsServiceImpl getComplianceSetting");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZ(token, provider);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LIZLLL(C1315910kEs token, BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceSettingsServiceImpl reGetComplianceSetting");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ.getClass();
        C819790Vz4.LIZLLL(null);
        ComplianceManager.LIZLLL.LIZ(null);
        C020P.LIZ("ComplianceManager reGetComplianceSetting");
        ComplianceManager.LIZJ(token, provider, null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LIZIZ(C1315910kEs token, BDNetworkTagContextProviderAdapter provider, InterfaceC1315890kEq interfaceC1315890kEq) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceSettingsServiceImpl getComplianceSettingWithCallback");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ(token, provider, interfaceC1315890kEq);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LIZ(final C1315910kEs token, BDNetworkTagContextProviderAdapter provider, final InterfaceC1315840kEl interfaceC1315840kEl) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceSettingsServiceImpl getComplianceSetting with response callback.");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        C020P.LIZ("ComplianceManager getComplianceSetting with response callback.");
        ComplianceManager.LIZIZ.LIZIZ(token, provider, new InterfaceC1315830kEk() { // from class: X.0kEf
            @Override // X.InterfaceC1315830kEk
            public final void onError() {
                C020P.LIZ("ComplianceManager getComplianceSetting with response callback, onError.");
                InterfaceC1315840kEl interfaceC1315840kEl2 = interfaceC1315840kEl;
                if (interfaceC1315840kEl2 != null) {
                    interfaceC1315840kEl2.onFailed();
                }
            }

            @Override // X.InterfaceC1315830kEk
            public final void LIZ(ComplianceSetting setting) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                ComplianceManager.LJIILJJIL(setting);
                if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                    C020P.LIZ("ComplianceManager getComplianceSetting with response callback, onSuccess.");
                    ComplianceServiceProvider.teenModeService().processComplianceSettings(token, setting);
                }
                InterfaceC1315840kEl interfaceC1315840kEl2 = interfaceC1315840kEl;
                if (interfaceC1315840kEl2 != null) {
                    interfaceC1315840kEl2.LIZ(setting);
                }
                ComplianceManager.LJIJ();
            }
        }, false, false);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService
    public final void LJI(String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/compliance/settings", false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ComplianceSettingsServiceImpl pathComplianceSettingsLogFromFetchJSB enterFrom=");
            sb.append(enterFrom);
            sb.append(" url=");
            sb.append(str);
            sb.append(" params=");
            sb.append(str2);
            C020P.LIZ(StringBuilderCache.release(sb));
        }
    }
}
