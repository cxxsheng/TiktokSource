package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C01DQ;
import X.C01Z8;
import X.C1259050ilA;
import X.C854080XVr;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DouyinLauncherFlavorService implements ILauncherFlavorService {
    public static volatile DouyinLauncherFlavorService LIZ;

    public static DouyinLauncherFlavorService LJJI() {
        if (LIZ == null) {
            synchronized (DouyinLauncherFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinLauncherFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final void LJIJJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LIZ() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LIZIZ() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LIZLLL() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJFF() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJII() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIIIZ() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIIJ() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIIJJI() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIIL() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIILJJIL() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIIZILJ() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIJJLI() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJIL() {
        return WorkType.SPARSE;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final WorkType LJ() {
        if (C01DQ.LIZ) {
            return WorkType.BACKGROUND;
        }
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final boolean LJIILIIL() {
        if (EnableFrescoLazyExperiment.LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static ILauncherFlavorService LJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILauncherFlavorService.class, false);
        if (serviceFromMap != null) {
            return (ILauncherFlavorService) serviceFromMap;
        }
        return LJJI();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final void LJIJ(HashSet<String> whiteList) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        if (AppContextManager.INSTANCE.isPreinstall()) {
            whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultWithSelfResourcesActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModePoiLifeActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchPartShowWithAssignUiModePoiLifeActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity");
            whiteList.add("com.bytedance.android.live.portrait.PortraitShareActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.vision.VideoSearchActivity");
            whiteList.add("com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity");
            whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoActivity");
            whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoConstDarkActivity");
            whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoConstLightActivity");
            List<String> miraHookActivityResWhiteList = PangolinAdSdkServiceImpl.LIZIZ().getMiraHookActivityResWhiteList();
            if (miraHookActivityResWhiteList != null) {
                whiteList.addAll(miraHookActivityResWhiteList);
            }
            whiteList.add("com.ss.android.ugc.aweme.search.halfscreen.SearchResultCommodityActivityForDialog");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreateActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.MultiLoraTaskDetailActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraPortraitManageActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity");
            whiteList.add("com.ss.android.ugc.aweme.contact.ui.ContactsActivity");
            whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.profile.AIProfilePortraitActivity");
            return;
        }
        whiteList.add("com.ss.android.ugc.aweme.main.MainActivity");
        whiteList.add("com.ss.android.ugc.aweme.splash.SplashActivity");
        whiteList.addAll(DeepLinkServiceImpl.LIZ().allDeeplinkActivityName());
        whiteList.add("com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchPartShowWithAssignUiModePoiLifeActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultActivityForPad");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultWithSelfResourcesActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModePoiLifeActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.vision.VideoSearchActivity");
        whiteList.add("com.ss.android.ugc.aweme.profile.ui.UserProfileActivity");
        whiteList.add("com.ss.android.ugc.aweme.socialnotice.fans.FansDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity");
        whiteList.add("com.ss.android.ugc.aweme.following.ui.FollowRelationTabActivity");
        C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
        whiteList.add("com.ss.android.ugc.aweme.detail.ui.DetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.discover.hotspot.HotSpotDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.mix.videodetail.MixVideoPlayActivity");
        whiteList.add("com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity");
        whiteList.add("com.ss.android.ugc.aweme.friends.ui.AddFriendsActivity");
        whiteList.add("com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.favorites.ui.UserFavoritesActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity");
        whiteList.add("com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity");
        whiteList.add("com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2");
        whiteList.add("com.ss.android.ugc.aweme.qrcode.view.QRCodePermissionActivity");
        whiteList.add("com.ss.android.ugc.aweme.longervideo.landscape.view.LandscapeFeedActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.module.box.MessageBoxListActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.search.ui.ImSearchActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.search.ui.sub.ImSubSearchActivity");
        whiteList.add("com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponListActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherFansGroupActivity");
        whiteList.add("com.ss.android.ugc.aweme.circle.ui.activity.CircleMainActivity");
        whiteList.add("com.ss.android.ugc.aweme.circle.ui.activity.CircleDiscoverActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeActivity");
        whiteList.add("com.ss.android.ugc.aweme.poi.ui.PoiDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.dito.poi.DitoPoiActivity");
        whiteList.add("com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.recommend.RecommendGroupActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.PrivateChatAssistantActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.KeyWordReplyActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansSessionListActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchOperationActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.interestgroup.activity.InterestGroupSearchRecommendActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.PrivateSessionManageActivity");
        whiteList.add("com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity");
        whiteList.add("com.bytedance.android.live.portrait.PortraitShareActivity");
        whiteList.add("com.bytedance.ies.ugc.classroom_host_impl.ui.activity.ClassroomVideoLessonActivity");
        whiteList.add("com.bytedance.ies.ugc.classroom_host_impl.ui.activity.ClassroomAudioLessonActivity");
        whiteList.add("com.bytedance.ies.ugc.classroom_host_impl.ui.activity.PdfPreviewActivity");
        whiteList.add("com.bytedance.ies.ugc.classroom_host_impl.ui.activity.ClassGroupActivity");
        whiteList.add("com.bytedance.ies.ugc.classroom_host_impl.ui.activity.PaperEditActivity");
        whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoActivity");
        whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoConstDarkActivity");
        whiteList.add("com.ss.android.ugc.aweme.activity.MLVideoConstLightActivity");
        whiteList.add("com.ss.android.ugc.aweme.search.halfscreen.SearchResultCommodityActivityForDialog");
        whiteList.add("com.ss.android.ugc.aweme.search.halfscreen.SearchResultActivityForDialog");
        whiteList.add("com.bytedance.ies.ugc.aweme.ui.tabs.InterestGroupActivity");
        whiteList.add("com.ss.android.ugc.aweme.topic.TopicActivity");
        whiteList.add("com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2");
        whiteList.add("com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more.MiniAppLandingPageMoreActivity");
        List<String> miraHookActivityResWhiteList2 = PangolinAdSdkServiceImpl.LIZIZ().getMiraHookActivityResWhiteList();
        if (miraHookActivityResWhiteList2 != null) {
            whiteList.addAll(miraHookActivityResWhiteList2);
        }
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreateActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraActivity");
        whiteList.add("com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity");
        whiteList.add("com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.MultiLoraTaskDetailActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraPortraitManageActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity");
        whiteList.add("com.ss.android.ugc.aweme.contact.ui.ContactsActivity");
        whiteList.add("com.ss.android.ugc.aweme.servicimpl.aicreation.profile.AIProfilePortraitActivity");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final RequestType LJIILLIIL(RequestType requestType, boolean z) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        boolean zBooleanValue = true;
        try {
            zBooleanValue = true ^ C01Z8.LIZIZ.LIZ.getDisableDelayAppAlertRequest().booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awemepaas_adapt.ILauncherFlavorService$DefaultImpls", "appAlertRequest", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (z && zBooleanValue) {
            return RequestType.IDLE;
        }
        return RequestType.NORMAL;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final int LJI(Keva repo, String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(repo, "repo");
        int iHashCode = processName.hashCode();
        if (iHashCode != -1403389334) {
            if (iHashCode != -858185461) {
                if (iHashCode == -437776770 && processName.equals("com.ss.android.ugc.aweme:miniappX")) {
                    return 12;
                }
            } else if (processName.equals("com.ss.android.ugc.aweme:pushservice")) {
                return 9;
            }
        } else if (processName.equals("com.ss.android.ugc.aweme:push")) {
            return 9;
        }
        return repo.getInt(processName, 0);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final int LJIJI(Keva repo, String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(repo, "repo");
        int iHashCode = processName.hashCode();
        if (iHashCode != -1403389334) {
            if (iHashCode != -858185461) {
                if (iHashCode == -437776770 && processName.equals("com.ss.android.ugc.aweme:miniappX")) {
                    return 15;
                }
            } else if (processName.equals("com.ss.android.ugc.aweme:pushservice")) {
                return 15;
            }
        } else if (processName.equals("com.ss.android.ugc.aweme:push")) {
            return 15;
        }
        return repo.getInt(C1259050ilA.LIZ("priority", processName), UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService
    public final void LJIIIIZZ(Map<String, String> contentMap, Map<String, String> titleMap, Application application) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(titleMap, "titleMap");
        Intrinsics.checkNotNullParameter(application, "application");
    }
}
