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
public final class ChorusUserChangedContent implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chorus_id")
    public long b;

    @SerializedName("prompt")
    public String c;

    @SerializedName("user_num")
    public long d;

    @SerializedName("score_str")
    public String e;

    @SerializedName("user_num_str")
    public String f;

    @SerializedName("concert_song")
    public ChorusConcertSong g;

    @SerializedName("chorus_midi_rank")
    public List<ChorusMidiRank> h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final String getScoreStr() {
        return this.e;
    }

    public final String getUserNumStr() {
        return this.f;
    }

    public ChorusUserChangedContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.d = 1L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("chorus_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("prompt", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("user_num", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("score_str", 4, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("user_num_str", 5, c260390A2g, null), new C21247917yk("chorus_midi_rank", 7, new C1607280rop(new C21247617yh("webcast.data.ChorusMidiRank")), AFLambdaS301S0000000_5.get$arr$(1394)), c21247917yk, c21247917yk2, c21247917yk4, new C21247917yk("concert_song", 6, new C21247617yh("webcast.data.ChorusConcertSong"), AFLambdaS301S0000000_5.get$arr$(1395))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusUserChangedContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusUserChangedContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(ChorusUserChangedContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusUserChangedContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.d = 1L;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.h == null) {
            this.h = new ArrayList();
        }
    }
}
