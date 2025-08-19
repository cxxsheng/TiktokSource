package com.bytedance.android.livesdkapi.arch;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC2344361Gj1;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public class CommonRoomContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C951570alE b = C1606420rnR.LIZ(this, new Room(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, new User(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<Room> getInteractionDataPrepared() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, h[3]);
    }

    public final InterfaceC1162704Zy<InterfaceC2344361Gj1> getLiveRoomViewHandler() {
        return (InterfaceC1162704Zy) this.g.LIZ(this, h[5]);
    }

    public final InterfaceC1162204Zt<Room> getRoom() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, h[0]);
    }

    public final InterfaceC1162204Zt<User> getUser() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, h[2]);
    }

    public final InterfaceC1162204Zt<Boolean> isBackendToInterface() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, h[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommonRoomContext.class, "room", "getRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CommonRoomContext.class, "isUsingEnterRoom", "isUsingEnterRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CommonRoomContext.class, "user", "getUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CommonRoomContext.class, "interactionDataPrepared", "getInteractionDataPrepared()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CommonRoomContext.class, "isBackendToInterface", "isBackendToInterface()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CommonRoomContext.class, "liveRoomViewHandler", "getLiveRoomViewHandler()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }
}
