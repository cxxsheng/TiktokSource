package kotlin.jvm.internal;

import X.C948680agZ;
import X.C949150ahK;
import X.C950530ajY;
import X.InterfaceC500170Jci;
import X.InterfaceC949780aiL;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxElementImpl;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS41S0301000_22 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0aiL, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0301000_22 aLambdaS41S0301000_22, Object obj) {
        ?? disposable = (InterfaceC949780aiL) obj;
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        ((Ref.ObjectRef) aLambdaS41S0301000_22.l0).element = disposable;
        return (RxElementImpl) RelaxFrameworkKt.LJJIJIIJI(new ALambdaS114S0201000_22((Function2) aLambdaS41S0301000_22.l2, (Function2<Object, ? super Integer, ? extends InterfaceC500170Jci>) aLambdaS41S0301000_22.l1, (ArrayList<Object>) aLambdaS41S0301000_22.i3, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0301000_22 aLambdaS41S0301000_22, Object obj) {
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer;
        int size;
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer2;
        ArrayList<C948680agZ> paidLive;
        C949150ahK res = (C949150ahK) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.LIZ() != null) {
            C948680agZ c948680agZ = (C948680agZ) aLambdaS41S0301000_22.l0;
            ArrayList arrayList = null;
            if (c948680agZ != null && c948680agZ.LJIIIIZZ() != null) {
                C948680agZ c948680agZ2 = (C948680agZ) aLambdaS41S0301000_22.l0;
                Intrinsics.checkNotNull(c948680agZ2);
                if (!Intrinsics.areEqual(c948680agZ2.LJIIIIZZ(), res.LIZ()) && (hTSLivePaidLiveContainer = (HTSLivePaidLiveContainer) ((Function0) aLambdaS41S0301000_22.l1).invoke()) != null) {
                    ArrayList<C948680agZ> paidLive2 = hTSLivePaidLiveContainer.getPaidLive();
                    if (paidLive2 != null) {
                        size = paidLive2.size();
                    } else {
                        size = 0;
                    }
                    if (size > aLambdaS41S0301000_22.i3 && (hTSLivePaidLiveContainer2 = (HTSLivePaidLiveContainer) C950530ajY.LIZJ(hTSLivePaidLiveContainer)) != 0 && (paidLive = hTSLivePaidLiveContainer2.getPaidLive()) != null && paidLive.get(aLambdaS41S0301000_22.i3) != null) {
                        C948680agZ c948680agZ3 = (C948680agZ) aLambdaS41S0301000_22.l0;
                        Intrinsics.checkNotNull(c948680agZ3);
                        final C948680agZ c948680agZ4 = (C948680agZ) C950530ajY.LIZJ(c948680agZ3);
                        if (c948680agZ4 != null) {
                            c948680agZ4.LJIJJLI(res.LIZ());
                            Intrinsics.checkNotNull(hTSLivePaidLiveContainer2);
                            ArrayList<C948680agZ> paidLive3 = hTSLivePaidLiveContainer2.getPaidLive();
                            if (paidLive3 != null) {
                                final int i = aLambdaS41S0301000_22.i3;
                                Function2<C948680agZ, Integer, C948680agZ> function2 = new Function2<C948680agZ, Integer, C948680agZ>() { // from class: com.bytedance.android.dynamic.IndexKt$LiveDynamicApp$1$2$1$variable11$1$1$newArr$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ C948680agZ invoke(C948680agZ c948680agZ5, Integer num) {
                                        C948680agZ item = c948680agZ5;
                                        int iIntValue = num.intValue();
                                        Intrinsics.checkNotNullParameter(item, "item");
                                        Intrinsics.checkNotNullParameter(IntCompanionObject.INSTANCE, "<this>");
                                        if (iIntValue == i) {
                                            return c948680agZ4;
                                        }
                                        return item;
                                    }
                                };
                                arrayList = new ArrayList();
                                int size2 = paidLive3.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    arrayList.add(function2.invoke(paidLive3.get(i2), Integer.valueOf(i2)));
                                }
                            }
                            hTSLivePaidLiveContainer2.setPaidLive(arrayList);
                            ((Function1) aLambdaS41S0301000_22.l2).invoke(new ALambdaS906S0100000_22(hTSLivePaidLiveContainer2, 21));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0301000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC949780aiL> objectRef2, Function2<Object, ? super Integer, ? extends InterfaceC500170Jci> function2, ArrayList<Object> arrayList, int i) {
        super(1);
        this.$t = i;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = function2;
        this.i3 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0301000_22(C948680agZ c948680agZ, C948680agZ c948680agZ2, Function0<HTSLivePaidLiveContainer> function0, int i, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c948680agZ;
        this.l1 = c948680agZ2;
        this.i3 = function0;
        this.l2 = i;
    }
}
