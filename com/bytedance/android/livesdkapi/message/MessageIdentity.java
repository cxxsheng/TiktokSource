package com.bytedance.android.livesdkapi.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MessageIdentity implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("show_identity")
    public int b;

    @SerializedName("identity_label")
    public IImageModel c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MessageIdentity(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final IImageModel getIdentityLabel() {
        return this.c;
    }

    public final int getShowIdentity() {
        return this.b;
    }

    public final void setIdentityLabel(IImageModel iImageModel) {
        this.c = iImageModel;
    }

    public final void setShowIdentity(int i) {
        this.b = i;
    }

    public MessageIdentity() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("show_identity", 1, C260330A2a.LIZJ, null), new C21247917yk("identity_label", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(436))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MessageIdentity.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatIdentity");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(MessageIdentity.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
