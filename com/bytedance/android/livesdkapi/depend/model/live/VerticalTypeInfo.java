package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFK;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.VerticalTypeInfo")
/* loaded from: classes51.dex */
public final class VerticalTypeInfo implements InterfaceC2508409lX {
    public static final C0AFK Companion = new C0AFK();
    public static final InterfaceC21248117ym<VerticalTypeInfo> META;
    public static final InterfaceC21252217zR meta_event_extra;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_is_sub_tag;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_tab_type;
    public static final InterfaceC21252217zR meta_tag_id;
    public static final InterfaceC21252217zR meta_valid_time;
    public transient FlexDataNode dataNode;

    @SerializedName("event_extra")
    public String eventExtra;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_sub_tag")
    public Boolean isSubTag;

    @SerializedName("name")
    public String name;

    @SerializedName("priority")
    public long priority;

    @SerializedName("tab_type")
    public Long tabType;

    @SerializedName("tag_id")
    public Long tagId;

    @SerializedName("valid_time")
    public long validTime;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public VerticalTypeInfo() {
        this.isSubTag = Boolean.FALSE;
        this.validTime = -1L;
        this.priority = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tab_type", 2, c0a2z, null);
        meta_tab_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag_id", 3, c0a2z, null);
        meta_tag_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_sub_tag", 4, C260360A2d.LIZJ, null);
        meta_is_sub_tag = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("valid_time", 6, c0a2z, null);
        meta_valid_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("priority", 7, c0a2z, null);
        meta_priority = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 8, c260390A2g, null);
        meta_extra = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("event_extra", 9, c260390A2g, null);
        meta_event_extra = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VerticalTypeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VerticalTypeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(VerticalTypeInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalTypeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.isSubTag = Boolean.FALSE;
        this.validTime = -1L;
        this.priority = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
