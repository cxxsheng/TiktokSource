package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment;

import X.C0CVR;
import X.C1051150dLq;
import X.C2082707z4;
import X.InterfaceC1051180dLt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HunterCommentExternalAbility implements InterfaceC1051180dLt {
    public final String a;

    @Override // X.InterfaceC1051180dLt
    public final Function1<Boolean, Unit> LJJJJL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C2082707z4, Unit> LL() {
        return new ALambdaS908S0100000_24(this, 9);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C1051150dLq, Unit> LLFZ() {
        return new ALambdaS908S0100000_24(this, 10);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLIIZ() {
        return new ALambdaS855S0100000_24(this, 15);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLJIL() {
        return new ALambdaS855S0100000_24(this, 14);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C0CVR, Unit> LLLLJ() {
        return new ALambdaS908S0100000_24(this, 8);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLZZIL() {
        return new ALambdaS855S0100000_24(this, 13);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLZL() {
        return new ALambdaS855S0100000_24(this, 16);
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> f() {
        return new ALambdaS855S0100000_24(this, 12);
    }

    public HunterCommentExternalAbility(String commentID) {
        Intrinsics.checkNotNullParameter(commentID, "commentID");
        this.a = commentID;
    }

    public final void LIZ(String str, String str2, String str3) {
        Event event = new Event("commentPanelJSBEvent", System.currentTimeMillis(), null);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("eventName", str);
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("state", str2);
        pairArr2[1] = TuplesKt.to("commentID", this.a);
        if (str3 == null) {
            str3 = "";
        }
        pairArr2[2] = TuplesKt.to("cid", str3);
        pairArr[1] = TuplesKt.to("extraParams", MapsKt__MapsKt.mutableMapOf(pairArr2));
        event.setMapParams(MapsKt__MapsKt.mutableMapOf(pairArr));
        EventCenter.enqueueEvent(event);
    }
}
