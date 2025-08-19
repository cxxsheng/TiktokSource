package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983200baF;
import X.InterfaceC984800bcp;
import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedBackTopBtnComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedBackTopBtnComponentFactory LIZJ() {
        return new GrouponFeedBackTopBtnComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedBackTopBtnComponent";
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final int priority() {
        return C983200baF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final boolean LIZIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final InterfaceC984800bcp LIZ(final C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982700bZR(feedContext) { // from class: X.0bcb
            public Integer j;
            public Integer k;
            public Integer l;

            /* renamed from: m, reason: collision with root package name */
            public Direction f2767m;
            public boolean n;

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                InterfaceC982730bZU interfaceC982730bZUDq = this.a.LJIILIIL.Dq();
                if (interfaceC982730bZUDq != null) {
                    interfaceC982730bZUDq.LJLZ(new ASListenerS14S0100000_23(this, 15));
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LIZ() {
                C984690bce c984690bce;
                if (this.n) {
                    Integer num = this.j;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        C984690bce c984690bce2 = this.a.LIZLLL;
                        if (c984690bce2 != null) {
                            c984690bce2.bl1(iIntValue);
                        }
                    }
                    Integer num2 = this.k;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        C984690bce c984690bce3 = this.a.LIZLLL;
                        if (c984690bce3 != null) {
                            c984690bce3.Zk1(iIntValue2);
                        }
                    }
                    Integer num3 = this.l;
                    if (num3 != null) {
                        int iIntValue3 = num3.intValue();
                        C984690bce c984690bce4 = this.a.LIZLLL;
                        if (c984690bce4 != null) {
                            c984690bce4.al1(iIntValue3);
                        }
                    }
                    Direction direction = this.f2767m;
                    if (direction != null && (c984690bce = this.a.LIZLLL) != null) {
                        c984690bce.d.setValue(direction);
                        return;
                    }
                    return;
                }
                C984690bce c984690bce5 = this.a.LIZLLL;
                if (c984690bce5 == null) {
                    return;
                }
                c984690bce5.reset();
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LIZJ() {
                Integer value;
                Integer value2;
                Integer value3;
                MutableLiveData<Direction> mutableLiveData;
                MutableLiveData<Integer> mutableLiveData2;
                MutableLiveData<Integer> mutableLiveData3;
                MutableLiveData<Integer> mutableLiveData4;
                C984690bce c984690bce = this.a.LIZLLL;
                Direction value4 = null;
                if (c984690bce != null && (mutableLiveData4 = c984690bce.b) != null) {
                    value = mutableLiveData4.getValue();
                } else {
                    value = null;
                }
                this.j = value;
                C984690bce c984690bce2 = this.a.LIZLLL;
                if (c984690bce2 != null && (mutableLiveData3 = c984690bce2.c) != null) {
                    value2 = mutableLiveData3.getValue();
                } else {
                    value2 = null;
                }
                this.k = value2;
                C984690bce c984690bce3 = this.a.LIZLLL;
                if (c984690bce3 != null && (mutableLiveData2 = c984690bce3.a) != null) {
                    value3 = mutableLiveData2.getValue();
                } else {
                    value3 = null;
                }
                this.l = value3;
                C984690bce c984690bce4 = this.a.LIZLLL;
                if (c984690bce4 != null && (mutableLiveData = c984690bce4.d) != null) {
                    value4 = mutableLiveData.getValue();
                }
                this.f2767m = value4;
                this.n = true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJIJLIJ(boolean z) {
                C984690bce c984690bce = this.a.LIZLLL;
                if (c984690bce != null) {
                    c984690bce.bl1(0);
                }
            }
        };
    }
}
