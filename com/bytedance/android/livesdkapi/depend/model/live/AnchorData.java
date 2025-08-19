package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A7F;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomAnchorData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorData extends FlexModelBase<IAnchorData> implements IAnchorData, InterfaceC2508409lX, C07WH {
    public static final C0A7F Companion = new C0A7F();
    public static final InterfaceC21248117ym<AnchorData> META;
    public static final InterfaceC21252217zR meta_finish_schema;
    public static final InterfaceC21252217zR meta_frame_scale;
    public static final InterfaceC21252217zR meta_game_anchor_info;

    @SerializedName("game_anchor_info")
    public GameAnchorInfo anchorInfo;
    public NullableCachedModelProperty<GameAnchorInfo> anchorInfoDelegate;

    @SerializedName("finish_schema")
    public String finishSchema;

    @SerializedName("frame_scale")
    public String frameScale;

    public final GameAnchorInfo getAnchorInfo() {
        return this.anchorInfoDelegate.getValue();
    }

    public final String getFinishSchema() {
        return (String) getDataNode().get(meta_finish_schema, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorData
    public String getFrameScale() {
        return (String) getDataNode().get(meta_frame_scale, null);
    }

    public final void setAnchorInfo(GameAnchorInfo gameAnchorInfo) {
        this.anchorInfoDelegate.setValue(gameAnchorInfo);
    }

    public final void setFinishSchema(String str) {
        getDataNode().set(meta_finish_schema, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorData
    public void setFrameScale(String str) {
        getDataNode().set(meta_frame_scale, str);
    }

    public AnchorData() {
        super(IAnchorData.class);
        this.anchorInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_anchor_info, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("finish_schema", 1, c260390A2g, null);
        meta_finish_schema = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_anchor_info", 2, new C21247617yh("webcast.data.GameAnchorInfo"), AFLambdaS301S0000000_5.get$arr$(2500));
        meta_game_anchor_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("frame_scale", 3, c260390A2g, null);
        meta_frame_scale = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAnchorData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnchorData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.anchorInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_anchor_info, null);
        getDataNode().initWith(reader, META);
    }
}
