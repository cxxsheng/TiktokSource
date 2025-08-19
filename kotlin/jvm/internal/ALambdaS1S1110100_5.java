package kotlin.jvm.internal;

import X.AbstractC293880BXb;
import X.C0C07;
import X.C0C58;
import X.C0PRG;
import X.C0PWP;
import X.C12M5;
import X.C267220ASn;
import X.C289910BHu;
import X.C316620CMn;
import X.C941030aUE;
import X.InterfaceC1162304Zu;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS1S1110100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1110100_5 aLambdaS1S1110100_5, Object obj) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C12M5 c12m5 = (C12M5) obj;
        DATA data = c12m5.LIZJ;
        long j = aLambdaS1S1110100_5.j3;
        boolean z = aLambdaS1S1110100_5.z2;
        KtvSingChallengeViewModel ktvSingChallengeViewModel = (KtvSingChallengeViewModel) aLambdaS1S1110100_5.l1;
        String str = aLambdaS1S1110100_5.s0;
        KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse = (KtvSingingChallengeOptionParamsResponse) data;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) ktvContextLJI.f6675X.LIZ(ktvContextLJI, KtvContext.P1[36])) != null) {
            interfaceC1162304Zu.setValue(ktvSingingChallengeOptionParamsResponse);
        }
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetSingingChallengeOption, System.currentTimeMillis() - j, c12m5.logId, new JSONObject());
        if (z) {
            Long defaultScore = ktvSingingChallengeOptionParamsResponse.getDefaultScore();
            Long defaultDurationSecond = ktvSingingChallengeOptionParamsResponse.getDefaultDurationSecond();
            if (defaultScore != null && defaultDurationSecond != null) {
                defaultDurationSecond.longValue();
                defaultScore.longValue();
                ktvSingChallengeViewModel.VD0(null, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1110100_5 aLambdaS1S1110100_5, Object obj) {
        ArrayList<LinkPlayerInfo> arrayList;
        ArrayList<LinkPlayerInfo> arrayList2;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS1S1110100_5.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C316620CMn.LJJ(j, logId);
        PkAudienceApplyListPresenter pkAudienceApplyListPresenter = (PkAudienceApplyListPresenter) aLambdaS1S1110100_5.l1;
        if (!aLambdaS1S1110100_5.z2) {
            List<WaitingListUser> mWaitingUserInfo = ((WaitingListResponse) c941030aUE.data).getMWaitingUserInfo();
            if (mWaitingUserInfo != null) {
                arrayList2 = C267220ASn.LJI(mWaitingUserInfo);
            } else {
                arrayList2 = new ArrayList<>();
            }
            pkAudienceApplyListPresenter.getClass();
            int size = arrayList2.size();
            if (size > 0) {
                arrayList2.get(size - 1);
            }
        }
        pkAudienceApplyListPresenter.getClass();
        WaitingListResponse waitingListResponse = (WaitingListResponse) c941030aUE.data;
        if (waitingListResponse != null) {
            PkAudienceApplyListPresenter pkAudienceApplyListPresenter2 = (PkAudienceApplyListPresenter) aLambdaS1S1110100_5.l1;
            String str = aLambdaS1S1110100_5.s0;
            C0C58.LJIIL().LJJJIL = waitingListResponse.getNow();
            pkAudienceApplyListPresenter2.LIZLLL = waitingListResponse.getHasMore();
            if (waitingListResponse.getSortStrategy() != 71 && waitingListResponse.getSortStrategy() != 41) {
                PluginProperty<Integer> pluginProperty = C0C07.LLJJJJJIL;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, 40);
            } else {
                PluginProperty<Integer> pluginProperty2 = C0C07.LLJJJJJIL;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 41);
            }
            AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) pkAudienceApplyListPresenter2.LIZIZ;
            if (abstractC293880BXb != null) {
                List<WaitingListUser> mWaitingUserInfo2 = waitingListResponse.getMWaitingUserInfo();
                if (mWaitingUserInfo2 != null) {
                    arrayList = C267220ASn.LJI(mWaitingUserInfo2);
                } else {
                    arrayList = new ArrayList<>();
                }
                int totalCount = (int) waitingListResponse.getTotalCount();
                boolean z = pkAudienceApplyListPresenter2.LIZLLL;
                String nextCursor = waitingListResponse.getNextCursor();
                if (nextCursor == null) {
                    nextCursor = "";
                }
                abstractC293880BXb.BV(totalCount, nextCursor, str, z, waitingListResponse.getWaitingListType(), arrayList);
            }
            AbstractC293880BXb abstractC293880BXb2 = (AbstractC293880BXb) pkAudienceApplyListPresenter2.LIZIZ;
            if (abstractC293880BXb2 != null) {
                abstractC293880BXb2.wV(waitingListResponse.getHasPreApply());
            }
        }
        ((PkAudienceApplyListPresenter) aLambdaS1S1110100_5.l1).LJ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1110100_5(long j, boolean z, KtvSingChallengeViewModel ktvSingChallengeViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.z2 = z;
        this.l1 = ktvSingChallengeViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1110100_5(long j, PkAudienceApplyListPresenter pkAudienceApplyListPresenter, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = pkAudienceApplyListPresenter;
        this.z2 = z;
        this.s0 = str;
    }
}
