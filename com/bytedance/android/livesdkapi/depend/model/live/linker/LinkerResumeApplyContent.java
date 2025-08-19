package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2505309l2;
import X.C260390A2g;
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

@ProtoMessage("webcast.im.LinkerResumeApplyContent")
/* loaded from: classes51.dex */
public final class LinkerResumeApplyContent implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("param")
    public C2505309l2 b;

    @SerializedName("apply_user")
    public Long c;

    @SerializedName("room_id")
    public Long d;

    @SerializedName("apply_open_user")
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public LinkerResumeApplyContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = 0L;
        this.d = 0L;
        this.e = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("param", 1, new C21247617yh("webcast.im.LinkerResumeApplyContent.ApplyParam"), AFLambdaS301S0000000_5.get$arr$(3064));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_id", 3, c0a2z, null), c21247917yk, new C21247917yk("apply_user", 2, c0a2z, null), new C21247917yk("apply_open_user", 5000, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerResumeApplyContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerResumeApplyContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(LinkerResumeApplyContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerResumeApplyContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = 0L;
        this.d = 0L;
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
