package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PausePlaySongContent implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @IgnoreProtoFieldCheck
    @SerializedName("from_open_user_id")
    public String a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("song_id")
    public long c;

    @SerializedName("action_type")
    public int d;

    @SerializedName("from_user_id")
    public long e;

    @SerializedName("singer_id")
    public long f;

    @SerializedName("singer_open_id")
    public String g;

    public final int getActionType() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final String getFromUserIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.e), this.a);
    }

    public final String getSingerIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.f), this.g);
    }

    public PausePlaySongContent() {
        this.a = "";
        this.b = new ReflectiveFlexDataNode(this);
        this.g = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("singer_id", 4, c0a2z, null), new C21247917yk("song_id", 1, c0a2z, null), new C21247917yk("action_type", 2, C260330A2a.LIZJ, null), new C21247917yk("singer_open_id", 5001, C260390A2g.LIZJ, null), new C21247917yk("from_user_id", 3, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PausePlaySongContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PausePlaySongContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(PausePlaySongContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PausePlaySongContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
