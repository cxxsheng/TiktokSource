package kotlin.jvm.internal;

import X.AbstractC1814990xDq;
import X.C1817110xHG;
import X.C1817510xHu;
import android.content.Intent;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.ICallerBusyChecker;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayTimeExperiment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS101S1300000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S1300000_36 aLambdaS101S1300000_36) {
        AbstractC1814990xDq abstractC1814990xDq;
        XrEvnModel xrEvnModel;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        C1817510xHu.LJII(C1817110xHG.LIZJ(aLambdaS101S1300000_36.s0));
        XrRoomInfo xrRoomInfo = ((XrBaseRingManager) aLambdaS101S1300000_36.l3).LJFF;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJIIIIZZ()) {
            XrRoomInfo xrRoomInfo2 = ((XrBaseRingManager) aLambdaS101S1300000_36.l3).LJFF;
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
                xrEvnModel.setEnterPushInCall(true);
            }
            ((XrBaseRingManager) aLambdaS101S1300000_36.l3).LJI(aLambdaS101S1300000_36.l1, (Intent) aLambdaS101S1300000_36.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S1300000_36 aLambdaS101S1300000_36) {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        ((ICallerBusyChecker.OnVoipCall) aLambdaS101S1300000_36.l3).LIZIZ("busy_call_double_confirm_popup_show", (XrMediaType) aLambdaS101S1300000_36.l2, aLambdaS101S1300000_36.s0, (Conversation) ((Ref.ObjectRef) aLambdaS101S1300000_36.l1).element, xrRoomInfoLIZJ, new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S1300000_36 aLambdaS101S1300000_36) {
        Iterator it = ((List) aLambdaS101S1300000_36.l1).iterator();
        while (it.hasNext()) {
            ((SessionInteract) it.next()).LJIIL();
        }
        ALambdaS82S1300000_12 aLambdaS82S1300000_12 = new ALambdaS82S1300000_12((LabelTabSessionListLogic) aLambdaS101S1300000_36.l3, (LabelTabSessionListLogic) aLambdaS101S1300000_36.l2, (TraceLog) aLambdaS101S1300000_36.l1, (List<? extends SessionInteract>) aLambdaS101S1300000_36.s0, (String) 2);
        long jLIZ = ABDelayTimeExperiment.LIZ();
        if (ABDelayOptExperiment.LIZ()) {
            LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS101S1300000_36.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LabelTabSessionListLogic_batchRefresh_debounceTime_");
            sb.append(((LabelTabSessionListLogic) aLambdaS101S1300000_36.l3).getTag());
            NoticeSessionUtilsKt.LIZ(labelTabSessionListLogic, StringBuilderCache.release(sb), jLIZ, aLambdaS82S1300000_12);
        } else {
            LabelTabSessionListLogic labelTabSessionListLogic2 = (LabelTabSessionListLogic) aLambdaS101S1300000_36.l3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LabelTabSessionListLogic_batchRefresh_delay_");
            sb2.append(((LabelTabSessionListLogic) aLambdaS101S1300000_36.l3).getTag());
            NoticeSessionUtilsKt.LIZIZ(labelTabSessionListLogic2, StringBuilderCache.release(sb2), jLIZ, aLambdaS82S1300000_12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS101S1300000_36 aLambdaS101S1300000_36) {
        Iterator it = ((List) aLambdaS101S1300000_36.l1).iterator();
        while (it.hasNext()) {
            ((SessionInteract) it.next()).LJIIL();
        }
        ALambdaS82S1300000_12 aLambdaS82S1300000_12 = new ALambdaS82S1300000_12((SessionListLogic) aLambdaS101S1300000_36.l3, (SessionListLogic) aLambdaS101S1300000_36.l2, (TraceLog) aLambdaS101S1300000_36.l1, (List<? extends SessionInteract>) aLambdaS101S1300000_36.s0, (String) 3);
        long jLIZ = ABDelayTimeExperiment.LIZ();
        if (ABDelayOptExperiment.LIZ()) {
            NoticeSessionUtilsKt.LIZ((SessionListLogic) aLambdaS101S1300000_36.l3, "SessionListLogic_batchRefresh_debounceTime", jLIZ, aLambdaS82S1300000_12);
        } else {
            NoticeSessionUtilsKt.LIZIZ((SessionListLogic) aLambdaS101S1300000_36.l3, "SessionListLogic_batchRefresh_delay", jLIZ, aLambdaS82S1300000_12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1300000_36(String str, XrBaseRingManager xrBaseRingManager, Intent intent, Object obj, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = xrBaseRingManager;
        this.l2 = intent;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S1300000_36(List list, List<? extends SessionInteract> list2, SessionListLogic sessionListLogic, TraceLog traceLog, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.l3 = list2;
        this.l2 = sessionListLogic;
        this.s0 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S1300000_36(Ref.ObjectRef objectRef, Ref.ObjectRef<Conversation> objectRef2, ICallerBusyChecker.OnVoipCall onVoipCall, XrMediaType xrMediaType, String str) {
        super(0);
        this.$t = str;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = onVoipCall;
        this.s0 = xrMediaType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S1300000_36(List list, List<? extends SessionInteract> list2, LabelTabSessionListLogic labelTabSessionListLogic, TraceLog traceLog, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.l3 = list2;
        this.l2 = labelTabSessionListLogic;
        this.s0 = traceLog;
    }
}
