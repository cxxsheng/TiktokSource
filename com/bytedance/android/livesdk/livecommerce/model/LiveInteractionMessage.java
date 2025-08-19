package com.bytedance.android.livesdk.livecommerce.model;

import X.C0OTH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.LiveInteractionMessage")
/* loaded from: classes51.dex */
public final class LiveInteractionMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("barrage_buy_info")
    public ECV2BarrageBuyInfo c;

    @SerializedName("interaction_data")
    public ECV2InteractionData d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveInteractionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public LiveInteractionMessage() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.liv675", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("interaction_data", 3, new C21247617yh("live.InteractionData"), AFLambdaS301S0000000_5.get$arr$(1212)), new C21247917yk("msg_type", 1, C260330A2a.LIZJ, null), new C21247917yk("barrage_buy_info", 2, new C21247617yh("live.BarrageBuyInfo"), AFLambdaS301S0000000_5.get$arr$(1211))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveInteractionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.LiveInteractionMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        f = new C21247717yi(LiveInteractionMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
