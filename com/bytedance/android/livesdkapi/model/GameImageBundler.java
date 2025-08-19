package com.bytedance.android.livesdkapi.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameImageBundler")
/* loaded from: classes51.dex */
public final class GameImageBundler implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("origin_image")
    public GameImage b;

    @SerializedName("thumb_image")
    public GameImage c;

    @SerializedName("thumb_heif_image")
    public GameImage d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameImageBundler(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public GameImageBundler() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("origin_image", 1, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(3185)), new C21247917yk("thumb_image", 2, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(3187)), new C21247917yk("thumb_heif_image", 3, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(3186))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameImageBundler.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameImageBundler");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GameImageBundler.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
