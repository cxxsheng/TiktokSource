package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2509409lh;
import X.C260390A2g;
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

@ProtoMessage("webcast.data.LiveMatrixInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LiveMatrixData extends FlexModelBase<ILiveMatrixData> implements ILiveMatrixData, InterfaceC2508409lX, C07WH {
    public static final C2509409lh Companion = new C2509409lh();
    public static final InterfaceC21248117ym<LiveMatrixData> META;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;

    @SerializedName("id")
    public long id;

    @SerializedName("name")
    public String name;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveMatrixData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveMatrixData
    public long getId() {
        return ((Long) getDataNode().get(meta_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveMatrixData
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    public void setId(long j) {
        getDataNode().set(meta_id, Long.valueOf(j));
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_name, str);
    }

    public LiveMatrixData() {
        super(ILiveMatrixData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveMatrixData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LiveMatrixInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LiveMatrixData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
