package kotlin.jvm.internal;

import X.C05I4;
import X.C0MPV;
import X.C1710570uVQ;
import X.C581680Mkt;
import X.C581700Mkv;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710700uVd;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.PaneViewCreator;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS69S0301000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createItemView no cache inflate view layoutId=");
        sb.append(aLambdaS69S0301000_34.i3);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
        PaneViewCreator paneViewCreator = (PaneViewCreator) aLambdaS69S0301000_34.l2;
        Context context = (Context) aLambdaS69S0301000_34.l0;
        ViewGroup viewGroup = (ViewGroup) aLambdaS69S0301000_34.l1;
        int i = aLambdaS69S0301000_34.i3;
        paneViewCreator.getClass();
        return PaneViewCreator.LIZLLL(context, i, viewGroup);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPageView no cache inflate view layoutId=");
        sb.append(aLambdaS69S0301000_34.i3);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
        PaneViewCreator paneViewCreator = (PaneViewCreator) aLambdaS69S0301000_34.l2;
        Context context = (Context) aLambdaS69S0301000_34.l0;
        ViewGroup viewGroup = (ViewGroup) aLambdaS69S0301000_34.l1;
        int i = aLambdaS69S0301000_34.i3;
        paneViewCreator.getClass();
        return PaneViewCreator.LIZLLL(context, i, viewGroup);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        List list = (List) aLambdaS69S0301000_34.l0;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).beforeBind((C581680Mkt) obj, i, list2);
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        List list = (List) aLambdaS69S0301000_34.l0;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).bindState((C581680Mkt) obj, i, list2);
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        List list = (List) aLambdaS69S0301000_34.l0;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).afterBind((C581680Mkt) obj, i, list2);
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView no cache inflate view layoutId=");
        sb.append(aLambdaS69S0301000_34.i3);
        IMLog.LIZIZ("PaneViewCreator", StringBuilderCache.release(sb));
        PaneViewCreator paneViewCreator = (PaneViewCreator) aLambdaS69S0301000_34.l2;
        Context context = (Context) aLambdaS69S0301000_34.l0;
        ViewGroup viewGroup = (ViewGroup) aLambdaS69S0301000_34.l1;
        int i = aLambdaS69S0301000_34.i3;
        paneViewCreator.getClass();
        return PaneViewCreator.LIZLLL(context, i, viewGroup);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).enableRefresh(false);
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).syncUpdateEnqueued(aLambdaS69S0301000_34.i3, ((BasicCellInteract) aLambdaS69S0301000_34.l2).LJIIZILJ(), (List) aLambdaS69S0301000_34.l1);
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).enableRefresh(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS69S0301000_34.i3);
        sb.append(", cell = ");
        sb.append((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0);
        C0MPV.LIZ("CellPerf/beforeBind/payload", StringBuilderCache.release(sb), new ALambdaS69S0301000_34((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0, (InterfaceC1710700uVd<?>) aLambdaS69S0301000_34.i3, (int) aLambdaS69S0301000_34.l2, (BasicCellInteract) aLambdaS69S0301000_34.l1, (List<Object>) 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).enableRefresh(false);
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).syncUpdateEnqueued(aLambdaS69S0301000_34.i3, ((BasicCellInteract) aLambdaS69S0301000_34.l2).LJIIZILJ(), (List) aLambdaS69S0301000_34.l1);
        ((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0).enableRefresh(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS69S0301000_34.i3);
        sb.append(", cell = ");
        sb.append((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0);
        C0MPV.LIZ("CellPerf/beforeBind", StringBuilderCache.release(sb), new ALambdaS69S0301000_34((InterfaceC1710700uVd) aLambdaS69S0301000_34.l0, (InterfaceC1710700uVd<?>) aLambdaS69S0301000_34.i3, (int) aLambdaS69S0301000_34.l2, (BasicCellInteract) aLambdaS69S0301000_34.l1, (List<Object>) 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        List list = (List) aLambdaS69S0301000_34.l0;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).beforeBind((C581680Mkt) obj, i, list2);
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        List list = (List) aLambdaS69S0301000_34.l0;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).afterBind((C581680Mkt) obj, i, list2);
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS69S0301000_34 aLambdaS69S0301000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS69S0301000_34.i3);
        C0MPV.LIZ("CellPerf/total/bindState/before/bind", StringBuilderCache.release(sb), new ALambdaS69S0301000_34((List) aLambdaS69S0301000_34.l0, (List<C581680Mkt<C05I4>>) aLambdaS69S0301000_34.l2, (C1710570uVQ) aLambdaS69S0301000_34.i3, (int) aLambdaS69S0301000_34.l1, (List<Object>) 7));
        List list = (List) aLambdaS69S0301000_34.l0;
        List<? extends Object> list2 = (List) aLambdaS69S0301000_34.l1;
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS69S0301000_34.l2;
        int i = aLambdaS69S0301000_34.i3;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C581680Mkt<C05I4> c581680Mkt = (C581680Mkt) obj;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof C581700Mkv) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C581700Mkv) next).LIZ, c581680Mkt.LIZ.getClass())) {
                    arrayList2.add(next);
                }
            }
            if (!arrayList2.isEmpty()) {
                ((InterfaceC1710670uVa) ((ArrayList) c1710570uVQ.l).get(i2)).bindState(c581680Mkt, i, list2);
            }
            i2 = i3;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("position = ");
        sb2.append(aLambdaS69S0301000_34.i3);
        C0MPV.LIZ("CellPerf/total/bindState/after/bind", StringBuilderCache.release(sb2), new ALambdaS69S0301000_34((List) aLambdaS69S0301000_34.l0, (List<C581680Mkt<C05I4>>) aLambdaS69S0301000_34.l2, (C1710570uVQ) aLambdaS69S0301000_34.i3, (int) aLambdaS69S0301000_34.l1, (List<Object>) 8));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0301000_34(int i, PaneViewCreator paneViewCreator, Context context, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.l2 = paneViewCreator;
        this.l0 = context;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S0301000_34(int i, int i2, List<C581680Mkt<C05I4>> list, C1710570uVQ c1710570uVQ, List<Object> list2) {
        super(0);
        this.$t = list2;
        this.i3 = i;
        this.l0 = i2;
        this.l2 = list;
        this.l1 = c1710570uVQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S0301000_34(int i, int i2, InterfaceC1710700uVd<?> interfaceC1710700uVd, BasicCellInteract basicCellInteract, List<Object> list) {
        super(0);
        this.$t = list;
        this.i3 = i;
        this.l0 = i2;
        this.l2 = interfaceC1710700uVd;
        this.l1 = basicCellInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S0301000_34(InterfaceC1710700uVd interfaceC1710700uVd, InterfaceC1710700uVd<?> interfaceC1710700uVd2, int i, BasicCellInteract basicCellInteract, List<Object> list) {
        super(0);
        this.$t = list;
        this.l0 = interfaceC1710700uVd;
        this.i3 = interfaceC1710700uVd2;
        this.l2 = i;
        this.l1 = basicCellInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S0301000_34(List list, List<C581680Mkt<C05I4>> list2, C1710570uVQ c1710570uVQ, int i, List<Object> list3) {
        super(0);
        this.$t = list3;
        this.l0 = list;
        this.l2 = list2;
        this.i3 = c1710570uVQ;
        this.l1 = i;
    }
}
