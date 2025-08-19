package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260370A2e;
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
public final class ChallengeInfo implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("ktv_challenge_type")
    public int b;

    @SerializedName("is_success")
    public boolean c;

    @SerializedName("score")
    public double d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChallengeInfo(ProtoReader reader) {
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

    public final int getKtvChallengeType() {
        return this.b;
    }

    public final double getScore() {
        return this.d;
    }

    public final boolean isSuccess() {
        return this.c;
    }

    public ChallengeInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int i;
        int ktvChallengeType = getKtvChallengeType() * 31;
        if (isSuccess()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (ktvChallengeType + i) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(getScore());
        return i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("score", 3, C260370A2e.LIZJ, null), new C21247917yk("ktv_challenge_type", 1, C260330A2a.LIZJ, null), new C21247917yk("is_success", 2, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChallengeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.ChallengeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ChallengeInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ChallengeInfo.class, obj.getClass())) {
            return false;
        }
        ChallengeInfo challengeInfo = (ChallengeInfo) obj;
        if (getKtvChallengeType() != challengeInfo.getKtvChallengeType() || isSuccess() != challengeInfo.isSuccess() || getScore() != challengeInfo.getScore()) {
            return false;
        }
        return true;
    }
}
