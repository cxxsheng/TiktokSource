package com.ss.android.ugc.aweme.spi;

import X.C0G0D;
import X.C0G0Q;
import X.C0TDB;
import X.C0TDC;
import X.C0TFS;
import X.C0TFV;
import X.C0VMG;
import X.C0WTR;
import X.C1068980dob;
import X.C11F8;
import X.C1340590ksg;
import X.C1389570m9g;
import X.C1389610m9k;
import X.C1919560zwV;
import X.C19362310iI;
import X.C194921117s;
import X.C19921412qH;
import X.C19921512qI;
import X.C1DA0;
import X.C1DA1;
import X.C1DA9;
import X.C2132008Gt;
import X.C21629519e6;
import X.C2255451D9o;
import X.C2255481D9r;
import X.C2255511D9u;
import X.C2255521D9v;
import X.C2255641DAh;
import X.C2255651DAi;
import X.C2272281Dq3;
import X.C2332508yG;
import X.C390930FEi;
import X.C430201f7;
import X.C747190TCo;
import X.C747690TEm;
import X.C748020TFt;
import X.C821330W3s;
import X.InterfaceC2255471D9q;
import X.InterfaceC748670TIg;
import X.InterfaceC748680TIh;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.privacy.PrivacyPermissionAlertDialog;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.WaterMarkHelper;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.experminent.PermissionPanelExperiment;
import com.ss.android.ugc.aweme.privacy.experminent.PrivacyDecoupleGuideTextSetting;
import com.ss.android.ugc.aweme.privacy.experminent.RemoveSocialPermissionForNormalAweme;
import com.ss.android.ugc.aweme.privacy.experminent.SimpleSocialPermissionIcon;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import com.ss.android.ugc.aweme.privacy.model.DataSourceType;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PublishPermissionParams;
import com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog;
import com.ss.android.ugc.aweme.privacy.story.data.CloseFriendsDataSource;
import com.ss.android.ugc.aweme.privacy.story.data.FriendsWithoutCanNotSeeMeDataSource;
import com.ss.android.ugc.aweme.privacy.story.data.MateWithoutCanNotSeeMyStoryDataSource;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.PrivacyMonitor;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarPublishExp;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarSelfDetailExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.PublishVideoSyncModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes44.dex */
public final class PrivacyPermissionServiceImpl implements IPrivacyPermissionService {
    public static volatile PrivacyPermissionServiceImpl LIZ;

