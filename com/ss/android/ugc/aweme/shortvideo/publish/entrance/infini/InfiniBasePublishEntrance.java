package com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini;

import X.C2268221DjV;
import X.C416000GCt;
import X.C426320Ggt;
import X.C701690RXo;
import X.InterfaceC679930Qey;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS330S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public abstract class InfiniBasePublishEntrance {
    public final FragmentActivity LIZ;
    public final CreationData LIZIZ;
    public AwemeDraft LIZJ;
    public boolean LIZLLL;
    public final List<AwemeDraft> LJ;

    public abstract void LIZLLL();

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append(".gotoPublish");
        if (!CreativeRouterBlockManager.LIZ(StringBuilderCache.release(sb), this.LIZIZ.getEditReportModel().getShootWay())) {
            return;
        }
        LIZLLL();
    }

    public final void LIZ() {
        ArrayList<AVChallenge> arrayList;
        AVChallenge aVChallenge;
        ChallengeCenter challengeCenter;
        ChallengeCenter challengeCenter2 = this.LIZIZ.getEditChallengeModel().getChallengeCenter();
        if (challengeCenter2 == null || (arrayList = challengeCenter2.getNonRedundantChallenges()) == null) {
            arrayList = new ArrayList<>();
        }
        this.LIZIZ.getEditChallengeModel().setChallengeList(arrayList);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && (aVChallenge = aVMusic.challenge) != null && !arrayList.contains(aVChallenge) && (challengeCenter = this.LIZIZ.getEditChallengeModel().getChallengeCenter()) != null) {
            challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.SHOOT, aVChallenge);
        }
    }

    public void LIZJ(Runnable onFinish) {
        InterfaceC679930Qey interfaceC679930QeyLIZ;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePublishEntrance [saveDraftBeforePublish]: creation id = ");
        sb.append(this.LIZIZ.getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9(this, onFinish, 103);
        if (this.LIZLLL) {
            FragmentActivity fragmentActivity = this.LIZ;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f116cb7);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(fragmentActivity, 1604, creativeStyleProgressBuilder);
            if (interfaceC679930QeyLIZ != null) {
                interfaceC679930QeyLIZ.show();
            }
        } else {
            interfaceC679930QeyLIZ = null;
        }
        if (!C416000GCt.LIZ()) {
            C2268221DjV.LIZ().LJIJI().LIZ(null, new C426320Ggt<>(DraftSaveFrom.PUBLISH, null, this.LIZIZ, DraftVisibility.VISIBLE), true, AFLambdaS362S0000000_9.get$arr$(375), new ALambdaS482S0200000_9(interfaceC679930QeyLIZ, (InterfaceC679930Qey) aLambdaS482S0200000_9, (Function1<? super AwemeDraft, Unit>) 102), new ALambdaS330S0300000_9(interfaceC679930QeyLIZ, (InterfaceC679930Qey) aLambdaS482S0200000_9, (Function1<? super AwemeDraft, Unit>) this, (InfiniBasePublishEntrance) 0));
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfiniBasePublishEntrance$saveDraftBeforePublish$1(this, interfaceC679930QeyLIZ, aLambdaS482S0200000_9, null), 2, null);
        }
    }

    public InfiniBasePublishEntrance(FragmentActivity context, CreationData creationData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = context;
        this.LIZIZ = creationData;
        this.LJ = new ArrayList();
    }
}
