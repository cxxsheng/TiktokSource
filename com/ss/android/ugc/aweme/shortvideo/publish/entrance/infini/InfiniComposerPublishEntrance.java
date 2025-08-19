package com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini;

import X.C0GHI;
import X.C0TEP;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C748300TGv;
import X.C749650TMa;
import X.InterfaceC744940T3x;
import X.RunnableC746460T9t;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0102000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class InfiniComposerPublishEntrance extends InfiniBasePublishEntrance {
    public final Bundle LJFF;
    public final String LJI;
    public final Function1<String, Unit> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;

    public void LJ() {
        this.LJIIIIZZ = this.LJFF.getBoolean("extra_enter_from_live", false);
        this.LJIIIZ = this.LJFF.getBoolean("enter_record_from_other_platform", false);
        this.LJIIJJI = this.LJFF.getInt("extra_stick_point_type", 0);
        this.LIZIZ.getTodoData().setSyncToDaily(this.LJFF.getBoolean("is_sync_daily", false));
        this.LJIIL = this.LJFF.getBoolean("silent_publish", false);
        this.LJFF.getBoolean("new_comer_publish_story", true);
        this.LIZLLL = this.LJFF.getBoolean("EXTRA_SHOW_DIALOG_WHEN_PUBLISH_INFINI", false);
        this.LJIILL = this.LJFF.getBoolean("isAsyncPublish", false);
    }

    public final void LJFF() {
        LJ();
        LIZ();
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            try {
                TerminalMonitor.monitorDuration("aweme_child_mode_publish", new JSONObject().put("duration", 0), new JSONObject());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.ent.inf.inf165", "rea1pub", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        LIZJ(new RunnableC746460T9t(this));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance
    public final void LIZLLL() {
        String strLJJIJ;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2 = this.LIZ;
        if (!fragmentActivity2.isFinishing() || this.LJIILJJIL || this.LJIILL) {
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
            PublishMob.LJJIJ(fragmentActivity2, interfaceC744940T3xLIZ, strLJJIJ, false, new ALambdaS902S0100000_18(interfaceC744940T3xLIZ, 175));
            C2317371Fga.LJJIII.LJJJJJ().clearCheckPoint();
            C749650TMa c749650TMa = C749650TMa.LIZ;
            RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
            C748300TGv c748300TGv = new C748300TGv(this.LIZIZ);
            c748300TGv.LIZJ(this.LJIIIZ, this.LJIIJJI, this.LJIIIIZZ, this.LJIIL, true);
            c748300TGv.LIZLLL(this.LIZIZ.getMiniAppModel().getMicroAppModel(), this.LJIIJ, this.LIZIZ.getMiniAppModel().getMiniAppShareBgm(), this.LIZIZ.getMiniAppModel().getMiniAppShareBgmStatusCode(), this.LIZIZ.getEditGameModel());
            Bundle bundle = c748300TGv.LIZIZ;
            List<AwemeDraft> list = this.LJ;
            c749650TMa.getClass();
            C749650TMa.LJIIL(realStartPublishServiceFrom, fragmentActivity2, bundle, list);
            AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(this.LIZIZ.getEditContextModel().getCreationId(), this.LIZIZ.getEditReportModel().getEnterFrom(), this.LIZIZ.getEditReportModel().getShootWay(), this.LIZIZ.getCommerceModel(), this.LIZIZ.getMiniAppModel().getMicroAppModel(), this.LIZIZ.getPOIModel(), this.LIZIZ.getEditReportModel().getNonCommerceAnchor(), "publish_story");
            if (interfaceC744940T3xLIZ.wj()) {
                Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3xLIZ.LJJIIJZLJL();
                CreativeMonitorExperiment.LJII("download", new ALambdaS29S0102000_17(interfaceC744940T3xLIZ, tripleLJJIIJZLJL.getFirst().intValue(), tripleLJJIIJZLJL.getSecond().intValue(), 2));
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
            if (!this.LJIILJJIL) {
                if (this.LJIILIIL) {
                    C2268221DjV.LIZ().LJJIFFI().exitRecordFragment(false, false);
                } else {
                    fragmentActivity2.finish();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniComposerPublishEntrance(FragmentActivity context, Bundle inputBundle, CreationData creationData, String str, Function1<? super String, Unit> function1) {
        SocialData socialData;
        super(context, creationData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJFF = inputBundle;
        this.LJI = str;
        this.LJII = function1;
        boolean z = true;
        this.LJIIL = true;
        this.LJIIJ = context.getTaskId();
        this.LJIILIIL = Intrinsics.areEqual(creationData.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE);
        SocialData socialData2 = creationData.getSocialData();
        if ((socialData2 == null || socialData2.getExtraSocialExpressType() != 2) && ((socialData = creationData.getSocialData()) == null || socialData.getExtraSocialExpressType() != 8)) {
            z = false;
        }
        this.LJIILJJIL = z;
        Boolean resetBizContext = creationData.getEditContextModel().getResetBizContext();
        if (resetBizContext != null) {
            resetBizContext.booleanValue();
        }
    }
}
