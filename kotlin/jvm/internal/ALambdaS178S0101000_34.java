package kotlin.jvm.internal;

import X.C0MPV;
import X.C1710570uVQ;
import X.C1710800uVn;
import X.C1715980ue9;
import X.C1728990uz8;
import X.InterfaceC1710700uVd;
import X.InterfaceC1728980uz7;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.BottomPanleAnimatorManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletMsgBlockStatusManager;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS178S0101000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(int i, C1710570uVQ c1710570uVQ, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c1710570uVQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS178S0101000_34(int i, int i2, SimplePaging<V> simplePaging) {
        super(0);
        this.$t = simplePaging;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(ChatListLogic chatListLogic, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = chatListLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(BulletMsgBlockStatusManager bulletMsgBlockStatusManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bulletMsgBlockStatusManager;
        this.i1 = i;
    }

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
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        ((ChatListLogic) aLambdaS178S0101000_34.l0).updateData2(aLambdaS178S0101000_34.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        ((BlockStatusCellLogic) aLambdaS178S0101000_34.l0).changeBlockBtnStatus(aLambdaS178S0101000_34.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        ((MileStoneViewModel) aLambdaS178S0101000_34.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        ((BasicCellInteract) aLambdaS178S0101000_34.l0).LJIILL(aLambdaS178S0101000_34.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        ((BasicCellInteract) aLambdaS178S0101000_34.l0).LJIILL(aLambdaS178S0101000_34.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        int iLIZ;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = ((InputPanelUI) aLambdaS178S0101000_34.l0).inputPanelView;
        if (softInputResizeFuncLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView = null;
        }
        int i = aLambdaS178S0101000_34.i1;
        BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b;
        if (bottomPanleAnimatorManager != null) {
            iLIZ = bottomPanleAnimatorManager.LIZ(i);
        } else {
            iLIZ = 0;
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = ((InputPanelUI) aLambdaS178S0101000_34.l0).inputPanelView;
        if (softInputResizeFuncLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView = null;
        }
        softInputResizeFuncLayoutView.LIZJ(aLambdaS178S0101000_34.i1, "openEmojiPanel", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        int i = aLambdaS178S0101000_34.i1;
        if (i >= 0) {
            ((ArrayList) ((SimplePaging) aLambdaS178S0101000_34.l0).LJIIL).get(i);
        }
        C1715980ue9 c1715980ue9 = (C1715980ue9) ((SimplePaging) aLambdaS178S0101000_34.l0).LJ;
        c1715980ue9.getClass();
        IMLog.i(c1715980ue9.LIZ.a, "paging dispatchLoadAfter");
        c1715980ue9.LIZ.c.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_name", ((InterfaceC1710700uVd) aLambdaS178S0101000_34.l0).cellName()), TuplesKt.to("position", String.valueOf(aLambdaS178S0101000_34.i1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS178S0101000_34.i1);
        C0MPV.LIZ("CellPerf/total/configBackground", StringBuilderCache.release(sb), new ALambdaS865S0100000_34((C1710570uVQ) aLambdaS178S0101000_34.l0, 417));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        List<Long> list = ImDropMonitor.LIZ;
        return (List) ImDropMonitor.LJ(ActionType.BIND_COLLECT_STATE, new ALambdaS178S0101000_34((CellInteract) aLambdaS178S0101000_34.l0, aLambdaS178S0101000_34.i1, 12), new ALambdaS844S0100000_13((CellInteract) aLambdaS178S0101000_34.l0, 301));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_type", ((AbsContainerUI) aLambdaS178S0101000_34.l0).getContainerName()), TuplesKt.to("position", String.valueOf(aLambdaS178S0101000_34.i1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        InputPanelUI inputPanelUI = (InputPanelUI) aLambdaS178S0101000_34.l0;
        if (inputPanelUI.curPanelType != -2) {
            inputPanelUI.switchPanel(-2, "changeKeyboardHeight", false);
        } else {
            inputPanelUI.setCurPanelType(-2);
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = ((InputPanelUI) aLambdaS178S0101000_34.l0).inputPanelView;
            if (softInputResizeFuncLayoutView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
                softInputResizeFuncLayoutView = null;
            }
            int i = aLambdaS178S0101000_34.i1;
            BottomPanleAnimatorManager bottomPanleAnimatorManager = softInputResizeFuncLayoutView.b;
            if (bottomPanleAnimatorManager != null) {
                bottomPanleAnimatorManager.LIZJ(-2, bottomPanleAnimatorManager.LJIIJ, null, i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_name", ((InterfaceC1710700uVd) aLambdaS178S0101000_34.l0).cellName()), TuplesKt.to("position", String.valueOf(aLambdaS178S0101000_34.i1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_name", ((InterfaceC1710700uVd) aLambdaS178S0101000_34.l0).cellName()), TuplesKt.to("position", String.valueOf(aLambdaS178S0101000_34.i1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        if (SettingsManager.getInstance().getBooleanValue("im_cell_crash_fix_2", true)) {
            BasicCellInteract basicCellInteract = (BasicCellInteract) aLambdaS178S0101000_34.l0;
            Object obj = basicCellInteract.p;
            int i = aLambdaS178S0101000_34.i1;
            synchronized (obj) {
                basicCellInteract.LJJIFFI(i);
            }
        } else {
            ((BasicCellInteract) aLambdaS178S0101000_34.l0).LJJIFFI(aLambdaS178S0101000_34.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS178S0101000_34 aLambdaS178S0101000_34) {
        CellInteract cellInteract = (CellInteract) aLambdaS178S0101000_34.l0;
        int i = aLambdaS178S0101000_34.i1;
        if (cellInteract.d.isEmpty()) {
            if (C1710800uVn.LIZ()) {
                C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS178S0101000_34((BasicCellInteract) cellInteract, i, 8));
                cellInteract.LJJ();
                cellInteract.o.compareAndSet(false, true);
            } else {
                if (cellInteract.f10485m.compareAndSet(false, true)) {
                    C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS178S0101000_34((BasicCellInteract) cellInteract, i, 9));
                    cellInteract.LJJ();
                    cellInteract.o.compareAndSet(false, true);
                }
                while (!cellInteract.o.get()) {
                }
            }
        }
        return cellInteract.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS178S0101000_34 r24) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS178S0101000_34.invoke$16(kotlin.jvm.internal.ALambdaS178S0101000_34):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS178S0101000_34 r15) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS178S0101000_34.invoke$17(kotlin.jvm.internal.ALambdaS178S0101000_34):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(InputPanelUI inputPanelUI, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = inputPanelUI;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(MileStoneViewModel mileStoneViewModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mileStoneViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(CellInteract cellInteract, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cellInteract;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(C1728990uz8 c1728990uz8, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1728990uz8;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS178S0101000_34(InterfaceC1710700uVd interfaceC1710700uVd, InterfaceC1710700uVd<?> interfaceC1710700uVd2, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1710700uVd;
        this.i1 = interfaceC1710700uVd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(BasicCellInteract basicCellInteract, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = basicCellInteract;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(BlockStatusCellLogic blockStatusCellLogic, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = blockStatusCellLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0101000_34(AbsContainerUI absContainerUI, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = absContainerUI;
        this.i1 = i;
    }

    public static final void invoke$preload$0(C1728990uz8 c1728990uz8, int i, Set<? extends InterfaceC1728980uz7> set, int i2, int i3) {
        Pair<Integer, Integer> pairLIZ;
        if (i2 != -1 && i3 != -1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                c1728990uz8.getClass();
                if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ((InterfaceC1728980uz7) obj), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1728980uz7 interfaceC1728980uz7 = (InterfaceC1728980uz7) it.next();
                c1728990uz8.getClass();
                interfaceC1728980uz7.LJ(true);
                ScanStrategy scanStrategyLIZJ = interfaceC1728980uz7.LIZJ(c1728990uz8.LJ);
                if (i > 0) {
                    pairLIZ = scanStrategyLIZJ.LIZ(i2, i3, ScanStrategy.ScanOrientation.DOWN);
                } else {
                    pairLIZ = scanStrategyLIZJ.LIZ(i2, i3, ScanStrategy.ScanOrientation.UP);
                }
                c1728990uz8.LIZ(pairLIZ, interfaceC1728980uz7);
            }
        }
    }
}