    public static PrivacyPermissionServiceImpl LJJLIIIJL() {
        if (LIZ == null) {
            synchronized (PrivacyPermissionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyPermissionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean publishAdvancedSettingsExperimentIsEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean publishAdvancedSettingsExperimentUseNewSettingStyle() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean publishPackSyncExperimentIsEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean selfWaterMarkSettingExperimentIsEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isVisibleAndPermissionDecoupled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIJ() {
        return SimpleSocialPermissionIcon.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC2255471D9q LJIILJJIL() {
        return new PermissionDescriptionServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final C0G0Q LJJIIJZLJL() {
        return new PermissionModifyServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final C747190TCo getPublishAdvanceSettingManagerProxy() {
        return new C747190TCo(C748020TFt.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIJ() {
        return C1919560zwV.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isDownloadSettingDisabled() {
        return C1919560zwV.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isDuetSettingDisabled() {
        return C1919560zwV.LIZ().LIZIZ();
    }

    public static IPrivacyPermissionService LJJLIIIJJIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyPermissionService.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyPermissionService) serviceFromMap;
        }
        return LJJLIIIJL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJ() {
        if (!ABManager.getInstance().getBooleanValue(false, "story_support_mutual_follow", 31744, false) || !C19362310iI.LIZIZ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIZ() {
        if (((Boolean) RemoveSocialPermissionForNormalAweme.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJZI() {
        Lazy lazy = PermissionPanelExperiment.LIZ;
        if (((Boolean) PermissionPanelExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIIJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || !curUser.isHideSearch()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean hasCloseFriends() {
        if (CloseFriendsRelationService.LIZIZ.LIZJ() > 0 && C194921117s.LIZIZ.isExperimentOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean hasShowPrivateDownloadGuide() {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        return C748020TFt.LIZJ.LIZ(c748020TFt, C748020TFt.LIZIZ[0]);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean hasShowPrivateDuetGuide() {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        return C748020TFt.LIZLLL.LIZ(c748020TFt, C748020TFt.LIZIZ[1]);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean hasShowPrivateShareGuide() {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        return C748020TFt.LJ.LIZ(c748020TFt, C748020TFt.LIZIZ[2]);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIIL() {
        if (!RecommendMeToFamiliarPublishExp.LIZ() && !RecommendMeToFamiliarSelfDetailExp.LIZ()) {
            return;
        }
        C430201f7.LIZ().storeInt("key_last_close_day", DateUtils.LIZIZ(System.currentTimeMillis()));
        C430201f7.LIZ().erase("show_times");
        C430201f7.LIZ().erase("key_last_show_day");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJLI(View view) {
        C1068980dob.LIZJ(view);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LIZJ(Aweme aweme) {
        return C2272281Dq3.LIZIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJII(String str) {
        return Intrinsics.areEqual(str, "0");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJJL(String str) {
        return Intrinsics.areEqual(str, "3");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final Observable<PartSeeListBean> LJJJLL(String str) {
        return CommonPanelApiManager.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean allowDownload(String str) {
        return Intrinsics.areEqual(str, "0");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIIZ(Integer num) {
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILIIL(Integer num) {
        if (num != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILLIIL(Integer num) {
        if (num != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJJLI(Integer num) {
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIFFI(C821330W3s data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PrivacyMonitor.LIZ(data);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIII(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final int LJJIIZI(Exception exc) {
        if (exc instanceof ApiException) {
            return ((ApiException) exc).getErrorCode();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJJ(boolean z) {
        String str = C19921412qH.LIZIZ;
        C19921512qI.LIZ().LIZ.storeBoolean("HAS_WATERMARK", z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void initAdvanceSettingsIfNeed(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C748020TFt.LIZ.LJFF(model, true, false, null);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isNonPublicProduction(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext == null) {
            return false;
        }
        C748020TFt.LIZ.getClass();
        return C748020TFt.LJIIZILJ(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void setShowPrivateDownloadGuide(boolean z) {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        C748020TFt.LIZJ.LIZIZ(c748020TFt, C748020TFt.LIZIZ[0], z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void setShowPrivateDuetGuide(boolean z) {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        C748020TFt.LIZLLL.LIZIZ(c748020TFt, C748020TFt.LIZIZ[1], z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void setShowPrivateShareGuide(boolean z) {
        C748020TFt c748020TFt = C748020TFt.LIZ;
        c748020TFt.getClass();
        C748020TFt.LJ.LIZIZ(c748020TFt, C748020TFt.LIZIZ[2], z);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LIZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme != null && (status = aweme.getStatus()) != null && status.getPrivateStatus() == 1 && !LJII(aweme) && !LJJIJIL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJ(Aweme aweme) {
        CommentPermissionInfo commentPermissionInfo;
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJ(aweme) || aweme == null || (commentPermissionInfo = aweme.commentPermissionInfo) == null || !commentPermissionInfo.itemDetailEntry) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJFF(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null || status.getPrivateStatus() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJII(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null || status.getPrivateStatus() != 4) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIJJI(Aweme aweme) {
        AwemeStatus status;
        if ((aweme != null && (status = aweme.getStatus()) != null && status.getPrivateStatus() == 2) || LJJL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIIZILJ(Integer num) {
        if (!LJJLIIIJJI(num)) {
            if (num != null && num.intValue() == 5) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJI(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null || status.getPrivateStatus() != 164) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIJJ(Integer num) {
        if (!LJIILIIL(num)) {
            if (num != null) {
                if (num.intValue() != 164 && num.intValue() != 146) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJI(Exception exc) {
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        String str;
        if (exc instanceof ApiServerException) {
            Object rawResponse = ((ApiServerException) exc).getRawResponse();
            if ((rawResponse instanceof BaseResponse) && (baseResponse = (BaseResponse) rawResponse) != null && (serverTimeExtra = baseResponse.extra) != null && (str = serverTimeExtra.logid) != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJIJ(Exception exc) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail message: ");
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJIIJIL(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null || status.getPrivateStatus() != 163) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJIL(Aweme aweme) {
        AwemeStatus status;
        if (LJJIJL(aweme) || (aweme != null && (status = aweme.getStatus()) != null && status.getPrivateStatus() == 5)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJIJL(Aweme aweme) {
        Integer numValueOf;
        AwemeStatus status;
        if (aweme != null && (status = aweme.getStatus()) != null) {
            numValueOf = Integer.valueOf(status.getPrivateStatus());
        } else {
            numValueOf = null;
        }
        return LJJLIIIJJI(numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJJI(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null) {
            return "public";
        }
        return getVisiblePermissionDesc(status.getPrivateStatus(), true, "public");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJIL(Aweme aweme) {
        if (aweme != null) {
            AwemeStatus status = aweme.getStatus();
            if (status != null && status.getPrivateStatus() == 0) {
                return true;
            }
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null && status2.getPrivateStatus() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJIZL(Integer num) {
        if (num != null) {
            if (num.intValue() == 163 || num.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJL(Integer num) {
        if (num != null) {
            if (num.intValue() == 164 || num.intValue() == 163) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJLI(Aweme aweme) {
        if (aweme != null) {
            AwemeStatus status = aweme.getStatus();
            if (status != null && status.getPrivateStatus() == 3) {
                return true;
            }
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null && status2.getExcludeStatus() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0 || num.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme != null && (status = aweme.getStatus()) != null) {
            return Intrinsics.areEqual(status.reviewedFriendSee, Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJL(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || (status = aweme.getStatus()) == null || status.getPrivateStatus() != 146) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJLIIIJJI(Integer num) {
        if (num != null) {
            if (num.intValue() == 161 || num.intValue() == 162) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isCloseFriends(int i) {
        if (i != 5 && !LJJLIIIJJI(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean isWaterMarkChecked(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        if (function2 != null) {
            WaterMarkHelper.LIZ(function2);
        }
        String str = C19921412qH.LIZIZ;
        return C19921512qI.LIZ().LIZ.getBoolean("HAS_WATERMARK", false);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJIILL(Aweme aweme) {
        AwemeStatus status;
        if (!LJIIJJI(aweme) || C21629519e6.LJJJJLL(aweme) || aweme == null || (status = aweme.getStatus()) == null || !Intrinsics.areEqual(status.reviewedFriendSee, Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJI(Aweme aweme) {
        Boolean boolValueOf;
        if (aweme != null) {
            AwemeStatusUtils.INSTANCE.getClass();
            boolValueOf = Boolean.valueOf(AwemeStatusUtils.LIZ(aweme));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) || ABManager.getInstance().getBooleanValue(true, "allow_low_version_visibility", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final DataSource LJJJJLL(DataSourceType dataSourceType) {
        Intrinsics.checkNotNullParameter(dataSourceType, "dataSourceType");
        int i = C2132008Gt.LIZ[dataSourceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new MateWithoutCanNotSeeMyStoryDataSource();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new CloseFriendsDataSource();
            }
            return new FriendsWithoutCanNotSeeMeDataSource();
        }
        return new C2332508yG();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LIZLLL(Aweme aweme) {
        Integer numValueOf;
        if (aweme == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (LJJL(aweme)) {
            return "146";
        }
        if (LJJIJL(aweme)) {
            AwemeStatus status = aweme.getStatus();
            if (status != null) {
                numValueOf = Integer.valueOf(status.getPrivateStatus());
            } else {
                numValueOf = null;
            }
            return String.valueOf(numValueOf);
        }
        if (LJII(aweme)) {
            return "4";
        }
        if (LJJJJLI(aweme)) {
            return "3";
        }
        if (LJIIJJI(aweme)) {
            return "2";
        }
        if (LJJIJIL(aweme)) {
            return "5";
        }
        if (LIZ(aweme)) {
            return ProfileManager.VERSION;
        }
        if (LJJIJIIJIL(aweme)) {
            return "163";
        }
        if (LJIJI(aweme)) {
            return "164";
        }
        if (!LJFF(aweme)) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJI(Aweme aweme) {
        Integer numValueOf;
        AwemeStatus status;
        if (LJJL(aweme)) {
            return "friends_limited";
        }
        if (LJJIJL(aweme)) {
            C2255511D9u c2255511D9u = C2255511D9u.LIZIZ;
            if (aweme != null && (status = aweme.getStatus()) != null) {
                numValueOf = Integer.valueOf(status.getPrivateStatus());
            } else {
                numValueOf = null;
            }
            if (c2255511D9u.LIZ(numValueOf)) {
                return "mutual_close_friends";
            }
            return "one_way_close_friends";
        }
        if (LJII(aweme)) {
            return "part_friends";
        }
        if (LJJJJLI(aweme)) {
            return "public_limited";
        }
        if (LJIIJJI(aweme)) {
            return "friends";
        }
        if (LJJIJIL(aweme)) {
            return "close_friends";
        }
        if (LIZ(aweme)) {
            return "private";
        }
        if (!LJFF(aweme)) {
            if (LJJIJIIJIL(aweme)) {
                return "mate";
            }
            if (LJIJI(aweme)) {
                return "mate_limited";
            }
            return "public";
        }
        return "public";
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String LJJJLZIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 146) {
                return "friends_limited";
            }
            if (num.intValue() == 161) {
                return "mutual_close_friends";
            }
            if (num.intValue() == 162) {
                return "one_way_close_friends";
            }
            if (num.intValue() == 4) {
                return "part_friends";
            }
            if (num.intValue() == 3) {
                return "public_limited";
            }
            if (num.intValue() == 2) {
                return "friends";
            }
            if (num.intValue() == 5) {
                return "close_friends";
            }
            if (num.intValue() == 1) {
                return "private";
            }
        }
        if (num == null || num.intValue() == 0) {
            return "public";
        }
        if (num.intValue() == 163) {
            return "mate";
        }
        if (num.intValue() != 164) {
            return "public";
        }
        return "mate_limited";
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748670TIg LJJLIIIJILLIZJL(PublishPermissionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0WTR c0wtr = PermissionDialog.Companion;
        PermissionPanelParams.Builder builder = new PermissionPanelParams.Builder();
        builder.lifecycleOwner(params.LIZ);
        builder.awemeId(params.LIZIZ);
        builder.permissionAwemeType(params.LIZLLL);
        builder.initPermission(params.LJ);
        builder.scene(params.LJFF);
        builder.allowRecommend(PrivacyPermissionService.LIZIZ.LJJLIIIIJ());
        builder.needShowPanelFooter(params.LJI);
        builder.bottomWindowAnimRes(params.LJII);
        builder.isNeedTopBar(params.LJIIIIZZ);
        builder.needShowPanelDescription(params.LJJIFFI);
        builder.needShowHeaderText(params.LJIIIZ);
        builder.needShowAdvanceSettingsItem(params.LJIIJ);
        builder.blockPermissionChangeAction(params.LJIIJJI);
        builder.disablePermissionItemTypeList(CollectionsKt___CollectionsKt.toList(params.LJIIL));
        builder.onResultListener(params.LJIILIIL);
        builder.dontShareSelectUidList(CollectionsKt___CollectionsKt.toList(params.LJIILJJIL));
        builder.excludeUserList(CollectionsKt___CollectionsKt.toList(params.LJIILL));
        builder.partSeeUserList(CollectionsKt___CollectionsKt.toList(params.LJIILLIIL));
        builder.isPaidToWatch(params.LJIIZILJ);
        builder.needRequestPartSee(params.LJIJI);
        builder.extraMobMap(params.LJIJJ);
        builder.needStore(params.LJIL);
        builder.isStory(params.LJJII);
        builder.fromSocialCamera(params.LJJII);
        builder.shouldShowCloseFriendsGuide(params.LJJ);
        builder.initAdvancedSettingsAction(params.LJJI);
        builder.onDismissListener(params.LJIJJLI);
        builder.hasScheduledPublish(params.LJIJ);
        PermissionPanelParams permissionPanelParamsBuild = builder.build();
        c0wtr.getClass();
        return C0WTR.LIZIZ(permissionPanelParamsBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v74, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748670TIg LJJIJLIJ(C2255451D9o params) {
        int awemeType;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        VideoControl videoControl;
        AwemeCommerceStruct commerceVideoAuthInfo;
        AwemeCommerceStruct commerceVideoAuthInfo2;
        AdmireAuth admireAuth;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        C0WTR c0wtr = PermissionDialog.Companion;
        PermissionPanelParams.Builder builder = new PermissionPanelParams.Builder();
        builder.lifecycleOwner(params.LIZ);
        Aweme aweme2 = params.LIZJ;
        String aid = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        builder.awemeId(aid);
        Aweme aweme3 = params.LIZJ;
        boolean z10 = false;
        if (aweme3 != null) {
            awemeType = aweme3.getAwemeType();
        } else {
            awemeType = 0;
        }
        builder.awemeType(awemeType);
        builder.permissionAwemeType(params.LIZLLL);
        builder.initPermission(params.LJ);
        builder.scene(params.LJFF);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        builder.allowRecommend(privacyPermissionService.LJJLIIIIJ());
        builder.needShowPanelFooter(params.LJI);
        builder.bottomWindowAnimRes(params.LJII);
        builder.isNeedTopBar(params.LJIIIIZZ);
        builder.needShowPanelTitle(params.LJIL);
        builder.needShowAdvanceSettingsItem(params.LJIIJ);
        builder.blockPermissionChangeAction(params.LJIIJJI);
        builder.disablePermissionItemTypeList(CollectionsKt___CollectionsKt.toList(params.LJIIL));
        builder.onResultListener(params.LJIILIIL);
        builder.dontShareSelectUidList(CollectionsKt___CollectionsKt.toList(params.LJIILJJIL));
        builder.excludeUserList(CollectionsKt___CollectionsKt.toList(params.LJIILL));
        builder.partSeeUserList(CollectionsKt___CollectionsKt.toList(params.LJIILLIIL));
        builder.extraMobMap(params.LJIJJ);
        builder.needRequestPartSee(privacyPermissionService.LJII(params.LIZJ));
        Aweme aweme4 = params.LIZJ;
        if (aweme4 != null && aweme4.getAwemeType() == 122) {
            z = true;
        } else {
            z = false;
        }
        builder.isMoment(z);
        Aweme aweme5 = params.LIZJ;
        if (aweme5 != null && aweme5.isStory() && (aweme = params.LIZJ) != null && aweme.is24Story == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        builder.isStory(z2);
        Aweme aweme6 = params.LIZJ;
        if (aweme6 != null && aweme6.isMeteor()) {
            z3 = true;
        } else {
            z3 = false;
        }
        builder.isMeteor(z3);
        builder.isCouldModifyCommentPermission(privacyPermissionService.LJ(params.LIZJ));
        Aweme aweme7 = params.LIZJ;
        if (aweme7 != null && (admireAuth = aweme7.admireAuth) != null && admireAuth.isShowAdmireButton == 1 && !aweme7.isStory() && !privacyPermissionService.LIZ(params.LIZJ)) {
            z4 = true;
        } else {
            z4 = false;
        }
        builder.isShouldShowRewardPermission(z4);
        Aweme aweme8 = params.LIZJ;
        if (aweme8 != null && aweme8.getAwemeType() == 59) {
            z5 = true;
        } else {
            z5 = false;
        }
        builder.isLivePlayBack(z5);
        if (params.LIZJ == null && params.LIZIZ != null) {
            params.LIZJ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(params.LIZIZ);
        }
        Aweme aweme9 = params.LIZJ;
        if (aweme9 != null && (commerceVideoAuthInfo2 = aweme9.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo2.getAdType() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        builder.isSpecifyAdType(z6);
        if (params.LIZJ == null && params.LIZIZ != null) {
            params.LIZJ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(params.LIZIZ);
        }
        Aweme aweme10 = params.LIZJ;
        if (aweme10 != null && (commerceVideoAuthInfo = aweme10.getCommerceVideoAuthInfo()) != null && (commerceVideoAuthInfo.getAdBanMask() & 2) == 2) {
            z7 = true;
        } else {
            z7 = false;
        }
        builder.isTipForPrivacy(z7);
        builder.isPaidToWatch(privacyPermissionService.LIZJ(params.LIZJ));
        Aweme aweme11 = params.LIZJ;
        if (aweme11 != null && aweme11.getMixInfo() != null) {
            z8 = true;
        } else {
            z8 = false;
        }
        builder.isCompilation(z8);
        Aweme aweme12 = params.LIZJ;
        if (aweme12 != null && aweme12.isFromAdAuth) {
            z9 = true;
        } else {
            z9 = false;
        }
        builder.isFromAdAuth(z9);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        builder.isDyliteNewChallenge(((Boolean) callScope.getCallResult().value).booleanValue());
        Aweme aweme13 = params.LIZJ;
        if (aweme13 != null && (videoControl = aweme13.getVideoControl()) != null && videoControl.timerStatus == 0 && ScheduledPublishShowLocationExperiment.INSTANCE.enableShow()) {
            z10 = true;
        }
        builder.hasScheduledPublish(z10);
        builder.onDismissListener(params.LJIJJLI);
        PermissionPanelParams permissionPanelParamsBuild = builder.build();
        c0wtr.getClass();
        return C0WTR.LIZIZ(permissionPanelParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void checkPublishPermission(BaseShortVideoContext model) throws NumberFormatException {
        NearbyModel nearbyModel;
        Integer douyinNearbyPublishMode;
        Integer douyinNearbyPublishMode2;
        PublishVideoSyncModel publishVideoSyncModel;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(model, "model");
        C2255521D9v.LJII(model, "降级前");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.isDownloadSettingDisabled()) {
            model.getEditPermissionModel().setDownloadType("3");
        }
        if (privacyPermissionService.isDuetSettingDisabled()) {
            model.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
        }
        if (privacyPermissionService.LJJLIIIJ()) {
            model.getShareModel().setSyncPlatForms(null);
            VideoSyncModel.INSTANCE.videoSyncStatusLog("ShareModel_isSyncOpen", "3>>> isSyncOpen:false");
            model.getShareModel().setSyncOpen(false);
        }
        C2255521D9v.LJII(model, "降级后，开始校验");
        if (model.getShareModel().isSyncOpen() && (publishVideoSyncModel = model.getPublishModel().getPublishVideoSyncModel()) != null && !publishVideoSyncModel.getEnableNewVideoSync()) {
            if (((C0VMG) AccountProxyService.bindService()).LJIIIIZZ() && !privacyPermissionService.LJJLIIIJ()) {
                z = false;
            } else {
                z = true;
            }
            C748020TFt.LIZ.getClass();
            boolean zLJIIZILJ = C748020TFt.LJIIZILJ(model);
            boolean zIsFromShortCutPublish = model.getPublishModel().isFromShortCutPublish();
            if (z || zLJIIZILJ || zIsFromShortCutPublish) {
                model.getShareModel().setSyncPlatForms(null);
                model.getShareModel().setSyncOpen(false);
                VideoSyncModel.INSTANCE.videoSyncStatusLog("ShareModel_isSyncOpen", "4>>> isSyncOpen:false");
                StringBuilder sb = new StringBuilder("\n                同步参数检测到非法条件：\n                CameraClient.getAPI().accountService.bindServiceIsisToutiaoBind() >");
                if (((C0VMG) AccountProxyService.bindService()).LJIIIIZZ() && !privacyPermissionService.LJJLIIIJ()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append("\n                CameraClient.getAPI().accountService.isSecret() >");
                sb.append(AccountProxyService.userService().getCurUser().isSecret());
                sb.append("\n                model.isPrivate == Publish.PERMISSION_PRIVATE >");
                sb.append(C0TDB.LJFF(model, null));
                sb.append("\n                model.isPrivate == Publish.PERMISSION_FRIEND >");
                sb.append(C0TDB.LJ(model));
                sb.append("\n                model.isFromShortCutPublish >");
                sb.append(model.getPublishModel().isFromShortCutPublish());
                sb.append("\n            ");
                CrashlyticsWrapper.log("checkSyncPermission", StringsKt__IndentKt.trimIndent(sb.toString()));
                String strLIZIZ = C0TDC.LIZIZ(model, true);
                int iLIZ = C0TDC.LIZ(model, true);
                if (!z) {
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder.addValuePair("type", (Integer) 1);
                    eventJsonBuilderNewBuilder.addValuePair("errorMsg", strLIZIZ);
                    eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(iLIZ));
                    if (!AccountProxyService.userService().getCurUser().isSecret()) {
                        TerminalMonitor.monitorStatusRate("publish_permission_intercept", 0, eventJsonBuilderNewBuilder.build());
                    }
                }
            }
        }
        if (privacyPermissionService.LJJII(model.getEditPermissionModel().getDuetType()) || privacyPermissionService.LJJJJJL(model.getEditPermissionModel().getDuetType())) {
            C748020TFt.LIZ.getClass();
            if (C748020TFt.LJIIZILJ(model) && !privacyPermissionService.isVisibleAndPermissionDecoupled()) {
                model.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                String strLIZIZ2 = C0TDC.LIZIZ(model, false);
                int iLIZ2 = C0TDC.LIZ(model, false);
                EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder2.addValuePair("type", (Integer) 2);
                eventJsonBuilderNewBuilder2.addValuePair("errorMsg", strLIZIZ2);
                eventJsonBuilderNewBuilder2.addValuePair("errorCode", Integer.valueOf(iLIZ2));
                if (!AccountProxyService.userService().getCurUser().isSecret()) {
                    TerminalMonitor.monitorStatusRate("publish_permission_intercept", 0, eventJsonBuilderNewBuilder2.build());
                }
            }
        }
        if (privacyPermissionService.allowDownload(model.getEditPermissionModel().getDownloadType())) {
            C748020TFt.LIZ.getClass();
            if (C748020TFt.LJIIZILJ(model) && !privacyPermissionService.isVisibleAndPermissionDecoupled()) {
                model.getEditPermissionModel().setDownloadType("3");
                String strLIZIZ3 = C0TDC.LIZIZ(model, false);
                int iLIZ3 = C0TDC.LIZ(model, false);
                EventJsonBuilder eventJsonBuilderNewBuilder3 = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder3.addValuePair("type", (Integer) 3);
                eventJsonBuilderNewBuilder3.addValuePair("errorMsg", strLIZIZ3);
                eventJsonBuilderNewBuilder3.addValuePair("errorCode", Integer.valueOf(iLIZ3));
                TerminalMonitor.monitorStatusRate("publish_permission_intercept", 0, eventJsonBuilderNewBuilder3.build());
            }
        }
        NearbyModel nearbyModel2 = model.nearbyModel;
        if ((nearbyModel2 != null && (douyinNearbyPublishMode2 = nearbyModel2.getDouyinNearbyPublishMode()) != null && douyinNearbyPublishMode2.intValue() == 2) || ((nearbyModel = model.nearbyModel) != null && (douyinNearbyPublishMode = nearbyModel.getDouyinNearbyPublishMode()) != null && douyinNearbyPublishMode.intValue() == 1)) {
            C748020TFt.LIZ.getClass();
            if (C748020TFt.LJIIZILJ(model)) {
                NearbyModel nearbyModel3 = model.nearbyModel;
                if (nearbyModel3 != null) {
                    nearbyModel3.setDouyinNearbyPublishMode(0);
                }
                String strLIZIZ4 = C0TDC.LIZIZ(model, false);
                int iLIZ4 = C0TDC.LIZ(model, false);
                EventJsonBuilder eventJsonBuilderNewBuilder4 = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder4.addValuePair("type", (Integer) 4);
                eventJsonBuilderNewBuilder4.addValuePair("errorMsg", strLIZIZ4);
                eventJsonBuilderNewBuilder4.addValuePair("errorCode", Integer.valueOf(iLIZ4));
                TerminalMonitor.monitorStatusRate("publish_permission_intercept", 0, eventJsonBuilderNewBuilder4.build());
            }
        }
        C2255521D9v.LJII(model, "校验后");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final DialogFragment LJIIIIZZ(FragmentActivity activity, RecommendMeToFamiliarGuideScene scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C11F8.LJ(activity, scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIL(FragmentManager fragmentManager, PermissionDialogConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StoryFriendsPermissionDialog.Companion.getClass();
        C390930FEi.LIZ(fragmentManager, params);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void logPrivacyPermission(String nodeDesc, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        if (baseShortVideoContext == null) {
            return;
        }
        C2255521D9v.LJII(baseShortVideoContext, nodeDesc);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void setWaterMarkChecked(boolean z, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        WaterMarkHelper.LIZIZ(z, callback);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void showUserSelectDialog(FragmentManager fragmentManager, CommonPanelParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        UserSelectDialog.Companion.getClass();
        C1DA9.LIZ(fragmentManager, param);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final C0TFS getPermissionAlertDialogParam(Context context, AdvanceSettingType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        PrivacyPermissionAlertDialog.Companion.getClass();
        return C0TFV.LIZ(context, type);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean LJJJJJ(Aweme aweme, RecommendMeToFamiliarGuideScene scene) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C11F8.LIZJ(scene)) {
            if (!PrivacyPermissionService.LIZIZ.LJFF(aweme)) {
                C11F8.LIZIZ("publishCondition: 非公开或不给谁看视频");
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIL(Aweme aweme, Extra extra) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List<AwemeLabelModel> videoLabels = aweme.getVideoLabels();
        if (videoLabels != null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!iAccountUserServiceUserService.isMe(uid)) {
                for (AwemeLabelModel awemeLabelModel : videoLabels) {
                    if (awemeLabelModel.getLabelType() != 1 || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        if (awemeLabelModel.getLabelType() != 11 || PrivacyPermissionService.LIZIZ.LJIIJJI(aweme)) {
                            awemeLabelModel.getLabelType();
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final boolean shouldShowSecretPermissionDialogWhenClickAdvanceSetting(BaseShortVideoContext baseShortVideoContext, View advanceItem) {
        User curUser;
        Intrinsics.checkNotNullParameter(advanceItem, "advanceItem");
        if (baseShortVideoContext == null || (curUser = AccountProxyService.userService().getCurUser()) == null || !curUser.isSecret() || !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || C0TDB.LJFF(baseShortVideoContext, null) || ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LJII()) {
            return false;
        }
        C748020TFt.LIZ.getClass();
        if (!(advanceItem instanceof CommonItemView)) {
            return false;
        }
        CommonItemView commonItemView = (CommonItemView) advanceItem;
        CharSequence textRight = commonItemView.getTextRight();
        String advanceSettingsTipsForPrivacyDecoupling = PrivacyDecoupleGuideTextSetting.LIZ().getAdvanceSettingsTipsForPrivacyDecoupling();
        if (advanceSettingsTipsForPrivacyDecoupling == null && (advanceSettingsTipsForPrivacyDecoupling = PrivacyDecoupleGuideTextSetting.LIZ.getAdvanceSettingsTipsForPrivacyDecoupling()) == null) {
            advanceSettingsTipsForPrivacyDecoupling = "";
        }
        if (!Intrinsics.areEqual(textRight, advanceSettingsTipsForPrivacyDecoupling) || !commonItemView.r) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final Drawable LIZIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RelationService.INSTANCE.getRelationUtils().LIZIZ(i, i2, context);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJIJ(int i, String enterFromDesc, String nodeDesc) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        C2255521D9v.LJFF(i, enterFromDesc, nodeDesc, null);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIIJ(int i, String enterFromDesc, String nodeDesc) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        C2255521D9v.LIZLLL(i, enterFromDesc, nodeDesc, null);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void showPermissionAlertDialog(FragmentManager fragmentManager, C0TFS c0tfs, Function1<? super DismissAction, Unit> function1) {
        PrivacyPermissionAlertDialog.Companion.getClass();
        C0TFV.LIZIZ(fragmentManager, c0tfs, function1);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJ(FragmentActivity fragmentActivity, C2255641DAh c2255641DAh, Bundle bundle) {
        FragmentManager supportFragmentManager;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            C1DA0 c1da0 = DuetAndDownloadPermissionDialog.Companion;
            C1DA1 c1da1 = new C1DA1(bundle, c2255641DAh, 381, null);
            c1da0.getClass();
            C1DA0.LIZ(supportFragmentManager, c1da1);
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final String getVisiblePermissionDesc(int i, boolean z, String str) {
        String mobText;
        Intrinsics.checkNotNullParameter(str, "default");
        C1389570m9g c1389570m9g = (C1389570m9g) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(null, new C1389610m9k(i, null, "mob_text"), C1389570m9g.class);
        if (c1389570m9g != null) {
            if (!z) {
                String strLIZIZ = c1389570m9g.LIZIZ();
                if (strLIZIZ == null && (strLIZIZ = c1389570m9g.LIZ()) == null) {
                    return str;
                }
                return strLIZIZ;
            }
            String strLIZ = c1389570m9g.LIZ();
            if (strLIZ != null) {
                return strLIZ;
            }
            return str;
        }
        if (PrivacyPermissionService.LIZIZ.LJJJJI(null) && z && (mobText = C2255481D9r.LIZIZ.getMobText(i)) != null) {
            return mobText;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 146) {
                                    switch (i) {
                                        case 161:
                                            return "mutual_close_friends";
                                        case 162:
                                            return "one_way_close_friends";
                                        case 163:
                                            return "mate";
                                        case 164:
                                            return "mate_limited";
                                        default:
                                            return str;
                                    }
                                }
                                return "friends_limited";
                            }
                            return "close_friends";
                        }
                        return "include";
                    }
                    return "exclude";
                }
                if (z) {
                    return "friends";
                }
                return "friend";
            }
            return "private";
        }
        return "public";
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final InterfaceC748680TIh LJJIIZ(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, Function1<? super C747690TEm, Unit> onPermissionSetListener) {
        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
        PublishPermissionDialog.Companion.getClass();
        return C2255651DAi.LIZ(fragmentManager, c2255641DAh, function3, onPermissionSetListener);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJIJIIJI(int i, String enterFromDesc, String nodeDesc, String str) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        C2255521D9v.LIZLLL(i, enterFromDesc, nodeDesc, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void LJJJLIIL(int i, String enterFromDesc, String nodeDesc, String str) {
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        C2255521D9v.LJFF(i, enterFromDesc, nodeDesc, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService
    public final void tryShowSecretPermissionDialogWhenClickAdvance(Context context, FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, Function1<? super DismissAction, Unit> dismissAction) {
        C0TFS permissionAlertDialogParam;
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        if (context != null) {
            permissionAlertDialogParam = PrivacyPermissionService.LIZIZ.getPermissionAlertDialogParam(context, AdvanceSettingType.SECRET_ENTER_GUIDE);
        } else {
            permissionAlertDialogParam = null;
        }
        PrivacyPermissionService.LIZIZ.showPermissionAlertDialog(fragmentManager, permissionAlertDialogParam, new ALambdaS491S0200000_18(baseShortVideoContext, (BaseShortVideoContext) dismissAction, (Function1<? super DismissAction, Unit>) 108));
        ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "publishing");
        eventMapBuilderNewBuilder.appendParam("account_type", "private");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_duet_and_share_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl", "com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl", "tryShowSecretPermissionDialogWhenClickAdvance", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Lcom/ss/android/ugc/aweme/shortvideo/BaseShortVideoContext;Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
