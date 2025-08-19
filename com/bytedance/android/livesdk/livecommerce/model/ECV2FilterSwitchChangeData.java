package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2574609wD;
import X.C2574709wE;
import X.C260360A2d;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.FilterSwitchChangeData")
/* loaded from: classes51.dex */
public final class ECV2FilterSwitchChangeData implements InterfaceC2508409lX {
    public static final C2574609wD Companion = new Object() { // from class: X.09wD
    };
    public static final InterfaceC21248117ym<ECV2FilterSwitchChangeData> META;
    public static final InterfaceC21252217zR meta_enable;
    public static final InterfaceC21252217zR meta_up_icon;
    public transient FlexDataNode dataNode;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("up_icon")
    public UpIcon upIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2FilterSwitchChangeData(ProtoReader reader) {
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

    @ProtoMessage("live.UpIcon")
    public static final class UpIcon implements InterfaceC2508409lX {
        public static final C2574709wE Companion = new Object() { // from class: X.09wE
        };
        public static final InterfaceC21248117ym<UpIcon> META;
        public static final InterfaceC21252217zR meta_name;
        public static final InterfaceC21252217zR meta_public_screen_notice;
        public static final InterfaceC21252217zR meta_up_desc;
        public static final InterfaceC21252217zR meta_up_icon;
        public transient FlexDataNode dataNode;

        @SerializedName("name")
        public String name;

        @SerializedName("public_screen_notice")
        public String publicScreenNotice;

        @SerializedName("up_desc")
        public String upDesc;

        @SerializedName("up_icon")
        public String upIconUrl;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public UpIcon(ProtoReader reader) {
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

        public UpIcon() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09wE] */
        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
            meta_name = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("up_icon", 2, c260390A2g, null);
            meta_up_icon = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("up_desc", 3, c260390A2g, null);
            meta_up_desc = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("public_screen_notice", 4, c260390A2g, null);
            meta_public_screen_notice = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpIcon.class));
            C21247617yh c21247617yh = new C21247617yh("live.UpIcon");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247717yi(UpIcon.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public ECV2FilterSwitchChangeData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09wD] */
    static {
        C21247917yk c21247917yk = new C21247917yk("enable", 1, C260360A2d.LIZJ, null);
        meta_enable = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("up_icon", 2, new C21247617yh("live.UpIcon"), AFLambdaS301S0000000_5.get$arr$(1182));
        meta_up_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2FilterSwitchChangeData.class));
        C21247617yh c21247617yh = new C21247617yh("live.FilterSwitchChangeData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ECV2FilterSwitchChangeData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
