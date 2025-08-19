package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2507909lS;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MorePanelData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MorePanelData extends FlexModelBase<IMorePanelData> implements IMorePanelData, InterfaceC2508409lX, C07WH {
    public static final C2507909lS Companion = new C2507909lS();
    public static final InterfaceC21248117ym<MorePanelData> META;
    public static final InterfaceC21252217zR meta_load_strategy;

    @IgnoreProtoFieldCheck
    @SerializedName("live_matrix_enable")
    public boolean liveMatrixEnable;

    @SerializedName("load_strategy")
    public int loadStrategy;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MorePanelData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IMorePanelData
    public int getLoadStrategy() {
        return ((Integer) getDataNode().get(meta_load_strategy, 0)).intValue();
    }

    public void setLoadStrategy(int i) {
        getDataNode().set(meta_load_strategy, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IMorePanelData
    public boolean getLiveMatrixEnable() {
        return this.liveMatrixEnable;
    }

    public MorePanelData() {
        super(IMorePanelData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("load_strategy", 1, C260330A2a.LIZJ, null);
        meta_load_strategy = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MorePanelData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MorePanelData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(MorePanelData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public void setLiveMatrixEnable(boolean z) {
        this.liveMatrixEnable = z;
    }
}
