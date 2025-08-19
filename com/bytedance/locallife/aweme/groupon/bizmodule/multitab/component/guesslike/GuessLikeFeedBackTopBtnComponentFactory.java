package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.AbstractC982660bZN;
import X.C982670bZO;
import X.C983210baG;
import X.InterfaceC984800bcp;
import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedBackTopBtnComponentFactory implements IGuessLikeFeedComponentFactory {
    public static GuessLikeFeedBackTopBtnComponentFactory LIZJ() {
        return new GuessLikeFeedBackTopBtnComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final String getId() {
        return "GrouponFeedBackTopBtnComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final int priority() {
        return C983210baG.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final void LIZ(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final InterfaceC984800bcp LIZIZ(final C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982660bZN(feedContext) { // from class: X.0bca
            public Integer h;
            public Integer i;
            public Integer j;
            public Direction k;
            public boolean l;

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                InterfaceC982730bZU interfaceC982730bZUDq = this.a.LJIIJJI.Dq();
                if (interfaceC982730bZUDq != null) {
                    interfaceC982730bZUDq.LJLZ(new ASListenerS14S0100000_23(this, 4));
                }
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LIZ() {
                C984690bce c984690bce;
                if (this.l) {
                    Integer num = this.h;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        C984690bce c984690bce2 = this.a.LIZJ;
                        if (c984690bce2 != null) {
                            c984690bce2.bl1(iIntValue);
                        }
                    }
                    Integer num2 = this.i;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        C984690bce c984690bce3 = this.a.LIZJ;
                        if (c984690bce3 != null) {
                            c984690bce3.Zk1(iIntValue2);
                        }
                    }
                    Integer num3 = this.j;
                    if (num3 != null) {
                        int iIntValue3 = num3.intValue();
                        C984690bce c984690bce4 = this.a.LIZJ;
                        if (c984690bce4 != null) {
                            c984690bce4.al1(iIntValue3);
                        }
                    }
                    Direction direction = this.k;
                    if (direction != null && (c984690bce = this.a.LIZJ) != null) {
                        c984690bce.d.setValue(direction);
                        return;
                    }
                    return;
                }
                C984690bce c984690bce5 = this.a.LIZJ;
                if (c984690bce5 == null) {
                    return;
                }
                c984690bce5.reset();
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LIZJ() {
                Integer value;
                Integer value2;
                Integer value3;
                MutableLiveData<Direction> mutableLiveData;
                MutableLiveData<Integer> mutableLiveData2;
                MutableLiveData<Integer> mutableLiveData3;
                MutableLiveData<Integer> mutableLiveData4;
                C984690bce c984690bce = this.a.LIZJ;
                Direction value4 = null;
                if (c984690bce != null && (mutableLiveData4 = c984690bce.b) != null) {
                    value = mutableLiveData4.getValue();
                } else {
                    value = null;
                }
                this.h = value;
                C984690bce c984690bce2 = this.a.LIZJ;
                if (c984690bce2 != null && (mutableLiveData3 = c984690bce2.c) != null) {
                    value2 = mutableLiveData3.getValue();
                } else {
                    value2 = null;
                }
                this.i = value2;
                C984690bce c984690bce3 = this.a.LIZJ;
                if (c984690bce3 != null && (mutableLiveData2 = c984690bce3.a) != null) {
                    value3 = mutableLiveData2.getValue();
                } else {
                    value3 = null;
                }
                this.j = value3;
                C984690bce c984690bce4 = this.a.LIZJ;
                if (c984690bce4 != null && (mutableLiveData = c984690bce4.d) != null) {
                    value4 = mutableLiveData.getValue();
                }
                this.k = value4;
                this.l = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJIJLIJ(boolean z) {
                C984690bce c984690bce = this.a.LIZJ;
                if (c984690bce != null) {
                    c984690bce.bl1(0);
                }
            }
        };
    }
}
