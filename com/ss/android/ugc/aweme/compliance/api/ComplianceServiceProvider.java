package com.ss.android.ugc.aweme.compliance.api;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.AntiAddictionServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.ComplianceBusinessServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService;
import com.ss.android.ugc.aweme.compliance.api.services.network.NetWorkControlServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.ParentalPlatformServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.report.IReportService;
import com.ss.android.ugc.aweme.compliance.api.services.report.ReportServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.settings.ComplianceSettingsServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.report.serviceimpl.ReportServiceImpl;
import com.ss.android.ugc.aweme.compliance.common.serviceimpl.ComplianceSettingsServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.NetWorkControlServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ParentalPlatformServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;

/* loaded from: classes22.dex */
public final class ComplianceServiceProvider {
    public static IAntiAddictionService mAntiAddictionService;
    public static IComplianceBusinessService mComplianceBusinessService;
    public static IComplianceSettingsService mComplianceSettingsService;
    public static INetWorkControlService mNetWorkControlService;
    public static IParentalPlatformService mParentalService;
    public static IReportService mReportService;
    public static ITeenModeService mTeenModeService;

    public static IAntiAddictionService antiAddictionService() {
        IAntiAddictionService iAntiAddictionService = mAntiAddictionService;
        if (iAntiAddictionService != null) {
            return iAntiAddictionService;
        }
        IAntiAddictionService iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ();
        mAntiAddictionService = iAntiAddictionServiceLIZIZ;
        if (iAntiAddictionServiceLIZIZ == null) {
            mAntiAddictionService = new AntiAddictionServiceEmptyImpl();
        }
        return mAntiAddictionService;
    }

    public static IComplianceBusinessService businessService() {
        IComplianceBusinessService iComplianceBusinessService = mComplianceBusinessService;
        if (iComplianceBusinessService != null) {
            return iComplianceBusinessService;
        }
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        mComplianceBusinessService = iComplianceBusinessServiceLIZ;
        if (iComplianceBusinessServiceLIZ == null) {
            mComplianceBusinessService = new ComplianceBusinessServiceEmptyImpl();
        }
        return mComplianceBusinessService;
    }

    public static IParentalPlatformService parentalService() {
        IParentalPlatformService iParentalPlatformService = mParentalService;
        if (iParentalPlatformService != null) {
            return iParentalPlatformService;
        }
        IParentalPlatformService iParentalPlatformServiceLIZ = ParentalPlatformServiceImpl.LIZ();
        mParentalService = iParentalPlatformServiceLIZ;
        if (iParentalPlatformServiceLIZ == null) {
            mParentalService = new ParentalPlatformServiceEmptyImpl();
        }
        return mParentalService;
    }

    public static IComplianceSettingsService settingsService() {
        IComplianceSettingsService iComplianceSettingsService = mComplianceSettingsService;
        if (iComplianceSettingsService != null) {
            return iComplianceSettingsService;
        }
        IComplianceSettingsService iComplianceSettingsServiceLJIIIIZZ = ComplianceSettingsServiceImpl.LJIIIIZZ();
        mComplianceSettingsService = iComplianceSettingsServiceLJIIIIZZ;
        if (iComplianceSettingsServiceLJIIIIZZ == null) {
            mComplianceSettingsService = new ComplianceSettingsServiceEmptyImpl();
        }
        return mComplianceSettingsService;
    }

    public static ITeenModeService teenModeService() {
        ITeenModeService iTeenModeService = mTeenModeService;
        if (iTeenModeService != null) {
            return iTeenModeService;
        }
        ITeenModeService iTeenModeServiceLIZ = TeenModeServiceImpl.LIZ();
        mTeenModeService = iTeenModeServiceLIZ;
        if (iTeenModeServiceLIZ == null) {
            mTeenModeService = new TeenModeServiceEmptyImpl();
        }
        return mTeenModeService;
    }

    public static INetWorkControlService netWorkControlService() {
        INetWorkControlService iNetWorkControlServiceLJ;
        INetWorkControlService iNetWorkControlService = mNetWorkControlService;
        if (iNetWorkControlService != null) {
            return iNetWorkControlService;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetWorkControlService.class, false);
        if (serviceFromMap != null) {
            iNetWorkControlServiceLJ = (INetWorkControlService) serviceFromMap;
        } else {
            iNetWorkControlServiceLJ = NetWorkControlServiceImpl.LJ();
        }
        mNetWorkControlService = iNetWorkControlServiceLJ;
        if (iNetWorkControlServiceLJ == null) {
            mNetWorkControlService = new NetWorkControlServiceEmptyImpl();
        }
        return mNetWorkControlService;
    }

    public static IReportService reportService() {
        IReportService iReportServiceLIZ;
        IReportService iReportService = mReportService;
        if (iReportService != null) {
            return iReportService;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IReportService.class, false);
        if (serviceFromMap != null) {
            iReportServiceLIZ = (IReportService) serviceFromMap;
        } else {
            iReportServiceLIZ = ReportServiceImpl.LIZ();
        }
        mReportService = iReportServiceLIZ;
        if (iReportServiceLIZ == null) {
            mReportService = new ReportServiceEmptyImpl();
        }
        return mReportService;
    }
}
