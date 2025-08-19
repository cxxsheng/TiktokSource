package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import O.O;
import X.AnonymousClass0504;
import X.C012W;
import X.C01QW;
import X.C020P;
import X.C1311910k8Q;
import X.C1313710kBK;
import X.C1314760kD1;
import X.C1315200kDj;
import X.C1315250kDo;
import X.C1315700kEX;
import X.C1315710kEY;
import X.C1315730kEa;
import X.C1315820kEj;
import X.C1315910kEs;
import X.C1315920kEt;
import X.C1316050kF6;
import X.C1316200kFL;
import X.C818910Vxe;
import X.C819790Vz4;
import X.C828960WXb;
import X.C958810awu;
import X.C962720b3D;
import X.InterfaceC1277160jEN;
import X.InterfaceC1315350kDy;
import X.InterfaceC851030XJy;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenCommonSettings;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedDataExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedMobExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenEpisodeExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.PrivacyData;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.PrivacyResp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.task.ComplianceSettingNetworkObserveManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.ProfileGuideVerifyDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.QuickTeenSwitchDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.U14TeenDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.ShowTeenDialogInflate;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeQuickEntranceSwitchHelper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager;
import com.ss.android.ugc.aweme.compliance.protection.timelock.OsTimeLockRouter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.Certification;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ContentStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.RecommendRoleConfig;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenRecommend;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.WindowVisualStyleType;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Calendar;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS65S0010000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenModeServiceImpl implements ITeenModeService {
    public static volatile TeenModeServiceImpl LIZIZ;
    public final String LIZ = "TeenModeServiceImpl";

    public static TeenModeServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TeenModeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TeenModeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final Class<?> getTeenFamiliarFragmentClzForMPF() {
        return C828960WXb.class;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final Class<? extends Activity> getTeenagerSettingsClass() {
        return TeenagerSettingsActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final String getTimeLockEnterForm() {
        return C1315250kDo.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean hasLogTeenLaunch() {
        return C1315250kDo.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isRestartToTeenMode() {
        return C1315250kDo.LJ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final Class<? extends LegoInflate> provideTeenDialogInflateClass() {
        return ShowTeenDialogInflate.class;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void restartApp() {
        C1315250kDo.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final int getContentFilterFlag() {
        return TimeLockRuler.getContentFilterFlag();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final String getContentFilterFlagText() {
        return TimeLockRuler.getContentFilterFlagText();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean getLastContentFilterState() {
        return TimeLockRuler.getLastContentFilterState();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final long getServerTime() {
        return C1315250kDo.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final Object getTeenAlbumHybridExConfig() {
        return new InterfaceC851030XJy() { // from class: X.0kEZ
            @Override // X.InterfaceC851030XJy
            public final void LIZ(Uri uri, DetailFeedRouter detailFeedRouter) {
                Integer intOrNull;
                Integer intOrNull2;
                int iIntValue;
                long jLongValue;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(detailFeedRouter, "detailFeedRouter");
                String queryParameter = uri.getQueryParameter("album_id");
                String queryParameter2 = uri.getQueryParameter("album_title");
                String queryParameter3 = uri.getQueryParameter("enter_from");
                String queryParameter4 = uri.getQueryParameter("total_count");
                Long longOrNull = null;
                if (queryParameter4 != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4);
                } else {
                    intOrNull = null;
                }
                String queryParameter5 = uri.getQueryParameter("anchor_id");
                String queryParameter6 = uri.getQueryParameter("anchor_index");
                if (queryParameter6 != null) {
                    intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter6);
                } else {
                    intOrNull2 = null;
                }
                String queryParameter7 = uri.getQueryParameter("anchor_progress");
                if (queryParameter7 != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter7);
                }
                String queryParameter8 = uri.getQueryParameter("ball_square_id");
                String queryParameter9 = uri.getQueryParameter("ball_square_name");
                String queryParameter10 = uri.getQueryParameter("channel_id");
                String queryParameter11 = uri.getQueryParameter("channel_name");
                int iIntValue2 = 0;
                if (intOrNull2 != null) {
                    iIntValue = intOrNull2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (queryParameter5 == null) {
                    queryParameter5 = "";
                }
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if (intOrNull != null) {
                    iIntValue2 = intOrNull.intValue();
                }
                C1315710kEY c1315710kEY = new C1315710kEY(queryParameter, queryParameter2, null, null, new C1315730kEa(0L, iIntValue2, iIntValue, jLongValue, 0L, queryParameter5), 0, 0);
                if (queryParameter3 == null) {
                    queryParameter3 = "teen_album_hybrid";
                }
                C1315700kEX.LIZ(detailFeedRouter, queryParameter3, c1315710kEY, queryParameter10, queryParameter11, queryParameter8, queryParameter9);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean getTeenNewDescEnable() {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        return ComplianceManager.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final int getTeenageModeStatus() {
        return TimeLockRuler.getTeenageModeStatus();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean hasPhoneNumber() {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        return ComplianceManager.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean hasShowedTeenModeGuideThisLaunch() {
        C1315920kEt.LIZ.getClass();
        return C1315920kEt.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isContentFilterOn() {
        return TimeLockRuler.isContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isDeleteDidUpdate() {
        return C01QW.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isInTeenagerModeNewVersion() {
        return TimeLockRuler.isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isOversea() {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        return ComplianceManager.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isParentalPlatformContentFilterOn() {
        return TimeLockRuler.isParentalPlatformContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isRuleValid() {
        return TimeLockRuler.isRuleValid();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isSelfContentFilterOn() {
        return TimeLockRuler.isSelfContentFilterOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeON() {
        return TimeLockRuler.isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeOff() {
        return !TimeLockRuler.isTeenModeON();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTimeLockOn() {
        return TimeLockRuler.isTimeLockOn();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isU14() {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        return ComplianceManager.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void mobIllegalMainActivityInTeenMode() {
        boolean z = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void onAppQuit() {
        C1315250kDo.LIZLLL = false;
        C1315250kDo.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean parentalPlatformOpened() {
        return C1316200kFL.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final LegoInflate provideTeenDialogInflate() {
        return new ShowTeenDialogInflate();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final InterfaceC1277160jEN provideTeenModeBackGround() {
        return new TeenModeBackManager();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean hasPassPort() {
        return TeenModeSpHelper.LIZ().getBoolean("did_has_passport", false);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean useLocalTimeZone() {
        TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
        return C1313710kBK.LIZ.getUseLocalTimeZone();
    }

    public static ITeenModeService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenModeService.class, false);
        if (serviceFromMap != null) {
            return (ITeenModeService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final int getMinorModeType() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return ((Number) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(167), AFLambdaS326S0000000_28.get$arr$(168))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final String getMinorModeTypeStr() {
        int minorModeType = getMinorModeType();
        if (minorModeType != 1) {
            if (minorModeType != 2) {
                if (minorModeType != 3) {
                    if (minorModeType != 4) {
                        return "unknown";
                    }
                    return "u14";
                }
                return "self";
            }
            return "system";
        }
        return "parent";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean getNeedOpenTeenMode() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(169), AFLambdaS326S0000000_28.get$arr$(170))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final String getTeenageModeEnterForm() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return (String) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(171), AFLambdaS326S0000000_28.get$arr$(172));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final int getU14DialogType() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return ((Number) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(173), AFLambdaS326S0000000_28.get$arr$(174))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isForceMinor() {
        Boolean cache = C818910Vxe.LIZ.LJI().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        return cache.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeDialogShowing() {
        C1315920kEt.LIZ.getClass();
        Dialog dialog = C1315920kEt.LIZJ;
        if (dialog != null && dialog.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeQuickSwitchEnableInTeenMode() {
        if (!C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.CHILD) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeStatusAvailable() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(177), AFLambdaS326S0000000_28.get$arr$(178))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTerminalTeen() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(179), AFLambdaS326S0000000_28.get$arr$(180))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTimeManagementOn() {
        if (!TimeLockRuler.isContentFilterOn() && C012W.LIZ) {
            return C1316200kFL.LJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean parentalGuardianOffline() {
        Integer parentalGuardianOffline;
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (parentalGuardianOffline = complianceSettingLIZ.getParentalGuardianOffline()) != null && parentalGuardianOffline.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void registerComplianceNetWorkObserver() {
        C020P.LIZ("无网冷启动，注册网络变化监听器");
        Lazy lazy = ComplianceSettingNetworkObserveManager.LIZ;
        NetworkStateManager.getInstance().registerChangeListener((NetworkStateManager.NetworkStateChangeListener) ComplianceSettingNetworkObserveManager.LIZ.getValue());
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void removeTeenageModeState() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(181), AFLambdaS326S0000000_28.get$arr$(182));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean canShowForceTeensModeOpenedDialog() {
        TeenDialogController.LIZ.getClass();
        if (TimeLockRuler.isContentFilterOn() && C818910Vxe.LIZ.LJII().getCache().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void dismissTeenModeGuideDialog() {
        C1315920kEt c1315920kEt = C1315920kEt.LIZ;
        c1315920kEt.getClass();
        Dialog dialog = C1315920kEt.LIZJ;
        if (dialog != null && dialog.isShowing()) {
            c1315920kEt.getClass();
            try {
                dialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ut.tee69", "diswtrcat1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void getPersonalRecommendStatus() {
        final TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        teenagerModePresenter.LIZIZ.getTeenPrivacyStatus(30).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PrivacyResp>() { // from class: X.0kEx
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable dispose) {
                Intrinsics.checkNotNullParameter(dispose, "dispose");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                String str = teenagerModePresenter.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get teen mode privacy error: ");
                sb.append(error.getMessage());
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.Observer
            public final void onNext(PrivacyResp privacyResp) {
                PrivacyData data;
                boolean z;
                PrivacyResp resp = privacyResp;
                Intrinsics.checkNotNullParameter(resp, "resp");
                String str = teenagerModePresenter.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get teen mode privacy success: ");
                sb.append(resp);
                ALog.i(str, StringBuilderCache.release(sb));
                if (resp.getErrCode() == 0 && (data = resp.getData()) != null && data.getSettingType() == 30) {
                    String settingValue = resp.getData().getSettingValue();
                    if (settingValue != null && settingValue.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        settingValue = "on";
                    }
                    if (Intrinsics.areEqual(settingValue, "on")) {
                        ComplianceServiceProvider.businessService().checkTeenPersonalRecommendStatus(true);
                    } else {
                        ComplianceServiceProvider.businessService().checkTeenPersonalRecommendStatus(false);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeQuickSwitchEnable() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        if (((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(175), AFLambdaS326S0000000_28.get$arr$(176))).booleanValue() && !C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.CHILD) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean shouldJumpToTeenModeDirect() {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        boolean zBooleanValue = ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(183), AFLambdaS326S0000000_28.get$arr$(184))).booleanValue();
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIIZ() && zBooleanValue) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean shouldShowTimeLock() {
        long jLongValue = SharePrefCache.inst().getTodayVideoPlayTime().getCache().longValue();
        C1316050kF6.LIZ().getClass();
        int lockTimeInMin = TimeLockRuler.getLockTimeInMin() * 60 * 1000;
        if (ABManager.getInstance().getBooleanValue(true, "debug_test_anti_addiction", 31744, false)) {
            lockTimeInMin /= 20;
        }
        if (jLongValue > lockTimeInMin) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean shouldShowForceGuardianAuth() {
        ComplianceSetting complianceSettingLIZ;
        Certification certification;
        CrashlyticsWrapper.log(this.LIZ, "shouldShowForceGuardianAuth");
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ2 = C819790Vz4.LIZ();
        MinorStatus minorStatus = null;
        if (complianceSettingLIZ2 != null) {
            minorStatus = complianceSettingLIZ2.getMinorStatus();
        }
        if (minorStatus == null || (complianceSettingLIZ = C819790Vz4.LIZ()) == null || (certification = complianceSettingLIZ.getCertification()) == null) {
            return false;
        }
        if (minorStatus.getMinorModeType() == 4 && minorStatus.getMinorMode() && certification.getNeedGuardianVerify() && C1315250kDo.LIZIZ() > (certification.getSelfVerifyTimestamp() * 1000) + 604800000) {
            CrashlyticsWrapper.log(this.LIZ, "shouldShowForceGuardianAuth true");
            return true;
        }
        CrashlyticsWrapper.log(this.LIZ, "shouldShowForceGuardianAuth false");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void enterTeenIntroPage(Context context) {
        C1316200kFL.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenContentEpisodeFeedParams(Object obj) {
        return obj instanceof TeenAlbumDetailFeedParam;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void mobEnterTeenIntroPage(String str) {
        C1315200kDj.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void mobOpenTeenMode(String str) {
        C1315200kDj.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void setTimeLockEnterForm(String str) {
        C1315250kDo.LJIILJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isEnableShowTeenageTip(int i) {
        return TimeLockRuler.isEnableShowTeenageTip(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void setTeenModeStatus(int i) {
        TeenageModeManager.LIZ.LJIILLIIL(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean shouldShowTeenModeGuideDialog(ShowTeenDialogFrom showTeenDialogFrom) {
        return C1315820kEj.LIZIZ.shouldShowTeenModeGuideDialog(showTeenDialogFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void closeTeenModeFromUmbrella(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TeenModeQuickEntranceSwitchHelper.LIZJ(activity, "umbrella");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openNewUserOutActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1315250kDo.LJIIIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openU14Appeal(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1315250kDo.LJIIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void showChildrenAgreement(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1315250kDo.LJIILLIIL(context);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void showForceGuardianAuth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRouter.buildRoute(context, "//teen_mode_only/u14_force_guardian_auth").open();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void didUploadAfterGetComplianceSetting(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C020P.LIZ("TeenModeServiceImpl didUploadAfterGetComplianceSetting");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(token, 168), new ALambdaS859S0100000_28(token, 169));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final int getTeenTimeLimit(boolean z) {
        TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
        if (z) {
            return C1313710kBK.LIZ.getTimeForWeekend();
        }
        return C1313710kBK.LIZ.getTimeForWeekday();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openQuickTeenDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1315920kEt.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new QuickTeenSwitchDialog(context));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openTerminalTeenManagerPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(context, 170), new ALambdaS859S0100000_28(context, 171));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void publicProcessTeenageModeOn(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C020P.LIZ("TeenModeServiceImpl publicProcessTeenageModeOn");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(token, 172), new ALambdaS859S0100000_28(token, 173));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void removeTeenModeStatusListener(TeenModeStatusListener statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(statusListener, 174), new ALambdaS859S0100000_28(statusListener, 175));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void setFromLogOut(boolean z) {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS65S0010000_28(z, 0), new ALambdaS65S0010000_28(z, 1));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void setNeedOpenTeenMode(boolean z) {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS65S0010000_28(z, 2), new ALambdaS65S0010000_28(z, 3));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void setTeenModeQuickSwitchEnable(boolean z) {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS65S0010000_28(z, 4), new ALambdaS65S0010000_28(z, 5));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean isTeenModeShowNotification(JSONObject pushMsgOriginData) {
        Intrinsics.checkNotNullParameter(pushMsgOriginData, "pushMsgOriginData");
        String string = JSONObjectProtectorUtils.getString(pushMsgOriginData, "open_url");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        boolean zEquals = TextUtils.equals(Uri.parse(string).getHost(), "teen_mode_only");
        boolean z = false;
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON() && zEquals) {
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
            calendar.setTimeInMillis(C1315250kDo.LIZIZ());
            int i = calendar.get(12) + (calendar.get(11) * 60);
            C958810awu c958810awu = C962720b3D.LIZ;
            if (i >= c958810awu.LIZJ() || i < c958810awu.LIZ()) {
                z = true;
            }
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void showForceTeensModeOpenedDialog(Context context) {
        WindowVisualStyleType style;
        Integer numValueOf;
        String enterText;
        String exitText;
        ContentStruct content;
        Intrinsics.checkNotNullParameter(context, "context");
        TeenDialogController.LIZ.getClass();
        C818910Vxe.LIZ.LJII().LIZLLL(Boolean.FALSE, false);
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        PopupWindowStruct popupWindowStructLJII = ComplianceManager.LJII();
        String uiid = null;
        if (popupWindowStructLJII != null) {
            style = popupWindowStructLJII.getStyle();
        } else {
            style = null;
        }
        TeenDialogController.LJFF = style;
        if (popupWindowStructLJII != null) {
            numValueOf = Integer.valueOf(popupWindowStructLJII.getTarget());
        } else {
            numValueOf = null;
        }
        TeenDialogController.LIZJ = numValueOf;
        if (popupWindowStructLJII != null) {
            enterText = popupWindowStructLJII.getEnterText();
        } else {
            enterText = null;
        }
        TeenDialogController.LJI = enterText;
        if (popupWindowStructLJII != null) {
            exitText = popupWindowStructLJII.getExitText();
        } else {
            exitText = null;
        }
        TeenDialogController.LJII = exitText;
        if (popupWindowStructLJII != null) {
            content = popupWindowStructLJII.getContent();
        } else {
            content = null;
        }
        TeenDialogController.LIZLLL = content;
        if (popupWindowStructLJII != null) {
            popupWindowStructLJII.getImageInfo();
            uiid = popupWindowStructLJII.getUiid();
        }
        TeenDialogController.LJIIIIZZ = uiid;
        Intrinsics.checkNotNull(popupWindowStructLJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NewTeenGuideForNormalDialog(context, popupWindowStructLJII));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_coercion", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController", "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController", "showForceTeensModeOpenedDialog", "(Landroid/content/Context;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void clickLppTeenRecommend(FragmentActivity activity, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TeenRecommendManager.LIZ.getClass();
        TeenRecommendManager.LIZ(activity, j);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void enterParentMode(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1316200kFL.LIZIZ(context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void getTeenModeSettings(IBDNetworkTagContextProvider provider, Function1<? super TeenModeSettingResp, Unit> function1) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1313710kBK.LIZIZ(provider, function1, null, 4);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openAppealActivity(String enterFrom, String type) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        C1315250kDo.LJIIIIZZ(enterFrom, type);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void addTeenModeStatusListener(TeenModeStatusListener statusListener, boolean z) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS140S0110000_28(statusListener, z, 1), new ALambdaS140S0110000_28(statusListener, z, 2));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openDeviceTeenPasswordCheck(FragmentActivity activity, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS553S0200000_28(activity, (FragmentActivity) callback, (Function1<? super Boolean, Unit>) 25), new ALambdaS553S0200000_28(activity, (FragmentActivity) callback, (Function1<? super Boolean, Unit>) 26));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void showGuideVerifyDialog(Context context, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1315920kEt.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileGuideVerifyDialog(context, onDismissListener));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void processComplianceSettings(C1315910kEs token, ComplianceSetting settings) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(settings, "settings");
        C020P.LIZ("TeenModeServiceImpl processComplianceSettings");
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(new ALambdaS553S0200000_28(token, settings, 27), new ALambdaS553S0200000_28(token, settings, 28));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean showLock(InterfaceC1315350kDy<Boolean> interfaceC1315350kDy, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (isTerminalTeen()) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(interfaceC1315350kDy, (InterfaceC1315350kDy<Boolean>) 86);
            if (validTopActivity != null) {
                Lazy lazy = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(new ALambdaS553S0200000_28(validTopActivity, (Activity) aLambdaS912S0100000_28, (Function1<? super Boolean, Unit>) 29), new ALambdaS553S0200000_28(validTopActivity, (Activity) aLambdaS912S0100000_28, (Function1<? super Boolean, Unit>) 30));
                return true;
            }
            return true;
        }
        return C1315250kDo.LJIILL(interfaceC1315350kDy, from);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final Pair<Boolean, String> isShowLppTeenRecommend(String enterFrom, Aweme aweme) {
        String lppEntranceText;
        RecommendRoleConfig recommendRoleConfig;
        RecommendRoleConfig recommendRoleConfig2;
        String popupBackgroundImage;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TeenRecommendManager.LIZ.getClass();
        if (aweme == null) {
            return new Pair<>(Boolean.FALSE, "");
        }
        if (!aweme.isLive() && !aweme.isAd()) {
            if (!AccountProxyService.userService().isLogin()) {
                return new Pair<>(Boolean.FALSE, "");
            }
            if (!TextUtils.equals(enterFrom, "homepage_hot")) {
                return new Pair<>(Boolean.FALSE, "");
            }
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            TeenRecommend teenRecommendLJI = ComplianceManager.LJI();
            if (teenRecommendLJI != null && teenRecommendLJI.getShowLongPressPanelButton()) {
                TeenRecommend teenRecommendLJI2 = ComplianceManager.LJI();
                if (teenRecommendLJI2 != null && (recommendRoleConfig2 = teenRecommendLJI2.getRecommendRoleConfig()) != null && (popupBackgroundImage = recommendRoleConfig2.getPopupBackgroundImage()) != null && popupBackgroundImage.length() != 0) {
                    Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(Uri.parse(popupBackgroundImage)), null);
                }
                TeenRecommend teenRecommendLJI3 = ComplianceManager.LJI();
                if (teenRecommendLJI3 == null || (recommendRoleConfig = teenRecommendLJI3.getRecommendRoleConfig()) == null || (lppEntranceText = recommendRoleConfig.getLppEntranceText()) == null) {
                    lppEntranceText = "推荐未成年人观看";
                }
                return new Pair<>(Boolean.TRUE, lppEntranceText);
            }
            return new Pair<>(Boolean.FALSE, "");
        }
        return new Pair<>(Boolean.FALSE, "");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void onShowForLppTeenRecommend(FragmentActivity activity, View view) {
        String lppBubbleText;
        RecommendRoleConfig recommendRoleConfig;
        Intrinsics.checkNotNullParameter(activity, "activity");
        TeenRecommendManager.LIZ.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_recommend_show", bundle, "com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager", "com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager", "mobShow", "()V", "0");
        if (!TeenModeSpHelper.LIZ().getBoolean(TeenModeSpHelper.LIZLLL(), false)) {
            TeenModeSpHelper.LIZ().storeBoolean(TeenModeSpHelper.LIZLLL(), true);
            if (view != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(true);
                builder.setNeedArrow(true);
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                TeenRecommend teenRecommendLJI = ComplianceManager.LJI();
                if (teenRecommendLJI == null || (recommendRoleConfig = teenRecommendLJI.getRecommendRoleConfig()) == null || (lppBubbleText = recommendRoleConfig.getLppBubbleText()) == null) {
                    lppBubbleText = "本条内容通过审核后会推荐给更多未成年人";
                }
                builder.setBubbleText(lppBubbleText);
                builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                builder.build().show(view, 48, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void enterTeenModeFromIntroPage(Activity activity, String enterFrom, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TeenModeQuickEntranceSwitchHelper.LIZ(activity, enterFrom, function0);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openSetTimeLockActivity(Context context, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SetTimeLockActivity.a4(i, context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void jumpToTeenMode(Context context, Object thisClazz, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(thisClazz, "thisClazz");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        AnonymousClass0504.LIZ(context, thisClazz, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean showTeenModeGuideDialogWithDismissListener(Context context, String str, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        C1315920kEt.LIZ.getClass();
        C1315920kEt.LIZJ(context, str, dismissListener);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void switchTeenModeWithQuickSwitch(Activity activity, C1315910kEs token, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(token, "token");
        if (z) {
            C020P.LIZ("TeenModeServiceImpl switchTeenModeWithQuickSwitch");
            TeenModeQuickEntranceSwitchHelper.LIZIZ(activity, token);
        } else {
            ALog.i("TeenModeQuickEntranceSwitchHelper", "exit teen mode by quick entrance");
            TeenModeQuickEntranceSwitchHelper.LIZJ(activity, "fast_entrance");
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void tryShowU14Dialog(Activity activity, int i, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        if (isTerminalTeen()) {
            return;
        }
        TeenDialogController.LIZ.getClass();
        ComplianceManager.LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null) {
            U14TeenDialog u14TeenDialog = new U14TeenDialog(activity, i, complianceSettingLIZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(u14TeenDialog, dismissListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(u14TeenDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final boolean handleDeepLinkForResult(final Uri uri, boolean z, final boolean z2) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            boolean zEquals = TextUtils.equals(uri.getHost(), "teen_mode_only");
            if (!z) {
                if (zEquals) {
                    if (C1314760kD1.LIZIZ.LJ()) {
                        if (!C1311910k8Q.LIZ()) {
                            C1311910k8Q.LIZJ();
                        }
                    } else {
                        if (!C1311910k8Q.LIZ()) {
                            TeenModeBusinessServiceImpl.LIZLLL().LIZIZ();
                        }
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        callScope.getCallResult();
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0k8R
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1311910k8Q.LIZIZ(uri, z2, true);
                            }
                        });
                        C1311910k8Q.LIZ = false;
                    }
                } else {
                    if (TextUtils.equals(uri.getHost(), "verify")) {
                        return false;
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null && (applicationContext = currentActivity.getApplicationContext()) != null) {
                        new StringBuilder();
                        if (StringsKt__StringsJVMKt.startsWith$default(O.C(uri.getHost(), uri.getPath()), "saas/live/goods", false, 2, null)) {
                            DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f118834).show();
                        } else {
                            DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f118832).show();
                        }
                    }
                    if (!C1311910k8Q.LIZ()) {
                        C1311910k8Q.LIZJ();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("mode", "teen");
                    eventMapBuilderNewBuilder.appendParam("from_push", z2 ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("url", uri.toString());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_deeplink_intercept", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeUgHelper", "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeUgHelper", "handleSchemaInTeenMode", "(Landroid/net/Uri;ZZ)Z", "0");
                }
            }
        } else {
            if (!TextUtils.equals(uri.getHost(), "teen_mode_only")) {
                return false;
            }
            Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity2 != null) {
                if (!C1311910k8Q.LIZ()) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity2, "//main");
                    smartRouteBuildRoute.addFlags(268468224);
                    smartRouteBuildRoute.open();
                }
                Context applicationContext2 = currentActivity2.getApplicationContext();
                if (applicationContext2 != null) {
                    DmtToast.makeNeutralToast(applicationContext2, R.string.__res_0x7f118833).show();
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("mode", "main");
            eventMapBuilderNewBuilder2.appendParam("from_push", z2 ? 1 : 0);
            eventMapBuilderNewBuilder2.appendParam("url", uri.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_deeplink_intercept", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeUgHelper", "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeUgHelper", "handleSchemaInNormalMode", "(Landroid/net/Uri;Z)Z", "0");
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void goToPasswordCheckPage(Context context, boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        OsTimeLockRouter.LIZ(context, z, i, str);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void monitorApiResult(String path, int i, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIJJI(path, i, map, map2);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openTeenDetailPage(Context context, String enterFrom, final C1315710kEY albumInfo, String previousPage, String teenModePartnerValue) {
        String strLIZLLL;
        int iLJ;
        long jLIZIZ;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(teenModePartnerValue, "teenModePartnerValue");
        TeenEpisodeExtension.Companion.getClass();
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        Intrinsics.checkNotNullParameter(detailFeedRouterBuildRoute, "<this>");
        TeenAlbumDetailFeedParam teenAlbumDetailFeedParam = new TeenAlbumDetailFeedParam();
        C1315730kEa c1315730kEaLIZLLL = albumInfo.LIZLLL();
        String str = "";
        if (c1315730kEaLIZLLL == null || (strLIZLLL = c1315730kEaLIZLLL.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        teenAlbumDetailFeedParam.setAid(strLIZLLL);
        teenAlbumDetailFeedParam.setEventType(enterFrom);
        teenAlbumDetailFeedParam.setEnterFrom(enterFrom);
        teenAlbumDetailFeedParam.setFakeAlbumType(albumInfo.LIZIZ());
        String strLIZJ = albumInfo.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        teenAlbumDetailFeedParam.setMinorAlbumId(strLIZJ);
        String strLJ = albumInfo.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        teenAlbumDetailFeedParam.setMinorAlbumTitle(strLJ);
        C1315730kEa c1315730kEaLIZLLL2 = albumInfo.LIZLLL();
        int iLIZJ = 0;
        if (c1315730kEaLIZLLL2 != null) {
            iLJ = c1315730kEaLIZLLL2.LJ();
        } else {
            iLJ = 0;
        }
        teenAlbumDetailFeedParam.setTeenAlbumCount(iLJ);
        C1315730kEa c1315730kEaLIZLLL3 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL3 != null) {
            iLIZJ = c1315730kEaLIZLLL3.LIZJ();
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorIndex(iLIZJ);
        C1315730kEa c1315730kEaLIZLLL4 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL4 != null && (strLIZLLL2 = c1315730kEaLIZLLL4.LIZLLL()) != null) {
            str = strLIZLLL2;
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorId(str);
        C1315730kEa c1315730kEaLIZLLL5 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL5 != null) {
            jLIZIZ = c1315730kEaLIZLLL5.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorProgress(jLIZIZ);
        teenAlbumDetailFeedParam.setTeenModePartner(teenModePartnerValue);
        teenAlbumDetailFeedParam.setPreviousPage(previousPage);
        detailFeedRouterBuildRoute.feedParam(teenAlbumDetailFeedParam);
        detailFeedRouterBuildRoute.uiExtension(TeenEpisodeExtension.class);
        detailFeedRouterBuildRoute.dataExtension(TeenAlbumDetailFeedDataExtension.class, null);
        detailFeedRouterBuildRoute.mobExtension(TeenAlbumDetailFeedMobExtension.class);
        detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0kEd
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme) {
                IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme) {
                TeenAlbumStatus status;
                C1315730kEa c1315730kEaLIZLLL6;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
                if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null) {
                    Long recordProgress = status.getRecordProgress();
                    if (recordProgress != null) {
                        C1315710kEY c1315710kEY = albumInfo;
                        long jLongValue = recordProgress.longValue();
                        C1315730kEa c1315730kEaLIZLLL7 = c1315710kEY.LIZLLL();
                        if (c1315730kEaLIZLLL7 != null) {
                            c1315730kEaLIZLLL7.LJFF(jLongValue);
                        }
                    }
                    Integer recordEpisode = status.getRecordEpisode();
                    if (recordEpisode != null) {
                        C1315710kEY c1315710kEY2 = albumInfo;
                        int iIntValue = recordEpisode.intValue();
                        C1315730kEa c1315730kEaLIZLLL8 = c1315710kEY2.LIZLLL();
                        if (c1315730kEaLIZLLL8 != null) {
                            c1315730kEaLIZLLL8.LJI(iIntValue);
                        }
                    }
                    String aid = aweme.getAid();
                    if (aid != null && (c1315730kEaLIZLLL6 = albumInfo.LIZLLL()) != null) {
                        c1315730kEaLIZLLL6.LJII(aid);
                    }
                }
            }
        }, null);
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService
    public final void openTeenDetailPage(Context context, String enterFrom, final C1315710kEY albumInfo, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        TeenEpisodeExtension.Companion.getClass();
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        C1315700kEX.LIZ(detailFeedRouterBuildRoute, enterFrom, albumInfo, str, str2, str3, str4);
        detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0kEc
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme) {
                IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme) {
                TeenAlbumStatus status;
                C1315730kEa c1315730kEaLIZLLL;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
                if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null) {
                    Long recordProgress = status.getRecordProgress();
                    if (recordProgress != null) {
                        C1315710kEY c1315710kEY = albumInfo;
                        long jLongValue = recordProgress.longValue();
                        C1315730kEa c1315730kEaLIZLLL2 = c1315710kEY.LIZLLL();
                        if (c1315730kEaLIZLLL2 != null) {
                            c1315730kEaLIZLLL2.LJFF(jLongValue);
                        }
                    }
                    Integer recordEpisode = status.getRecordEpisode();
                    if (recordEpisode != null) {
                        C1315710kEY c1315710kEY2 = albumInfo;
                        int iIntValue = recordEpisode.intValue();
                        C1315730kEa c1315730kEaLIZLLL3 = c1315710kEY2.LIZLLL();
                        if (c1315730kEaLIZLLL3 != null) {
                            c1315730kEaLIZLLL3.LJI(iIntValue);
                        }
                    }
                    String aid = aweme.getAid();
                    if (aid != null && (c1315730kEaLIZLLL = albumInfo.LIZLLL()) != null) {
                        c1315730kEaLIZLLL.LJII(aid);
                    }
                }
            }
        }, null);
        detailFeedRouterBuildRoute.open();
    }
}
