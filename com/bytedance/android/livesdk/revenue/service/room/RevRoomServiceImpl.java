package com.bytedance.android.livesdk.revenue.service.room;

import X.C07VH;
import X.C1634360sWV;
import X.C1636160sZP;
import X.C17G4;
import X.C17O1;
import X.C1936007bP;
import X.C1936407bT;
import X.InterfaceC1487320ohL;
import X.InterfaceC1935207bH;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class RevRoomServiceImpl implements C07VH, InterfaceC1487320ohL {
    public static final C1636160sZP e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public static final Lazy<RoomContext> g;
    public static final Lazy<DataCenter> h;
    public final InterfaceC1935207bH a;
    public final C17O1 b;
    public final C1634360sWV c;
    public final C1634360sWV d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1487320ohL
    public final DataCenter getDataCenter() {
        return (DataCenter) this.d.LIZ(this, f[1]);
    }

    @Override // X.InterfaceC1487320ohL
    public final C17G4 getRoomContext() {
        return (C17G4) this.c.LIZ(this, f[0]);
    }

    @Override // X.InterfaceC1487320ohL
    public final Context getContext() {
        Object objLIZJ = this.a.LIZ().LIZJ(C1936007bP.LJ);
        Intrinsics.checkNotNull(objLIZJ);
        return (Context) objLIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0sZP] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RevRoomServiceImpl.class, "roomContext", "getRoomContext()Lcom/bytedance/android/livesdk/revenue/room/IRevRoomContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RevRoomServiceImpl.class, "dataCenter", "getDataCenter()Lcom/bytedance/ies/sdk/widgets/DataCenter;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        e = new Object() { // from class: X.0sZP
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS328S0000000_30.get$arr$(455));
        h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS330S0000000_32.get$arr$(422));
    }

    public RevRoomServiceImpl(InterfaceC1935207bH inst, C17O1 globalRoomService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(globalRoomService, "globalRoomService");
        this.a = inst;
        this.b = globalRoomService;
        this.c = new C1634360sWV(new ALambdaS306S0300000_32(this, (RevRoomServiceImpl) C1936007bP.LIZ, (C1936407bT<Object>) AFLambdaS330S0000000_32.get$arr$(424), (Function0<Object>) 32), RevRoomServiceImpl$roomContext$3.INSTANCE);
        this.d = new C1634360sWV(new ALambdaS306S0300000_32(this, (RevRoomServiceImpl) C1936007bP.LIZLLL, (C1936407bT<Object>) AFLambdaS330S0000000_32.get$arr$(423), (Function0<Object>) 32), AFLambdaS390S0000000_32.get$arr$(318));
    }
}
