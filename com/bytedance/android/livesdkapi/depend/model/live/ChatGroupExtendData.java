package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2570409vX;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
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

@ProtoMessage("webcast.data.ChatGroupExtendData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ChatGroupExtendData extends FlexModelBase<IChatGroupExtendData> implements IChatGroupExtendData, InterfaceC2508409lX, C07WH {
    public static final C2570409vX Companion = new C2570409vX();
    public static final InterfaceC21248117ym<ChatGroupExtendData> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("icon")
    public final ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Integer type;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData
    public String getText() {
        return (String) getDataNode().get(meta_text, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData
    public Integer getType() {
        Long l = (Long) getDataNode().get(meta_type, null);
        if (l != null) {
            return Integer.valueOf(l.intValue());
        }
        return null;
    }

    public ChatGroupExtendData() {
        super(IChatGroupExtendData.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2530));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 3, C0A2Z.LIZJ, null);
        meta_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text", 2, C260390A2g.LIZJ, null);
        meta_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChatGroupExtendData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatGroupExtendData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ChatGroupExtendData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatGroupExtendData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
