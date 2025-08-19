package com.bytedance.gamecp.cloudgame_impl.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2477609gZ;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GiftPackage")
/* loaded from: classes51.dex */
public final class GiftPackage implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String b;

    @SerializedName("note")
    public String c;

    @SerializedName("play_info")
    public C2477609gZ d;

    @SerializedName("gifts")
    public List<GameGiftInfo> e;

    @SerializedName("focus_index")
    public int f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GiftPackage() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("focus_index", 6, C260330A2a.LIZJ, null), new C21247917yk("note", 3, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_DESC, 2, c260390A2g, null), new C21247917yk("play_info", 4, new C21247617yh("webcast.gamecp.api.GamePlayInfo"), AFLambdaS301S0000000_5.get$arr$(3206)), c21247917yk, new C21247917yk("gifts", 5, new C1607280rop(new C21247617yh("webcast.gamecp.api.GameGiftInfo")), AFLambdaS301S0000000_5.get$arr$(3205))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftPackage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GiftPackage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GiftPackage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPackage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }
}
