package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261530A6q;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.RevenueData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RevenueData extends FlexModelBase<IRevenueData> implements IRevenueData, InterfaceC2508409lX, C07WH {
    public static final C261530A6q Companion = new C261530A6q();
    public static final InterfaceC21248117ym<RevenueData> META;
    public static final InterfaceC21252217zR meta_exhibition_paid_tip_text;

    @SerializedName("exhibition_paid_tip_text")
    public final String exhibitionPaidTipText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RevenueData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRevenueData
    public String getExhibitionPaidTipText() {
        return (String) getDataNode().get(meta_exhibition_paid_tip_text, null);
    }

    public RevenueData() {
        super(IRevenueData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("exhibition_paid_tip_text", 1, C260390A2g.LIZJ, null);
        meta_exhibition_paid_tip_text = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RevenueData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.RevenueData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RevenueData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
