package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChorusMidiRank implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user")
    public ChorusRankUser b;

    @SerializedName("rank")
    public long c;

    @SerializedName("cur_midi_score")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusMidiRank(ProtoReader reader) {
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

    public final String getMidiScore() {
        return this.d;
    }

    public final long getRank() {
        return this.c;
    }

    public final ChorusRankUser getUser() {
        return this.b;
    }

    public ChorusMidiRank() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cur_midi_score", 3, C260390A2g.LIZJ, null), new C21247917yk("rank", 2, C0A2Z.LIZJ, null), new C21247917yk("user", 1, new C21247617yh("webcast.data.ChorusRankUser"), AFLambdaS301S0000000_5.get$arr$(1386))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusMidiRank.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusMidiRank");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ChorusMidiRank.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
