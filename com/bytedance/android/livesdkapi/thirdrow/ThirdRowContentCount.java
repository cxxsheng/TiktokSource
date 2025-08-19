package com.bytedance.android.livesdkapi.thirdrow;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import com.bytedance.android.livesdkapi.LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class ThirdRowContentCount extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Integer> getActivityBannerCount() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, e[2]);
    }

    public final InterfaceC1162204Zt<Integer> getNormalBannerCount() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    public final InterfaceC1162204Zt<Integer> getShortTouchCount() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, e[0]);
    }

    public final boolean getEnableThirdExpand() {
        Boolean value = LIVE_GROUP_COMPONENT_DRAG_EXPAND_ENABLE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThirdRowContentCount.class, "shortTouchCount", "getShortTouchCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThirdRowContentCount.class, "normalBannerCount", "getNormalBannerCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ThirdRowContentCount.class, "activityBannerCount", "getActivityBannerCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }
}
