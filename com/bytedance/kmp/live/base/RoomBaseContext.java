package com.bytedance.kmp.live.base;

import X.C969060bDR;
import X.C969210bDg;
import X.C970880bGN;
import X.C970930bGS;
import X.C970940bGT;
import X.C970950bGU;
import X.C970990bGY;
import X.InterfaceC390510FCs;
import X.InterfaceC969610bEK;
import com.bytedance.kmp.live.datacontext.ConstantKt;
import com.bytedance.kmp.live.room.discovery.DiscoveryContext;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes17.dex */
public final class RoomBaseContext extends C970930bGS {
    public static final C970950bGU g;
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C970940bGT c;
    public final C970940bGT d;
    public final C970940bGT e;
    public final C970940bGT f;

    public final InterfaceC390510FCs<DiscoveryContext> Yk1() {
        return (InterfaceC390510FCs) this.e.LIZ(this, h[2]);
    }

    public final InterfaceC969610bEK<Boolean> Zk1() {
        return (InterfaceC969610bEK) this.c.LIZ(this, h[0]);
    }

    public final InterfaceC969610bEK<Integer> al1() {
        return (InterfaceC969610bEK) this.d.LIZ(this, h[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RoomBaseContext.class, "roomScreenPortrait", "getRoomScreenPortrait()Lcom/bytedance/kmp/live/datacontext/IMutableMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RoomBaseContext.class, "roomStatusBarHeight", "getRoomStatusBarHeight()Lcom/bytedance/kmp/live/datacontext/IMutableMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RoomBaseContext.class, "discoveryDataContext", "getDiscoveryDataContext()Lcom/bytedance/kmp/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RoomBaseContext.class, "messageCenter", "getMessageCenter()Lcom/bytedance/kmp/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        g = new C970950bGU();
    }

    public RoomBaseContext() {
        C969210bDg c969210bDg = new C969210bDg(new C970990bGY(this.a, Boolean.TRUE), AFLambdaS360S0000000_8.get$arr$(141));
        C969060bDR c969060bDR = this.b;
        Intrinsics.checkNotNullParameter(c969060bDR, "<set-?>");
        c969210bDg.LIZLLL = c969060bDR;
        this.c = new C970940bGT(c969210bDg);
        C969210bDg c969210bDg2 = new C969210bDg(new C970990bGY(this.a, 0), AFLambdaS360S0000000_8.get$arr$(142));
        C969060bDR c969060bDR2 = this.b;
        Intrinsics.checkNotNullParameter(c969060bDR2, "<set-?>");
        c969210bDg2.LIZLLL = c969060bDR2;
        this.d = new C970940bGT(c969210bDg2);
        this.e = ConstantKt.LIZ(this, new DiscoveryContext(), AFLambdaS381S0000000_23.get$arr$(30));
        this.f = ConstantKt.LIZ(this, new C970880bGN(), AFLambdaS381S0000000_23.get$arr$(29));
    }
}
