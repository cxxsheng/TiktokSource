package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class Author implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("type")
    public int a;

    @SerializedName("user_info")
    public IBaseUser b;

    @SerializedName("author_basic_info")
    public AuthorBasicInfo c;

    @SerializedName("jump_schema")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Author(ProtoReader reader) {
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

    public static final class AuthorBasicInfo implements InterfaceC2508409lX {
        public static final C21247717yi e;

        @SerializedName("name")
        public String a;

        @SerializedName("intorduce")
        public String b;

        @SerializedName("cover")
        public IImageModel c;
        public final transient ReflectiveFlexDataNode d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthorBasicInfo(ProtoReader reader) {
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

        public AuthorBasicInfo() {
            this.d = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("intorduce", 2, c260390A2g, null), new C21247917yk("cover", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3101)), new C21247917yk("name", 1, c260390A2g, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AuthorBasicInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.Author.AuthorBasicInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(AuthorBasicInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public Author() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_info", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(3103)), new C21247917yk("author_basic_info", 3, new C21247617yh("webcast.data.Author.AuthorBasicInfo"), AFLambdaS301S0000000_5.get$arr$(3102)), new C21247917yk("jump_schema", 4, C260390A2g.LIZJ, null), new C21247917yk("type", 1, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Author.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Author");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(Author.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
