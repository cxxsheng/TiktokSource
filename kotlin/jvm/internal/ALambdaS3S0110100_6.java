package kotlin.jvm.internal;

import X.C0C58;
import X.C0CAI;
import X.C0CB7;
import X.C0CFL;
import X.C0CKT;
import X.C12M5;
import X.C1428350nAE;
import X.C309430Bxq;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog.CrossRoomLinkmicOperationDialog;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS3S0110100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0110100_6 aLambdaS3S0110100_6, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).n = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0110100_6.j2;
        String logId = response.logId;
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        Intrinsics.checkNotNullParameter(logId, "logId");
        C0CKT.LJJIFFI(LinkMonitorData.ListV2, null, jCurrentTimeMillis, logId, new JSONObject(), 98);
        ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).LJIIJJI((NewPlayerInfoListData) response.LIZJ, "listV2");
        if (aLambdaS3S0110100_6.z1) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0;
            if (!linkUserInfoCenterV2.L) {
                linkUserInfoCenterV2.LJJIIJ(linkUserInfoCenterV2.e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0110100_6 aLambdaS3S0110100_6, Object obj) throws JSONException {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        ((CrossRoomLinkmicOperationDialog) aLambdaS3S0110100_6.l0).dismiss();
        if (((CrossRoomLinkmicOperationDialog) aLambdaS3S0110100_6.l0).isLinkRoomFight()) {
            if (!aLambdaS3S0110100_6.z1) {
                LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
                C0CFL.LJI(aLambdaS3S0110100_6.j2, c12m5.logId, true);
            } else {
                LiveTracingMonitor.EventModule eventModule2 = C0CFL.LIZ;
                C0CFL.LJI(aLambdaS3S0110100_6.j2, c12m5.logId, false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        if (!aLambdaS3S0110100_6.z1) {
            str = "静音";
        } else {
            str = "解除";
        }
        sb.append(str);
        sb.append("对方成功");
        ALogger.i("link_room_fight", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0110100_6 aLambdaS3S0110100_6, Object obj) throws JSONException {
        String str;
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((CrossRoomLinkmicOperationDialog) aLambdaS3S0110100_6.l0).getContext(), th);
        if (((CrossRoomLinkmicOperationDialog) aLambdaS3S0110100_6.l0).isLinkRoomFight()) {
            if (!aLambdaS3S0110100_6.z1) {
                LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
                Intrinsics.checkNotNull(th);
                C0CFL.LJFF(aLambdaS3S0110100_6.j2, th, true);
            } else {
                LiveTracingMonitor.EventModule eventModule2 = C0CFL.LIZ;
                Intrinsics.checkNotNull(th);
                C0CFL.LJFF(aLambdaS3S0110100_6.j2, th, false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        if (!aLambdaS3S0110100_6.z1) {
            str = "静音";
        } else {
            str = "解除";
        }
        sb.append(str);
        sb.append("对方失败");
        ALogger.e("link_room_fight", StringBuilderCache.release(sb), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S0110100_6 aLambdaS3S0110100_6, Object obj) throws JSONException {
        String str;
        String strLIZIZ;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (strLIZIZ = C1428350nAE.LIZIZ(th)) != null && strLIZIZ.length() > 0) {
            ToastUtil.centerToast(strLIZIZ);
        }
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        boolean z = aLambdaS3S0110100_6.z1;
        long j = aLambdaS3S0110100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = "perform";
        } else {
            str = "cancel";
        }
        jSONObject.put("action_type", str);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.ThemedCompetitionUpdatePerformerApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, jSONObject);
        ExceptionUtils.handleException(((ThemedCompetitionWidget) aLambdaS3S0110100_6.l0).context, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0110100_6 aLambdaS3S0110100_6, Object obj) {
        ArrayList<ILinkPlayerInfoBridge> arrayList;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS3S0110100_6.j2;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).f5927m = false;
        List<IWaitingListUser> mWaitingUserInfo = ((IWaitingListResponse) c12m5.LIZJ).getMWaitingUserInfo();
        if (mWaitingUserInfo != null) {
            arrayList = C309430Bxq.LJJJZ(mWaitingUserInfo);
        } else {
            arrayList = new ArrayList<>();
        }
        long totalCount = ((IWaitingListResponse) c12m5.LIZJ).getTotalCount();
        if (Lists.isEmpty(arrayList)) {
            ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).h.clear();
        } else {
            ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).h.clear();
            ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).h.addAll(arrayList);
        }
        C0CB7.LJJJJZ(totalCount, aLambdaS3S0110100_6.z1, false);
        if (aLambdaS3S0110100_6.z1) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0;
            linkUserInfoCenterV2.LJJIIJ(linkUserInfoCenterV2.h);
        }
        ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).LJJIL();
        C0C58.LJIIL().getClass();
        Iterator it = ((ArrayList) ((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).p).iterator();
        while (it.hasNext()) {
            ((C0CAI) it.next()).LJIIZILJ(((LinkUserInfoCenterV2) aLambdaS3S0110100_6.l0).h, totalCount, ((IWaitingListResponse) c12m5.LIZJ).getWaitingUser());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0110100_6(boolean z, long j, ThemedCompetitionWidget themedCompetitionWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.j2 = j;
        this.l0 = themedCompetitionWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0110100_6(long j, LinkUserInfoCenterV2 linkUserInfoCenterV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = linkUserInfoCenterV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0110100_6(LinkUserInfoCenterV2 linkUserInfoCenterV2, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkUserInfoCenterV2;
        this.j2 = j;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0110100_6(CrossRoomLinkmicOperationDialog crossRoomLinkmicOperationDialog, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = crossRoomLinkmicOperationDialog;
        this.z1 = z;
        this.j2 = j;
    }
}
