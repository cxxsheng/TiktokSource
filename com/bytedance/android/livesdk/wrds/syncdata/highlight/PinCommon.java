package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2408509Pc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PinCommon")
/* loaded from: classes51.dex */
public final class PinCommon implements InterfaceC2508409lX {
    public static final C2408509Pc Companion = new C2408509Pc();
    public static final InterfaceC21248117ym<PinCommon> META;
    public static final InterfaceC21252217zR meta_operate_info;
    public static final InterfaceC21252217zR meta_top_title;

    @SerializedName("operate_info")
    public OperateInfo _operateInfo;

    @SerializedName("top_title")
    public Text _title;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinCommon(ProtoReader reader) {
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

    public final OperateInfo getOperateInfo() {
        return this._operateInfo;
    }

    public final Text getTitle() {
        return this._title;
    }

    public final OperateInfo get_operateInfo() {
        return this._operateInfo;
    }

    public final Text get_title() {
        return this._title;
    }

    public final void setOperateInfo(OperateInfo operateInfo) {
        this._operateInfo = operateInfo;
    }

    public final void setTitle(Text text) {
        this._title = text;
    }

    public final void set_operateInfo(OperateInfo operateInfo) {
        this._operateInfo = operateInfo;
    }

    public final void set_title(Text text) {
        this._title = text;
    }

    public PinCommon() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("top_title", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2398));
        meta_top_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("operate_info", 2, new C21247617yh("webcast.im.OperateInfo"), AFLambdaS301S0000000_5.get$arr$(2397));
        meta_operate_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PinCommon.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PinCommon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PinCommon.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
