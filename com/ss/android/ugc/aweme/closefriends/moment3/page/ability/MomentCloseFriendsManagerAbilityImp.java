package com.ss.android.ugc.aweme.closefriends.moment3.page.ability;

import X.C817760Vvn;
import X.InterfaceC1403230mVi;
import androidx.fragment.app.FragmentManager;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStageKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentCloseFriendsManagerAbilityImp {
    public final void LIZ(InterfaceC1403230mVi pageContext, boolean z, String str) {
        MomentPageStage momentPageStage;
        String str2;
        MomentPageStage momentPageStage2;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        if (pageContext.LIZLLL().LLF() == null) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(pageContext.LJIILIIL().u81().getValue(), Boolean.FALSE);
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ = pageContext.LJIIIIZZ().LIZJ().LJ();
        IMomentCameraFragment iMomentCameraFragmentLIZIZ = pageContext.LJIILJJIL().LIZIZ().LIZIZ(pageContext);
        FragmentManager fragmentManager = pageContext.LIZLLL().fragmentManager();
        if (fragmentManager == null) {
            return;
        }
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        String enterFrom = pageContext.LJIIJ().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        String strRelease = null;
        if (iMomentCameraStageViewModelLJ != null) {
            momentPageStage = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ).d;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.NOTES_PUBLISH) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f112e52));
            sb.append("喊话");
            strRelease = StringBuilderCache.release(sb);
        }
        closeFriendsRelationService.showCloseFriendManageDialog(fragmentManager, new CloseFriendsManageParams("", enterFrom, "", "moment_page_add_friend", null, strRelease, str), zAreEqual, true, z, new ALambdaS860S0100000_29(iMomentCameraFragmentLIZIZ, 185));
        if (zAreEqual) {
            if (iMomentCameraStageViewModelLJ != null && (momentPageStage2 = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ).d) != null && MomentPageStageKt.isCameraStage(momentPageStage2)) {
                str2 = "moment_camera_shoot_page";
            } else {
                str2 = "moment_camera_post_page";
            }
        } else {
            str2 = "feed_page";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_add_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendShowInviteFriendsDialogMob", "(Ljava/lang/String;)V", "0");
    }
}
