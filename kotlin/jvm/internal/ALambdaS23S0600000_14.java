package kotlin.jvm.internal;

import X.C587150Mti;
import X.C588390Mvi;
import X.C588400Mvj;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class ALambdaS23S0600000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0600000_14 aLambdaS23S0600000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LIZJ++;
        } else {
            ECFMPLynxLoadResult eCFMPLynxLoadResult = (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0;
            eCFMPLynxLoadResult.LIZLLL++;
            ((ArrayList) eCFMPLynxLoadResult.LJIIJ).add(((ECLynxCardHolder) ((BaseViewHolder) aLambdaS23S0600000_14.l4)).z.LIZ());
        }
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS23S0600000_14.l3;
        long j = longRef.element;
        ECHybridRecyclerView eCHybridRecyclerView = (ECHybridRecyclerView) aLambdaS23S0600000_14.l5;
        ECLynxCardHolder eCLynxCardHolder = (ECLynxCardHolder) ((BaseViewHolder) aLambdaS23S0600000_14.l4);
        eCHybridRecyclerView.getClass();
        longRef.element = j + ECHybridRecyclerView.LJJIFFI(eCLynxCardHolder);
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS23S0600000_14.l2;
        long j2 = longRef2.element;
        ECHybridRecyclerView eCHybridRecyclerView2 = (ECHybridRecyclerView) aLambdaS23S0600000_14.l5;
        ECLynxCardHolder eCLynxCardHolder2 = (ECLynxCardHolder) ((BaseViewHolder) aLambdaS23S0600000_14.l4);
        eCHybridRecyclerView2.getClass();
        longRef2.element = j2 + ECHybridRecyclerView.LJJII(eCLynxCardHolder2);
        ECFMPLynxLoadResult eCFMPLynxLoadResult2 = (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0;
        if (eCFMPLynxLoadResult2.LIZLLL + eCFMPLynxLoadResult2.LIZJ == eCFMPLynxLoadResult2.LIZIZ) {
            eCFMPLynxLoadResult2.LJ = ((Ref.LongRef) aLambdaS23S0600000_14.l3).element;
            eCFMPLynxLoadResult2.LJFF = ((Ref.LongRef) aLambdaS23S0600000_14.l2).element;
            eCFMPLynxLoadResult2.LJIIIZ = ((Ref.BooleanRef) aLambdaS23S0600000_14.l1).element;
            ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).LJJJJLI(System.currentTimeMillis(), (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0600000_14 aLambdaS23S0600000_14, Object obj) {
        BaseViewHolder viewHolder = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder.getCatchNoBind()) {
            ((Ref.BooleanRef) aLambdaS23S0600000_14.l1).element = true;
        }
        if (viewHolder instanceof ECLynxCardHolder) {
            ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2).LIZIZ++;
            ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LIZIZ++;
            ECLynxCardHolder eCLynxCardHolder = (ECLynxCardHolder) viewHolder;
            int i = C588400Mvj.LIZ[eCLynxCardHolder.y.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2).LIZLLL++;
                        ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LIZLLL++;
                        if (viewHolder.getCatchNoBind()) {
                            C588390Mvi c588390Mvi = eCLynxCardHolder.z;
                            c588390Mvi.LIZJ = -1000;
                            c588390Mvi.LIZLLL = "lynx card didn't start load,catch noBind";
                        } else {
                            C588390Mvi c588390Mvi2 = eCLynxCardHolder.z;
                            c588390Mvi2.LIZJ = -1000;
                            c588390Mvi2.LIZLLL = "lynx card didn't start load";
                        }
                        ((ArrayList) ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2).LJIIJ).add(eCLynxCardHolder.z.LIZ());
                        ((ArrayList) ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LJIIJ).add(eCLynxCardHolder.z.LIZ());
                        Ref.LongRef longRef = (Ref.LongRef) aLambdaS23S0600000_14.l4;
                        long j = longRef.element;
                        ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                        longRef.element = j + ECHybridRecyclerView.LJJIFFI(eCLynxCardHolder);
                    } else {
                        ECFMPLynxLoadResult eCFMPLynxLoadResult = (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2;
                        eCFMPLynxLoadResult.LIZLLL++;
                        ((ArrayList) eCFMPLynxLoadResult.LJIIJ).add(eCLynxCardHolder.z.LIZ());
                        ((ArrayList) eCLynxCardHolder.H).add(new ALambdaS23S0600000_14((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0, viewHolder, (Ref.LongRef) aLambdaS23S0600000_14.l4, (ECHybridRecyclerView) aLambdaS23S0600000_14.l5, (Ref.LongRef) aLambdaS23S0600000_14.l3, (Ref.BooleanRef) aLambdaS23S0600000_14.l1, 0));
                    }
                } else {
                    ECFMPLynxLoadResult eCFMPLynxLoadResult2 = (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2;
                    eCFMPLynxLoadResult2.LIZLLL++;
                    ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LIZLLL++;
                    ((ArrayList) eCFMPLynxLoadResult2.LJIIJ).add(eCLynxCardHolder.z.LIZ());
                    ((ArrayList) ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LJIIJ).add(eCLynxCardHolder.z.LIZ());
                    Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS23S0600000_14.l4;
                    long j2 = longRef2.element;
                    ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                    longRef2.element = j2 + ECHybridRecyclerView.LJJIFFI(eCLynxCardHolder);
                    Ref.LongRef longRef3 = (Ref.LongRef) aLambdaS23S0600000_14.l3;
                    long j3 = longRef3.element;
                    ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                    longRef3.element = j3 + ECHybridRecyclerView.LJJII(eCLynxCardHolder);
                }
            } else {
                ECFMPLynxLoadResult eCFMPLynxLoadResult3 = (ECFMPLynxLoadResult) aLambdaS23S0600000_14.l2;
                eCFMPLynxLoadResult3.LIZJ++;
                ((ECFMPLynxLoadResult) aLambdaS23S0600000_14.l0).LIZJ++;
                ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                Integer numP2 = eCLynxCardHolder.p2();
                if (numP2 != null && numP2.intValue() >= 1) {
                    int iIntValue = numP2.intValue();
                    C587150Mti record = eCLynxCardHolder.f5310J;
                    Intrinsics.checkNotNullParameter(record, "record");
                    if (iIntValue == 51013) {
                        ECFMPLynxLoadResult.LIZ(eCFMPLynxLoadResult3.LJI, record);
                    } else {
                        ECFMPLynxLoadResult.LIZ(eCFMPLynxLoadResult3.LJII, record);
                    }
                }
                Ref.LongRef longRef4 = (Ref.LongRef) aLambdaS23S0600000_14.l4;
                long j4 = longRef4.element;
                ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                longRef4.element = j4 + ECHybridRecyclerView.LJJIFFI(eCLynxCardHolder);
                Ref.LongRef longRef5 = (Ref.LongRef) aLambdaS23S0600000_14.l3;
                long j5 = longRef5.element;
                ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).getClass();
                longRef5.element = j5 + ECHybridRecyclerView.LJJII(eCLynxCardHolder);
            }
        }
        ECHybridListItemVO itemData = viewHolder.getItemData();
        if (itemData != null && itemData.k) {
            ((ECHybridRecyclerView) aLambdaS23S0600000_14.l5).B.add(viewHolder);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0600000_14(ECFMPLynxLoadResult eCFMPLynxLoadResult, BaseViewHolder baseViewHolder, Ref.LongRef longRef, ECHybridRecyclerView eCHybridRecyclerView, Ref.LongRef longRef2, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCFMPLynxLoadResult;
        this.l4 = baseViewHolder;
        this.l3 = longRef;
        this.l5 = eCHybridRecyclerView;
        this.l2 = longRef2;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0600000_14(Ref.BooleanRef booleanRef, ECFMPLynxLoadResult eCFMPLynxLoadResult, ECFMPLynxLoadResult eCFMPLynxLoadResult2, ECHybridRecyclerView eCHybridRecyclerView, Ref.LongRef longRef, Ref.LongRef longRef2, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l2 = eCFMPLynxLoadResult;
        this.l0 = eCFMPLynxLoadResult2;
        this.l5 = eCHybridRecyclerView;
        this.l4 = longRef;
        this.l3 = longRef2;
    }
}
