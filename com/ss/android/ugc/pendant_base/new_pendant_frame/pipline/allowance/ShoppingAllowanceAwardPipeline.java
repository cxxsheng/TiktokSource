package com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance;

import X.C1128350fMM;
import X.C1128370fMO;
import X.C1128380fMP;
import X.C1128420fMT;
import X.C1128560fMh;
import X.C1129690fOW;
import X.C1129790fOg;
import X.C1131490fRQ;
import X.C1138670fd0;
import X.C817760Vvn;
import X.InterfaceC1126360fJ9;
import X.InterfaceC1126390fJC;
import X.InterfaceC1126420fJF;
import X.InterfaceC1128650fMq;
import X.InterfaceC1128660fMr;
import X.InterfaceC1129480fOB;
import X.InterfaceC1129700fOX;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS33S0000000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent$submitTask$1;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS10S1200100_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShoppingAllowanceAwardPipeline extends C1128370fMO implements InterfaceC1129480fOB, InterfaceC1129700fOX {
    public final List<InterfaceC1129700fOX> b = new ArrayList();
    public final String c = "ShoppingAllowanceAwardPipeline";

    @Override // X.InterfaceC1129480fOB
    public final void LJI(WatchVideoTaskComponent$submitTask$1 watchVideoTaskComponent$submitTask$1, JsonObject jsonObject) {
    }

    @Override // X.InterfaceC1129480fOB
    public final void LIZ() {
        String enterFrom;
        ALog.i(this.c, "startAward");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
        if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
            enterFrom = "";
        }
        C1138670fd0 c1138670fd0 = C1138670fd0.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(Scene.SCENE_SERVICE, enterFrom);
        c1138670fd0.postAllowanceWatchTaskDone(jsonObject).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS10S1200100_25(enterFrom, jCurrentTimeMillis, this, (InterfaceC1129700fOX) null, 3), 158), new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(this, (InterfaceC1129700fOX) null, jCurrentTimeMillis, 9), 158));
    }

    @Override // X.InterfaceC1129480fOB
    public final void LJIJJLI(InterfaceC1129700fOX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
    }

    @Override // X.InterfaceC1129480fOB
    public final void LIZLLL(DoneReadAwardType awardType, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(awardType, "awardType");
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLJ(Throwable t2, DoneReadAwardType awardType) {
        C1128420fMT c1128420fMTLLZLLLL;
        InterfaceC1128650fMq interfaceC1128650fMq;
        InterfaceC1128660fMr interfaceC1128660fMr;
        C1128420fMT c1128420fMTLLZLLLL2;
        InterfaceC1128650fMq interfaceC1128650fMq2;
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResultFailed ");
        sb.append(t2.getMessage());
        ALog.i(str, StringBuilderCache.release(sb));
        C1128560fMh c1128560fMhLJFF = LJFF();
        InterfaceC1126390fJC interfaceC1126390fJCLLZZ = null;
        if (c1128560fMhLJFF != null) {
            interfaceC1126390fJCLLZZ = c1128560fMhLJFF.getTopView();
        }
        if ((interfaceC1126390fJCLLZZ instanceof InterfaceC1128660fMr) && (interfaceC1128660fMr = (InterfaceC1128660fMr) interfaceC1126390fJCLLZZ) != null) {
            C1128560fMh c1128560fMhLJFF2 = LJFF();
            if (c1128560fMhLJFF2 != null && (c1128420fMTLLZLLLL2 = c1128560fMhLJFF2.LLZLLLL()) != null && (interfaceC1128650fMq2 = c1128420fMTLLZLLLL2.LJ) != null) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b3c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                C1129790fOg c1129790fOg = new C1129790fOg(true, true, null, strLJFF, new C1129690fOW(0), null, 153);
                c1129790fOg.LJIIIIZZ = true;
                interfaceC1128650fMq2.LJIJI(c1129790fOg, interfaceC1128660fMr, new AObjectS33S0000000_25(1));
                return;
            }
            return;
        }
        C1128560fMh c1128560fMhLJFF3 = LJFF();
        if (c1128560fMhLJFF3 != null && (c1128420fMTLLZLLLL = c1128560fMhLJFF3.LLZLLLL()) != null && (interfaceC1128650fMq = c1128420fMTLLZLLLL.LJ) != null) {
            interfaceC1128650fMq.LJIIJJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    @Override // X.InterfaceC1129700fOX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(java.lang.Object r14, com.ss.android.ugc.pendant.pipeline.DoneReadAwardType r15) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAwardPipeline.LLLLLL(java.lang.Object, com.ss.android.ugc.pendant.pipeline.DoneReadAwardType):void");
    }

    public final void LJIL(Throwable th, InterfaceC1129700fOX interfaceC1129700fOX, long j) {
        String enterFrom;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invokeRequestFailed ");
        sb.append(th.getMessage());
        ALog.i(str, StringBuilderCache.release(sb));
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
        if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
            enterFrom = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message");
        sb2.append(th.getMessage());
        String failMessage = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", "failed");
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("fail_msg", failMessage);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/ug/lite/allowance/done/read");
        eventMapBuilderNewBuilder.appendParam("page_name", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_shopping_lite_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "reportAllowanceTaskDownRequestFailedEvent", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "0");
        C1131490fRQ.LJII = 30;
        Lazy lazy = PolarisKevaHelper.LIZ;
        PolarisKevaHelper.LIZJ("key_loop_duration", C1131490fRQ.LJII);
        C1128350fMM.LIZ.LIZIZ(AFLambdaS383S0000000_25.get$arr$(639));
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC1129700fOX) it.next()).LLLLJ(th, DoneReadAwardType.NORMAL);
        }
        if (interfaceC1129700fOX != null) {
            ((ArrayList) this.b).remove(interfaceC1129700fOX);
        }
    }
}
