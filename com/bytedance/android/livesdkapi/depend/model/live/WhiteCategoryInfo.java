package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2564909ue;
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

@ProtoMessage("webcast.data.RelevantRecommendation.WhiteCategoryInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class WhiteCategoryInfo extends FlexModelBase<IWhiteCategoryInfo> implements IWhiteCategoryInfo, InterfaceC2508409lX, C07WH {
    public static final C2564909ue Companion = new C2564909ue();
    public static final InterfaceC21248117ym<WhiteCategoryInfo> META;
    public static final InterfaceC21252217zR meta_first_level_tag_id;

    @SerializedName("first_level_tag_id")
    public Long firstLevelTagId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhiteCategoryInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IWhiteCategoryInfo
    public Long getFirstLevelTagId() {
        return (Long) getDataNode().get(meta_first_level_tag_id, null);
    }

    public void setFirstLevelTagId(Long l) {
        getDataNode().set(meta_first_level_tag_id, l);
    }

    public WhiteCategoryInfo() {
        super(IWhiteCategoryInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("first_level_tag_id", 1, C0A2Z.LIZJ, null);
        meta_first_level_tag_id = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WhiteCategoryInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RelevantRecommendation.WhiteCategoryInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(WhiteCategoryInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
