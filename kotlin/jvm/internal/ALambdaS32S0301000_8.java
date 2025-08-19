package kotlin.jvm.internal;

import X.C0FAQ;
import X.C0FK2;
import X.C0FK5;
import X.C0FK7;
import X.C0FKA;
import X.C0FKB;
import X.C0FL7;
import X.C0FRD;
import X.C392650FKy;
import X.C392820FLp;
import X.C393990FQc;
import androidx.collection.MutableObjectIntMap;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.OneDimensionalFocusSearchKt;
import androidx.compose.ui.focus.TwoDimensionalFocusSearchKt;
import androidx.compose.ui.node.LayoutNode;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS32S0301000_8 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0301000_8 aLambdaS32S0301000_8, Object obj) {
        if (obj != ((DerivedSnapshotState) aLambdaS32S0301000_8.l2)) {
            if (obj instanceof C0FRD) {
                int i = ((C393990FQc) aLambdaS32S0301000_8.l0).LIZ;
                MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) aLambdaS32S0301000_8.l1;
                mutableObjectIntMap.set(obj, Math.min(i - aLambdaS32S0301000_8.i3, mutableObjectIntMap.getOrDefault(obj, UserPublishActiveness.INVALID_VALUE)));
            }
            return Unit.INSTANCE;
        }
        "A derived state calculation cannot read itself".toString();
        throw new IllegalStateException("A derived state calculation cannot read itself");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0301000_8 aLambdaS32S0301000_8, Object obj) {
        C0FAQ c0faq = (C0FAQ) obj;
        Boolean boolValueOf = Boolean.valueOf(OneDimensionalFocusSearchKt.LJFF((FocusTargetNode) aLambdaS32S0301000_8.l2, (FocusTargetNode) aLambdaS32S0301000_8.l0, aLambdaS32S0301000_8.i3, (Function1) aLambdaS32S0301000_8.l1));
        if (!boolValueOf.booleanValue() && c0faq.LIZ()) {
            return null;
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0301000_8 aLambdaS32S0301000_8, Object obj) {
        C0FAQ c0faq = (C0FAQ) obj;
        Boolean boolValueOf = Boolean.valueOf(TwoDimensionalFocusSearchKt.LJIIIIZZ((FocusTargetNode) aLambdaS32S0301000_8.l2, (FocusTargetNode) aLambdaS32S0301000_8.l0, aLambdaS32S0301000_8.i3, (Function1) aLambdaS32S0301000_8.l1));
        if (!boolValueOf.booleanValue() && c0faq.LIZ()) {
            return null;
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0301000_8 aLambdaS32S0301000_8, Object obj) {
        boolean zLJFF;
        C0FK7 c0fk7;
        C0FK5 c0fk5;
        boolean z;
        boolean z2;
        FocusTargetNode focusTargetNode = (FocusTargetNode) obj;
        if (Intrinsics.areEqual(focusTargetNode, (FocusTargetNode) aLambdaS32S0301000_8.l1)) {
            return Boolean.FALSE;
        }
        C0FK7 c0fk72 = focusTargetNode.a;
        if (c0fk72.f1548m) {
            C0FK7 c0fk73 = c0fk72.e;
            LayoutNode layoutNodeLJ = C0FK2.LJ(focusTargetNode);
            loop0: while (true) {
                zLJFF = true;
                c0fk7 = null;
                if (layoutNodeLJ == null) {
                    break;
                }
                if ((layoutNodeLJ.x.LJ.d & 1024) != 0) {
                    while (c0fk73 != null) {
                        if ((c0fk73.c & 1024) != 0) {
                            C0FK7 c0fk7LIZJ = c0fk73;
                            C392820FLp c392820FLp = null;
                            while (c0fk7LIZJ != null) {
                                if (c0fk7LIZJ instanceof FocusTargetNode) {
                                    c0fk7 = c0fk7LIZJ;
                                    break loop0;
                                }
                                if ((c0fk7LIZJ.c & 1024) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z && (c0fk7LIZJ instanceof C0FKA)) {
                                    int i = 0;
                                    for (C0FK7 c0fk74 = ((C0FKA) c0fk7LIZJ).o; c0fk74 != null; c0fk74 = c0fk74.f) {
                                        if ((c0fk74.c & 1024) != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            i++;
                                            if (i == 1) {
                                                c0fk7LIZJ = c0fk74;
                                            } else {
                                                if (c392820FLp == null) {
                                                    c392820FLp = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fk7LIZJ != null) {
                                                    c392820FLp.LIZIZ(c0fk7LIZJ);
                                                    c0fk7LIZJ = null;
                                                }
                                                c392820FLp.LIZIZ(c0fk74);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fk7LIZJ = C0FK2.LIZJ(c392820FLp);
                            }
                        }
                        c0fk73 = c0fk73.e;
                    }
                }
                layoutNodeLJ = layoutNodeLJ.LJJI();
                if (layoutNodeLJ != null && (c0fk5 = layoutNodeLJ.x) != null) {
                    c0fk73 = c0fk5.LIZLLL;
                } else {
                    c0fk73 = null;
                }
            }
            if (c0fk7 != null) {
                C0FKB c0fkb = ((FocusOwnerImpl) aLambdaS32S0301000_8.l2).LIZJ;
                int i2 = aLambdaS32S0301000_8.i3;
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS32S0301000_8.l0;
                try {
                    if (c0fkb.LIZJ) {
                        c0fkb.LIZ();
                    }
                    c0fkb.LIZJ = true;
                    int i3 = C0FL7.LIZ[C392650FKy.LJ(focusTargetNode, i2).ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2 && i3 != 3) {
                            if (i3 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            zLJFF = C392650FKy.LJFF(focusTargetNode);
                        } else {
                            booleanRef.element = true;
                        }
                    }
                    return Boolean.valueOf(zLJFF);
                } finally {
                    c0fkb.LIZIZ();
                }
            }
            "Focus search landed at the root.".toString();
            throw new IllegalStateException("Focus search landed at the root.");
        }
        "visitAncestors called on an unattached node".toString();
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0301000_8(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, int i, Ref.BooleanRef booleanRef, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = focusTargetNode;
        this.l2 = focusOwnerImpl;
        this.i3 = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0301000_8(DerivedSnapshotState derivedSnapshotState, DerivedSnapshotState<T> derivedSnapshotState2, C393990FQc c393990FQc, MutableObjectIntMap<C0FRD> mutableObjectIntMap, int i) {
        super(1);
        this.$t = i;
        this.l2 = derivedSnapshotState;
        this.l0 = derivedSnapshotState2;
        this.l1 = c393990FQc;
        this.i3 = mutableObjectIntMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0301000_8(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, FocusTargetNode focusTargetNode3, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        super(1);
        this.$t = function1;
        this.l2 = focusTargetNode;
        this.l0 = focusTargetNode2;
        this.i3 = focusTargetNode3;
        this.l1 = i;
    }
}
