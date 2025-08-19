package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2509209lf;
import X.C2561709u8;
import X.C2578009wl;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChorusRankUser implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id_str")
    public String b;

    @SerializedName("id")
    public long c;

    @SerializedName("open_id")
    public String d;

    @SerializedName("nickname")
    public String e;

    @SerializedName("avatar_thumb")
    public IImageModel f;

    @SerializedName("follow_info")
    public C2561709u8 g;

    @SerializedName("own_room")
    public C2509209lf h;

    @SerializedName("secret")
    public int i;

    public final IImageModel getAvatar() {
        return this.f;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChorusRankUser() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.d = "";
    }

    public final String getUidString() {
        String strLIZ = C2578009wl.LIZ(this.b);
        if (strLIZ == null) {
            return C2578009wl.LIZLLL(Long.valueOf(this.c), this.d);
        }
        return strLIZ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("open_id", 5000, c260390A2g, null), new C21247917yk("id_str", 8, c260390A2g, null), new C21247917yk("nickname", 2, c260390A2g, null), new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1389)), new C21247917yk("follow_info", 4, new C21247617yh("webcast.data.ChorusRankUser.FollowInfo"), AFLambdaS301S0000000_5.get$arr$(1390)), new C21247917yk("own_room", 5, new C21247617yh("webcast.data.ChorusRankUser.OwnRoom"), AFLambdaS301S0000000_5.get$arr$(1391)), new C21247917yk("id", 1, C0A2Z.LIZJ, null), new C21247917yk("secret", 6, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusRankUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusRankUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(ChorusRankUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusRankUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.d = "";
        reflectiveFlexDataNode.initWith(reader, j);
    }

    public final void LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.ChorusRankUser$uidString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ChorusRankUser) this.receiver).b;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ChorusRankUser chorusRankUser = (ChorusRankUser) this.receiver;
                String str = (String) obj;
                chorusRankUser.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                chorusRankUser.b = str;
            }
        };
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.ChorusRankUser$uidString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ChorusRankUser) this.receiver).b;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ChorusRankUser chorusRankUser = (ChorusRankUser) this.receiver;
                String str = (String) obj;
                chorusRankUser.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                chorusRankUser.b = str;
            }
        };
        mutablePropertyReference0Impl.set(value);
        mutablePropertyReference0Impl2.set(value);
        C2578009wl.LIZIZ(value, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.ChorusRankUser$uidString$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((ChorusRankUser) this.receiver).c);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ChorusRankUser) this.receiver).c = ((Number) obj).longValue();
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.ChorusRankUser$uidString$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ChorusRankUser) this.receiver).d;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ChorusRankUser chorusRankUser = (ChorusRankUser) this.receiver;
                String str = (String) obj;
                chorusRankUser.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                chorusRankUser.d = str;
            }
        });
    }
}
