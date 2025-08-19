package kotlin.jvm.internal;

import X.C1821040xNb;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1847130y3g;
import X.C1853830yEU;
import X.C1853840yEV;
import X.C1853850yEW;
import X.C1855040yGR;
import X.C1855050yGS;
import X.C1855070yGU;
import X.C1855220yGj;
import X.C559630LqQ;
import android.os.Bundle;
import com.bytedance.android.xr.interaction.model.ReplyMessage;
import com.bytedance.android.xr.interaction.model.ReplyRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.adapter.IncentiveGroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS44S0200100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        long jLongValue;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        long j = aLambdaS44S0200100_36.j2;
        Long l = (Long) aLambdaS44S0200100_36.l1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mobCommon.LIZ = Long.valueOf(j - jLongValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizErrorCode=");
        sb.append(((C1855220yGj) aLambdaS44S0200100_36.l0).LIZ());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        ((Boolean) obj).booleanValue();
        ReplyRequest request = (ReplyRequest) aLambdaS44S0200100_36.l1;
        ReplyMessage replyMessage = (ReplyMessage) aLambdaS44S0200100_36.l0;
        long j = aLambdaS44S0200100_36.j2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(replyMessage, "replyMessage");
        C1821040xNb c1821040xNb = C1821040xNb.LIZ;
        long sequenceId = request.getSequenceId();
        long replySequenceId = request.getReplySequenceId();
        int replyResult = request.getReplyResult();
        long toUserId = request.getToUserId();
        C1821040xNb.LIZ(c1821040xNb, "/maya/interaction/reply/v1/", Long.valueOf(sequenceId), null, null, Long.valueOf(replySequenceId), Integer.valueOf(replyResult), String.valueOf(request.getRoomId()), null, Long.valueOf(toUserId), null, null, null, null, null, null, replyMessage.getFailReason(), Integer.valueOf(Intrinsics.areEqual(replyMessage.getNeedDownload(), Boolean.TRUE) ? 1 : 0), ProfileManager.VERSION, Long.valueOf(System.currentTimeMillis() - j), 1605260);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        Integer numValueOf;
        long jLongValue;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1855050yGS c1855050yGS = (C1855050yGS) aLambdaS44S0200100_36.l1;
        Integer numValueOf2 = null;
        if (c1855050yGS != null) {
            numValueOf = Integer.valueOf(c1855050yGS.LIZIZ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        long j = aLambdaS44S0200100_36.j2;
        Long l = (Long) aLambdaS44S0200100_36.l0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mobCommon.LIZ = Long.valueOf(j - jLongValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status-illegal-");
        C1855050yGS c1855050yGS2 = (C1855050yGS) aLambdaS44S0200100_36.l1;
        if (c1855050yGS2 != null) {
            numValueOf2 = Integer.valueOf(c1855050yGS2.LIZIZ());
        }
        sb.append(numValueOf2);
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        Throwable th = (Throwable) obj;
        C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(aLambdaS44S0200100_36.j2, th, 20), false);
        ((IncentiveGroupSelectListAdapter) aLambdaS44S0200100_36.l1).notifyDataSetChanged();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send group in_site invite fail, convShortId=");
        sb.append((Long) aLambdaS44S0200100_36.l0);
        sb.append(" error=");
        sb.append(th.getMessage());
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        String strLIZJ;
        String strLJ;
        Serializable serializable;
        PitayaTaskInfo pitayaTaskInfo;
        Bundle bundle;
        C1844510xzS c1844510xzS = (C1844510xzS) obj;
        if (c1844510xzS.LIZLLL()) {
            EnterRelationParams enterRelationParams = ((IncentiveGroupSelectListAdapter) aLambdaS44S0200100_36.l1).M;
            if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null) {
                serializable = bundle.getSerializable("im_incentive_task_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof PitayaTaskInfo) && (pitayaTaskInfo = (PitayaTaskInfo) serializable) != null) {
                C1855070yGU.LIZIZ.LJ().LIZJ(pitayaTaskInfo);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send group in_site invite success, convShortId=");
            sb.append((Long) aLambdaS44S0200100_36.l0);
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("send group in_site invite fail, convShortId=");
            sb2.append((Long) aLambdaS44S0200100_36.l0);
            sb2.append(" error=");
            C1844500xzR c1844500xzR = (C1844500xzR) c1844510xzS.LIZ();
            if (c1844500xzR != null) {
                strLIZJ = c1844500xzR.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb2.append(strLIZJ);
            IMLog.i(StringBuilderCache.release(sb2));
            C1844500xzR c1844500xzR2 = (C1844500xzR) c1844510xzS.LIZ();
            if (c1844500xzR2 != null && (strLJ = c1844500xzR2.LJ()) != null) {
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveGroupSelectListAdapter) aLambdaS44S0200100_36.l1).notifyDataSetChanged();
        }
        C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS44S0200100_36.j2, 19), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        Object next;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processId = ((C1847130y3g) aLambdaS44S0200100_36.l0).LIZIZ;
        String name = ((MonitorPipeLine) aLambdaS44S0200100_36.l1).LIZIZ();
        long j = jCurrentTimeMillis - aLambdaS44S0200100_36.j2;
        Intrinsics.checkNotNullParameter(processId, "processId");
        Intrinsics.checkNotNullParameter(name, "name");
        C1853840yEV c1853840yEV = C1853850yEW.LIZ.get(processId);
        if (c1853840yEV == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(processId);
            sb.append(" process not found");
            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        } else {
            synchronized (c1853840yEV) {
                Iterator it = ((ArrayList) c1853840yEV.LIZLLL).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1853830yEU) next).LIZ, name)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1853830yEU c1853830yEU = (C1853830yEU) next;
                if (c1853830yEU == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(processId);
                    sb2.append(" trace ");
                    sb2.append(name);
                    sb2.append(" not found");
                    C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
                    C1853850yEW.LIZ.remove(processId);
                } else {
                    long j2 = c1853830yEU.LIZJ;
                    if (j2 >= 0) {
                        c1853830yEU.LIZJ = j2 + j;
                    } else {
                        c1853830yEU.LIZJ = j;
                    }
                }
            }
        }
        ((MonitorPipeLine) aLambdaS44S0200100_36.l1).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS44S0200100_36 aLambdaS44S0200100_36, Object obj) {
        Object next;
        Throwable tr = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processId = ((C1847130y3g) aLambdaS44S0200100_36.l0).LIZIZ;
        String name = ((MonitorPipeLine) aLambdaS44S0200100_36.l1).LIZIZ();
        long j = jCurrentTimeMillis - aLambdaS44S0200100_36.j2;
        Intrinsics.checkNotNull(tr);
        Intrinsics.checkNotNullParameter(processId, "processId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tr, "tr");
        C1853840yEV c1853840yEV = C1853850yEW.LIZ.get(processId);
        if (c1853840yEV == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(processId);
            sb.append(" process not found");
            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        } else {
            synchronized (c1853840yEV) {
                Iterator it = ((ArrayList) c1853840yEV.LIZLLL).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1853830yEU) next).LIZ, name)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1853830yEU c1853830yEU = (C1853830yEU) next;
                if (c1853830yEU == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(processId);
                    sb2.append(" trace ");
                    sb2.append(name);
                    sb2.append(" not found");
                    C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
                    C1853850yEW.LIZ.remove(processId);
                } else {
                    c1853830yEU.LIZIZ = true;
                    long j2 = c1853830yEU.LIZJ;
                    if (j2 >= 0) {
                        c1853830yEU.LIZJ = j2 + j;
                    } else {
                        c1853830yEU.LIZJ = j;
                    }
                    c1853830yEU.LIZLLL = tr;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("share pipe fail processId:");
                    sb3.append(processId);
                    sb3.append(" name:");
                    sb3.append(name);
                    IMLog.LIZJ(StringBuilderCache.release(sb3));
                    IMLog.e(tr);
                }
            }
        }
        ((MonitorPipeLine) aLambdaS44S0200100_36.l1).LIZJ(tr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0200100_36(long j, Long l, C1855220yGj c1855220yGj, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = l;
        this.l0 = c1855220yGj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0200100_36(ReplyRequest replyRequest, ReplyMessage replyMessage, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = replyRequest;
        this.l0 = replyMessage;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS44S0200100_36) (LINE:67371008) kotlin.jvm.internal.ALambdaS44S0200100_36.$t int, block:B:2:0x0000 */
    public ALambdaS44S0200100_36(C1847130y3g c1847130y3g, C1847130y3g c1847130y3g2, MonitorPipeLine<T, O> monitorPipeLine, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = c1847130y3g;
        this.l1 = c1847130y3g2;
        this.j2 = monitorPipeLine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0200100_36(IncentiveGroupSelectListAdapter incentiveGroupSelectListAdapter, Long l, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = incentiveGroupSelectListAdapter;
        this.l0 = l;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0200100_36(C1855050yGS c1855050yGS, long j, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1855050yGS;
        this.j2 = j;
        this.l0 = l;
    }
}
