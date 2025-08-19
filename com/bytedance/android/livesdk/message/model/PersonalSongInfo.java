package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class PersonalSongInfo implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_midi_score")
    public double b;

    @SerializedName("is_high_score_song")
    public boolean c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PersonalSongInfo(ProtoReader reader) {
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

    public final double getMidiScore() {
        return this.b;
    }

    public final boolean isHighScoreSong() {
        return this.c;
    }

    public PersonalSongInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int i;
        long jDoubleToLongBits = Double.doubleToLongBits(getMidiScore());
        int i2 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        if (isHighScoreSong()) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i2 + i;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_high_score_song", 2, C260360A2d.LIZJ, null), new C21247917yk("user_midi_score", 1, C260370A2e.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PersonalSongInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.PersonalSongInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(PersonalSongInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(PersonalSongInfo.class, obj.getClass())) {
            return false;
        }
        PersonalSongInfo personalSongInfo = (PersonalSongInfo) obj;
        if (getMidiScore() != personalSongInfo.getMidiScore() || isHighScoreSong() != personalSongInfo.isHighScoreSong()) {
            return false;
        }
        return true;
    }
}
