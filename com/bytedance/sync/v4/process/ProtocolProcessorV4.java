package com.bytedance.sync.v4.process;

import X.InterfaceC20312514Tg;
import X.InterfaceC20335214ap;
import X.InterfaceC20335314aq;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.process.ProtocolProcessorV4;
import com.bytedance.sync.v4.protocal.BsyncHeader;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Ctrl;
import com.bytedance.sync.v4.protocal.Flag;
import com.bytedance.sync.v4.protocal.Reason;
import com.bytedance.sync.v4.protocal.Version;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ProtocolProcessorV4 implements InterfaceC20312514Tg {
    public final Context LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public ProtocolProcessorV4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "[ProtocolProcessorV4] ";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(81));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 117));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(79));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(82));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(80));
    }

    @Override // X.InterfaceC20312514Tg
    public final void LIZ(final int i, final BsyncProtocol bsyncProtocol) {
        Runnable runnable = new Runnable() { // from class: X.14am
            @Override // java.lang.Runnable
            public final void run() {
                ProtocolProcessorV4 this$0 = this.a;
                BsyncProtocol bsyncProtocol2 = bsyncProtocol;
                int i2 = i;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this$0.LIZIZ);
                sb.append("receive package -> ");
                sb.append(bsyncProtocol2);
                C20332614aP.LIZJ(StringBuilderCache.release(sb));
                if (bsyncProtocol2 == null) {
                    C20332614aP.LIZJ(Intrinsics.stringPlus(this$0.LIZIZ, "protocol is null"));
                    return;
                }
                BsyncHeader bsyncHeader = bsyncProtocol2.header;
                if (bsyncHeader == null) {
                    C20332614aP.LIZIZ(Intrinsics.stringPlus(this$0.LIZIZ, "header is null"));
                    return;
                }
                if (bsyncHeader.version != Version.V4) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this$0.LIZIZ);
                    sb2.append("version is ");
                    sb2.append(bsyncProtocol2.header.version);
                    sb2.append(", ignore");
                    C20332614aP.LIZIZ(StringBuilderCache.release(sb2));
                    return;
                }
                Reason reason = bsyncHeader.reason;
                if (reason != null && reason != Reason.Def) {
                    try {
                        for (Object obj : (List) this$0.LJFF.getValue()) {
                            Reason reason2 = bsyncProtocol2.header.reason;
                            Intrinsics.checkNotNullExpressionValue(reason2, "protocol.header.reason");
                            if (((InterfaceC20335314aq) obj).LIZ(reason2)) {
                                BsyncHeader bsyncHeader2 = bsyncProtocol2.header;
                                Intrinsics.checkNotNullExpressionValue(bsyncHeader2, "protocol.header");
                                List<BsyncTopic> list = bsyncProtocol2.topics;
                                Intrinsics.checkNotNullExpressionValue(list, "protocol.topics");
                                ((InterfaceC20335314aq) obj).LIZIZ(bsyncHeader2, list);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.ProtocolProcessorV4", "dispatchByReason", "java/lang/Throwable", ProfileManager.VERSION);
                        C20332614aP.LIZIZ(Intrinsics.stringPlus("dispatch by reason err: ", th));
                    }
                }
                Ctrl ctrl = bsyncProtocol2.header.ctrl;
                if (ctrl != null && ctrl != Ctrl.Default) {
                    for (InterfaceC20335314aq interfaceC20335314aq : (List) this$0.LJ.getValue()) {
                        Ctrl ctrl2 = bsyncProtocol2.header.ctrl;
                        Intrinsics.checkNotNullExpressionValue(ctrl2, "protocol.header.ctrl");
                        if (interfaceC20335314aq.LIZ(ctrl2)) {
                            BsyncHeader bsyncHeader3 = bsyncProtocol2.header;
                            Intrinsics.checkNotNullExpressionValue(bsyncHeader3, "protocol.header");
                            List<BsyncTopic> list2 = bsyncProtocol2.topics;
                            Intrinsics.checkNotNullExpressionValue(list2, "protocol.topics");
                            interfaceC20335314aq.LIZIZ(bsyncHeader3, list2);
                            return;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                List<BsyncTopic> list3 = bsyncProtocol2.topics;
                if (list3 != null && !list3.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    List<BsyncTopic> list4 = bsyncProtocol2.topics;
                    Intrinsics.checkNotNullExpressionValue(list4, "protocol.topics");
                    for (BsyncTopic bsyncTopic : list4) {
                        if (bsyncTopic.flag == Flag.Sync) {
                            arrayList.add(bsyncTopic);
                        } else {
                            arrayList2.add(bsyncTopic);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Flag flag = ((BsyncTopic) CollectionsKt___CollectionsKt.first((List) arrayList)).flag;
                        Intrinsics.checkNotNullExpressionValue(flag, "syncFlagTopic.first().flag");
                        BsyncHeader bsyncHeader4 = bsyncProtocol2.header;
                        Intrinsics.checkNotNullExpressionValue(bsyncHeader4, "protocol.header");
                        this$0.LIZIZ(i2, flag, bsyncHeader4, arrayList);
                    }
                    List<BsyncTopic> list5 = bsyncProtocol2.topics;
                    Intrinsics.checkNotNullExpressionValue(list5, "protocol.topics");
                    Flag flag2 = ((BsyncTopic) CollectionsKt___CollectionsKt.first((List) list5)).flag;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        BsyncTopic bsyncTopic2 = (BsyncTopic) it.next();
                        if (bsyncTopic2.flag == flag2) {
                            arrayList3.add(bsyncTopic2);
                        } else {
                            if (flag2 != null && !arrayList3.isEmpty()) {
                                BsyncHeader bsyncHeader5 = bsyncProtocol2.header;
                                Intrinsics.checkNotNullExpressionValue(bsyncHeader5, "protocol.header");
                                this$0.LIZIZ(i2, flag2, bsyncHeader5, arrayList3);
                            }
                            arrayList3 = new ArrayList();
                            arrayList3.add(bsyncTopic2);
                            flag2 = bsyncTopic2.flag;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        return;
                    }
                    Intrinsics.checkNotNull(flag2);
                    BsyncHeader bsyncHeader6 = bsyncProtocol2.header;
                    Intrinsics.checkNotNullExpressionValue(bsyncHeader6, "protocol.header");
                    this$0.LIZIZ(i2, flag2, bsyncHeader6, arrayList3);
                    return;
                }
                C20332614aP.LIZJ(Intrinsics.stringPlus(this$0.LIZIZ, "topics is null"));
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), ((Handler) this.LJI.getValue()).getLooper())) {
            runnable.run();
        } else {
            ((Handler) this.LJI.getValue()).post(runnable);
        }
    }

    public final void LIZIZ(int i, Flag flag, BsyncHeader bsyncHeader, List<BsyncTopic> list) {
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC20335314aq interfaceC20335314aq = (InterfaceC20335314aq) it.next();
            if (interfaceC20335314aq.LIZ(flag)) {
                interfaceC20335314aq.LIZIZ(bsyncHeader, list);
                break;
            }
        }
        for (InterfaceC20335214ap interfaceC20335214ap : (List) this.LIZLLL.getValue()) {
            if (interfaceC20335214ap.LIZ(flag)) {
                interfaceC20335214ap.LIZIZ(i, bsyncHeader, list);
            }
        }
    }
}
