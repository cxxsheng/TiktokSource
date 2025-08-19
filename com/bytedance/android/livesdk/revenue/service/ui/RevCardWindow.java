package com.bytedance.android.livesdk.revenue.service.ui;

import X.AbstractC1625090sHY;
import X.C1358970lMK;
import X.C1624120sFz;
import X.C1624250sGC;
import X.C1624260sGD;
import X.C961280b0t;
import X.InterfaceC1624110sFy;
import X.InterfaceC1624290sGG;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevCardWindow extends AbstractC1625090sHY {

    /* renamed from: m, reason: collision with root package name */
    public final DataCenter f6905m;
    public final View n;
    public C1624250sGC o;
    public final List<InterfaceC1624290sGG> p;
    public CardConstraint q;
    public final MsgWindowPosition r;

    @Override // X.AbstractC1625090sHY
    public final CardConstraint LJJ() {
        return this.q;
    }

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.f6905m;
    }

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625070sHW
    public final MsgWindowPosition getPosition() {
        return this.r;
    }

    @Override // X.AbstractC1625090sHY
    public final boolean LJJIII() {
        return this.o.LIZJ;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIJZLJL() {
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC1624290sGG) it.next()).onCreate();
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZI() {
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC1624290sGG) it.next()).onHide();
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJ() {
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC1624290sGG) it.next()).onShow();
        }
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        C1624120sFz c1624120sFz = InterfaceC1624110sFy.LIZ;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 950);
        c1624120sFz.getClass();
        return new C1358970lMK(aLambdaS916S0100000_32);
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZ() {
        super.LJJIIZ();
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC1624290sGG) it.next()).onDestroy();
        }
        ((ArrayList) this.p).clear();
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJIIJIL(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJIL(CardConstraint cardConstraint) {
        Intrinsics.checkNotNullParameter(cardConstraint, "<set-?>");
        this.q = cardConstraint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevCardWindow(int i, ConstraintLayout content, C1624250sGC config, DataCenter dataCenter) {
        MsgWindowPosition msgWindowPosition;
        super(dataCenter, "revenue_group", i);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f6905m = dataCenter;
        this.n = content;
        this.o = config;
        this.p = new ArrayList();
        C961280b0t c961280b0t = this.o.LIZ;
        CardConstraint cardConstraint = new CardConstraint(c961280b0t.LIZ, c961280b0t.LIZIZ);
        C1624250sGC c1624250sGC = this.o;
        C1624260sGD c1624260sGD = c1624250sGC.LIZIZ;
        cardConstraint.LIZLLL = c1624260sGD.LIZ;
        cardConstraint.LJ = c1624260sGD.LIZIZ;
        cardConstraint.LJFF = c1624260sGD.LIZJ;
        cardConstraint.LJI = c1624260sGD.LIZLLL;
        this.q = cardConstraint;
        if (!c1624250sGC.LIZJ) {
            msgWindowPosition = MsgWindowPosition.TOP_RIGHT;
        } else {
            msgWindowPosition = MsgWindowPosition.BOTTOM_RIGHT;
        }
        this.r = msgWindowPosition;
    }
}
