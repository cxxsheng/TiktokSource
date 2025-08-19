package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class KtvChallengeTypeConfig implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("ktv_challenge_type")
    public Integer b;

    @SerializedName("lower_score_limit")
    public Long c;

    @SerializedName("upper_score_limit")
    public Long d;

    @SerializedName("challenge_score_list")
    public List<Long> e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvChallengeTypeConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    public final List<Long> getChallengeScoreList() {
        return this.e;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Integer getKtvChallengeType() {
        return this.b;
    }

    public final Long getLowerScoreLimit() {
        return this.c;
    }

    public final Long getUpperScoreLimit() {
        return this.d;
    }

    public KtvChallengeTypeConfig() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("ktv_challenge_type", 1, C260330A2a.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("challenge_score_list", 4, new C1607280rop(c0a2z), null), new C21247917yk("upper_score_limit", 3, c0a2z, null), c21247917yk, new C21247917yk("lower_score_limit", 2, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvChallengeTypeConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KTVChallengeTypeConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(KtvChallengeTypeConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
