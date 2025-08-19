package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470009fL;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.UnionLiveInfo.GuestAnchor")
/* loaded from: classes51.dex */
public final class GuestAnchor implements InterfaceC2508409lX {
    public static final C2470009fL Companion = new C2470009fL();
    public static final InterfaceC21248117ym<GuestAnchor> META;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_user;
    public transient FlexDataNode dataNode;

    @SerializedName("status")
    public int state;

    @SerializedName("user")
    public User user;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuestAnchor(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean isUnionStarted() {
        if (this.state == 0) {
            return true;
        }
        return false;
    }

    public GuestAnchor() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public int hashCode() {
        int iHashCode;
        User user = this.user;
        if (user != null) {
            iHashCode = user.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.state;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2550));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GuestAnchor.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UnionLiveInfo.GuestAnchor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GuestAnchor.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(GuestAnchor.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.GuestAnchor");
        GuestAnchor guestAnchor = (GuestAnchor) obj;
        if (Intrinsics.areEqual(this.user, guestAnchor.user) && this.state == guestAnchor.state) {
            return true;
        }
        return false;
    }
}
