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
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PaymentArea implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("pay_button")
    public PayButton a;

    @SerializedName("additional_button")
    public AdditionalButton b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentArea(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public static final class AdditionalButton implements InterfaceC2508409lX {
        public static final C21247717yi g;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String a;

        @SerializedName("icon")
        public IImageModel b;

        @SerializedName("jump_schema")
        public String c;

        @SerializedName("avilable")
        public int d;

        @SerializedName("copy_writing")
        public String e;
        public final transient ReflectiveFlexDataNode f;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AdditionalButton(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.f = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.f;
        }

        public AdditionalButton() {
            this.f = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("copy_writing", 5, c260390A2g, null), new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3116)), new C21247917yk("jump_schema", 3, c260390A2g, null), c21247917yk, new C21247917yk("avilable", 4, C260330A2a.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AdditionalButton.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.PaymentArea.AdditionalButton");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(AdditionalButton.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class PayButton implements InterfaceC2508409lX {
        public static final C21247717yi h;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String a;

        @SerializedName("icon")
        public IImageModel b;

        @SerializedName("jump_schema")
        public String c;

        @SerializedName("avilable")
        public int d;

        @SerializedName("copy_writing")
        public String e;

        @SerializedName("click_type")
        public int f;
        public final transient ReflectiveFlexDataNode g;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PayButton(ProtoReader reader) {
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

        public PayButton() {
            this.g = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3119));
            C21247917yk c21247917yk3 = new C21247917yk("jump_schema", 3, c260390A2g, null);
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("avilable", 4, c260330A2a, null);
            C21247917yk c21247917yk5 = new C21247917yk("copy_writing", 5, c260390A2g, null);
            C21247917yk c21247917yk6 = new C21247917yk("click_type", 6, c260330A2a, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PayButton.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.PaymentArea.PayButton");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            h = new C21247717yi(PayButton.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public PaymentArea() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("additional_button", 2, new C21247617yh("webcast.data.PaymentArea.AdditionalButton"), AFLambdaS301S0000000_5.get$arr$(3117)), new C21247917yk("pay_button", 1, new C21247617yh("webcast.data.PaymentArea.PayButton"), AFLambdaS301S0000000_5.get$arr$(3118))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaymentArea.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaymentArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(PaymentArea.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
