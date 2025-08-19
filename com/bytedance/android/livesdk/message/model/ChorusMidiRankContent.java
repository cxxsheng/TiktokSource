package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChorusMidiRankContent implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chorus_midi_rank")
    public List<ChorusMidiRank> b;

    @SerializedName("display_duration")
    public long c;

    @SerializedName("user_num")
    public Long d;

    @SerializedName("song_id")
    public Long e;

    @SerializedName("song_name")
    public String f;

    @SerializedName("chorus_total_score")
    public String g;

    public final String getChorusTotalScore() {
        return this.g;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Long getUserNum() {
        return this.d;
    }

    public ChorusMidiRankContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new ArrayList();
        this.c = 5L;
        this.d = 0L;
        this.e = 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("chorus_midi_rank", 1, new C1607280rop(new C21247617yh("webcast.data.ChorusMidiRank")), AFLambdaS301S0000000_5.get$arr$(1387));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("display_duration", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("user_num", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("song_id", 4, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("song_name", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("chorus_total_score", 6, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusMidiRankContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusMidiRankContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(ChorusMidiRankContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusMidiRankContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new ArrayList();
        this.c = 5L;
        this.d = 0L;
        this.e = 0L;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
