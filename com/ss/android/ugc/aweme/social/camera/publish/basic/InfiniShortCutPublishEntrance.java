package com.ss.android.ugc.aweme.social.camera.publish.basic;

import X.C0GHI;
import X.C0T61;
import X.C0TEP;
import X.C0TQY;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C746470T9u;
import X.C748300TGv;
import X.C749650TMa;
import X.InterfaceC744940T3x;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS30S0102000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniShortCutPublishEntrance extends InfiniBasePublishEntrance {
    public final IAVPublishService.QuickPublishFrom LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public long LJIIZILJ;
    public final long LJIJ;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance
    public final void LIZLLL() {
        String strLJJIJ;
        RealStartPublishServiceFrom realStartPublishServiceFrom;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2 = this.LIZ;
        if (fragmentActivity2.isFinishing() && !this.LJIILJJIL && !this.LJIILL) {
            C0TQY.LJ(7, (fragmentActivity2.isFinishing() ? 1 : 0) + ((this.LJIILJJIL ? 1 : 0) * 10) + ((this.LJIILL ? 1 : 0) * 100), this.LIZIZ, this.LJIIZILJ);
            return;
        }
        if (this.LJIILL && fragmentActivity2.isFinishing()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                fragmentActivity2 = fragmentActivity;
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "curActivity is not FragmentActivity");
            }
        }
        ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(fragmentActivity2, CreationReviewerExtKt.LJJJLL(this.LIZIZ));
        RuntimeBehaviorManager.LIZIZ();
        InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEP(null, this.LIZIZ).LIZ();
        PublishMob.LJIJJLI(this.LIZIZ.getEditorData().getAudioData());
        PublishMob.LJJI(interfaceC744940T3xLIZ);
        PublishMob.LJJIIJ(interfaceC744940T3xLIZ);
        if (TextUtils.isEmpty(this.LJI)) {
            strLJJIJ = VideoPublishEditModelExtKt.LJJIJ(this.LIZIZ);
        } else {
            strLJJIJ = this.LJI;
            if (strLJJIJ == null) {
                strLJJIJ = "";
            }
        }
        PublishMob.LJJIJ(fragmentActivity2, interfaceC744940T3xLIZ, strLJJIJ, false, new ALambdaS902S0100000_18(interfaceC744940T3xLIZ, 417));
        C0TQY.LJ(6, 0, this.LIZIZ, this.LJIIZILJ);
        C2317371Fga.LJJIII.LJJJJJ().clearCheckPoint();
        int i = C746470T9u.LIZ[this.LJFF.ordinal()];
        if (i != 1) {
            if (i == 2) {
                realStartPublishServiceFrom = RealStartPublishServiceFrom.PUBLISH_PAGE_STORY;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            realStartPublishServiceFrom = RealStartPublishServiceFrom.EDIT_PAGE_STORY;
        }
        C749650TMa c749650TMa = C749650TMa.LIZ;
        C748300TGv c748300TGv = new C748300TGv(this.LIZIZ);
        c748300TGv.LIZJ(this.LJIIIIZZ, this.LJIIJ, this.LJII, this.LJIIJJI, true);
        c748300TGv.LIZLLL(this.LIZIZ.getMiniAppModel().getMicroAppModel(), this.LJIIIZ, this.LIZIZ.getMiniAppModel().getMiniAppShareBgm(), this.LIZIZ.getMiniAppModel().getMiniAppShareBgmStatusCode(), this.LIZIZ.getEditGameModel());
        Bundle bundle = c748300TGv.LIZIZ;
        List<AwemeDraft> list = this.LJ;
        c749650TMa.getClass();
        C749650TMa.LJIIL(realStartPublishServiceFrom, fragmentActivity2, bundle, list);
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(this.LIZIZ.getEditContextModel().getCreationId(), this.LIZIZ.getEditReportModel().getEnterFrom(), this.LIZIZ.getEditReportModel().getShootWay(), this.LIZIZ.getCommerceModel(), this.LIZIZ.getMiniAppModel().getMicroAppModel(), this.LIZIZ.getPOIModel(), this.LIZIZ.getEditReportModel().getNonCommerceAnchor(), "publish_story");
        if (interfaceC744940T3xLIZ.wj()) {
            Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3xLIZ.LJJIIJZLJL();
            CreativeMonitorExperiment.LJFF("download", C0T61.LJFF(interfaceC744940T3xLIZ), new ALambdaS30S0102000_18(interfaceC744940T3xLIZ, tripleLJJIIJZLJL.getFirst().intValue(), tripleLJJIIJZLJL.getSecond().intValue(), 1));
        }
        if (CreationReviewerExtKt.LLLFF(this.LIZIZ)) {
            PublishMob.LJJII(interfaceC744940T3xLIZ.Qq(), interfaceC744940T3xLIZ);
        }
        if (this.LJIILL) {
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
            if (MainActivity.class.isInstance(fragmentActivity2)) {
                return;
            }
        }
        AVPerformance.a.step("tool_performance_click_to_publish", "toMainActivity");
        if (this.LJIILJJIL) {
            return;
        }
        if (this.LJIILIIL) {
            C2268221DjV.LIZ().LJJIFFI().exitRecordFragment(false, false);
        } else {
            fragmentActivity2.finish();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniShortCutPublishEntrance(FragmentActivity context, Bundle inputBundle, CreationData creationData, IAVPublishService.QuickPublishFrom quickPublishFrom, String str) {
        SocialData socialData;
        boolean z;
        super(context, creationData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(quickPublishFrom, "quickPublishFrom");
        this.LJFF = quickPublishFrom;
        this.LJI = str;
        this.LJIIL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = System.currentTimeMillis();
        this.LJII = inputBundle.getBoolean("extra_enter_from_live", false);
        this.LJIIIIZZ = inputBundle.getBoolean("enter_record_from_other_platform", false);
        this.LJIIIZ = context.getTaskId();
        this.LJIIJ = inputBundle.getInt("extra_stick_point_type", 0);
        creationData.getTodoData().setSyncToDaily(inputBundle.getBoolean("is_sync_daily", false));
        this.LJIIJJI = inputBundle.getBoolean("silent_publish", false);
        this.LJIIL = inputBundle.getBoolean("new_comer_publish_story", true);
        this.LJIILIIL = Intrinsics.areEqual(creationData.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE);
        SocialData socialData2 = creationData.getSocialData();
        if ((socialData2 != null && socialData2.getExtraSocialExpressType() == 2) || ((socialData = creationData.getSocialData()) != null && socialData.getExtraSocialExpressType() == 8)) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LIZLLL = inputBundle.getBoolean("EXTRA_SHOW_DIALOG_WHEN_PUBLISH_INFINI", false);
        this.LJIILL = inputBundle.getBoolean("isAsyncPublish", false);
        Boolean resetBizContext = creationData.getEditContextModel().getResetBizContext();
        this.LJIILLIIL = resetBizContext != null ? resetBizContext.booleanValue() : true;
        this.LJIJ = inputBundle.getLong("EXTRA_STEP_PRE_ACTION_TIME_STAMP", System.currentTimeMillis());
    }
}
