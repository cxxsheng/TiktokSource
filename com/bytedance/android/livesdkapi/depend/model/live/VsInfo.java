package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2565109ug;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RelevantRecommendation.VsInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VsInfo extends FlexModelBase<IVsInfo> implements IVsInfo, InterfaceC2508409lX, C07WH {
    public static final C2565109ug Companion = new C2565109ug();
    public static final InterfaceC21248117ym<VsInfo> META;
    public static final InterfaceC21252217zR meta_episodes;

    @SerializedName("episodes")
    public final List<RelevantEpisode> episodes;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VsInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IVsInfo
    public List<RelevantEpisode> getEpisodes() {
        return (List) getDataNode().get(meta_episodes, new ArrayList());
    }

    public VsInfo() {
        super(IVsInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("episodes", 1, new C1607280rop(new C21247617yh("webcast.data.RelevantRecommendation.Episode")), AFLambdaS301S0000000_5.get$arr$(2820));
        meta_episodes = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VsInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RelevantRecommendation.VsInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(VsInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
