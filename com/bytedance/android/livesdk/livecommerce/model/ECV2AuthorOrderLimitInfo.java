package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A3R;
import X.C0A3S;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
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

@ProtoMessage("live.AuthorOrderLimitInfo")
/* loaded from: classes51.dex */
public final class ECV2AuthorOrderLimitInfo implements InterfaceC2508409lX {
    public static final C0A3S Companion = new Object() { // from class: X.0A3S
    };
    public static final InterfaceC21248117ym<ECV2AuthorOrderLimitInfo> META;
    public static final InterfaceC21252217zR meta_button;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("button")
    public String button;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public transient FlexDataNode dataNode;

    @SerializedName("icon")
    public ICON icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2AuthorOrderLimitInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    @ProtoMessage("live.ICON")
    public static final class ICON implements InterfaceC2508409lX {
        public static final C0A3R Companion = new Object() { // from class: X.0A3R
        };
        public static final InterfaceC21248117ym<ICON> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_url_list;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("height")
        public int height;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ICON(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.urlList == null) {
                this.urlList = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ICON() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3R] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
            meta_url_list = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("width", 2, c260330A2a, null);
            meta_width = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("height", 3, c260330A2a, null);
            meta_height = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICON.class));
            C21247617yh c21247617yh = new C21247617yh("live.ICON");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(ICON.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public ECV2AuthorOrderLimitInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3S] */
    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("live.ICON"), AFLambdaS301S0000000_5.get$arr$(1179));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("button", 4, c260390A2g, null);
        meta_button = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuthorOrderLimitInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.AuthorOrderLimitInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2AuthorOrderLimitInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
