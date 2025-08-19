package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260710A3m;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.CouponActivityInfoMessage")
/* loaded from: classes51.dex */
public final class ECV2CouponActivityData implements InterfaceC2508409lX {
    public static final C260710A3m Companion = new Object() { // from class: X.0A3m
    };
    public static final InterfaceC21248117ym<ECV2CouponActivityData> META;
    public static final InterfaceC21252217zR meta_activity_type;
    public static final InterfaceC21252217zR meta_after_button;
    public static final InterfaceC21252217zR meta_after_text;
    public static final InterfaceC21252217zR meta_before_button;
    public static final InterfaceC21252217zR meta_before_text;

    @SerializedName("activity_type")
    public long activityType;

    @SerializedName("after_button")
    public String afterButton;

    @SerializedName("after_text")
    public String afterText;

    @SerializedName("before_button")
    public String beforeButton;

    @SerializedName("before_text")
    public String beforeText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2CouponActivityData(ProtoReader reader) {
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

    public ECV2CouponActivityData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3m] */
    static {
        C21247917yk c21247917yk = new C21247917yk("activity_type", 1, C0A2Z.LIZJ, null);
        meta_activity_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("before_text", 2, c260390A2g, null);
        meta_before_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("before_button", 3, c260390A2g, null);
        meta_before_button = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("after_text", 4, c260390A2g, null);
        meta_after_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("after_button", 5, c260390A2g, null);
        meta_after_button = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2CouponActivityData.class));
        C21247617yh c21247617yh = new C21247617yh("live.CouponActivityInfoMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ECV2CouponActivityData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
