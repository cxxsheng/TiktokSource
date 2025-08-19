package com.bytedance.android.livesdkapi.depend.model.live.security;

import X.C0A81;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2570009vT;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.security.text_correction.TextErrorCorrectionResponse.Data")
/* loaded from: classes51.dex */
public final class TextCorrection implements InterfaceC2508409lX {
    public static final C0A81 Companion = new C0A81();
    public static final InterfaceC21248117ym<TextCorrection> META;
    public static final InterfaceC21252217zR meta_correction_results;
    public static final InterfaceC21252217zR meta_status_code;
    public static final InterfaceC21252217zR meta_status_msg;

    @SerializedName("correction_results")
    public List<C2570009vT> correctionResults;
    public transient FlexDataNode dataNode;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextCorrection(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.correctionResults == null) {
            this.correctionResults = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public TextCorrection() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status_code", 1, C260330A2a.LIZJ, null);
        meta_status_code = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status_msg", 2, C260390A2g.LIZJ, null);
        meta_status_msg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("correction_results", 3, new C1607280rop(new C21247617yh("webcast.security.text_correction.CorrectionResult")), AFLambdaS301S0000000_5.get$arr$(3168));
        meta_correction_results = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TextCorrection.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.security.text_correction.TextErrorCorrectionResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(TextCorrection.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
