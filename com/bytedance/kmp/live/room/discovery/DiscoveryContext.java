package com.bytedance.kmp.live.room.discovery;

import X.C969060bDR;
import X.C969210bDg;
import X.C970930bGS;
import X.C970940bGT;
import X.C970990bGY;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes17.dex */
public final class DiscoveryContext extends C970930bGS {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C970940bGT c;
    public final C970940bGT d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DiscoveryContext.class, "hotSpotShow", "getHotSpotShow()Lcom/bytedance/kmp/live/datacontext/IMutableMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DiscoveryContext.class, "mediaAnchorInfoWidth", "getMediaAnchorInfoWidth()Lcom/bytedance/kmp/live/datacontext/IMutableMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public DiscoveryContext() {
        C969210bDg c969210bDg = new C969210bDg(new C970990bGY(this.a, Boolean.FALSE), AFLambdaS360S0000000_8.get$arr$(145));
        C969060bDR c969060bDR = this.b;
        Intrinsics.checkNotNullParameter(c969060bDR, "<set-?>");
        c969210bDg.LIZLLL = c969060bDR;
        this.c = new C970940bGT(c969210bDg);
        C969210bDg c969210bDg2 = new C969210bDg(new C970990bGY(this.a, 0), AFLambdaS360S0000000_8.get$arr$(146));
        C969060bDR c969060bDR2 = this.b;
        Intrinsics.checkNotNullParameter(c969060bDR2, "<set-?>");
        c969210bDg2.LIZLLL = c969060bDR2;
        this.d = new C970940bGT(c969210bDg2);
    }
}
