package kotlin.jvm.internal;

import Y.AUListenerS0S0500100_36;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate;
import com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS15S0400100_36 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0400100_36 aLambdaS15S0400100_36) {
        ((XrtcSdkServiceImpl) aLambdaS15S0400100_36.l3).LIZJ().LJJIII(aLambdaS15S0400100_36.j4, (Long) aLambdaS15S0400100_36.l2, aLambdaS15S0400100_36.l1, (Function1) aLambdaS15S0400100_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0400100_36 aLambdaS15S0400100_36) {
        int size = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).b.size();
        if (size != 2) {
            if (size != 3) {
                if (size != 4) {
                    if (size != 5) {
                        if (size == 6) {
                            View viewLJIILIIL = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(4);
                            View viewLJIILIIL2 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(5);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(300L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0500100_36(viewLJIILIIL2, (Ref.IntRef) aLambdaS15S0400100_36.l2, viewLJIILIIL, (GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3, (Function0) aLambdaS15S0400100_36.l0, aLambdaS15S0400100_36.j4, 2));
                            valueAnimatorOfFloat.start();
                        }
                    } else {
                        final View viewLJIILIIL3 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(4);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.setDuration(300L);
                        final GroupMemberDisplayDelegate groupMemberDisplayDelegate = (GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3;
                        final Ref.IntRef intRef = (Ref.IntRef) aLambdaS15S0400100_36.l1;
                        final Function0 function0 = (Function0) aLambdaS15S0400100_36.l0;
                        final long j = aLambdaS15S0400100_36.j4;
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOo
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                Object animatedValue = animator.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                int i = 0;
                                do {
                                    View viewLJIILIIL4 = groupMemberDisplayDelegate.LJIILIIL(i);
                                    if (viewLJIILIIL4 != null) {
                                        viewLJIILIIL4.setScaleY((0.16666667f * fFloatValue) + 0.33333334f);
                                    }
                                    if (i < 2) {
                                        View viewLJIILIIL5 = groupMemberDisplayDelegate.LJIILIIL(i);
                                        if (viewLJIILIIL5 != null) {
                                            float f = intRef.element;
                                            viewLJIILIIL5.setTranslationY(((-0.33333334f) * f) + (0.083333336f * fFloatValue * f));
                                        }
                                    } else {
                                        View viewLJIILIIL6 = groupMemberDisplayDelegate.LJIILIIL(i);
                                        if (viewLJIILIIL6 != null) {
                                            viewLJIILIIL6.setTranslationY(0.25f * fFloatValue * intRef.element);
                                        }
                                    }
                                    float f2 = intRef.element * 0.33333334f;
                                    viewLJIILIIL3.setTranslationY(f2 + (f2 * fFloatValue));
                                    i++;
                                } while (i < 4);
                                if (fFloatValue == 1.0f) {
                                    viewLJIILIIL3.setVisibility(8);
                                    List<C1821510xOM> list = groupMemberDisplayDelegate.b;
                                    long j2 = j;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : list) {
                                        if (((C1821510xOM) obj).LIZ == j2) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    groupMemberDisplayDelegate.b.removeAll(arrayList);
                                    groupMemberDisplayDelegate.LJIILL(null);
                                    function0.invoke();
                                }
                            }
                        });
                        valueAnimatorOfFloat2.start();
                    }
                } else {
                    View viewLJIILIIL4 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(2);
                    View viewLJIILIIL5 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(3);
                    viewLJIILIIL5.setScaleY(0.5f);
                    viewLJIILIIL5.setScaleX(0.5f);
                    viewLJIILIIL5.setTranslationY(((Ref.IntRef) aLambdaS15S0400100_36.l1).element * 0.25f);
                    viewLJIILIIL5.setTranslationX(((Ref.IntRef) aLambdaS15S0400100_36.l2).element * 0.75f);
                    viewLJIILIIL4.setScaleY(0.5f);
                    viewLJIILIIL4.setScaleX(1.0f);
                    viewLJIILIIL4.setTranslationY(((Ref.IntRef) aLambdaS15S0400100_36.l1).element * 0.25f);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(300L);
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS0S0500100_36(viewLJIILIIL5, (Ref.IntRef) aLambdaS15S0400100_36.l2, viewLJIILIIL4, (GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3, (Function0) aLambdaS15S0400100_36.l0, aLambdaS15S0400100_36.j4, 1));
                    valueAnimatorOfFloat3.start();
                }
            } else {
                final View viewLJIILIIL6 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(0);
                final View viewLJIILIIL7 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(1);
                final View viewLJIILIIL8 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(2);
                viewLJIILIIL7.setScaleY(0.5f);
                viewLJIILIIL7.setScaleX(0.5f);
                viewLJIILIIL7.setTranslationY(((Ref.IntRef) aLambdaS15S0400100_36.l1).element * (-0.25f));
                viewLJIILIIL7.setTranslationX(((Ref.IntRef) aLambdaS15S0400100_36.l2).element * 0.75f);
                viewLJIILIIL8.setVisibility(0);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setDuration(300L);
                final Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS15S0400100_36.l2;
                final Ref.IntRef intRef3 = (Ref.IntRef) aLambdaS15S0400100_36.l1;
                final GroupMemberDisplayDelegate groupMemberDisplayDelegate2 = (GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3;
                final Function0 function02 = (Function0) aLambdaS15S0400100_36.l0;
                final long j2 = aLambdaS15S0400100_36.j4;
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOp
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        Object animatedValue = animator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        Object animatedValue2 = animator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        viewLJIILIIL7.setTranslationX((intRef2.element * 0.25f) + ((((Float) animatedValue2).floatValue() * intRef2.element) / 2.0f));
                        View view = viewLJIILIIL6;
                        Object animatedValue3 = animator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        view.setScaleX((((Float) animatedValue3).floatValue() / 2.0f) + 0.5f);
                        viewLJIILIIL6.setTranslationX(intRef2.element * (-0.25f) * (1 - fFloatValue));
                        if (fFloatValue == 1.0f) {
                            viewLJIILIIL7.setScaleY(0.5f);
                            viewLJIILIIL7.setScaleX(1.0f);
                            viewLJIILIIL7.setTranslationY(intRef3.element * 0.25f);
                            viewLJIILIIL7.setTranslationX(0.0f);
                            viewLJIILIIL8.setVisibility(8);
                            List<C1821510xOM> list = groupMemberDisplayDelegate2.b;
                            long j3 = j2;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (((C1821510xOM) obj).LIZ == j3) {
                                    arrayList.add(obj);
                                }
                            }
                            groupMemberDisplayDelegate2.b.removeAll(arrayList);
                            groupMemberDisplayDelegate2.LJIILL(null);
                            function02.invoke();
                        }
                    }
                });
                valueAnimatorOfFloat4.start();
            }
        } else {
            View viewLJIILIIL9 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(0);
            View viewLJIILIIL10 = ((GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3).LJIILIIL(1);
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat5.setDuration(300L);
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS0S0500100_36(viewLJIILIIL10, (Ref.IntRef) aLambdaS15S0400100_36.l1, viewLJIILIIL9, (GroupMemberDisplayDelegate) aLambdaS15S0400100_36.l3, (Function0) aLambdaS15S0400100_36.l0, aLambdaS15S0400100_36.j4, 0));
            valueAnimatorOfFloat5.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS15S0400100_36) (LINE:100859904) kotlin.jvm.internal.ALambdaS15S0400100_36.$t int, block:B:2:0x0000 */
    public ALambdaS15S0400100_36(GroupMemberDisplayDelegate groupMemberDisplayDelegate, GroupMemberDisplayDelegate groupMemberDisplayDelegate2, Ref.IntRef intRef, Ref.IntRef intRef2, Function0<Unit> function0, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l3 = groupMemberDisplayDelegate;
        this.l1 = groupMemberDisplayDelegate2;
        this.l2 = intRef;
        this.l0 = intRef2;
        this.j4 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS15S0400100_36) (LINE:100925447) kotlin.jvm.internal.ALambdaS15S0400100_36.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS15S0400100_36(XrtcSdkServiceImpl xrtcSdkServiceImpl, XrtcSdkServiceImpl xrtcSdkServiceImpl2, long j, Long l, Object obj, Function1<? super Integer, Unit> function1) {
        Object obj2;
        super(0);
        this.$t = function1;
        this.l3 = xrtcSdkServiceImpl;
        this.j4 = xrtcSdkServiceImpl2;
        this.l2 = obj2;
        this.l1 = l;
        this.l0 = obj;
    }
}
