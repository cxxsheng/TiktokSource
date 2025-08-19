package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class WantListenInfo implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("want_listen_count")
    public long b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WantListenInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final long getWantListenCount() {
        return this.b;
    }

    public final void setWantListenCount(long j) {
        this.b = j;
    }

    public WantListenInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        long wantListenCount = getWantListenCount();
        return (int) (wantListenCount ^ (wantListenCount >>> 32));
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("want_listen_count", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WantListenInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.WantListenInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(WantListenInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(WantListenInfo.class, obj.getClass()) || getWantListenCount() != ((WantListenInfo) obj).getWantListenCount()) {
            return false;
        }
        return true;
    }
}
