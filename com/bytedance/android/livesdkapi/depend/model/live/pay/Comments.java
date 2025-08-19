package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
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

/* loaded from: classes51.dex */
public final class Comments implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("count")
    public int b;

    @SerializedName("hasMore")
    public boolean c;

    @SerializedName("jump_schema")
    public String d;

    @SerializedName("texts")
    public List<TextInfo> e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Comments(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public static final class TextInfo implements InterfaceC2508409lX {
        public static final C21247717yi h;

        @SerializedName("comment_id")
        public long a;

        @SerializedName("user_info")
        public UserInfo b;

        @SerializedName("text")
        public String c;

        @SerializedName("digg_count")
        public int d;

        @SerializedName("create_time_stamp")
        public long e;

        @SerializedName("comment_id_str")
        public String f;
        public final transient ReflectiveFlexDataNode g;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TextInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.g = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, h);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.g;
        }

        public static final class UserInfo implements InterfaceC2508409lX {
            public static final C21247717yi e;

            @SerializedName("user_id")
            public long a;

            @SerializedName("name")
            public String b;

            @SerializedName("avatar")
            public IImageModel c;
            public final transient ReflectiveFlexDataNode d;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UserInfo(ProtoReader reader) {
                this();
                Intrinsics.checkNotNullParameter(reader, "reader");
                ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
                this.d = reflectiveFlexDataNode;
                reflectiveFlexDataNode.initWith(reader, e);
            }

            @Override // X.InterfaceC2508409lX
            public final FlexDataNode getDataNode() {
                return this.d;
            }

            public UserInfo() {
                this.d = new ReflectiveFlexDataNode(this);
            }

            static {
                int i = 0;
                InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_id", 1, C0A2Z.LIZJ, null), new C21247917yk("name", 2, C260390A2g.LIZJ, null), new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3108))};
                AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UserInfo.class));
                C21247617yh c21247617yh = new C21247617yh("webcast.data.Comments.TextInfo.UserInfo");
                ArrayList arrayList = new ArrayList();
                do {
                    InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                    if (interfaceC21252217zR instanceof C21247917yk) {
                        arrayList.add(interfaceC21252217zR);
                    }
                    i++;
                } while (i < 3);
                e = new C21247717yi(UserInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
            }
        }

        public TextInfo() {
            this.g = new ReflectiveFlexDataNode(this);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("comment_id", 1, c0a2z, null);
            C21247917yk c21247917yk2 = new C21247917yk("user_info", 2, new C21247617yh("webcast.data.Comments.TextInfo.UserInfo"), AFLambdaS301S0000000_5.get$arr$(3107));
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
            C21247917yk c21247917yk4 = new C21247917yk("digg_count", 4, C260330A2a.LIZJ, null);
            C21247917yk c21247917yk5 = new C21247917yk("create_time_stamp", 5, c0a2z, null);
            C21247917yk c21247917yk6 = new C21247917yk("comment_id_str", 6, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TextInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.Comments.TextInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            h = new C21247717yi(TextInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public Comments() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("texts", 5, new C1607280rop(new C21247617yh("webcast.data.Comments.TextInfo")), AFLambdaS301S0000000_5.get$arr$(3106)), new C21247917yk("count", 2, C260330A2a.LIZJ, null), new C21247917yk("hasMore", 3, C260360A2d.LIZJ, null), new C21247917yk("jump_schema", 4, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Comments.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Comments");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(Comments.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
