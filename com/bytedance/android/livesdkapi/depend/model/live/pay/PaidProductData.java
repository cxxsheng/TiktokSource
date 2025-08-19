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
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PaidProductData implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("paid_live_bringing_product_flag")
    public Integer bringProductFlag;

    @SerializedName("bring_product_switch_status")
    public Integer bringProductStatus;

    @SerializedName("explain_card")
    public ExplainCard explainCard;

    @SerializedName("product_list_tool_bar")
    public ToolBar productList;

    @SerializedName("tool_bar")
    public ToolBar toolBar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidProductData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public static final class ExplainCard implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("card_jump_url")
        public String cardJumpUrl;

        @SerializedName("product")
        public Product product;

        @SerializedName("status")
        public int status;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ExplainCard(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ExplainCard() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("product", 4, new C21247617yh("webcast.data.Product"), AFLambdaS301S0000000_5.get$arr$(3113)), new C21247917yk("card_jump_url", 2, C260390A2g.LIZJ, null), new C21247917yk("status", 1, C260330A2a.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ExplainCard.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductsData.ExplainCard");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            b = new C21247717yi(ExplainCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ToolBar implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("nine_jump_url")
        public String nineJumpUrl;

        @SerializedName("panel_jump_url")
        public String panelJumpUrl;

        @SerializedName("six_jump_url")
        public String sixJumpUrl;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ToolBar(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ToolBar() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("panel_jump_url", 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk("six_jump_url", 2, c260390A2g, null);
            C21247917yk c21247917yk3 = new C21247917yk("nine_jump_url", 3, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolBar.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductsData.ToolBar");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            b = new C21247717yi(ToolBar.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public PaidProductData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("tool_bar", 1, new C21247617yh("webcast.data.ProductsData.ToolBar"), AFLambdaS301S0000000_5.get$arr$(3112));
        C21247917yk c21247917yk2 = new C21247917yk("explain_card", 2, new C21247617yh("webcast.data.ProductsData.ExplainCard"), AFLambdaS301S0000000_5.get$arr$(3110));
        C21247917yk c21247917yk3 = new C21247917yk("product_list_tool_bar", 3, new C21247617yh("webcast.data.ProductsData.ToolBar"), AFLambdaS301S0000000_5.get$arr$(3111));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("bring_product_switch_status", 4, c260330A2a, null), c21247917yk3, c21247917yk, new C21247917yk("paid_live_bringing_product_flag", 5, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidProductData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductsData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        b = new C21247717yi(PaidProductData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
