package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AFE;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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

@ProtoMessage("webcast.data.PreviewExposeData.PortraitData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PortraitData extends FlexModelBase<IPortraitData> implements IPortraitData, InterfaceC2508409lX, C07WH {
    public static final C0AFE Companion = new C0AFE();
    public static final InterfaceC21248117ym<PortraitData> META;
    public static final InterfaceC21252217zR meta_exhibition_paid;
    public static final InterfaceC21252217zR meta_pk_paid;

    @SerializedName("exhibition_paid")
    public final Long exhibitionPaid;

    @SerializedName("pk_paid")
    public final Long pkPaid;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortraitData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPortraitData
    public Long getExhibitionPaid() {
        return (Long) getDataNode().get(meta_exhibition_paid, 0L);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPortraitData
    public Long getPkPaid() {
        return (Long) getDataNode().get(meta_pk_paid, 0L);
    }

    public PortraitData() {
        super(IPortraitData.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pk_paid", 1, c0a2z, null);
        meta_pk_paid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("exhibition_paid", 2, c0a2z, null);
        meta_exhibition_paid = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PortraitData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PortraitData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(PortraitData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
