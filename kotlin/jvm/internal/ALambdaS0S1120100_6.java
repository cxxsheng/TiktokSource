package kotlin.jvm.internal;

import X.C0BYG;
import X.C0C07;
import X.C0C58;
import X.C0CB7;
import X.C12M5;
import X.C289910BHu;
import X.C309430Bxq;
import X.C315150CGw;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS0S1120100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1120100_6 aLambdaS0S1120100_6, Object obj) {
        C12M5<IWaitingListResponse> c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLinkWaitingList ;; duration == ");
        sb.append(System.currentTimeMillis() - aLambdaS0S1120100_6.j4);
        sb.append(" ;; logId == ");
        sb.append(c12m5.logId);
        ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
        C315150CGw.LIZLLL(aLambdaS0S1120100_6.j4, "apply_panel");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS0S1120100_6.j4;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        BaseTalkApplyListPresenter baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) aLambdaS0S1120100_6.l1;
        boolean z = aLambdaS0S1120100_6.z3;
        Intrinsics.checkNotNull(c12m5);
        baseTalkApplyListPresenter.LJIIL(z, c12m5, aLambdaS0S1120100_6.s0, aLambdaS0S1120100_6.z2);
        C0CB7.LJJJJZ(c12m5.LIZJ.getTotalCount(), false, true);
        ((BaseTalkApplyListPresenter) aLambdaS0S1120100_6.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1120100_6 aLambdaS0S1120100_6, Object obj) {
        ArrayList<ILinkPlayerInfoBridge> arrayList;
        ArrayList<ILinkPlayerInfoBridge> arrayList2;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS0S1120100_6.j4;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter = (com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter) aLambdaS0S1120100_6.l1;
        long modifyTimeInNano = 0;
        if (!aLambdaS0S1120100_6.z3) {
            List<IWaitingListUser> mWaitingUserInfo = ((IWaitingListResponse) c12m5.LIZJ).getMWaitingUserInfo();
            if (mWaitingUserInfo != null) {
                arrayList2 = C309430Bxq.LJJJZ(mWaitingUserInfo);
            } else {
                arrayList2 = new ArrayList<>();
            }
            baseTalkApplyListPresenter.getClass();
            int size = arrayList2.size();
            if (size > 0) {
                modifyTimeInNano = arrayList2.get(size - 1).getModifyTimeInNano();
            }
        }
        baseTalkApplyListPresenter.LIZLLL = modifyTimeInNano;
        IWaitingListResponse iWaitingListResponse = (IWaitingListResponse) c12m5.LIZJ;
        if (iWaitingListResponse != null) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter2 = (com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter) aLambdaS0S1120100_6.l1;
            String str2 = aLambdaS0S1120100_6.s0;
            boolean z = aLambdaS0S1120100_6.z2;
            C0C58.LJIIL().LJJJIL = iWaitingListResponse.getNow();
            baseTalkApplyListPresenter2.LJ = iWaitingListResponse.getHasMore();
            if (iWaitingListResponse.getSortStrategy() != 71 && iWaitingListResponse.getSortStrategy() != 41) {
                PluginProperty<Integer> pluginProperty = C0C07.LLJJJJJIL;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, 40);
            } else {
                PluginProperty<Integer> pluginProperty2 = C0C07.LLJJJJJIL;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 41);
            }
            baseTalkApplyListPresenter2.LJII = new Pair<>(Integer.valueOf((int) iWaitingListResponse.getNormalListTotalCount()), Integer.valueOf((int) iWaitingListResponse.getPaidListTotalCount()));
            C0BYG c0byg = (C0BYG) baseTalkApplyListPresenter2.LIZIZ;
            if (c0byg != null) {
                List<IWaitingListUser> mWaitingUserInfo2 = iWaitingListResponse.getMWaitingUserInfo();
                if (mWaitingUserInfo2 != null) {
                    arrayList = C309430Bxq.LJJJZ(mWaitingUserInfo2);
                } else {
                    arrayList = new ArrayList<>();
                }
                long totalCount = iWaitingListResponse.getTotalCount();
                boolean z2 = baseTalkApplyListPresenter2.LJ;
                String nextCursor = iWaitingListResponse.getNextCursor();
                if (nextCursor == null) {
                    nextCursor = "";
                }
                c0byg.wV(arrayList, totalCount, z2, nextCursor, str2, iWaitingListResponse.getShowPaidLinkGuide(), iWaitingListResponse.getWaitingListType(), iWaitingListResponse.getShowPaidListTab(), z);
            }
            C0BYG c0byg2 = (C0BYG) baseTalkApplyListPresenter2.LIZIZ;
            if (c0byg2 != null) {
                c0byg2.uV(iWaitingListResponse.getHasPreApply());
            }
            C0CB7.LJJJJZ(iWaitingListResponse.getTotalCount(), false, true);
        }
        ((com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter) aLambdaS0S1120100_6.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1120100_6(long j, com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter, boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l1 = baseTalkApplyListPresenter;
        this.z3 = z;
        this.s0 = str;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1120100_6(long j, BaseTalkApplyListPresenter baseTalkApplyListPresenter, boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l1 = baseTalkApplyListPresenter;
        this.z3 = z;
        this.s0 = str;
        this.z2 = z2;
    }
}
