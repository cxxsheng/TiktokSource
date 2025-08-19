package kotlin.jvm.internal;

import X.C0AZ8;
import X.C0C58;
import X.C0CB7;
import X.C0CKT;
import X.C0PRG;
import X.C12M5;
import X.C1621630sBy;
import X.C267220ASn;
import X.C936650aNA;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS2S0110100_5 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0110100_5 aLambdaS2S0110100_5, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS2S0110100_5.j2, throwable, new JSONObject());
        Intrinsics.checkNotNull(throwable);
        boolean z = aLambdaS2S0110100_5.z1;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusEnable", z);
        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvChorusSetting", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        ExceptionUtils.handleException(C1621630sBy.LJI(), throwable);
        ((Function1) aLambdaS2S0110100_5.l0).invoke(throwable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0110100_5 aLambdaS2S0110100_5, Object obj) {
        ArrayList<LinkPlayerInfo> arrayList;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS2S0110100_5.j2;
        String str = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        ((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).l = false;
        List<WaitingListUser> mWaitingUserInfo = ((WaitingListResponse) response.LIZJ).getMWaitingUserInfo();
        if (mWaitingUserInfo != null) {
            arrayList = C267220ASn.LJI(mWaitingUserInfo);
        } else {
            arrayList = new ArrayList<>();
        }
        long totalCount = ((WaitingListResponse) response.LIZJ).getTotalCount();
        if (Lists.isEmpty(arrayList)) {
            ((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).f.clear();
        } else {
            ((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).f.clear();
            ((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).f.addAll(arrayList);
        }
        C0CB7.LJJJJZ(totalCount, aLambdaS2S0110100_5.z1, false);
        LinkPkUserInfoCenter linkPkUserInfoCenter = (LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0;
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList = linkPkUserInfoCenter.g;
        ArrayList arrayList2 = new ArrayList();
        Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            LinkPlayerInfo linkPlayerInfo = next;
            CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList2 = linkPkUserInfoCenter.f;
            Intrinsics.checkNotNull(linkPlayerInfo);
            if (LinkPkUserInfoCenter.LJI(copyOnWriteArrayList2, linkPlayerInfo)) {
                arrayList2.add(next);
            }
        }
        linkPkUserInfoCenter.g.clear();
        linkPkUserInfoCenter.g.addAll(arrayList2);
        C0C58.LJIIL().getClass();
        Iterator it2 = ((ArrayList) ((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).o).iterator();
        while (it2.hasNext()) {
            ((C0AZ8) it2.next()).LIZJ(((LinkPkUserInfoCenter) aLambdaS2S0110100_5.l0).f, ((WaitingListResponse) response.LIZJ).getWaitingUser());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0110100_5(long j, LinkPkUserInfoCenter linkPkUserInfoCenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = linkPkUserInfoCenter;
        this.z1 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS2S0110100_5) (LINE:67305475) kotlin.jvm.internal.ALambdaS2S0110100_5.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS2S0110100_5) (LINE:67305477) kotlin.jvm.internal.ALambdaS2S0110100_5.z1 boolean, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS2S0110100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS2S0110100_5(long j, long j2, boolean z, Function1<? super Throwable, Unit> function1) {
        long j3;
        boolean z2;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.z1 = z2;
        lambda.l0 = z;
        ?? lambda = new Lambda(1);
    }
}
