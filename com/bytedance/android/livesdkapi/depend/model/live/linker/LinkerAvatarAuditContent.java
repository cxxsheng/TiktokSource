package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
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
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LinkerAvatarAuditContent implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("audit_res")
    public long b;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String c;

    @SerializedName("review_id")
    public long d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerAvatarAuditContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public final long getAuditId() {
        return this.d;
    }

    public final long getAuditResult() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final String getReason() {
        return this.c;
    }

    public LinkerAvatarAuditContent() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, C260390A2g.LIZJ, null), new C21247917yk("review_id", 3, C0A2Z.LIZJ, null), new C21247917yk("audit_res", 1, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerAvatarAuditContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerAvatarAuditContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(LinkerAvatarAuditContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
